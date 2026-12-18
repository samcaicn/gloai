package com.bytedance.android.livesdk.coin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ej;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RapidLiveTaskWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u0003:\u00016B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J$\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"`#H\u0002J\u0012\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u0019H\u0002J\u001f\u0010(\u001a\u00020\u00192\u0010\u0010)\u001a\f\u0012\u0006\b\u0001\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\u001f\u0010-\u001a\u00020\u00192\u0010\u0010)\u001a\f\u0012\u0006\b\u0001\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\b\u0010.\u001a\u00020\u0019H\u0016J\b\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\nH\u0016J\u000e\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u000200J\b\u00105\u001a\u00020\u0019H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/coin/RapidLiveTaskWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "Lcom/bytedance/android/livesdk/coin/IRapidTaskView;", "()V", "handler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "mAwardGroup", "Landroid/view/ViewGroup;", "mCurrentAwardData", "Lcom/bytedance/android/livesdk/message/model/TaskRewardToast;", "mNumChangeAnim", "Landroid/animation/AnimatorSet;", "mTvAnimView", "Landroid/widget/TextView;", "mTvAwardNum", "mTvAwardType", "mTvAwardUnit", "mTvTaskTip", "mTvTaskTitle", "presenter", "Lcom/bytedance/android/livesdk/coin/RapidTaskPresenter;", "showTime", "", "dismiss", "", "doNumChangeAnim", "animView", "Landroid/view/View;", "numView", "getLayoutId", "", "getMobCommonParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "handleMsg", "message", "Landroid/os/Message;", "mobAwardShow", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "showAnimeNum", "", "showToast", "data", "showToastView", "show", "startTimer", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RapidLiveTaskWidget extends LiveRecyclableWidget implements IRapidTaskView, WeakHandler.IHandler {
    public static final a a = new a(null);
    private WeakHandler b = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private TextView h;
    private ViewGroup i;
    private ej j;
    private long k;
    private AnimatorSet l;
    private RapidTaskPresenter m;

    private final void e() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* compiled from: RapidLiveTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"formatCashNum", "", "num", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<Long, String> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public final String a(long j) {
            double d = j / 100.0d;
            String valueOf = String.valueOf(d);
            try {
                String format = new DecimalFormat("#.##").format(d);
                l.b(format, "DecimalFormat(\"#.##\").format(dollar)");
                return format;
            } catch (Exception unused) {
                return valueOf;
            }
        }
    }

    /* compiled from: RapidLiveTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/coin/RapidLiveTaskWidget$Companion;", "", "()V", "DISMISS_DURATION", "", "MESSAGE_TYPE_TIMER", "", "NUM_ANIMATION_DURATION", "TOAST_SHOW_DURATION_IN_SECOND", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_rapid_live_gift_daily_task, "layout", "ttlive_view_rapid_live_gift_daily_task");
    }

    public void a(Object[] objArr) {
        this.m = new RapidTaskPresenter();
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_title, "id", "tv_award_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_tip, "id", "tv_award_tip")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_type, "id", "tv_award_type")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_num, "id", "tv_award_num")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_unit, "id", "tv_award_unit")), TextView.class, "com.byted.broadcast.lite");
        this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.award_group, "id", "award_group")), ViewGroup.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_award_num_anim, "id", "tv_award_num_anim")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        RapidTaskPresenter rapidTaskPresenter = this.m;
        if (rapidTaskPresenter == null) {
            l.c("presenter");
        }
        rapidTaskPresenter.a2((IRapidTaskView) ZeusTransformUtils.preCheckCast(this, IRapidTaskView.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(8);
    }

    private final boolean c() {
        return System.currentTimeMillis() - this.k < 5000;
    }

    private final void d() {
        this.b.removeMessages(1);
        this.b.sendEmptyMessageDelayed(1, 2000L);
    }

    private final void a(View view, View view2) {
        AnimatorSet animatorSet;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.6f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.6f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f, 1.0f);
        AnimatorSet animatorSet2 = this.l;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.l) != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(400L);
        animatorSet3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        animatorSet3.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet3.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(ofFloat, ofFloat2, ofFloat3, view, view2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        this.l = animatorSet3;
        animatorSet3.start();
    }

    /* compiled from: RapidLiveTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/coin/RapidLiveTaskWidget$doNumChangeAnim$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ ObjectAnimator a;
        final /* synthetic */ ObjectAnimator b;
        final /* synthetic */ ObjectAnimator c;
        final /* synthetic */ View d;
        final /* synthetic */ View e;

        b(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2, ObjectAnimator objectAnimator3, View view, View view2) {
            this.a = objectAnimator;
            this.b = objectAnimator2;
            this.c = objectAnimator3;
            this.d = view;
            this.e = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.d.setVisibility(4);
            this.e.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            this.d.setVisibility(0);
            this.e.setVisibility(4);
        }
    }

    public void a_() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.l;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.l) != null) {
            animatorSet.cancel();
        }
        f();
        RapidTaskPresenter rapidTaskPresenter = this.m;
        if (rapidTaskPresenter == null) {
            l.c("presenter");
        }
        rapidTaskPresenter.detachView();
    }

    public void handleMsg(Message message) {
        if (message == null || message.what != 1) {
            return;
        }
        f();
    }

    private final void f() {
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(8);
    }

    @Override // com.bytedance.android.livesdk.coin.IRapidTaskView
    public void a(ej ejVar) {
        String a2;
        ej ejVar2;
        l.d(ejVar, "data");
        c cVar = c.a;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(ejVar.e, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (ejVar.c == ej.a) {
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_rapid_live_award_type_coin, "string", "ttlive_rapid_live_award_type_coin")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            a2 = String.valueOf(ejVar.d);
        } else {
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_rapid_live_award_type_cash, "string", "ttlive_rapid_live_award_type_cash")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView5 = this.f;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            a2 = c.a.a(ejVar.d);
        }
        TextView textView6 = this.d;
        if (textView6 != null) {
            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(ejVar.f, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (c() && (ejVar2 = this.j) != null && ejVar2.c == ejVar.c) {
            TextView textView7 = this.g;
            CharSequence text = textView7 != null ? textView7.getText() : null;
            TextView textView8 = this.g;
            if (textView8 != null) {
                textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView9 = this.h;
            if (textView9 != null) {
                textView9.setText(text);
            }
            TextView textView10 = this.h;
            if (textView10 != null && this.g != null) {
                if (textView10 == null) {
                    l.a();
                }
                View view = (View) ZeusTransformUtils.preCheckCast(textView10, View.class, "com.byted.broadcast.lite");
                TextView textView11 = this.g;
                if (textView11 == null) {
                    l.a();
                }
                a(view, (View) ZeusTransformUtils.preCheckCast(textView11, View.class, "com.byted.broadcast.lite"));
            }
        } else {
            TextView textView12 = this.g;
            if (textView12 != null) {
                textView12.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView13 = this.g;
            if (textView13 != null) {
                textView13.setVisibility(0);
            }
            TextView textView14 = this.h;
            if (textView14 != null) {
                textView14.setVisibility(4);
            }
        }
        this.j = ejVar;
        e();
        View view2 = this.contentView;
        l.b(view2, "contentView");
        view2.setVisibility(0);
        this.k = System.currentTimeMillis();
        d();
    }
}
