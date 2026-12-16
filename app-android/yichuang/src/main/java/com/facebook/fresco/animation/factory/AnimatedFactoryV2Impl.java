package com.facebook.fresco.animation.factory;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.d;
import com.facebook.common.internal.k;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.imagepipeline.a.c.b;
import com.facebook.imagepipeline.b.f;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.core.e;
import com.facebook.imagepipeline.g.c;
import com.facebook.imagepipeline.g.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AnimatedFactoryV2Impl implements com.facebook.imagepipeline.a.b.a {
    private static int h = 1;
    private final f a;
    private final e b;
    private final h<d, c> c;

    @Nullable
    private com.facebook.imagepipeline.a.b.d d;

    @Nullable
    private b e;

    @Nullable
    private com.facebook.imagepipeline.a.d.a f;

    @Nullable
    private com.facebook.imagepipeline.f.a g;

    public AnimatedFactoryV2Impl(f fVar, e eVar, h<d, c> hVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = fVar;
        this.b = eVar2;
        this.c = hVar;
    }

    @Override // com.facebook.imagepipeline.a.b.a
    @Nullable
    public com.facebook.imagepipeline.f.a a(Context context) {
        if (this.g == null) {
            this.g = b();
        }
        return this.g;
    }

    @Override // com.facebook.imagepipeline.a.b.a
    public com.facebook.imagepipeline.e.c a(final Bitmap.Config config) {
        return new com.facebook.imagepipeline.e.c() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.1
            @Override // com.facebook.imagepipeline.e.c
            public c a(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
                return AnimatedFactoryV2Impl.this.d().a(eVar, bVar, config);
            }
        };
    }

    @Override // com.facebook.imagepipeline.a.b.a
    public com.facebook.imagepipeline.e.c b(final Bitmap.Config config) {
        return new com.facebook.imagepipeline.e.c() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.2
            @Override // com.facebook.imagepipeline.e.c
            public c a(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
                return AnimatedFactoryV2Impl.this.d().b(eVar, bVar, config);
            }
        };
    }

    @Override // com.facebook.imagepipeline.a.b.a
    @Nullable
    public com.facebook.imagepipeline.e.c c(final Bitmap.Config config) {
        return new com.facebook.imagepipeline.e.c() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.3
            @Override // com.facebook.imagepipeline.e.c
            public c a(com.facebook.imagepipeline.g.e eVar, int i, i iVar, com.facebook.imagepipeline.common.b bVar) {
                return AnimatedFactoryV2Impl.this.d().c(eVar, bVar, config);
            }
        };
    }

    private a b() {
        k<Integer> kVar = new k<Integer>() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.4
            @Override // com.facebook.common.internal.k
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AnimatedFactoryV2Impl.h);
            }
        };
        return new a(e(), com.facebook.common.b.i.b(), new com.facebook.common.b.c(this.b.c()), RealtimeSinceBootClock.get(), this.a, this.c, kVar, new k<Integer>() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.5
            @Override // com.facebook.common.internal.k
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return 3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.imagepipeline.a.d.a c() {
        if (this.f == null) {
            this.f = new com.facebook.imagepipeline.a.d.a();
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.imagepipeline.a.b.d d() {
        if (this.d == null) {
            this.d = f();
        }
        return this.d;
    }

    private b e() {
        if (this.e == null) {
            this.e = new b() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.6
                @Override // com.facebook.imagepipeline.a.c.b
                public com.facebook.imagepipeline.a.a.a a(com.facebook.imagepipeline.a.a.e eVar, Rect rect) {
                    return new com.facebook.imagepipeline.a.c.a(AnimatedFactoryV2Impl.this.c(), eVar, rect);
                }
            };
        }
        return this.e;
    }

    private com.facebook.imagepipeline.a.b.d f() {
        return new com.facebook.imagepipeline.a.b.e(new b() { // from class: com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl.7
            @Override // com.facebook.imagepipeline.a.c.b
            public com.facebook.imagepipeline.a.a.a a(com.facebook.imagepipeline.a.a.e eVar, Rect rect) {
                return new com.facebook.imagepipeline.a.c.a(AnimatedFactoryV2Impl.this.c(), eVar, rect);
            }
        }, this.a);
    }
}
