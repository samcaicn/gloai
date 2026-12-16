package e.b.a.l;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import e.b.a.m.r;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Terminate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m extends b {
    public long l;
    public long m;
    public String n;

    @Override // e.b.a.l.b
    public int b(@NonNull Cursor cursor) {
        r.d(null);
        return 0;
    }

    @Override // e.b.a.l.b
    public b e(@NonNull JSONObject jSONObject) {
        r.d(null);
        return this;
    }

    @Override // e.b.a.l.b
    public List<String> h() {
        return null;
    }

    @Override // e.b.a.l.b
    public void i(@NonNull ContentValues contentValues) {
        r.d(null);
    }

    @Override // e.b.a.l.b
    public String l() {
        return String.valueOf(this.l);
    }

    @Override // e.b.a.l.b
    @NonNull
    public String m() {
        return "terminate";
    }

    @Override // e.b.a.l.b
    public JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("tea_event_index", this.f326c);
        jSONObject.put("session_id", this.f327d);
        jSONObject.put("stop_timestamp", this.m / 1000);
        jSONObject.put("duration", this.l / 1000);
        jSONObject.put("datetime", this.j);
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
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
        }
        if (!TextUtils.isEmpty(this.n)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.n, this.f327d)) {
                jSONObject.put("original_session_id", this.n);
            }
        }
        return jSONObject;
    }
}
