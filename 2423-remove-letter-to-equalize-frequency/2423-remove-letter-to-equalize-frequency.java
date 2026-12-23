class Solution {
    public boolean equalFrequency(String word) {
        
        int freq[] = new int[26];

        for(int i  = 0; i < word.length(); i++){
            freq[word.charAt(i)-'a']++;
        }

        for(int i = 0; i < 26; i++){

            if(freq[i] == 0){
                continue;
            }

            freq[i]--;

            int value = 0;
            boolean equal = true;
            
            for(int j = 0; j < 26; j++){
                if(freq[j] > 0){

                    if(value == 0){

                        value = freq[j];
                    }

                    else if( value != freq[j]){

                        equal = false;
                        break;
                    }
                }
            }

            if(equal){

                return true;
            }
            
            freq[i]++;
        }

    return false;
    }
}