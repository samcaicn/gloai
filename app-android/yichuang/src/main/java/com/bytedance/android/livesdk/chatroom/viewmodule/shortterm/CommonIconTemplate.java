package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.c_;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CommonIconTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconTemplate;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "shakeAnimation", "Landroid/animation/Animator;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "getEntryAnimation", "originDelay", "", "shake", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonIconTemplate extends FrameLayout implements IconTemplate {
    private Animator a;

    /* compiled from: CommonIconTemplate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconTemplate$shake$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function1<Animator, ab> {
        final /* synthetic */ ObjectAnimator b;
        final /* synthetic */ ObjectAnimator c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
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
            CommonIconTemplate.this.a = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
        }
    }

    public /* synthetic */ CommonIconTemplate(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommonIconTemplate(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconTemplate.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    public Animator getEntryAnimation(long originDelay) {
        getView().setScaleX(0.0f);
        getView().setScaleY(0.0f);
        AnimatorSet a2 = c.a(getView(), new float[]{1.0f});
        a2.setDuration(250L);
        a2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(originDelay);
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(a2, Animator.class, "com.byted.broadcast.lite"));
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }

    public final void a() {
        Animator animator = this.a;
        if (animator != null) {
            if (animator != null) {
                animator.end();
            }
            this.a = (Animator) ZeusTransformUtils.preCheckCast((Object) null, Animator.class, "com.byted.broadcast.lite");
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat((CommonIconTemplate) ZeusTransformUtils.preCheckCast(this, CommonIconTemplate.class, "com.byted.broadcast.lite"), "rotation", Arrays.copyOf(new float[]{0.0f, 15.0f, -15.0f, 15.0f, -15.0f, 15.0f, -15.0f, 0.0f}, 8)).setDuration(700L);
        ObjectAnimator clone = duration.clone();
        l.b(clone, "shakeFirst.clone()");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(clone, Animator.class, "com.byted.broadcast.lite")).after(1000L);
        c.b((Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new a(duration, clone), Function1.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        this.a = (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }
}
