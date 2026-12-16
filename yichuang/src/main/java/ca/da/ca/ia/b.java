package ca.da.ca.ia;

import android.content.ContentValues;
import android.database.Cursor;
import ca.da.ca.ja.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class b implements Cloneable {
    public static final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* renamed from: a, reason: collision with root package name */
    public long f358a;

    /* renamed from: b, reason: collision with root package name */
    public long f359b;

    /* renamed from: c, reason: collision with root package name */
    public long f360c;
    public String d;
    public long e;
    public String f;
    public String g;
    public String h;
    public int i;
    public String j;

    public b() {
        a(0L);
    }

    public void a(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.f359b = j;
    }

    public List<String> b() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", "user_id", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar");
    }

    public String c() {
        return null;
    }

    public String d() {
        StringBuilder a2 = ca.ca.ca.ca.a.a("sid:");
        a2.append(this.d);
        return a2.toString();
    }

    public abstract String e();

    public final JSONObject f() {
        try {
            this.j = k.format(new Date(this.f359b));
            return g();
        } catch (JSONException e) {
            r.a(e);
            return null;
        }
    }

    public abstract JSONObject g() throws JSONException;

    public String toString() {
        String e = e();
        if (!getClass().getSimpleName().equalsIgnoreCase(e)) {
            e = e + ", " + getClass().getSimpleName();
        }
        String str = this.d;
        if (str != null) {
            int indexOf = str.indexOf("-");
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        } else {
            str = "-";
        }
        return "{" + e + ", " + d() + ", " + str + ", " + this.f359b + "}";
    }

    public void b(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f359b));
        contentValues.put("tea_event_index", Long.valueOf(this.f360c));
        contentValues.put("nt", Integer.valueOf(this.i));
        contentValues.put("user_id", Long.valueOf(this.e));
        contentValues.put("session_id", this.d);
        contentValues.put("user_unique_id", this.f);
        contentValues.put("ssid", this.g);
        contentValues.put("ab_sdk_version", this.h);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public b m7clone() {
        try {
            return (b) ZeusTransformUtils.preCheckCast(super.clone(), b.class, "com.byted.broadcast.lite");
        } catch (CloneNotSupportedException e) {
            r.a(e);
            return null;
        }
    }

    public int a(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, "com.byted.broadcast.lite");
        this.f358a = cursor2.getLong(0);
        this.f359b = cursor2.getLong(1);
        this.f360c = cursor2.getLong(2);
        this.i = cursor2.getInt(3);
        this.e = cursor2.getLong(4);
        this.d = cursor2.getString(5);
        this.f = cursor2.getString(6);
        this.g = cursor2.getString(7);
        this.h = cursor2.getString(8);
        return 9;
    }

    public b a(JSONObject jSONObject) {
        this.f359b = jSONObject.optLong("local_time_ms", 0L);
        this.f358a = 0L;
        this.f360c = 0L;
        this.i = 0;
        this.e = 0L;
        this.d = null;
        this.f = null;
        this.g = null;
        this.h = null;
        return this;
    }

    public final ContentValues a(ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        b(contentValues);
        return contentValues;
    }

    public final String a() {
        List<String> b2 = b();
        if (b2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(e());
        sb.append("(");
        for (int i = 0; i < b2.size(); i += 2) {
            sb.append((String) ZeusTransformUtils.preCheckCast(b2.get(i), String.class, "com.byted.broadcast.lite"));
            sb.append(" ");
            sb.append((String) ZeusTransformUtils.preCheckCast(b2.get(i + 1), String.class, "com.byted.broadcast.lite"));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    public static b a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return ((b) ZeusTransformUtils.preCheckCast(d.d.get(jSONObject.optString("k_cls", "")), b.class, "com.byted.broadcast.lite")).m7clone().a(jSONObject);
        } catch (Throwable th) {
            r.a(th);
            return null;
        }
    }
}
