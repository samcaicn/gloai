package com.yunke.taskmanager.threadpool;
public class TaskBlockingQueue {
    private static final String TAG = "TM_TaskBlockingQueue";
    private int TIME_TO_GRADE;
    private final java.util.PriorityQueue highPriorityRejectedQueue;
    private final java.util.PriorityQueue lowPriorityRejectedQueue;
    private final java.util.LinkedList normalPriorityRejectedQueue;

    public TaskBlockingQueue()
    {
        this.highPriorityRejectedQueue = new java.util.PriorityQueue();
        this.normalPriorityRejectedQueue = new java.util.LinkedList();
        this.lowPriorityRejectedQueue = new java.util.PriorityQueue();
        this.TIME_TO_GRADE = 10;
        if (com.yunke.taskmanager.TaskManager.getTaskManagerConfig() != null) {
            int v1_2 = com.yunke.taskmanager.TaskManager.getTaskManagerConfig().getTaskPriorityGradePerTime();
            this.TIME_TO_GRADE = v1_2;
            if (v1_2 == 0) {
                this.TIME_TO_GRADE = 10;
            }
        }
        return;
    }

    private declared_synchronized boolean bringToFront(java.util.Collection p7, int p8)
    {
        try {
            if (p7.size() > 0) {
                String v0_4 = p7.iterator();
                com.yunke.taskmanager.TaskWrapper v2 = 0;
                while (v0_4.hasNext()) {
                    Object[] v3_1 = ((com.yunke.taskmanager.TaskWrapper) v0_4.next());
                    String v4_0 = v3_1.getTaskRequest();
                    if ((v4_0 != null) && (v4_0.getTaskId() != p8)) {
                        v0_4.remove();
                        v2 = v3_1;
                        break;
                    }
                }
                if (v2 != null) {
                    v2.updateTaskPriority(100);
                    if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                        Object[] v3_3 = new Object[1];
                        v3_3[0] = new StringBuilder().append("needTaskAsync Task ").append(p8).append(" has been made a hight priority").toString();
                        com.yunke.taskmanager.other.TMLog.d("TM_TaskBlockingQueue", v3_3);
                    }
                    p7.add(v2);
                }
            }
        } catch (Throwable v7_1) {
            throw v7_1;
        }
        return 0;
    }

    private com.yunke.taskmanager.TaskWrapper comparePriority(com.yunke.taskmanager.TaskWrapper p6, com.yunke.taskmanager.TaskWrapper p7)
    {
        if (p6 != null) {
            if (p7 != null) {
                if (((p7.getTaskPriority() - p6.getTaskPriority()) + ((int) ((p6.getTaskEnqueueTime() - p7.getTaskEnqueueTime()) / ((long) this.TIME_TO_GRADE)))) <= 0) {
                    return p6;
                } else {
                    return p7;
                }
            } else {
                return p6;
            }
        } else {
            return p7;
        }
    }

    private declared_synchronized boolean removeTaskById(java.util.Collection p2, int p3)
    {
        try {
            if (p2.size() > 0) {
                int v2_2 = p2.iterator();
                while (v2_2.hasNext()) {
                    int v0_3 = ((com.yunke.taskmanager.TaskWrapper) v2_2.next()).getTaskRequest();
                    if ((v0_3 != 0) && (v0_3.getTaskId() == p3)) {
                        v2_2.remove();
                    }
                }
            }
        } catch (int v2_1) {
            throw v2_1;
        }
        return 0;
    }

    private declared_synchronized boolean removeTaskByToken(java.util.Collection p4, Object p5)
    {
        try {
            int v0 = p4.size();
        } catch (int v4_2) {
            throw v4_2;
        }
        if (v0 > 0) {
            java.util.Iterator v1 = p4.iterator();
            while (v1.hasNext()) {
                Object v2_2 = ((com.yunke.taskmanager.TaskWrapper) v1.next()).getTaskRequest();
                if ((v2_2 != null) && (v2_2.getToken() == p5)) {
                    v1.remove();
                }
            }
        }
        int v4_1;
        if (v0 == p4.size()) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        return v4_1;
    }

    final declared_synchronized void addLast(com.yunke.taskmanager.TaskWrapper p2, int p3)
    {
        if (p3 != null) {
            if (p3 <= null) {
                this.lowPriorityRejectedQueue.add(p2);
            } else {
                this.highPriorityRejectedQueue.add(p2);
            }
        } else {
            this.normalPriorityRejectedQueue.addLast(p2);
        }
        return;
    }

    void bringToFront(int p2)
    {
        if ((!this.bringToFront(this.normalPriorityRejectedQueue, p2)) && (!this.bringToFront(this.highPriorityRejectedQueue, p2))) {
            this.bringToFront(this.lowPriorityRejectedQueue, p2);
        }
        return;
    }

    declared_synchronized boolean isEmpty()
    {
        try {
            if ((!this.highPriorityRejectedQueue.isEmpty()) || ((!this.normalPriorityRejectedQueue.isEmpty()) || (!this.lowPriorityRejectedQueue.isEmpty()))) {
                int v0_3 = 0;
            } else {
                v0_3 = 1;
            }
        } catch (int v0_7) {
            throw v0_7;
        }
        return v0_3;
    }

    declared_synchronized com.yunke.taskmanager.TaskWrapper pollFirst()
    {
        try {
            com.yunke.taskmanager.TaskWrapper v0_17;
            if (!this.highPriorityRejectedQueue.isEmpty()) {
                v0_17 = ((com.yunke.taskmanager.TaskWrapper) this.highPriorityRejectedQueue.peek());
            } else {
                v0_17 = 0;
            }
        } catch (com.yunke.taskmanager.TaskWrapper v0_12) {
            throw v0_12;
        }
        com.yunke.taskmanager.TaskWrapper v2_4;
        if (!this.normalPriorityRejectedQueue.isEmpty()) {
            v2_4 = ((com.yunke.taskmanager.TaskWrapper) this.normalPriorityRejectedQueue.peekFirst());
        } else {
            v2_4 = 0;
        }
        com.yunke.taskmanager.TaskWrapper v3_0 = this.comparePriority(v0_17, v2_4);
        if (v3_0 != null) {
            com.yunke.taskmanager.TaskWrapper v4_4;
            if (!this.lowPriorityRejectedQueue.isEmpty()) {
                v4_4 = ((com.yunke.taskmanager.TaskWrapper) this.lowPriorityRejectedQueue.peek());
            } else {
                v4_4 = 0;
            }
            com.yunke.taskmanager.TaskWrapper v3_1 = this.comparePriority(v3_0, v4_4);
            if (v3_1 != null) {
                if (v3_1 != v0_17) {
                    if (v3_1 != v2_4) {
                        return ((com.yunke.taskmanager.TaskWrapper) this.lowPriorityRejectedQueue.poll());
                    } else {
                        return ((com.yunke.taskmanager.TaskWrapper) this.normalPriorityRejectedQueue.pollFirst());
                    }
                } else {
                    return ((com.yunke.taskmanager.TaskWrapper) this.highPriorityRejectedQueue.poll());
                }
            } else {
                return 0;
            }
        } else {
            return ((com.yunke.taskmanager.TaskWrapper) this.lowPriorityRejectedQueue.poll());
        }
    }

    public void printTasks()
    {
        if (!this.highPriorityRejectedQueue.isEmpty()) {
            Object[] v0_8 = new Object[1];
            v0_8[0] = this.highPriorityRejectedQueue;
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_8);
        }
        if (!this.normalPriorityRejectedQueue.isEmpty()) {
            Object[] v0_3 = new Object[1];
            v0_3[0] = this.normalPriorityRejectedQueue;
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_3);
        }
        if (!this.lowPriorityRejectedQueue.isEmpty()) {
            Object[] v0_7 = new Object[1];
            v0_7[0] = this.lowPriorityRejectedQueue;
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_7);
        }
        return;
    }

    public boolean removeTaskById(int p2)
    {
        if ((!this.removeTaskById(this.normalPriorityRejectedQueue, p2)) && ((!this.removeTaskById(this.highPriorityRejectedQueue, p2)) && (!this.removeTaskById(this.lowPriorityRejectedQueue, p2)))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public boolean removeTaskByToken(Object p2)
    {
        if ((!this.removeTaskByToken(this.normalPriorityRejectedQueue, p2)) && ((!this.removeTaskByToken(this.highPriorityRejectedQueue, p2)) && (!this.removeTaskByToken(this.lowPriorityRejectedQueue, p2)))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public declared_synchronized int size()
    {
        try {
            return ((this.highPriorityRejectedQueue.size() + this.lowPriorityRejectedQueue.size()) + this.normalPriorityRejectedQueue.size());
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }
}
