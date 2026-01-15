import java.io.*;
import java.nio.file.*;
import java.util.*;
public class ChordsDiccionary
{
    private Trie trie;
    public ChordsDiccionary(){
        trie = new Trie();
    }
    
    public ChordsDiccionary(String fileName) throws IOException{
        trie = new Trie();
        List<String> lines = Files.readAllLines(Paths.get(fileName));
        String chord = "";
        String[] definitions;
        for(String line: lines){
            char[] readEngine = line.toCharArray();
            definitions = new String[numberWord(readEngine)];
            int fstCh = 0; // First Character
            int defNum = 0; //Definition Number
            for(int i = 0; i < readEngine.length; i++){
                if(readEngine[i] == ':'){
                    char[] getWord = new char[i-fstCh]; 
                    for(int j = fstCh; j < i; j++){
                        getWord[j] = readEngine[j];
                    }
                    chord = String.valueOf(getWord);
                    fstCh = i+2;
                }else if(readEngine[i] == ';'){
                    char[] getWord = new char[i-fstCh];
                    for(int j = 0; j < getWord.length; j++){
                        getWord[j] = readEngine[j+fstCh];
                    }
                    definitions[defNum] = String.valueOf(getWord);
                    fstCh = i+2;
                    defNum ++;
                }
            }
            trie.insert(chord, definitions);
        }
    }
    
    public String[] search(String chord){
        return trie.search(chord);
    }
    
    private int numberWord(char[] line){
        int Strikes = 0;
        for(int i = 0; i < line.length; i++){
            if(line[i] == ';'){
                Strikes++;
            }
        }
        return Strikes;
    }
}
