package WV;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0625Yc extends AbstractC0651Zc {
    public final int l;
    public final C0682a4 m;
    public int n;

    public C0625Yc(Handler handler, RunnableC0081Dd runnableC0081Dd, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        super(handler, runnableC0081Dd, str, str2, str3, z, z2, false, z3);
        this.m = new C0682a4(0);
        this.l = 98;
    }

    @Override // WV.AbstractC0651Zc
    public final C1809rd b(Context context, Bundle bundle, C0521Uc c0521Uc) {
        C1809rd d = d(context, bundle);
        if (d == null) {
            return null;
        }
        this.m.add(d);
        d.j(this.i, c0521Uc);
        return d;
    }

    @Override // WV.AbstractC0651Zc
    public final void c(C1809rd c1809rd) {
        this.m.remove(c1809rd);
    }

    public final C1809rd d(Context context, Bundle bundle) {
        ComponentName componentName = null;
        if (this.m.c >= this.l) {
            Log.w("cr_ChildConnAllocator", "Ran out of UIDs to allocate.");
            return null;
        }
        String str = this.d;
        ComponentName componentName2 = new ComponentName(str, this.e);
        String str2 = this.f;
        if (str2 != null) {
            componentName = new ComponentName(str, str2);
        }
        String num = Integer.toString(this.n);
        this.n++;
        this.k.getClass();
        return new C1809rd(context, componentName2, componentName, this.g, this.h, bundle, num, false, this.j);
    }
}
