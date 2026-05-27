public class ComputeNode extends CloudResource {
    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    @Override
    public String generateHealthReport() {
        return isActive ? "Healthy" : "Unhealthy";
    }

    @Override
    public int getUptime() {
        return 24;
    }
}
