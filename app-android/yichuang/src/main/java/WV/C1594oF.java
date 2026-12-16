package WV;

import org.chromium.device.nfc.NfcDelegate;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1594oF implements InterfaceC1637ow {
    public NfcDelegate a;
    public C1466mF b;

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1466mF c1466mF = this.b;
        if (c1466mF != null) {
            KL kl = c1466mF.c;
            if (kl != null) {
                kl.close();
                c1466mF.c = null;
            }
            this.b = null;
        }
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
