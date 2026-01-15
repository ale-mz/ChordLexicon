
public class Trie
{
    private Nodo root;
    public Trie()
    {
        root = new Nodo();
    }
    
    public void insert(String word, String[] definitions){
        Nodo searchNodo = root;
        if(!word.isEmpty() && definitions.length > 0){
            char[] characters = word.toCharArray();
            for(int i = 0; i < characters.length; i++){
                if(searchNodo.itemFound(characters[i])){
                    searchNodo = searchNodo.getItem(characters[i]);
                }else{
                    searchNodo.add(characters[i]);
                    searchNodo = searchNodo.getItem(characters[i]);
                    searchNodo.addDefinitions(definitions);
                }
            }
        }
    }
    
    public String[] search(String word){
        Nodo searchNodo = root;
        if(word.isEmpty()){
            return null;
        }else{
            char[] characters = word.toCharArray();
            for(int i = 0; i < characters.length; i++){
                if(searchNodo.itemFound(characters[i])){
                    searchNodo = searchNodo.getItem(characters[i]);
                }else{
                    return null;
                }
            }
            return searchNodo.getDefinitions();
        }
    }
}
