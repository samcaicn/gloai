package android.security;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class KeyChainException extends Exception {
    public KeyChainException() {
    }

    public KeyChainException(String detailMessage) {
        super(detailMessage);
    }

    public KeyChainException(String message, Throwable cause) {
        super(message, cause);
    }

    public KeyChainException(Throwable cause) {
        super(cause == null ? null : cause.toString(), cause);
    }
}
