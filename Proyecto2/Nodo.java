import java.util.HashMap;
public class Nodo
{
    public HashMap<Character, Nodo> next;
    public String[] definitions;
    public Nodo(){
        this.next = new HashMap<>();
    }
    
    public void add(Character ch){
        if(!next.containsKey(ch)){
            next.put(ch, new Nodo());
        }
    }
    
    public boolean itemFound(Character ch){
        if(next.containsKey(ch)){
            return true;
        }else{
            return false;
        }
    }
    
    public Nodo getItem(Character ch){
        if(next.containsKey(ch)){
            return next.get(ch);
        }else{
            return null;
        }
    }
    
    public void addDefinitions(String[] defs){
        definitions = defs;
    }
    
    public String[] getDefinitions(){
        return definitions;
    }
}
