public class Synchronization {

    static class Table {
        synchronized void print(int n) {

            for (int i = 1; i <= 5; i++) {

                System.out.println(n * i);

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) {

        Table table = new Table();

        new Thread(() -> table.print(5)).start();
        new Thread(() -> table.print(100)).start();
    }
}

// Functional interface: Runnable has only one method run() which is implemented in the lambda expression.

// new Thread(new Runnable() { 
// public void run() {
//     table.print(5);

// } }).start();


// Output:
// 5
// 10
// 15
// 20
// 25
// 30
// 40
// 50
// 100
// 200
// 300
// 400
// 500
