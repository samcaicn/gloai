package com.oplus.uifirst;

import android.util.IntArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusUIFirstManagerExt {
    public static final int APP_STATUS_MOVE_TO_BG = 2;
    public static final int APP_STATUS_MOVE_TO_FG = 1;
    public static final int APP_STATUS_MOVE_TO_TOP = 5;
    public static final int APP_STATUS_RESUME_ACTIVITY = 4;
    public static final int APP_STATUS_START_ACTIVITY = 0;

    default void onAppStatusChanged(int status, String packageName, String activityName, int uid) {
    }

    default void setTaskAsRemoteAnimationUx(int appPid, int renderThreadTid, IntArray hwuiTasks, String packageName, boolean isRemoteAnimation) {
    }

    default void adjustUxProcess(String packageName, int status, int appPid, int renderThreadTid, IntArray hwuiTasks, boolean isRemoteAnimation, int uid) {
    }

    default void handleProcessStop(String packageName, int uid, int pid) {
    }

    default void addApplicationGlThread(String packageName, int uid, int pid, int tid) {
    }

    default void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
    }

    default void setUxThreadValue(int pid, int tid, String value) {
    }

    default void setUxThreadValueByFile(int pid, int tid, int value) {
    }

    default void setImFlag(int tid, int im) {
    }

    default void onPanelRevealed(int items) {
    }

    default void onPanelHidden() {
    }
}
