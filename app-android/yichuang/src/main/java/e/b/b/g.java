package e.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import org.json.JSONObject;

/* compiled from: Dr.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g {
    public static final String a = g.class.getSimpleName() + "#";
    public static b<n> b = new a();

    /* compiled from: Dr.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends b<n> {
        @Override // e.b.b.b
        public n a(Object[] objArr) {
            return new n((Context) objArr[0]);
        }
    }

    @WorkerThread
    public static String a(SharedPreferences sharedPreferences) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String b2 = e.a.b(sharedPreferences);
        String str = a + "getCdid takes " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms";
        return b2;
    }

    @Nullable
    @AnyThread
    public static String b(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        if (r4 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006a, code lost:
    
        r10.a.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        if (r4 == false) goto L20;
     */
    @androidx.annotation.Nullable
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map c(@androidx.annotation.NonNull android.content.Context r10) {
        /*
            long r0 = android.os.SystemClock.elapsedRealtime()
            e.b.b.b<e.b.b.n> r2 = e.b.b.g.b
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r10
            java.lang.Object r10 = r2.b(r3)
            e.b.b.n r10 = (e.b.b.n) r10
            boolean r2 = r10.f343c
            java.lang.String r3 = " ms"
            if (r2 != 0) goto L1a
            r10 = 0
            goto L88
        L1a:
            r10.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Oaid#getOaid timeoutMills="
            r2.append(r5)
            r5 = 100
            r2.append(r5)
            r2.toString()
            java.util.Map<java.lang.String, java.lang.String> r2 = r10.g
            if (r2 != 0) goto L78
            long r7 = android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.locks.ReentrantLock r2 = r10.a     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            boolean r4 = r2.tryLock(r5, r9)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            r2.<init>()     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            java.lang.String r5 = "Oaid#getOaid locked="
            r2.append(r5)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            r2.append(r4)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            java.lang.String r5 = ", took "
            r2.append(r5)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            long r5 = r5 - r7
            r2.append(r5)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            r2.append(r3)     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            r2.toString()     // Catch: java.lang.Throwable -> L62 java.lang.InterruptedException -> L64
            if (r4 == 0) goto L78
            goto L6a
        L62:
            r0 = move-exception
            goto L70
        L64:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r4 == 0) goto L78
        L6a:
            java.util.concurrent.locks.ReentrantLock r2 = r10.a
            r2.unlock()
            goto L78
        L70:
            if (r4 == 0) goto L77
            java.util.concurrent.locks.ReentrantLock r10 = r10.a
            r10.unlock()
        L77:
            throw r0
        L78:
            java.lang.String r2 = "Oaid#getOaid return apiMap="
            java.lang.StringBuilder r2 = e.a.a.a.a.b(r2)
            java.util.Map<java.lang.String, java.lang.String> r4 = r10.g
            r2.append(r4)
            r2.toString()
            java.util.Map<java.lang.String, java.lang.String> r10 = r10.g
        L88:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = e.b.b.g.a
            r2.append(r4)
            java.lang.String r4 = "getOaid takes "
            r2.append(r4)
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r0
            r2.append(r4)
            r2.append(r3)
            r2.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.b.g.c(android.content.Context):java.util.Map");
    }
}
