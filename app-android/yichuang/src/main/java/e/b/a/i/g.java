package e.b.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* compiled from: ConfigManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public final Context a;
    public final glide.d_.a.d b;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f293c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f294d;

    /* renamed from: e, reason: collision with root package name */
    public final SharedPreferences f295e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet<String> f296f;
    public final HashSet<String> g;
    public volatile HashSet<String> h;
    public int i = 0;
    public int j = 27;
    public long k = 0;
    public int l = 0;
    public long m = 0;
    public String n;
    public boolean o;

    public g(Context context, glide.d_.a.d dVar) {
        this.n = null;
        this.a = context;
        this.b = dVar;
        this.f295e = context.getSharedPreferences(dVar.x(), 0);
        StringBuilder b = e.a.a.a.a_.b("header_custom_");
        b.append(dVar.d());
        this.f293c = context.getSharedPreferences(b.toString(), 0);
        StringBuilder b2 = e.a.a.a.a_.b("last_sp_session_");
        b2.append(dVar.d());
        this.f294d = context.getSharedPreferences(b2.toString(), 0);
        this.f296f = new HashSet<>();
        this.g = new HashSet<>();
        this.n = dVar.k();
        this.o = dVar.K();
    }

    public void a(boolean z) {
    }

    public boolean b(ArrayList<e.b.a.l.b> arrayList) {
        if (arrayList == null || arrayList.size() == 0 || (this.f296f.size() == 0 && this.g.size() == 0)) {
            return true;
        }
        Iterator<e.b.a.l.b> it = arrayList.iterator();
        while (it.hasNext()) {
            e.b.a.l.b next = it.next();
            if (next instanceof e.b.a.l.e) {
                e.b.a.l.e eVar = (e.b.a.l.e) next;
                StringBuilder sb = new StringBuilder();
                sb.append(eVar.m);
                sb.append(!TextUtils.isEmpty(eVar.n) ? eVar.n : BuildConfig.FLAVOR);
                if (this.f296f.contains(sb.toString())) {
                    it.remove();
                }
            } else if ((next instanceof e.b.a.l.g) && this.g.contains(((e.b.a.l.g) next).n)) {
                it.remove();
            }
        }
        return true;
    }

    public String c() {
        return this.f293c.getString("ab_sdk_version", BuildConfig.FLAVOR);
    }

    public ArrayList<e.b.a.l.b> d(ArrayList<e.b.a.l.b> arrayList) {
        String str;
        Iterator<e.b.a.l.b> it = arrayList.iterator();
        ArrayList<e.b.a.l.b> arrayList2 = null;
        while (it.hasNext()) {
            e.b.a.l.b next = it.next();
            if (next instanceof e.b.a.l.e) {
                e.b.a.l.e eVar = (e.b.a.l.e) next;
                StringBuilder sb = new StringBuilder();
                sb.append(eVar.m);
                sb.append(!TextUtils.isEmpty(eVar.n) ? eVar.n : BuildConfig.FLAVOR);
                str = sb.toString();
            } else {
                str = next instanceof e.b.a.l.g ? ((e.b.a.l.g) next).n : "!_NO_NAME_!";
            }
            HashSet<String> hashSet = this.h;
            if (hashSet == null) {
                try {
                    JSONArray jSONArray = new JSONArray(this.f295e.getString("real_time_events", "[]"));
                    int length = jSONArray.length();
                    HashSet<String> hashSet2 = new HashSet<>();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashSet2.add(string);
                        }
                    }
                    hashSet = hashSet2;
                } catch (Throwable th) {
                    e.b.a.m.r.d(th);
                    hashSet = new HashSet<>();
                }
            }
            if (hashSet.contains(str)) {
                it.remove();
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public String e() {
        return this.b.d();
    }

    public String f() {
        String g = this.b.g();
        if (TextUtils.isEmpty(g)) {
            g = k();
        }
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        try {
            return this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128).metaData.getString("UMENG_CHANNEL");
        } catch (Throwable th) {
            e.b.a.m.r.c("getChannel", th);
            return g;
        }
    }

    public long g() {
        long j = this.m;
        return (j > 10000L ? 1 : (j == 10000L ? 0 : -1)) >= 0 && (j > 300000L ? 1 : (j == 300000L ? 0 : -1)) <= 0 ? j : this.f295e.getLong("batch_event_interval", 60000L);
    }

    public int h() {
        return 0;
    }

    public long i() {
        return this.f295e.getLong("session_interval", 30000L);
    }

    public String j() {
        StringBuilder b = e.a.a.a.a_.b("ssid_");
        b.append(this.b.d());
        return b.toString();
    }

    public String k() {
        return this.b.z();
    }

    public boolean l() {
        if (this.b.u() == 0) {
            String str = e.b.a.m.t.a;
            if (TextUtils.isEmpty(str)) {
                e.b.a.m.t.a = glide.h_.a.a.a.d.b();
                if (e.b.a.m.r.b) {
                    StringBuilder b = e.a.a.a.a_.b("getProcessName, ");
                    b.append(e.b.a.m.t.a);
                    e.b.a.m.r.c(b.toString(), null);
                }
                str = e.b.a.m.t.a;
            }
            if (!TextUtils.isEmpty(str)) {
                this.b.T(str.contains(":") ? 2 : 1);
            } else {
                this.b.T(0);
            }
        }
        return this.b.u() == 1;
    }

    public void m() {
    }
}
