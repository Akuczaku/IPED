import java.nio.file.*;
import java.util.*;
import org.apache.lucene.store.*;
import org.apache.lucene.index.*;
import org.apache.lucene.document.*;
import org.apache.lucene.search.*;
public class CheckTest10 {
 public static void main(String[] args)throws Exception {
  boolean spx=args.length>1;
  Map<String,String> types=Map.of("binary.spx","application/octet-stream","text.spx","text/plain","genuine.spx","audio/speex");Map<String,Integer> counts=new HashMap<>();
  try(Directory dir=FSDirectory.open(Paths.get(args[0],"iped","index"));DirectoryReader r=DirectoryReader.open(dir)){
   IndexSearcher search=new IndexSearcher(r);
   for(String marker:new String[]{"ipedtest8alpha2026","ipedocralpha2026"}){
    int n=search.count(new TermQuery(new Term("content",marker)));if(n<1)throw new AssertionError("Missing marker "+marker);System.out.println("PASS marker="+marker+" hits="+n);
   }
   boolean faces=false;
   for(int i=0;i<r.maxDoc();i++){
    Document d=r.storedFields().document(i);String name=d.get("name");
    if("01-dwie-fikcyjne-osoby.png".equals(name)){System.out.println("face_count="+d.get("face_count"));faces="2".equals(d.get("face_count"));}
    if(spx && name!=null && types.containsKey(name)){
     boolean found=false;for(IndexableField f:d.getFields())if(types.get(name).equals(f.stringValue()))found=true;
     if(!found)throw new AssertionError("Wrong MIME: "+name);counts.merge(name,1,Integer::sum);
    }
   }
   if(!faces)throw new AssertionError("Expected two synthetic faces");
   if(spx)for(String name:types.keySet())if(counts.getOrDefault(name,0)!=4)throw new AssertionError(name+" "+counts);
   System.out.println("PASS text, Polish OCR, two faces"+(spx?", 12 SPX entries in standalone/nested archives":""));
  }
 }
}
