class Main {
    static void main(String[] args) {
        try{
            Integer a = Integer.parseInt(args[0]);
            Integer b = Integer.parseInt(args[1]);
            System.out.println(a/b);

            int age = 17;
            if(age < 18) {
                throw new ArithmeticException("Not eligible");
            }

        }finally {
            System.out.println("Ye to hoga hi....");
        }
    }
}