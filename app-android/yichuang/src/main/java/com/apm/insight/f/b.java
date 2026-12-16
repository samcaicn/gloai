package com.apm.insight.f;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.c;
import com.apm.insight.k.i;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    private static String a(StackTraceElement[] stackTraceElementArr, int i) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < stackTraceElementArr.length) {
            v.a(stackTraceElementArr[i], sb);
            i++;
        }
        return sb.toString();
    }

    static /* synthetic */ void a(Object obj, Throwable th, String str, boolean z, Map map, String str2) {
        b(obj, th, str, z, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), str2);
    }

    public static void a(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, String str3) {
        try {
            q.b().a(new Runnable(obj, th, str, z, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), str2, str3) { // from class: com.apm.insight.f.b.2

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f620a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ Throwable f621b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ String f622c;
                final /* synthetic */ boolean d;
                final /* synthetic */ Map e;
                final /* synthetic */ String f;
                final /* synthetic */ String g;

                {
                    this.e = (Map) ZeusTransformUtils.wrapperContextForParams(r7, Map.class, "com.byted.broadcast.lite");
                    this.f = str2;
                    this.g = str3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.b(this.f620a, this.f621b, this.f622c, this.d, this.e, this.f, this.g);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void a(Throwable th, String str, boolean z) {
        a(th, str, z, "core_exception_monitor");
    }

    public static void a(Throwable th, String str, boolean z, String str2) {
        a(th, str, z, (Map<String, String>) null, str2);
    }

    public static void a(Throwable th, String str, boolean z, Map<String, String> map, String str2) {
        try {
            q.b().a(new Runnable(th, str, z, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), str2) { // from class: com.apm.insight.f.b.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Throwable f617a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f618b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f619c;
                final /* synthetic */ Map d;
                final /* synthetic */ String e;

                {
                    this.d = (Map) ZeusTransformUtils.wrapperContextForParams(r6, Map.class, "com.byted.broadcast.lite");
                    this.e = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.a((Object) null, this.f617a, this.f618b, this.f619c, this.d, this.e);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void a(Map<String, String> map, c cVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject();
            if (map2 != null) {
                Iterator it = map2.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    jSONObject.put(str, map2.get(str));
                }
                cVar.a("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    static /* synthetic */ void a(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, String str3, Map map) {
        b(stackTraceElementArr, i, str, str2, str3, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static void a(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, Map<String, String> map) {
        try {
            q.b().a(new Runnable(stackTraceElementArr, i, str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")) { // from class: com.apm.insight.f.b.3

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ StackTraceElement[] f623a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f624b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ String f625c;
                final /* synthetic */ String d;
                final /* synthetic */ Map e;

                {
                    this.e = (Map) ZeusTransformUtils.wrapperContextForParams(r7, Map.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.a(this.f623a, this.f624b, this.f625c, this.d, "core_exception_monitor", this.e);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void b(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2) {
        c(obj, th, str, z, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "EnsureNotReachHere", str2);
    }

    static /* synthetic */ void b(Object obj, Throwable th, String str, boolean z, Map map, String str2, String str3) {
        c(obj, th, str, z, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), str2, str3);
    }

    private static void b(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, String str3, Map<String, String> map) {
        StackTraceElement stackTraceElement;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i + 1 && (stackTraceElement = stackTraceElementArr[i]) != null) {
                    String a2 = a(stackTraceElementArr, i);
                    if (TextUtils.isEmpty(a2)) {
                        return;
                    }
                    c a3 = c.a(stackTraceElement, a2, str, Thread.currentThread().getName(), true, str2, str3);
                    a((Map<String, String>) map2, a3);
                    f.a().a(CrashType.ENSURE, a3);
                    i.a(a3);
                    com.apm.insight.l.q.b("[report] " + str);
                }
            } catch (Throwable th) {
                com.apm.insight.l.q.b(th);
            }
        }
    }

    private static void c(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, String str3) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (th == null) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StackTraceElement stackTraceElement = stackTrace[0];
            if (stackTraceElement == null) {
                return;
            }
            String a2 = v.a(th);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            c a3 = c.a(stackTraceElement, a2, str, Thread.currentThread().getName(), z, str2, str3);
            if (obj != null) {
                a3.a("exception_line_num", (Object) com.apm.insight.entity.b.a(obj, th, stackTrace));
            }
            a((Map<String, String>) map2, a3);
            f.a().a(CrashType.ENSURE, a3);
            i.a(obj, a3);
            com.apm.insight.l.q.b("[reportException] " + str);
        } catch (Throwable th2) {
            com.apm.insight.l.q.b(th2);
        }
    }
}
