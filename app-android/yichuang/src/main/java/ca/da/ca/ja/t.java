package ca.da.ca.ja;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public static String f398a;

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                jSONObject.put(str, jSONObject2.opt(str));
            }
        } catch (JSONException e) {
            r.a(e);
        }
        return jSONObject;
    }

    public static boolean b(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && ((charAt < 'A' || charAt > 'F') && charAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || (str != null && str.equals(str2));
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        a(jSONObject2, jSONObject);
        try {
            String a2 = ca.da.da.f.a(jSONObject2.optJSONObject("oaid"));
            if (TextUtils.isEmpty(a2)) {
                return jSONObject2;
            }
            jSONObject2.put("oaid", a2);
            return jSONObject2;
        } catch (Exception e) {
            r.a(e);
            return jSONObject2;
        }
    }

    public static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                r.a(th);
            }
        }
    }

    public static boolean a(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || EnvironmentCompat.MEDIA_UNKNOWN.equalsIgnoreCase(str) || "Null".equalsIgnoreCase(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z = true;
                break;
            }
            if (str.charAt(i) != '0') {
                break;
            }
            i++;
        }
        return !z;
    }

    public static String a() {
        String str = Build.VERSION.RELEASE;
        if (str == null || str.contains(".")) {
            return str;
        }
        return str + ".0";
    }
}
