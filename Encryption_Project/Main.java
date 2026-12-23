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
    sub2[0] = '\u2501';
    sub2[1] = '\u2502';
    sub2[2] = '\u2504';
    sub2[3] = '\u250C';
    sub2[4] = '\u2510';
    sub2[5] = '\u2555';
    sub2[6] = '\u2511';
    sub2[7] = '\u2518';
    sub2[8] = '\u250A';
    sub2[9] = '\u2519';
    sub2[10] = '\u251C';
    sub2[11] = '\u2514';
    sub2[12] = '\u2565';
    sub2[13] = '\u252F';
    sub2[14] = '\u2547';
    sub2[15] = '\u2556';
    sub2[16] = '\u2560';
    sub2[17] = '\u2557';
    sub2[18] = '\u2573';
    sub2[19] = '\u256C';
    sub2[20] = '\u2570';
    sub2[21] = '\u256D';
    sub2[22] = '\u255A';
    sub2[23] = '\u2553';
    sub2[24] = '\u2551';
    sub2[25] = '\u2575';
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    print(encodedMsg);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    print(decodedMsg);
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

