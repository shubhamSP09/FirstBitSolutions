package AccessSpecifiers.p2;

import AccessSpecifiers.p1.A;

class X extends A {
    void myFunX() {
        A ref = new A();
        ref.myFunA();
    }
}

class  Y {
    void myFunY() {
        A ref = new A();
        ref.myFunA();
    }
}
