package com.yunke.taskmanager;
public abstract class Task extends com.yunke.taskmanager.Job {
    static final int STATE_CANCELED = 3;
    static final int STATE_FINISHED = 4;
    static final int STATE_IDLE = 0;
    static final int STATE_RUNNING = 2;
    private static final String TAG = "TManager_Task";
    public static final int TASKID_EVENT_RANGE = 1342177280;
    public static final int TASKID_RES_RANGE = 1879048192;
    public static final int TASKID_SELF_DEFINE_EVENT_RANGE = 65535;
    private static final long TASK_MAX_WAIT_TIME = 5000;
    private boolean callBackOnUIThread;
    private int delayAfterDependant;
    private int delayTime;
    private final java.util.List dependentStates;
    private java.util.concurrent.atomic.AtomicInteger exeCount;
    private int flag;
    private com.yunke.taskmanager.other.IdleScheduler idleScheduler;
    com.yunke.taskmanager.RunningThread mRunningThread;
    private Object mToken;
    private ref.WeakReference mWrapper;
    private int priority;
    private com.yunke.taskmanager.Task$TaskResultCallback resultCallback;
    private long runningThreadId;
    private String serialGroupName;
    private java.util.LinkedList successors;
    private Object taskResult;
    volatile int taskState;
    private final android.util.SparseArray waitTimeoutCallbacks;

