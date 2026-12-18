package e.b.a.l;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.a.m.r;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class b implements Cloneable {
    public static final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public long a;
    public long b;

    /* renamed from: c, reason: collision with root package name */
    public long f326c;

    /* renamed from: d, reason: collision with root package name */
    public String f327d;

    /* renamed from: e, reason: collision with root package name */
    public long f328e;

    /* renamed from: f, reason: collision with root package name */
    public String f329f;
    public String g;
    public String h;
    public int i;
    public String j;

    public b() {
        g(0L);
    }

    public static b d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return d.f330d.get(jSONObject.optString("k_cls", BuildConfig.FLAVOR)).clone().e(jSONObject);
        } catch (Throwable th) {
            r.d(th);
            return null;
        }
    }

    public int b(@NonNull Cursor cursor) {
        this.a = cursor.getLong(0);
        this.b = cursor.getLong(1);
        this.f326c = cursor.getLong(2);
        this.i = cursor.getInt(3);
        this.f328e = cursor.getLong(4);
        this.f327d = cursor.getString(5);
        this.f329f = cursor.getString(6);
        this.g = cursor.getString(7);
        this.h = cursor.getString(8);
        return 9;
    }

    public final ContentValues c(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        i(contentValues);
        return contentValues;
    }

    public b e(@NonNull JSONObject jSONObject) {
        this.b = jSONObject.optLong("local_time_ms", 0L);
        this.a = 0L;
        this.f326c = 0L;
        this.i = 0;
        this.f328e = 0L;
        this.f327d = null;
        this.f329f = null;
        this.g = null;
        this.h = null;
        return this;
    }

    public final String f() {
        List<String> h = h();
        if (h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(m());
        sb.append("(");
        for (int i = 0; i < h.size(); i += 2) {
            sb.append(h.get(i));
            sb.append(" ");
            sb.append(h.get(i + 1));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    public void g(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.b = j;
    }

    public List<String> h() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", "user_id", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar");
    }

    public void i(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.b));
        contentValues.put("tea_event_index", Long.valueOf(this.f326c));
        contentValues.put("nt", Integer.valueOf(this.i));
        contentValues.put("user_id", Long.valueOf(this.f328e));
        contentValues.put("session_id", this.f327d);
        contentValues.put("user_unique_id", this.f329f);
        contentValues.put("ssid", this.g);
        contentValues.put("ab_sdk_version", this.h);
    }

    public String j() {
        return null;
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException e2) {
            r.d(e2);
            return null;
        }
    }

    public String l() {
        StringBuilder b = e.a.a.a.a_.b("sid:");
        b.append(this.f327d);
        return b.toString();
    }

    @NonNull
    public abstract String m();

    @NonNull
    public final JSONObject n() {
        try {
            this.j = k.format(new Date(this.b));
            return o();
        } catch (JSONException e2) {
            r.d(e2);
            return null;
        }
    }

    public abstract JSONObject o();

    @NonNull
    public String toString() {
        String m = m();
        if (!getClass().getSimpleName().equalsIgnoreCase(m)) {
            m = m + ", " + getClass().getSimpleName();
        }
        String str = this.f327d;
        if (str != null) {
            int indexOf = str.indexOf("-");
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        } else {
            str = "-";
        }
        return "{" + m + ", " + l() + ", " + str + ", " + this.b + "}";
    }
}
