package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.b.i;
import com.facebook.common.internal.k;
import com.facebook.imagepipeline.core.h;
import com.facebook.imagepipeline.core.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: PipelineDraweeControllerBuilderSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements k<e> {
    private final Context a;
    private final h b;
    private final g c;
    private final Set<com.facebook.drawee.b.e> d;

    public f(Context context, @Nullable b bVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), l.a(), bVar);
    }

    public f(Context context, l lVar, @Nullable b bVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lVar, null, bVar);
    }

    public f(Context context, l lVar, Set<com.facebook.drawee.b.e> set, @Nullable b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<com.facebook.drawee.b.e> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h j = lVar.j();
        this.b = j;
        if (bVar != null && bVar.b() != null) {
            this.c = bVar.b();
        } else {
            this.c = new g();
        }
        this.c.a(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.facebook.drawee.a.a.a(), lVar.b(context2), i.b(), j.a(), bVar != null ? bVar.a() : null, bVar != null ? bVar.c() : null, bVar != null ? bVar.d() : null);
        this.d = set2;
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get() {
        return new e(this.a, this.c, this.b, this.d);
    }
}
