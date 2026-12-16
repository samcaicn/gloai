package android.net.connectivity.org.chromium.base.library_loader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ProcessInitException extends RuntimeException {
    public ProcessInitException(int errorCode) {
        super("errorCode=" + errorCode);
    }

    public ProcessInitException(int errorCode, Throwable failureCause) {
        super("errorCode=" + errorCode, failureCause);
    }
}
