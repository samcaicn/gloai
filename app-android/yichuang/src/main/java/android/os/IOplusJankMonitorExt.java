package android.os;

import android.graphics.HardwareRenderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IOplusJankMonitorExt {
    default void setLaunchStageTime(String processName, String type, long startTime) {
    }

    default void stopLaunchTrace(String launchedShortComponentName, boolean launchedActivityProcessRunning, int pid, long timestamp, String launchedFromPackage, String stageInfo) {
    }

    default void startLaunchTrace(boolean processRunning, String shortComponentName, int pid, int resultCode) {
    }

    default void appStartMemoryStateCapture(String shortComponentName, int pid, String memoryState) {
    }

    default boolean forceUpdateTrace(boolean processRunning, String launchedActivityPkg, String lastLaunchedActivityPkg) {
        return false;
    }

    default void addRenderThreadMonitor(String packageName, HardwareRenderer threadedRenderer) {
    }

    default void removeRenderThreadMonitor(String packageName, HardwareRenderer threadedRenderer) {
    }
}
