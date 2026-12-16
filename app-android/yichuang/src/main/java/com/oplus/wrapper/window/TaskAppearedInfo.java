package com.oplus.wrapper.window;

import android.app.ActivityManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TaskAppearedInfo {
    private final android.window.TaskAppearedInfo mTaskAppearedInfo;

    public TaskAppearedInfo(android.window.TaskAppearedInfo taskAppearedInfo) {
        this.mTaskAppearedInfo = taskAppearedInfo;
    }

    public ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.mTaskAppearedInfo.getTaskInfo();
    }
}
