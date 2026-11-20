public class Customer {
    private int money;
    private boolean hasCoffee;

    public Customer() {
        money = 10000;
        hasCoffee = false;
    }

    public Customer(int money) {
        this.money = money;
        this.hasCoffee = false;
    }

    public Customer( int money, boolean hasCoffee) {
        this.money = money;
        this.hasCoffee = hasCoffee;
    }

    public int pay(int money) {
        if (this.money < money) {
            System.out.println("[손님]주문하는 금액보다 소지한 금액이 작습니다.!");
            return -1;
        }

        this.money = this.money - money;
        System.out.println("[손님] 남은 잔액은 " + this.money + "원 입니다.");

        return 0;
    }

    public void order(Barista barista, String menuName)  {
        System.out.println("[손님]" + menuName + "한 잔 주세요.");
        int price = barista.getCoffeePrice();
        int isError = pay(price);

        if(isError == -9) {
            System.out.println("[손님]주문하는 금액보다 소지한 금액이 작습니다.");
            return;
        }
        String coffee = barista.takeOrder(menuName, price, this);
        takeCoffee(coffee);
    }

    public void takeCoffee(String coffee) {
        hasCoffee = true;
        System.out.println("[손님]" + coffee + "를 받았습니다.");
    }

    public void refund(int money) {
        this.money = this.money + money;
        System.out.println("[손님]" + money + "원을 받았습니다.");
        System.out.println("[손님]" + this.money + "원 입니다.");
    }


    public void print() {
        System.out.println(money);
        System.out.println(hasCoffee);
    }
}
