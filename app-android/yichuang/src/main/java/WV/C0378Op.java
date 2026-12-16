package WV;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Op, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0378Op extends GY {
    public static final C0352Np h = new Object();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public C0378Op(boolean z) {
        this.e = z;
    }

    @Override // WV.GY
    public final void b() {
        this.f = true;
    }

    public final void c(String str, boolean z) {
        HashMap hashMap = this.c;
        C0378Op c0378Op = (C0378Op) hashMap.get(str);
        if (c0378Op != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0378Op.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    c0378Op.c((String) obj, true);
                }
            }
            c0378Op.f = true;
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        NY ny = (NY) hashMap2.get(str);
        if (ny != null) {
            ny.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0378Op.class == obj.getClass()) {
            C0378Op c0378Op = (C0378Op) obj;
            if (this.b.equals(c0378Op.b) && this.c.equals(c0378Op.c) && this.d.equals(c0378Op.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
