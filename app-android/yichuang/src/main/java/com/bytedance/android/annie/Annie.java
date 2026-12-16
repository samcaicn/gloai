package com.bytedance.android.annie;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.c.dialog.DialogManager;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: Annie.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007J\u0014\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J2\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J0\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001bH\u0007J4\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J*\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J\u0016\u0010\"\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\"\u0010#\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001bH\u0007J2\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006&"}, d2 = {"Lcom/bytedance/android/annie/Annie;", "", "()V", "ANNI_TAG", "", "TAG", "<set-?>", "", "isBackground", "()Z", "appStateChange", "", "background", "closeAllAnnieDialog", "activity", "Landroid/app/Activity;", "commonErrorProcess", "throwable", "", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "getHybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "bundle", "Landroid/os/Bundle;", "presetWidthPx", "", "getHybridFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "getOpenTimeBundle", "monitorInit", "showHybridDialog", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Annie {

    /* renamed from: a */
    public static final Annie f941a = new Annie();

    /* renamed from: b */
    private static volatile boolean f942b;

    private Annie() {
    }

    public final boolean a() {
        return f942b;
    }

    @JvmStatic
    public static final HybridDialog a(Context context, Uri uri, ICommonLifecycle iCommonLifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICommonLifecycle iCommonLifecycle2 = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(uri, "uri");
        return a(context2, uri, iCommonLifecycle2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:3:0x003e, B:5:0x005d, B:10:0x0069, B:15:0x0098, B:16:0x00a1, B:27:0x007e, B:28:0x0092), top: B:2:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.annie.api.container.HybridDialog a(android.content.Context r10, android.net.Uri r11, com.bytedance.android.annie.api.monitor.ICommonLifecycle r12, android.os.Bundle r13) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.content.Context r10 = (android.content.Context) r10
            java.lang.Class<com.bytedance.android.annie.a.e.b> r0 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            com.bytedance.android.annie.a.e.b r12 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r12
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r10, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.d(r11, r0)
            com.bytedance.android.annie.a r0 = com.bytedance.android.annie.Annie.f941a
            android.os.Bundle r13 = r0.a(r13)
            com.bytedance.android.annie.f.d r9 = new com.bytedance.android.annie.f.d
            r9.<init>(r12)
            com.bytedance.android.annie.g.a r12 = new com.bytedance.android.annie.g.a
            java.lang.Class<com.bytedance.android.annie.a.e.b> r2 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r2, r1)
            r3 = r2
            com.bytedance.android.annie.a.e.b r3 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r3
            r4 = 0
            r6 = 0
            r7 = 8
            r8 = 0
            r2 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r2 = 0
            kotlin.o$a r3 = kotlin.o.a     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = "url"
            java.lang.String r3 = r11.getQueryParameter(r3)     // Catch: java.lang.Throwable -> La6
            java.lang.Class<com.bytedance.android.annie.a.e.a> r4 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r4, r1)     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.annie.a.e.a r4 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r4     // Catch: java.lang.Throwable -> La6
            r0.a(r4, r11, r13)     // Catch: java.lang.Throwable -> La6
            java.lang.Class<java.lang.CharSequence> r13 = java.lang.CharSequence.class
            java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r13, r1)     // Catch: java.lang.Throwable -> La6
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13     // Catch: java.lang.Throwable -> La6
            r0 = 1
            if (r13 == 0) goto L66
            boolean r13 = kotlin.e.n.a(r13)     // Catch: java.lang.Throwable -> La6
            if (r13 == 0) goto L64
            goto L66
        L64:
            r13 = 0
            goto L67
        L66:
            r13 = 1
        L67:
            if (r13 != 0) goto La0
            com.bytedance.android.annie.service.latch.i r13 = com.bytedance.android.annie.service.latch.LatchUtils.f1824a     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.annie.service.latch.i$a r13 = r13.a(r11, r3)     // Catch: java.lang.Throwable -> La6
            int[] r4 = com.bytedance.android.annie.b.f973a     // Catch: java.lang.Throwable -> La6
            int r13 = r13.ordinal()     // Catch: java.lang.Throwable -> La6
            r13 = r4[r13]     // Catch: java.lang.Throwable -> La6
            if (r13 == r0) goto L92
            r0 = 2
            if (r13 == r0) goto L7e
        L7c:
            r13 = r2
            goto L98
        L7e:
            com.bytedance.android.annie.service.latch.h r13 = com.bytedance.android.annie.service.latch.LatchService.f1822a     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.annie.service.latch.c r0 = new com.bytedance.android.annie.service.latch.c     // Catch: java.lang.Throwable -> La6
            r0.<init>(r10, r11, r3, r12)     // Catch: java.lang.Throwable -> La6
            java.lang.Class<com.bytedance.android.latch.a$b> r4 = com.bytedance.android.latch.Latch.b.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.latch.a$b r0 = (com.bytedance.android.latch.Latch.b) r0     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.latch.a$d r13 = r13.a(r10, r3, r0)     // Catch: java.lang.Throwable -> La6
            goto L98
        L92:
            com.bytedance.android.annie.service.l.l r13 = com.bytedance.android.annie.service.prefetch.PrefetchService.f1797a     // Catch: java.lang.Throwable -> La6
            r13.a(r3)     // Catch: java.lang.Throwable -> La6
            goto L7c
        L98:
            r12.a(r13)     // Catch: java.lang.Throwable -> La6
            com.bytedance.android.annie.a.c.a r10 = com.bytedance.android.annie.AnnieInner.a(r10, r11, r12)     // Catch: java.lang.Throwable -> La6
            goto La1
        La0:
            r10 = r2
        La1:
            java.lang.Object r10 = kotlin.o.f(r10)     // Catch: java.lang.Throwable -> La6
            goto Lb1
        La6:
            r10 = move-exception
            kotlin.o$a r11 = kotlin.o.a
            java.lang.Object r10 = kotlin.p.a(r10)
            java.lang.Object r10 = kotlin.o.f(r10)
        Lb1:
            boolean r11 = kotlin.o.a(r10)
            if (r11 == 0) goto Lc0
            java.lang.Class<com.bytedance.android.annie.a.c.a> r11 = com.bytedance.android.annie.api.container.HybridDialog.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r11, r1)
            com.bytedance.android.annie.a.c.a r10 = (com.bytedance.android.annie.api.container.HybridDialog) r10
            return r10
        Lc0:
            java.lang.Throwable r10 = kotlin.o.c(r10)
            if (r10 == 0) goto Ld1
            java.lang.Class<com.bytedance.android.annie.a.e.a> r11 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r11, r1)
            com.bytedance.android.annie.a.e.a r11 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r11
            a(r10, r11)
        Ld1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.a(android.content.Context, android.net.Uri, com.bytedance.android.annie.a.e.b, android.os.Bundle):com.bytedance.android.annie.a.c.a");
    }

    @JvmStatic
    public static final HybridCard a(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(uri, "uri");
        return b(context2, uri, (ICommonLifecycle) ZeusTransformUtils.preCheckCast(commonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite"), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a9  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.annie.api.card.HybridCard b(android.content.Context r10, android.net.Uri r11, com.bytedance.android.annie.api.monitor.ICommonLifecycle r12, android.os.Bundle r13) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.content.Context r10 = (android.content.Context) r10
            java.lang.Class<com.bytedance.android.annie.a.e.b> r0 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            com.bytedance.android.annie.a.e.b r12 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r12
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r10, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.d(r11, r0)
            com.bytedance.android.annie.a r0 = com.bytedance.android.annie.Annie.f941a
            android.os.Bundle r13 = r0.a(r13)
            com.bytedance.android.annie.f.d r9 = new com.bytedance.android.annie.f.d
            r9.<init>(r12)
            com.bytedance.android.annie.g.a r12 = new com.bytedance.android.annie.g.a
            java.lang.Class<com.bytedance.android.annie.a.e.b> r2 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r2, r1)
            r3 = r2
            com.bytedance.android.annie.a.e.b r3 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r3
            r4 = 0
            r6 = 0
            r7 = 8
            r8 = 0
            r2 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r2 = 0
            kotlin.o$a r3 = kotlin.o.a     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = "url"
            java.lang.String r3 = r11.getQueryParameter(r3)     // Catch: java.lang.Throwable -> L8f
            java.lang.Class<com.bytedance.android.annie.a.e.a> r4 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r4, r1)     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.annie.a.e.a r4 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r4     // Catch: java.lang.Throwable -> L8f
            r0.a(r4, r11, r13)     // Catch: java.lang.Throwable -> L8f
            if (r3 == 0) goto L82
            com.bytedance.android.annie.service.latch.i r13 = com.bytedance.android.annie.service.latch.LatchUtils.f1824a     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.annie.service.latch.i$a r13 = r13.a(r11, r3)     // Catch: java.lang.Throwable -> L8f
            int[] r0 = com.bytedance.android.annie.b.f974b     // Catch: java.lang.Throwable -> L8f
            int r13 = r13.ordinal()     // Catch: java.lang.Throwable -> L8f
            r13 = r0[r13]     // Catch: java.lang.Throwable -> L8f
            r0 = 1
            if (r13 == r0) goto L7d
            r0 = 2
            if (r13 == r0) goto L69
            goto L82
        L69:
            com.bytedance.android.annie.service.latch.h r13 = com.bytedance.android.annie.service.latch.LatchService.f1822a     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.annie.service.latch.c r0 = new com.bytedance.android.annie.service.latch.c     // Catch: java.lang.Throwable -> L8f
            r0.<init>(r10, r11, r3, r12)     // Catch: java.lang.Throwable -> L8f
            java.lang.Class<com.bytedance.android.latch.a$b> r4 = com.bytedance.android.latch.Latch.b.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.latch.a$b r0 = (com.bytedance.android.latch.Latch.b) r0     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.latch.a$d r13 = r13.a(r10, r3, r0)     // Catch: java.lang.Throwable -> L8f
            goto L83
        L7d:
            com.bytedance.android.annie.service.l.l r13 = com.bytedance.android.annie.service.prefetch.PrefetchService.f1797a     // Catch: java.lang.Throwable -> L8f
            r13.a(r3)     // Catch: java.lang.Throwable -> L8f
        L82:
            r13 = r2
        L83:
            r12.a(r13)     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.annie.a.b.a r10 = com.bytedance.android.annie.AnnieInner.b(r10, r11, r12)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r10 = kotlin.o.f(r10)     // Catch: java.lang.Throwable -> L8f
            goto L9a
        L8f:
            r10 = move-exception
            kotlin.o$a r11 = kotlin.o.a
            java.lang.Object r10 = kotlin.p.a(r10)
            java.lang.Object r10 = kotlin.o.f(r10)
        L9a:
            boolean r11 = kotlin.o.a(r10)
            if (r11 == 0) goto La9
            java.lang.Class<com.bytedance.android.annie.a.b.a> r11 = com.bytedance.android.annie.api.card.HybridCard.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r11, r1)
            com.bytedance.android.annie.a.b.a r10 = (com.bytedance.android.annie.api.card.HybridCard) r10
            return r10
        La9:
            java.lang.Throwable r10 = kotlin.o.c(r10)
            if (r10 == 0) goto Lba
            java.lang.Class<com.bytedance.android.annie.a.e.a> r11 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r11, r1)
            com.bytedance.android.annie.a.e.a r11 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r11
            a(r10, r11)
        Lba:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.b(android.content.Context, android.net.Uri, com.bytedance.android.annie.a.e.b, android.os.Bundle):com.bytedance.android.annie.a.b.a");
    }

    @JvmStatic
    public static final HybridFragment a(Uri uri, ICommonLifecycle iCommonLifecycle, Bundle bundle) {
        ICommonLifecycle iCommonLifecycle2 = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
        l.d(uri, "uri");
        return c(null, uri, iCommonLifecycle2, bundle);
    }

    private final Bundle a(Bundle bundle) {
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("open_time", System.currentTimeMillis());
            return bundle2;
        }
        if (bundle.getLong("open_time") > 0) {
            return bundle;
        }
        bundle.putLong("open_time", System.currentTimeMillis());
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.annie.api.container.HybridFragment c(android.content.Context r10, android.net.Uri r11, com.bytedance.android.annie.api.monitor.ICommonLifecycle r12, android.os.Bundle r13) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.content.Context r10 = (android.content.Context) r10
            java.lang.Class<com.bytedance.android.annie.a.e.b> r0 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            com.bytedance.android.annie.a.e.b r12 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r12
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.d(r11, r0)
            com.bytedance.android.annie.a r0 = com.bytedance.android.annie.Annie.f941a
            android.os.Bundle r13 = r0.a(r13)
            com.bytedance.android.annie.f.d r9 = new com.bytedance.android.annie.f.d
            r9.<init>(r12)
            com.bytedance.android.annie.g.a r12 = new com.bytedance.android.annie.g.a
            java.lang.Class<com.bytedance.android.annie.a.e.b> r2 = com.bytedance.android.annie.api.monitor.ICommonLifecycle.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r2, r1)
            r3 = r2
            com.bytedance.android.annie.a.e.b r3 = (com.bytedance.android.annie.api.monitor.ICommonLifecycle) r3
            r4 = 0
            r6 = 0
            r7 = 8
            r8 = 0
            r2 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r2 = 0
            kotlin.o$a r3 = kotlin.o.a     // Catch: java.lang.Throwable -> L8c
            java.lang.String r3 = "url"
            java.lang.String r3 = r11.getQueryParameter(r3)     // Catch: java.lang.Throwable -> L8c
            java.lang.Class<com.bytedance.android.annie.a.e.a> r4 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r4, r1)     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.annie.a.e.a r4 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r4     // Catch: java.lang.Throwable -> L8c
            r0.a(r4, r11, r13)     // Catch: java.lang.Throwable -> L8c
            if (r3 == 0) goto L7f
            com.bytedance.android.annie.service.latch.i r13 = com.bytedance.android.annie.service.latch.LatchUtils.f1824a     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.annie.service.latch.i$a r13 = r13.a(r11, r3)     // Catch: java.lang.Throwable -> L8c
            int[] r0 = com.bytedance.android.annie.b.f975c     // Catch: java.lang.Throwable -> L8c
            int r13 = r13.ordinal()     // Catch: java.lang.Throwable -> L8c
            r13 = r0[r13]     // Catch: java.lang.Throwable -> L8c
            r0 = 1
            if (r13 == r0) goto L7a
            r0 = 2
            if (r13 == r0) goto L64
            goto L7f
        L64:
            if (r10 == 0) goto L7f
            com.bytedance.android.annie.service.latch.h r13 = com.bytedance.android.annie.service.latch.LatchService.f1822a     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.annie.service.latch.c r0 = new com.bytedance.android.annie.service.latch.c     // Catch: java.lang.Throwable -> L8c
            r0.<init>(r10, r11, r3, r12)     // Catch: java.lang.Throwable -> L8c
            java.lang.Class<com.bytedance.android.latch.a$b> r4 = com.bytedance.android.latch.Latch.b.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.latch.a$b r0 = (com.bytedance.android.latch.Latch.b) r0     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.latch.a$d r10 = r13.a(r10, r3, r0)     // Catch: java.lang.Throwable -> L8c
            goto L80
        L7a:
            com.bytedance.android.annie.service.l.l r10 = com.bytedance.android.annie.service.prefetch.PrefetchService.f1797a     // Catch: java.lang.Throwable -> L8c
            r10.a(r3)     // Catch: java.lang.Throwable -> L8c
        L7f:
            r10 = r2
        L80:
            r12.a(r10)     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.annie.a.c.b r10 = com.bytedance.android.annie.AnnieInner.a(r11, r12)     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r10 = kotlin.o.f(r10)     // Catch: java.lang.Throwable -> L8c
            goto L97
        L8c:
            r10 = move-exception
            kotlin.o$a r11 = kotlin.o.a
            java.lang.Object r10 = kotlin.p.a(r10)
            java.lang.Object r10 = kotlin.o.f(r10)
        L97:
            boolean r11 = kotlin.o.a(r10)
            if (r11 == 0) goto La6
            java.lang.Class<com.bytedance.android.annie.a.c.b> r11 = com.bytedance.android.annie.api.container.HybridFragment.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r11, r1)
            com.bytedance.android.annie.a.c.b r10 = (com.bytedance.android.annie.api.container.HybridFragment) r10
            return r10
        La6:
            java.lang.Throwable r10 = kotlin.o.c(r10)
            if (r10 == 0) goto Lb7
            java.lang.Class<com.bytedance.android.annie.a.e.a> r11 = com.bytedance.android.annie.api.monitor.CommonLifecycle.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r11, r1)
            com.bytedance.android.annie.a.e.a r11 = (com.bytedance.android.annie.api.monitor.CommonLifecycle) r11
            a(r10, r11)
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.c(android.content.Context, android.net.Uri, com.bytedance.android.annie.a.e.b, android.os.Bundle):com.bytedance.android.annie.a.c.b");
    }

    @JvmStatic
    public static final void a(Throwable th, CommonLifecycle commonLifecycle) {
        l.d(th, "throwable");
        ALogger aLogger = ALogger.f1693a;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        aLogger.a("Annie_Init", message);
        if (commonLifecycle != null) {
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            commonLifecycle.a((View) null, 100, message2);
        }
        if (commonLifecycle != null) {
            String message3 = th.getMessage();
            commonLifecycle.b(100, message3 != null ? message3 : "");
        }
    }

    public static /* synthetic */ void a(Activity activity, int i, Object obj) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            activity2 = (Activity) ZeusTransformUtils.preCheckCast((Object) null, Activity.class, "com.byted.broadcast.lite");
        }
        a(activity2);
    }

    @JvmStatic
    public static final void a(Activity activity) {
        DialogManager.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void a(boolean z) {
        if (f942b == z) {
            return;
        }
        f942b = z;
        JSBridgeService jSBridgeService = JSBridgeService.f1694a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("active", !z);
        jSBridgeService.a("appStatusChange", jSONObject);
    }

    private final void a(CommonLifecycle commonLifecycle, Uri uri, Bundle bundle) {
        commonLifecycle.a(bundle);
        commonLifecycle.a();
        String uri2 = uri.toString();
        l.b(uri2, "uri.toString()");
        String queryParameter = uri.getQueryParameter("fallback_url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        commonLifecycle.a(uri2, queryParameter, false);
    }
}
