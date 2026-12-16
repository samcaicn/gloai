package WV;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class M2 {
    public static ApiException a(Status status) {
        if (status.c != null) {
            return new ApiException(status);
        }
        return new ApiException(status);
    }
}
