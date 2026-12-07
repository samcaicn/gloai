package com.yunke.taskmanager;
public abstract class EventTask extends com.yunke.taskmanager.Job {
    private int[] eventIds;
    private com.yunke.taskmanager.RunningThread preferredThread;

    public EventTask()
    {
        return;
    }

    static synthetic void access$000(com.yunke.taskmanager.EventTask p0, int p1)
    {
        p0.handleEvent(p1);
        return;
    }

    private void checkEventId()
    {
        if ((com.yunke.taskmanager.other.TMLog.isDebug()) && (this.eventIds == null)) {
            throw new IllegalStateException("plz call registerEvents(int ...) or generateEventId before task post ");
        } else {
            return;
        }
    }

    private void handleEvent(int p3)
    {
        if ((this.groupId <= 0) || ((p3 >> 28) != 4)) {
            this.onEvent(p3, this.getData(p3));
        } else {
            this.onEvent((65535 & p3), this.getData(p3));
        }
        return;
    }

    public com.yunke.taskmanager.EventTask bind(android.content.Context p2)
    {
        int v2_1 = com.yunke.taskmanager.TaskRecorder.bindTask(p2, this.taskId);
        if (v2_1 < 0) {
            v2_1 = 0;
        }
        this.bindActivityHash = v2_1;
        return this;
    }

    public int generateEventId()
    {
        int v0 = com.yunke.taskmanager.TM.genNewEventId();
        int v1_1 = new int[1];
        v1_1[0] = v0;
        this.eventIds = v1_1;
        com.yunke.taskmanager.TaskRecorder.registerTaskEventRelations(this.taskId, this.eventIds);
        com.yunke.taskmanager.TaskRecorder.addEventSuccessForTask(this, v0);
        return v0;
    }

    com.yunke.taskmanager.Task onDependantTaskFinished(com.yunke.taskmanager.Task p3, int p4)
    {
        if (this.preferredThread == null) {
            this.handleEvent(p4);
        } else {
            Object v0_4;
            com.yunke.taskmanager.EventTask$CallBackTask v3_7 = this.isUIThread();
            if (this.preferredThread != com.yunke.taskmanager.RunningThread.UI_THREAD) {
                v0_4 = 0;
            } else {
                v0_4 = 1;
            }
            if (v3_7 != v0_4) {
                if (this.preferredThread != com.yunke.taskmanager.RunningThread.UI_THREAD) {
                    com.yunke.taskmanager.EventTask$CallBackTask v3_3 = new com.yunke.taskmanager.EventTask$CallBackTask(this, p4);
                    v3_3.passData(p4, this.getData(p4));
                    v3_3.postAsync();
                } else {
                    com.yunke.taskmanager.EventTask$CallBackTask v3_5 = new com.yunke.taskmanager.EventTask$CallBackTask(this, p4);
                    v3_5.passData(p4, this.getData(p4));
                    v3_5.postUI();
                }
            }
        }
        return 0;
    }

    public abstract void onEvent(int p0, Object p1);

    public void post()
    {
        this.checkEventId();
        this.preferredThread = 0;
        return;
    }

    public void postAsync()
    {
        this.checkEventId();
        this.preferredThread = com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD;
        return;
    }

    public void postUI()
    {
        this.checkEventId();
        this.preferredThread = com.yunke.taskmanager.RunningThread.UI_THREAD;
        return;
    }

