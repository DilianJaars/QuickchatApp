
package com.dilianquickchatapp;
public class Login {
    String username,password,cellphone,firstName,lastName;
    public Login(String firstName,String lastName,String username,String password,String cellphone){
        this.firstName=firstName; this.lastName=lastName; this.username=username; this.password=password; this.cellphone=cellphone;
    }
    public boolean checkUserName(){ return username.contains("_") && username.length()<=5; }
    public boolean checkPasswordComplexity(){
        if(password.length()<8) return false;
        boolean c=false,n=false,s=false;
        for(char ch:password.toCharArray()){ if(Character.isUpperCase(ch)) c=true; if(Character.isDigit(ch)) n=true; if(!Character.isLetterOrDigit(ch)) s=true; }
        return c&&n&&s;
    }
    public boolean checkCellPhoneNumber(){ return cellphone.matches("^\\+27[0-9]{9}$"); }
}
