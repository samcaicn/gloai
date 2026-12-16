package com.mob.mcl.c;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g {
    private static g a;
    private List<Map<String, Object>> b;

    private g() {
    }

    public static g a() {
        if (a == null) {
            synchronized (g.class) {
                if (a == null) {
                    a = new g();
                }
            }
        }
        return a;
    }

    public boolean b() {
        List<Map<String, Object>> list = this.b;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List<Map<String, Object>> c() {
        return this.b;
    }

    public void b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.b;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.b.remove(map);
    }

    public void a(Map<String, Object> map) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(map);
    }
}
