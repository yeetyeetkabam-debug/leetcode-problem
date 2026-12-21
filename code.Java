public class shortDist {
String[] wordsDict = {"practice", "makes", "perfect", "coding", "makes"}
    


public static int shortestDistance(String[] wordsDict, String word1, String word2) {
  int g = 0;
  String h = "";
for(int index =0  ; index < wordsDict.length, index++) {
 if (wordsDict[index] == (word1 || word2)) 
break; 
g = index;
if (wordsDict[index] == word1) {
   h = word2;
} else {
   h = word1;
}


}


for(int index = g; index < wordsDict.length, index++) {
 

}

}




 public static void main(String []args) {
   system.out.println(shortestDistance(wordsDict, "coding", "practice"));
}



}