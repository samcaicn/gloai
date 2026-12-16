package com.apm.insight.k;

import com.apm.insight.CrashType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<d> f682a = new ConcurrentLinkedQueue<>();

    /* renamed from: com.apm.insight.k.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f683a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f683a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f683a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f683a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private JSONObject f684a;

        /* renamed from: b, reason: collision with root package name */
        private JSONObject f685b;

        /* renamed from: c, reason: collision with root package name */
        private CrashType f686c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(JSONObject jSONObject, CrashType crashType) {
            this.f686c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f684a = ((JSONArray) ZeusTransformUtils.preCheckCast(jSONObject.opt("data"), JSONArray.class, "com.byted.broadcast.lite")).optJSONObject(0);
            } else {
                this.f684a = jSONObject;
            }
            this.f685b = jSONObject.optJSONObject("header");
        }

        public String a() {
            return this.f684a.optString("crash_thread_name", null);
        }

        public long b() {
            return this.f684a.optLong("app_start_time", -1L);
        }

        public String c() {
            int i = AnonymousClass1.f683a[this.f686c.ordinal()];
            if (i == 1) {
                return this.f684a.optString("data", null);
            }
            if (i == 2) {
                return this.f684a.optString("stack", null);
            }
            if (i != 3) {
                return null;
            }
            return this.f684a.optString("data", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<d> concurrentLinkedQueue = f682a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a aVar = new a(jSONObject, crashType);
        while (!f682a.isEmpty()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(f682a.poll(), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.a(crashType, aVar);
            }
        }
        f682a = null;
    }

    public abstract void a(CrashType crashType, a aVar);
}
