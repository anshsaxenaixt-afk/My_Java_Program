import java.util.*;
class RecursionProblme{

// 1.  Disk transfer in a Hanoi tower

/*public static void towerOfHanoi(int n , String src , String helper , String dest){
		if(n == 1){
		System.out.println("tramsfer disk"+ n +" from "+src +" to "+ dest);
		return;
		}		
		towerOfHanoi(n-1 , src , dest , helper);
		System.out.println("tramsfer disk"+ n +" from "+src +" to "+ dest);
		towerOfHanoi(n-1 , helper , src , dest);
	}
public static void main(String[] args){
	int n = 2;
	towerOfHanoi(n , "S" , "H" , "D");

}*/


// 2.  print a string in reverce

/*public static void reverceString(String str , int idx){
	if(idx == 0){						// jab idx 0 hoga uske bad print karke return kar dega
	System.out.print(str.charAt(idx));
	return;						
	}
	System.out.print(str.charAt(idx));
	reverceString(str , idx-1);		//fun. ko call kara fun me hi (recursion)
}
public static void main(String[] aegs){
	Scanner sc = new Scanner(System.in);
	String str = sc.next();
	reverceString(str , str.length()-1);     //string ki length me se -1 kara kunki idx 0 se start hota he
}*/


// 3. find the first and last Occurance in a string.

/*public static int first = -1;
public static int last = -1;
public static void findOccurance(int idx , String str , char element){
	if(idx == str.length()){
		System.out.println(first);
		System.out.println(last);
		return;
	}
	char currchar = str.charAt(idx);
	if(currchar == element){
		if(first == -1){
			first = idx;
		}
		else{
			last = idx;
		}
}
public static void main(String args[]){
	String element = "anshvansh";
	findOccurance(idx + 1 , str , element);
}*/



// 4. chack if An Array is sorted (Strictlly).

/*public static boolean isSorted(int idx , int arr[]){
	if(idx == arr.length-1){
		return true;
	}					//last tak agr pahunch jata he iska mtlb arr sort he 'true' 
	isSorted(idx+1 , arr);
	if(arr[idx] < arr[idx+1]){		
		return isSorted(idx+1 , arr);
	}
	else{
		return false;
	}
}
public static void main(String[] args){
	int[] arr = {1,2,3,5,5};
	System.out.println(isSorted(0 , arr));
} */


// 5. move all 'x' to the end of the String (ex: axbcxxd => abcdxxx)
 
/*public static void moveAllXToEnd(int idx , String str , int count , String newString){
	if(idx == str.length()){
		for(int i=0; i<count; i++){		/ye loop last me 'x' ko lagane ke liye he
			newString += 'x';
		}	
		System.out.println(newString);
		return;
	}
	char currChar = str.charAt(idx);
	if(currChar == 'x'){
	count++;			
	moveAllXToEnd(idx+1 , str , count , newString);
	}
	else{
	newString += currChar;
	moveAllXToEnd(idx+1 , str , count , newString);
	}
}
public static void main(String[] args){
	String str = "axbcxxd";
	moveAllXToEnd(0 , str , 0 , "");
}*/
 

// 6. Remove duplicates in a String (ex: abbccda => abcd)

/*public static void removeDuplicates(String str , int idx , String newString){
	if(idx == str.length()){
		System.out.println(newString);
		return;
	}
	char currChar = str.charAt(idx);
	if(currChar != idx+1){
		newString += currChar; 
		removeDuplicates(str , idx+1 , newString);
	}else{
		removeDuplicates(str , idx+1 , newString);
	}	
}
public static void main(String[] args){
	String str = "abbccda";
	removeDuplicates(str , 0 , "");
}*/


// [IMP] 7. print all the subsequence of a String (ex: "abc" => abc,ab,ac,a,bc,b,c,_)

/*public static void SubSequence(int idx , String str , String newString){
	if(idx == str.length()){
		System.out.println(newString);
		return;
	}
	
	char currChar = str.charAt(idx);
	
	// to be choos
	SubSequence(idx+1 , str , newString + currChar);	//first call, char aana chahe to + kardenge newString me
		
	// not to be choos
	SubSequence(idx+1 , str , newString);			//second call
}
public static void main(String[] args){
	String str = "abc";
	SubSequence(0 , str , ""); 	 
}*/
	


// last Q : print keypad combination. (0: . , 1: abc , 2: def , 3: ghi , 4: jkl , 5: mno , 6: pqrs , 7: tu , 8: vwx , 9: yz)

public static String[] keypad = {"." , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tu" , "vwx" , "yz"};

public static void printComb(String str , int idx , String combination){
	if(idx == str.length()){
		System.out.println(combination);
		return;
	}
	
	char currChar = str.charAt(idx);
	String mapping = keypad[currChar - '0'];
	for(int i=0; i<mapping.length(); i++){
		printComb(str , idx+1 , combination + mapping.charAt(i));
	}
} 
public static void main(String[] args){
	String str = "45";
	printComb(str , 0 , "");
}












































}