package WV;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.base.Callback;
import org.chromium.components.webauthn.WebauthnBrowserBridge;
import org.chromium.components.webauthn.WebauthnCredentialDetails;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1692pn implements Runnable {
    public final /* synthetic */ C0013An a;
    public final /* synthetic */ KJ b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte[] d;
    public final /* synthetic */ List e;
    public final /* synthetic */ long f;

    public /* synthetic */ RunnableC1692pn(C0013An c0013An, KJ kj, String str, byte[] bArr, List list, long j) {
        this.a = c0013An;
        this.b = kj;
        this.c = str;
        this.d = bArr;
        this.e = list;
        this.f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        final String str;
        RunnableC2011un runnableC2011un;
        final C0013An c0013An = this.a;
        final KJ kj = this.b;
        HJ[] hjArr = kj.h;
        if (hjArr != null && hjArr.length != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = kj.b;
        List<WebauthnCredentialDetails> list = this.e;
        if (!list.isEmpty()) {
            AbstractC1663pK.k(SystemClock.elapsedRealtime() - this.f, "WebAuthentication.CredentialFetchDuration.GmsCore");
        }
        if (c0013An.n == 6) {
            c0013An.n = 1;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WebauthnCredentialDetails webauthnCredentialDetails : list) {
            if (webauthnCredentialDetails.e) {
                if (!z) {
                    arrayList.add(webauthnCredentialDetails);
                } else {
                    HJ[] hjArr2 = kj.h;
                    int length = hjArr2.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (Arrays.equals(webauthnCredentialDetails.d, hjArr2[i].c)) {
                                arrayList.add(webauthnCredentialDetails);
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
        String str2 = this.c;
        final byte[] bArr = this.d;
        if (!z2 && arrayList.isEmpty() && C0013An.f() != 3) {
            c0013An.n = 1;
            c0013An.k(kj, str2, bArr, null);
            return;
        }
        if (Lr.a() >= 231206000) {
            str = str2;
            runnableC2011un = new RunnableC2011un(c0013An, kj, str, bArr, 2);
        } else {
            str = str2;
            runnableC2011un = null;
        }
        c0013An.n = 4;
        WebauthnBrowserBridge g = c0013An.g();
        V4 v4 = c0013An.b;
        Callback callback = new Callback() { // from class: WV.tn
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj) {
                C0013An.this.k(kj, str, bArr, (byte[]) obj);
            }
        };
        g.a();
        J.N.VJOOOOOZ(0, g.a, g, (WebauthnCredentialDetails[]) arrayList.toArray(new WebauthnCredentialDetails[arrayList.size()]), v4.d, callback, runnableC2011un, z2);
    }
}
