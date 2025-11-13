package exam;

public class WordCounter {
    // Attributes
    private int rowCount;
    private int charCount;
    private int charCountNoSpace;
    private int countWords;
    private String longestWord;
    private boolean stopReadText;

    public WordCounter() {
        // Constructor
        this.rowCount = 0;
        this.charCount = 0;
        this.charCountNoSpace =0;
        this.countWords = 0;
        this.longestWord = "";
        this.stopReadText = false;

    }

    // Method to return the no of rows
    public int getRowCount() {

        return rowCount;
    }

    // Method  to return the number  of characters
    public int getCharCount() {

        return charCount;
    }
    // Method  to return the number  of characters without space
    public int getCharCountNoSpace() {

        return charCountNoSpace;
    }

    // Method  to return the number  of words
    public int getWordCount() {

        return countWords;
    }

    // Method  to return the longest word
    public String getLongestWord() {

        return longestWord;
    }

    // Method  to check stop entered or not
    public boolean isStopReadText() {

        return stopReadText;
    }

    public void increment(String text) {
        // Check if the user writes stop
        if (text.equals("stop")) {
            stopReadText = true;

        } else
        {
            stopReadText = false;
            // Increment the row count
            rowCount++;
            //  count the character of the  string text with spaces.
            charCount += text.length();
            // count the character of the text without spaces
            String textNew = text.replaceAll(" ","");
            charCountNoSpace +=textNew.length();
            //  split the words in the incoming text and stored it in array 'words'
            String[] words = text.split(" ");
            // count the  total number of words in the array
            countWords += words.length;

            // Loop to find the longest word
            for (int i = 0; i < words.length; i++)
            {
                // if the length of the  characters of current word  in the array >the  longest word length
                //replace the longest word with the current word
                if (words[i].length() > longestWord.length())
                {
                    longestWord = words[i];
                }

            }

        }

    }
}








