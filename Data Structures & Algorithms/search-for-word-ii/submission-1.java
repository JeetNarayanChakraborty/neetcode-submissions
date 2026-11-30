class Solution 
{
    class TrieNode 
    {
        TrieNode[] children = new TrieNode[26];
        String word = null;
        int childCount = 0;
    }

    private boolean canFormWord(String word, int[] boardFreq) 
    {
        int[] wordFreq = new int[26];

        for(char ch : word.toCharArray()) 
        {
            int idx = ch - 'a';
            wordFreq[idx]++;

            if(wordFreq[idx] > boardFreq[idx]) return false;
        }
        return true;
    }

    private void insertTrie(TrieNode root, String searchWord, String originalWord) 
    {
        TrieNode curr = root;

        for(char ch : searchWord.toCharArray()) 
        {
            int idx = ch - 'a';

            if(curr.children[idx] == null) 
            {
                curr.children[idx] = new TrieNode();
                curr.childCount++;
            }

            curr = curr.children[idx];
        }

        curr.word = originalWord; // store the original word
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent, List<String> result) 
    {
        char ch = board[r][c];
        if(ch == '#' || parent.children[ch - 'a'] == null) return;

        TrieNode curr = parent.children[ch - 'a'];

        if(curr.word != null) 
        {
            result.add(curr.word);
            curr.word = null;
        }

        board[r][c] = '#';

        if(r > 0) dfs(board, r-1, c, curr, result);
        if(r < board.length - 1) dfs(board, r+1, c, curr, result);
        if(c > 0) dfs(board, r, c-1, curr, result);
        if(c < board[0].length - 1) dfs(board, r, c+1, curr, result);

        board[r][c] = ch;

        // Prune matched leaf nodes
        if(curr.childCount == 0 && curr.word == null) 
        {
            parent.children[ch - 'a'] = null;
            parent.childCount--;
        }
    }

    public List<String> findWords(char[][] board, String[] words) 
    {
        int rows=board.length, cols=board[0].length;
        TrieNode root = new TrieNode();
        List<String> result = new ArrayList<>();
        
        // Count character frequencies on the board
        int[] boardFreq = new int[26];

        for(int r=0; r<rows; r++) 
        {
            for(int c=0; c<cols; c++) 
            {
                boardFreq[board[r][c] - 'a']++;
            }
        }

        for(String w : words) 
        {
            if(!canFormWord(w, boardFreq)) continue; 

            String searchWord = w;
            boolean reversed = false;

            if(boardFreq[w.charAt(0) - 'a'] > boardFreq[w.charAt(w.length() - 1) - 'a']) 
            {
                searchWord = new StringBuilder(w).reverse().toString();
                reversed = true;
            }

            insertTrie(root, searchWord, w);
        }

        // 3. Run DFS with O(1) leaf pruning
        for(int r=0; r<rows; r++) 
        {
            for(int c=0; c<cols; c++) 
            {
                dfs(board, r, c, root, result);
            }
        }

        return result;
    }
}




