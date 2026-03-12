package stickfighter;

import org.python.util.PythonInterpreter;

public class Manette {

  public static void main(String[] args) {
        try {
        PythonInterpreter pyInterp = new PythonInterpreter() ;
        
        // importer le code python 
        pyInterp.execfile("/Users/sami/Desktop/StickFighter/src/stickfighter/ressources/manette.py"); 
        
        
        pyInterp.close();
        } catch (Exception e) {
            e.printStackTrace();
      }
    }
}