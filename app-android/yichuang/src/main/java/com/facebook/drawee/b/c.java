package com.facebook.drawee.b;

import android.graphics.drawable.Animatable;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: BaseControllerListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c<INFO> implements e<INFO> {
    private static final e<Object> NO_OP_LISTENER = new c();

    public void onControllerStart(com.facebook.imagepipeline.k.b bVar, long j) {
    }

    @Override // com.facebook.drawee.b.e
    public void onFailure(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.b.e
    public void onFinalImageSet(String str, @Nullable INFO info, @Nullable Animatable animatable) {
    }

    public void onFinalImageSet(String str, INFO info, Animatable animatable, com.facebook.imagepipeline.k.b bVar, Map map) {
    }

    @Override // com.facebook.drawee.b.e
    public void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.b.e
    public void onIntermediateImageSet(String str, @Nullable INFO info) {
    }

    @Override // com.facebook.drawee.b.e
    public void onRelease(String str) {
    }

    @Override // com.facebook.drawee.b.e
    public void onSubmit(String str, Object obj) {
    }

    public static <INFO> e<INFO> getNoOpListener() {
        return (e<INFO>) NO_OP_LISTENER;
    }
}
