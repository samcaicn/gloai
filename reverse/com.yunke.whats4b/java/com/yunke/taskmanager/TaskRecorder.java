package com.yunke.taskmanager;
public class TaskRecorder {
    private static final String TAG = "TManager_TaskRecorder";
    static volatile android.util.SparseIntArray array;
    private static java.util.concurrent.locks.ReentrantReadWriteLock arrayLock;
    private static java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock arrayReadLock;
    private static java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock arrayWriteLock;
    static android.util.SparseArray completedTasksGroup;
    private static final java.util.HashMap eventIdMap;
    private static java.util.LinkedList eventList;
    private static android.util.SparseIntArray groupObjectIdMap;
    private static android.app.Application$ActivityLifecycleCallbacks lifeCycleCallBack;
    private static final android.util.SparseArray sTaskIdNameMap;
    private static java.util.HashMap serialGroupMap;
    static final java.util.HashMap successorEventMap;
    static final java.util.HashMap successorMap;
    private static int[] syncGroupId;
    private static int[] syncTaskList;
    private static java.util.HashMap taskActivityBindingMap;
    private static java.util.LinkedList taskList;
    private static java.util.Comparator taskPriorityComparable;

    static TaskRecorder()
    {
        com.yunke.taskmanager.TaskRecorder.array = new android.util.SparseIntArray();
        com.yunke.taskmanager.TaskRecorder.completedTasksGroup = new android.util.SparseArray();
        com.yunke.taskmanager.TaskRecorder.successorMap = new java.util.HashMap();
        com.yunke.taskmanager.TaskRecorder.successorEventMap = new java.util.HashMap();
        com.yunke.taskmanager.TaskRecorder$1 v0_4 = new java.util.concurrent.locks.ReentrantReadWriteLock();
        com.yunke.taskmanager.TaskRecorder.arrayLock = v0_4;
        com.yunke.taskmanager.TaskRecorder.arrayReadLock = v0_4.readLock();
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock = com.yunke.taskmanager.TaskRecorder.arrayLock.writeLock();
        com.yunke.taskmanager.TaskRecorder.lifeCycleCallBack = 0;
        com.yunke.taskmanager.TaskRecorder.taskActivityBindingMap = new java.util.HashMap();
        com.yunke.taskmanager.TaskRecorder.sTaskIdNameMap = new android.util.SparseArray();
        com.yunke.taskmanager.TaskRecorder.eventIdMap = new java.util.HashMap();
        com.yunke.taskmanager.TaskRecorder.taskList = new java.util.LinkedList();
        java.util.HashMap v1_0 = new int[0];
        com.yunke.taskmanager.TaskRecorder.syncTaskList = v1_0;
        com.yunke.taskmanager.TaskRecorder.serialGroupMap = new java.util.HashMap();
        com.yunke.taskmanager.TaskRecorder$1 v0_20 = new int[0];
        com.yunke.taskmanager.TaskRecorder.syncGroupId = v0_20;
        com.yunke.taskmanager.TaskRecorder.groupObjectIdMap = new android.util.SparseIntArray();
        com.yunke.taskmanager.TaskRecorder.eventList = new java.util.LinkedList();
        com.yunke.taskmanager.TaskRecorder.taskPriorityComparable = new com.yunke.taskmanager.TaskRecorder$1();
        return;
    }

    public TaskRecorder()
    {
        return;
    }

    public static String _dump()
    {
        String v0_1 = new StringBuilder();
        com.yunke.taskmanager.TaskRecorder.dump(new com.yunke.taskmanager.TaskRecorder$4(v0_1));
        return v0_1.toString();
    }

    static synthetic android.util.SparseArray access$000()
    {
        return com.yunke.taskmanager.TaskRecorder.sTaskIdNameMap;
    }

    static synthetic java.util.HashMap access$100()
    {
        return com.yunke.taskmanager.TaskRecorder.eventIdMap;
    }

    static synthetic java.util.HashMap access$200()
    {
        return com.yunke.taskmanager.TaskRecorder.taskActivityBindingMap;
    }

