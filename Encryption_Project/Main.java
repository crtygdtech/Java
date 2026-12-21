class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);} 

  void init(){
   
    char[] sub = new char[26];
    sub[0] = 'a';
    sub[1] = 'b';
    sub[2] = 'c';
    sub[3] = 'd';
    sub[4] = 'e';
    sub[5] = 'f';
    sub[6] = 'g';
    sub[7] = 'h';
    sub[8] = 'i';
    sub[9] = 'j';
    sub[10] = 'k';
    sub[11] = 'l';
    sub[12] = 'm';
    sub[13] = 'n';
    sub[14] = 'o';
    sub[15] = 'p';
    sub[16] = 'q';
    sub[17] = 'r';
    sub[18] = 's';
    sub[19] = 't';
    sub[20] = 'u';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';
    
    char[] sub2 = new char[26];
    sub[0] = '\u2501';
    sub[1] = '\u2502';
    sub[2] = '\u2504';
    sub[3] = '\u250C';
    sub[4] = '\u2510';
    sub[5] = '\u2555';
    sub[6] = '\u2511';
    sub[7] = '\u2518';
    sub[8] = '\u250A';
    sub[9] = '\u2519';
    sub[10] = '\u251C';
    sub[11] = '\u2514';
    sub[12] = '\u2565';
    sub[13] = '\u252F';
    sub[14] = '\u2547';
    sub[15] = '\u2556';
    sub[16] = '\u2560';
    sub[17] = '\u2557';
    sub[18] = '\u2573';
    sub[19] = '\u256C';
    sub[20] = '\u2570';
    sub[21] = '\u256D';
    sub[22] = '\u255A';
    sub[23] = '\u2553';
    sub[24] = '\u2551';
    sub[25] = '\u2575';
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }
  
  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }  
}

