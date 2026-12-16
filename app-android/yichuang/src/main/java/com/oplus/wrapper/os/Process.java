package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Process {
    public static final int THREAD_PRIORITY_TOP_APP_BOOST = getThreadPriorityTopAppBoost();
    public static final int THREAD_GROUP_BACKGROUND = getThreadGroupBackground();

    private Process() {
    }

    public static final int getUidForPid(int pid) {
        return android.os.Process.getUidForPid(pid);
    }

    public static final long getTotalMemory() {
        return android.os.Process.getTotalMemory();
    }

    public static final void readProcLines(String path, String[] reqFields, long[] outSizes) {
        android.os.Process.readProcLines(path, reqFields, outSizes);
    }

    public static final boolean isIsolated(int uid) {
        return android.os.Process.isIsolated();
    }

    public static final boolean readProcFile(String file, int[] format, String[] outStrings, long[] outLongs, float[] outFloats) {
        return android.os.Process.readProcFile(file, format, outStrings, outLongs, outFloats);
    }

    public static final void setThreadGroupAndCpuset(int tid, int group) throws IllegalArgumentException, SecurityException {
        android.os.Process.setThreadGroupAndCpuset(tid, group);
    }

    private static int getThreadPriorityTopAppBoost() {
        return -10;
    }

    private static int getThreadGroupBackground() {
        return 0;
    }
}