    static void addEventSuccessForTask(com.yunke.taskmanager.Job p3, int p4)
    {
        java.util.HashMap v0 = com.yunke.taskmanager.TaskRecorder.successorEventMap;
        try {
            java.util.LinkedList v1_2 = ((java.util.LinkedList) v0.get(Integer.valueOf(p4)));
        } catch (Integer v3_2) {
            throw v3_2;
        }
        if (v1_2 == null) {
            java.util.LinkedList v1_4 = new java.util.LinkedList();
            v1_4.add(new ref.WeakReference(p3));
            v0.put(Integer.valueOf(p4), v1_4);
        } else {
            if (!v1_2.isEmpty()) {
                ref.WeakReference v4_2 = v1_2.iterator();
                while (v4_2.hasNext()) {
                    if (((ref.WeakReference) v4_2.next()).get() == p3) {
                        return;
                    }
                }
            }
            v1_2.add(new ref.WeakReference(p3));
        }
        return;
    }

    static void addSuccessorForTask(com.yunke.taskmanager.Job p3, int p4)
    {
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.lock();
        try {
            if (com.yunke.taskmanager.TaskRecorder.array.indexOfKey(p4) >= 0) {
                com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                Throwable v3_1 = p3.onDependantTaskFinished(0, p4);
                if (v3_1 != null) {
                    com.yunke.taskmanager.TaskManager.getInstance().executeDirect(v3_1);
                }
                return;
            } else {
                int v0_1 = com.yunke.taskmanager.TaskRecorder.successorMap;
                java.util.LinkedList v1_2 = ((java.util.LinkedList) v0_1.get(Integer.valueOf(p4)));
                if (v1_2 == null) {
                    java.util.LinkedList v1_4 = new java.util.LinkedList();
                    v0_1.put(Integer.valueOf(p4), v1_4);
                    v1_4.add(new ref.WeakReference(p3));
                } else {
                    if (!v1_2.isEmpty()) {
                        v1_2.add(new ref.WeakReference(p3));
                    } else {
                    }
                }
                com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                return;
            }
        } catch (Throwable v3_4) {
            com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
            throw v3_4;
        }
    }

