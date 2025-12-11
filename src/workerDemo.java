public class workerDemo {
    public static void main(String[] args) {
        Worker worker = new Worker("6","Anusk", "Bhandari","mr.", 2002,20 );
        System.out.println(worker.calculateWeeklyPay(16));
        worker.displayWeeklyPay(20);
        System.out.println(worker.toCSV());
        System.out.println(worker.toXML());
        System.out.println(worker.toJSON());
    }
}