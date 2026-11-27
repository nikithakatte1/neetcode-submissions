class Solution {
    public boolean isDecomposable(String s){
        int pairs=0,i=0;
        while(i<s.length()){
          int j=i+1;
          while(j<s.length()&&s.charAt(j)==s.charAt(i))
          j++;
          int remainder=(j-i)%3;
          if(remainder==1)return false;
          if(remainder==2)pairs++;i=j;
          }
          return pairs==1;
        }
    }
    
    
// class Solution {
//     public boolean isDecomposable(String s) {
//         Hashmap<Integer,String> group = new Hashmap<>();
//         int flag = 0;

//         if(s.length() == null ){
//             return;
//         }
//         StringBuilder currentGroup = new StringBuilder();
//         currentGroup.append(s.charAt(0));
//         for(int i = 1; i < s.length(); i++) {
//             if(charAt(i) == charAt(i-1)){
//                 currentGroup.append(s.charAt(i));
//             }else {
//                 group.add(currenGroup.toString());
//                 int length = currentGroup.length;
//                 if(length = 2){

//                 }
//             }
//         }
//     }
// }
