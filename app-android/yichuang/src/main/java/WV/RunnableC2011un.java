package WV;

import android.net.Uri;
import android.os.Parcel;
import android.util.Log;
import org.chromium.content_public.browser.WebContents;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.un, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2011un implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0013An b;
    public final /* synthetic */ KJ c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ byte[] e;

    public /* synthetic */ RunnableC2011un(C0013An c0013An, KJ kj, Object obj, byte[] bArr, int i) {
        this.a = i;
        this.b = c0013An;
        this.c = kj;
        this.d = obj;
        this.e = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C0013An c0013An = this.b;
                c0013An.getClass();
                c0013An.k(this.c, C0013An.e((Origin) this.d), this.e, null);
                return;
            case 1:
                C0013An c0013An2 = this.b;
                c0013An2.getClass();
                c0013An2.k(this.c, C0013An.e((Origin) this.d), this.e, null);
                return;
            default:
                C0013An c0013An3 = this.b;
                if (c0013An3.n == 5) {
                    Log.e("cr_Fido2Request", "Received a second credential selection while the first still in progress.");
                    return;
                }
                c0013An3.n = 5;
                I00 b = I00.b();
                V4 v4 = c0013An3.b;
                WebContents webContents = v4.b;
                C1372kn c1372kn = new C1372kn(v4.a, b.a(webContents));
                Parcel e = c1372kn.e();
                BinderC1308jn binderC1308jn = new BinderC1308jn(I00.b().a(webContents).c);
                e.writeStrongBinder(binderC1308jn);
                e.writeInt(1);
                AbstractC0727an.b(this.c, Uri.parse((String) this.d), this.e, null, e);
                ET d = c1372kn.d(5442, 5, e, binderC1308jn);
                d.d(new C1756qn(c0013An3));
                d.b(new C1756qn(c0013An3));
                return;
        }
    }
}
