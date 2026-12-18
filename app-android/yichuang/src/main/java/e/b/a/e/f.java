package e.b.a.e;

import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.bytedance.apm.common.utility.NetworkUtils;
import e.b.a.i.g;
import e.b.a.l.h;
import e.b.a.l.j;
import e.b.a.l.m;
import e.b.a.m.r;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

/* compiled from: Session.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public static long n;
    public static long o;
    public static b p;
    public final e.b.a.e.b a;
    public final glide.d_.a.a b;

    /* renamed from: c, reason: collision with root package name */
    public j f283c;

    /* renamed from: d, reason: collision with root package name */
    public j f284d;

    /* renamed from: e, reason: collision with root package name */
    public String f285e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f286f;
    public int g;
    public long h = -1;
    public volatile boolean i;
    public long j;
    public int k;
    public String l;
    public volatile String m;

    /* compiled from: Session.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b extends m {
        public /* synthetic */ b(a aVar) {
        }
    }

    public f(e.b.a.e.b bVar) {
        this.a = bVar;
        this.b = glide.d_.a.a.i(bVar.f279f.a());
    }

    public static boolean g(e.b.a.l.b bVar) {
        if (bVar instanceof j) {
            return ((j) bVar).p();
        }
        return false;
    }

    public static long h() {
        long j = o + 1;
        o = j;
        return j;
    }

    public synchronized Bundle a(long j, long j2) {
        Bundle bundle;
        bundle = null;
        long j3 = this.f286f;
        if (this.a.f276c.b.M() && f() && j3 > 0) {
            long j4 = j - j3;
            if (j4 > j2) {
                bundle = new Bundle();
                bundle.putInt("session_no", this.k);
                int i = this.g + 1;
                this.g = i;
                bundle.putInt("send_times", i);
                bundle.putLong("current_duration", j4 / 1000);
                bundle.putString("session_start_time", e.b.a.l.b.k.format(new Date(this.h)));
                this.f286f = j;
            }
        }
        return bundle;
    }

    public synchronized h b(e.b.a.l.b bVar, ArrayList<e.b.a.l.b> arrayList, boolean z) {
        h hVar;
        long j = bVar instanceof b ? -1L : bVar.b;
        this.f285e = UUID.randomUUID().toString();
        if (z && !this.a.q && TextUtils.isEmpty(this.m)) {
            this.m = this.f285e;
        }
        o = 10000L;
        this.h = j;
        this.i = z;
        this.j = 0L;
        this.f286f = 0L;
        if (z) {
            Calendar calendar = Calendar.getInstance();
            StringBuilder b2 = e.a.a.a.a_.b(BuildConfig.FLAVOR);
            b2.append(calendar.get(1));
            b2.append(calendar.get(2));
            b2.append(calendar.get(5));
            String sb = b2.toString();
            g gVar = this.a.f276c;
            if (TextUtils.isEmpty(this.l)) {
                this.l = gVar.f294d.getString("session_last_day", BuildConfig.FLAVOR);
                this.k = gVar.f294d.getInt("session_order", 0);
            }
            if (!sb.equals(this.l)) {
                this.l = sb;
                this.k = 1;
            } else {
                this.k++;
            }
            gVar.f294d.edit().putString("session_last_day", sb).putInt("session_order", this.k).apply();
            this.g = 0;
            this.f286f = bVar.b;
        }
        hVar = null;
        if (j != -1) {
            hVar = new h();
            hVar.f327d = this.f285e;
            hVar.n = !this.i;
            hVar.f326c = h();
            hVar.g(this.h);
            hVar.m = this.a.f279f.n();
            hVar.l = this.a.f279f.m();
            hVar.f328e = n;
            hVar.f329f = this.b.m();
            hVar.g = this.b.l();
            hVar.h = this.b.c();
            if (z) {
                this.a.f276c.h();
            }
            hVar.p = 0;
            arrayList.add(hVar);
        }
        if (glide.d_.a.a.f839f <= 0) {
            glide.d_.a.a.f839f = 6;
        }
        StringBuilder b3 = e.a.a.a.a_.b("startSession, ");
        b3.append(this.i ? "fg" : "bg");
        b3.append(", ");
        b3.append(this.f285e);
        r.b(b3.toString());
        return hVar;
    }

    public Map<String, String> c() {
        try {
            return glide.d_.a.a.i(this.a.f276c.e()).k();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void d(e.b.a.l.b bVar) {
        if (bVar != null) {
            bVar.f328e = n;
            bVar.f329f = this.b.m();
            bVar.g = this.b.l();
            bVar.f327d = this.f285e;
            bVar.f326c = h();
            bVar.h = this.b.c();
            bVar.i = NetworkUtils.NetworkType.UNKNOWN.getValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(e.b.a.l.b r17, java.util.ArrayList<e.b.a.l.b> r18) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.e.f.e(e.b.a.l.b, java.util.ArrayList):boolean");
    }

    public boolean f() {
        return this.i && this.j == 0;
    }
}
