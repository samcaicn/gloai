package com.ss.videoarch.strategy.b_;

import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LSSettingsApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private final f f1341d;

    /* renamed from: e, reason: collision with root package name */
    private final com.ss.videoarch.strategy.b_.a f1342e;
    private final Set<a> b = new HashSet();
    private final Handler c = new Handler(Looper.getMainLooper());

    /* renamed from: f, reason: collision with root package name */
    private com.ss.videoarch.strategy.b_.a_.a f1343f = null;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1344g = false;
    private int h = 0;
    private String i = "\n    \"RecommendSettingsRequest\":{\n        \"Enabled\":true,\n        \"BusinessInfo\":{\n            \"ProjectKeys\":[\"live_stream_strategy_engine\"]\n        }\n    }";
    private String j = "";
    public boolean a = true;

    /* compiled from: LSSettingsApi.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(com.ss.videoarch.strategy.b_.a_.a aVar, String str);
    }

    static /* synthetic */ int c(e eVar) {
        int i = eVar.h + 1;
        eVar.h = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f fVar, com.ss.videoarch.strategy.b_.a aVar) {
        this.f1341d = fVar;
        this.f1342e = aVar;
    }

    public void a(a aVar) {
        this.b.add((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void b(a aVar) {
        this.b.remove((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void a(final String str) {
        if (this.f1344g) {
            return;
        }
        this.f1344g = true;
        this.f1341d.a(new Runnable() { // from class: com.ss.videoarch.strategy.b_.e.1
            /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r11 = this;
                    r0 = -1
                    com.ss.videoarch.strategy.inferenceEngine.b.a r2 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L4d
                    if (r2 == 0) goto L17
                    com.ss.videoarch.strategy.b_.e r2 = com.ss.videoarch.strategy.b_.e.this     // Catch: java.lang.Exception -> L4d
                    com.ss.videoarch.strategy.inferenceEngine.b.a r3 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L4d
                    com.ss.videoarch.strategy.b_.e r4 = com.ss.videoarch.strategy.b_.e.this     // Catch: java.lang.Exception -> L4d
                    boolean r4 = r4.a     // Catch: java.lang.Exception -> L4d
                    java.lang.String r5 = r2     // Catch: java.lang.Exception -> L4d
                    java.lang.String r3 = r3.a(r4, r5)     // Catch: java.lang.Exception -> L4d
                    com.ss.videoarch.strategy.b_.e.a(r2, r3)     // Catch: java.lang.Exception -> L4d
                L17:
                    com.ss.videoarch.strategy.b_.e r2 = com.ss.videoarch.strategy.b_.e.this     // Catch: java.lang.Exception -> L4d
                    boolean r2 = r2.a     // Catch: java.lang.Exception -> L4d
                    if (r2 == 0) goto L2b
                    com.ss.videoarch.strategy.inferenceEngine.b.a r2 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L4d
                    if (r2 == 0) goto L2b
                    com.ss.videoarch.strategy.inferenceEngine.b.a r2 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L4d
                    r3 = 1
                    r2.v = r3     // Catch: java.lang.Exception -> L4d
                    long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4d
                    goto L2c
                L2b:
                    r2 = r0
                L2c:
                    com.ss.videoarch.strategy.b_.a_.a r4 = new com.ss.videoarch.strategy.b_.a_.a     // Catch: java.lang.Exception -> L48
                    com.ss.videoarch.strategy.b_.e r5 = com.ss.videoarch.strategy.b_.e.this     // Catch: java.lang.Exception -> L48
                    com.ss.videoarch.strategy.b_.a r5 = com.ss.videoarch.strategy.b_.e.b(r5)     // Catch: java.lang.Exception -> L48
                    java.lang.String r6 = "/api/neptune/v3/sdk/PackLiveSDK"
                    com.ss.videoarch.strategy.b_.e r7 = com.ss.videoarch.strategy.b_.e.this     // Catch: java.lang.Exception -> L48
                    java.lang.String r8 = com.ss.videoarch.strategy.b_.e.a(r7)     // Catch: java.lang.Exception -> L48
                    java.lang.String r7 = com.ss.videoarch.strategy.b_.e.b(r7, r8)     // Catch: java.lang.Exception -> L48
                    org.json.JSONObject r5 = r5.a(r6, r7)     // Catch: java.lang.Exception -> L48
                    r4.<init>(r5)     // Catch: java.lang.Exception -> L48
                    goto L56
                L48:
                    r4 = move-exception
                    r9 = r2
                    r2 = r4
                    r3 = r9
                    goto L4f
                L4d:
                    r2 = move-exception
                    r3 = r0
                L4f:
                    r2.printStackTrace()
                    r2 = 0
                    r9 = r3
                    r4 = r2
                    r2 = r9
                L56:
                    com.ss.videoarch.strategy.b_.e r5 = com.ss.videoarch.strategy.b_.e.this
                    boolean r5 = r5.a
                    if (r5 == 0) goto L7f
                    if (r4 == 0) goto L76
                    com.ss.videoarch.strategy.b_.e r5 = com.ss.videoarch.strategy.b_.e.this
                    r6 = 0
                    r5.a = r6
                    com.ss.videoarch.strategy.inferenceEngine.b.a r5 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
                    if (r5 == 0) goto L7f
                    int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                    if (r5 == 0) goto L7f
                    com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
                    long r5 = java.lang.System.currentTimeMillis()
                    long r5 = r5 - r2
                    int r1 = (int) r5
                    r0.w = r1
                    goto L7f
                L76:
                    com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
                    if (r0 == 0) goto L7f
                    com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
                    r1 = -1
                    r0.w = r1
                L7f:
                    com.ss.videoarch.strategy.b_.e r0 = com.ss.videoarch.strategy.b_.e.this
                    android.os.Handler r0 = com.ss.videoarch.strategy.b_.e.f(r0)
                    com.ss.videoarch.strategy.b_.e$1$1 r1 = new com.ss.videoarch.strategy.b_.e$1$1
                    r1.<init>()
                    r0.post(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.b_.e.AnonymousClass1.run():void");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(final java.lang.String r14, final android.os.Handler r15) {
        /*
            r13 = this;
            r0 = -1
            r2 = 0
            r3 = 1
            com.ss.videoarch.strategy.inferenceEngine.b.a r4 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L3d
            if (r4 == 0) goto L12
            com.ss.videoarch.strategy.inferenceEngine.b.a r4 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L3d
            boolean r5 = r13.a     // Catch: java.lang.Exception -> L3d
            java.lang.String r4 = r4.a(r5, r14)     // Catch: java.lang.Exception -> L3d
            r13.j = r4     // Catch: java.lang.Exception -> L3d
        L12:
            boolean r4 = r13.a     // Catch: java.lang.Exception -> L3d
            if (r4 == 0) goto L23
            com.ss.videoarch.strategy.inferenceEngine.b.a r4 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L3d
            if (r4 == 0) goto L23
            com.ss.videoarch.strategy.inferenceEngine.b.a r4 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer     // Catch: java.lang.Exception -> L3d
            r4.v = r3     // Catch: java.lang.Exception -> L3d
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L3d
            goto L24
        L23:
            r4 = r0
        L24:
            com.ss.videoarch.strategy.b_.a_.a r6 = new com.ss.videoarch.strategy.b_.a_.a     // Catch: java.lang.Exception -> L38
            com.ss.videoarch.strategy.b_.a r7 = r13.f1342e     // Catch: java.lang.Exception -> L38
            java.lang.String r8 = "/api/neptune/v3/sdk/PackLiveSDK"
            java.lang.String r9 = r13.j     // Catch: java.lang.Exception -> L38
            java.lang.String r9 = r13.b(r9)     // Catch: java.lang.Exception -> L38
            org.json.JSONObject r7 = r7.a(r8, r9)     // Catch: java.lang.Exception -> L38
            r6.<init>(r7)     // Catch: java.lang.Exception -> L38
            goto L44
        L38:
            r6 = move-exception
            r11 = r4
            r4 = r6
            r5 = r11
            goto L3f
        L3d:
            r4 = move-exception
            r5 = r0
        L3f:
            r4.printStackTrace()
            r4 = r5
            r6 = r2
        L44:
            boolean r7 = r13.a
            r8 = 0
            if (r7 == 0) goto L69
            if (r6 == 0) goto L60
            r13.a = r8
            com.ss.videoarch.strategy.inferenceEngine.b.a r7 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            if (r7 == 0) goto L69
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 == 0) goto L69
            com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r4
            int r1 = (int) r9
            r0.w = r1
            goto L69
        L60:
            com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            if (r0 == 0) goto L69
            com.ss.videoarch.strategy.inferenceEngine.b.a r0 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            r1 = -1
            r0.w = r1
        L69:
            if (r6 != 0) goto L8a
            int r0 = r13.h
            int r0 = r0 + r3
            r13.h = r0
            r1 = 5
            if (r0 <= r1) goto L7c
            com.ss.videoarch.strategy.inferenceEngine.b.a r14 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            if (r14 == 0) goto L7b
            com.ss.videoarch.strategy.inferenceEngine.b.a r14 = com.ss.videoarch.strategy.LiveStrategyManager.mDnsOptimizer
            r14.y = r3
        L7b:
            return
        L7c:
            r15.removeCallbacksAndMessages(r2)
            com.ss.videoarch.strategy.b_.e$2 r0 = new com.ss.videoarch.strategy.b_.e$2
            r0.<init>()
            r1 = 10000(0x2710, double:4.9407E-320)
            r15.postDelayed(r0, r1)
            return
        L8a:
            r13.h = r8
            r13.f1343f = r6
            java.util.Set<com.ss.videoarch.strategy.b_.e$a> r15 = r13.b
            java.util.Iterator r15 = r15.iterator()
        L94:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r15.next()
            java.lang.Class<com.ss.videoarch.strategy.b_.e$a> r1 = com.ss.videoarch.strategy.b_.e.a.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.ss.videoarch.strategy.b_.e$a r0 = (com.ss.videoarch.strategy.b_.e.a) r0
            com.ss.videoarch.strategy.b_.a_.a r1 = r13.f1343f
            r0.a(r1, r14)
            goto L94
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.b_.e.a(java.lang.String, android.os.Handler):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, final String str) {
        this.c.removeCallbacksAndMessages(null);
        this.c.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.b_.e.3
            @Override // java.lang.Runnable
            public void run() {
                e.this.a(str);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append(this.i);
        if (!str.equals("")) {
            sb.append(",");
            sb.append(str);
        }
        sb.append("}");
        return sb.toString();
    }
}
