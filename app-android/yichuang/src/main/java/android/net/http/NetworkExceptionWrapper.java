package android.net.http;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkExceptionWrapper extends NetworkException {
    private final android.net.connectivity.org.chromium.net.NetworkException backend;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkExceptionWrapper(android.net.connectivity.org.chromium.net.NetworkException backend) {
        this(backend, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkExceptionWrapper(android.net.connectivity.org.chromium.net.NetworkException backend, boolean expectQuicException) {
        super(backend.getMessage(), backend);
        this.backend = backend;
        if (!expectQuicException && (backend instanceof android.net.connectivity.org.chromium.net.QuicException)) {
            throw new IllegalArgumentException("Translating QuicException as NetworkException results in loss of information. Make sure you handle QuicException first. See the stacktrace for where the translation is being performed, and the cause for the exception being translated.");
        }
    }

    @Override // android.net.http.NetworkException
    public int getErrorCode() {
        return this.backend.getErrorCode();
    }

    @Override // android.net.http.NetworkException
    public boolean isImmediatelyRetryable() {
        return this.backend.immediatelyRetryable();
    }
}
