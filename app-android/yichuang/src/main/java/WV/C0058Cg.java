package WV;

import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0058Cg implements XY {
    public final /* synthetic */ C0084Dg a;

    public C0058Cg(C0084Dg c0084Dg) {
        this.a = c0084Dg;
    }

    @Override // WV.XY
    public final void a(int i) {
        ResultAnd a;
        C0084Dg c0084Dg = this.a;
        c0084Dg.getClass();
        if (i != 0) {
            MojoException mojoException = new MojoException(i);
            c0084Dg.close();
            InterfaceC1876sg interfaceC1876sg = c0084Dg.e;
            if (interfaceC1876sg != null) {
                interfaceC1876sg.a(mojoException);
                return;
            }
            return;
        }
        do {
            try {
                a = C0084Dg.a(c0084Dg.b, c0084Dg.d);
            } catch (MojoException e) {
                c0084Dg.close();
                InterfaceC1876sg interfaceC1876sg2 = c0084Dg.e;
                if (interfaceC1876sg2 != null) {
                    interfaceC1876sg2.a(e);
                    return;
                }
                return;
            }
        } while (((Boolean) a.b).booleanValue());
        int i2 = a.a;
        if (i2 != 17) {
            MojoException mojoException2 = new MojoException(i2);
            c0084Dg.close();
            InterfaceC1876sg interfaceC1876sg3 = c0084Dg.e;
            if (interfaceC1876sg3 != null) {
                interfaceC1876sg3.a(mojoException2);
            }
        }
    }
}
