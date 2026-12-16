package android.net.connectivity.org.chromium.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class QuicException extends NetworkException {
    public abstract int getQuicDetailedErrorCode();

    /* JADX INFO: Access modifiers changed from: protected */
    public QuicException(String message, Throwable cause) {
        super(message, cause);
    }
}
