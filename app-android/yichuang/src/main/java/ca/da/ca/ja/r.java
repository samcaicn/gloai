package ca.da.ca.ja;

import android.content.Context;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static com.apm.applog.c f394a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f395b = false;

    /* renamed from: c, reason: collision with root package name */
    public static final int f396c;

    static {
        if (String.valueOf(10065).charAt(0) >= '4') {
            f396c = 10009664;
        } else {
            f396c = 10065;
        }
    }

    public static void a(Context context, com.apm.applog.c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.apm.applog.c cVar2 = (com.apm.applog.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.apm.applog.c.class, "com.byted.broadcast.lite");
        try {
            f395b = (context2.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
            f395b = true;
        }
        f394a = cVar2;
    }

    public static void a(String str) {
        a(str, (Throwable) null);
    }

    public static void a(String str, Throwable th) {
        com.apm.applog.c cVar = f394a;
        if (cVar != null) {
            cVar.a(str, th);
        } else if (f395b) {
            Log.d("AppLog", str, th);
        }
    }

    public static void a(Throwable th) {
        a("U SHALL NOT PASS!", th);
    }
}
