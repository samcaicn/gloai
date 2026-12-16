package com.baidu.tiny.yu.UD.ab.ab;

import com.baidu.tiny.yu.UD.ab.Hx.yu.g;
import com.baidu.tiny.yu.UD.ab.Hx.yu.i;
import com.baidu.tiny.yu.UD.ab.ab.d;
import com.baidu.tiny.yu.UD.ab.z.yu.h;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class f implements e {
    private d c;
    private boolean d;
    private int b = 0;
    private StringBuilder a = new StringBuilder();

    public f() {
        this.a.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        this.c = new d();
    }

    @Override // com.baidu.tiny.yu.UD.ab.ab.e
    public void a(i iVar) {
        if (this.d) {
            this.a.append(">\n");
        }
        int i = this.b;
        this.b = i + 1;
        a(i);
        this.a.append('<');
        if (iVar.c() != null) {
            String a = this.c.a(iVar.c());
            if (a != null) {
                StringBuilder sb = this.a;
                sb.append(a);
                sb.append(":");
            } else {
                StringBuilder sb2 = this.a;
                sb2.append(iVar.c());
                sb2.append(":");
            }
        }
        this.a.append(iVar.b());
        List<d.a> a2 = this.c.a();
        if (!a2.isEmpty()) {
            for (d.a aVar : a2) {
                StringBuilder sb3 = this.a;
                sb3.append(" xmlns:");
                sb3.append(aVar.a());
                sb3.append("=\"");
                sb3.append(aVar.b());
                sb3.append("\"");
            }
        }
        this.d = true;
        for (com.baidu.tiny.yu.UD.ab.Hx.yu.a aVar2 : iVar.a().a()) {
            a(aVar2);
        }
    }

    private void a(com.baidu.tiny.yu.UD.ab.Hx.yu.a aVar) {
        this.a.append(" ");
        String a = this.c.a(aVar.b());
        if (a == null) {
            a = aVar.b();
        }
        if (a != null && !a.isEmpty()) {
            StringBuilder sb = this.a;
            sb.append(a);
            sb.append(':');
        }
        String a2 = h.a(aVar.d());
        StringBuilder sb2 = this.a;
        sb2.append(aVar.a());
        sb2.append('=');
        sb2.append('\"');
        sb2.append(a2);
        sb2.append('\"');
    }

    @Override // com.baidu.tiny.yu.UD.ab.ab.e
    public void a(g gVar) {
        this.b--;
        if (this.d) {
            this.a.append(" />\n");
        } else {
            a(this.b);
            this.a.append("</");
            if (gVar.b() != null) {
                StringBuilder sb = this.a;
                sb.append(gVar.b());
                sb.append(":");
            }
            this.a.append(gVar.a());
            this.a.append(">\n");
        }
        this.d = false;
    }

    @Override // com.baidu.tiny.yu.UD.ab.ab.e
    public void a(com.baidu.tiny.yu.UD.ab.Hx.yu.f fVar) {
        this.c.a(fVar);
    }

    @Override // com.baidu.tiny.yu.UD.ab.ab.e
    public void a(com.baidu.tiny.yu.UD.ab.Hx.yu.e eVar) {
        this.c.a(eVar);
    }

    private void a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.a.append("\t");
        }
    }

    public String a() {
        return this.a.toString();
    }
}
