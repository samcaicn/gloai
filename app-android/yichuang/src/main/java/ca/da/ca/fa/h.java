package ca.da.ca.fa;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f338a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f339b;

    /* renamed from: c, reason: collision with root package name */
    public final g f340c;
    public volatile JSONObject d;
    public final ArrayList<c> e;
    public final SharedPreferences f;
    public ca.da.ca.ja.k g;
    public int h;
    public boolean i;

    static {
        new String[]{"channel", "package", "app_version"};
    }

    public h(Context context, g gVar) {
        JSONObject jSONObject;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = new ArrayList<>(32);
        this.h = 0;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f339b = wrapperContext;
        this.f340c = gVar;
        this.f = gVar.e;
        this.d = new JSONObject();
        this.g = j.a(wrapperContext, gVar);
        Map<String, String> f = gVar.f336b.f();
        if (f == null || f.isEmpty()) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            JSONObject c2 = c();
            if (c2 != null) {
                ca.da.ca.ja.t.a(jSONObject, c2);
            }
            try {
                Iterator<Map.Entry<String, String>> it = f.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                    }
                }
            } catch (Exception e) {
                ca.da.ca.ja.r.a("", e);
            }
        }
        a(jSONObject);
    }

    public void a(Account account) {
        ca.da.ca.ia.a aVar;
        j.d = account;
        Iterator<j> it = j.f341c.values().iterator();
        while (it.hasNext()) {
            j jVar = (j) ZeusTransformUtils.preCheckCast(it.next(), j.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(jVar.f342a, ca.da.ca.ja.f.class) && (aVar = ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(jVar.f342a, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).f380c) != null) {
                aVar.a(account);
            }
        }
        ca.da.ca.ha.b.f351a = account;
    }

    public String b() {
        return this.d.optString("bd_did", "");
    }

    public void c(String str) {
        JSONObject c2;
        if (TextUtils.isEmpty(str) || (c2 = c()) == null || !c2.has(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ca.da.ca.ja.t.a(jSONObject, c2);
        jSONObject.remove(str);
        a(jSONObject);
    }

    public JSONObject d() {
        if (this.f338a) {
            return this.d;
        }
        return null;
    }

    public int e() {
        String optString = this.d.optString("device_id", "");
        String optString2 = this.d.optString("install_id", "");
        String optString3 = this.d.optString("bd_did", "");
        if ((ca.da.ca.ja.t.a(optString) || ca.da.ca.ja.t.a(optString3)) && ca.da.ca.ja.t.a(optString2)) {
            return this.f.getInt("version_code", 0) == this.d.optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    public String f() {
        return this.d.optString("ssid", "");
    }

    public String g() {
        if (this.f338a) {
            return this.d.optString("user_unique_id", "");
        }
        g gVar = this.f340c;
        return gVar != null ? gVar.f337c.getString("user_unique_id", null) : "";
    }

    public int h() {
        int optInt = this.f338a ? this.d.optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && optInt == -1; i++) {
            j();
            optInt = this.f338a ? this.d.optInt("version_code", -1) : -1;
        }
        return optInt;
    }

    public String i() {
        String optString = this.f338a ? this.d.optString("app_version", null) : null;
        for (int i = 0; i < 3 && optString == null; i++) {
            j();
            optString = this.f338a ? this.d.optString("app_version", null) : null;
        }
        return optString;
    }

    public boolean j() {
        synchronized (this.e) {
            if (this.e.size() == 0) {
                this.e.add(new d(this.f339b));
                this.e.add(new f(this.f339b, this.f340c));
                this.e.add(new k(this.f339b));
                this.e.add(new l(this.f339b));
                this.e.add(new r(this.f339b, this.f340c, this));
                this.e.add(new m(this.f339b));
                this.e.add(new p(this.f339b, this.f340c));
                this.e.add(new q());
                this.e.add(new s(this.f339b, this.f340c, this));
                this.e.add(new t(this.f339b));
                this.e.add(new u(this.f339b));
                this.e.add(new i(this.f339b, this));
                this.e.add(new n(this.f339b));
                if (com.apm.applog.a.f()) {
                    this.e.add(new o(this.f339b, this.f340c));
                }
                this.e.add(new e(this.f340c));
                this.e.add(new a(this.f339b));
            }
        }
        JSONObject jSONObject = this.d;
        JSONObject jSONObject2 = new JSONObject();
        ca.da.ca.ja.t.a(jSONObject2, jSONObject);
        Iterator<c> it = this.e.iterator();
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
            if (!cVar.f332a || cVar.f334c || a(cVar)) {
                try {
                    cVar.f332a = cVar.a(jSONObject2);
                } catch (SecurityException e) {
                    if (!cVar.f333b) {
                        i++;
                        StringBuilder a2 = ca.ca.ca.ca.a.a("loadHeader, ");
                        a2.append(this.h);
                        ca.da.ca.ja.r.a(a2.toString(), e);
                        if (!cVar.f332a && this.h > 10) {
                            cVar.f332a = true;
                        }
                    }
                } catch (JSONException e2) {
                    ca.da.ca.ja.r.a(e2);
                }
                if (!cVar.f332a && !cVar.f333b) {
                    i2++;
                }
            }
            z &= cVar.f332a || cVar.f333b;
        }
        JSONObject jSONObject3 = this.d;
        this.d = jSONObject2;
        Iterator<String> keys = jSONObject3.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            a(str, jSONObject3.opt(str));
        }
        this.f338a = z;
        if (ca.da.ca.ja.r.f395b) {
            StringBuilder a3 = ca.ca.ca.ca.a.a("loadHeader, ");
            a3.append(this.f338a);
            a3.append(", ");
            a3.append(this.h);
            a3.append(", ");
            a3.append(this.d.toString());
            ca.da.ca.ja.r.a(a3.toString(), (Throwable) null);
        } else {
            StringBuilder a4 = ca.ca.ca.ca.a.a("loadHeader, ");
            a4.append(this.f338a);
            a4.append(", ");
            a4.append(this.h);
            ca.da.ca.ja.r.a(a4.toString(), (Throwable) null);
        }
        if (i > 0 && i == i2) {
            this.h++;
            if (e() != 0) {
                this.h += 10;
            }
        }
        if (this.f338a) {
            ca.da.ca.ja.b.a(a()).onIdLoaded(com.apm.applog.a.a(this.f340c.c()).j(), this.d.optString("install_id", ""), f());
        }
        return this.f338a;
    }

    public final Set<String> b(String str) {
        String[] split;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str) && (split = str.split(",")) != null && split.length > 0) {
            for (String str2 : split) {
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public void d(String str) {
        if (a("ab_sdk_version", str)) {
            ca.ca.ca.ca.a.a(this.f340c.f337c, "ab_sdk_version", str);
        }
    }

    public final synchronized void a(String str) {
        String optString = this.d.optString("ab_sdk_version");
        if (!TextUtils.isEmpty(optString)) {
            for (String str2 : optString.split(",")) {
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    if (ca.da.ca.ja.r.f395b) {
                        ca.da.ca.ja.r.a("addExposedVid ready added " + optString, (Throwable) null);
                    }
                    return;
                }
            }
            str = optString + "," + str;
        }
        d(str);
        String f = this.f340c.f();
        if (this.f340c.e.getBoolean("bav_ab_config", false) && this.f340c.f336b.F()) {
            Set<String> b2 = b(str);
            b2.removeAll(b(f));
            ca.da.ca.ja.b.a(a()).onAbVidsChange(a(b2), f);
        }
    }

    public final JSONObject c() {
        if (this.f338a) {
            return this.d.optJSONObject("custom");
        }
        g gVar = this.f340c;
        if (gVar == null) {
            return null;
        }
        try {
            return new JSONObject(gVar.f337c.getString("header_custom_info", null));
        } catch (Exception unused) {
            return null;
        }
    }

    public synchronized void e(String str) {
        Set<String> b2 = b(this.f340c.f());
        Set<String> b3 = b(this.d.optString("ab_sdk_version"));
        b3.removeAll(b2);
        b3.addAll(b(str));
        this.f340c.a(str);
        d(a(b3));
    }

    public String a() {
        return this.d.optString("aid", this.f340c.c());
    }

    public final boolean a(String str, Object obj) {
        boolean z;
        Object opt = this.d.opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.d;
                    JSONObject jSONObject2 = new JSONObject();
                    ca.da.ca.ja.t.a(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.d = jSONObject2;
                } catch (JSONException e) {
                    ca.da.ca.ja.r.a(e);
                }
            }
            z = true;
        }
        ca.da.ca.ja.r.a("updateHeader, " + str + ", " + opt + ", " + obj, (Throwable) null);
        return z;
    }

    public final boolean a(c cVar) {
        boolean z = !this.f340c.k() && cVar.d;
        ca.da.ca.ja.r.a("needSyncFromSub " + cVar + " " + z, (Throwable) null);
        return z;
    }

    public final String a(Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public void a(HashMap<String, Object> hashMap) {
        JSONObject jSONObject;
        if (hashMap == null || hashMap.isEmpty()) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            JSONObject c2 = c();
            if (c2 != null) {
                ca.da.ca.ja.t.a(jSONObject, c2);
            }
            try {
                Iterator<Map.Entry<String, Object>> it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                    }
                }
            } catch (Exception e) {
                ca.da.ca.ja.r.a("", e);
            }
        }
        a(jSONObject);
    }

    public final void a(JSONObject jSONObject) {
        if (a("custom", jSONObject)) {
            this.f340c.f337c.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }
}
