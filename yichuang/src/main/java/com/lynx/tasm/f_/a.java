package com.lynx.tasm.f_;

import java.util.HashMap;

/* compiled from: LynxTheme.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private HashMap<String, String> a = new HashMap<>();
    private int b = 0;

    public boolean update(String str, String str2) {
        if (str == null || str.isEmpty() || str.startsWith("__")) {
            return false;
        }
        if (str2 == null) {
            this.a.remove(str);
        } else {
            this.a.put(str, str2);
        }
        this.b++;
        return true;
    }

    public boolean a(a aVar) {
        if (aVar == null) {
            return false;
        }
        this.a = aVar.a;
        this.b++;
        return true;
    }

    public void a(HashMap hashMap, String str) {
        hashMap.put(str, this.a);
    }
}
