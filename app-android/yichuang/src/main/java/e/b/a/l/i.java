package e.b.a.l;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import e.b.a.l.d;
import e.b.a.m.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends b {
    public byte[] l;
    public int m;
    public int n;
    public JSONArray o;
    public long p;
    public JSONArray q;
    public long r;
    public h s;
    public JSONArray t;
    public m u;
    public JSONObject v;
    public JSONArray w;
    public long x;
    public JSONArray y;

    public static byte[] q(ArrayList<b> arrayList, JSONObject jSONObject) {
        try {
            i iVar = new i();
            JSONArray[] jSONArrayArr = {new JSONArray(), new JSONArray(), null};
            long[] jArr = new long[3];
            Iterator<b> it = arrayList.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if ("event".equals(next.m())) {
                    jSONArrayArr[0].put(next.o());
                } else if ("eventv3".equals(next.m())) {
                    jSONArrayArr[1].put(next.o());
                }
            }
            iVar.p(jSONObject, null, null, null, jSONArrayArr, jArr, null);
            return iVar.n().toString().getBytes();
        } catch (JSONException e2) {
            r.d(e2);
            return null;
        }
    }

    @Override // e.b.a.l.b
    public int b(@NonNull Cursor cursor) {
        this.a = cursor.getLong(0);
        this.b = cursor.getLong(1);
        this.l = cursor.getBlob(2);
        this.m = cursor.getInt(3);
        this.f327d = BuildConfig.FLAVOR;
        this.v = null;
        this.s = null;
        this.u = null;
        this.t = null;
        this.o = null;
        this.q = null;
        this.w = null;
        this.y = null;
        return 4;
    }

    @Override // e.b.a.l.b
    public b e(@NonNull JSONObject jSONObject) {
        r.d(null);
        return null;
    }

    @Override // e.b.a.l.b
    public List<String> h() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "_fail", "integer");
    }

    @Override // e.b.a.l.b
    public void i(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.b));
        contentValues.put("_data", s());
    }

    @Override // e.b.a.l.b
    public String l() {
        return String.valueOf(this.a);
    }

    @Override // e.b.a.l.b
    @NonNull
    public String m() {
        return "pack";
    }

    @Override // e.b.a.l.b
    public JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", this.v);
        jSONObject.put("time_sync", e.b.a.b.a.b);
        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
        if (this.s != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.s.n());
            jSONObject.put("launch", jSONArray);
        }
        m mVar = this.u;
        if (mVar != null) {
            JSONObject n = mVar.n();
            JSONArray jSONArray2 = this.t;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(new JSONObject(this.t.optString(i)).optString("params"));
                jSONArray4.put(0, jSONObject2.optString("page_key", BuildConfig.FLAVOR));
                jSONArray4.put(1, (jSONObject2.optInt("duration", 0) + 999) / PlatformPageAdapter.MIN_CLICK_INTERVAL);
                jSONArray3.put(jSONArray4);
            }
            if (length > 0) {
                n.put("activites", jSONArray3);
            }
            int i2 = glide.d_.a.a.f839f;
            if (i2 > 0) {
                n.put("launch_from", i2);
                glide.d_.a.a.f839f = 0;
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(n);
            jSONObject.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.o;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put("event", this.o);
        }
        JSONArray jSONArray7 = this.t;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        e.b.a.e.b.l();
        JSONArray jSONArray8 = this.q;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put("event_v3", this.q);
        }
        JSONArray jSONArray9 = this.w;
        int length5 = jSONArray9 != null ? jSONArray9.length() : 0;
        if (length5 > 0) {
            jSONObject.put("log_data", this.w);
        }
        JSONArray jSONArray10 = this.y;
        int length6 = jSONArray10 != null ? jSONArray10.length() : 0;
        if (length6 > 0) {
            jSONObject.put("item_impression", this.y);
        }
        StringBuilder sb = new StringBuilder("pack {");
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", la:");
        Object obj = this.s;
        if (obj == null) {
            obj = "0";
        }
        sb.append(obj);
        sb.append(", te:");
        m mVar2 = this.u;
        sb.append(mVar2 != null ? mVar2 : "0");
        sb.append(", p:");
        sb.append(length3);
        sb.append(", v1:");
        sb.append(length2);
        sb.append(", v3:");
        sb.append(length4);
        sb.append(", m:");
        sb.append(length5);
        sb.append(", imp:");
        sb.append(length6);
        sb.append("}");
        r.b(sb.toString());
        return jSONObject;
    }

    public void p(JSONObject jSONObject, h hVar, m mVar, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, JSONArray jSONArray2) {
        g(0L);
        this.v = jSONObject;
        this.s = hVar;
        this.u = mVar;
        this.t = jSONArray;
        this.o = jSONArrayArr[0];
        this.p = jArr[0];
        this.q = jSONArrayArr[1];
        this.r = jArr[1];
        this.w = jSONArrayArr[2];
        this.x = jArr[2];
        this.y = jSONArray2;
    }

    public boolean r() {
        return this.s != null;
    }

    public byte[] s() {
        this.l = null;
        try {
            byte[] c2 = e.b.a.k.b.c(n().toString());
            this.l = c2;
            return c2;
        } catch (OutOfMemoryError e2) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                d.b[] bVarArr = d.f332f;
                if (i >= bVarArr.length) {
                    break;
                }
                if (bVarArr[i] != null) {
                    sb.append(bVarArr[i].toString());
                    sb.append(";");
                }
                i++;
            }
            throw new RuntimeException(sb.toString(), e2);
        }
    }
}
