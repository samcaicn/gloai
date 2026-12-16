package WV;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TM implements WM {
    public final XM a;
    public boolean b;
    public Bundle c;
    public final YS d;

    public TM(XM xm, OY oy) {
        this.a = xm;
        this.d = new YS(new SM(oy));
    }

    @Override // WV.WM
    public final Bundle a() {
        Bundle a = AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            a.putAll(bundle);
        }
        for (Map.Entry entry : ((UM) this.d.a()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a2 = ((LM) entry.getValue()).a.e.a();
            if (!a2.isEmpty()) {
                a.putBundle(str, a2);
            }
        }
        this.b = false;
        return a;
    }

    public final void b() {
        if (!this.b) {
            Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle a2 = AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
            Bundle bundle = this.c;
            if (bundle != null) {
                a2.putAll(bundle);
            }
            if (a != null) {
                a2.putAll(a);
            }
            this.c = a2;
            this.b = true;
        }
    }
}
