package android.security.keystore.recovery;

import android.annotation.SystemApi;
import java.security.GeneralSecurityException;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class SessionExpiredException extends GeneralSecurityException {
    public SessionExpiredException(String msg) {
        super(msg);
    }
}
