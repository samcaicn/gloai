package ca.da.ca.ia;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import ca.da.ca.ja.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventMisc.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends b {
    public String l;
    public String m;

    public f(String str, JSONObject jSONObject) {
        this.m = str;
        this.l = jSONObject.toString();
    }

    @Override // ca.da.ca.ia.b
    public int a(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, "com.byted.broadcast.lite");
        super.a(cursor2);
        this.l = cursor2.getString(9);
        this.m = cursor2.getString(10);
        return 11;
    }

    @Override // ca.da.ca.ia.b
    public List<String> b() {
        List<String> b2 = super.b();
        ArrayList arrayList = new ArrayList(b2.size());
        arrayList.addAll(b2);
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
        return arrayList;
    }

    @Override // ca.da.ca.ia.b
    public String c() {
        return this.l;
    }

    @Override // ca.da.ca.ia.b
    public String d() {
        StringBuilder a2 = ca.ca.ca.ca.a.a("param:");
        a2.append(this.l);
        a2.append(" logType:");
        a2.append(this.m);
        return a2.toString();
    }

    @Override // ca.da.ca.ia.b
    public String e() {
        return "event_misc";
    }

    @Override // ca.da.ca.ia.b
    public JSONObject g() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f359b);
        jSONObject.put("tea_event_index", this.f360c);
        jSONObject.put("session_id", this.d);
        long j = this.e;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        if (!TextUtils.isEmpty(this.f)) {
            jSONObject.put("user_unique_id", this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("ssid", this.g);
        }
        jSONObject.put("log_type", this.m);
        try {
            JSONObject jSONObject2 = new JSONObject(this.l);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                Object obj = jSONObject2.get(str);
                if (jSONObject.opt(str) != null) {
                    r.a("misc事件存在重复的key", (Throwable) null);
                }
                jSONObject.put(str, obj);
            }
        } catch (Exception e) {
            r.a("解析 event misc 失败", e);
        }
        return jSONObject;
    }

    @Override // ca.da.ca.ia.b
    public b a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.l = jSONObject.optString("params", null);
        this.m = jSONObject.optString("log_type", null);
        return this;
    }

    @Override // ca.da.ca.ia.b
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put("params", this.l);
        contentValues.put("log_type", this.m);
    }
}
