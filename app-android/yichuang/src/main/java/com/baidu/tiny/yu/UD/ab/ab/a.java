package com.baidu.tiny.yu.UD.ab.ab;

import com.baidu.tiny.yu.UD.ab.Hx.yu.g;
import com.baidu.tiny.yu.UD.ab.Hx.yu.h;
import com.baidu.tiny.yu.UD.ab.Hx.yu.i;
import com.baidu.tiny.yu.UD.ab.Hx.yu.j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a {
    private ByteOrder a = ByteOrder.LITTLE_ENDIAN;
    private com.baidu.tiny.yu.UD.ab.Hx.d b;
    private String[] c;
    private ByteBuffer d;
    private e e;

    public a(ByteBuffer byteBuffer) {
        this.d = byteBuffer.duplicate();
        this.d.order(this.a);
    }

    private com.baidu.tiny.yu.UD.ab.Hx.yu.a b() {
        String[] strArr;
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        com.baidu.tiny.yu.UD.ab.Hx.yu.a aVar = new com.baidu.tiny.yu.UD.ab.Hx.yu.a();
        if (i > 0) {
            aVar.b(this.b.a(i));
        }
        aVar.a(this.b.a(i2));
        if (aVar.a().isEmpty() && (strArr = this.c) != null && i2 < strArr.length) {
            aVar.a(strArr[i2]);
        }
        int i3 = this.d.getInt();
        if (i3 > 0) {
            aVar.c(this.b.a(i3));
        }
        com.baidu.tiny.yu.UD.ab.z.b.a(this.d, this.b);
        return aVar;
    }

    private com.baidu.tiny.yu.UD.ab.Hx.a c() {
        if (!this.d.hasRemaining()) {
            return null;
        }
        long position = this.d.position();
        int c = com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        int c2 = com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        long b = com.baidu.tiny.yu.UD.ab.z.a.b(this.d);
        if (c == 0) {
            return new com.baidu.tiny.yu.UD.ab.Hx.yu.c(c, c2, b);
        }
        if (c == 1) {
            com.baidu.tiny.yu.UD.ab.Hx.e eVar = new com.baidu.tiny.yu.UD.ab.Hx.e(c, c2, b);
            eVar.b(com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
            eVar.d(com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
            eVar.a(com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
            eVar.c(com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
            eVar.e(com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
            this.d.position((int) (position + c2));
            return eVar;
        }
        if (c == 3) {
            return new com.baidu.tiny.yu.UD.ab.Hx.yu.d(c, c2, b);
        }
        if (c != 384) {
            switch (c) {
                case 256:
                case 257:
                case 258:
                case 259:
                case 260:
                    h hVar = new h(c, c2, b);
                    hVar.b((int) com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
                    hVar.a((int) com.baidu.tiny.yu.UD.ab.z.a.b(this.d));
                    this.d.position((int) (position + c2));
                    return hVar;
                default:
                    throw new com.baidu.tiny.yu.UD.ab.yu.a("Unexpected chunk type:" + c);
            }
        }
        this.d.position((int) (position + c2));
        return new j(c, c2, b);
    }

    private com.baidu.tiny.yu.UD.ab.Hx.yu.e d() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        com.baidu.tiny.yu.UD.ab.Hx.yu.e eVar = new com.baidu.tiny.yu.UD.ab.Hx.yu.e();
        if (i > 0) {
            eVar.a(this.b.a(i));
        }
        if (i2 > 0) {
            eVar.b(this.b.a(i2));
        }
        return eVar;
    }

    private com.baidu.tiny.yu.UD.ab.Hx.yu.f e() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        com.baidu.tiny.yu.UD.ab.Hx.yu.f fVar = new com.baidu.tiny.yu.UD.ab.Hx.yu.f();
        if (i > 0) {
            fVar.a(this.b.a(i));
        }
        if (i2 > 0) {
            fVar.b(this.b.a(i2));
        }
        return fVar;
    }

    private g f() {
        g gVar = new g();
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        if (i > 0) {
            gVar.b(this.b.a(i));
        }
        gVar.a(this.b.a(i2));
        e eVar = this.e;
        if (eVar != null) {
            eVar.a(gVar);
        }
        return gVar;
    }

    private i g() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        i iVar = new i();
        if (i > 0) {
            iVar.b(this.b.a(i));
        }
        iVar.a(this.b.a(i2));
        com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        int c = com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        com.baidu.tiny.yu.UD.ab.z.a.c(this.d);
        com.baidu.tiny.yu.UD.ab.Hx.yu.b bVar = new com.baidu.tiny.yu.UD.ab.Hx.yu.b(c);
        for (int i3 = 0; i3 < c; i3++) {
            com.baidu.tiny.yu.UD.ab.Hx.yu.a b = b();
            if (this.e != null) {
                b.d(b.c());
                bVar.a(i3, b);
            }
        }
        iVar.a(bVar);
        e eVar = this.e;
        if (eVar != null) {
            eVar.a(iVar);
        }
        return iVar;
    }

    public void a() {
        com.baidu.tiny.yu.UD.ab.Hx.a c;
        com.baidu.tiny.yu.UD.ab.Hx.a c2 = c();
        if (c2 == null) {
            return;
        }
        if ((c2.b() == 3 || c2.b() == 0) && (c = c()) != null) {
            com.baidu.tiny.yu.UD.ab.z.b.a(1, c.b());
            this.b = com.baidu.tiny.yu.UD.ab.z.b.a(this.d, (com.baidu.tiny.yu.UD.ab.Hx.e) c);
            com.baidu.tiny.yu.UD.ab.Hx.a c3 = c();
            if (c3 == null) {
                return;
            }
            if (c3.b() == 384) {
                this.c = new String[a((j) c3).length];
                c3 = c();
            }
            while (c3 != null) {
                long position = this.d.position();
                switch (c3.b()) {
                    case 256:
                        this.e.a(e());
                        break;
                    case 257:
                        this.e.a(d());
                        break;
                    case 258:
                        g();
                        break;
                    case 259:
                        f();
                        break;
                    case 260:
                        break;
                    default:
                        if (c3.b() >= 256 && c3.b() <= 383) {
                            com.baidu.tiny.yu.UD.ab.z.a.c(this.d, c3.a());
                            break;
                        } else {
                            throw new com.baidu.tiny.yu.UD.ab.yu.a("Unexpected chunk type:" + c3.b());
                        }
                }
                this.d.position((int) (position + c3.a()));
                c3 = c();
            }
        }
    }

    private long[] a(j jVar) {
        int a = jVar.a() / 4;
        long[] jArr = new long[a];
        for (int i = 0; i < a; i++) {
            jArr[i] = com.baidu.tiny.yu.UD.ab.z.a.b(this.d);
        }
        return jArr;
    }

    public void a(e eVar) {
        this.e = eVar;
    }
}
