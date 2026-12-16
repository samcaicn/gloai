package com.baidu.tiny.yu.UD.ab.Hx.yu;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class i {
    private String a;
    private String b;
    private b c;

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.a = str;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('<');
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append(":");
        }
        sb.append(this.b);
        sb.append('>');
        return sb.toString();
    }

    public b a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public void a(b bVar) {
        this.c = bVar;
    }
}
