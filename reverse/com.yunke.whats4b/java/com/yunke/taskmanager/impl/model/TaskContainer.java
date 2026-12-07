package com.yunke.taskmanager.impl.model;
public class TaskContainer implements com.yunke.taskmanager.impl.model.Container {
    private static final String TAG = "TManager_TaskContainer";
    private static volatile com.yunke.taskmanager.impl.model.TaskContainer instance;
    private static final java.util.HashMap serialMap;
    private final java.util.LinkedList mTable;

    static TaskContainer()
    {
        com.yunke.taskmanager.impl.model.TaskContainer.serialMap = new java.util.HashMap();
        return;
    }

    private TaskContainer()
    {
        this.mTable = new java.util.LinkedList();
        return;
    }

    public static com.yunke.taskmanager.impl.model.TaskContainer getInstance()
    {
        if (com.yunke.taskmanager.impl.model.TaskContainer.instance == null) {
            try {
                if (com.yunke.taskmanager.impl.model.TaskContainer.instance == null) {
                    com.yunke.taskmanager.impl.model.TaskContainer.instance = new com.yunke.taskmanager.impl.model.TaskContainer();
                }
            } catch (com.yunke.taskmanager.impl.model.TaskContainer v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.taskmanager.impl.model.TaskContainer.instance;
    }

    public String _dump()
    {
        String v0_2 = new StringBuilder("TaskContainer#mTable\n-\n");
        java.util.Iterator v1_2 = this.mTable.iterator();
        while (v1_2.hasNext()) {
            StringBuilder v2_1 = ((com.yunke.taskmanager.Task) v1_2.next());
            if (v2_1 != null) {
                v0_2.append(v2_1).append("\n-\n");
            }
        }
        return v0_2.toString();
    }

    public declared_synchronized void add(java.util.List p3)
    {
        try {
            if ((p3 != null) && (p3.size() > 0)) {
                java.util.Iterator v3_2 = p3.iterator();
                while (v3_2.hasNext()) {
                    com.yunke.taskmanager.Task v0_1 = ((com.yunke.taskmanager.Task) v3_2.next());
                    if (!this.mTable.contains(v0_1)) {
                        this.mTable.addLast(v0_1);
                    }
                }
            }
        } catch (java.util.Iterator v3_1) {
            throw v3_1;
        }
        return;
    }

    public declared_synchronized boolean add(com.yunke.taskmanager.Task p5)
    {
        try {
            if (this.mTable.contains(p5)) {
                if ((p5.getTaskId() >= 1879048192) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
                    if (com.yunke.taskmanager.TaskManager.isDebugCrashEnabled()) {
                        throw new IllegalStateException(new StringBuilder().append("Task has already been submitted in queue ").append(p5.getName()).append(" ").append(p5.getTaskId()).toString());
                    } else {
                    }
                }
                return 0;
            } else {
                this.mTable.addLast(p5);
                return 1;
            }
        } catch (String v5_4) {
            throw v5_4;
        }
    }

    public declared_synchronized boolean cancelTask(com.yunke.taskmanager.Task p2)
    {
        try {
            if (!this.mTable.remove(p2)) {
                return 0;
            } else {
                return 1;
            }
        } catch (int v2_2) {
            throw v2_2;
        }
    }

    public boolean cancelTaskByTaskId(int p7)
    {
        java.util.Iterator v0_1 = this.mTable.iterator();
        int v1 = 0;
        while (v0_1.hasNext()) {
            java.util.LinkedList v2_6 = ((com.yunke.taskmanager.Task) v0_1.next());
            if ((v2_6 != null) && (v2_6.getTaskId() == p7)) {
                v2_6.cancel();
                v0_1.remove();
                v1 = 1;
            }
        }
        java.util.Iterator v0_4 = new java.util.LinkedList();
        v0_4.addAll(com.yunke.taskmanager.impl.model.TaskContainer.serialMap.values());
        if (!v0_4.isEmpty()) {
            java.util.Iterator v0_2 = v0_4.iterator();
            while (v0_2.hasNext()) {
                try {
                    java.util.Iterator v4_1 = ((java.util.LinkedList) v0_2.next()).iterator();
                } catch (Throwable v7_2) {
                    throw v7_2;
                }
                while (v4_1.hasNext()) {
                    if (((com.yunke.taskmanager.Task) v4_1.next()).getTaskId() == p7) {
                        v4_1.remove();
                        v1 = 1;
                    }
                }
            }
        }
        return v1;
    }

    public boolean cancelTaskByToken(Object p7)
    {
        java.util.Iterator v0_1 = this.mTable.iterator();
        int v1 = 0;
        while (v0_1.hasNext()) {
            java.util.LinkedList v2_6 = ((com.yunke.taskmanager.Task) v0_1.next());
            if (v2_6.getToken() == p7) {
                v2_6.cancel();
                v0_1.remove();
                v1 = 1;
            }
        }
        java.util.Iterator v0_4 = new java.util.LinkedList();
        v0_4.addAll(com.yunke.taskmanager.impl.model.TaskContainer.serialMap.values());
        if (!v0_4.isEmpty()) {
            java.util.Iterator v0_2 = v0_4.iterator();
            while (v0_2.hasNext()) {
                try {
                    java.util.Iterator v4_1 = ((java.util.LinkedList) v0_2.next()).iterator();
                } catch (Throwable v7_2) {
                    throw v7_2;
                }
                while (v4_1.hasNext()) {
                    if (((com.yunke.taskmanager.Task) v4_1.next()).getToken() == p7) {
                        v4_1.remove();
                        v1 = 1;
                    }
                }
            }
        }
        return v1;
    }

    public declared_synchronized void clear()
    {
        try {
            this.mTable.clear();
            return;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }

    public declared_synchronized boolean contains(com.yunke.taskmanager.Task p2)
    {
        try {
            return this.mTable.contains(p2);
        } catch (Throwable v2_2) {
            throw v2_2;
        }
    }

    public void dump2Track()
    {
        Throwable v0_1 = new StringBuilder();
        Object[] v1_1 = this.mTable.iterator();
        while (v1_1.hasNext()) {
            StringBuilder v2_3 = ((com.yunke.taskmanager.Task) v1_1.next());
            if (v2_3 != null) {
                v0_1.append(v2_3).append("\n-\n");
            }
        }
        Object[] v1_3 = new Object[2];
        v1_3[0] = "TaskContainer#mTable\n-\n";
        v1_3[1] = v0_1;
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v1_3);
        return;
    }

    public boolean enqueueSerialTask(com.yunke.taskmanager.Task p5)
    {
        int v0_0 = p5.getSerialGroupName();
        int v1 = 0;
        if ((v0_0 == 0) || (v0_0.length() <= 0)) {
            return 0;
        } else {
            java.util.HashMap v2_1 = com.yunke.taskmanager.impl.model.TaskContainer.serialMap;
            java.util.LinkedList v3_1 = ((java.util.LinkedList) v2_1.get(v0_0));
            if (v3_1 == null) {
                v3_1 = new java.util.LinkedList();
                v2_1.put(v0_0, v3_1);
            }
            try {
                v3_1.add(p5);
            } catch (Throwable v5_3) {
                throw v5_3;
            }
            if (v3_1.size() != 1) {
                v1 = 1;
            }
            return v1;
        }
    }

    public com.yunke.taskmanager.Task findTaskById(int p4)
    {
        try {
            java.util.Iterator v0_1 = this.mTable.iterator();
        } catch (int v4_1) {
            throw v4_1;
        }
        while (v0_1.hasNext()) {
            com.yunke.taskmanager.Task v1_0 = ((com.yunke.taskmanager.Task) v0_1.next());
            if (v1_0.getTaskId() == p4) {
                return v1_0;
            }
        }
        return 0;
    }

    public com.yunke.taskmanager.Task offerTaskInIdleState(boolean p5)
    {
        if (this.mTable.size() > 0) {
            try {
                if (!this.mTable.isEmpty()) {
                    java.util.Iterator v0_1 = this.mTable.iterator();
                    while (v0_1.hasNext()) {
                        com.yunke.taskmanager.Task v2_2 = ((com.yunke.taskmanager.Task) v0_1.next());
                        if ((v2_2.isIdleRunEnabled()) && ((p5 != v2_2.getRunningThread().isRunningInUIThread()) && (v2_2.isDependentsComplete()))) {
                            v0_1.remove();
                            return v2_2;
                        }
                    }
                } else {
                    return 0;
                }
            } catch (Throwable v5_1) {
                throw v5_1;
            }
        }
        return 0;
    }

    public com.yunke.taskmanager.Task pollSerialTask(String p3)
    {
        if ((p3 != null) && (p3.length() > 0)) {
            Throwable v3_3 = ((java.util.LinkedList) com.yunke.taskmanager.impl.model.TaskContainer.serialMap.get(p3));
            if (v3_3 != null) {
                try {
                    v3_3.poll();
                } catch (com.yunke.taskmanager.Task v0_3) {
                    throw v0_3;
                }
                if (v3_3.isEmpty()) {
                } else {
                    return ((com.yunke.taskmanager.Task) v3_3.peek());
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public declared_synchronized void remove(int p4)
    {
        try {
            java.util.Iterator v0_1 = this.mTable.iterator();
        } catch (Throwable v4_1) {
            throw v4_1;
        }
        while (v0_1.hasNext()) {
            com.yunke.taskmanager.Task v1_2 = ((com.yunke.taskmanager.Task) v0_1.next());
            if (v1_2.getTaskId() == p4) {
                v0_1.remove();
                com.yunke.taskmanager.TaskRecorder.enqueue(v1_2);
                break;
            }
        }
        return;
    }

    public declared_synchronized boolean remove(com.yunke.taskmanager.Task p2)
    {
        try {
            if (!this.mTable.remove(p2)) {
                return 0;
            } else {
                com.yunke.taskmanager.TaskRecorder.enqueue(p2);
                return 1;
            }
        } catch (int v2_1) {
            throw v2_1;
        }
    }

    public declared_synchronized int size()
    {
        try {
            return this.mTable.size();
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }
}
