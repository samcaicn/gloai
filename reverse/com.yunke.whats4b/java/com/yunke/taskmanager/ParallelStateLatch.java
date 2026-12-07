package com.yunke.taskmanager;
 class ParallelStateLatch {
    private com.yunke.taskmanager.Task[] mTasks;
    private int size;
    private java.util.concurrent.CountDownLatch syncLatch;

    ParallelStateLatch(com.yunke.taskmanager.Task[] p3)
    {
        java.util.concurrent.CountDownLatch v0_0;
        if (p3 != null) {
            v0_0 = p3.length;
        } else {
            v0_0 = 0;
        }
        this.size = v0_0;
        this.syncLatch = new java.util.concurrent.CountDownLatch(this.size);
        this.mTasks = p3;
        return;
    }

    int compareAndSetState(int p2, int p3)
    {
        int v2_2 = this.mTasks[p2].compareAndSetState(p3);
        if (p3 == 4) {
            this.syncLatch.countDown();
        }
        return v2_2;
    }

    int getIdleTaskAndCancel()
    {
        int v1 = 1;
        if (this.size > 1) {
            while (v1 < this.size) {
                if ((this.mTasks[v1].taskState != 0) || (this.mTasks[v1].compareAndSetState(2) >= 0)) {
                    v1++;
                } else {
                    return v1;
                }
            }
        }
        return -1;
    }

    boolean isAllTaskFinished()
    {
        int v0_3;
        if (this.syncLatch.getCount() != 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    void onTaskFinished(int p1)
    {
        this.syncLatch.countDown();
        return;
    }

    public String toString()
    {
        String v0_0 = this.size;
        int v1_0 = 0;
        if (v0_0 <= 1) {
            if (v0_0 != 1) {
                return new StringBuilder().append(" []").append(System.identityHashCode(this)).toString();
            } else {
                return new StringBuilder().append(this.mTasks[0].taskState).append(" ").append(System.identityHashCode(this)).toString();
            }
        } else {
            String v0_10 = new StringBuilder();
            v0_10.append(91);
            while (v1_0 < this.size) {
                int v3 = (v1_0 + 1);
                v0_10.append(this.mTasks[v1_0].taskState);
                v0_10.append(32);
                v1_0 = v3;
            }
            v0_10.append(93);
            v0_10.append(System.identityHashCode(this));
            return v0_10.toString();
        }
    }

    void waitForUnfinished(int p4)
    {
        if (p4 >= null) {
            this.syncLatch.await(((long) p4), java.util.concurrent.TimeUnit.MILLISECONDS);
        } else {
            try {
                this.syncLatch.await();
            } catch (InterruptedException v4_3) {
                com.yunke.taskmanager.other.ExceptionUtils.printStackTrace(v4_3);
            }
        }
        return;
    }
}
