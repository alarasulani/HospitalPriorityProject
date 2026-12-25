package hospital;
public class SimulationResult {
    public final String policy; public final int treated; public final double averageWait; public final int maximumWait;
    public final double[] averageByUrgency; public final int[] maximumByUrgency;
    public SimulationResult(String policy, int treated, double averageWait, int maximumWait,
                            double[] averageByUrgency, int[] maximumByUrgency) {
        this.policy=policy; this.treated=treated; this.averageWait=averageWait; this.maximumWait=maximumWait;
        this.averageByUrgency=averageByUrgency; this.maximumByUrgency=maximumByUrgency;
    }
}
