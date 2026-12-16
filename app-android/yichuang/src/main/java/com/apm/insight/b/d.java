package com.apm.insight.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static String f539a = null;

    /* renamed from: b, reason: collision with root package name */
    private static long f540b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f541c = false;
    private static FileObserver d;
    private static ActivityManager.ProcessErrorStateInfo e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (r.a(256)) {
            f541c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f540b < PushUIConfigWrapper.dismissTime) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo a2 = com.apm.insight.l.a.a(context2, i);
            if (a2 != null && Process.myPid() == a2.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = e;
                if (processErrorStateInfo != null && a.a(processErrorStateInfo, a2)) {
                    return null;
                }
                e = a2;
                f539a = null;
                f540b = SystemClock.uptimeMillis();
                f541c = false;
                return a.a(a2);
            }
        } catch (Throwable unused) {
        }
        String str = f539a;
        if (str == null) {
            return null;
        }
        f541c = true;
        f539a = null;
        f540b = SystemClock.uptimeMillis();
        return str;
    }

    public static JSONObject a(boolean z) {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", v.a(stackTrace));
            return jSONObject;
        } catch (Throwable th) {
            com.apm.insight.b.a().a("NPTH_CATCH", th);
            return null;
        }
    }

    public static void a(String str, com.apm.insight.e eVar) {
        com.apm.insight.e eVar2 = (com.apm.insight.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.apm.insight.e.class, "com.byted.broadcast.lite");
        FileObserver fileObserver = d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        FileObserver fileObserver2 = new FileObserver(str, 136, eVar2, str) { // from class: com.apm.insight.b.d.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.apm.insight.e f542a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f543b;

            {
                this.f542a = (com.apm.insight.e) ZeusTransformUtils.wrapperContextForParams(eVar2, com.apm.insight.e.class, "com.byted.broadcast.lite");
                this.f543b = str;
            }

            @Override // android.os.FileObserver
            public void onEvent(int i, String str2) {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    String unused = d.f539a = this.f542a.a(this.f543b, str2);
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
            }
        };
        d = fileObserver2;
        fileObserver2.startWatching();
    }

    public static boolean a() {
        return f541c;
    }

    public static void b() {
        e = null;
    }
}
