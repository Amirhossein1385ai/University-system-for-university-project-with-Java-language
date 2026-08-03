package backend;
import java.time.*;
import java.util.*;
public class DepartmentHead
{
    private String fName;
    private String lName;
    private LocalDateTime startDateOfTheDepartmentHeadTerm;
    private String nameOfTheEducationalGroup;
    private String nationalIDNumber;
    private String phoneNumber;
    private String email;
    private String userName;
    private String password;
    private String againPassword;
    private Status status;
    private LocalDate dateOfDismissal;
    public boolean isName(String name){
        return name == null ? false 
        : name.isBlank() ? false 
        : name.length() < 3 ? false 
        : name.chars().allMatch(Character::isLetter) ? true : false;
    }
    public boolean isNationalIDNumber(String nationalIDNumber){
        if(nationalIDNumber == null && nationalIDNumber.isBlank() && nationalIDNumber.length() != 10 )return false;
        for(char ch : nationalIDNumber.toCharArray())
            if(!Character.isDigit(ch)) return false;
        if(nationalIDNumber.chars().distinct().count() == 1) return false;
        int sum = 0;
        for(int i = 0 ; i < 9 ; i++){
            int digit = nationalIDNumber.charAt(i) - '0';
            sum += digit * (10 - i);
        }
        int a = sum%11;
        if(a < 2){
            return a == nationalIDNumber.charAt(9) - '0';
        }else{
            return (11 - a) == nationalIDNumber.charAt(9) - '0';
        }
    }
    public boolean isPhoneNumber(String phoneNumber){
    return phoneNumber == null ? false 
        : phoneNumber.isBlank() ? false 
        : phoneNumber.length() != 11 ? false
        : !phoneNumber.startsWith("09") ? false
        : phoneNumber.chars().allMatch(Character::isDigit) ? true : false;
    }
    public boolean isEmail(String email){
        if(email == null || email.isBlank()) return false;
        int i1 = email.indexOf("@");
        int j = email.indexOf(".");
        if( i1 == 0 || j == 0 || j == email.length() -1 || i1 == email.length() -1 || email.contains("..")) 
            return false;
        int count = 0;
        for(int i = 0 ; i < email.length() -1 ; i++)
            if(email.charAt(i) == '@') count++;
        if(count == 1){
            if( i1 > j ) return false;
            if(email.indexOf(".com") != -1 || email.indexOf(".ir") != -1 || email.indexOf(".org") != -1 || email.indexOf(".net") != -1)return true;
        }else{return false;}
        return true;
    }
    public boolean isUserName(String userName){
        if(userName == null || userName.isBlank() || userName.length() < 3) return false; 
        
        return false;
    }
    public boolean isPassword(String password){
        if(userName == null || userName.isBlank() || userName.length() < 3) return false;
        
        return false;
    }
    public boolean isStrongerPassword(String password){
        if(password == null || password.isBlank() || password.length() < 8) return false;
        int [] count = {0};
        for(char ch : password.toCharArray()){
            if(Character.isLetter(ch))
                count[0]++;
        }
        for(char ch : password.toCharArray()){
            if(Character.isDigit(ch))
                count[1]++;
        }
        for(char ch : password.toCharArray()){
            if(!Character.isLetterOrDigit(ch))
                count[2]++;
        }
        for(int i : count)
            if( i < 2) return false;
        if(password.contains("1234")) return false;
        return true;
    }
    public boolean isPasswordToAdd(String password , String againPassword){
        return password.equals(againPassword) ? true : false;
    }
    public String getFName(){return fName;}
    public String getLName(){return lName;}
    public LocalDateTime getStartDateOfTheDepartmentHeadTerm(){
        return startDateOfTheDepartmentHeadTerm;
    }
    public String getNationalIDNumber(){return nationalIDNumber;}
    public String getPhoneNumber(){return phoneNumber;}
    public String getEmail(){return email;}
    public String getUserName(){return userName;}
    public String getPassword(){return password;}
    public String getAgainPassword(){return againPassword;}
    public Status getStatus(){return status;}
    public LocalDate getDateOfDismissal(){return dateOfDismissal;}
    public void setFName(String fName){this.fName = fName;}
    public void setLName(String lName){this.lName = lName;}
    public void setStartDateOfTheDepartmentHeadTerm(LocalDateTime startDateOfTheDepartmentHeadTerm){
        this.startDateOfTheDepartmentHeadTerm = startDateOfTheDepartmentHeadTerm;
    }
    public void setNationalIDNumber(String nationalIDNumber){this.nationalIDNumber = nationalIDNumber;}
    public void setPhoneNumber(String phoneNumber){this.phoneNumber = phoneNumber;}
    public void setEmail(String email){this.email = email;}
    public void setUserName(String userName){this.userName = userName;}
    public void setPassword(String password){this.password = password;}
    public void setAgainPassword(String againPassword){this.againPassword = againPassword;}
    public void setStatus(Status status){this.status = status;}
    public static void saveFile(
        String userName,
        String password,
        String fName,String lName, 
        LocalDateTime startDateOfTheDepartmentHeadTerm,
        String nameOfTheEducationalGroup,
        String nationalIDNumber,
        String phoneNumber,
        String email
        )
        {
        
        }
    public static ArrayList<DepartmentHead> reportDepartmentHead(String status){}
    public boolean updateDepartmentHead(){}
}
