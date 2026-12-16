package com.ss.android.ugc.aweme.a;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* compiled from: ThreadPoolHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    private static g a = g.g().a();
    private static c b = new c() { // from class: com.ss.android.ugc.aweme.a.f.1
        @Override // com.ss.android.ugc.aweme.a.c
        public void a(JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public boolean a() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public void b(JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public boolean b() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public void c(JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public boolean c() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public void d(JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.a.c
        public boolean d() {
            return false;
        }
    };
    private static volatile ExecutorService c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile ExecutorService f204d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile ExecutorService f205e;

    /* renamed from: f, reason: collision with root package name */
    private static volatile ScheduledExecutorService f206f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile ExecutorService f207g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = a.c().iterator();
        while (it.hasNext()) {
            if (str.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                return true;
            }
        }
        return false;
    }

    public static g a() {
        return a;
    }

    public static c b() {
        return b;
    }

    public static boolean a(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        return executorService2 == c() || executorService2 == d() || executorService2 == e() || executorService2 == f() || executorService2 == g();
    }

    public static ExecutorService c() {
        if (c == null) {
            synchronized (f.class) {
                if (c == null) {
                    c = i.a().a(h.a(k.IO).a(), true);
                }
            }
        }
        return c;
    }

    public static ExecutorService d() {
        if (f204d == null) {
            synchronized (f.class) {
                if (f204d == null) {
                    f204d = i.a().a(h.a(k.DEFAULT).a(), true);
                }
            }
        }
        return f204d;
    }

    public static ExecutorService e() {
        if (f205e == null) {
            synchronized (f.class) {
                if (f205e == null) {
                    f205e = i.a().a(h.a(k.BACKGROUND).a(), true);
                }
            }
        }
        return f205e;
    }

    public static ScheduledExecutorService f() {
        if (f206f == null) {
            synchronized (f.class) {
                if (f206f == null) {
                    f206f = (ScheduledExecutorService) ZeusTransformUtils.preCheckCast(i.a().a(h.a(k.SCHEDULED).a(1).a(), true), ScheduledExecutorService.class, "com.byted.broadcast.lite");
                }
            }
        }
        return f206f;
    }

    public static ExecutorService g() {
        if (f207g == null) {
            synchronized (f.class) {
                if (f207g == null) {
                    f207g = i.a().a(h.a(k.SERIAL).a(), true);
                }
            }
        }
        return f207g;
    }

    public static ExecutorService a(h hVar) {
        if (hVar.a == k.IO || hVar.a == k.DEFAULT || hVar.a == k.BACKGROUND) {
            throw new IllegalArgumentException();
        }
        return i.a().a(hVar, false);
    }
}
