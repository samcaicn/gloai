package com.bytedance.lighten.loader;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ControllerListenerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
    private SmartImageView a;
    private com.bytedance.lighten.a.c.i b;
    private Uri c;
    private com.facebook.imagepipeline.g.a d;
    private boolean e = false;
    private boolean f = false;
    private com.bytedance.lighten.a.r g;

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
        a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public /* synthetic */ void onIntermediateImageSet(String str, @Nullable Object obj) {
        a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.lighten.a.r rVar) {
        this.g = rVar;
        this.a = (SmartImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = rVar.y();
        if (rVar.J() != null && !rVar.J().b()) {
            this.c = Uri.parse((String) ZeusTransformUtils.preCheckCast(rVar.J().a().get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            this.c = rVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.lighten.a.c.i iVar) {
        this.b = (com.bytedance.lighten.a.c.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.lighten.a.c.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onSubmit(String str, Object obj) {
        Log.d("Lighten:", "onSubmit: id=" + str);
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            iVar.a(this.c, this.a);
        }
    }

    public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
        com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(fVar2, com.facebook.imagepipeline.g.a.class)) {
            this.d = (com.facebook.imagepipeline.g.a) ZeusTransformUtils.preCheckCast(fVar2, com.facebook.imagepipeline.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Log.d("Lighten:", "onFinalImageSet: id=" + str);
        this.f = true;
        this.e = animatable2 != null;
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            if (fVar2 != null) {
                this.b.a(this.c, this.a, new com.bytedance.lighten.a.m(fVar2.a(), fVar2.b()), animatable2);
            } else {
                iVar.a(this.c, this.a, null, animatable2);
            }
        }
        if (this.d != null && this.g.B() && !TextUtils.isEmpty(this.a.getAnimPreviewFrameCacheKey()) && a.b().a(this.a.getAnimPreviewFrameCacheKey()) == null && ZeusTransformUtils.instanceOf(fVar2, com.facebook.imagepipeline.g.a.class)) {
            a.b().a(this.a.getAnimPreviewFrameCacheKey(), this.d);
        }
        if (this.e && this.g.b()) {
            this.a.b();
        }
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onFailure(String str, Throwable th) {
        Log.d("Lighten:", "onFailure: id=" + str + ", ex=" + th);
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            iVar.a(this.c, this.a, th);
        }
        this.e = false;
    }

    public void a(String str, @Nullable com.facebook.imagepipeline.g.f fVar) {
        com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onIntermediateImageSet(str, fVar2);
        Log.d("Lighten:", "onIntermediateImageSet: id=" + str);
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            if (fVar2 != null) {
                this.b.a(this.c, new com.bytedance.lighten.a.m(fVar2.a(), fVar2.b()));
            } else {
                iVar.a(this.c, (com.bytedance.lighten.a.m) null);
            }
        }
        this.e = false;
        this.f = false;
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onIntermediateImageFailed(String str, Throwable th) {
        super.onIntermediateImageFailed(str, th);
        Log.d("Lighten:", "onIntermediateImageFailed: id=" + str);
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            iVar.a(this.c, th);
        }
        this.e = false;
        this.f = false;
    }

    @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
    public void onRelease(String str) {
        super.onRelease(str);
        Log.d("Lighten:", "onRelease: id=" + str);
        com.bytedance.lighten.a.c.i iVar = this.b;
        if (iVar != null) {
            iVar.a(this.c);
        }
        this.e = false;
        this.f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.e;
    }
}
