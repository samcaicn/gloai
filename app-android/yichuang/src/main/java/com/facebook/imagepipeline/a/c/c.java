package com.facebook.imagepipeline.a.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.facebook.common.internal.g;
import com.facebook.common.internal.i;
import com.facebook.imagepipeline.c.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import javax.annotation.Nullable;

/* compiled from: AnimatedFrameCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private final com.facebook.cache.a.d a;
    private final h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> b;
    private final LinkedHashSet<com.facebook.cache.a.d> d = new LinkedHashSet<>();
    private final h.c<com.facebook.cache.a.d> c = new h.c<com.facebook.cache.a.d>() { // from class: com.facebook.imagepipeline.a.c.c.1
        @Override // com.facebook.imagepipeline.c.h.c
        public /* synthetic */ void a(com.facebook.cache.a.d dVar, boolean z) {
            a2((com.facebook.cache.a.d) ZeusTransformUtils.preCheckCast(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(com.facebook.cache.a.d dVar, boolean z) {
            c.this.a((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedFrameCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements com.facebook.cache.a.d {
        private final com.facebook.cache.a.d a;
        private final int b;

        @Override // com.facebook.cache.a.d
        public String a() {
            return null;
        }

        public a(com.facebook.cache.a.d dVar, int i) {
            this.a = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = i;
        }

        public String toString() {
            return g.a(this).a("imageCacheKey", this.a).a("frameIndex", this.b).toString();
        }

        @Override // com.facebook.cache.a.d
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.b == aVar.b && this.a.equals(aVar.a);
        }

        @Override // com.facebook.cache.a.d
        public int hashCode() {
            return (this.a.hashCode() * BytePatchException.ErrorCode.copyError) + this.b;
        }
    }

    public c(com.facebook.cache.a.d dVar, h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> hVar) {
        this.a = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = hVar;
    }

    public synchronized void a(com.facebook.cache.a.d dVar, boolean z) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            this.d.add(dVar2);
        } else {
            this.d.remove(dVar2);
        }
    }

    @Nullable
    public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a(int i, com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return this.b.a(d(i), aVar, this.c);
    }

    @Nullable
    public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a(int i) {
        return this.b.a((h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) d(i));
    }

    public boolean b(int i) {
        return this.b.c((h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) d(i));
    }

    @Nullable
    public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a() {
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b;
        do {
            com.facebook.cache.a.d b2 = b();
            if (b2 == null) {
                return null;
            }
            b = this.b.b((h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) b2);
        } while (b == null);
        return b;
    }

    @Nullable
    private synchronized com.facebook.cache.a.d b() {
        com.facebook.cache.a.d dVar;
        dVar = null;
        Iterator<com.facebook.cache.a.d> it = this.d.iterator();
        if (it.hasNext()) {
            dVar = (com.facebook.cache.a.d) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            it.remove();
        }
        return dVar;
    }

    private a d(int i) {
        return new a(this.a, i);
    }

    public void c(final int i) {
        if (i == -1) {
            return;
        }
        this.b.b(new i<com.facebook.cache.a.d>() { // from class: com.facebook.imagepipeline.a.c.c.2
            @Override // com.facebook.common.internal.i
            public /* synthetic */ boolean apply(com.facebook.cache.a.d dVar) {
                return a((com.facebook.cache.a.d) ZeusTransformUtils.preCheckCast(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public boolean a(com.facebook.cache.a.d dVar) {
                return new a(c.this.a, i).equals((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
    }
}
