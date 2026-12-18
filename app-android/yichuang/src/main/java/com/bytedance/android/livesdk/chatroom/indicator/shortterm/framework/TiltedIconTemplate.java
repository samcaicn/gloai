package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.c_;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedIconTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: IconTemplateImpls.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00132\b\b\u0001\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016R$\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u0013@WX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/TiltedIconTemplate;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/BaseIconTemplate;", "Lcom/bytedance/android/livesdkapi/sti/framework/ITiltedIconTemplate;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "contentRightMargin", "getContentRightMargin", "()I", "setContentRightMargin", "(I)V", "contentTopMargin", "getContentTopMargin", "setContentTopMargin", "Landroid/view/View;", "contentView", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "shakeAnimation", "Landroid/animation/Animator;", "clearAnimators", "", "getEntryAnimation", "originDelay", "", "inflateContentView", "resId", "shake", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TiltedIconTemplate extends BaseIconTemplate implements ITiltedIconTemplate {
    public static final a a = new a(null);
    private Animator b;
    private int c;
    private int d;
    private View e;

    /* compiled from: IconTemplateImpls.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/TiltedIconTemplate$shake$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<Animator, ab> {
        final /* synthetic */ ObjectAnimator b;
        final /* synthetic */ ObjectAnimator c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
            super(1);
            this.b = objectAnimator;
            this.c = objectAnimator2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            l.d(animator, "it");
            TiltedIconTemplate.this.b = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
        }
    }

    public /* synthetic */ TiltedIconTemplate(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: IconTemplateImpls.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/TiltedIconTemplate$Companion;", "", "()V", "CONTENT_VIEW_ROTATION", "", "SHAKE_ROTATION_DELTA", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TiltedIconTemplate(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.TiltedIconTemplate.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getContentTopMargin, reason: from getter */
    public int getC() {
        return this.c;
    }

    public void setContentTopMargin(int i) {
        View e = getE();
        if (e != null) {
            ae.e(e, i);
        }
        this.c = i;
    }

    /* renamed from: getContentRightMargin, reason: from getter */
    public int getD() {
        return this.d;
    }

    public void setContentRightMargin(int i) {
        View e = getE();
        if (e != null) {
            ae.f(e, i);
        }
        this.d = i;
    }

    /* renamed from: getContentView, reason: from getter */
    public View getE() {
        return this.e;
    }

    public void setContentView(View view) {
        if (!l.a(view, this.e)) {
            getC().removeView(view);
            if (view != null) {
                getC().addView(view);
                view.setRotation(30.0f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                    layoutParams = null;
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 53;
                    layoutParams2.topMargin = getC();
                    layoutParams2.rightMargin = getD();
                    layoutParams2.leftMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
            }
            Animator animator = this.b;
            if (animator != null) {
                animator.cancel();
            }
            this.b = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
            this.e = view;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.BaseIconTemplate
    public Animator getEntryAnimation(long originDelay) {
        Animator entryAnimation = super.getEntryAnimation(originDelay);
        View e = getE();
        if (e == null) {
            return entryAnimation;
        }
        e.setTranslationX(-35.0f);
        e.setTranslationY(60.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(originDelay + 200);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(e, "translationX", e.getTranslationX(), 2.0f, 0.0f), Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(e, "translationY", e.getTranslationY(), -3.0f, 0.0f), Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(entryAnimation, (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite"));
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite");
    }

    public View inflateContentView(int resId) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), resId, (ViewGroup) ZeusTransformUtils.preCheckCast(getC(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont… contentContainer, false)");
        return inflate;
    }

    public void shake() {
        Animator animator = this.b;
        if (animator != null) {
            if (animator != null) {
                animator.end();
            }
            this.b = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
        }
        View e = getE();
        if (e != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(e, "rotation", Arrays.copyOf(new float[]{30.0f, 45.0f, 15.0f, 45.0f, 15.0f, 45.0f, 15.0f, 30.0f}, 8)).setDuration(700L);
            ObjectAnimator clone = duration.clone();
            l.b(clone, "shakeFirst.clone()");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(clone, Animator.class, "com.byted.broadcast.lite")).after(1000L);
            c.b((Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new b(duration, clone), Function1.class, "com.byted.broadcast.lite"));
            animatorSet.start();
            this.b = (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
        }
    }

    public void clearAnimators() {
        Animator animator = this.b;
        if (animator != null) {
            if (animator.isRunning()) {
                animator.end();
            }
            this.b = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
        }
    }
}
