package com.mob.mcl.b;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    private HashMap<String, Object> a;
    private boolean b;

    public b(HashMap<String, Object> hashMap) {
        this.a = hashMap;
        this.b = false;
    }

    private byte[] f() {
        HashMap<String, Object> hashMap = this.a;
        return ((hashMap == null || !hashMap.containsKey("body")) ? "{}" : (String) this.a.get("body")).getBytes();
    }

    public HashMap<String, Object> a() {
        return this.a;
    }

    public int b() {
        HashMap<String, Object> hashMap = this.a;
        if (hashMap != null) {
            return ((Integer) hashMap.get("code")).intValue();
        }
        return -1;
    }

    public InputStream c() {
        return new ByteArrayInputStream(f());
    }

    public InputStream d() {
        return new ByteArrayInputStream(f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, List<String>> e() {
        HashMap hashMap;
        HashMap hashMap2 = new HashMap();
        a(hashMap2, "apc", String.valueOf(this.b));
        HashMap<String, Object> hashMap3 = this.a;
        if (hashMap3 != null && hashMap3.containsKey("headers") && (hashMap = (HashMap) this.a.get("headers")) != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) entry.getValue());
                    hashMap2.put(entry.getKey(), arrayList);
                } else if (entry.getValue() instanceof List) {
                    hashMap2.put(entry.getKey(), (List) entry.getValue());
                }
            }
        }
        return hashMap2;
    }

    private void a(HashMap<String, List<String>> hashMap, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        hashMap.put(str, arrayList);
    }

    public b(HashMap<String, Object> hashMap, boolean z) {
        this.a = hashMap;
        this.b = z;
    }
}
