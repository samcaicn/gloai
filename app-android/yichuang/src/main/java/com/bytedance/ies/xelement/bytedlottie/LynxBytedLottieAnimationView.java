package com.bytedance.ies.xelement.bytedlottie;

import android.content.Context;
import android.graphics.Canvas;
import android.util.Log;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LynxBytedLottieAnimationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\u0012\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/LynxBytedLottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "destroyed", "", "getDestroyed", "()Z", "setDestroyed", "(Z)V", "ignoreAttachStatus", "getIgnoreAttachStatus", "setIgnoreAttachStatus", "mAutoPlay", "getMAutoPlay", "setMAutoPlay", "mWasAnimatingWhenDetached", "srcUrl", "", "getSrcUrl", "()Ljava/lang/String;", "setSrcUrl", "(Ljava/lang/String;)V", "hasOverlappingRendering", "onAttachedToWindow", "", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.bytedlottie.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxBytedLottieAnimationView extends LottieAnimationView {
    private boolean a;
    private boolean b;
    private String c;
    private boolean d;
    private boolean e;

    public boolean hasOverlappingRendering() {
        return false;
    }

    public LynxBytedLottieAnimationView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: getMAutoPlay, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    public final void setMAutoPlay(boolean z) {
        this.a = z;
    }

    /* renamed from: getDestroyed, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final void setDestroyed(boolean z) {
        this.b = z;
    }

    /* renamed from: getSrcUrl, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void setSrcUrl(String str) {
        this.c = str;
    }

    /* renamed from: getIgnoreAttachStatus, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final void setIgnoreAttachStatus(boolean z) {
        this.d = z;
    }

    public void onAttachedToWindow() {
        Log.d("byted-lottie", "onAttachedToWindow");
        if (this.d) {
            return;
        }
        super.onAttachedToWindow();
        if (this.a && this.e && !isAnimating()) {
            playAnimation();
        }
    }

    public void onDetachedFromWindow() {
        Log.d("byted-lottie", "onDetachedFromWindow");
        if (this.d) {
            return;
        }
        if (isAnimating()) {
            this.e = true;
        }
        super.onDetachedFromWindow();
        cancelAnimation();
    }

    public void onDraw(Canvas canvas) {
        if (this.b) {
            LLog.b("byted-lottie", "draw lottie-view after destroyed with src " + this.c);
            return;
        }
        super.onDraw(canvas);
    }
}
