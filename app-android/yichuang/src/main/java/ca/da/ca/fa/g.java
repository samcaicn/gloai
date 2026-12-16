package ca.da.ca.fa;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.apm.common.utility.ToolUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f335a;

    /* renamed from: b, reason: collision with root package name */
    public final com.apm.applog.d f336b;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f337c;
    public final SharedPreferences d;
    public final SharedPreferences e;
    public volatile JSONObject f;
    public volatile String g;
    public final HashSet<String> h;
    public final HashSet<String> i;
    public volatile HashSet<String> j;
    public int k;
    public int l;
    public long m;
    public int n;
    public long o;
    public String p;
    public boolean q;

    public g(Context context, com.apm.applog.d dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.k = 0;
        this.l = 27;
        this.m = 0L;
        this.n = 0;
        this.o = 0L;
        this.p = null;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f335a = wrapperContext;
        this.f336b = dVar;
        this.e = wrapperContext.getSharedPreferences(dVar.J(), 0);
        StringBuilder a2 = ca.ca.ca.ca.a.a("header_custom_");
        a2.append(dVar.h());
        this.f337c = wrapperContext.getSharedPreferences(a2.toString(), 0);
        StringBuilder a3 = ca.ca.ca.ca.a.a("last_sp_session_");
        a3.append(dVar.h());
        this.d = wrapperContext.getSharedPreferences(a3.toString(), 0);
        this.h = new HashSet<>();
        this.i = new HashSet<>();
        this.p = dVar.a();
        this.q = dVar.O();
    }

    public JSONObject a() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    jSONObject = new JSONObject(this.f337c.getString("ab_configure", ""));
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.f = jSONObject;
            }
        }
        return jSONObject;
    }

    public void a(boolean z) {
    }

    public String b() {
        return this.f337c.getString("ab_sdk_version", "");
    }

    public String c() {
        return this.f336b.h();
    }

    public String d() {
        String j = this.f336b.j();
        if (TextUtils.isEmpty(j)) {
            j = j();
        }
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        try {
            return this.f335a.getPackageManager().getApplicationInfo(this.f335a.getPackageName(), 128).metaData.getString("UMENG_CHANNEL");
        } catch (Throwable th) {
            ca.da.ca.ja.r.a("getChannel", th);
            return j;
        }
    }

    public long e() {
        long j = this.o;
        return (j > 10000L ? 1 : (j == 10000L ? 0 : -1)) >= 0 && (j > 300000L ? 1 : (j == 300000L ? 0 : -1)) <= 0 ? j : this.e.getLong("batch_event_interval", 60000L);
    }

    public String f() {
        String str = this.g;
        if (TextUtils.isEmpty(str)) {
            synchronized (this) {
                str = this.f337c.getString("external_ab_version", "");
                this.g = str;
            }
        }
        return str;
    }

    public int g() {
        return 0;
    }

    public long h() {
        return this.e.getLong("session_interval", 30000L);
    }

    public String i() {
        StringBuilder a2 = ca.ca.ca.ca.a.a("ssid_");
        a2.append(this.f336b.h());
        return a2.toString();
    }

    public String j() {
        return this.f336b.x();
    }

    public boolean k() {
        if (this.f336b.n() == 0) {
            String str = ca.da.ca.ja.t.f398a;
            if (TextUtils.isEmpty(str)) {
                ca.da.ca.ja.t.f398a = ToolUtils.getCurrentProcessName();
                if (ca.da.ca.ja.r.f395b) {
                    StringBuilder a2 = ca.ca.ca.ca.a.a("getProcessName, ");
                    a2.append(ca.da.ca.ja.t.f398a);
                    ca.da.ca.ja.r.a(a2.toString(), (Throwable) null);
                }
                str = ca.da.ca.ja.t.f398a;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f336b.a(str.contains(":") ? 2 : 1);
            } else {
                this.f336b.a(0);
            }
        }
        return this.f336b.n() == 1;
    }

    public void l() {
    }

    public ArrayList<ca.da.ca.ia.b> b(ArrayList<ca.da.ca.ia.b> arrayList) {
        String str;
        Iterator<ca.da.ca.ia.b> it = arrayList.iterator();
        ArrayList<ca.da.ca.ia.b> arrayList2 = null;
        while (it.hasNext()) {
            ca.da.ca.ia.b bVar = (ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.e.class)) {
                ca.da.ca.ia.e eVar = (ca.da.ca.ia.e) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.e.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                sb.append(eVar.m);
                sb.append(!TextUtils.isEmpty(eVar.n) ? eVar.n : "");
                str = sb.toString();
            } else {
                str = ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.g.class) ? ((ca.da.ca.ia.g) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.g.class, "com.byted.broadcast.lite")).n : "!_NO_NAME_!";
            }
            HashSet<String> hashSet = this.j;
            if (hashSet == null) {
                try {
                    JSONArray jSONArray = new JSONArray(this.e.getString("real_time_events", "[]"));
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
                    ca.da.ca.ja.r.a(th);
                    hashSet = new HashSet<>();
                }
            }
            if (hashSet.contains(str)) {
                it.remove();
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    public void a(String str) {
        ca.da.ca.ja.r.a("setExternalAbVersion, " + str, (Throwable) null);
        ca.ca.ca.ca.a.a(this.f337c, "external_ab_version", str);
        this.g = null;
    }

    public boolean a(ArrayList<ca.da.ca.ia.b> arrayList) {
        if (arrayList == null || arrayList.size() == 0 || (this.h.size() == 0 && this.i.size() == 0)) {
            return true;
        }
        Iterator<ca.da.ca.ia.b> it = arrayList.iterator();
        while (it.hasNext()) {
            ca.da.ca.ia.b bVar = (ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.e.class)) {
                ca.da.ca.ia.e eVar = (ca.da.ca.ia.e) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.e.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                sb.append(eVar.m);
                sb.append(!TextUtils.isEmpty(eVar.n) ? eVar.n : "");
                if (this.h.contains(sb.toString())) {
                    it.remove();
                }
            } else if (ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.g.class)) {
                if (this.i.contains(((ca.da.ca.ia.g) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.g.class, "com.byted.broadcast.lite")).n)) {
                    it.remove();
                }
            }
        }
        return true;
    }
}
