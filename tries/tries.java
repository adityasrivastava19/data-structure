public class tries {
    Node root = new Node();

    class Node{
        Node children[]=new Node[26];
        boolean eow=false;
        Node()
        {
            for(int i=0;i<26;i++)
            {
                children[i]=null;
            }
        }
    }

    public void insert(String word )
    {
        Node curr=root;
        for(int i=0;i<word.length();i++)
        {
            int idx= word.charAt(i)-'a';
            if(curr.children[idx]==null)
            {
                curr.children[idx]=new Node();
            }
            curr=curr.children[idx];
        }
        curr.eow=true;
    }
    public boolean search(String word)
    { 
        Node curr=root;
        for(int i =0;i<word.length();i++)
        {  int idx= word.charAt(i)-'a';
            if(i<0||i>26||curr.children[idx]==null)
            {
                return false;
            }
            curr=curr.children[idx];
        }
        return curr.eow;
    }
    public static void main(String args[])
    {
        tries trie = new tries();
        String[] words = {"apple", "app","apply","bat","ball","batsman"};
        for(int i=0;i<words.length;i++)
        {
            trie.insert(words[i]);
        }
        System.out.println(trie.search("apple"));
         System.out.println(trie.search("applee"));
    }
}
