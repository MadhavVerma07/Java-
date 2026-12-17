class problem02{
    public class Calculate{

        public Calculate( int a , int b  ) {
            IO.print(a + b );
        }
        public Calculate(double a , double b ){
            IO.println(a + b);
        }
        public Calculate(long a, long b ){
            IO.println(a+b);
        }
        public Calculate(int a , double b ){
            IO.println(a+b);
        }
        
    }

    void main(){
        Calculate calculate = new Calculate(10,20.3);
    }
}