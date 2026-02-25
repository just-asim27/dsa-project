package util; 

import service.BakeryItemQueueService;

public class BakingQueueProcessor implements Runnable {

    private BakeryItemQueueService queueService;

    public BakingQueueProcessor(BakeryItemQueueService service) {
        this.queueService = service;
    }

    @Override
    public void run() {
        while (true) {
            try {
            		for (Integer userId : queueService.getAllUserIds()) {
            	    queueService.processHeadJob(userId);
            	}
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("BakingQueueProcessor stopped.");
                break;
            }
        }
    }
}