    public Task()
    {
        this.dependentStates = new java.util.concurrent.CopyOnWriteArrayList();
        this.waitTimeoutCallbacks = new android.util.SparseArray();
        this.flag = 0;
        this.mRunningThread = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
        this.exeCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    public Task(int p1)
    {
        super(p1);
        super.dependentStates = new java.util.concurrent.CopyOnWriteArrayList();
        super.waitTimeoutCallbacks = new android.util.SparseArray();
        super.flag = 0;
        super.mRunningThread = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
        super.exeCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    public Task(String p1)
    {
        super(p1);
        super.dependentStates = new java.util.concurrent.CopyOnWriteArrayList();
        super.waitTimeoutCallbacks = new android.util.SparseArray();
        super.flag = 0;
        super.mRunningThread = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
        super.exeCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    public Task(String p1, int p2)
    {
        super(p1, p2);
        super.dependentStates = new java.util.concurrent.CopyOnWriteArrayList();
        super.waitTimeoutCallbacks = new android.util.SparseArray();
        super.flag = 0;
        super.mRunningThread = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
        super.exeCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    static synthetic Object access$000(com.yunke.taskmanager.Task p0)
    {
        return p0.taskResult;
    }

    static synthetic com.yunke.taskmanager.Task$TaskResultCallback access$100(com.yunke.taskmanager.Task p0)
    {
        return p0.resultCallback;
    }

    private void callBackResult()
    {
        android.os.Handler v0_0 = this.resultCallback;
        if (v0_0 != null) {
            if (!this.callBackOnUIThread) {
                v0_0.onResultCallback(this, this.taskResult);
            } else {
                com.yunke.taskmanager.TaskManager.getInstance().getMainHandler().post(new com.yunke.taskmanager.Task$2(this));
            }
        }
        return;
    }

    private boolean checkGroupSameOrDefault(com.yunke.taskmanager.Task p3, int p4)
    {
        short v0 = 1;
        if (p3 == 0) {
            short v3_3 = new int[2];
            v3_3[0] = 0;
            v3_3[1] = this.groupId;
            return com.yunke.taskmanager.TaskRecorder.checkTaskInGroup(p4, v3_3);
        } else {
            if ((p3.groupId != 0) && (p3.groupId != this.groupId)) {
                v0 = 0;
            }
            return v0;
        }
    }

    private void checktOrDelay(int p3)
    {
        if (com.yunke.taskmanager.other.TMLog.isDebug()) {
            if (this.delayTime != 0) {
                throw new IllegalStateException(new StringBuilder().append("Task Delay Time can only be called once,  last seting time is : ").append(this.getDelayTime()).toString());
            } else {
                if (p3 < null) {
                    throw new IllegalStateException(new StringBuilder().append("Task Delay Time can only be called once,  last seting time is : ").append(this.getDelayTime()).toString());
                }
            }
        }
        this.delayTime = p3;
        return;
    }

    private void enqueuePreferred(com.yunke.taskmanager.RunningThread p1)
    {
        this.mRunningThread = p1;
        com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        return;
    }

    private String generateWaitInfoLog(long p3)
    {
        return com.yunke.taskmanager.other.LogUtils.getTMCallInfo(new StringBuilder().append("Wait: #Task[").append(this.getName()).append("-").append(this.getTaskId()).append("] ").append(p3).append("ms @thread:").append(Thread.currentThread().getName()).append("st: ").append(this.taskState).append("TF:").append(com.yunke.taskmanager.TaskRecorder.isTaskFinished(this.taskId)).toString(), com.yunke.taskmanager.Task.getPackage().getName());
    }

    private boolean isDependencyRunDisabled()
    {
        int v0_2;
        if ((this.flag & 2) <= 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    private boolean isSyncRequest(com.yunke.taskmanager.Task p2)
    {
        int v2_1 = p2.getRunningThread();
        if (v2_1 != com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC) {
            int v2_3;
            if (v2_1 != com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD_SYNC) {
                v2_3 = 0;
            } else {
                v2_3 = 1;
            }
            return v2_3;
        } else {
            return this.isUIThread();
        }
    }

    private void removeWaitTimeoutCallback()
    {
        android.util.SparseArray v0_3 = ((Runnable) this.waitTimeoutCallbacks.get(((int) Thread.currentThread().getId())));
        if (v0_3 != null) {
            com.yunke.taskmanager.TaskManager.getInstance().getWorkHandler().removeCallbacks(v0_3);
            this.waitTimeoutCallbacks.remove(((int) Thread.currentThread().getId()));
        }
        return;
    }

    private void trackWaitTime(long p4)
    {
        if ((com.yunke.taskmanager.other.TMLog.isDebug()) || (p4 >= com.yunke.taskmanager.TaskManager.getTaskManagerConfig().getWaitTimeCollectThreshold())) {
            String v4_1 = this.generateWaitInfoLog(p4);
            Object[] v0_1 = new Object[1];
            v0_1[0] = v4_1;
            com.yunke.taskmanager.other.TMLog.d("TManager_Task", v0_1);
            Object[] v5_1 = new Object[1];
            v5_1[0] = v4_1;
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v5_1);
        }
        return;
    }

    private void trackWaitTimeInOtherThread()
    {
        com.yunke.taskmanager.Task$1 v3_1 = new com.yunke.taskmanager.Task$1(this, this.generateWaitInfoLog(5000));
        this.waitTimeoutCallbacks.put(((int) Thread.currentThread().getId()), v3_1);
        com.yunke.taskmanager.TaskManager.getInstance().getWorkHandler().postDelayed(v3_1, 5000);
        return;
    }

    declared_synchronized void addSuccesor(com.yunke.taskmanager.Task p6)
    {
        try {
            if (this.taskState >= 3) {
                if (this.taskState != 3) {
                    p6.copyData(this);
                    p6.onDependantTaskFinished(this, this.getTaskId());
                } else {
                    Object[] v1_2 = new Object[1];
                    v1_2[0] = new StringBuilder().append("task is already canceled ").append(this).append(" requested: ").append(p6).toString();
                    com.yunke.taskmanager.other.TMLog.e("TManager_Task", v1_2);
                    if (com.yunke.taskmanager.other.TMLog.isDebug()) {
                        throw new IllegalStateException("dependant task is canceled");
                    } else {
                    }
                }
            } else {
                if (this.successors == null) {
                    this.successors = new java.util.LinkedList();
                }
                this.successors.add(p6);
            }
        } catch (IllegalStateException v6_6) {
            throw v6_6;
        }
        return;
    }

    public com.yunke.taskmanager.Task bind(android.content.Context p2)
    {
        int v2_1 = com.yunke.taskmanager.TaskRecorder.bindTask(p2, this.taskId);
        if (v2_1 < 0) {
            this.cancel();
            com.yunke.taskmanager.TaskManager.getInstance().notifyTaskStateChange(this, 3);
            v2_1 = 0;
        }
        this.bindActivityHash = v2_1;
        return this;
    }

    public boolean cancel()
    {
        com.yunke.taskmanager.TaskManager v1 = 1;
        if (this.taskState != 0) {
            v1 = 0;
        } else {
            this.taskState = 3;
            Object[] v4 = new Object[1];
            v4[0] = new StringBuilder().append("this task cancel ").append(this.getName()).toString();
            com.yunke.taskmanager.other.TMLog.e("TManager_Task", v4);
            com.yunke.taskmanager.TaskManager.getInstance().notifyTaskStateChange(this, 3);
        }
        if (v1 != null) {
            com.yunke.taskmanager.TaskRecorder.removeSuccessorForTask(this.taskId);
        }
        return v1;
    }

    protected void clear()
    {
        super.clear();
        com.yunke.taskmanager.other.IdleScheduler v0_0 = this.successors;
        if (v0_0 != null) {
            v0_0.clear();
            this.successors = 0;
        }
        com.yunke.taskmanager.other.IdleScheduler v0_1 = this.idleScheduler;
        if (v0_1 != null) {
            v0_1.decrease();
            this.idleScheduler = 0;
        }
        return;
    }

    void clearDependants()
    {
        java.util.List v0 = this.dependentStates;
        if (v0 != null) {
            v0.clear();
        }
        return;
    }

    int compareAndSetState(int p2)
    {
        try {
            if (p2 > this.taskState) {
                this.taskState = p2;
                return -1;
            } else {
                return this.taskState;
            }
        } catch (int v2_3) {
            throw v2_3;
        }
    }

    public varargs com.yunke.taskmanager.Task delayAfter(int p1, int[] p2)
    {
        this.dependOn(p2);
        this.delayAfterDependant = p1;
        return this;
    }

    public varargs com.yunke.taskmanager.Task delayAfter(int p1, com.yunke.taskmanager.Task[] p2)
    {
        this.dependOn(p2);
        this.delayAfterDependant = p1;
        return this;
    }

    public com.yunke.taskmanager.Task delayAfterDependant(int p1)
    {
        return this.delayAfterDependantMeet(p1);
    }

    public com.yunke.taskmanager.Task delayAfterDependantMeet(int p4)
    {
        int v0;
        if (p4 >= 0) {
            v0 = 0;
        } else {
            v0 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0, new StringBuilder().append("delayAfterDependant time must > 0 + ").append(p4).toString());
        this.delayAfterDependant = p4;
        return this;
    }

    public varargs com.yunke.taskmanager.Task dependOn(int[] p2)
    {
        if ((!this.dependentStates.isEmpty()) && ((com.yunke.taskmanager.other.TMLog.isDebug()) && (com.yunke.taskmanager.TaskManager.enableDebugCheckCrash))) {
            throw new IllegalStateException("dependOn can only call once. please call: orDependOn instead");
        } else {
            return this.orDependOn(p2);
        }
    }

    public varargs com.yunke.taskmanager.Task dependOn(com.yunke.taskmanager.Task[] p2)
    {
        if ((!this.dependentStates.isEmpty()) && ((com.yunke.taskmanager.other.TMLog.isDebug()) && (com.yunke.taskmanager.TaskManager.enableDebugCheckCrash))) {
            throw new IllegalStateException("dependOn can only call once. please call: orDependOn instead");
        } else {
            return this.orDependOn(p2);
        }
    }

    public com.yunke.taskmanager.Task disableIdleRun()
    {
        this.flag = (this.flag & -2);
        return this;
    }

    protected void doAfterTask()
    {
        this.taskState = 4;
        this.notifyAll();
        if (!com.yunke.taskmanager.TM.isFullLogEnabled()) {
            if (this.taskId > 1879048192) {
                java.util.LinkedList v0_1 = new Object[4];
                v0_1[0] = "end task ";
                v0_1[1] = this.name;
                v0_1[2] = " #";
                v0_1[3] = Integer.valueOf(this.taskId);
                com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_1);
            }
        } else {
            int v1_5 = new Object[1];
            v1_5[0] = new StringBuilder().append("this task finished, notify all  ").append(this.getName()).toString();
            com.yunke.taskmanager.other.TMLog.d("TManager_Task", v1_5);
        }
        com.yunke.taskmanager.TaskManager.getInstance().notifyTaskStateChange(this, 2);
        if (this.serialGroupName != null) {
            java.util.LinkedList v0_6 = com.yunke.taskmanager.impl.model.TaskContainer.getInstance().pollSerialTask(this.serialGroupName);
            if (v0_6 != null) {
                com.yunke.taskmanager.TaskManager.getInstance().quickRun(v0_6);
            }
        } else {
            java.util.LinkedList v0_7 = this.successors;
            if (v0_7 != null) {
                if (!v0_7.isEmpty()) {
                    java.util.LinkedList v0_10 = new java.util.LinkedList();
                    int v1_10 = this.successors.iterator();
                    while (v1_10.hasNext()) {
                        v0_10.add(((com.yunke.taskmanager.Task) v1_10.next()));
                    }
                    com.yunke.taskmanager.TaskRecorder.handleSuccesors(v0_10, this, this.getTaskId(), 0);
                }
            } else {
                com.yunke.taskmanager.TaskRecorder.onTaskFinished(this, this.taskId);
            }
        }
        com.yunke.taskmanager.impl.model.TaskContainer.getInstance().remove(this);
        com.yunke.taskmanager.TaskRecorder.dequeue(this);
        this.callBackResult();
        this.clear();
        return;
    }

    protected void doBeforeTask()
    {
        if ((com.yunke.taskmanager.other.TMLog.isDebug()) && (this.exeCount.incrementAndGet() > 1)) {
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.printDump();
            throw new IllegalStateException(new StringBuilder().append("task twice :::").append(this.getName()).append(" ").append(this.getTaskId()).append(" ref: ").append(this).toString());
        } else {
            if (this.taskId > 1879048192) {
                com.yunke.taskmanager.TaskManager v0_5 = new Object[4];
                v0_5[0] = "start task ";
                v0_5[1] = this.name;
                v0_5[2] = " #";
                v0_5[3] = Integer.valueOf(this.taskId);
                com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_5);
            }
            this.taskState = 2;
            this.runningThreadId = Thread.currentThread().getId();
            com.yunke.taskmanager.TaskManager.getInstance().notifyTaskStateChange(this, 1);
            return;
        }
    }

    public abstract void doTask();

    public com.yunke.taskmanager.Task enableIdleRun()
    {
        this.flag = (this.flag | 1);
        this.setTaskPriority(-100);
        return this;
    }

    public com.yunke.taskmanager.Task enableSafeMode()
    {
        this.flag = (this.flag | 16);
        return this;
    }

    public void executeAsyncNow()
    {
        if (this.taskState == 0) {
            this.taskPriority = 2147483647;
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void executeSerial(String p2)
    {
        this.postSerialDelay(p2, 0);
        return;
    }

    public void executeSerialDelay(String p1, int p2)
    {
        this.postSerialDelay(p1, p2);
        return;
    }

    public void executeSync()
    {
        if (this.taskState == 0) {
            if (!this.hasDependantTasks()) {
                com.yunke.taskmanager.TaskManager.getInstance().executeDirect(this);
            } else {
                this.enqueuePreferred(com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD_SYNC);
            }
        }
        return;
    }

    public void executeSyncCurrentThread()
    {
        if (this.taskState == 0) {
            if (!this.hasDependantTasks()) {
                com.yunke.taskmanager.TaskManager.getInstance().executeDirect(this);
            } else {
                com.yunke.taskmanager.RunningThread v0_1;
                if (!this.isUIThread()) {
                    v0_1 = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD_SYNC;
                } else {
                    v0_1 = com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC;
                }
                this.enqueuePreferred(v0_1);
            }
        }
        return;
    }

    public void executeSyncUI()
    {
        if (this.taskState == 0) {
            if (!this.hasDependantTasks()) {
                if (!this.isUIThread()) {
                    this.enqueuePreferred(com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC);
                } else {
                    com.yunke.taskmanager.TaskManager.getInstance().executeDirect(this);
                }
            } else {
                this.enqueuePreferred(com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC);
            }
        }
        return;
    }

    int getBoundActivityHash()
    {
        return this.bindActivityHash;
    }

    public int getDelayTime()
    {
        return this.delayTime;
    }

    int[] getDependantTaskIds()
    {
        int[] v1_1 = 0;
        if (!this.dependentStates.isEmpty()) {
            java.util.Iterator v0_3 = this.dependentStates.iterator();
            while (v0_3.hasNext()) {
                int v2_1 = ((com.yunke.taskmanager.TaskDependentState) v0_3.next());
                if (v1_1 != null) {
                    int[] v3_2 = new int[(v1_1.length + v2_1.taskIds.length)];
                    System.arraycopy(v1_1, 0, v3_2, 0, v1_1.length);
                    System.arraycopy(v2_1.taskIds, 0, v3_2, v1_1.length, v2_1.taskIds.length);
                    v1_1 = v3_2;
                } else {
                    v1_1 = v2_1.taskIds;
                }
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public com.yunke.taskmanager.RunningThread getRunningThread()
    {
        return this.mRunningThread;
    }

    public String getSerialGroupName()
    {
        return this.serialGroupName;
    }

    int getState()
    {
        return this.taskState;
    }

    java.util.LinkedList getSuccesors()
    {
        return this.successors;
    }

    com.yunke.taskmanager.TaskWrapper getTaskWrapper()
    {
        int v0_0 = this.mWrapper;
        if (v0_0 == 0) {
            return 0;
        } else {
            return ((com.yunke.taskmanager.TaskWrapper) v0_0.get());
        }
    }

    public int getThreadPriority()
    {
        return this.priority;
    }

    public Object getToken()
    {
        return this.mToken;
    }

    boolean hasDependantTasks()
    {
        return (this.dependentStates.isEmpty() ^ 1);
    }

    public boolean isDependentsComplete()
    {
        if (!this.hasDependantTasks()) {
            return 1;
        } else {
            int v0_3 = this.dependentStates.iterator();
            while (v0_3.hasNext()) {
                if (com.yunke.taskmanager.TaskRecorder.isAllTaskFinished(((com.yunke.taskmanager.TaskDependentState) v0_3.next()).taskIds)) {
                    return 1;
                }
            }
            return 0;
        }
    }

    public boolean isIdleRunEnabled()
    {
        int v1 = 1;
        if ((this.flag & 1) <= 0) {
            v1 = 0;
        }
        return v1;
    }

    boolean isOrDelay()
    {
        int v0_2;
        if ((this.flag & 8) <= 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public boolean isSafeModeEnabled()
    {
        int v0_2;
        if ((this.flag & 16) <= 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    com.yunke.taskmanager.Task onDependantTaskFinished(com.yunke.taskmanager.Task p6, int p7)
    {
        if (this.checkGroupSameOrDefault(p6, p7)) {
            IllegalStateException v6_5 = this.dependentStates.iterator();
            while (v6_5.hasNext()) {
                com.yunke.taskmanager.TaskManager v1_1 = ((com.yunke.taskmanager.TaskDependentState) v6_5.next());
                if ((v1_1 != null) && (v1_1.onTaskFinished(p7))) {
                    this.dependentStates.clear();
                    if ((this.taskId <= 0) && ((com.yunke.taskmanager.other.TMLog.isDebug()) && (com.yunke.taskmanager.TaskManager.enableDebugCheckCrash))) {
                        throw new IllegalStateException(new StringBuilder().append("this task should have task id , as it has some depenant tasks  ").append(this.getName()).toString());
                    } else {
                        if (!this.isDependencyRunDisabled()) {
                            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                                com.yunke.taskmanager.TaskManager v1_10 = new Object[1];
                                v1_10[0] = new StringBuilder().append(p7).append("on dependant meet ").append(this.getName()).append(" ").append(this.getTaskId()).toString();
                                com.yunke.taskmanager.other.TMLog.d("TManager_Task", v1_10);
                            }
                            com.yunke.taskmanager.impl.model.TaskContainer.getInstance().remove(this.taskId);
                            if (this.taskState == 0) {
                                if ((!this.isSyncRequest(this)) || ((this.delayAfterDependant != 0) || (this.isIdleRunEnabled()))) {
                                    com.yunke.taskmanager.TaskManager v1_17 = this.delayAfterDependant;
                                    if (v1_17 != null) {
                                        this.delayTime = v1_17;
                                    }
                                    com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
                                } else {
                                    return this;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public com.yunke.taskmanager.Task orDelay(int p1)
    {
        this.checktOrDelay(p1);
        this.flag = (this.flag | 8);
        return this;
    }

    public varargs com.yunke.taskmanager.Task orDependOn(int[] p6)
    {
        if ((com.yunke.taskmanager.other.TMLog.isDebug()) && (p6 != null)) {
            java.util.List v0_2 = p6.length;
            int v2_1 = 0;
            while (v2_1 < v0_2) {
                com.yunke.taskmanager.TaskDependentState v3_1;
                if (p6[v2_1] >= 1342177280) {
                    v3_1 = 0;
                } else {
                    v3_1 = 1;
                }
                com.yunke.taskmanager.TM.crashIf(v3_1, "cant depend anonymous tasks, try set res id , or depend on a task instead ");
                v2_1++;
            }
        }
        if ((p6 != null) && (p6.length > 0)) {
            this.dependentStates.add(new com.yunke.taskmanager.TaskDependentState(p6.length, p6));
        }
        return this;
    }

    public varargs com.yunke.taskmanager.Task orDependOn(com.yunke.taskmanager.Task[] p9)
    {
        if ((p9 != null) && (p9.length > 0)) {
            int v0_1 = p9.length;
            int[] v1 = new int[v0_1];
            com.yunke.taskmanager.TaskDependentState v2_2 = p9.length;
            int v3 = 0;
            int v4 = 0;
            while (v3 < v2_2) {
                com.yunke.taskmanager.Task v5 = p9[v3];
                int v6 = (v4 + 1);
                v1[v4] = v5.getTaskId();
                v5.addSuccesor(this);
                v3++;
                v4 = v6;
            }
            this.dependentStates.add(new com.yunke.taskmanager.TaskDependentState(v0_1, v1));
        }
        return this;
    }

    public void postAsync()
    {
        if (this.taskState == 0) {
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postAsyncDelay(int p1)
    {
        this.checktOrDelay(p1);
        if (this.taskState == 0) {
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postAsyncPending()
    {
        if (this.taskState == 0) {
            this.checktOrDelay(2147483647);
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postDelay(int p2)
    {
        this.checktOrDelay(p2);
        if (this.taskState == 0) {
            com.yunke.taskmanager.TaskManager v2_4;
            if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
                v2_4 = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
            } else {
                v2_4 = com.yunke.taskmanager.RunningThread.UI_THREAD;
            }
            this.mRunningThread = v2_4;
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postPending()
    {
        if (this.taskState == 0) {
            com.yunke.taskmanager.TaskManager v0_3;
            if (!this.isUIThread()) {
                v0_3 = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
            } else {
                v0_3 = com.yunke.taskmanager.RunningThread.UI_THREAD;
            }
            this.mRunningThread = v0_3;
            this.checktOrDelay(2147483647);
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postSerial(String p2)
    {
        this.postSerialDelay(p2, 0);
        return;
    }

    public void postSerialDelay(String p1, int p2)
    {
        this.checktOrDelay(p2);
        if (this.taskState == 0) {
            if ((p1 == null) || (p1.length() == 0)) {
                throw new IllegalStateException("group name  of task cant be null");
            } else {
                this.serialGroupName = p1;
                this.setName(new StringBuilder().append(p1).append("#").append(this.name).toString());
                com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
            }
        }
        return;
    }

    public void postUI()
    {
        if (this.taskState == 0) {
            this.enqueuePreferred(com.yunke.taskmanager.RunningThread.UI_THREAD);
        }
        return;
    }

    public void postUIDelay(int p1)
    {
        this.checktOrDelay(p1);
        if (this.taskState == 0) {
            this.mRunningThread = com.yunke.taskmanager.RunningThread.UI_THREAD;
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public void postUIPending()
    {
        if (this.taskState == 0) {
            this.checktOrDelay(2147483647);
            this.mRunningThread = com.yunke.taskmanager.RunningThread.UI_THREAD;
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    void resetRunCount()
    {
        if (com.yunke.taskmanager.other.TMLog.isDebug()) {
            this.exeCount.decrementAndGet();
        }
        return;
    }

    public com.yunke.taskmanager.Task setCallBackOnFinished(com.yunke.taskmanager.Task$TaskResultCallback p4)
    {
        int v0_1;
        int v0_0 = this.resultCallback;
        if ((v0_0 == 0) || (v0_0 == p4)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0_1, new StringBuilder().append("task result might be overridden ").append(this.getName()).toString());
        this.resultCallback = p4;
        return this;
    }

    public com.yunke.taskmanager.Task setCallBackOnFinished(com.yunke.taskmanager.Task$TaskResultCallback p4, boolean p5)
    {
        int v0_1;
        int v0_0 = this.resultCallback;
        if ((v0_0 == 0) || (v0_0 == p4)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0_1, new StringBuilder().append("task result might be overridden ").append(this.getName()).toString());
        this.resultCallback = p4;
        this.callBackOnUIThread = p5;
        return this;
    }

    void setDelay(int p1)
    {
        this.checktOrDelay(p1);
        return;
    }

    void setDisableDependencyRun(boolean p1)
    {
        if (p1 == 0) {
            this.flag = (this.flag & -3);
        } else {
            this.flag = (this.flag | 2);
        }
        return;
    }

    public bridge synthetic com.yunke.taskmanager.Job setGroupId(short p1)
    {
        return this.setGroupId(p1);
    }

    public com.yunke.taskmanager.Task setGroupId(short p1)
    {
        super.setGroupId(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setGroupObject(Object p1)
    {
        return this.setGroupObject(p1);
    }

    public com.yunke.taskmanager.Task setGroupObject(Object p1)
    {
        super.setGroupObject(p1);
        return this;
    }

    public void setIdleScheduler(com.yunke.taskmanager.other.IdleScheduler p1)
    {
        this.idleScheduler = p1;
        return;
    }

    public bridge synthetic com.yunke.taskmanager.Job setName(String p1)
    {
        return this.setName(p1);
    }

    public com.yunke.taskmanager.Task setName(String p1)
    {
        super.setName(p1);
        return this;
    }

    public void setResult(Object p3)
    {
        android.util.Log.d("Test", new StringBuilder().append(" set r ").append(p3).toString());
        this.taskResult = p3;
        return;
    }

    public com.yunke.taskmanager.Task setRunningThread(com.yunke.taskmanager.RunningThread p1)
    {
        this.mRunningThread = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setTaskID(int p1)
    {
        return this.setTaskID(p1);
    }

    public com.yunke.taskmanager.Task setTaskID(int p1)
    {
        super.setTaskID(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setTaskPriority(int p1)
    {
        return this.setTaskPriority(p1);
    }

    public com.yunke.taskmanager.Task setTaskPriority(int p1)
    {
        super.setTaskPriority(p1);
        return this;
    }

    public com.yunke.taskmanager.Task setThreadPriority(int p1)
    {
        this.priority = p1;
        return this;
    }

    public com.yunke.taskmanager.Task setToken(Object p1)
    {
        this.mToken = p1;
        return this;
    }

    void setWrapper(com.yunke.taskmanager.TaskWrapper p2)
    {
        this.mWrapper = new ref.WeakReference(p2);
        return;
    }

    public String toString()
    {
        if (this.name == null) {
            return super.toString();
        } else {
            return new StringBuilder().append(this.name).append(" ").append(this.getTaskId()).toString();
        }
    }

    public void updateDelay(int p1)
    {
        this.delayTime = p1;
        return;
    }

    public boolean waitFor(int p10)
    {
        String v0_0 = System.currentTimeMillis();
        int v3_0 = 1;
        if (this.runningThreadId != Thread.currentThread().getId()) {
            if (this.taskState != 4) {
                try {
                    Object[] v6_2 = new Object[1];
                    v6_2[0] = new StringBuilder().append("wait for task ").append(this.getName()).append(" ").append(this.getTaskId()).toString();
                    com.yunke.taskmanager.other.TMLog.d("TManager_Task", v6_2);
                } catch (String v2_3) {
                    com.yunke.taskmanager.other.ExceptionUtils.printStackTrace(v2_3);
                    this.removeWaitTimeoutCallback();
                    Object[] v6_4 = new Object[1];
                    v6_4[0] = new StringBuilder().append("wait finished ").append(this.getName()).append(" ").append(this.getTaskId()).toString();
                    com.yunke.taskmanager.other.TMLog.d("TManager_Task", v6_4);
                } catch (int v10_4) {
                    this.removeWaitTimeoutCallback();
                    Object[] v1_1 = new Object[1];
                    v1_1[0] = new StringBuilder().append("wait finished ").append(this.getName()).append(" ").append(this.getTaskId()).toString();
                    com.yunke.taskmanager.other.TMLog.d("TManager_Task", v1_1);
                    throw v10_4;
                }
                if (p10 >= 0) {
                    this.wait(((long) p10));
                } else {
                    this.trackWaitTimeInOtherThread();
                    this.wait();
                }
                this.removeWaitTimeoutCallback();
                Object[] v6_5 = new Object[1];
                v6_5[0] = new StringBuilder().append("wait finished ").append(this.getName()).append(" ").append(this.getTaskId()).toString();
                com.yunke.taskmanager.other.TMLog.d("TManager_Task", v6_5);
            }
            if (p10 >= 0) {
                this.trackWaitTime((System.currentTimeMillis() - v0_0));
            }
            if (this.taskState == 4) {
                v3_0 = 0;
            }
            return v3_0;
        } else {
            String v0_1 = new Object[1];
            v0_1[0] = "this task wait might be called inappropriately, wait before self finished ";
            com.yunke.taskmanager.other.TMLog.e("TManager_Task", v0_1);
            return 0;
        }
    }
}
