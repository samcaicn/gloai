package com.oplus.uifirst;

import android.util.IntArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusUIFirstManagerExtImpl implements IOplusUIFirstManagerExt {
    private OplusUIFirstManager mInstace = OplusUIFirstManager.getInstance();

    public OplusUIFirstManagerExtImpl(Object base) {
    }

    public void onAppStatusChanged(int status, String packageName, String activityName, int uid) {
        this.mInstace.onAppStatusChanged(status, packageName, activityName, uid);
    }

    public void setTaskAsRemoteAnimationUx(int appPid, int renderThreadTid, IntArray hwuiTasks, String packageName, boolean isRemoteAnimation) {
        this.mInstace.setTaskAsRemoteAnimationUx(appPid, renderThreadTid, hwuiTasks, packageName, isRemoteAnimation);
    }

    public void adjustUxProcess(String packageName, int status, int appPid, int renderThreadTid, IntArray hwuiTasks, boolean isRemoteAnimation, int uid) {
        this.mInstace.adjustUxProcess(packageName, status, appPid, renderThreadTid, hwuiTasks, isRemoteAnimation, uid);
    }

    public void handleProcessStop(String packageName, int uid, int pid) {
        this.mInstace.handleProcessStop(packageName, uid, pid);
    }

    public void addApplicationGlThread(String packageName, int uid, int pid, int tid) {
        this.mInstace.addApplicationGlThread(packageName, uid, pid, tid);
    }

    public void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
        this.mInstace.setRenderThreadTid(packageName, uid, pid, tid);
    }

    public void setUxThreadValue(int pid, int tid, String value) {
        this.mInstace.setUxThreadValue(pid, tid, value);
    }

    public void setUxThreadValueByFile(int pid, int tid, int value) {
        this.mInstace.setUxThreadValueByFile(pid, tid, value);
    }

    public void setImFlag(int tid, int im) {
        this.mInstace.setImFlag(tid, im);
    }

    public void onPanelRevealed(int items) {
        this.mInstace.onPanelRevealed(items);
    }

    public void onPanelHidden() {
        this.mInstace.onPanelHidden();
    }
}
