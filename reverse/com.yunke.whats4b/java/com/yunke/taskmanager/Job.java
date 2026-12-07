package com.yunke.taskmanager;
public abstract class Job implements com.yunke.taskmanager.iface.ITask {
    private static final String TAG = "TM_Job";
    public static final int TASK_PRIORITY_MAX = 100;
    public static final int TASK_PRIORITY_MIN = 156;
    static final java.util.concurrent.atomic.AtomicInteger genTaskId;
    protected int bindActivityHash;
    private java.util.HashMap dataMap;
    short groupId;
    protected String name;
    private java.util.HashMap parentDataMap;
    protected int taskId;
    int taskPriority;

    static Job()
    {
        com.yunke.taskmanager.Job.genTaskId = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    public Job()
    {
        this.name = "";
        this.taskId = com.yunke.taskmanager.Job.genTaskId.incrementAndGet();
        return;
    }

    public Job(int p2)
    {
        this.name = "";
        this.taskId = p2;
        return;
    }

    public Job(String p2)
    {
        this.name = "";
        this.name = p2;
        int v0_2 = com.yunke.taskmanager.Job.genTaskId.incrementAndGet();
        this.taskId = v0_2;
        com.yunke.taskmanager.TaskRecorder.registerTaskName(v0_2, p2);
        return;
    }

    public Job(String p2, int p3)
    {
        this.name = "";
        this.name = p2;
        this.taskId = p3;
        com.yunke.taskmanager.TaskRecorder.registerTaskName(p3, p2);
        return;
    }

    protected void clear()
    {
        java.util.HashMap v0_0 = this.dataMap;
        if (v0_0 != null) {
            v0_0.clear();
        }
        java.util.HashMap v0_1 = this.parentDataMap;
        if (v0_1 != null) {
            v0_1.clear();
        }
        return;
    }

    declared_synchronized void copyData(com.yunke.taskmanager.Job p7)
    {
        try {
            if ((p7 != null) && (p7.dataMap != null)) {
                if (com.yunke.taskmanager.other.TMLog.isDebug()) {
                    java.util.HashMap v0_9 = p7.dataMap.keySet();
                    java.util.HashMap v1_0 = v0_9.iterator();
                    while (v1_0.hasNext()) {
                        String v2_12;
                        String v2_3 = ((String) v1_0.next());
                        String v3_8 = new StringBuilder().append("Task ").append(p7.getName()).append(" id: ").append(p7.getTaskId()).append(" data key  ").append(v2_3).toString();
                        Object[] v4_6 = this.parentDataMap;
                        if ((v4_6 == null) || (!v4_6.containsKey(v2_3))) {
                            String v2_5 = this.dataMap;
                            if ((v2_5 != null) && (v2_5.containsKey(v0_9))) {
                                v2_12 = new StringBuilder().append(v3_8).append(" conflict with ").append(this.getName()).toString();
                            }
                        } else {
                            v2_12 = new StringBuilder().append(v3_8).append(" conflict with other tasks").toString();
                        }
                        if (com.yunke.taskmanager.TaskManager.isDebugCrashEnabled()) {
                            throw new IllegalArgumentException(v2_12);
                        } else {
                            Object[] v4_0 = new Object[1];
                            v4_0[0] = v2_12;
                            com.yunke.taskmanager.other.TMLog.e("TM_Job", v4_0);
                        }
                    }
                }
                if (this.parentDataMap == null) {
                    this.parentDataMap = new java.util.HashMap();
                }
                java.util.HashMap v0_5 = String.valueOf(p7.getTaskId());
                if (!this.parentDataMap.containsKey(v0_5)) {
                    this.parentDataMap.put(v0_5, 0);
                    this.parentDataMap.putAll(p7.dataMap);
                }
            }
        } catch (IllegalArgumentException v7_1) {
            throw v7_1;
        }
        return;
    }

    public Object getData(int p1)
    {
        return this.getData(String.valueOf(p1));
    }

    public Object getData(int p1, Class p2)
    {
        return this.getData(String.valueOf(p1), p2);
    }

    public Object getData(String p3)
    {
        Object v0_1;
        Object v0_0 = this.parentDataMap;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.get(p3);
        }
        if (v0_1 == null) {
            java.util.HashMap v1 = this.dataMap;
            if (v1 != null) {
                v0_1 = v1.get(p3);
            }
        }
        return v0_1;
    }

    public Object getData(String p2, Class p3)
    {
        int v2_1 = this.getData(p2);
        if ((!p3) || ((v2_1 == 0) || (!p3.isAssignableFrom(v2_1.getClass())))) {
            return 0;
        } else {
            return v2_1;
        }
    }

    public int getGroupId()
    {
        return this.groupId;
    }

    public String getName()
    {
        return this.name;
    }

    public int getTaskId()
    {
        return this.taskId;
    }

    public int getTaskPriority()
    {
        return this.taskPriority;
    }

    protected boolean isUIThread()
    {
        int v0_1;
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    abstract com.yunke.taskmanager.Task onDependantTaskFinished(com.yunke.taskmanager.Task p0, int p1);

    declared_synchronized void passData(int p3, Object p4)
    {
        if (p4 != null) {
            try {
                if (p4.getClass() != com.yunke.taskmanager.struct.DataMaker) {
                    if (this.parentDataMap == null) {
                        this.parentDataMap = new java.util.HashMap();
                    }
                    this.parentDataMap.put(String.valueOf(p3), p4);
                } else {
                    String v3_2 = this.parentDataMap;
                    if (v3_2 != null) {
                        v3_2.putAll(((com.yunke.taskmanager.struct.DataMaker) p4).get());
                    } else {
                        this.parentDataMap = ((com.yunke.taskmanager.struct.DataMaker) p4).get();
                    }
                }
            } catch (String v3_4) {
                throw v3_4;
            }
        }
        return;
    }

    public void post()
    {
        if (android.os.Looper.getMainLooper() != android.os.Looper.myLooper()) {
            this.postAsync();
        } else {
            this.postUI();
        }
        return;
    }

    public void putData(Object p2)
    {
        this.putData(String.valueOf(this.taskId), p2);
        return;
    }

    public void putData(String p2, Object p3)
    {
        if (this.dataMap == null) {
            this.dataMap = new java.util.HashMap();
        }
        this.dataMap.put(p2, p3);
        return;
    }

    public com.yunke.taskmanager.Job setGroupId(short p3)
    {
        int v0_1;
        if (p3 <= 4096) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0_1, "group id should be < 0xfff");
        this.groupId = p3;
        return this;
    }

    public com.yunke.taskmanager.Job setGroupObject(Object p3)
    {
        if ((!(p3 instanceof Integer)) && ((!(p3 instanceof Long)) && (!(p3 instanceof Short)))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0_3, "Please don\'t use Long , Integer, Short as Group Object identifier ");
        this.groupId = com.yunke.taskmanager.TaskRecorder.generateGroupId(p3);
        return this;
    }

    public com.yunke.taskmanager.Job setName(String p2)
    {
        this.name = p2;
        com.yunke.taskmanager.TaskRecorder.registerTaskName(this.taskId, p2);
        return this;
    }

    public com.yunke.taskmanager.Job setTaskID(int p1)
    {
        this.taskId = p1;
        return this;
    }

    public com.yunke.taskmanager.Job setTaskPriority(int p3)
    {
        this.taskPriority = p3;
        if ((p3 > 100) || (p3 < -100)) {
            throw new IllegalArgumentException(new StringBuilder().append("task : ").append(this.getName()).append(" task priority should be within -100 ~100").toString());
        } else {
            return this;
        }
    }
}
