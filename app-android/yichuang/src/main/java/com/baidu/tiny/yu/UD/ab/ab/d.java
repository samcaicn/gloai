package com.baidu.tiny.yu.UD.ab.ab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class d {
    private List<a> a = new ArrayList();
    private List<a> b = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class a {
        private String a;
        private String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a == null && aVar.a != null) {
                return false;
            }
            if (this.b == null && aVar.b != null) {
                return false;
            }
            String str = this.a;
            if (str != null && !str.equals(aVar.a)) {
                return false;
            }
            String str2 = this.b;
            return str2 == null || str2.equals(aVar.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        private a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    public void a(com.baidu.tiny.yu.UD.ab.Hx.yu.f fVar) {
        a aVar = new a(fVar.a(), fVar.b());
        this.a.add(aVar);
        this.b.add(aVar);
    }

    public void a(com.baidu.tiny.yu.UD.ab.Hx.yu.e eVar) {
        a aVar = new a(eVar.a(), eVar.b());
        this.a.remove(aVar);
        this.b.remove(aVar);
    }

    public String a(String str) {
        if (str == null) {
            return null;
        }
        for (a aVar : this.a) {
            if (aVar.b.equals(str)) {
                return aVar.a;
            }
        }
        return null;
    }

    public List<a> a() {
        if (!this.b.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.b);
            this.b.clear();
            return arrayList;
        }
        return Collections.emptyList();
    }
}
