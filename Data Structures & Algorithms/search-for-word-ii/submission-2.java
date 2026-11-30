class Trie
{
    int ref=0;
    int idx=-1;
    Trie[] children = new Trie[26];

    public void addWord(String word, int i)
    {
        Trie cur = this;
        cur.ref++;

        for(char c : word.toCharArray())
        {
            if(cur.children[c-'a'] == null)
            {
                cur.children[c-'a'] = new Trie();
            }

            cur = cur.children[c - 'a'];
            cur.ref++;
        }

        cur.idx = i;
    }
}

class Solution 
{
    public int dfs(char[][] board, int r, int c, String[] words, Trie node, List<String> res)
    {
        if(r<0 || c<0 || r>=board.length || c>=board[0].length ||
           board[r][c] == '*' || node.children[board[r][c]-'a'] == null)
        {
            return 0;
        }

        int found = 0;
        char ch = board[r][c];
        Trie pre = node;
        board[r][c]='*';
        
        node = node.children[ch-'a'];

        if(node.idx!=-1)
        {
            res.add(words[node.idx]);
            node.idx=-1;
            found++;
        }

        found += dfs(board, r-1, c, words, node, res);
        found += dfs(board, r+1, c, words, node, res);
        found += dfs(board, r, c-1, words, node, res);
        found += dfs(board, r, c+1, words, node, res);

        board[r][c]=ch;
        node.ref-=found;

        if(node.ref==0)
        {
            pre.children[ch - 'a'] = null;
        }

        return found;
    }

    public List<String> findWords(char[][] board, String[] words) 
    {
        List<String> res = new ArrayList<>();
        Trie node = new Trie();

        for(int i=0; i<words.length; i++)
        {
            node.addWord(words[i], i);
        }

        for(int i=0; i<board.length; i++)
        {
            for(int j=0; j<board[0].length; j++)
            {
                dfs(board, i, j, words, node, res);
            }
        }

        return res;
    }
}





