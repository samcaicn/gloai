package e.b.a.g;

import java.util.HashMap;
import java.util.HashSet;

/* compiled from: AllowEventFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b extends a {
    public b(HashSet<String> hashSet, HashMap<String, HashSet<String>> hashMap) {
        super(hashSet, hashMap);
    }

    @Override // e.b.a.g.a
    public boolean a(String str) {
        return !this.a.contains(str);
    }

    @Override // e.b.a.g.a
    public boolean c(HashSet<String> hashSet, String str) {
        return !hashSet.contains(str);
    }
}