    public varargs com.yunke.taskmanager.EventTask registerEvents(int[] p8)
    {
        if (p8 != null) {
            int v3 = 0;
            if (com.yunke.taskmanager.other.TMLog.isDebug()) {
                int v0_6 = p8.length;
                int v4_1 = 0;
                while (v4_1 < v0_6) {
                    int v5_5 = p8[v4_1];
                    if (this.groupId != 0) {
                        int v5_6;
                        if (v5_5 <= 65535) {
                            v5_6 = 0;
                        } else {
                            v5_6 = 1;
                        }
                        com.yunke.taskmanager.TM.crashIf(v5_6, " self defined event ids range form 0 ~ N < 0xffff");
                    } else {
                        int v5_7;
                        if (v5_5 >= 65535) {
                            v5_7 = 0;
                        } else {
                            v5_7 = 1;
                        }
                        com.yunke.taskmanager.TM.crashIf(v5_7, "you should call setGroup , while you has self defined event ids. Call registerGroupedEvents instead ");
                    }
                    v4_1++;
                }
            }
            if (this.groupId != 0) {
                int v0_1 = p8.length;
                int v4_0 = 0;
                while (v4_0 < v0_1) {
                    if (p8[v4_0] < 65535) {
                        int v5_2;
                        if (this.groupId <= 4096) {
                            v5_2 = 0;
                        } else {
                            v5_2 = 1;
                        }
                        com.yunke.taskmanager.TM.crashIf(v5_2, "group id should be < 0xffff");
                        p8[v4_0] = com.yunke.taskmanager.TM.genEventIdbyGroup(this.groupId, p8[v4_0]);
                    }
                    v4_0++;
                }
            }
            this.eventIds = p8;
            com.yunke.taskmanager.TaskRecorder.registerTaskEventRelations(this.taskId, p8);
            if (p8.length > 0) {
                int v0_5 = p8.length;
                while (v3 < v0_5) {
                    com.yunke.taskmanager.TaskRecorder.addEventSuccessForTask(this, p8[v3]);
                    v3++;
                }
                com.yunke.taskmanager.TaskRecorder.attachEventTask(this);
            }
            return this;
        } else {
            return this;
        }
    }

    public varargs com.yunke.taskmanager.EventTask registerGroupedEvents(Object p1, int[] p2)
    {
        this.setGroupObject(p1);
        this.registerEvents(p2);
        return this;
    }

    public com.yunke.taskmanager.EventTask setGroupId(short p2)
    {
        super.setGroupId(p2);
        if ((this.eventIds != null) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
            throw new IllegalStateException("should call set group before register events");
        } else {
            return this;
        }
    }

    public bridge synthetic com.yunke.taskmanager.Job setGroupId(short p1)
    {
        return this.setGroupId(p1);
    }

    public com.yunke.taskmanager.EventTask setGroupObject(Object p3)
    {
        if ((!(p3 instanceof Integer)) && ((!(p3 instanceof Long)) && (!(p3 instanceof Short)))) {
            String v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        com.yunke.taskmanager.TM.crashIf(v0_4, "please don\'t use Long , Integer, Short as Group Object identifier ");
        super.setGroupObject(p3);
        if ((this.eventIds != null) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
            throw new IllegalStateException("should call set group before register events");
        } else {
            return this;
        }
    }

    public bridge synthetic com.yunke.taskmanager.Job setGroupObject(Object p1)
    {
        return this.setGroupObject(p1);
    }

    public com.yunke.taskmanager.EventTask setName(String p1)
    {
        super.setName(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setName(String p1)
    {
        return this.setName(p1);
    }

    public com.yunke.taskmanager.EventTask setTaskID(int p1)
    {
        super.setTaskID(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setTaskID(int p1)
    {
        return this.setTaskID(p1);
    }

    public com.yunke.taskmanager.EventTask setTaskPriority(int p1)
    {
        super.setTaskPriority(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.Job setTaskPriority(int p1)
    {
        return this.setTaskPriority(p1);
    }

    public void unregister()
    {
        Throwable v0_0 = this.eventIds;
        if (v0_0 != null) {
            this.eventIds = 0;
            int v1_1 = v0_0.length;
            int v2 = 0;
            while (v2 < v1_1) {
                com.yunke.taskmanager.TaskRecorder.removeEventSuccessorForTask(this, v0_0[v2]);
                v2++;
            }
            com.yunke.taskmanager.TaskRecorder.detachEventTask(this);
            return;
        } else {
            return;
        }
    }

    public void unregisterEvent(int p1)
    {
        if (com.yunke.taskmanager.TaskRecorder.removeEventSuccessorForTask(this, p1)) {
            com.yunke.taskmanager.TaskRecorder.detachEventTask(this);
        }
        return;
    }
}
