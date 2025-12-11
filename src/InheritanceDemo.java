import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {

        Worker worker1 = new Worker("07","Victoria","Chen", "Dr.",1975,45);
        Worker worker2 = new Worker("08","Marcus","Johnson", "Mr.",1988,32);
        Worker worker3 = new Worker("09","Olivia","Garcia", "Ms.",1995,28);
        SalaryWorker salWorker1 = new SalaryWorker("010", "Lucas", "Rodriguez", "Senior Architect", 1980, 38.0, 145000.0);
        SalaryWorker salWorker2 = new SalaryWorker("011", "Isabella", "Lee", "Data Scientist", 1992, 27.0, 110000.0);
        SalaryWorker salWorker3 = new SalaryWorker("012", "Ethan", "Patel", "QA Lead", 1987, 33.0, 105000.0);


        ArrayList<Worker> workerArr = new ArrayList<>();
        workerArr.add(worker1);
        workerArr.add(worker2);
        workerArr.add(worker3);
        ArrayList<Worker> salWorkerArr = new ArrayList<>();
        salWorkerArr.add(salWorker1);
        salWorkerArr.add(salWorker2);
        salWorkerArr.add(salWorker3);

        for (Worker worker: workerArr) {
            System.out.println(worker.toCSV());
        }
        for (Worker salaryWorker: salWorkerArr){
            System.out.println(salaryWorker.toCSV());
        }

        double thisWeekPay = 0.0;
        int maxNameLength = 0;
        for (Worker worker : workerArr) {
            maxNameLength = Math.max(maxNameLength, worker.getFormalName().length());
        }

        maxNameLength += 2;

        String headerFormat = "%-" + maxNameLength + "s %-15s%n";
        String dataFormat = "%-" + maxNameLength + "s $%-14.2f%n";

        for (int week = 1; week < 4; week++) {
            System.out.println("Week: " + week);
            System.out.println("-".repeat(maxNameLength + 15));
            System.out.printf(headerFormat, "Worker", "Weekly Pay");
            System.out.println("-".repeat(maxNameLength + 15));

            for (Worker worker : workerArr) {
                thisWeekPay = switch (week) {
                    case 1, 3 -> (double) worker.calculateWeeklyPay(40);
                    case 2 -> (double) worker.calculateWeeklyPay(50);
                    default -> thisWeekPay;
                };

                System.out.printf(dataFormat,
                        worker.getFormalName(),
                        thisWeekPay);
            }
            System.out.println();
        }
    }

}