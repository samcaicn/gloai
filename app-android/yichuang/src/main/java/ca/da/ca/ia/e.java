package ca.da.ca.ia;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.apm.common.utility.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Event.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e extends b {
    public String l;
    public String m;
    public String n;
    public String o;
    public long p;
    public long q;

    public e(String str, String str2, String str3, long j, long j2, String str4) {
        a(0L);
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.p = j;
        this.q = j2;
        this.o = str4;
    }

    @Override // ca.da.ca.ia.b
    public int a(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, "com.byted.broadcast.lite");
        super.a(cursor2);
        this.l = cursor2.getString(9);
        this.m = cursor2.getString(10);
        this.p = cursor2.getLong(11);
        this.q = cursor2.getLong(12);
        this.o = cursor2.getString(13);
        this.n = cursor2.getString(14);
        return 15;
    }

    @Override // ca.da.ca.ia.b
    public List<String> b() {
        List<String> b2 = super.b();
        ArrayList arrayList = new ArrayList(b2.size());
        arrayList.addAll(b2);
        arrayList.addAll(Arrays.asList("category", "varchar", "tag", "varchar", "value", "integer", "ext_value", "integer", "params", "varchar", "label", "varchar"));
        return arrayList;
    }

    @Override // ca.da.ca.ia.b
    public String c() {
        return this.o;
    }

    @Override // ca.da.ca.ia.b
    public String d() {
        StringBuilder a2 = ca.ca.ca.ca.a.a("");
        a2.append(this.m);
        a2.append(", ");
        a2.append(this.n);
        return a2.toString();
    }

    @Override // ca.da.ca.ia.b
    public String e() {
        return NotificationCompat.CATEGORY_EVENT;
    }

    @Override // ca.da.ca.ia.b
    public JSONObject g() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(this.o) ? new JSONObject(this.o) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("local_time_ms", this.f359b);
        jSONObject.put("tea_event_index", this.f360c);
        jSONObject.put("session_id", this.d);
        long j = this.e;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        if (this.i != b.a.a.a()) {
            jSONObject.put("nt", this.i);
        }
        if (!TextUtils.isEmpty(this.f)) {
            jSONObject.put("user_unique_id", this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("ssid", this.g);
        }
        jSONObject.put("category", this.l);
        jSONObject.put("tag", this.m);
        jSONObject.put("value", this.p);
        jSONObject.put("ext_value", this.q);
        jSONObject.put("label", this.n);
        jSONObject.put("datetime", this.j);
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
        }
        return jSONObject;
    }

    @Override // ca.da.ca.ia.b
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put("category", this.l);
        contentValues.put("tag", this.m);
        contentValues.put("value", Long.valueOf(this.p));
        contentValues.put("ext_value", Long.valueOf(this.q));
        contentValues.put("params", this.o);
        contentValues.put("label", this.n);
    }

    @Override // ca.da.ca.ia.b
    public b a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f360c = jSONObject.optLong("tea_event_index", 0L);
        this.l = jSONObject.optString("category", null);
        this.m = jSONObject.optString("tag", null);
        this.p = jSONObject.optLong("value", 0L);
        this.q = jSONObject.optLong("ext_value", 0L);
        this.o = jSONObject.optString("params", null);
        this.n = jSONObject.optString("label", null);
        return this;
    }

    public e() {
    }
}
