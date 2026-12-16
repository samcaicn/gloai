package razerdp.util.log;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PopupLog {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LogMethod.values().length];
            a = iArr;
            try {
                iArr[LogMethod.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogMethod.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LogMethod.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LogMethod.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LogMethod.w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void a(String str, Object... objArr) {
        j(LogMethod.d, str, objArr);
    }

    public static void b(String str, Object... objArr) {
        j(LogMethod.e, str, objArr);
    }

    public static void c(Object... objArr) {
        b("BasePopup", objArr);
    }

    public static String d(Object... objArr) {
        return m(r.c.e.a.f(objArr));
    }

    public static StackTraceElement e() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int f2 = f(stackTrace, PopupLog.class);
        if (f2 == -1 && (f2 = f(stackTrace, Logger.class)) == -1 && (f2 = f(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[f2];
    }

    public static int f(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i2 = -1;
        for (int i3 = 0; i3 < stackTraceElementArr.length; i3++) {
            if (!TextUtils.equals(stackTraceElementArr[i3].getClassName(), cls.getName())) {
                if (i2 > -1) {
                    break;
                }
            } else {
                i2 = i3;
            }
        }
        if (i2 == -1) {
            return i2;
        }
        int i4 = i2 + 1;
        return i4 >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i4;
    }

    public static void g(Object obj) {
        h("BasePopup", obj);
    }

    public static void h(String str, Object... objArr) {
        j(LogMethod.i, str, objArr);
    }

    public static boolean i() {
        return a.get();
    }

    public static void j(LogMethod logMethod, String str, Object... objArr) {
        if (i()) {
            try {
                String d = d(objArr);
                if (d.length() <= 4000) {
                    k(logMethod, str, d);
                    return;
                }
                while (d.length() > 4000) {
                    d = d.replace(d.substring(0, 4000), "");
                    k(logMethod, str, d);
                }
                k(logMethod, str, d);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void k(LogMethod logMethod, String str, String str2) {
        if (i()) {
            int i2 = a.a[logMethod.ordinal()];
            if (i2 == 1) {
                Log.d(str, str2);
                return;
            }
            if (i2 == 2) {
                Log.e(str, str2);
                return;
            }
            if (i2 == 3) {
                Log.i(str, str2);
                return;
            }
            if (i2 == 4) {
                Log.v(str, str2);
            } else if (i2 != 5) {
                Log.i(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                str = "\n================JSON================\n" + new JSONObject(str).toString(2) + "\n================JSON================\n";
            } else if (str.startsWith("[")) {
                str = "\n================JSONARRAY================\n" + new JSONArray(str).toString(4) + "\n================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    public static String m(String str) {
        int i2;
        String str2;
        StackTraceElement e = e();
        String str3 = "unknown";
        if (e != null) {
            str3 = e.getFileName();
            str2 = e.getMethodName();
            i2 = e.getLineNumber();
        } else {
            i2 = -1;
            str2 = "unknown";
        }
        StringBuilder sb = new StringBuilder();
        String l2 = l(str);
        sb.append("  (");
        sb.append(str3);
        sb.append(":");
        sb.append(i2);
        sb.append(") #");
        sb.append(str2);
        sb.append("：");
        sb.append('\n');
        sb.append(l2);
        return sb.toString();
    }
}
