package java.util.concurrent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ExecutionException extends Exception {
    private static final long serialVersionUID = 7830266012832686185L;

    /* JADX INFO: Access modifiers changed from: protected */
    public ExecutionException() {
    }

    protected ExecutionException(String message) {
        super(message);
    }

    public ExecutionException(String message, Throwable cause) {
        super(message, cause);
    }

    public ExecutionException(Throwable cause) {
        super(cause);
    }
}
