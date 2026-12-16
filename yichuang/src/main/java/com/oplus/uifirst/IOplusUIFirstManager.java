package com.oplus.uifirst;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.os.Bundle;
import android.util.IntArray;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusUIFirstManager extends IOplusCommonFeature {
    public static final String ANIMATION_END = "0";
    public static final int ANIMATION_SCENE = 5;
    public static final String APP_EXIT_ANIMATION = "2";
    public static final String APP_START_ANIMATION = "1";
    public static final int APP_STATUS_MOVE_TO_BG = 2;
    public static final int APP_STATUS_MOVE_TO_FG = 1;
    public static final int APP_STATUS_MOVE_TO_TOP = 5;
    public static final int APP_STATUS_PAUSE_ACTIVITY = 6;
    public static final int APP_STATUS_PROC_DIE = 3;
    public static final int APP_STATUS_RESUME_ACTIVITY = 4;
    public static final int APP_STATUS_START_ACTIVITY = 0;
    public static final int BOOST_ADD_FRAME_TASK_IMS = 401;
    public static final int BOOST_ANIMATION_TIMEOUT = 207;
    public static final int BOOST_COMMIT_TIMEOUT = 210;
    public static final int BOOST_FRAME_END = 204;
    public static final int BOOST_FRAME_TIMEOUT = 212;
    public static final int BOOST_INPUT_START = 402;
    public static final int BOOST_INPUT_TIMEOUT = 206;
    public static final int BOOST_INSETS_ANIMATION_TIMEOUT = 208;
    public static final int BOOST_MOVE_FG_IMS = 400;
    public static final int BOOST_OBTAIN_VIEW = 203;
    public static final int BOOST_SET_HWUITASK = 205;
    public static final int BOOST_TRAVERSAL_TIMEOUT = 209;
    public static final int CURRENT_COMM_PID_FOR_BINDER_THREAD_UX = -1;
    public static final IOplusUIFirstManager DEFAULT = new IOplusUIFirstManager() { // from class: com.oplus.uifirst.IOplusUIFirstManager.1
    };
    public static final int DISABLE_ASYNC_BINDER_THREAD_UX = 0;
    public static final int ENABLE_ASYNC_BINDER_THREAD_UX_ENQUEUE = 1;
    public static final int ENABLE_ASYNC_BINDER_THREAD_UX_INSERT_QUEUE = 2;
    public static final int FRAME_BOOST_END = 211;
    public static final int FRAME_BOOST_FRAME_START = 200;
    public static final int FRAME_BOOST_MOVE_BG = 202;
    public static final int FRAME_BOOST_MOVE_FG = 201;
    public static final int LAUNCHER_SCENE_SI = 4;
    public static final String LAUNCHER_SI_START = "4";
    public static final String NAME = "IOplusUIFirstManager";
    public static final int SET_UX_SCENE = 6;
    public static final int UIFIRST_OPT_CLEAR = 0;
    public static final int UIFIRST_OPT_RESET = 256;
    public static final int UIFIRST_OPT_SET = 128;
    public static final int UIFIRST_OPT_SET_PRIORITY = 512;
    public static final int UIFIRST_SCENE_ANIM = 16;
    public static final int UIFIRST_SCENE_ANIM_START = 8;
    public static final int UIFIRST_SCENE_CAMERA = 4;
    public static final int UIFIRST_SCENE_INPUT = 32;
    public static final int UIFIRST_SCENE_LAUNCH = 1;
    public static final int UIFIRST_SCENE_OPT_CLEAR = 0;
    public static final int UIFIRST_SCENE_OPT_SET = 128;
    public static final int UIFIRST_SCENE_SLIDE = 2;
    public static final int UIFIRST_TYPE_ANIMATOR_TASK = 4;
    public static final int UIFIRST_TYPE_HEAVY_TASK = 2;
    public static final int UIFIRST_TYPE_LIGHT_TASK = 1;
    public static final int UIFIRST_TYPE_LISTPICK_TASK = 8;

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusUIFirstManager;
    }

    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default void acquireLaunchBoost() {
    }

    default void acquireUxSceneBoost(String scene, int timeout) {
    }

    default void adjustUxProcess(String packageName, int status, int appPid, int renderThreadTid, IntArray hwuiTasks, boolean isRemoteAnimation, int uid) {
    }

    default void onAppStatusChanged(int status, String packageName, String activityName) {
    }

    default void onAppStatusChanged(int status, String packageName, String activityName, int uid) {
    }

    default void setTaskAnimation(String packageName, int type, int pid, int renderTid, String uxValue, String flag) {
    }

    default void setUxImFlag(int pid, int flag) {
    }

    default void setSchedAssistScene(String scene) {
    }

    default void enableUXTrace(boolean enable) {
    }

    default void enableUXTraceWithFlag(boolean enable, long flag) {
    }

    default void setUxThreadValue(int pid, int tid, String value) {
    }

    default void setUxThreadValueByFile(int pid, int tid, int value) {
    }

    default int[] getUxAppTids() {
        return null;
    }

    default void writeProcNode(String filePath, String val) {
    }

    default String readProcNode(String filePath) {
        return null;
    }

    default boolean checkUxRemoteAnimationList(String packageName) {
        return false;
    }

    default void setTaskAsRemoteAnimationUx(int appPid, int renderThreadTid, IntArray hwuiTasks, String packageName, boolean isRemoteAnimation) {
    }

    default void addApplicationGlThread(String packageName, int pid, int tid) {
    }

    default void addApplicationGlThread(String packageName, int uid, int pid, int tid) {
    }

    default void removeApplicationGlThread(String packageName, int pid, int tid) {
    }

    default int getApplicationGlThreadValue(String packageName) {
        return 0;
    }

    default void addApplicationHwuiTaskThread(String packageName, int uid, int pid, int tid) {
    }

    default void setApplicationKeyThreads(String packageName, int uid, int op, int pid, int[] tids) {
    }

    default void handleProcessStart(String packageName, int uid, int pid, boolean isolated, String processName) {
    }

    default void handleProcessStop(String packageName, int uid, int pid) {
    }

    default void setfpsgoparamforperformance() {
    }

    default void getfpsgoparamforreserve() {
    }

    default void backfpsgoparam() {
    }

    default void ofbSetFps(int pid, int tid, long fpsNs, long vsyncNs) {
    }

    default int ofbBoostHint(int pid, int tid, int hwtid1, int hwtid2, int stage, int groupId) {
        return 0;
    }

    default void mfbFrameHint(int stage, int data) {
    }

    default void mfbSetFrameBufferObject(long ptr) {
    }

    default void ofbEndFrame(int pid, int tid, long fnumber) {
    }

    default void adjustTopApp(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks) {
    }

    default void adjustTopApp(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks, int uid) {
    }

    default void setResumedApp(String pkgName, int uid, int pid) {
    }

    default void notifyUiSwitched(String uiInfo, int status) {
    }

    default void setProcessUxValue(int pid, int value) {
    }

    default void setRenderThreadTid(String packageName, int pid, int tid) {
    }

    default void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
    }

    default void setImFlag(int tid, int im) {
    }

    default void notifyRomUpdate() {
    }

    default void serviceReady() {
    }

    default void onScreenStateChanged(boolean screenOn) {
    }

    default void processMultiWindow(List<Bundle> windowInfos) {
    }

    default void onPanelRevealed(int items) {
    }

    default void onPanelHidden() {
    }

    default void dump(FileDescriptor fd, PrintWriter pw, String[] args) {
    }

    default void setBinderThreadUxFlag(int pid, int flag) {
    }
}
