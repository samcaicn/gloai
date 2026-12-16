package WV;

import java.io.Serializable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ic, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1234ic implements InterfaceC1511my, Serializable {
    public transient InterfaceC1511my a;
    public final Object b;
    public final Class c;
    public final String d;
    public final String e;
    public final boolean f;

    public AbstractC1234ic(Object obj, Class cls, String str, String str2, boolean z) {
        this.b = obj;
        this.c = cls;
        this.d = str;
        this.e = str2;
        this.f = z;
    }

    public final InterfaceC1236ie c() {
        Class cls = this.c;
        if (this.f) {
            CK.a.getClass();
            return new C1404lH(cls);
        }
        return CK.a(cls);
    }
}
