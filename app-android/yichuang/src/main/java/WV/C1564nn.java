package WV;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.chromium.components.webauthn.WebauthnCredentialDetails;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1564nn implements EG, HG {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C1564nn(C0013An c0013An, boolean z, C0065Cn c0065Cn) {
        this.b = c0013An;
        this.a = z;
        this.c = c0065Cn;
    }

    @Override // WV.HG
    public void b(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            WebauthnCredentialDetails webauthnCredentialDetails = (WebauthnCredentialDetails) it.next();
            if (!this.a || webauthnCredentialDetails.f) {
                byte[][] bArr = (byte[][]) this.b;
                int length = bArr.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (Arrays.equals(bArr[i], webauthnCredentialDetails.d)) {
                        arrayList.add(webauthnCredentialDetails.d);
                        break;
                    }
                    i++;
                }
            }
        }
        long j = ((C0178Gw) this.c).a.a;
        if (j != 0) {
            J.N.VJO(70, j, (byte[][]) arrayList.toArray(new byte[0]));
        }
    }

    @Override // WV.EG
    public void d(Exception exc) {
        C0013An c0013An = (C0013An) this.b;
        if (this.a) {
            C0065Cn c0065Cn = (C0065Cn) this.c;
            if (c0065Cn.b == null) {
                c0065Cn.b = new C0039Bn(-1, 0L, false);
                c0065Cn.a();
            }
        }
        C2318za c2318za = c0013An.h;
        int i = c2318za.e;
        C2139wn c2139wn = c2318za.a;
        if (i == 4) {
            c2139wn.a(2);
            return;
        }
        if (i == 3) {
            c2318za.c.run();
        } else if (i == 2) {
            c2318za.f = 2;
            c2318za.d = 4;
        } else {
            c2139wn.a(2);
        }
    }

    public /* synthetic */ C1564nn(C0013An c0013An, byte[][] bArr, boolean z, C0178Gw c0178Gw) {
        this.b = bArr;
        this.a = z;
        this.c = c0178Gw;
    }
}
