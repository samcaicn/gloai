package com.yunke.taskmanager.threadpool;
public class PendingTaskQueue implements com.yunke.taskmanager.threadpool.ITaskQueue {
    private com.yunke.taskmanager.threadpool.TaskBlockingQueue rejectedQueue;
    private android.os.Handler workHandler;

    public PendingTaskQueue(android.os.Handler p2)
    {
        this.rejectedQueue = new com.yunke.taskmanager.threadpool.TaskBlockingQueue();
        this.workHandler = p2;
        return;
    }

    public Runnable dequeue(int p1)
    {
        return this.rejectedQueue.pollFirst();
    }

    public int getQueueState()
    {
        int v0_2 = this.rejectedQueue.size();
        if (v0_2 >= 1) {
            if (v0_2 >= 3) {
                if (v0_2 <= 100) {
                    return 2;
                } else {
                    return 3;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public void offer(com.yunke.taskmanager.TaskWrapper p2, int p3)
    {
        this.rejectedQueue.addLast(p2, p3);
        this.workHandler.post(new com.yunke.taskmanager.threadpool.PendingTaskQueue$1(this));
        return;
    }

    public void printTasks()
    {
        this.rejectedQueue.printTasks();
        return;
    }

    public boolean removeTaskById(int p2)
    {
        return this.rejectedQueue.removeTaskById(p2);
    }

    public boolean removeTaskByToken(Object p2)
    {
        return this.rejectedQueue.removeTaskByToken(p2);
    }

    public int size()
    {
        return this.rejectedQueue.size();
    }
}
