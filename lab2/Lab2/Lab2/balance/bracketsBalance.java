/*  CSI2114 Lab 3 - lab3.java
 *  
 *  Class to check balanced brackets in math expressions  
 *
 *  Usage: java bracketsBalance <exp>
 *  
 *  by Jeff Souza
 *
 */

class bracketsBalance {

    private boolean bBalance (String exp){
        char[] single= exp.toCharArray(); 
        ArrayStack s = new ArrayStack();
        int i = 0;
        System.out.println("2");
        while(i < exp.length()){
            switch (single[i]){
            case '[':
                s.push(single[i]);
                break;
            case '(':
                s.push(single[i]);
                break;
            case '{':
                s.push(single[i]);
                break;
            case '<':
                s.push(single[i]);
                break;
            case ']':
                if((char)s.pop() != '['){
                    System.out.println("3");
                    return false;
                }
                break;
            case ')':
                if((char)s.pop() != '('){
                   System.out.println("4"); 
                    return false;
                }
                break;
            case '}':
                if((char)s.pop() != '{'){
                    System.out.println("5");
                    return false;
                }
                break;
            case '>':
                if((char)s.pop() != '<'){
                    System.out.println("6");
                    return false;
                }
                break;
            }
            i++;
        }

        if(!s.isEmpty()){
            System.out.println("7");
            return false;
        }
        System.out.println("8");
        return true;

    }

    public static void main(String[] args) {

        bracketsBalance b = new bracketsBalance();
        boolean result = b.bBalance("<([{a}])<}>>");
        System.out.println("1");
   
        if (result) System.out.println("The expression is balanced."); 
        else        System.out.println("The expression is NOT balanced."); 
    }
}