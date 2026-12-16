package WV;

import java.nio.ByteBuffer;
import org.chromium.components.webauthn.InternalAuthenticator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C0178Gw implements M4, L4, N4 {
    public final /* synthetic */ InternalAuthenticator a;

    @Override // WV.N4
    public void a(int i, C0754bB c0754bB, AbstractC0713aZ abstractC0713aZ) {
        ByteBuffer b;
        long j = this.a.a;
        if (j != 0) {
            if (c0754bB == null) {
                b = null;
            } else {
                b = c0754bB.b();
            }
            J.N.VIJO(10, i, j, b);
        }
    }

    @Override // WV.M4
    public void b(boolean z) {
        long j = this.a.a;
        if (j != 0) {
            J.N.VJZ(10, j, z);
        }
    }

    @Override // WV.L4
    public void c(int i, C0017Ar c0017Ar, AbstractC0713aZ abstractC0713aZ) {
        ByteBuffer b;
        long j = this.a.a;
        if (j != 0) {
            if (c0017Ar == null) {
                b = null;
            } else {
                b = c0017Ar.b();
            }
            J.N.VIJO(9, i, j, b);
        }
    }
}
