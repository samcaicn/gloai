package com.oplus.osense;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusUserAwareManagerExt {
    default boolean reportKeyThread(String threadName, int tid, int pid, int supportedEventId, Bundle extra) {
        return false;
    }

    default boolean removeKeyThread(String threadName, int pid, int tid) {
        return false;
    }

    default boolean requestSysResource(int eventId, int expectedWorkDurationMs, Bundle extra) {
        return false;
    }

    default boolean releaseSysResource(int eventId) {
        return false;
    }

    default boolean notifyAppUiProcessCreated(String pkgName, String processName, int pid, int renderTid, boolean isTopApp) {
        return false;
    }

    default boolean notifyAppRenderThreadCreated(String pkgName, int pid, int renderTid, int uid) {
        return false;
    }

    default boolean notifyProcessKilled(String pkgName, int pid) {
        return false;
    }

    default boolean notifyTopAppChanged(String pkgName, int pid, int uid) {
        return false;
    }

    default boolean notifyUiSwitched(String uiInfo, int status) {
        return false;
    }

    default boolean notifyFg1AppChanged(String pkgName, int pid, boolean isVisible) {
        return false;
    }

    default boolean notifyFg2AppChanged(String pkgName, int pid, boolean isVisible) {
        return false;
    }

    default boolean notifyAppChangedToBg(String pkgName, int pid) {
        return false;
    }

    default boolean notifyActivityPaused(String pkgName, String activityName, int pid) {
        return false;
    }

    default boolean reportAppGlThreadAdded(String pkgName, int pid, int tid, int uid) {
        return false;
    }

    default boolean reportAppGlThreadRemoved(String pkgName, int pid, int tid) {
        return false;
    }

    default boolean reportAppHwuiTaskAdded(String pkgName, int pid, int tid) {
        return false;
    }
}
