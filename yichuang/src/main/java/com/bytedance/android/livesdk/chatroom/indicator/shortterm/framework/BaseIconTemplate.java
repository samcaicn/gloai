package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.c_;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.ICommonTemplateFeature;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IconTemplateImpls.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R(\u0010!\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001cR\u0011\u0010$\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/BaseIconTemplate;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "Lcom/bytedance/android/livesdkapi/sti/framework/ICommonTemplateFeature;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contentContainer", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/SquircleIconContent;", "getContentContainer", "()Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/SquircleIconContent;", "value", "", "isBackgroundEnabled", "()Z", "setBackgroundEnabled", "(Z)V", "isMaskEnabled", "setMaskEnabled", "", "label", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "labelView", "Landroid/widget/TextView;", "getLabelView", "()Landroid/widget/TextView;", "superscript", "getSuperscript", "setSuperscript", "superscriptView", "getSuperscriptView", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "getEntryAnimation", "Landroid/animation/Animator;", "originDelay", "", "setTemplateAlpha", "", "alpha", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BaseIconTemplate extends FrameLayout implements ICommonTemplateFeature, IconTemplate {
    private final TextView a;
    private final TextView b;
    private final SquircleIconContent c;
    private String d;
    private String e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseIconTemplate(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.BaseIconTemplate.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getLabelView, reason: from getter */
    public final TextView getA() {
        return this.a;
    }

    /* renamed from: getSuperscriptView, reason: from getter */
    public final TextView getB() {
        return this.b;
    }

    /* renamed from: getContentContainer, reason: from getter */
    public final SquircleIconContent getC() {
        return this.c;
    }

    public boolean isMaskEnabled() {
        return this.c.getB();
    }

    public void setMaskEnabled(boolean z) {
        this.c.setMaskEnabled(z);
        this.c.invalidate();
    }

    public boolean isBackgroundEnabled() {
        return this.c.getC();
    }

    public void setBackgroundEnabled(boolean z) {
        this.c.setBackgroundEnabled(z);
        this.c.invalidate();
    }

    /* renamed from: getLabel, reason: from getter */
    public String getD() {
        return this.d;
    }

    public void setLabel(String str) {
        this.d = str;
        if (str == null) {
            this.a.setVisibility(8);
        } else {
            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            this.a.setVisibility(0);
        }
    }

    /* renamed from: getSuperscript, reason: from getter */
    public String getE() {
        return this.e;
    }

    public void setSuperscript(String str) {
        this.e = str;
        if (str == null) {
            this.b.setVisibility(8);
        } else {
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            this.b.setVisibility(0);
        }
    }

    public void setTemplateAlpha(float alpha) {
        this.c.setBackgroundAlpha(alpha);
        this.c.invalidate();
        this.a.setAlpha(alpha);
        this.b.setAlpha(alpha);
    }

    public Animator getEntryAnimation(long originDelay) {
        this.c.setScaleX(0.0f);
        this.c.setScaleY(0.0f);
        this.a.setAlpha(0.0f);
        this.b.setAlpha(0.0f);
        AnimatorSet a = c.a((View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite"), new float[]{1.0f});
        a.setDuration(250L);
        a.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.a, "alpha", 1.0f);
        ofFloat.setDuration(200L);
        ofFloat.setStartDelay(400L);
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f);
        ofFloat2.setDuration(200L);
        ofFloat2.setStartDelay(400L);
        ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(originDelay);
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite")).after((Animator) ZeusTransformUtils.preCheckCast(a, Animator.class, "com.byted.broadcast.lite"));
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }
}
