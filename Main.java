public class Main {
    public static void main(String[] args) {
        System.out.println("=== Cloud Infrastructure Setup Test ===\n");

        // 1. Call DatacenterConfig.printSop()
        DatacenterConfig.printSop();
        System.out.println();

        // 2. Instantiate a ComputeNode and a DatabaseNode
        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("D-01", 500);

        // 3. Call togglePower() on both nodes
        System.out.println("--- Toggling Power ---");
        node1.togglePower();
        node2.togglePower();
        System.out.println();

        // 4. Call allocateMemory(32) on both nodes
        System.out.println("--- Allocating Memory ---");
        node1.allocateMemory(32);
        node2.allocateMemory(32);
        System.out.println();

        // 5. Print the results of generateHealthReport() for both
        System.out.println("--- Health Reports ---");
        System.out.println(node1.generateHealthReport());
        System.out.println(node2.generateHealthReport());
        System.out.println();

        // Optional Challenge: Polymorphism
        System.out.println("--- Polymorphism Demonstration (Optional Challenge) ---");
        CloudResource[] resources = { node1, node2 };
        for (CloudResource resource : resources) {
            System.out.println("Resource ID: " + resource.resourceId);
            System.out.println("Health Report: " + resource.generateHealthReport());
            System.out.println("Uptime: " + resource.getUptime() + " hours");
            System.out.println();
        }
    }
}
