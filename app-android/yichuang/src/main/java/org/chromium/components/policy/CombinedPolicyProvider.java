package org.chromium.components.policy;

import WV.AbstractC2044vI;
import WV.C1980uI;
import WV.I8;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CombinedPolicyProvider {
    public static CombinedPolicyProvider f;
    public long a;
    public PolicyConverter b;
    public C1980uI c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();

    public CombinedPolicyProvider() {
        new ArrayList();
    }

    public static CombinedPolicyProvider a() {
        if (f == null) {
            f = new CombinedPolicyProvider();
        }
        return f;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [WV.uI, WV.vI] */
    public static CombinedPolicyProvider linkNative(long j, PolicyConverter policyConverter) {
        CombinedPolicyProvider a = a();
        a.a = j;
        a.b = policyConverter;
        if (j != 0) {
            ArrayList arrayList = a.d;
            Log.i("cr_CombinedPProvider", "#linkNativeInternal() " + arrayList.size());
            if (arrayList.isEmpty()) {
                ?? abstractC2044vI = new AbstractC2044vI();
                a.c = abstractC2044vI;
                abstractC2044vI.b = 0;
                abstractC2044vI.a = a;
                Log.i("cr_PolicyProvider", "#setManagerAndSource() " + abstractC2044vI.b);
            }
            a.refreshPolicies();
        }
        return a();
    }

    public final void b(I8 i8) {
        boolean z;
        String valueOf = String.valueOf(i8);
        boolean z2 = false;
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.d;
        Log.i("cr_CombinedPProvider", "#registerProvider() provider:" + valueOf + " isPolicyCacheEnabled:" + z + " policyProvidersSize:" + arrayList.size());
        if (this.c != null) {
            z2 = true;
        }
        if (z2) {
            this.c = null;
        }
        arrayList.add(i8);
        this.e.add(null);
        i8.b = arrayList.size() - 1;
        i8.a = this;
        i8.getClass();
        i8.c.registerReceiver(i8.d, new IntentFilter("android.intent.action.APPLICATION_RESTRICTIONS_CHANGED"), null, new Handler(ThreadUtils.c()), 0);
        Log.i("cr_PolicyProvider", "#setManagerAndSource() " + i8.b);
        if (this.a != 0) {
            i8.b();
        }
    }

    public final void refreshPolicies() {
        C1980uI c1980uI = this.c;
        if (c1980uI != null) {
            c1980uI.b();
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                break;
            }
            arrayList.set(i2, null);
            i2++;
        }
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((AbstractC2044vI) obj).b();
        }
    }
}
