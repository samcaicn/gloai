package WV;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0599Xc extends AbstractC0651Zc {
    public final C1809rd[] l;
    public final ArrayList m;
    public final HashMap n;

    public C0599Xc(Handler handler, RunnableC0081Dd runnableC0081Dd, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5) {
        super(handler, runnableC0081Dd, str, str2, null, z, z2, z3, z5);
        this.l = new C1809rd[i];
        this.m = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.m.add(Integer.valueOf(i2));
        }
        if (z4) {
            this.n = new HashMap();
        } else {
            this.n = null;
        }
    }

    @Override // WV.AbstractC0651Zc
    public final C1809rd b(Context context, Bundle bundle, C0521Uc c0521Uc) {
        int i;
        ArrayList arrayList = this.m;
        ComponentName componentName = null;
        if (arrayList.isEmpty()) {
            Log.w("cr_ChildConnAllocator", "Ran out of services to allocate.");
            return null;
        }
        HashMap hashMap = this.n;
        if (hashMap != null && arrayList.size() < 2) {
            Log.w("cr_ChildConnAllocator", "Ran out of services for fallback.");
            return null;
        }
        int intValue = ((Integer) arrayList.remove(0)).intValue();
        StringBuilder sb = new StringBuilder();
        String str = this.e;
        sb.append(str);
        sb.append(intValue);
        String sb2 = sb.toString();
        String str2 = this.d;
        ComponentName componentName2 = new ComponentName(str2, sb2);
        if (hashMap != null) {
            i = ((Integer) arrayList.remove(0)).intValue();
            componentName = new ComponentName(str2, str + i);
        } else {
            i = -1;
        }
        ComponentName componentName3 = componentName;
        this.k.getClass();
        C1809rd c1809rd = new C1809rd(context, componentName2, componentName3, this.g, this.h, bundle, null, true, this.j);
        this.l[intValue] = c1809rd;
        if (hashMap != null) {
            hashMap.put(c1809rd, Integer.valueOf(i));
        }
        c1809rd.j(this.i, c0521Uc);
        return c1809rd;
    }

    @Override // WV.AbstractC0651Zc
    public final void c(C1809rd c1809rd) {
        C1809rd[] c1809rdArr = this.l;
        int indexOf = Arrays.asList(c1809rdArr).indexOf(c1809rd);
        if (indexOf == -1) {
            Log.e("cr_ChildConnAllocator", "Unable to find connection to free.");
            return;
        }
        c1809rdArr[indexOf] = null;
        ArrayList arrayList = this.m;
        arrayList.add(Integer.valueOf(indexOf));
        HashMap hashMap = this.n;
        if (hashMap != null) {
            Integer num = (Integer) hashMap.remove(c1809rd);
            num.getClass();
            arrayList.add(num);
        }
    }
}
