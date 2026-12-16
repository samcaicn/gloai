package com.facebook.fresco.animation.bitmap.a;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.g.d;
import com.facebook.imagepipeline.g.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: FrescoFrameCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.facebook.fresco.animation.bitmap.a {
    private static final Class<?> a = a.class;
    private final com.facebook.imagepipeline.a.c.c b;
    private final boolean c;

    @Nullable
    private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> e;
    private int f = -1;
    private final SparseArray<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> d = new SparseArray<>();

    public a(com.facebook.imagepipeline.a.c.c cVar, boolean z) {
        this.b = cVar;
        this.c = z;
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> a(int i) {
        if (this.b.b(i)) {
            return a(this.b.a(i));
        }
        return a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.d.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> b(int i) {
        return a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) com.facebook.common.g.a.b(this.e));
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> a(int i, int i2, int i3) {
        if (!this.c) {
            return null;
        }
        return a(this.b.a());
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized boolean c(int i) {
        boolean z;
        if (!this.b.b(i)) {
            z = this.d.get(i) != null;
        }
        return z;
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized void a() {
        com.facebook.common.g.a.c(this.e);
        this.b.c(this.f);
        this.e = null;
        this.f = -1;
        for (int i = 0; i < this.d.size(); i++) {
            com.facebook.common.g.a aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.d.valueAt(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar != null) {
                com.facebook.common.g.a.c(aVar);
                this.b.c(this.d.keyAt(i));
            }
        }
        this.d.clear();
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized void a(int i, com.facebook.common.g.a<Bitmap> aVar, int i2) {
        h.a(aVar);
        d(i);
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar2 = null;
        try {
            aVar2 = b(aVar);
            if (aVar2 != null) {
                com.facebook.common.g.a.c(this.e);
                this.e = this.b.a(i, aVar2);
                this.f = i;
            }
        } finally {
            com.facebook.common.g.a.c(aVar2);
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized void b(int i, com.facebook.common.g.a<Bitmap> aVar, int i2) {
        h.a(aVar);
        try {
            com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b = b(aVar);
            if (b != null) {
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a2 = this.b.a(i, b);
                if (com.facebook.common.g.a.a((com.facebook.common.g.a<?>) a2)) {
                    com.facebook.common.g.a.c((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.d.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    a2 = b.clone();
                    com.facebook.common.g.a.c((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.d.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                this.d.put(i, a2);
                com.facebook.common.d.a.a(a, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i), this.d);
                com.facebook.common.g.a.c(b);
                return;
            }
            com.facebook.common.g.a.c(b);
        } catch (Throwable th) {
            com.facebook.common.g.a.c(null);
            throw th;
        }
    }

    private synchronized void d(int i) {
        com.facebook.common.g.a aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.d.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            this.d.delete(i);
            com.facebook.common.g.a.c(aVar);
            com.facebook.common.d.a.a(a, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), this.d);
        }
    }

    @Nullable
    static com.facebook.common.g.a<Bitmap> a(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        d dVar;
        try {
            if (com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar) && ZeusTransformUtils.instanceOf(aVar.a(), d.class) && (dVar = (d) ZeusTransformUtils.preCheckCast(aVar.a(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                return dVar.g();
            }
            return null;
        } finally {
            com.facebook.common.g.a.c(aVar);
        }
    }

    @Nullable
    private static com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b(com.facebook.common.g.a<Bitmap> aVar) {
        return com.facebook.common.g.a.a(new d(aVar, g.a, 0));
    }
}
