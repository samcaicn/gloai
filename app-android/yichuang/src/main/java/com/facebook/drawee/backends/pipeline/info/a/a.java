package com.facebook.drawee.backends.pipeline.info.a;

import android.graphics.drawable.Animatable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.backends.pipeline.info.g;
import com.facebook.drawee.backends.pipeline.info.h;
import com.facebook.imagepipeline.g.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ImagePerfControllerListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.facebook.drawee.b.c<f> {
    private final com.facebook.common.time.b a;
    private final h b;
    private final g c;

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public /* synthetic */ void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable) {
        a(str, (f) ZeusTransformUtils.preCheckCast(obj, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public /* synthetic */ void onIntermediateImageSet(String str, @Nullable Object obj) {
        a(str, (f) ZeusTransformUtils.preCheckCast(obj, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public a(com.facebook.common.time.b bVar, h hVar, g gVar) {
        this.a = (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = hVar;
        this.c = gVar;
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onSubmit(String str, Object obj) {
        long now = this.a.now();
        this.b.a(now);
        this.b.a(str);
        this.b.a(obj);
        this.c.a(this.b, 0);
        a(now);
    }

    public void a(String str, @Nullable f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b.b(this.a.now());
        this.b.a(str);
        this.b.a(fVar2);
        this.c.a(this.b, 2);
    }

    public void a(String str, @Nullable f fVar, @Nullable Animatable animatable) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long now = this.a.now();
        this.b.c(now);
        this.b.g(now);
        this.b.a(str);
        this.b.a(fVar2);
        this.c.a(this.b, 3);
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onFailure(String str, Throwable th) {
        long now = this.a.now();
        this.b.d(now);
        this.b.a(str);
        this.c.a(this.b, 5);
        b(now);
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onRelease(String str) {
        super.onRelease(str);
        long now = this.a.now();
        int b = this.b.b();
        if (b != 3 && b != 5) {
            this.b.e(now);
            this.b.a(str);
            this.c.a(this.b, 4);
        }
        b(now);
    }

    public void a(long j) {
        this.b.b(true);
        this.b.h(j);
        this.c.b(this.b, 1);
    }

    private void b(long j) {
        this.b.b(false);
        this.b.i(j);
        this.c.b(this.b, 2);
    }
}
