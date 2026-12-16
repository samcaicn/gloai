package com.bytedance.android.annie.param;

import android.os.Bundle;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.latch.Latch;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/param/AnnieContext;", "", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "latchProcess", "Lcom/bytedance/android/latch/Latch$Process;", "bundle", "Landroid/os/Bundle;", "uuid", "", "(Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;Lcom/bytedance/android/latch/Latch$Process;Landroid/os/Bundle;Ljava/lang/String;)V", "getBundle", "()Landroid/os/Bundle;", "getCommonLifecycle", "()Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "setCommonLifecycle", "(Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;)V", "getLatchProcess", "()Lcom/bytedance/android/latch/Latch$Process;", "setLatchProcess", "(Lcom/bytedance/android/latch/Latch$Process;)V", "getUuid", "()Ljava/lang/String;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieContext {

    /* renamed from: a, reason: collision with root package name */
    private ICommonLifecycle f1453a;

    /* renamed from: b, reason: collision with root package name */
    private Latch.d f1454b;

    /* renamed from: c, reason: collision with root package name */
    private final Bundle f1455c;
    private final String d;

    public AnnieContext() {
        this(null, null, null, null, 15, null);
    }

    public AnnieContext(ICommonLifecycle iCommonLifecycle, Latch.d dVar, Bundle bundle, String str) {
        ICommonLifecycle iCommonLifecycle2 = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
        Latch.d dVar2 = (Latch.d) ZeusTransformUtils.wrapperContextForParams(dVar, Latch.d.class, "com.byted.broadcast.lite");
        l.d(str, "uuid");
        this.f1453a = iCommonLifecycle2;
        this.f1454b = dVar2;
        this.f1455c = bundle;
        this.d = str;
        if (bundle != null) {
            bundle.putString("annie_uuid_key", str);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AnnieContext(com.bytedance.android.annie.api.monitor.ICommonLifecycle r3, com.bytedance.android.latch.Latch.d r4, android.os.Bundle r5, java.lang.String r6, int r7, kotlin.jvm.internal.g r8) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.annie.a.e.b> r8 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r8, r0)
            com.bytedance.android.annie.a.e.b r3 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r3
            java.lang.Class<com.bytedance.android.latch.a$d> r8 = com.bytedance.android.latch.Latch.d.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r8, r0)
            com.bytedance.android.latch.a$d r4 = (com.bytedance.android.latch.Latch.d) r4
            r8 = r7 & 1
            r1 = 0
            if (r8 == 0) goto L1f
            java.lang.Class<com.bytedance.android.annie.a.e.b> r3 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r0)
            com.bytedance.android.annie.a.e.b r3 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r3
        L1f:
            r8 = r7 & 2
            if (r8 == 0) goto L2b
            java.lang.Class<com.bytedance.android.latch.a$d> r4 = com.bytedance.android.latch.Latch.d.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r0)
            com.bytedance.android.latch.a$d r4 = (com.bytedance.android.latch.Latch.d) r4
        L2b:
            r8 = r7 & 4
            if (r8 == 0) goto L37
            java.lang.Class<android.os.Bundle> r5 = android.os.Bundle.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r0)
            android.os.Bundle r5 = (android.os.Bundle) r5
        L37:
            r7 = r7 & 8
            if (r7 == 0) goto L48
            java.util.UUID r6 = java.util.UUID.randomUUID()
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "UUID.randomUUID().toString()"
            kotlin.jvm.internal.l.b(r6, r7)
        L48:
            r2.<init>(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.param.AnnieContext.<init>(com.bytedance.android.annie.a.e.b, com.bytedance.android.latch.a$d, android.os.Bundle, java.lang.String, int, kotlin.jvm.internal.g):void");
    }

    /* renamed from: a, reason: from getter */
    public final ICommonLifecycle getF1453a() {
        return this.f1453a;
    }

    public final void a(ICommonLifecycle iCommonLifecycle) {
        this.f1453a = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
    }

    public final void a(Latch.d dVar) {
        this.f1454b = (Latch.d) ZeusTransformUtils.wrapperContextForParams(dVar, Latch.d.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final Latch.d getF1454b() {
        return this.f1454b;
    }

    /* renamed from: c, reason: from getter */
    public final Bundle getF1455c() {
        return this.f1455c;
    }
}
