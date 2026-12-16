package f.d.b.c;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import f.d.b.u.q;
import f.d.b.u.u;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public static String a = null;
    public static long b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f861c;

    /* renamed from: d, reason: collision with root package name */
    public static FileObserver f862d;

    /* renamed from: e, reason: collision with root package name */
    public static ActivityManager.ProcessErrorStateInfo f863e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends FileObserver {
        public final /* synthetic */ f.d.b.j a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i, f.d.b.j jVar, String str2) {
            super(str, i);
            this.a = jVar;
            this.b = str2;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, @Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                String unused = d.a = this.a.a(this.b, str);
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
    }

    public static String a(Context context, int i) {
        if (q.e(256)) {
            f861c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - b < 5000) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo b2 = f.d.b.u.a.b(context, i);
            if (b2 != null && Process.myPid() == b2.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = f863e;
                if (processErrorStateInfo != null && f.d.b.c.a.b(processErrorStateInfo, b2)) {
                    return null;
                }
                f863e = b2;
                a = null;
                b = SystemClock.uptimeMillis();
                f861c = false;
                return f.d.b.c.a.a(b2);
            }
        } catch (Throwable unused) {
        }
        String str = a;
        if (str == null) {
            return null;
        }
        f861c = true;
        a = null;
        b = SystemClock.uptimeMillis();
        return str;
    }

    public static JSONObject c(boolean z) {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", u.e(stackTrace));
            return jSONObject;
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
            return null;
        }
    }

    public static void d(String str, f.d.b.j jVar) {
        FileObserver fileObserver = f862d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        a aVar = new a(str, 136, jVar, str);
        f862d = aVar;
        aVar.startWatching();
    }

    public static boolean e() {
        return f861c;
    }

    public static void f() {
        f863e = null;
    }
}
