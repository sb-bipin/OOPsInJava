public class Mobile {
    String mobileNo;

    Mobile(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    void call(String callingPersonName) {
        System.out.println("Calling to " + callingPersonName);
    }

    void messages(String messages) {
        System.out.println(messages);
    }

    public static void main(String[] args) {
        Mobile mobile = new Mobile("9805762332");
        mobile.call("Basudev Krishna....");

        Mobile mobile2 = new Mobile("099560025");
        mobile2.messages("Hello World. I am from KTM,Nepal. NIce day. Thank You..!");

    }
}
