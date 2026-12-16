package yu.yu.yu.z;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b implements yu.yu.yu.Vb.b {
    public final yu.yu.yu.Vb.a a;
    public int b = 0;
    public AtomicBoolean c = new AtomicBoolean(false);
    public final SparseArray<ab.yu.z.yu.a> d = new SparseArray<>();
    public final ExecutorService e = Executors.newSingleThreadExecutor();
    public final ExecutorService f = Executors.newSingleThreadExecutor();

    public b(Context context, File file) {
        this.a = new yu.yu.yu.ab.b(this, file, yu.yu.yu.ab.a.a(context));
        yu.yu.yu.ab.d.d("flavor:%s;scheduleDelay:%d;period=%d", "mq", 30, 60);
        long j = 60;
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(new d(this, 30), j, j, TimeUnit.MINUTES);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r6, org.json.JSONObject r7, java.util.Map<java.lang.String, java.lang.String> r8, boolean r9, ab.yu.z.yu.a r10) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = "submit_content:%d"
            yu.yu.yu.ab.d.a(r2, r1)
            if (r8 == 0) goto L66
            if (r7 != 0) goto L14
            goto L66
        L14:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L59
            r1.<init>()     // Catch: java.lang.Exception -> L59
            r2 = -1
            if (r6 <= r2) goto L22
            java.lang.String r2 = "cmdid"
            r7.put(r2, r6)     // Catch: java.lang.Exception -> L59
            goto L25
        L22:
            if (r6 >= r2) goto L25
            goto L66
        L25:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L59
            r6.<init>()     // Catch: java.lang.Exception -> L59
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Exception -> L59
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> L59
        L32:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> L59
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Exception -> L59
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L59
            java.lang.Object r4 = r2.getKey()     // Catch: java.lang.Exception -> L59
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L59
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L59
            r6.put(r4, r2)     // Catch: java.lang.Exception -> L59
            goto L32
        L4c:
            java.lang.String r8 = "data"
            r7.put(r8, r6)     // Catch: java.lang.Exception -> L59
            r1.put(r7)     // Catch: java.lang.Exception -> L59
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L59
            goto L68
        L59:
            r6 = move-exception
            r6.printStackTrace()
            java.lang.String r6 = r6.toString()
            r7 = 6
            yu.yu.yu.ab.d.a(r7, r6)
        L66:
            java.lang.String r6 = ""
        L68:
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L75
            r6 = 5
            java.lang.String r7 = "submit_content is empty"
            yu.yu.yu.ab.d.a(r6, r7)
            return
        L75:
            int r7 = r6.length()
            r8 = 8192(0x2000, float:1.14794E-41)
            if (r7 <= r8) goto L8b
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r3] = r7
            java.lang.String r7 = "submit data is too large[%d]"
            yu.yu.yu.ab.d.b(r7, r6)
            return
        L8b:
            r5.a(r6, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yu.yu.yu.z.b.a(int, org.json.JSONObject, java.util.Map, boolean, ab.yu.z.yu.a):void");
    }

    public final void a(final String str, final boolean z, final ab.yu.z.yu.a aVar) {
        this.f.execute(new Runnable() { // from class: yu.yu.yu.z.-$$Lambda$b$nar5SYpEo9Nbk33gwUyp9FY53ds
            @Override // java.lang.Runnable
            public final void run() {
                b.this.a(str, aVar, z);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yu.yu.yu.z.b.a(java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, ab.yu.z.yu.a aVar, boolean z) {
        if (aVar != null) {
            synchronized (this.d) {
                this.d.put(str.hashCode(), aVar);
            }
        }
        yu.yu.yu.ab.b bVar = (yu.yu.yu.ab.b) this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                if (z) {
                    bVar.e.offer(str);
                    while (bVar.e.size() >= 102400) {
                        yu.yu.yu.ab.d.a(5, "over max size,do pop");
                        bVar.e.poll();
                    }
                } else {
                    bVar.b(str);
                }
            }
            if (z) {
                yu.yu.yu.ab.b bVar2 = (yu.yu.yu.ab.b) this.a;
                if (!(bVar2.e.isEmpty() && bVar2.f.isEmpty()) && this.c.compareAndSet(false, true)) {
                    yu.yu.yu.ab.d.a(2, "thread_starting");
                    this.e.execute(new a(this));
                    return;
                }
                return;
            }
            return;
        }
        throw null;
    }
}
