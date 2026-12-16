package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMultipleMatchesUserInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: PkOperationalPlayBo3InfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\f¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkOperationalPlayBo3InfoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "setOperationalPlayBo3Info", "leftInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleMultipleMatchesUserInfo;", "rightInfo", "startInAnimation", "isOver", "", "startOutAnimation", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkOperationalPlayBo3InfoLayout extends ConstraintLayout {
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

    /* compiled from: PkOperationalPlayBo3InfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkOperationalPlayBo3InfoLayout$Companion;", "", "()V", "INFO_IN_ANIMATION_DURATION", "", "INFO_OUT_ANIMATION_DURATION", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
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
    public PkOperationalPlayBo3InfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkOperationalPlayBo3InfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_operational_play_bo3_info, "layout", "ttlive_view_pk_operational_play_bo3_info"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    public final void a(BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo, BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo2) {
        if (battleMultipleMatchesUserInfo != null && battleMultipleMatchesUserInfo.winCount == 0) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_left, "id", "iv_left")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_operational_play_bo3_left_win0, "drawable", "ttlive_ic_pk_operational_play_bo3_left_win0"));
        } else if (battleMultipleMatchesUserInfo != null && battleMultipleMatchesUserInfo.winCount == 1) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_left, "id", "iv_left")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_operational_play_bo3_left_win1, "drawable", "ttlive_ic_pk_operational_play_bo3_left_win1"));
        }
        if (battleMultipleMatchesUserInfo2 != null && battleMultipleMatchesUserInfo2.winCount == 0) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_right, "id", "iv_right")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_operational_play_bo3_right_win0, "drawable", "ttlive_ic_pk_operational_play_bo3_right_win0"));
        } else {
            if (battleMultipleMatchesUserInfo2 == null || battleMultipleMatchesUserInfo2.winCount != 1) {
                return;
            }
            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_right, "id", "iv_right")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_operational_play_bo3_right_win1, "drawable", "ttlive_ic_pk_operational_play_bo3_right_win1"));
        }
    }

    public final void a(boolean z) {
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_left, "id", "iv_left")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "iv_left");
        hSImageView.setAlpha(1.0f);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_right, "id", "iv_right")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView2, "iv_right");
        hSImageView2.setAlpha(1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        float b = (an.b() / 2) - an.a(z ? 86.0f : 136.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_left, "id", "iv_left")), HSImageView.class, "com.byted.broadcast.lite"), "translationX", -80.0f, b);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(i…tionX\", -80f, animOffset)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_right, "id", "iv_right")), HSImageView.class, "com.byted.broadcast.lite"), "translationX", 80.0f, -b);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(i…tionX\", 80f, -animOffset)");
        animatorSet.playTogether(animator, (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(200L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.24f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet.start();
    }

    public final void a() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_left, "id", "iv_left")), HSImageView.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(iv_left, \"alpha\", 1f, 0f)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_right, "id", "iv_right")), HSImageView.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(iv_right, \"alpha\", 1f, 0f)");
        animatorSet.playTogether(animator, (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }
}
