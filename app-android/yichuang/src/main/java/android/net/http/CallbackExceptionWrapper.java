package android.net.http;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CallbackExceptionWrapper extends CallbackException {
    /* JADX INFO: Access modifiers changed from: protected */
    public CallbackExceptionWrapper(android.net.connectivity.org.chromium.net.CallbackException e) {
        super(e.getMessage(), CronetExceptionTranslationUtils.maybeTranslateException(e.getCause()));
    }
}
