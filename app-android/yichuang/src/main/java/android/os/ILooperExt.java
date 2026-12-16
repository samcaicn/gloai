package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ILooperExt {
    default void initLoop(String threadName) {
    }

    default void startLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
    }

    default void stopLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
    }

    default void traceBegin(Message msg) {
    }

    default void traceEnd() {
    }

    default void dumpMessage() {
    }

    default void updatOplusMessage(long endTime) {
    }

    default void onLooperMsg(Message msg) {
    }

    default void showSlowLog(String msg) {
    }

    default boolean isPerfMonitorEnable() {
        return false;
    }

    default void dumpMergedQueue() {
    }
}
