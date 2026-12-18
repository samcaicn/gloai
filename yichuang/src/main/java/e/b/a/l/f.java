package e.b.a.l;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import e.b.a.m.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: EventMisc.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f extends b {

    @NonNull
    public String l;

    @NonNull
    public String m;

    public f(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.m = str;
        this.l = jSONObject.toString();
    }

    @Override // e.b.a.l.b
    public int b(@NonNull Cursor cursor) {
        super.b(cursor);
        this.l = cursor.getString(9);
        this.m = cursor.getString(10);
        return 11;
    }

    @Override // e.b.a.l.b
    public b e(@NonNull JSONObject jSONObject) {
        super.e(jSONObject);
        this.l = jSONObject.optString("params", null);
        this.m = jSONObject.optString("log_type", null);
        return this;
    }

    @Override // e.b.a.l.b
    public List<String> h() {
        List<String> h = super.h();
        ArrayList arrayList = new ArrayList(h.size());
        arrayList.addAll(h);
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
        return arrayList;
    }

    @Override // e.b.a.l.b
    public void i(@NonNull ContentValues contentValues) {
        super.i(contentValues);
        contentValues.put("params", this.l);
        contentValues.put("log_type", this.m);
    }

    @Override // e.b.a.l.b
    public String j() {
        return this.l;
    }

    @Override // e.b.a.l.b
    public String l() {
        StringBuilder b = e.a.a.a.a_.b("param:");
        b.append(this.l);
        b.append(" logType:");
        b.append(this.m);
        return b.toString();
    }

    @Override // e.b.a.l.b
    @NonNull
    public String m() {
        return "event_misc";
    }

    @Override // e.b.a.l.b
    public JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("tea_event_index", this.f326c);
        jSONObject.put("session_id", this.f327d);
        long j = this.f328e;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        if (!TextUtils.isEmpty(this.f329f)) {
            jSONObject.put("user_unique_id", this.f329f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("ssid", this.g);
        }
        jSONObject.put("log_type", this.m);
        try {
            JSONObject jSONObject2 = new JSONObject(this.l);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    r.c("misc事件存在重复的key", null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e2) {
            r.c("解析 event misc 失败", e2);
        }
        return jSONObject;
    }
}
