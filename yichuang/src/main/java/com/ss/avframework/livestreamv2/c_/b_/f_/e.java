package com.ss.avframework.livestreamv2.c_.b_.f_;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.c_.c;
import com.ss.avframework.livestreamv2.c_.j;
import org.json.JSONObject;

/* compiled from: LocalUserStatistics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private long a;
    private int b;
    private float c;

    /* renamed from: d, reason: collision with root package name */
    private float f649d;

    /* renamed from: e, reason: collision with root package name */
    private float f650e;

    /* renamed from: f, reason: collision with root package name */
    private float f651f;

    /* renamed from: g, reason: collision with root package name */
    private int f652g;
    private int h;
    private float i;
    private float j;
    private float k;
    private int l;
    private int m;
    private int n;
    private int o;
    private d p;

    public synchronized a a(j jVar) {
        a aVar;
        c.a a2;
        aVar = new a();
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.a;
        long j2 = (j <= 0 || currentTimeMillis <= j) ? 0L : currentTimeMillis - j;
        aVar.a = (int) this.c;
        aVar.b = (int) this.f649d;
        aVar.c = (int) this.f650e;
        aVar.f653d = (int) this.f651f;
        aVar.f654e = this.f652g;
        aVar.f655f = (int) this.i;
        aVar.f656g = (int) this.j;
        aVar.h = (int) this.k;
        aVar.i = this.l;
        aVar.j = this.m;
        aVar.k = this.n;
        aVar.l = (int) (j2 > 0 ? (this.o * 1000.0d) / j2 : 0.0d);
        if (jVar != null) {
            AudioDeviceModule r = jVar.r();
            if (r != null) {
                int a3 = (int) r.a(1);
                int a4 = (int) r.a(2);
                int a5 = (int) r.a(3);
                int a6 = (int) r.a(8);
                int a7 = (int) r.a(9);
                com.ss.avframework.livestreamv2.c_.c u = jVar.u();
                if (u != null && (a2 = u.a(com.ss.avframework.livestreamv2.c_.h.a)) != null) {
                    a7 = (int) a2.a(1);
                }
                aVar.v = "" + a3 + "," + a4 + "," + a5 + ",0," + a7 + "," + a6;
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(a3);
                sb.append(",");
                sb.append(a4);
                sb.append(",");
                sb.append(a5);
                sb.append(",-");
                aVar.n = sb.toString();
                aVar.o = r.k();
                aVar.p = r.b();
                aVar.q = r.s();
            }
            com.ss.avframework.livestreamv2.b_.a k = jVar.k();
            if (k != null) {
                aVar.s = k.j();
                JSONObject k2 = k.k();
                if (k2 != null) {
                    aVar.r = new JSONObject();
                    try {
                        synchronized (k2) {
                            if (!k2.isNull("mipmap")) {
                                aVar.r.put("mipmap", k2.get("mipmap"));
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        this.a = currentTimeMillis;
        this.b = 0;
        this.c = 0.0f;
        this.f649d = 0.0f;
        this.f650e = 0.0f;
        this.f651f = 0.0f;
        this.f652g = 0;
        this.h = 0;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        return aVar;
    }

    /* compiled from: LocalUserStatistics.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a {
        public int a;
        public int b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f653d;

        /* renamed from: e, reason: collision with root package name */
        public int f654e;

        /* renamed from: f, reason: collision with root package name */
        public int f655f;

        /* renamed from: g, reason: collision with root package name */
        public int f656g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public String n;
        public boolean o;
        public boolean p;
        public JSONObject q;
        public JSONObject r;
        public float s;
        public int t;
        public String u;
        public String v;

        public a() {
        }
    }

    public d a() {
        if (this.p == null) {
            this.p = new d();
        }
        return this.p;
    }
}
