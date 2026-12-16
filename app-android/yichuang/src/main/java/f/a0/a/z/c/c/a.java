package f.a0.a.z.c.c;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public List<c> a = new ArrayList();

    public final void a(Set<String> set) {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.a) {
            if (!set.contains(cVar.f70h)) {
                arrayList.add(cVar);
            }
        }
        this.a = arrayList;
    }
}
