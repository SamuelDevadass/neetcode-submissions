class Solution {

    public String encode(List<String> strs) {
        String encoded_str = "";
        for(String str:strs)
        {
            int l=str.length();
            if(encoded_str.equals(""))
                encoded_str=l+"#"+str;
            else
            encoded_str = encoded_str + l + "#" + str;
        }
        return encoded_str;
    }

    public List<String> decode(String str) {
        ArrayList<String> list = new ArrayList<>();
        int offset = 0;
        while (offset < str.length()) {
        int hash = str.indexOf('#', offset);
        if (hash == -1) 
            break;
        String current = "";
        int currentLen = Integer.parseInt(str.substring(offset, hash));
        int start = hash + 1;
        current = str.substring(start, start + currentLen);
        list.add(current);
        offset = start + currentLen;
    }
        return list;
    }
}
