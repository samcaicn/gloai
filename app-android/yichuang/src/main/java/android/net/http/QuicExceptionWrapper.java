package android.net.http;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class QuicExceptionWrapper extends QuicException {
    private final NetworkExceptionWrapper backend;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QuicExceptionWrapper(android.net.connectivity.org.chromium.net.QuicException e) {
        super(e.getMessage(), e);
        this.backend = new NetworkExceptionWrapper(e, true);
    }

    @Override // android.net.http.NetworkException
    public int getErrorCode() {
        return this.backend.getErrorCode();
    }

    @Override // android.net.http.NetworkException
    public boolean isImmediatelyRetryable() {
        return this.backend.isImmediatelyRetryable();
    }
}
