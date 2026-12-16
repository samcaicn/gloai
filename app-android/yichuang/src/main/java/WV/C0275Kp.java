package WV;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0275Kp implements InterfaceC0223Ip {
    public final /* synthetic */ C0301Lp a;

    public C0275Kp(C0301Lp c0301Lp) {
        this.a = c0301Lp;
    }

    @Override // WV.InterfaceC0223Ip
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean N;
        C0301Lp c0301Lp = this.a;
        int i = 0;
        if (c0301Lp.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            N = false;
        } else {
            ArrayList arrayList3 = c0301Lp.d;
            V9 v9 = (V9) arrayList3.get(arrayList3.size() - 1);
            c0301Lp.h = v9;
            ArrayList arrayList4 = v9.a;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList4.get(i2);
                i2++;
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) obj).b;
                if (abstractComponentCallbacksC1117gp != null) {
                    abstractComponentCallbacksC1117gp.m = true;
                }
            }
            N = c0301Lp.N(arrayList, arrayList2, -1, 0);
        }
        if (!c0301Lp.n.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                linkedHashSet.addAll(C0301Lp.C((V9) obj2));
            }
            ArrayList arrayList5 = c0301Lp.n;
            int size3 = arrayList5.size();
            while (i < size3) {
                Object obj3 = arrayList5.get(i);
                i++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        return N;
    }
}