    public static declared_synchronized void attachEventTask(com.yunke.taskmanager.EventTask p2)
    {
        try {
            com.yunke.taskmanager.TaskRecorder.eventList.add(p2);
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public static int bindTask(android.content.Context p4, int p5)
    {
        if (p4 != null) {
            if (com.yunke.taskmanager.TaskRecorder.lifeCycleCallBack == null) {
                com.yunke.taskmanager.TaskRecorder.registerLifeCircle(com.yunke.taskmanager.TaskManager.getInstance().getApplication());
            }
            int v1_0 = p4.hashCode();
            if ((p4 instanceof android.app.Activity)) {
                if (((android.os.Build$VERSION.SDK_INT < 17) || (!((android.app.Activity) p4).isDestroyed())) && (!((android.app.Activity) p4).isFinishing())) {
                    com.yunke.taskmanager.TaskManager.getInstance().workPostDelay(new com.yunke.taskmanager.TaskRecorder$6(v1_0, p5), 0);
                    return v1_0;
                } else {
                    com.yunke.taskmanager.TaskManager v4_5 = new Object[1];
                    v4_5[0] = " task is to be canceled , bcz its binding activity is destroyed";
                    com.yunke.taskmanager.other.TMLog.e("TManager_TaskRecorder", v4_5);
                    return -1;
                }
            }
        }
        return 0;
    }

    public static boolean cancelTaskByTaskId(int p5)
    {
        try {
            java.util.Iterator v1_1 = com.yunke.taskmanager.TaskRecorder.taskList.iterator();
            int v2 = 1;
        } catch (Throwable v5_1) {
            throw v5_1;
        }
        while (v1_1.hasNext()) {
            boolean v3_1 = ((com.yunke.taskmanager.Task) v1_1.next());
            if (v3_1.getTaskId() == p5) {
                if (!v3_1.cancel()) {
                    v2 = 0;
                }
                v1_1.remove();
            }
        }
        return v2;
    }

    public static boolean cancelTaskByToken(Object p5)
    {
        try {
            java.util.Iterator v1_1 = com.yunke.taskmanager.TaskRecorder.taskList.iterator();
            int v2 = 0;
        } catch (Throwable v5_1) {
            throw v5_1;
        }
        while (v1_1.hasNext()) {
            boolean v3_1 = ((com.yunke.taskmanager.Task) v1_1.next());
            if (v3_1.getToken() == p5) {
                v2 |= v3_1.cancel();
                v1_1.remove();
            }
        }
        return v2;
    }

    static varargs boolean checkTaskInGroup(int p4, int[] p5)
    {
        if (p5 != null) {
            com.yunke.taskmanager.TaskRecorder.arrayReadLock.lock();
            try {
                String v1_4 = ((java.util.List) com.yunke.taskmanager.TaskRecorder.completedTasksGroup.get(p4));
            } catch (int v4_5) {
                com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                throw v4_5;
            }
            if ((v1_4 == null) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
                if (com.yunke.taskmanager.TaskManager.enableDebugCheckCrash) {
                    throw new IllegalStateException(new StringBuilder().append("complete taskId ").append(p4).append(" missing group").toString());
                } else {
                }
            }
            if (v1_4 != null) {
                int v2_2 = 0;
                while (v2_2 < p5.length) {
                    if (!v1_4.contains(Integer.valueOf(p5[v2_2]))) {
                        v2_2++;
                    } else {
                        com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                        return 1;
                    }
                }
            }
            com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean cleanUp()
    {
        Throwable v0_1 = new java.util.LinkedList();
        int v1_2 = com.yunke.taskmanager.TaskRecorder.successorMap;
        if (!v1_2.isEmpty()) {
            try {
                v0_1.addAll(v1_2.values());
            } catch (Throwable v0_5) {
                throw v0_5;
            }
        }
        int v1_1;
        int v2_0 = 0;
        if (v0_1.isEmpty()) {
            v1_1 = 0;
        } else {
            Throwable v0_2 = v0_1.iterator();
            v1_1 = 0;
            while (v0_2.hasNext()) {
                boolean v3_8 = ((java.util.LinkedList) v0_2.next());
                if (v3_8) {
                    try {
                        boolean v4_0 = v3_8.iterator();
                    } catch (Throwable v0_4) {
                        throw v0_4;
                    }
                    while (v4_0.hasNext()) {
                        if (((com.yunke.taskmanager.Job) ((ref.WeakReference) v4_0.next()).get()) == null) {
                            v4_0.remove();
                            v1_1 = 1;
                        }
                    }
                    v2_0 |= v3_8.isEmpty();
                }
            }
        }
        if (v2_0 != 0) {
            try {
                int v2_2 = com.yunke.taskmanager.TaskRecorder.successorMap.entrySet().iterator();
            } catch (int v1_3) {
                throw v1_3;
            }
            while (v2_2.hasNext()) {
                boolean v3_5 = ((java.util.LinkedList) ((java.util.Map$Entry) v2_2.next()).getValue());
                if ((!v3_5) || (v3_5.isEmpty())) {
                    v2_2.remove();
                }
            }
        }
        return v1_1;
    }

    public static varargs void deleteRecode(int[] p4)
    {
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
        try {
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v0_1 = p4.length;
            int v1 = 0;
        } catch (java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v4_1) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
            throw v4_1;
        }
        while (v1 < v0_1) {
            com.yunke.taskmanager.TaskRecorder.array.delete(p4[v1]);
            v1++;
        }
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        return;
    }

    public static void deleteRecords(java.util.LinkedList p2)
    {
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
        try {
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_2 = p2.iterator();
        } catch (java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_3) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
            throw v2_3;
        }
        while (v2_2.hasNext()) {
            com.yunke.taskmanager.TaskRecorder.array.delete(((Integer) v2_2.next()).intValue());
        }
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        return;
    }

    public static void dequeue(com.yunke.taskmanager.Task p2)
    {
        try {
            com.yunke.taskmanager.TaskRecorder.taskList.remove(p2);
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public static declared_synchronized void detachEventTask(com.yunke.taskmanager.EventTask p2)
    {
        try {
            com.yunke.taskmanager.TaskRecorder.eventList.remove(p2);
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public static void dump(com.yunke.taskmanager.iface.IPrinter p8)
    {
        p8.print("TaskRecord: finished tasks:");
        String v0_3 = new StringBuilder();
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.lock();
        int[] v2_1 = 0;
        try {
            while (v2_1 < com.yunke.taskmanager.TaskRecorder.array.size()) {
                java.util.Iterator v3_7 = com.yunke.taskmanager.TaskRecorder.array.keyAt(v2_1);
                v0_3.append(v3_7).append(40).append(((String) com.yunke.taskmanager.TaskRecorder.sTaskIdNameMap.get(v3_7, ""))).append(41).append(61).append(com.yunke.taskmanager.TaskRecorder.array.valueAt(v2_1)).append(10);
                v2_1++;
            }
        } catch (Throwable v8_1) {
            com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
            throw v8_1;
        }
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
        p8.print(v0_3.toString());
        v0_3.setLength(0);
        v0_3.append("TaskRecord: needed tasks ");
        v0_3.append("successorMap size");
        int[] v2_5 = com.yunke.taskmanager.TaskRecorder.successorMap;
        v0_3.append(v2_5.size());
        v0_3.append(10);
        java.util.Iterator v3_16 = new java.util.LinkedList();
        if (!v2_5.isEmpty()) {
            try {
                v3_16.addAll(v2_5.entrySet());
            } catch (Throwable v8_3) {
                throw v8_3;
            }
        }
        int[] v2_6 = v3_16.iterator();
        while (v2_6.hasNext()) {
            java.util.Iterator v3_2 = ((java.util.Map$Entry) v2_6.next());
            v0_3.append("\n");
            v0_3.append("TaskId: ").append(v3_2.getKey());
            v0_3.append("needed by:[");
            java.util.Iterator v3_4 = ((java.util.LinkedList) v3_2.getValue());
            if ((v3_4 != null) && (!v3_4.isEmpty())) {
                try {
                    String v4_6 = v3_4.iterator();
                } catch (Throwable v8_2) {
                    throw v8_2;
                }
                while (v4_6.hasNext()) {
                    String v5_5 = ((com.yunke.taskmanager.Job) ((ref.WeakReference) v4_6.next()).get());
                    if (v5_5 != null) {
                        v0_3.append(" id: ").append(v5_5.getTaskId());
                        v0_3.append(" Name:").append(v5_5.getName());
                        v0_3.append(";");
                    }
                }
            }
            v0_3.append("]");
        }
        p8.print(v0_3.toString());
        v0_3.setLength(0);
        v0_3.append("\nEXE：in queue size ");
        if (!com.yunke.taskmanager.TaskRecorder.taskList.isEmpty()) {
            try {
                v0_3.append(com.yunke.taskmanager.TaskRecorder.taskList.size());
            } catch (Throwable v8_4) {
                throw v8_4;
            }
            if (!com.yunke.taskmanager.TaskRecorder.taskList.isEmpty()) {
                v0_3.append("\n running task[");
                java.util.Iterator v3_24 = com.yunke.taskmanager.TaskRecorder.taskList.iterator();
                while (v3_24.hasNext()) {
                    String v4_11 = ((com.yunke.taskmanager.Task) v3_24.next());
                    v0_3.append(v4_11.getName());
                    v0_3.append(58);
                    v0_3.append(v4_11.getTaskId());
                    v0_3.append(44);
                    p8.print(v0_3.toString());
                    v0_3.setLength(0);
                }
                v0_3.append(93);
            }
        }
        p8.print(v0_3.toString());
        return;
    }

    public static boolean enqueue(com.yunke.taskmanager.Task p2)
    {
        try {
            if (!com.yunke.taskmanager.TaskRecorder.taskList.contains(p2)) {
                com.yunke.taskmanager.TaskRecorder.taskList.addLast(p2);
                return 1;
            } else {
                return 0;
            }
        } catch (int v2_1) {
            throw v2_1;
        }
    }

    public static com.yunke.taskmanager.Task findTaskById(int p4)
    {
        try {
            java.util.Iterator v1_1 = com.yunke.taskmanager.TaskRecorder.taskList.iterator();
        } catch (int v4_1) {
            throw v4_1;
        }
        while (v1_1.hasNext()) {
            com.yunke.taskmanager.Task v2_1 = ((com.yunke.taskmanager.Task) v1_1.next());
            if (p4 == v2_1.getTaskId()) {
                return v2_1;
            }
        }
        return 0;
    }

    public static short generateGroupId(Object p3)
    {
        Throwable v3_1 = System.identityHashCode(p3);
        android.util.SparseIntArray v1_2 = ((short) com.yunke.taskmanager.TaskRecorder.groupObjectIdMap.get(v3_1));
        if (v1_2 <= null) {
            short v0 = com.yunke.taskmanager.TM.genGroupId();
            try {
                com.yunke.taskmanager.TaskRecorder.groupObjectIdMap.put(v3_1, v0);
                return v0;
            } catch (Throwable v3_2) {
                throw v3_2;
            }
        } else {
            return v1_2;
        }
    }

    static final void handleSuccesors(java.util.LinkedList p9, com.yunke.taskmanager.Task p10, int p11, Object p12)
    {
        java.util.LinkedList v1_0;
        String v0_0 = com.yunke.taskmanager.TM.isFullLogEnabled();
        java.util.LinkedList v2_1 = 0;
        if (p9.isEmpty()) {
            Object[] v9_21 = new Object[1];
            v9_21[0] = "successor is null";
            com.yunke.taskmanager.other.TMLog.d("TManager_TaskRecorder", v9_21);
            v1_0 = 0;
        } else {
            v2_1 = new java.util.LinkedList();
            v1_0 = new java.util.LinkedList();
            if (p9.size() > 1) {
                java.util.Collections.sort(p9, com.yunke.taskmanager.TaskRecorder.taskPriorityComparable);
            }
            java.util.Iterator v6_2 = p9.iterator();
            while (v6_2.hasNext()) {
                com.yunke.taskmanager.Task v7_1 = ((com.yunke.taskmanager.Job) v6_2.next());
                if (v7_1 == null) {
                    com.yunke.taskmanager.Task v7_2 = new Object[1];
                    v7_2[0] = "successor reference is null";
                    com.yunke.taskmanager.other.TMLog.d("TManager_TaskRecorder", v7_2);
                } else {
                    if (p10 == null) {
                        if (p12 != null) {
                            v7_1.passData(p11, p12);
                        }
                    } else {
                        v7_1.copyData(p10);
                    }
                    com.yunke.taskmanager.Task v7_3 = v7_1.onDependantTaskFinished(p10, p11);
                    if (v7_3 != null) {
                        if (!v7_3.mRunningThread.isRunningInUIThread()) {
                            v2_1.add(v7_3);
                        } else {
                            v1_0.add(v7_3);
                        }
                    }
                }
            }
            p9.clear();
        }
        if ((com.yunke.taskmanager.TaskRecorder.isListNoneEmpty(v2_1)) || (com.yunke.taskmanager.TaskRecorder.isListNoneEmpty(v1_0))) {
            if (v0_0 != null) {
                Object[] v9_8 = new Object[1];
                v9_8[0] = new StringBuilder().append(p11).append(" exe sync : ").append(v2_1.size()).toString();
                com.yunke.taskmanager.other.TMLog.e("TManager_TaskRecorder", v9_8);
            }
            if (!v2_1.isEmpty()) {
                if (!v1_0.isEmpty()) {
                    new com.yunke.taskmanager.ParallelTask().addSubTask(new com.yunke.taskmanager.SerialTasks().addSubTasks(v1_0)).addSubTasks(v2_1).execute();
                } else {
                    if (v2_1.size() != 1) {
                        new com.yunke.taskmanager.ParallelTask().addSubTasks(v2_1).execute();
                    } else {
                        com.yunke.taskmanager.TaskManager.getInstance().executeDirect(((com.yunke.taskmanager.Task) v2_1.get(0)));
                    }
                }
            } else {
                Object[] v9_20 = v1_0.iterator();
                while (v9_20.hasNext()) {
                    com.yunke.taskmanager.TaskManager.getInstance().executeDirect(((com.yunke.taskmanager.Task) v9_20.next()));
                }
            }
            if (v0_0 != null) {
                String v10_23 = new Object[1];
                v10_23[0] = new StringBuilder().append("param run :  ").append(com.yunke.taskmanager.TaskRecorder.toNames(v2_1)).toString();
                com.yunke.taskmanager.other.TMLog.d("TManager_TaskRecorder", v10_23);
                String v10_2 = new Object[1];
                v10_2[0] = new StringBuilder().append("param run UI :  ").append(com.yunke.taskmanager.TaskRecorder.toNames(v1_0)).toString();
                com.yunke.taskmanager.other.TMLog.d("TManager_TaskRecorder", v10_2);
                Object[] v9_5 = new Object[1];
                v9_5[0] = new StringBuilder().append(p11).append(" param done ! ").append(v2_1.size()).toString();
                com.yunke.taskmanager.other.TMLog.e("TManager_TaskRecorder", v9_5);
            }
        }
        return;
    }

    public static boolean isAllTaskFinished(int[] p5)
    {
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.lock();
        if (p5 != null) {
            try {
                int v2 = 0;
            } catch (java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v5_4) {
                com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                throw v5_4;
            }
            while (v2 < p5.length) {
                if (com.yunke.taskmanager.TaskRecorder.array.indexOfKey(p5[v2]) >= 0) {
                    v2++;
                } else {
                    com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
                    return 0;
                }
            }
        }
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
        return 1;
    }

    private static boolean isListNoneEmpty(java.util.LinkedList p0)
    {
        if ((p0 == 0) || (p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isTaskFinished(int p1)
    {
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.lock();
        try {
            int v1_1;
            if (com.yunke.taskmanager.TaskRecorder.array.indexOfKey(p1) < 0) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
        } catch (int v1_3) {
            com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
            throw v1_3;
        }
        com.yunke.taskmanager.TaskRecorder.arrayReadLock.unlock();
        return v1_1;
    }

    public static boolean isTaskFinishedNoSync(int p1)
    {
        int v1_2;
        if (com.yunke.taskmanager.TaskRecorder.array.indexOfKey(p1) < 0) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    private static void notifyTaskFinished(com.yunke.taskmanager.Task p4, int p5, Object p6)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        java.util.Iterator v1_2 = com.yunke.taskmanager.TaskRecorder.successorMap;
        java.util.HashMap v2_3 = ((java.util.LinkedList) v1_2.get(Integer.valueOf(p5)));
        if (v2_3 != null) {
            v1_2.remove(Integer.valueOf(p5));
        }
        if (v2_3 != null) {
            try {
                if (!v2_3.isEmpty()) {
                    java.util.Iterator v1_1 = v2_3.iterator();
                    while (v1_1.hasNext()) {
                        com.yunke.taskmanager.Job v3_11 = ((com.yunke.taskmanager.Job) ((ref.WeakReference) v1_1.next()).get());
                        if (v3_11 != null) {
                            v0_1.add(v3_11);
                        }
                    }
                }
            } catch (Throwable v4_3) {
                throw v4_3;
            }
        }
        java.util.Iterator v1_5 = ((java.util.LinkedList) com.yunke.taskmanager.TaskRecorder.successorEventMap.get(Integer.valueOf(p5)));
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            java.util.Iterator v1_6 = v1_5.iterator();
            while (v1_6.hasNext()) {
                com.yunke.taskmanager.Job v3_7 = ((com.yunke.taskmanager.Job) ((ref.WeakReference) v1_6.next()).get());
                if (v3_7 != null) {
                    v0_1.add(v3_7);
                }
            }
        }
        com.yunke.taskmanager.TaskRecorder.handleSuccesors(v0_1, p4, p5, p6);
        return;
    }

    public static void onTaskFinished(int p3, Object p4)
    {
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
        try {
            com.yunke.taskmanager.TaskRecorder.array.put(p3, 1);
            java.util.ArrayList v1_1 = ((java.util.List) com.yunke.taskmanager.TaskRecorder.completedTasksGroup.get(p3));
        } catch (Throwable v3_1) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
            throw v3_1;
        }
        if (v1_1 == null) {
            v1_1 = new java.util.ArrayList();
        }
        if (!v1_1.contains(Integer.valueOf(0))) {
            v1_1.add(Integer.valueOf(0));
        }
        com.yunke.taskmanager.TaskRecorder.completedTasksGroup.put(p3, v1_1);
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        com.yunke.taskmanager.TaskRecorder.notifyTaskFinished(0, p3, p4);
        return;
    }

    public static void onTaskFinished(com.yunke.taskmanager.Task p5, int p6)
    {
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v0_0 = 0;
        if ((p5 != null) && (com.yunke.taskmanager.TM.isFullLogEnabled())) {
            boolean v2_6 = new Object[1];
            v2_6[0] = new StringBuilder().append("task ").append(p5.getName()).append("is finished ").toString();
            com.yunke.taskmanager.other.TMLog.d("TManager_TaskRecorder", v2_6);
        }
        if (p6 > 1342177280) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
            try {
                com.yunke.taskmanager.TaskRecorder.array.put(p6, 1);
            } catch (Throwable v5_1) {
                com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
                throw v5_1;
            }
            if (p5 != null) {
                v0_0 = p5.groupId;
            } else {
            }
            java.util.ArrayList v1_3 = ((java.util.List) com.yunke.taskmanager.TaskRecorder.completedTasksGroup.get(p6));
            if (v1_3 == null) {
                v1_3 = new java.util.ArrayList();
            }
            if (!v1_3.contains(Integer.valueOf(v0_0))) {
                v1_3.add(Integer.valueOf(v0_0));
            }
            com.yunke.taskmanager.TaskRecorder.completedTasksGroup.put(p6, v1_3);
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        }
        com.yunke.taskmanager.TaskRecorder.notifyTaskFinished(p5, p6, 0);
        return;
    }

    private static void registerLifeCircle(android.app.Application p1)
    {
        if (p1 != null) {
            com.yunke.taskmanager.TaskRecorder$7 v0_1 = new com.yunke.taskmanager.TaskRecorder$7();
            com.yunke.taskmanager.TaskRecorder.lifeCycleCallBack = v0_1;
            p1.registerActivityLifecycleCallbacks(v0_1);
        }
        return;
    }

    static void registerTaskEventRelations(int p2, int[] p3)
    {
        com.yunke.taskmanager.TM.getWorkHandler().post(new com.yunke.taskmanager.TaskRecorder$3(p2, p3));
        return;
    }

    static void registerTaskName(int p2, String p3)
    {
        com.yunke.taskmanager.TaskManager.getInstance().getWorkHandler().post(new com.yunke.taskmanager.TaskRecorder$2(p2, p3));
        return;
    }

    static void removeEventSuccessorForTask(int p5, int[] p6)
    {
        if ((p6 != null) && (p6.length != 0)) {
            try {
                int v1 = p6.length;
                int v2 = 0;
            } catch (Throwable v5_1) {
                throw v5_1;
            }
            while (v2 < v1) {
                java.util.Iterator v3_2 = ((java.util.LinkedList) com.yunke.taskmanager.TaskRecorder.successorEventMap.get(Integer.valueOf(p6[v2])));
                if ((v3_2 != null) && (!v3_2.isEmpty())) {
                    java.util.Iterator v3_3 = v3_2.iterator();
                    while (v3_3.hasNext()) {
                        int v4_5 = ((com.yunke.taskmanager.Job) ((ref.WeakReference) v3_3.next()).get());
                        if ((v4_5 != 0) && (v4_5.getTaskId() == p5)) {
                            v3_3.remove();
                        }
                    }
                }
                v2++;
            }
            return;
        } else {
            return;
        }
    }

    static boolean removeEventSuccessorForTask(com.yunke.taskmanager.Job p3, int p4)
    {
        try {
            java.util.LinkedList v4_3 = ((java.util.LinkedList) com.yunke.taskmanager.TaskRecorder.successorEventMap.get(Integer.valueOf(p4)));
        } catch (boolean v3_2) {
            throw v3_2;
        }
        if ((v4_3 != null) && (!v4_3.isEmpty())) {
            java.util.Iterator v1_0 = v4_3.iterator();
            while (v1_0.hasNext()) {
                if (((ref.WeakReference) v1_0.next()).get() == p3) {
                    v1_0.remove();
                }
            }
        }
        return v4_3.isEmpty();
    }

    public static void removeSuccessorForTask(int p1)
    {
        try {
            com.yunke.taskmanager.TaskRecorder.successorMap.remove(Integer.valueOf(p1));
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    public static void removeTasks(java.util.LinkedList p2)
    {
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
        try {
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_2 = p2.iterator();
        } catch (java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_3) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
            throw v2_3;
        }
        while (v2_2.hasNext()) {
            com.yunke.taskmanager.TaskRecorder.array.delete(((Integer) v2_2.next()).intValue());
        }
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        return;
    }

    public static varargs void removeTasks(int[] p4)
    {
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.lock();
        try {
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v0_1 = p4.length;
            int v1 = 0;
        } catch (java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v4_1) {
            com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
            throw v4_1;
        }
        while (v1 < v0_1) {
            com.yunke.taskmanager.TaskRecorder.array.delete(p4[v1]);
            v1++;
        }
        com.yunke.taskmanager.TaskRecorder.arrayWriteLock.unlock();
        return;
    }

    public static int swapSerialTaskId(String p3, int p4)
    {
        int v3_2;
        Integer v1_2 = ((Integer) com.yunke.taskmanager.TaskRecorder.serialGroupMap.get(p3));
        com.yunke.taskmanager.TaskRecorder.serialGroupMap.put(p3, Integer.valueOf(p4));
        if (v1_2 != null) {
            v3_2 = v1_2.intValue();
        } else {
            v3_2 = -1;
        }
        return v3_2;
    }

    private static String toNames(java.util.LinkedList p4)
    {
        if (p4 == null) {
            return "[]";
        } else {
            StringBuilder v0_1 = new StringBuilder();
            String v4_3 = p4.iterator();
            while (v4_3.hasNext()) {
                int v1_1 = ((com.yunke.taskmanager.Task) v4_3.next());
                String v2 = v1_1.getName();
                if ((v2 == null) || (v2.length() == 0)) {
                    v2 = v1_1.getClass().getSimpleName();
                }
                v0_1.append(v2);
                v0_1.append(32);
            }
            return v0_1.toString();
        }
    }

    public static void unbindEventTask(int p2)
    {
        int[] v1_2 = ((int[]) com.yunke.taskmanager.TaskRecorder.eventIdMap.remove(Integer.valueOf(p2)));
        if (v1_2 != null) {
            com.yunke.taskmanager.TaskRecorder.removeEventSuccessorForTask(p2, v1_2);
        }
        return;
    }

    public static void unbindEventTask(java.util.LinkedList p1)
    {
        if ((p1 != null) && (!p1.isEmpty())) {
            java.util.Iterator v1_1 = p1.iterator();
            while (v1_1.hasNext()) {
                com.yunke.taskmanager.TaskRecorder.unbindEventTask(((Integer) v1_1.next()).intValue());
            }
        }
        return;
    }

    public static void unbindTasks(android.content.Context p2)
    {
        if (p2 != 0) {
            com.yunke.taskmanager.TaskManager.getInstance().workPostDelay(new com.yunke.taskmanager.TaskRecorder$5(p2.hashCode()), 0);
        }
        return;
    }
}
