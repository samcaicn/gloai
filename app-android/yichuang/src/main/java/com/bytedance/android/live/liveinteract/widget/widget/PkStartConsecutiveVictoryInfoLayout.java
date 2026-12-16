package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: PkStartConsecutiveVictoryInfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\f¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkStartConsecutiveVictoryInfoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "startCountRollAnimation", "consecutiveCount", "", "isAnchor", "", "startOutAnimation", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkStartConsecutiveVictoryInfoLayout extends ConstraintLayout {
    public static final a a = new a(null);
    private HashMap b;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PkStartConsecutiveVictoryInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkStartConsecutiveVictoryInfoLayout$Companion;", "", "()V", "COUNT_ROLL_ANIMATION_DURATION", "", "OUT_ANIMATION_DURATION", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkStartConsecutiveVictoryInfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.<init>(r3, r4)
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkStartConsecutiveVictoryInfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_start_consecutive_victory_info, "layout", "ttlive_view_pk_start_consecutive_victory_info"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    public final void a(long j, boolean z) {
        if (PkStarActivityInfoLayout.a.a()) {
            return;
        }
        if (z) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info1, "id", "tv_consecutive_win_info1")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_consecutive_win_info1");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_anchor_start, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_anchor_start")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info1, "id", "tv_consecutive_win_info1")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tv_consecutive_win_info1");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_audience_start, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_audience_start")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info2, "id", "tv_consecutive_win_info2")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "tv_consecutive_win_info2");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_end, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_end")), CharSequence.class, "com.byted.broadcast.lite"));
        if (j < 90) {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "scroll_text");
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_number_list, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_number_list"), new Object[]{String.valueOf(j + 6), String.valueOf(j + 5), String.valueOf(j + 4), String.valueOf(j + 3), String.valueOf(j + 2), String.valueOf(j + 1)}), CharSequence.class, "com.byted.broadcast.lite"));
        } else if (j >= 99) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "scroll_text");
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_number_list, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_number_list"), new Object[]{"95", "96", "97", "98", "99", "99+"}), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "scroll_text");
            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_start_to_get_n_consecutive_win_number_list, "string", "ttlive_interact_pk_start_to_get_n_consecutive_win_number_list"), new Object[]{String.valueOf(j - 4), String.valueOf(j - 3), String.valueOf(j - 2), String.valueOf(j - 1), String.valueOf(j), String.valueOf(j + 1)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info, "id", "tv_consecutive_win_info")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "tv_consecutive_win_info");
        linearLayout.setVisibility(0);
        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info, "id", "tv_consecutive_win_info")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout2, "tv_consecutive_win_info");
        linearLayout2.setAlpha(1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 5.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ValueAnimator.ofFloat(0.0f, 5.0f)");
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofFloat.setDuration(1200L);
        if (Build.VERSION.SDK_INT >= 21) {
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.14f, 0.44f, 0.49f, 0.89f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        ofFloat.start();
    }

    /* compiled from: PkStartConsecutiveVictoryInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
            ((TextView) ZeusTransformUtils.preCheckCast(PkStartConsecutiveVictoryInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.liveinteract.widget.widget.PkStartConsecutiveVictoryInfoLayout.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkStartConsecutiveVictoryInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite");
                    ValueAnimator valueAnimator2 = valueAnimator;
                    kotlin.jvm.internal.l.b(valueAnimator2, "it");
                    Object animatedValue = valueAnimator2.getAnimatedValue();
                    if (animatedValue == null) {
                        throw new u("null cannot be cast to non-null type kotlin.Float");
                    }
                    float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    kotlin.jvm.internal.l.b((TextView) ZeusTransformUtils.preCheckCast(PkStartConsecutiveVictoryInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.scroll_text, "id", "scroll_text")), TextView.class, "com.byted.broadcast.lite"), "scroll_text");
                    textView.scrollTo(0, (int) (floatValue * r2.getLineHeight()));
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info, "id", "tv_consecutive_win_info")), LinearLayout.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(t…in_info, \"alpha\", 1f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        animator.setDuration(400L);
        animator.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animator.start();
    }

    /* compiled from: PkStartConsecutiveVictoryInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/PkStartConsecutiveVictoryInfoLayout$startOutAnimation$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(PkStartConsecutiveVictoryInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.tv_consecutive_win_info, "id", "tv_consecutive_win_info")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "tv_consecutive_win_info");
            linearLayout.setVisibility(8);
        }
    }
}
