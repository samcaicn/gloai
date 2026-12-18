package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import javax.annotation.Nullable;
import com.facebook.drawee.b.b;
import com.facebook.imagepipeline.k.b;

/* compiled from: PipelineDraweeControllerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends com.facebook.drawee.b.b<e, com.facebook.imagepipeline.k.b, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.imagepipeline.g.f> {
    private final h a;
    private final g b;

    @Nullable
    private com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> c;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.b d;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.f e;

    @Override // com.facebook.drawee.b.b
    public /* synthetic */ com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(com.facebook.drawee.g.a aVar, String str, com.facebook.imagepipeline.k.b bVar, Object obj, b.a aVar2) {
        return a2((com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (com.facebook.imagepipeline.k.b) ZeusTransformUtils.preCheckCast(bVar, com.facebook.imagepipeline.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj, aVar2);
    }

    public e(Context context, g gVar, h hVar, Set<com.facebook.drawee.b.e> set) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = hVar;
        this.b = gVar;
        a(gVar.b());
    }

    @Override // com.facebook.drawee.g.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e b(@Nullable Uri uri) {
        return uri == null ? (e) ZeusTransformUtils.preCheckCast(super.b((e) null), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (e) ZeusTransformUtils.preCheckCast(super.b((e) com.facebook.imagepipeline.k.c.a(uri).a(RotationOptions.c()).s()), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public e a(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return (e) ZeusTransformUtils.preCheckCast(super.b((e) com.facebook.imagepipeline.k.b.a(str)), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return b(Uri.parse(str));
    }

    @Override // com.facebook.drawee.b.b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public d b() {
        d a;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            com.facebook.drawee.g.a i = i();
            String m = m();
            if (ZeusTransformUtils.instanceOf(i, d.class)) {
                a = (d) ZeusTransformUtils.preCheckCast(i, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                a = this.b.a();
            }
            a.a(a(a, m), m, p(), d(), this.c, this.d, (com.facebook.imagepipeline.k.b) ZeusTransformUtils.preCheckCast(e(), com.facebook.imagepipeline.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a.a(this.e);
            return a;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private com.facebook.cache.a.d p() {
        com.facebook.imagepipeline.k.b bVar = (com.facebook.imagepipeline.k.b) ZeusTransformUtils.preCheckCast(e(), com.facebook.imagepipeline.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f b = this.a.b();
        if (b == null || bVar == null) {
            return null;
        }
        if (bVar.u() != null) {
            return b.b(bVar, d());
        }
        return b.a(bVar, d());
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a2(com.facebook.drawee.g.a aVar, String str, com.facebook.imagepipeline.k.b bVar, Object obj, b.a aVar2) {
        return this.a.a(bVar, obj, a(aVar2), a((com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    @Nullable
    public com.facebook.imagepipeline.h.c a(com.facebook.drawee.g.a aVar) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(aVar2, d.class)) {
            return ((d) ZeusTransformUtils.preCheckCast(aVar2, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PipelineDraweeControllerBuilder.java */
    /* renamed from: com.facebook.drawee.backends.pipeline.e$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.a.values().length];
            a = iArr;
            try {
                iArr[b.a.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.a.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.a.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static b.EnumC0128b a(b.a aVar) {
        int i = AnonymousClass1.a[aVar.ordinal()];
        if (i == 1) {
            return b.EnumC0128b.FULL_FETCH;
        }
        if (i == 2) {
            return b.EnumC0128b.DISK_CACHE;
        }
        if (i == 3) {
            return b.EnumC0128b.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + aVar + "is not supported. ");
    }
}
