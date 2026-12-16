package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class ServiceStartNotAllowedException extends IllegalStateException {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceStartNotAllowedException(String message) {
        super(message);
    }

    public static ServiceStartNotAllowedException newInstance(boolean foreground, String message) {
        if (foreground) {
            return new ForegroundServiceStartNotAllowedException(message);
        }
        return new BackgroundServiceStartNotAllowedException(message);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        return null;
    }
}
