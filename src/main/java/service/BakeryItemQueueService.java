package service;

import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashSet;
import model.BakingJob;

public class BakeryItemQueueService {
	
	private static HashMap<Integer, Queue<BakingJob>> userBakingQueue;
	
	public BakeryItemQueueService() {
		if (userBakingQueue == null)
			userBakingQueue = new HashMap<>();
	}
	
	public void enqueueBakingJob(int userId, BakingJob job) {
	    Queue<BakingJob> queue = getUserBakingQueueOrCreate(userId);

	    if (queue.isEmpty()) {
	        job.setStartTime(System.currentTimeMillis());
	    }

	    queue.add(job);
	}
	
	public Queue<BakingJob> getUserBakingQueueOrCreate(int userId) {
		Queue<BakingJob> queue = userBakingQueue.get(userId);
		if (queue == null) {
			queue = new LinkedList<>();
			userBakingQueue.put(userId, queue);
		}
		return queue;
	}
	
	public Queue<BakingJob> getUserQueueCopy(int userId) {
		Queue<BakingJob> original = userBakingQueue.get(userId);

        if (original == null) {
            return new LinkedList<>();
        }

        return new LinkedList<>(original); 
    }
	
	public void cancelBakingJob(int userId, int jobId) {

	    Queue<BakingJob> queue = userBakingQueue.get(userId);
	    if (queue == null || queue.isEmpty()) {
	        return;
	    }

	    BakingJob head = queue.peek();

	    if (head != null && head.getJobId() == jobId) {

	        queue.poll();

	        BakingJob next = queue.peek();
	        if (next != null) {
	            next.setStartTime(System.currentTimeMillis());
	        }

	        if (queue.isEmpty()) {
	            userBakingQueue.remove(userId);
	        }

	        return;
	    }

	  
	    Queue<BakingJob> updatedQueue = new LinkedList<>();

	    while (!queue.isEmpty()) {
	        BakingJob currentJob = queue.poll();

	        if (currentJob.getJobId() != jobId) {
	            updatedQueue.add(currentJob);
	        }
	    }

	    userBakingQueue.put(userId, updatedQueue);
	}
	
	public void completeBakingJob(int userId, int jobId) {
	    Queue<BakingJob> queue = userBakingQueue.get(userId);
	    if (queue == null || queue.isEmpty()) return;

	    BakingJob head = queue.peek();
	    if (head == null || head.getJobId() != jobId) return;

	    BakingJob completedJob = queue.poll();
	    BakeryShopItemService shopService =
	            new BakeryShopItemService(userId);

	    shopService.addSingleBakedItem(userId, completedJob);

	    BakingJob next = queue.peek();
	    if (next != null) {
	        next.setStartTime(System.currentTimeMillis());
	    }

	    if (queue.isEmpty()) {
	        userBakingQueue.remove(userId);
	    }
	    
	}
	
	public void processHeadJob(int userId) {
	    Queue<BakingJob> queue = userBakingQueue.get(userId);
	    if (queue == null || queue.isEmpty()) return;

	    BakingJob head = queue.peek();
	    if (head == null || head.getStartTime() == -1) return; 

	   
	    long elapsed = (System.currentTimeMillis() - head.getStartTime()) / 1000;

	    if (elapsed >= head.getBakingTime()) {
	        completeBakingJob(userId, head.getJobId());
	    }
	}

	public HashSet<Integer> getAllUserIds() {
	    return new HashSet<>(userBakingQueue.keySet());
	}

}