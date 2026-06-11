public class Productprice{
    private int price;

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price=price;
        if(price <= 0){
            throw new IllegalArgumentException("Invalid Price");
        }
    }

    public static void main(String[]args){
        Productprice p=new Productprice();
       
            try{
                p.setPrice(0);
                System.out.println("Price":+p.getPrice());
                
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        
    }
}