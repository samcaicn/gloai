package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.core.utils.z;
import com.facebook.drawee.b.e;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class WebcastImage extends LynxUI<ImageView> {
    private boolean a;
    private int b;
    private String c;
    private Animatable d;

    static /* synthetic */ Animatable a(WebcastImage webcastImage, Animatable animatable) {
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
        webcastImage.d = animatable2;
        return animatable2;
    }

    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public WebcastImage(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"));
        this.a = false;
        this.b = 300;
        this.c = "";
    }

    public ImageView a(Context context) {
        return new ImageView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @LynxProp(name = "src")
    public void setSrc(String str) {
        this.c = str;
        if (getView() != null) {
            if (TextUtils.isEmpty(this.c)) {
                ((ImageView) ZeusTransformUtils.preCheckCast(getView(), ImageView.class, "com.byted.broadcast.lite")).setVisibility(8);
            } else {
                ((ImageView) ZeusTransformUtils.preCheckCast(getView(), ImageView.class, "com.byted.broadcast.lite")).setVisibility(0);
            }
        }
        a();
    }

    @LynxProp(name = "auto-play")
    public void setAutoPlay(boolean z) {
        this.a = z;
        a();
    }

    @LynxProp(name = "fade-duration")
    public void setFadeDuration(int i) {
        this.b = i;
        a();
    }

    @LynxUIMethod
    public void startAnim() {
        Animatable animatable = this.d;
        if (animatable == null || animatable.isRunning()) {
            return;
        }
        this.d.start();
    }

    @LynxUIMethod
    public void stopAnim() {
        Animatable animatable = this.d;
        if (animatable == null || !animatable.isRunning()) {
            return;
        }
        this.d.stop();
    }

    private void a() {
        if (TextUtils.isEmpty(this.c) || getView() == null || !z.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ImageView) ZeusTransformUtils.preCheckCast(getView(), ImageView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        Animatable animatable = this.d;
        if (animatable != null && animatable.isRunning()) {
            this.d.stop();
        }
        this.d = null;
        com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ImageView) ZeusTransformUtils.preCheckCast(getView(), ImageView.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(this.c).a(ImageView.ScaleType.CENTER_CROP).a(this.a).d(this.b).a(new e() { // from class: com.bytedance.android.live.lynx.ui.WebcastImage.1
            public void onFailure(String str, Throwable th) {
            }

            public void onIntermediateImageFailed(String str, Throwable th) {
            }

            public void onIntermediateImageSet(String str, @Nullable Object obj) {
            }

            public void onRelease(String str) {
            }

            public void onSubmit(String str, Object obj) {
            }

            public void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable2) {
                WebcastImage.a(WebcastImage.this, (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable2, Animatable.class, "com.byted.broadcast.lite"));
            }
        }).a((ImageView) ZeusTransformUtils.preCheckCast(getView(), ImageView.class, "com.byted.broadcast.lite"));
    }
}
