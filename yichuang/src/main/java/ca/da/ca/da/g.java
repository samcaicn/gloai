package ca.da.ca.da;

import android.os.Bundle;
import android.text.TextUtils;
import ca.da.ca.ia.h;
import ca.da.ca.ia.j;
import ca.da.ca.ia.m;
import ca.da.ca.ja.r;
import com.bytedance.apm.common.utility.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

/* compiled from: Session.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {
    public static long n;
    public static long o;
    public static b p;

    /* renamed from: a, reason: collision with root package name */
    public final c f325a;

    /* renamed from: b, reason: collision with root package name */
    public final com.apm.applog.a f326b;

    /* renamed from: c, reason: collision with root package name */
    public j f327c;
    public j d;
    public String e;
    public volatile long f;
    public int g;
    public long h = -1;
    public volatile boolean i;
    public long j;
    public int k;
    public String l;
    public volatile String m;

    /* compiled from: Session.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b extends m {
        public /* synthetic */ b(a aVar) {
        }
    }

    public g(c cVar) {
        this.f325a = cVar;
        this.f326b = com.apm.applog.a.a(cVar.f.a());
    }

    public static long d() {
        long j = o + 1;
        o = j;
        return j;
    }

    public synchronized Bundle a(long j, long j2) {
        Bundle bundle;
        bundle = null;
        long j3 = this.f;
        if (this.f325a.f322c.f336b.g() && b() && j3 > 0) {
            long j4 = j - j3;
            if (j4 > j2) {
                bundle = new Bundle();
                bundle.putInt("session_no", this.k);
                int i = this.g + 1;
                this.g = i;
                bundle.putInt("send_times", i);
                bundle.putLong("current_duration", j4 / 1000);
                bundle.putString("session_start_time", ca.da.ca.ia.b.k.format(new Date(this.h)));
                this.f = j;
            }
        }
        return bundle;
    }

    public boolean b() {
        return this.i && this.j == 0;
    }

    public void c() {
        try {
            this.e = UUID.randomUUID().toString();
            this.i = ca.da.ca.ca.a.a() != null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean b(ca.da.ca.ia.b bVar) {
        if (ZeusTransformUtils.instanceOf(bVar, j.class)) {
            return ((j) ZeusTransformUtils.preCheckCast(bVar, j.class, "com.byted.broadcast.lite")).h();
        }
        return false;
    }

    public synchronized h a(ca.da.ca.ia.b bVar, ArrayList<ca.da.ca.ia.b> arrayList, boolean z) {
        h hVar;
        long j = ZeusTransformUtils.instanceOf(bVar, b.class) ? -1L : bVar.f359b;
        this.e = UUID.randomUUID().toString();
        if (z && !this.f325a.r && TextUtils.isEmpty(this.m)) {
            this.m = this.e;
        }
        o = 10000L;
        this.h = j;
        this.i = z;
        this.j = 0L;
        this.f = 0L;
        if (z) {
            Calendar calendar = Calendar.getInstance();
            StringBuilder a2 = ca.ca.ca.ca.a.a("");
            a2.append(calendar.get(1));
            a2.append(calendar.get(2));
            a2.append(calendar.get(5));
            String sb = a2.toString();
            ca.da.ca.fa.g gVar = this.f325a.f322c;
            if (TextUtils.isEmpty(this.l)) {
                this.l = gVar.d.getString("session_last_day", "");
                this.k = gVar.d.getInt("session_order", 0);
            }
            if (!sb.equals(this.l)) {
                this.l = sb;
                this.k = 1;
            } else {
                this.k++;
            }
            gVar.d.edit().putString("session_last_day", sb).putInt("session_order", this.k).apply();
            this.g = 0;
            this.f = bVar.f359b;
        }
        hVar = null;
        if (j != -1) {
            hVar = new h();
            hVar.d = this.e;
            hVar.n = !this.i;
            hVar.f360c = d();
            hVar.a(this.h);
            hVar.m = this.f325a.f.i();
            hVar.l = this.f325a.f.h();
            hVar.e = n;
            hVar.f = this.f326b.l();
            hVar.g = this.f326b.k();
            hVar.h = this.f326b.h();
            if (z) {
                this.f325a.f322c.g();
            }
            hVar.p = 0;
            if (z && hVar.p == 1) {
                this.f325a.f322c.l();
            }
            arrayList.add(hVar);
        }
        if (com.apm.applog.a.f498b <= 0) {
            com.apm.applog.a.f498b = 6;
        }
        StringBuilder a3 = ca.ca.ca.ca.a.a("startSession, ");
        a3.append(this.i ? "fg" : "bg");
        a3.append(", ");
        a3.append(this.e);
        r.a(a3.toString());
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(ca.da.ca.ia.b r17, java.util.ArrayList<ca.da.ca.ia.b> r18) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.da.g.a(ca.da.ca.ia.b, java.util.ArrayList):boolean");
    }

    public void a(ca.da.ca.ia.b bVar) {
        if (bVar != null) {
            bVar.e = n;
            bVar.f = this.f326b.l();
            bVar.g = this.f326b.k();
            bVar.d = this.e;
            bVar.f360c = d();
            bVar.h = this.f326b.h();
            bVar.i = b.a.a.a();
        }
    }

    public Map<String, String> a() {
        try {
            return com.apm.applog.a.a(this.f325a.f322c.c()).m();
        } catch (Throwable unused) {
            return null;
        }
    }
}
