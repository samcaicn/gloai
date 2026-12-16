package dalvik.system;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
final class TransactionAbortError extends InternalError {
    private TransactionAbortError() {
    }

    private TransactionAbortError(String detailMessage) {
        super(detailMessage);
    }

    private TransactionAbortError(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }

    private TransactionAbortError(Throwable cause) {
        this(cause == null ? null : cause.toString(), cause);
    }
}
