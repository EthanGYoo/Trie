


//Notes about code: This program demonstrates the implementation and functions of a standard Trie. The Trie is intended only to take lowercase words without any special characters. The Trie does not store the count of each word (net amount of times one word has been inserted into the tree), but this feature could be implemented pretty easily. Code has been moderately tested with no issues thus far...

/**
Tester class for the Trie class
*/
public class TrieDemoProgram{
   public static void main(String[] args){
      Trie t = new Trie();
      
      System.out.println("Is word hamburger in the trie?: " + t.search("hamburger"));
      System.out.println("Inserting word hamburger");
      t.insert("hamburger");
      System.out.println("Is word hamburger in the trie?: " + t.search("hamburger"));
      System.out.println("Is word ham in the trie?: " + t.search("ham"));
      System.out.println("Inserting word ham");
      t.insert("ham");
      System.out.println("Deleting word hamburger from the trie");
      t.delete("hamburger");
      System.out.println("Is word hamburger in the trie?: " + t.search("hamburger"));
      System.out.println("Is word ham in the trie?: " + t.search("ham"));
      System.out.println("Deleting word ham from the trie");
      t.delete("ham");
      System.out.println("Is word ham in the trie?: " + t.search("ham"));
      System.out.println();
      
      System.out.println("Inserting word and");
      t.insert("and");
      System.out.println("Inserting word ant");
      t.insert("ant");
      System.out.println("Deleting word and from the trie");
      t.delete("and");
      System.out.println("Is word and in the trie?: " + t.search("and"));
      System.out.println("Is word ant in the trie?: " + t.search("ant"));
      System.out.println("Inserting word antidisestablishmentarianism");
      t.insert("antidisestablishmentarianism");
      System.out.println("Is word antidisestablishmentarianism in the trie?: " + t.search("antidisestablishmentarianism"));
      System.out.println("Deleting word ant from the trie");
      t.delete("ant");
      System.out.println("Is word antidisestablishmentarianism in the trie?: " + t.search("antidisestablishmentarianism"));
      System.out.println("Is word ant in the trie?: " + t.search("ant"));
   }
}



/**
Class which stores words utilizing a Trie data structure
*/
class Trie{
   private TrieNode root;

   /**
   Constructor which creates a root node for the Trie
   */
   public Trie(){
      root = new TrieNode(true); //Trie always starts with a root as letters are stored through TRAVERSAL of nodes as opposed to nodes themselves
   }
   
   /**
   Method which stores a given string into the class
   */
   public void insert(String str){
      TrieNode current = root;
      
      //Traverses trie making new nodes for traversal when needed to 'insert' a word
      for (int i = 0; i < str.length(); i++){
         int index = str.charAt(i) - 'a';
         
         if (current.children[index] == null) current.children[index] = new TrieNode(false);
         current = current.children[index];
      }
      
      current.isWordEnd = true;
   }
   
   /**
   Method which returns whether the given string is stored in the class
   */
   public boolean search(String str){
      TrieNode current = root;
      
      //Traverses trie returning false when needed traversal for str is not found
      for (int i = 0; i < str.length(); i++){
         int index = str.charAt(i) - 'a';
         
         if (current.children[index] == null) return false;
         current = current.children[index];
      }
      return current.isWordEnd;
   }
   
   /**
   Method which deletes the given word from the class. Returns true or false depending on if the word can be deleted
   */
   public boolean delete(String str){
      if (!search(str)) return false;
      
      TrieNode current = root;
      TrieNode lastEndNode = root; //Trie is not two-way so reference to previous node of interest is needed
      int removeIndex = -1; //Index needed so program knows 'correct branch to snip' (don't want to delete traversals that make up other words not being deleted)
      
      for (int i = 0; i < str.length(); i++){
         int index = str.charAt(i) - 'a';
         int letterCount = 0;
         
         for (TrieNode letter: current.children){
            if (letter != null) letterCount++;
         }
         
         if (current.isWordEnd || letterCount > 1){
            lastEndNode = current;
            removeIndex = index;
         }
         current = current.children[index];
         
         if (i == str.length() - 1 && current.isWordEnd){
            for (TrieNode letter: current.children){
               if (letter != null) letterCount++;
            }
            if (letterCount > 0){
               current.isWordEnd = false;
               return true;
            }
         }
      }
      
      lastEndNode.children[removeIndex] = null;
      return true;
   }
   
   /**
   Inner class which represents the nodes needed to store words via traversal
   */
   class TrieNode{
      private TrieNode[] children;
      private boolean isWordEnd; //this variable could be replaced with an int variable for word count
      
      /**
      Constructor for the TrieNode class. Takes in whether the node marks the end of a word
      */
      public TrieNode(boolean isWordEnd){
         children = new TrieNode[26]; //array size of 26 for each letter in the alphabet
         this.isWordEnd = isWordEnd;
      }
   }
}