package ca.da.ca.ea;

import java.util.HashMap;
import java.util.HashSet;

/* compiled from: AllowEventFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends a {
    public b(HashSet<String> hashSet, HashMap<String, HashSet<String>> hashMap) {
        super(hashSet, hashMap);
    }

    @Override // ca.da.ca.ea.a
    public boolean a(String str) {
        return !this.f328a.contains(str);
    }

    @Override // ca.da.ca.ea.a
    public boolean a(HashSet<String> hashSet, String str) {
        return !hashSet.contains(str);
    }
}
