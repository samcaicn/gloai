package WV;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.ConnectionResult;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.components.webauthn.Fido2CredentialRequest$1;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ln, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1436ln {
    public static C1436ln a;

    /* JADX WARN: Type inference failed for: r1v0, types: [WV.tX, java.lang.Object] */
    public static boolean a() {
        C1307jm c1307jm = C1307jm.a;
        ?? obj = new Object();
        c1307jm.getClass();
        Context context = AbstractC0721ah.a;
        C1670pR e = C1670pR.e();
        try {
            TraceEvent i = TraceEvent.i("checkGooglePlayServicesAvailable", null);
            try {
                int b = C0458Rr.d.b(context, 20415000);
                if (i != null) {
                    i.close();
                }
                e.close();
                if (b == 0) {
                    return true;
                }
                int i2 = AbstractC1569ns.c;
                ConnectionResult.S(b);
                if (b == 1 || b == 2 || b == 3 || b == 9) {
                    PostTask.d(7, new RunnableC1243im(obj, context, b));
                    return false;
                }
                return false;
            } catch (Throwable th) {
                if (i != null) {
                    try {
                        i.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                e.close();
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.ln, java.lang.Object] */
    public static C1436ln b() {
        if (a == null) {
            a = new Object();
        }
        return a;
    }

    public static void c(V4 v4, String str, HG hg, EG eg) {
        C1372kn c1372kn = new C1372kn(v4.a, I00.b().a(v4.b));
        Parcel e = c1372kn.e();
        BinderC1308jn binderC1308jn = new BinderC1308jn();
        e.writeStrongBinder(binderC1308jn);
        e.writeString(str);
        ET d = c1372kn.d(5430, 4, e, binderC1308jn);
        d.d(hg);
        d.b(eg);
    }

    public static void d(V4 v4, GJ gj, Uri uri, byte[] bArr, Bundle bundle, Fido2CredentialRequest$1 fido2CredentialRequest$1, HG hg, EG eg) {
        C1050fn a2 = I00.b().a(v4.b);
        C1372kn c1372kn = new C1372kn(v4.a, a2);
        Parcel e = c1372kn.e();
        BinderC1308jn binderC1308jn = new BinderC1308jn(a2.c);
        e.writeStrongBinder(binderC1308jn);
        e.writeInt(1);
        switch (a2.g.a) {
            case 0:
                AbstractC0727an.e(gj, fido2CredentialRequest$1, e);
                break;
            default:
                int j = AbstractC0727an.j(e, 20293);
                int j2 = AbstractC0727an.j(e, 2);
                AbstractC0727an.e(gj, fido2CredentialRequest$1, e);
                AbstractC0727an.k(e, j2);
                int j3 = AbstractC0727an.j(e, 3);
                uri.writeToParcel(e, 0);
                AbstractC0727an.k(e, j3);
                if (bArr != null) {
                    int j4 = AbstractC0727an.j(e, 4);
                    e.writeByteArray(bArr);
                    AbstractC0727an.k(e, j4);
                }
                if (bundle != null) {
                    int j5 = AbstractC0727an.j(e, 5);
                    e.writeBundle(bundle);
                    AbstractC0727an.k(e, j5);
                }
                AbstractC0727an.k(e, j);
                break;
        }
        ET d = c1372kn.d(a2.d, 1, e, binderC1308jn);
        d.d(hg);
        d.b(eg);
    }
}
