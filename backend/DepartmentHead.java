package backend;
import java.time.*;
import java.util.*;
import java.nio.file.*;
import java.io.*;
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
            if(email.indexOf(".com") != -1 || email.indexOf(".ir") != -1 || email.indexOf(".org") != -1 || email.indexOf(".net") != -1)return true;
        }else{return false;}
        return true;
    }
    public boolean isUserName(String userName){
        if(userName == null || userName.isBlank() || userName.length() < 3) return false;
        Path path = Paths.get("shopFile/DepartmentHead.txt");
        if(!Files.exists(path)){
            return false;
        }
        try(BufferedReader reader = Files.newBufferedReader(path)){
            String line;
            while((line = reader.readLine()) != null){
                String[] pats = line.split("\\|");
                String tempUserName = pats[0].strip();
                if(userName.equals(tempUserName)){
                    return true;
                }
            }
        }catch(IOException e){
            System.out.println("File not founded");
        }
        return false;
    }
    public boolean isPassword(String userName,String password){
        if(userName == null || userName.isBlank() || userName.length() < 3) return false;
        if(password == null || password.isBlank() || password.length() < 3) return false;
        Path path = Paths.get("shopFile/DepartmentHead.txt");
        if(!Files.exists(path)){
            return false;
        }
        try(BufferedReader reader = Files.newBufferedReader(path)){
            String line;
            while((line = reader.readLine()) != null){
                String[] pats = line.split("\\|");
                String tempUserName = pats[0].strip();
                String tempPassword = pats[1].strip();
                if(userName.equals(tempUserName))
                    if(password.equals(tempPassword))
                        return true;
            }
        }catch(IOException e){
            System.out.println("File not founded");
        }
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
    public String getNameOfTheEducationalGroup(){return nameOfTheEducationalGroup;}
    public String getNationalIDNumber(){return nationalIDNumber;}
    public String getPhoneNumber(){return phoneNumber;}
    public String getEmail(){return email;}
    public String getUserName(){return userName;}
    public String getPassword(){return Decoding(password);}
    public Status getStatus(){return status;}
    public LocalDate getDateOfDismissal(){return dateOfDismissal;}
    public void setFName(String fName){this.fName = fName;}
    public void setLName(String lName){this.lName = lName;}
    public void setStartDateOfTheDepartmentHeadTerm(LocalDateTime startDateOfTheDepartmentHeadTerm){
        this.startDateOfTheDepartmentHeadTerm = startDateOfTheDepartmentHeadTerm;
    }
    public void setNameOfTheEducationalGroup(String nameOfTheEducationalGroup){this.nameOfTheEducationalGroup=nameOfTheEducationalGroup;}
    public void setNationalIDNumber(String nationalIDNumber){this.nationalIDNumber = nationalIDNumber;}
    public void setPhoneNumber(String phoneNumber){this.phoneNumber = phoneNumber;}
    public void setEmail(String email){this.email = email;}
    public void setUserName(String userName){this.userName = userName;}
    private String Cryptography(String password){
        String newPassword = "";
        for(char c : password.toCharArray()){
            newPassword += (char) (8*c - 10);            
        }
        return newPassword;
    }
    private String Decoding(String password){
        String newPassword = "";
        for(char c : password.toCharArray()){
            newPassword += (char) ( c + 10)/8;            
        }
        return newPassword;
    }
    public void setPassword(String password){this.password = Cryptography(password);}
    public void setStatus(Status status){this.status = status;}
    public void setDateOfDismissal(LocalDate dateOfDismissal){this.dateOfDismissal = dateOfDismissal;}
    public static void saveFile(
        String userName,
        String password,
        String fName,String lName, 
        LocalDateTime startDateOfTheDepartmentHeadTerm,
        String nameOfTheEducationalGroup,
        String nationalIDNumber,
        String phoneNumber,
        String email,
        Status status,
        LocalDate dateOfDismissal
        )
        {
            Path path = Paths.get("shopFile/DepartmentHead.txt");
            if(!Files.exists(path)){
                System.out.println("wrong! in fileSaveDepartmentHead!");
                return;
            }
            try{
                BufferedWriter writer = Files.newBufferedWriter(path,StandardOpenOption.APPEND,StandardOpenOption.CREATE);
                writer.write(userName+"|"+password+"|"+fName+"|"+lName+"|"+startDateOfTheDepartmentHeadTerm+"|"
                +nameOfTheEducationalGroup+"|"+nationalIDNumber+"|"+phoneNumber+"|"+
                email+"|"+status+"|"+dateOfDismissal);
                writer.newLine();
                writer.close();
            }catch(IOException e){
                e.printStackTrace();
            }
        }
        public static ArrayList<DepartmentHead> reportDepartmentHead(Status status){
            ArrayList<DepartmentHead> result = new ArrayList<>();
            Path path = Paths.get("shopFile/DepartmentHead.txt");
            if(!Files.exists(path)){
                return result;
            }
            try(BufferedReader reader = Files.newBufferedReader(path)){
                String Line;
                while((Line = reader.readLine()) != null){
                    String[] pats = Line.split("\\|");
                    if(Status.valueOf(pats[9].trim()).equals(status)){
                        String userName = pats[0].trim();
                        String password = pats[1].trim();
                        String fName = pats[2].trim();
                        String lName = pats[3].trim();
                        String startDateOfTheDepartmentHeadTerm = pats[4].trim();
                        String nameOfTheEducationalGroup = pats[5].trim();
                        String nationalIDNumber = pats[6].trim();
                        String phoneNumber = pats[7].trim();
                        String email = pats[8].trim();
                        String statu = pats[9].trim();
                        String dateOfDismissal = pats[10].trim();
                        DepartmentHead dH = new DepartmentHead();
                        dH.setUserName(userName);
                        dH.setPassword(password);
                        dH.setFName(fName);dH.setLName(lName);
                        dH.setStartDateOfTheDepartmentHeadTerm(LocalDateTime.parse(startDateOfTheDepartmentHeadTerm));
                        dH.setNameOfTheEducationalGroup(nameOfTheEducationalGroup);
                        dH.setNationalIDNumber(nationalIDNumber);
                        dH.setPhoneNumber(phoneNumber);
                        dH.setEmail(email);
                        dH.setStatus(Status.valueOf(statu));
                        dH.setDateOfDismissal(LocalDate.parse(dateOfDismissal));
                        result.add(dH);   
                    }
                }
            }catch(IOException e){
                e.printStackTrace();
            }
            return result;
    }
    public boolean updateDepartmentHead(){return false;}
    public static ArrayList<DepartmentHead> findDepartmentHead(String found){
        ArrayList<DepartmentHead> result = new ArrayList<>();
            Path path = Paths.get("shopFile/DepartmentHead.txt");
            if(!Files.exists(path)){
                return result;
            }
            try(BufferedReader reader = Files.newBufferedReader(path)){
                String Line;
                while((Line = reader.readLine()) != null){
                    String[] pats = Line.split("\\|");
                    if(pats[0].contains(found) || pats[2].contains(found) || pats[3].contains(found) || pats[7].contains(found)||pats[8].contains(found)){
                        String userName = pats[0].trim();
                        String password = pats[1].trim();
                        String fName = pats[2].trim();
                        String lName = pats[3].trim();
                        String startDateOfTheDepartmentHeadTerm = pats[4].trim();
                        String nameOfTheEducationalGroup = pats[5].trim();
                        String nationalIDNumber = pats[6].trim();
                        String phoneNumber = pats[7].trim();
                        String email = pats[8].trim();
                        String statu = pats[9].trim();
                        String dateOfDismissal = pats[10].trim();
                        DepartmentHead dH = new DepartmentHead();
                        dH.setUserName(userName);
                        dH.setPassword(password);
                        dH.setFName(fName);dH.setLName(lName);
                        dH.setStartDateOfTheDepartmentHeadTerm(LocalDateTime.parse(startDateOfTheDepartmentHeadTerm));
                        dH.setNameOfTheEducationalGroup(nameOfTheEducationalGroup);
                        dH.setNationalIDNumber(nationalIDNumber);
                        dH.setPhoneNumber(phoneNumber);
                        dH.setEmail(email);
                        dH.setStatus(Status.valueOf(statu));
                        dH.setDateOfDismissal(LocalDate.parse(dateOfDismissal));
                        result.add(dH);   
                    }
                }
            }catch(IOException e){
                e.printStackTrace();
            }
            return result;
    } 
}
