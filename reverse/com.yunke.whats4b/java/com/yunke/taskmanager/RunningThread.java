package com.yunke.taskmanager;
public final enum class RunningThread extends java.lang.Enum {
    private static final synthetic com.yunke.taskmanager.RunningThread[] $VALUES;
    public static final enum com.yunke.taskmanager.RunningThread BACKGROUND_THREAD;
    public static final enum com.yunke.taskmanager.RunningThread BACKGROUND_THREAD_SYNC;
    public static final enum com.yunke.taskmanager.RunningThread UI_THREAD;
    public static final enum com.yunke.taskmanager.RunningThread UI_THREAD_SYNC;

    static RunningThread()
    {
        com.yunke.taskmanager.RunningThread v0_1 = new com.yunke.taskmanager.RunningThread("UI_THREAD", 0);
        com.yunke.taskmanager.RunningThread.UI_THREAD = v0_1;
        com.yunke.taskmanager.RunningThread v1_2 = new com.yunke.taskmanager.RunningThread("UI_THREAD_SYNC", 1);
        com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC = v1_2;
        com.yunke.taskmanager.RunningThread v3_1 = new com.yunke.taskmanager.RunningThread("BACKGROUND_THREAD", 2);
        com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD = v3_1;
        com.yunke.taskmanager.RunningThread v5_2 = new com.yunke.taskmanager.RunningThread("BACKGROUND_THREAD_SYNC", 3);
        com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD_SYNC = v5_2;
        com.yunke.taskmanager.RunningThread[] v7_2 = new com.yunke.taskmanager.RunningThread[4];
        v7_2[0] = v0_1;
        v7_2[1] = v1_2;
        v7_2[2] = v3_1;
        v7_2[3] = v5_2;
        com.yunke.taskmanager.RunningThread.$VALUES = v7_2;
        return;
    }

    private RunningThread(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.taskmanager.RunningThread valueOf(String p1)
    {
        return ((com.yunke.taskmanager.RunningThread) Enum.valueOf(com.yunke.taskmanager.RunningThread, p1));
    }

    public static com.yunke.taskmanager.RunningThread[] values()
    {
        return ((com.yunke.taskmanager.RunningThread[]) com.yunke.taskmanager.RunningThread.$VALUES.clone());
    }

    public boolean isRunningInUIThread()
    {
        if ((this != com.yunke.taskmanager.RunningThread.UI_THREAD) && (com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC != this)) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public boolean isRunningThreadCorrect()
    {
        int v0_1;
        int v2 = 1;
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (v0_1 != this.isRunningInUIThread()) {
            v2 = 0;
        }
        return v2;
    }
}
