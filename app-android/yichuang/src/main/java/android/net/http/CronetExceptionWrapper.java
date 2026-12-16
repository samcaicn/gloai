package android.net.http;

import android.net.connectivity.org.chromium.net.CronetException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
class CronetExceptionWrapper extends HttpException {
    /* JADX INFO: Access modifiers changed from: package-private */
    public CronetExceptionWrapper(CronetException e) {
        super(e.getMessage(), CronetExceptionTranslationUtils.maybeTranslateException(e.getCause()));
    }
}
