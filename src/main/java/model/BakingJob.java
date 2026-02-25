package model;

public class BakingJob {

    private static int counter = 1;

    private int jobId;
    private int bakeryItemId;
    private String bakeryItemName;
    private int bakingTime;
    private long startTime;
    private double sellingPrice;

    public BakingJob(int bakeryItemId, String bakeryItemName, int bakingTime, double sellingPrice) {
        this.jobId = counter++;
        this.bakeryItemId = bakeryItemId;
        this.bakeryItemName = bakeryItemName;
        this.bakingTime = bakingTime;
        this.startTime = -1;
        this.sellingPrice = sellingPrice;
    }

    public int getJobId() { return jobId; }
    public int getBakeryItemId() { return bakeryItemId; }
    public String getBakeryItemName() { return bakeryItemName; }
    public int getBakingTime() { return bakingTime; }
    public long getStartTime() { return startTime; }
    public double getSellingPrice() { return sellingPrice; }
    
    public void setStartTime(long startTime) { this.startTime = startTime; }

}