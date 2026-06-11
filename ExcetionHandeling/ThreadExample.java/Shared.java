public class Shared{
    int data;
    boolean available=false;

    synchronized void product(int value) throws Exception{
        while(availble){
            wait();
            data=value;
            available=true;

            System.out.println("Products :"+value);
            notify();
        }
        synchronized void consume()throws Exception{
            while(!avaliable){
                wait();
                System.out.println("Consumed"+data);
                availble=false;
                notify();
            }
        }
        public class Main{
            public static void main(){
                Shared s=new Shared();
                Thread producer=new Thread(()->{
                    try{
                        for(int i=1; i<=10; i++){
                            s.produce(i);
                        }
                    }
                    catch(Exception e){ }
                });
                Thread Consumer=new Thread(()->{
                    try{
                        for(int i=1; i<=10; i++){
                            d.consum();
                        }
                    }catch(Exception e){}
                });
                producer.start();
                consumer.start();
            }
        }
    }
}