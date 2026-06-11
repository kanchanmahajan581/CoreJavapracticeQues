public class ValidateMobile{
    private String mobile;

    public String getMobile(){
        return mobile;
    }

    public void setMobile(String mobile){
        this.mobile = mobile;
        if(mobile.length() < 10){
            throw new RuntimeException("Invalid Mobile Number");
        }
    }

    public static void main(String[] args){
        ValidateMobile vm = new ValidateMobile();
        try{
            vm.setMobile("1236547812");
        }catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }
}