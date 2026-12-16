package com.facebook.fresco.animation.bitmap.b;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.b.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;

/* compiled from: DefaultBitmapFramePreparer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    private static final Class<?> a = c.class;
    private final f b;
    private final com.facebook.fresco.animation.bitmap.b c;
    private final Bitmap.Config d;
    private final ExecutorService e;
    private final SparseArray<Runnable> f;

    public c(f fVar, com.facebook.fresco.animation.bitmap.b bVar, Bitmap.Config config, ExecutorService executorService) {
        com.facebook.fresco.animation.bitmap.b bVar2 = (com.facebook.fresco.animation.bitmap.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.fresco.animation.bitmap.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = fVar;
        this.c = bVar2;
        this.d = config;
        this.e = executorService2;
        this.f = new SparseArray<>();
    }

    @Override // com.facebook.fresco.animation.bitmap.b.b
    public boolean a(com.facebook.fresco.animation.bitmap.a aVar, com.facebook.fresco.animation.a.a aVar2, int i) {
        com.facebook.fresco.animation.bitmap.a aVar3 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.a.a aVar4 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int a2 = a(aVar4, i);
        synchronized (this.f) {
            if (this.f.get(a2) != null) {
                com.facebook.common.d.a.a(a, "Already scheduled decode job for frame %d", Integer.valueOf(i));
                return true;
            }
            if (aVar3.c(i)) {
                com.facebook.common.d.a.a(a, "Frame %d is cached already.", Integer.valueOf(i));
                return true;
            }
            a aVar5 = new a(this, aVar4, aVar3, i, a2);
            this.f.put(a2, aVar5);
            this.e.execute(aVar5);
            return true;
        }
    }

    private static int a(com.facebook.fresco.animation.a.a aVar, int i) {
        return (((com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hashCode() * 31) + i;
    }

    /* compiled from: DefaultBitmapFramePreparer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements Runnable {
        final /* synthetic */ c a;
        private final com.facebook.fresco.animation.bitmap.a b;
        private final com.facebook.fresco.animation.a.a c;
        private final int d;
        private final int e;

        public a(c cVar, com.facebook.fresco.animation.a.a aVar, com.facebook.fresco.animation.bitmap.a aVar2, int i, int i2) {
            com.facebook.fresco.animation.a.a aVar3 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.fresco.animation.bitmap.a aVar4 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = cVar;
            this.c = aVar3;
            this.b = aVar4;
            this.d = i;
            this.e = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.b.c(this.d)) {
                    com.facebook.common.d.a.a((Class<?>) c.a, "Frame %d is cached already.", Integer.valueOf(this.d));
                    synchronized (this.a.f) {
                        this.a.f.remove(this.e);
                    }
                    return;
                }
                if (a(this.d, 1)) {
                    com.facebook.common.d.a.a((Class<?>) c.a, "Prepared frame frame %d.", Integer.valueOf(this.d));
                } else {
                    com.facebook.common.d.a.c((Class<?>) c.a, "Could not prepare frame %d.", Integer.valueOf(this.d));
                }
                synchronized (this.a.f) {
                    this.a.f.remove(this.e);
                }
            } catch (Throwable th) {
                synchronized (this.a.f) {
                    this.a.f.remove(this.e);
                    throw th;
                }
            }
        }

        private boolean a(int i, int i2) {
            com.facebook.common.g.a<Bitmap> a;
            int i3 = 2;
            try {
                if (i2 == 1) {
                    a = this.b.a(i, this.c.b(), this.c.c());
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    a = this.a.b.b(this.c.b(), this.c.c(), this.a.d);
                    i3 = -1;
                }
                boolean a2 = a(i, a, i2);
                com.facebook.common.g.a.c(a);
                return (a2 || i3 == -1) ? a2 : a(i, i3);
            } catch (RuntimeException e) {
                com.facebook.common.d.a.a((Class<?>) c.a, "Failed to create frame bitmap", (Throwable) e);
                return false;
            } finally {
                com.facebook.common.g.a.c(null);
            }
        }

        private boolean a(int i, com.facebook.common.g.a<Bitmap> aVar, int i2) {
            if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar) || !this.a.c.a(i, (Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
            com.facebook.common.d.a.a((Class<?>) c.a, "Frame %d ready.", Integer.valueOf(this.d));
            synchronized (this.a.f) {
                this.b.b(this.d, aVar, i2);
            }
            return true;
        }
    }
}
