package WV;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0766bN {
    public final InterfaceC0830cN a;
    public final YM b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final ZS c = new Object();
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.ZS, java.lang.Object] */
    public C0766bN(InterfaceC0830cN interfaceC0830cN, YM ym) {
        this.a = interfaceC0830cN;
        this.b = ym;
    }

    public final void a() {
        InterfaceC0830cN interfaceC0830cN = this.a;
        if (interfaceC0830cN.d().c == EnumC0439Qy.b) {
            if (!this.e) {
                this.b.a();
                interfaceC0830cN.d().a(new InterfaceC0465Ry() { // from class: WV.aN
                    @Override // WV.InterfaceC0465Ry
                    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
                        EnumC0413Py enumC0413Py2 = EnumC0413Py.ON_START;
                        C0766bN c0766bN = C0766bN.this;
                        if (enumC0413Py == enumC0413Py2) {
                            c0766bN.h = true;
                        } else if (enumC0413Py == EnumC0413Py.ON_STOP) {
                            c0766bN.h = false;
                        }
                    }
                });
                this.e = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }
}
