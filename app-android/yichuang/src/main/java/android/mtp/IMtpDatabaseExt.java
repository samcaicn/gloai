package android.mtp;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IMtpDatabaseExt {
    default void rescanFile(String path, int handle, int format) {
    }

    default boolean getMtpDeviceProperty(int length, int property, char[] outStringValue) {
        return true;
    }

    default void quitSafely() {
    }

    default void releaseScanThread() {
    }
}
