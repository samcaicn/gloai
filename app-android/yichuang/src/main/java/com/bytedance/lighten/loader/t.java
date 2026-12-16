package com.bytedance.lighten.loader;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.disk.b;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.fresco.animation.frame.FrameSchedulerFactory;
import com.facebook.imagepipeline.core.i;
import com.facebook.imagepipeline.memory.ad;
import com.facebook.imagepipeline.memory.ae;
import com.optimize.statistics.FrescoMonitor;
import com.optimize.statistics.FrescoTraceListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import javax.annotation.Nullable;

/* compiled from: ImagePipelineConfigFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class t {
    static /* synthetic */ int[] a(com.facebook.fresco.animation.a.a aVar, int[] iArr, com.bytedance.lighten.a.c.d dVar) {
        return b((com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iArr, (com.bytedance.lighten.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.lighten.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.facebook.imagepipeline.core.i a(com.bytedance.lighten.a.q qVar) {
        if (com.facebook.drawee.backends.pipeline.c.d()) {
            Log.e("Lighten:", "Fresco has been initialized, lighten will override the fresco config!!!");
        }
        b(qVar);
        i.a a = com.facebook.imagepipeline.core.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(c(qVar)).b(d(qVar)).a(qVar.f()).a(true);
        a(qVar, a);
        b(qVar, a);
        c(qVar, a);
        d(qVar, a);
        f(qVar);
        return a.b();
    }

    private static void a(com.bytedance.lighten.a.q qVar, i.a aVar) {
        if (qVar.p()) {
            aVar.a(q.a());
            aVar.a(new ae(ad.l().a(q.a()).a()));
        }
    }

    private static void b(com.bytedance.lighten.a.q qVar) {
        if (qVar.g() >= 0) {
            com.facebook.imagepipeline.a.b.b.a(qVar.g());
        }
    }

    private static void b(com.bytedance.lighten.a.q qVar, i.a aVar) {
        if (qVar.a() != null) {
            aVar.a(new o(qVar.a()));
        }
    }

    private static void c(com.bytedance.lighten.a.q qVar, i.a aVar) {
        aVar.a(new b((ActivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("activity"), ActivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (int) qVar.h()));
        aVar.b(new h((int) qVar.i()));
    }

    private static void d(com.bytedance.lighten.a.q qVar, i.a aVar) {
        if (qVar.k()) {
            HashSet hashSet = new HashSet();
            r.a(new FrescoTraceListener());
            hashSet.add(r.a());
            aVar.a(hashSet);
            e(qVar);
        }
    }

    private static com.facebook.cache.disk.b c(com.bytedance.lighten.a.q qVar) {
        b.a a = com.facebook.cache.disk.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(qVar.b()).a("fresco_cache");
        if (qVar.c() > 0) {
            a.a(qVar.c());
        }
        a.a(com.facebook.common.a.c.a());
        return a.a();
    }

    private static com.facebook.cache.disk.b d(com.bytedance.lighten.a.q qVar) {
        b.a a = com.facebook.cache.disk.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(qVar.b()).a("fresco_small_cache");
        if (qVar.j() > 0) {
            a.a(qVar.j());
        }
        a.a(com.facebook.common.a.c.a());
        return a.a();
    }

    private static void e(com.bytedance.lighten.a.q qVar) {
        FrescoMonitor.setContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        FrescoMonitor.setImageTraceListener(new u(qVar.m()));
        FrescoMonitor.setReportHitCacheEnabled(false);
        FrescoMonitor.setReportImageMonitorDataEnabled(true);
        FrescoMonitor.setEnableMonitorLog(qVar.l());
    }

    private static void f(final com.bytedance.lighten.a.q qVar) {
        com.facebook.fresco.animation.b.a.a(new FrameSchedulerFactory() { // from class: com.bytedance.lighten.loader.t.1
            @Override // com.facebook.fresco.animation.frame.FrameSchedulerFactory
            public com.facebook.fresco.animation.frame.c build(com.facebook.fresco.animation.a.a aVar, Object obj) {
                com.bytedance.lighten.a.a aVar2;
                BitmapAnimationBackend bitmapAnimationBackend;
                com.facebook.fresco.animation.a.a aVar3 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!ZeusTransformUtils.instanceOf(obj, HashMap.class) || com.bytedance.lighten.a.q.this.o() == null || com.bytedance.lighten.a.q.this.o().isEmpty()) {
                    return null;
                }
                Object obj2 = ((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("frame_scheduler_id");
                if (!ZeusTransformUtils.instanceOf(obj2, Integer.class)) {
                    return null;
                }
                Object obj3 = ((HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("frame_scheduler_listener");
                Iterator<com.bytedance.lighten.a.a> it = com.bytedance.lighten.a.q.this.o().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar2 = null;
                        break;
                    }
                    aVar2 = (com.bytedance.lighten.a.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.lighten.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (((Integer) ZeusTransformUtils.preCheckCast(obj2, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() == aVar2.a()) {
                        break;
                    }
                }
                if (aVar2 == null || (bitmapAnimationBackend = (BitmapAnimationBackend) ZeusTransformUtils.preCheckCast(((com.facebook.fresco.animation.a.b) ZeusTransformUtils.preCheckCast(aVar3, com.facebook.fresco.animation.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f(), BitmapAnimationBackend.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return null;
                }
                int[] a = t.a(aVar3, aVar2.b(), ZeusTransformUtils.instanceOf(obj3, com.bytedance.lighten.a.c.d.class) ? (com.bytedance.lighten.a.c.d) ZeusTransformUtils.preCheckCast(obj3, com.bytedance.lighten.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
                f fVar = new f(aVar3, a);
                bitmapAnimationBackend.a(new e(a, fVar));
                return fVar;
            }
        });
    }

    private static int[] b(com.facebook.fresco.animation.a.a aVar, int[] iArr, @Nullable com.bytedance.lighten.a.c.d dVar) {
        boolean z;
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.lighten.a.c.d dVar2 = (com.bytedance.lighten.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.lighten.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int e = aVar2.e();
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        int i = -1;
        for (int i2 : iArr) {
            if (i2 >= e || i2 <= -1 || i2 == i) {
                z2 = true;
            } else {
                arrayList.add(Integer.valueOf(i2));
                i = i2;
            }
        }
        if (!z2) {
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                }
                if (iArr[i3] == e - 1) {
                    z = true;
                    break;
                }
                i3++;
            }
            z2 = !z;
        }
        if (z2 && dVar2 != null) {
            dVar2.a(e, iArr);
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((Integer) ZeusTransformUtils.preCheckCast(arrayList.get(i4), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        return iArr2;
    }
}
