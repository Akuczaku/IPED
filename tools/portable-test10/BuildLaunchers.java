import java.io.File;
import net.sf.launch4j.*;
import net.sf.launch4j.config.*;
public class BuildLaunchers {
 public static void main(String[] args)throws Exception {
  File root=new File(args[0]);File tools=new File(args[1]);File icons=new File(args[2]);
  for(boolean gui:new boolean[]{false,true}) {
   Config c=new Config();c.setHeaderType(gui?"gui":"console");c.setDontWrapJar(true);
   c.setJar(new File(gui?"iped\\lib\\iped-search-app.jar":"iped.jar"));
   File out=new File(root,gui?"bin/IPED-SearchApp.exe":"iped.exe");out.getParentFile().mkdirs();c.setOutfile(out);
   c.setIcon(new File(icons,gui?"iped-search-app.ico":"iped.ico"));
   if(gui){c.setChdir(".");c.setCmdLine("-Xms1G");}
   Jre j=new Jre();j.setPath("%USERPROFILE%\\.iped\\jre-25.0.5.1+5;%EXEDIR%\\"+(gui?"iped\\jre":"jre"));j.setRequires64Bit(true);j.setMinVersion("25");c.setJre(j);
   ConfigPersister.getInstance().setAntConfig(c,new File(args[0]));
   new Builder(Log.getConsoleLog(),tools).build();
  }
 }
}
