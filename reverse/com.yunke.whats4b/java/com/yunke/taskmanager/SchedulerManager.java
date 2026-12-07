package com.yunke.taskmanager;
 class SchedulerManager {
    private static final String TAG = "TManager_SchedulerManager";
    private com.yunke.taskmanager.iface.ITaskExecutor executor;
    private com.yunke.taskmanager.other.IdleScheduler idleScheduler;
    private com.yunke.taskmanager.impl.model.TaskContainer taskContainer;
    private android.os.Handler workHandler;

    public SchedulerManager(com.yunke.taskmanager.TaskManager p1)
    {
        com.yunke.taskmanager.other.IdleScheduler v1_3 = p1.getTaskExecutor();
        this.executor = v1_3;
        this.workHandler = v1_3.getWorkHandler();
        this.taskContainer = com.yunke.taskmanager.impl.model.TaskContainer.getInstance();
        this.idleScheduler = new com.yunke.taskmanager.other.IdleScheduler();
        return;
    }

    static synthetic com.yunke.taskmanager.impl.model.TaskContainer access$000(com.yunke.taskmanager.SchedulerManager p0)
    {
        return p0.taskContainer;
    }

    static synthetic void access$100(com.yunke.taskmanager.SchedulerManager p0, com.yunke.taskmanager.Task p1, boolean p2)
    {
        p0.doTask(p1, p2);
        return;
    }

    static synthetic void access$200(com.yunke.taskmanager.SchedulerManager p0, java.util.LinkedList p1, int p2, boolean p3)
    {
        p0.checkTaskUnFinished(p1, p2, p3);
        return;
    }

    static synthetic void access$300(com.yunke.taskmanager.SchedulerManager p0, com.yunke.taskmanager.Task p1)
    {
        p0.directRunTask(p1);
        return;
    }

    private void checkTaskUnFinished(java.util.LinkedList p6, int p7, boolean p8)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        v0_1.add(Integer.valueOf(p7));
        while (!v0_1.isEmpty()) {
            com.yunke.taskmanager.Task v7_3 = ((Integer) v0_1.pollFirst()).intValue();
            if (!com.yunke.taskmanager.TaskRecorder.isTaskFinished(v7_3)) {
                com.yunke.taskmanager.Task v7_4 = this.getTaskInfoByTaskId(v7_3, p8);
                if (v7_4 != null) {
                    if (v7_4.hasDependantTasks()) {
                        int[] v1_2 = v7_4.getDependantTaskIds();
                        if (v1_2 != null) {
                            int v2 = v1_2.length;
                            int v3 = 0;
                            while (v3 < v2) {
                                v0_1.addLast(Integer.valueOf(v1_2[v3]));
                                v3++;
                            }
                        }
                    }
                    p6.addFirst(v7_4);
                }
            }
        }
        return;
    }

    private void directRunTask(com.yunke.taskmanager.Task p4)
    {
        p4.doBeforeTask();
        Object[] v0_1 = new Object[5];
        v0_1[0] = "cancelAndSync do ";
        v0_1[1] = p4.getName();
        v0_1[2] = Integer.valueOf(p4.getTaskId());
        v0_1[3] = " at ";
        v0_1[4] = Long.valueOf(System.currentTimeMillis());
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_1);
        p4.doTask();
        p4.doAfterTask();
        return;
    }

    private void doTask(com.yunke.taskmanager.Task p6, boolean p7)
    {
        if (!this.taskContainer.enqueueSerialTask(p6)) {
            int v2 = 0;
            if (!p6.hasDependantTasks()) {
                if ((p7 == null) && (!p6.isIdleRunEnabled())) {
                    com.yunke.taskmanager.TaskRecorder.enqueue(p6);
                    com.yunke.taskmanager.TaskWrapper.obtain(p6).setExecutor(this.executor);
                } else {
                    if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                        com.yunke.taskmanager.impl.model.TaskContainer v7_4 = new Object[1];
                        v7_4[0] = new StringBuilder().append("doTask add pending task ").append(p6).toString();
                        com.yunke.taskmanager.other.TMLog.e("TManager_SchedulerManager", v7_4);
                    }
                    if (p6.mRunningThread.isRunningInUIThread()) {
                        this.idleScheduler.increase();
                        p6.setIdleScheduler(this.idleScheduler);
                    }
                    this.taskContainer.add(p6);
                }
            } else {
                this.taskContainer.add(p6);
                com.yunke.taskmanager.impl.model.TaskContainer v7_11 = p6.getDependantTaskIds();
                if ((v7_11 == null) || (p6 == null)) {
                    com.yunke.taskmanager.impl.model.TaskContainer v7_12 = new Object[1];
                    v7_12[0] = "there might have bugs :  has dependantTasks , but has no ids";
                    com.yunke.taskmanager.other.TMLog.e("TManager_SchedulerManager", v7_12);
                    com.yunke.taskmanager.TaskWrapper.obtain(p6).setExecutor(this.executor);
                } else {
                    String v0_9 = v7_11.length;
                    while (v2 < v0_9) {
                        com.yunke.taskmanager.impl.model.TaskContainer v1_1 = v7_11[v2];
                        if (v1_1 > 1342177280) {
                            if ((com.yunke.taskmanager.other.TMLog.isDebug()) && (p6.getTaskId() > 1879048192)) {
                                this.testRecursiveDependency(p6, v1_1);
                            }
                            com.yunke.taskmanager.TaskRecorder.addSuccessorForTask(p6, v1_1);
                        }
                        v2++;
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    private com.yunke.taskmanager.Task getTaskInfoByTaskId(int p2, boolean p3)
    {
        com.yunke.taskmanager.Task v0_1 = this.taskContainer.findTaskById(p2);
        if ((v0_1 == null) && (p3)) {
            v0_1 = com.yunke.taskmanager.TaskRecorder.findTaskById(p2);
        }
        return v0_1;
    }

    private void testRecursiveDependency(com.yunke.taskmanager.Task p12, int p13)
    {
        String v0_1 = new java.util.LinkedList();
        java.util.LinkedList v1_1 = new java.util.LinkedList();
        java.util.LinkedList v2_1 = new java.util.LinkedList();
        java.util.LinkedList v3_1 = new java.util.LinkedList();
        v0_1.addLast(Integer.valueOf(p12.getTaskId()));
        v2_1.add(Integer.valueOf(-1));
        v3_1.add(p12.getName());
        v1_1.add(new com.yunke.taskmanager.SchedulerManager$TNode(-1, p13));
        while (!v1_1.isEmpty()) {
            RuntimeException v12_10 = ((com.yunke.taskmanager.SchedulerManager$TNode) v1_1.pollFirst());
            String v13_2 = v12_10.taskId;
            RuntimeException v12_4 = v12_10.preIndex;
            int v4_4 = this.getTaskInfoByTaskId(v13_2, 1);
            if ((v4_4 != 0) && (v4_4.hasDependantTasks())) {
                if (v0_1.contains(Integer.valueOf(v13_2))) {
                    int v5_5 = new StringBuilder();
                    v5_5.append(new StringBuilder().append("Task ").append(v4_4.getName()).toString());
                    v5_5.append(new StringBuilder().append(" id ").append(v4_4.getTaskId()).toString());
                    v5_5.append(" -> ");
                    while (v12_4 >= null) {
                        String v8_1 = ((String) v3_1.get(v12_4));
                        int v9_2 = ((Integer) v0_1.get(v12_4)).intValue();
                        v5_5.append(new StringBuilder().append("Task ").append(v8_1).toString());
                        v5_5.append(new StringBuilder().append("id ").append(v9_2).toString());
                        v5_5.append(" -> ");
                        v12_4 = ((Integer) v2_1.get(v12_4)).intValue();
                    }
                    if (com.yunke.taskmanager.TaskManager.isDebugCrashEnabled()) {
                        throw new RuntimeException(new StringBuilder().append(" detected recursive dependency for Task : ").append(v5_5.toString()).toString());
                    }
                }
                int v5_6 = v0_1.size();
                v0_1.addLast(Integer.valueOf(v13_2));
                v3_1.add(v4_4.getName());
                v2_1.add(Integer.valueOf(v12_4));
                RuntimeException v12_1 = v4_4.getDependantTaskIds();
                if (v12_1 != null) {
                    String v13_1 = v12_1.length;
                    int v4_0 = 0;
                    while (v4_0 < v13_1) {
                        v1_1.add(new com.yunke.taskmanager.SchedulerManager$TNode(v5_6, v12_1[v4_0]));
                        v4_0++;
                    }
                }
            }
        }
        return;
    }

    private boolean waitForTaskRun(com.yunke.taskmanager.Task p10, int p11, boolean p12)
    {
        int v1_0 = new Object[1];
        v1_0[0] = new StringBuilder().append(p10.getTaskId()).append(" wait for task to run ").toString();
        com.yunke.taskmanager.other.TMLog.e("TManager_SchedulerManager", v1_0);
        Object[] v2_3 = new Object[5];
        v2_3[0] = " wait[";
        v2_3[1] = p10.getName();
        v2_3[2] = Integer.valueOf(p10.getTaskId());
        v2_3[3] = " at ";
        v2_3[4] = Long.valueOf(System.currentTimeMillis());
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v2_3);
        boolean v11_1 = p10.waitFor(p11);
        Object[] v2_7 = new Object[7];
        v2_7[0] = "wait] ";
        v2_7[1] = p10.getName();
        v2_7[2] = Integer.valueOf(p10.getTaskId());
        v2_7[3] = " with result ";
        v2_7[4] = Boolean.valueOf(v11_1);
        v2_7[5] = " at ";
        v2_7[6] = Long.valueOf(System.currentTimeMillis());
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v2_7);
        if ((v11_1) && (p12)) {
            p10.resetRunCount();
            this.directRunTask(p10);
        }
        return v11_1;
    }

    boolean cancelAndSync(com.yunke.taskmanager.iface.ITaskExecutor p6, com.yunke.taskmanager.Task p7, int p8, boolean p9)
    {
        com.yunke.taskmanager.SchedulerManager$3 v0_0 = p7.compareAndSetState(2);
        if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
            int v1_3 = new Object[1];
            v1_3[0] = new StringBuilder().append("cancelAndSync").append(v0_0).append(" ").append(p7.getName()).toString();
            com.yunke.taskmanager.other.TMLog.d("TManager_SchedulerManager", v1_3);
        }
        if (v0_0 >= null) {
            if (v0_0 != 4) {
                if (v0_0 == 2) {
                    return this.waitForTaskRun(p7, p8, p9);
                }
            } else {
                return 0;
            }
        } else {
            boolean v6_2 = p7.getRunningThread();
            if (!v6_2.isRunningThreadCorrect()) {
                if (!v6_2.isRunningInUIThread()) {
                    this.directRunTask(p7);
                } else {
                    com.yunke.taskmanager.TM.getMainHandler().post(new com.yunke.taskmanager.SchedulerManager$3(this, p7));
                    p7.postUI();
                    return this.waitForTaskRun(p7, p8, p9);
                }
            } else {
                this.directRunTask(p7);
            }
        }
        return 0;
    }

    public void cancelTask(int p2)
    {
        if ((!com.yunke.taskmanager.TaskRecorder.isTaskFinished(p2)) && ((!this.taskContainer.cancelTaskByTaskId(p2)) && (com.yunke.taskmanager.TaskRecorder.cancelTaskByTaskId(p2)))) {
            this.executor.removeTask(p2);
        }
        return;
    }

    public boolean cancelTaskByToken(Object p3)
    {
        int v0_1 = this.taskContainer.cancelTaskByToken(p3);
        if (com.yunke.taskmanager.TaskRecorder.cancelTaskByToken(p3)) {
            this.executor.removeTaskByToken(p3);
            v0_1 = 1;
        }
        return v0_1;
    }

    public boolean isTaskRegistered(int p2)
    {
        com.yunke.taskmanager.Task v0_1 = this.taskContainer.findTaskById(p2);
        if (v0_1 == null) {
            v0_1 = com.yunke.taskmanager.TaskRecorder.findTaskById(p2);
        }
        if (v0_1 != null) {
            return 1;
        } else {
            return com.yunke.taskmanager.TaskRecorder.isTaskFinished(p2);
        }
    }

    public void needTaskAsync(int p3)
    {
        this.executor.workPostDelay(new com.yunke.taskmanager.SchedulerManager$2(this, p3), 0);
        return;
    }

    public void needTaskSync(int p6, int p7, boolean p8)
    {
        if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
            java.util.LinkedList v0_4 = new Object[1];
            v0_4[0] = new StringBuilder().append(p6).append("needTaskSync called ").append(p6).toString();
            com.yunke.taskmanager.other.TMLog.d("TManager_SchedulerManager", v0_4);
        }
        if (!com.yunke.taskmanager.TaskRecorder.isTaskFinishedNoSync(p6)) {
            java.util.LinkedList v0_3 = new java.util.LinkedList();
            this.checkTaskUnFinished(v0_3, p6, 1);
            while (!v0_3.isEmpty()) {
                com.yunke.taskmanager.Task v6_3 = ((com.yunke.taskmanager.Task) v0_3.pollFirst());
                this.taskContainer.remove(v6_3);
                this.cancelAndSync(this.executor, v6_3, p7, p8);
            }
            return;
        } else {
            return;
        }
    }

    public void schedule(com.yunke.taskmanager.Task p8)
    {
        if (p8.getState() == 0) {
            int v0_1 = p8.getDelayTime();
            int v2_3 = 1;
            int v3_1 = 0;
            if ((v0_1 != 0) && (v0_1 != 2147483647)) {
                p8.updateDelay(0);
                this.taskContainer.add(p8);
                if ((!p8.isOrDelay()) || (!p8.hasDependantTasks())) {
                    p8.setDisableDependencyRun(1);
                } else {
                    android.os.Handler v1_3 = p8.getDependantTaskIds();
                    if (v1_3 != null) {
                        int v2_0 = v1_3.length;
                        while (v3_1 < v2_0) {
                            android.os.Handler v4 = v1_3[v3_1];
                            if (v4 > 1342177280) {
                                if ((com.yunke.taskmanager.other.TMLog.isDebug()) && (p8.getTaskId() > 1879048192)) {
                                    this.testRecursiveDependency(p8, v4);
                                }
                                com.yunke.taskmanager.TaskRecorder.addSuccessorForTask(p8, v4);
                            }
                            v3_1++;
                        }
                    }
                }
                this.workHandler.postDelayed(new com.yunke.taskmanager.SchedulerManager$1(this, p8), ((long) v0_1));
            } else {
                p8.updateDelay(0);
                if (v0_1 != 2147483647) {
                    v2_3 = 0;
                }
                this.doTask(p8, v2_3);
            }
        }
        return;
    }
}
