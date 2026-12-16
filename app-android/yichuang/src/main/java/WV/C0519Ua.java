package WV;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.safebrowsing.SafeBrowsingResponse;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ua, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C0519Ua implements HG, EG {
    public final /* synthetic */ P8 a;
    public final /* synthetic */ O8 b;

    public /* synthetic */ C0519Ua(P8 p8, O8 o8) {
        this.a = p8;
        this.b = o8;
    }

    @Override // WV.HG
    public void b(Object obj) {
        SafeBrowsingResponse safeBrowsingResponse = (SafeBrowsingResponse) obj;
        this.b.a(this.a.a, 0, safeBrowsingResponse.b, safeBrowsingResponse.c, safeBrowsingResponse.a);
    }

    @Override // WV.EG
    public void d(Exception exc) {
        boolean z;
        int i;
        int i2;
        P8 p8 = this.a;
        p8.getClass();
        if (exc instanceof UnsupportedApiCallException) {
            i2 = 3;
        } else {
            z = true;
            if (exc instanceof ApiException) {
                ApiException apiException = (ApiException) exc;
                AbstractC1663pK.j(apiException.a(), "SafeBrowsing.GmsSafeBrowsingApi.ApiExceptionStatusCode");
                ConnectionResult connectionResult = apiException.a.d;
                if (connectionResult != null && connectionResult.b == 16) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
            } else {
                i = 1;
                AbstractC1663pK.c("SafeBrowsing.GmsSafeBrowsingApi.HasUnknownExceptionType", z);
                this.b.a(p8.a, i, 0, new int[0], 5);
            }
        }
        i = i2;
        z = false;
        AbstractC1663pK.c("SafeBrowsing.GmsSafeBrowsingApi.HasUnknownExceptionType", z);
        this.b.a(p8.a, i, 0, new int[0], 5);
    }
}
