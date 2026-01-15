import java.util.Arrays;
import java.io.IOException;
/**
 * Write a description of class Demo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Demo
{
    public static String[] notesClass = {"A","A#","B","C","C#","D","D#","E","F","F#","G","G#"};
    public static void main()
    {
        try{
            Project prueba = new Project ("The Beatles - Eleanor Rigby.polyw");
            ChordsDiccionary diccionary = new ChordsDiccionary("ChordsTrieBasic.txt");
            String [] chords = Project.obtAcordes();
            int[][] notCar = Project.notCar();
            int[][] classOrd = Project.classOrd();
            String[][] showChord = new String[chords.length][3];
            //for(int i = 0; i < chords.length; i++){
              //  System.out.println(i + ") " + chords[i]);
            //}
            for(int y = 0; y < chords.length; y++) {
                if(chords[y].equals("0")){
                    String[] definitions = null;
                }else{
                    String[] definitions = diccionary.search(chords[y]);
                    while(definitions == null){   
                        char[] redefinition = chords[y].toCharArray();
                        if(redefinition.length == 0){
                            chords[y] = null;
                        }
                        if(chords[y] == null){
                            definitions = null;
                            break;
                        }
                        char[] newDef = new char[redefinition.length - 1];
                        for(int i = 0; i < newDef.length; i++){
                            newDef[i] = redefinition[i];
                        }
                        chords[y] = String.valueOf(newDef);
                        //System.out.println(chords[y]);
                        definitions = diccionary.search(chords[y]); 
                    }
                    if(definitions != null){
                        //for (String definition : definitions) {
                          //  System.out.println(definition);
                        //} 
                        String[] preChords = new String[definitions.length];
                        for(int x = 0; x < definitions.length; x++){
                            char[] reDef = definitions[x].toCharArray();
                            String newChord = "";
                            int clMax = classOrd[y][0];
                            int newDef = 0;
                            String addWord;
                            if(reDef[0] == 'A'){
                                newDef = clMax + 10;
                                newDef %= 12;
                                newDef = notCar[y][newDef];
                                addWord = String.valueOf(newDef);
                                newChord = newChord.concat(addWord); 
                                newChord = newChord.concat(",");
                            }else if(reDef[0] == 'B'){
                                newDef = clMax + 11;
                                newDef %= 12;
                                newDef = notCar[y][newDef];
                                addWord = String.valueOf(newDef);
                                newChord = newChord.concat(addWord); 
                                newChord = newChord.concat(",");
                            }else if(reDef[0] == ' '){
                                newChord = null;
                            }else{
                                newDef = clMax + Character.getNumericValue(reDef[0]);
                                newDef %= 12;
                                newDef = notCar[y][newDef];
                                addWord = String.valueOf(newDef);
                                newChord = newChord.concat(addWord); 
                                newChord = newChord.concat(",");
                            }
                        
                            if(reDef[2] == 'A'){
                                newDef = clMax + 10;
                                newDef %= 12;
                                newChord = newChord.concat(notesClass[newDef]);
                                newChord = newChord.concat(",");
                            }else if(reDef[2] == 'B'){
                                newDef = clMax + 11;
                                newDef %= 12;
                                newChord = newChord.concat(notesClass[newDef]);
                                newChord = newChord.concat(",");
                            }else{
                                newDef = clMax + Character.getNumericValue(reDef[2]);
                                newDef %= 12;
                                newChord = newChord.concat(notesClass[newDef]); 
                                newChord = newChord.concat(",");
                            }
                        
                            char[] body = new char[reDef.length-4];
                            for(int i = 4; i < reDef.length; i++){
                                body[i-4] = reDef[i];
                            }
                            newChord = newChord.concat(String.valueOf(body));
                            //System.out.println("newChord: " + newChord);
                            preChords[x] = newChord;
                        }

                        int[] chordsOrder = new int[preChords.length];
                        for(int p = 0; p < chordsOrder.length; p++){
                            chordsOrder[p] = p;
                        }
                        
                        for(int i = 0; i < preChords.length; i++){
                            char[] fstWord = preChords[i].toCharArray();
                            int fstNum = 0;
                            int sndNum = 0;
                            if(fstWord[1] == ','){
                                char[] num = {fstWord[0]};
                                String value = String.valueOf(num);
                                fstNum = (Integer.parseInt(value));
                            }else if(fstWord[2] == ','){
                                char[] num = {fstWord[0],fstWord[1]};
                                String value = String.valueOf(num);
                                fstNum = (Integer.parseInt(value));
                            }
                            for(int j = 0; j < preChords.length; j++){
                                char[] sndWord = preChords[j].toCharArray();  
                                if(sndWord[1] == ','){
                                    char[] num = {sndWord[0]};
                                    String value = String.valueOf(num);
                                    sndNum = (Integer.parseInt(value));
                                }else if(sndWord[2] == ','){
                                    char[] num = {sndWord[0],sndWord[1]};
                                    String value = String.valueOf(num);
                                    sndNum = (Integer.parseInt(value));
                                }
                                if(sndNum < fstNum){
                                    int memory = chordsOrder[i];
                                    chordsOrder[i] = chordsOrder[j];
                                    chordsOrder[j] = memory;
                                }
                            }
                        }
                        for (int t = 0; t < preChords.length; t++) {
                            int actField = chordsOrder[t];
                            //System.out.println(preChords[actField]);
                        } 
                        String[] defChord = new String[preChords.length];
                        for(int x = 0; x < preChords.length; x++){
                            char[] word = preChords[x].toCharArray();
                            int fstChar = 0;
                            if(word[1] == ','){
                                fstChar = 2;
                            }else if(word[2] == ','){
                                fstChar = 3;
                            }
                            char[] newWord = new char[word.length - fstChar];
                            int charPos = 0;
                            for(int r = fstChar; r < word.length; r++){
                                if(!(word[r] == ',')){
                                    newWord[charPos] = word[r];
                                    charPos++;
                                }
                            }
                            defChord[chordsOrder[x]] = String.valueOf(newWord);
                        }
                        for (int z = 0; z < defChord.length; z++) {
                            //System.out.println(defChord[z]);
                            if(z<3){
                                showChord[y][z] = defChord[z];
                            }
                        }
                    }
                }
                //System.out.println();
            }
            
            float segs = 0;
            for(int y = 1; y < chords.length; y++){
                if(!chords[y].equals("0")){
                    if(!chords[y-1].equals(chords[y])){
                        System.out.println(chords[y] + ": " + segs);
                        for(int x = 0; x < showChord[y].length; x++){
                            System.out.println(showChord[y][x]);
                        }
                        System.out.println();
                        System.out.println();
                    }
                }
                segs += 0.012;
            }
        }catch(IOException e){
            System.err.println("Error al leer archivo de diccionario.");
        }
    }
}
