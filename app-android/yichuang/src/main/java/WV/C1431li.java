package WV;

import android.credentials.GetCredentialException;
import android.credentials.PrepareGetCredentialResponse;
import android.os.OutcomeReceiver;
import android.os.SystemClock;
import android.util.Log;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.li, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1431li implements OutcomeReceiver {
    public final /* synthetic */ RenderFrameHost a;
    public final /* synthetic */ KJ b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte[] d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ R4 f;
    public final /* synthetic */ C1756qn g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ long i;
    public final /* synthetic */ C1495mi j;

    public C1431li(C1495mi c1495mi, RenderFrameHost renderFrameHost, KJ kj, String str, byte[] bArr, byte[] bArr2, R4 r4, C1756qn c1756qn, boolean z, long j) {
        this.a = renderFrameHost;
        this.b = kj;
        this.c = str;
        this.d = bArr;
        this.e = bArr2;
        this.f = r4;
        this.g = c1756qn;
        this.h = z;
        this.i = j;
        this.j = c1495mi;
    }

    public final void onError(Throwable th) {
        String type;
        String message;
        GetCredentialException e = AbstractC1175hi.e(th);
        type = e.getType();
        message = e.getMessage();
        Log.e("cr_CredManHelper", "CredMan prepareGetCredential call failed: " + (type + " (" + message + ")"));
        C1495mi c1495mi = this.j;
        c1495mi.h = 1;
        c1495mi.b.b(29);
        C1559ni c1559ni = this.j.j;
        AbstractC1663pK.h(4, 5, "WebAuthentication.Android.CredManPrepareRequest");
    }

    public final void onResult(Object obj) {
        boolean hasCredentialResults;
        boolean hasAuthenticationResults;
        String str;
        PrepareGetCredentialResponse g = AbstractC1175hi.g(obj);
        C1495mi c1495mi = this.j;
        int i = c1495mi.h;
        if (i == 6) {
            c1495mi.h = 1;
            J.N.VJO(71, c1495mi.f.g().a, this.a);
            return;
        }
        int i2 = 3;
        if (i == 3) {
            hasCredentialResults = g.hasCredentialResults("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL");
            hasAuthenticationResults = g.hasAuthenticationResults();
            C1495mi c1495mi2 = this.j;
            c1495mi2.h = 4;
            C2318za c2318za = c1495mi2.b;
            RunnableC1303ji runnableC1303ji = new RunnableC1303ji(this, this.a, hasCredentialResults, hasAuthenticationResults, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            int i3 = c2318za.d;
            if (i3 == 4) {
                runnableC1303ji.run();
            } else if (i3 == 3) {
                runnableC1303ji.run();
                c2318za.b.run();
            } else if (i3 == 2) {
                c2318za.c = runnableC1303ji;
                c2318za.e = 3;
            } else {
                runnableC1303ji.run();
            }
            C1559ni c1559ni = this.j.j;
            if (hasCredentialResults) {
                i2 = 2;
            }
            AbstractC1663pK.h(i2, 5, "WebAuthentication.Android.CredManPrepareRequest");
            C1559ni c1559ni2 = this.j.j;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.i;
            AbstractC1663pK.k(elapsedRealtime, "WebAuthentication.Android.CredManPrepareRequestDuration");
            if (hasCredentialResults) {
                AbstractC1663pK.k(elapsedRealtime, "WebAuthentication.CredentialFetchDuration.CredMan");
                return;
            }
            return;
        }
        switch (i) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "WAITING_FOR_RP_ID_VALIDATION";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                str = "WAITING_FOR_CREDENTIAL_LIST";
                break;
            case 4:
                str = "WAITING_FOR_SELECTION";
                break;
            case 5:
                str = "REQUEST_SENT_TO_PLATFORM";
                break;
            case 6:
                str = "CANCEL_PENDING";
                break;
            case 7:
                str = "CANCEL_PENDING_RP_ID_VALIDATION_COMPLETE";
                break;
            default:
                str = "null";
                break;
        }
        Log.e("cr_CredManHelper", "CredMan prepareGetCredential request received a response while the state is " + str + ". Ignoring the response.");
    }
}
