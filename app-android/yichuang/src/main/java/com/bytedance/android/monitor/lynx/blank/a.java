package com.bytedance.android.monitor.lynx.blank;

import java.util.ArrayList;
import java.util.List;

/* compiled from: BlankDetectData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public String a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public List<C0023a> g;

    public void a(C0023a c0023a) {
        if (c0023a == null) {
            return;
        }
        if (this.g == null) {
            this.g = new ArrayList();
        }
        this.g.add(c0023a);
    }

    /* compiled from: BlankDetectData.java */
    /* renamed from: com.bytedance.android.monitor.lynx.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0023a {
        public int a;
        public int b;
        public int c;
        public int d;
        public String e;
        public float f;
        public float g;
        public float h;
        public int i = 0;
        public int j = 0;

        public String toString() {
            if (this.i == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("Element{left=");
                sb.append(this.a);
                sb.append(", right=");
                sb.append(this.b);
                sb.append(", top=");
                sb.append(this.c);
                sb.append(", bottom=");
                sb.append(this.d);
                sb.append(", result= ");
                sb.append(this.j == 1 ? "validate" : "invalidate");
                sb.append(", className='");
                sb.append(this.e);
                sb.append('\'');
                sb.append('}');
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Element{left=");
            sb2.append(this.a);
            sb2.append(", right=");
            sb2.append(this.b);
            sb2.append(", top=");
            sb2.append(this.c);
            sb2.append(", bottom=");
            sb2.append(this.d);
            sb2.append(", alpha=");
            sb2.append(this.f);
            sb2.append(", scaleX=");
            sb2.append(this.g);
            sb2.append(", scaleY=");
            sb2.append(this.h);
            sb2.append(", visibility=");
            sb2.append(this.i == 4 ? "invisible" : "gone");
            sb2.append(", className='");
            sb2.append(this.e);
            sb2.append('\'');
            sb2.append('}');
            return sb2.toString();
        }
    }

    public String toString() {
        return "BlankDetectData{template='" + this.a + "', percentage=" + this.b + ", width=" + this.c + ", height=" + this.d + ", alpha=" + this.e + ", elementCount=" + this.f + ", dataList=" + this.g + '}';
    }

    public String a() {
        return "BlankDetectData{template='" + this.a + "', percentage=" + this.b + ", width=" + this.c + ", height=" + this.d + ", alpha=" + this.e + ", elementCount=" + this.f + '}';
    }
}
