package com.facebook.fresco.animation.a;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.fresco.animation.a.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AnimationBackendDelegateWithInactivityCheck.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c<T extends com.facebook.fresco.animation.a.a> extends b<T> {
    private final com.facebook.common.time.b a;
    private final ScheduledExecutorService b;
    private boolean c;
    private long d;
    private long e;
    private long f;

    @Nullable
    private a g;
    private final Runnable h;

    /* compiled from: AnimationBackendDelegateWithInactivityCheck.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void f();
    }

    public static <T extends com.facebook.fresco.animation.a.a & a> b<T> a(T t, com.facebook.common.time.b bVar, ScheduledExecutorService scheduledExecutorService) {
        com.facebook.fresco.animation.a.a aVar = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(t, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return a(aVar, (a) ZeusTransformUtils.preCheckCast(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ScheduledExecutorService) ZeusTransformUtils.wrapperContextForParams(scheduledExecutorService, ScheduledExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static <T extends com.facebook.fresco.animation.a.a> b<T> a(T t, a aVar, com.facebook.common.time.b bVar, ScheduledExecutorService scheduledExecutorService) {
        return new c((com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(t, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ScheduledExecutorService) ZeusTransformUtils.wrapperContextForParams(scheduledExecutorService, ScheduledExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private c(@javax.annotation.Nullable T r3, @javax.annotation.Nullable com.facebook.fresco.animation.a.c.a r4, com.facebook.common.time.b r5, java.util.concurrent.ScheduledExecutorService r6) {
        /*
            r2 = this;
            java.lang.Class<com.facebook.fresco.animation.a.a> r0 = com.facebook.fresco.animation.a.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.facebook.fresco.animation.a.a r3 = (com.facebook.fresco.animation.a.a) r3
            java.lang.Class<com.facebook.fresco.animation.a.c$a> r0 = com.facebook.fresco.animation.a.c.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.facebook.fresco.animation.a.c$a r4 = (com.facebook.fresco.animation.a.c.a) r4
            java.lang.Class<com.facebook.common.time.b> r0 = com.facebook.common.time.b.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.facebook.common.time.b r5 = (com.facebook.common.time.b) r5
            java.lang.Class<java.util.concurrent.ScheduledExecutorService> r0 = java.util.concurrent.ScheduledExecutorService.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.concurrent.ScheduledExecutorService r6 = (java.util.concurrent.ScheduledExecutorService) r6
            r2.<init>(r3)
            r3 = 0
            r2.c = r3
            r0 = 2000(0x7d0, double:9.88E-321)
            r2.e = r0
            r0 = 1000(0x3e8, double:4.94E-321)
            r2.f = r0
            com.facebook.fresco.animation.a.c$1 r3 = new com.facebook.fresco.animation.a.c$1
            r3.<init>()
            r2.h = r3
            r2.g = r4
            r2.a = r5
            r2.b = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fresco.animation.a.c.<init>(com.facebook.fresco.animation.a.a, com.facebook.fresco.animation.a.c$a, com.facebook.common.time.b, java.util.concurrent.ScheduledExecutorService):void");
    }

    @Override // com.facebook.fresco.animation.a.b, com.facebook.fresco.animation.a.a
    public boolean a(Drawable drawable, Canvas canvas, int i) {
        this.d = this.a.now();
        boolean a2 = super.a(drawable, canvas, i);
        h();
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.a.now() - this.d > this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        if (!this.c) {
            this.c = true;
            this.b.schedule(this.h, this.f, TimeUnit.MILLISECONDS);
        }
    }
}
