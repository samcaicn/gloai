package WV;

import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0300Lo implements InterfaceC0162Gg {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0300Lo(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // WV.InterfaceC0162Gg
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                C0325Mo c0325Mo = (C0325Mo) obj;
                if (c0325Mo == null) {
                    c0325Mo = new C0325Mo(-3);
                }
                ((C2000uc) this.b).a(c0325Mo);
                return;
            default:
                C0325Mo c0325Mo2 = (C0325Mo) obj;
                synchronized (AbstractC0351No.c) {
                    try {
                        C2243yP c2243yP = AbstractC0351No.d;
                        ArrayList arrayList = (ArrayList) c2243yP.get((String) this.b);
                        if (arrayList != null) {
                            c2243yP.remove((String) this.b);
                            for (int i = 0; i < arrayList.size(); i++) {
                                ((InterfaceC0162Gg) arrayList.get(i)).accept(c0325Mo2);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
