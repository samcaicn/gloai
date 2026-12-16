package ca.da.da;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: Dr.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f407a = f.class.getSimpleName() + "#";

    /* renamed from: b, reason: collision with root package name */
    public static b<m> f408b = new a();

    /* compiled from: Dr.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends b<m> {
        @Override // ca.da.da.b
        public m a(Object[] objArr) {
            return new m((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"));
        }
    }

    public static String a(SharedPreferences sharedPreferences) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        SystemClock.elapsedRealtime();
        String str = (String) ZeusTransformUtils.preCheckCast(d.f406a.b(sharedPreferences2), String.class, "com.byted.broadcast.lite");
        SystemClock.elapsedRealtime();
        return str;
    }

    public static void b(ca.da.ca.e eVar) {
        m.b((ca.da.ca.e) ZeusTransformUtils.wrapperContextForParams(eVar, ca.da.ca.e.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        r6.f413a.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map a(android.content.Context r6) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            android.os.SystemClock.elapsedRealtime()
            ca.da.da.b<ca.da.da.m> r0 = ca.da.da.f.f408b
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r6
            java.lang.Object r6 = r0.b(r2)
            java.lang.Class<ca.da.da.m> r0 = ca.da.da.m.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            ca.da.da.m r6 = (ca.da.da.m) r6
            boolean r0 = r6.f415c
            if (r0 != 0) goto L27
            r6 = 0
            goto L67
        L27:
            r6.a()
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.g
            if (r0 != 0) goto L57
            android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.locks.ReentrantLock r0 = r6.f413a     // Catch: java.lang.Throwable -> L41 java.lang.InterruptedException -> L43
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L41 java.lang.InterruptedException -> L43
            r4 = 100
            boolean r3 = r0.tryLock(r4, r1)     // Catch: java.lang.Throwable -> L41 java.lang.InterruptedException -> L43
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L41 java.lang.InterruptedException -> L43
            if (r3 == 0) goto L57
            goto L49
        L41:
            r0 = move-exception
            goto L4f
        L43:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L57
        L49:
            java.util.concurrent.locks.ReentrantLock r0 = r6.f413a
            r0.unlock()
            goto L57
        L4f:
            if (r3 == 0) goto L56
            java.util.concurrent.locks.ReentrantLock r6 = r6.f413a
            r6.unlock()
        L56:
            throw r0
        L57:
            java.lang.String r0 = "Oaid#getOaid return apiMap="
            java.lang.StringBuilder r0 = ca.ca.ca.ca.a.a(r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r6.g
            r0.append(r1)
            r0.toString()
            java.util.Map<java.lang.String, java.lang.String> r6 = r6.g
        L67:
            android.os.SystemClock.elapsedRealtime()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.da.f.a(android.content.Context):java.util.Map");
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    public static void a(ca.da.ca.e eVar) {
        m.a((ca.da.ca.e) ZeusTransformUtils.wrapperContextForParams(eVar, ca.da.ca.e.class, "com.byted.broadcast.lite"));
    }
}
