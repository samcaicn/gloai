package WV;

import java.io.InvalidObjectException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0293Lh {
    public int a;
    public final String b;
    public long c;
    public String d;
    public long e;
    public boolean f;
    public final Map g;

    public C0293Lh(String str) {
        this(str, new HashMap());
    }

    public static C0293Lh a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("crash-local-id")) {
            C0293Lh c0293Lh = new C0293Lh(jSONObject.getString("crash-local-id"));
            if (jSONObject.has("crash-capture-time")) {
                c0293Lh.c = jSONObject.getLong("crash-capture-time");
            }
            if (jSONObject.has("crash-upload-id")) {
                c0293Lh.d = jSONObject.getString("crash-upload-id");
            }
            if (jSONObject.has("crash-upload-time")) {
                c0293Lh.e = jSONObject.getLong("crash-upload-time");
            }
            if (jSONObject.has("crash-is-hidden")) {
                c0293Lh.f = jSONObject.getBoolean("crash-is-hidden");
            }
            if (jSONObject.has("crash-keys")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("crash-keys");
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    c0293Lh.g.put(next, jSONObject2.getString(next));
                }
            }
            return c0293Lh;
        }
        throw new InvalidObjectException("JSON Object doesn't have the field crash-local-id");
    }

    public final String b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("crash-local-id", this.b);
            long j = this.c;
            if (j != -1) {
                jSONObject.put("crash-capture-time", j);
            }
            String str = this.d;
            if (str != null) {
                jSONObject.put("crash-upload-id", str);
            }
            long j2 = this.e;
            if (j2 != -1) {
                jSONObject.put("crash-upload-time", j2);
            }
            jSONObject.put("crash-is-hidden", this.f);
            jSONObject.put("crash-keys", new JSONObject(this.g));
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public C0293Lh(String str, Map map) {
        this.c = -1L;
        this.e = -1L;
        this.b = str;
        this.g = map;
    }

    public C0293Lh(C0293Lh c0293Lh, C0293Lh c0293Lh2) {
        int i;
        this.c = -1L;
        this.e = -1L;
        this.b = c0293Lh.b;
        String str = c0293Lh.d;
        this.d = str == null ? c0293Lh2.d : str;
        long j = c0293Lh.e;
        this.e = j == -1 ? c0293Lh2.e : j;
        int i2 = c0293Lh.a;
        if (i2 == 0 || (i = c0293Lh2.a) == 0) {
            this.a = i2 == 0 ? c0293Lh2.a : i2;
        } else if (i2 == 4 || i == 4) {
            this.a = 4;
        }
        long j2 = c0293Lh.c;
        if (j2 != -1) {
            long j3 = c0293Lh2.c;
            if (j3 != -1) {
                this.c = Math.min(j2, j3);
                Map map = c0293Lh.g;
                this.g = map;
                map.putAll(c0293Lh2.g);
            }
        }
        this.c = j2 == -1 ? c0293Lh2.c : j2;
        Map map2 = c0293Lh.g;
        this.g = map2;
        map2.putAll(c0293Lh2.g);
    }
}
