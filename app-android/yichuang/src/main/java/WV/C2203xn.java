package WV;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.security.NoSuchAlgorithmException;
import org.chromium.base.Callback;
import org.chromium.components.webauthn.Fido2CredentialRequest$1;
import org.chromium.components.webauthn.cred_man.CredManSupportProvider;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C2203xn implements Callback {
    public final /* synthetic */ C0013An a;
    public final /* synthetic */ GJ b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ Origin d;
    public final /* synthetic */ Origin e;
    public final /* synthetic */ C2235yH f;

    public /* synthetic */ C2203xn(C0013An c0013An, GJ gj, Bundle bundle, Origin origin, Origin origin2, C2235yH c2235yH) {
        this.a = c0013An;
        this.b = gj;
        this.c = bundle;
        this.d = origin;
        this.e = origin2;
        this.f = c2235yH;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean z;
        byte[] bArr;
        RenderFrameHost.WebAuthSecurityChecksResults webAuthSecurityChecksResults = (RenderFrameHost.WebAuthSecurityChecksResults) obj;
        C0013An c0013An = this.a;
        int i = webAuthSecurityChecksResults.b;
        if (i != 0) {
            c0013An.m = 1;
            c0013An.l(i);
            return;
        }
        GJ gj = this.b;
        W4 w4 = gj.h;
        if (w4 != null && w4.c != 0) {
            z = false;
        } else {
            z = true;
        }
        c0013An.j = gj.q;
        V4 v4 = c0013An.b;
        WebContents webContents = v4.b;
        boolean c = I00.c(webContents, 1);
        Origin origin = this.d;
        if (!c) {
            C2235yH c2235yH = null;
            String e = C0013An.e(origin);
            byte[] bArr2 = gj.d;
            if (gj.s) {
                c2235yH = this.f;
            }
            byte[] c2 = c0013An.c(0, e, bArr2, webAuthSecurityChecksResults.a, c2235yH, gj.b.c, this.e);
            if (c2 == null) {
                c0013An.l(2);
                return;
            }
            bArr = c2;
        } else {
            bArr = null;
        }
        boolean d = I00.d(webContents);
        Bundle bundle = this.c;
        boolean z2 = c0013An.a;
        if (!d) {
            if (CredManSupportProvider.a() == -1) {
                if (!z2) {
                    Log.e("cr_Fido2Request", "Google Play Services' Fido2 API is not available.");
                    c0013An.l(29);
                    return;
                }
                try {
                    C1436ln b = C1436ln.b();
                    Uri parse = Uri.parse(C0013An.e(origin));
                    Fido2CredentialRequest$1 h = c0013An.h();
                    C1756qn c1756qn = new C1756qn(c0013An);
                    C1756qn c1756qn2 = new C1756qn(c0013An);
                    b.getClass();
                    C1436ln.d(v4, gj, parse, bArr, bundle, h, c1756qn, c1756qn2);
                    return;
                } catch (NoSuchAlgorithmException unused) {
                    c0013An.m = 8;
                    c0013An.l(9);
                    return;
                }
            }
            c0013An.g.d(gj, C0013An.e(origin), c0013An.o, bArr, c0013An.d, new C1756qn(c0013An));
            return;
        }
        if (!z && !gj.s && C0013An.f() == 2) {
            c0013An.g.d(gj, C0013An.e(origin), c0013An.o, bArr, c0013An.d, new C1756qn(c0013An));
            return;
        }
        if (!z2) {
            Log.e("cr_Fido2Request", "Google Play Services' Fido2PrivilegedApi is not available.");
            c0013An.l(29);
            return;
        }
        try {
            C1436ln b2 = C1436ln.b();
            Uri parse2 = Uri.parse(C0013An.e(origin));
            Fido2CredentialRequest$1 h2 = c0013An.h();
            C1756qn c1756qn3 = new C1756qn(c0013An);
            C1756qn c1756qn4 = new C1756qn(c0013An);
            b2.getClass();
            C1436ln.d(v4, gj, parse2, bArr, bundle, h2, c1756qn3, c1756qn4);
        } catch (NoSuchAlgorithmException unused2) {
            c0013An.m = 8;
            c0013An.l(9);
        }
    }
}
