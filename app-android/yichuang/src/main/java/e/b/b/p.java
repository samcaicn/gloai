package e.b.b;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: OaidModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p {
    public final String a;
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f347c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f348d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f349e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f350f;
    public final Long g;

    public p(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.a = str;
        this.b = str2;
        this.f347c = bool;
        this.f348d = l;
        this.f349e = l2;
        this.f350f = num;
        this.g = l3;
    }

    @NonNull
    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        n.d(hashMap, "id", this.a);
        n.d(hashMap, "req_id", this.b);
        n.d(hashMap, "is_track_limited", String.valueOf(this.f347c));
        n.d(hashMap, "take_ms", String.valueOf(this.f348d));
        n.d(hashMap, "time", String.valueOf(this.f349e));
        n.d(hashMap, "query_times", String.valueOf(this.f350f));
        n.d(hashMap, "hw_id_version_code", String.valueOf(this.g));
        return hashMap;
    }

    @NonNull
    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        n.e(jSONObject, "id", this.a);
        n.e(jSONObject, "req_id", this.b);
        n.e(jSONObject, "is_track_limited", this.f347c);
        n.e(jSONObject, "take_ms", this.f348d);
        n.e(jSONObject, "time", this.f349e);
        n.e(jSONObject, "query_times", this.f350f);
        n.e(jSONObject, "hw_id_version_code", this.g);
        return jSONObject;
    }

    public String toString() {
        return b().toString();
    }
}
