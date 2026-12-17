package com.bytedance.android.livesdk.drawsomething;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.LiveGuessDrawEvent;
import com.bytedance.android.livesdk.chatroom.ui.DragVideoEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawSEIPolicy;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingExtra;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingSEIData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.util.KotlinExtsKt;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: LiveGuessDrawPlayWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0019\u0018\u0000 h2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001hB\u0005¢\u0006\u0002\u0010\u0006J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001cH\u0002J\b\u00105\u001a\u00020'H\u0016J\b\u00106\u001a\u000203H\u0002J\b\u00107\u001a\u000203H\u0002J\b\u00108\u001a\u000203H\u0002J\b\u00109\u001a\u000203H\u0002J\u0012\u0010:\u001a\u0002032\b\u0010;\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010<\u001a\u000203H\u0002J\b\u0010=\u001a\u000203H\u0016J\u0010\u0010>\u001a\u0002032\u0006\u0010?\u001a\u00020\u001cH\u0016J\u0010\u0010@\u001a\u0002032\u0006\u0010?\u001a\u00020\u001cH\u0016J\u001f\u0010A\u001a\u0002032\u0010\u0010B\u001a\f\u0012\u0006\b\u0001\u0012\u00020D\u0018\u00010CH\u0016¢\u0006\u0002\u0010EJ\u001f\u0010F\u001a\u0002032\u0010\u0010B\u001a\f\u0012\u0006\b\u0001\u0012\u00020D\u0018\u00010CH\u0016¢\u0006\u0002\u0010EJ\b\u0010G\u001a\u000203H\u0016J\u000e\u0010H\u001a\u0002032\u0006\u0010I\u001a\u00020JJ\u0012\u0010K\u001a\u0002032\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J\u0010\u0010N\u001a\u0002032\u0006\u0010O\u001a\u00020PH\u0016J\u0012\u0010Q\u001a\u0002032\b\u0010L\u001a\u0004\u0018\u00010MH\u0016J\b\u0010R\u001a\u000203H\u0016J\b\u0010S\u001a\u000203H\u0002J\u0017\u0010T\u001a\u0002032\b\u0010U\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0002\u0010VJ\b\u0010W\u001a\u000203H\u0016J\b\u0010X\u001a\u000203H\u0002J\b\u0010Y\u001a\u000203H\u0002J\u0010\u0010Z\u001a\u0002032\u0006\u0010[\u001a\u00020\u001cH\u0002J\b\u0010\\\u001a\u000203H\u0002J\b\u0010]\u001a\u000203H\u0002J\b\u0010^\u001a\u000203H\u0002J\u0010\u0010_\u001a\u0002032\b\u0010`\u001a\u0004\u0018\u00010+J\u0010\u0010a\u001a\u0002032\u0006\u0010b\u001a\u00020'H\u0002J\b\u0010c\u001a\u000203H\u0002J\b\u0010d\u001a\u000203H\u0002J\b\u0010e\u001a\u000203H\u0002J\u0006\u0010f\u001a\u000203J\b\u0010g\u001a\u000203H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/¨\u0006i"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/drawsomething/IGuessDrawController;", "Lcom/bytedance/android/livesdk/drawsomething/IDrawingSeiDataParserListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mAnswerImage", "Landroid/widget/ImageView;", "mAnswerText", "Landroid/widget/TextView;", "mClockBgImage", "mClockLayout", "Landroid/widget/RelativeLayout;", "mClockProgress", "Lcom/bytedance/android/livesdk/widget/CircleProgressView;", "mClockProgressAnimator", "Landroid/animation/ValueAnimator;", "mClockText", "mClockTimerDisposable", "Lio/reactivex/disposables/Disposable;", "mDrawView", "Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayView;", "mEndLayout", "Landroid/widget/LinearLayout;", "mGuessDrawContainer", "mHeartDisposable", "mIsAnchor", "", "mIsStartAnimationPlayed", "mLiveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "mPrepareWordAnimation", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mPrepareWordLayout", "mStartGameAnimation", "mStartGameLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "mState", "", "mTipText", "mTitleText", "mVideoView", "Landroid/view/View;", "mViewModel", "Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawViewModel;", "getMViewModel", "()Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "changeVideoToWindow", "", "showWindow", "getLayoutId", "handleStartGameAnimationEnd", "hideClockProgressAndTip", "hidePrepareWordLayout", "initClockProgress", "onChanged", "t", "onClockAnimationEnd", "onError", "onExitGame", "timeout", "onFinishGame", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPrepareWord", "onSei", "message", "", "onSeiDataChange", "seiData", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "onSeiDataParseFail", "e", "", "onSeiDataParseSuccess", "onStartGame", "onStartGameAnimationPlayEnd", "onStateChange", "state", "(Ljava/lang/Integer;)V", "onUnload", "playChooseWorkAnimation", "removeObservers", "reset", "exitRoom", "showClockProgress", "showEndLayout", "showPrepareWordLayout", "start", "videoView", "startClockTimer", "time", "startGameStartAnimation", "startHeartObservable", "startObservers", "stop", "stopClockProgressAnimation", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGuessDrawPlayWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, IDrawingSeiDataParserListener {
    public static final a a = new a(null);
    private static final int z = an.a(10.0f);
    private View b;
    private LottieAnimationView c;
    private HSImageView d;
    private RelativeLayout e;
    private RelativeLayout f;
    private ImageView g;
    private CircleProgressView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private LinearLayout l;
    private HSImageView m;
    private LinearLayout n;
    private TextView o;
    private ImageView p;
    private LiveGuessDrawPlayView q;
    private boolean r;
    private LiveMode s;
    private ValueAnimator t;
    private boolean u;
    private Disposable w;
    private Disposable x;
    private int v = -1;
    private final kotlin.g y = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveGuessDrawViewModel e() {
        return (LiveGuessDrawViewModel) ZeusTransformUtils.preCheckCast(this.y.a(), LiveGuessDrawViewModel.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Observer<Integer> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            LiveGuessDrawPlayWidget.this.a(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Observer<DrawingSEIData> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((DrawingSEIData) ZeusTransformUtils.preCheckCast(obj, DrawingSEIData.class, "com.byted.broadcast.lite"));
        }

        public final void a(DrawingSEIData drawingSEIData) {
            LiveGuessDrawPlayWidget.this.b(drawingSEIData);
        }
    }

    public static final /* synthetic */ HSImageView c(LiveGuessDrawPlayWidget liveGuessDrawPlayWidget) {
        HSImageView hSImageView = liveGuessDrawPlayWidget.d;
        if (hSImageView == null) {
            l.c("mStartGameAnimation");
        }
        return hSImageView;
    }

    public static final /* synthetic */ CircleProgressView e(LiveGuessDrawPlayWidget liveGuessDrawPlayWidget) {
        CircleProgressView circleProgressView = liveGuessDrawPlayWidget.h;
        if (circleProgressView == null) {
            l.c("mClockProgress");
        }
        return circleProgressView;
    }

    public static final /* synthetic */ TextView g(LiveGuessDrawPlayWidget liveGuessDrawPlayWidget) {
        TextView textView = liveGuessDrawPlayWidget.k;
        if (textView == null) {
            l.c("mTitleText");
        }
        return textView;
    }

    public static final /* synthetic */ LinearLayout h(LiveGuessDrawPlayWidget liveGuessDrawPlayWidget) {
        LinearLayout linearLayout = liveGuessDrawPlayWidget.n;
        if (linearLayout == null) {
            l.c("mEndLayout");
        }
        return linearLayout;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayWidget$Companion;", "", "()V", "ANGLE_360", "", "CANVAS_HEIGHT", "", "CANVAS_WIDTH", "DP_10", "getDP_10", "()I", "DRAW_VIEW_BOTTOM_POSITION_DP", "ONE_MINUTE_MILS", "", "PROGRESS_BORDER_WIDTH", "TAG", "", "WEBP_PREPARE_WORD", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<LiveGuessDrawViewModel> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveGuessDrawViewModel invoke() {
            Context context = LiveGuessDrawPlayWidget.this.context;
            if (context != null) {
                return (LiveGuessDrawViewModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).get(LiveGuessDrawViewModel.class), LiveGuessDrawViewModel.class, "com.byted.broadcast.lite");
            }
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_guess_draw_play, "layout", "ttlive_layout_guess_draw_play");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guess_draw_view_container, "id", "guess_draw_view_container"));
        l.b(findViewById, "contentView.findViewById…uess_draw_view_container)");
        this.e = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guess_start_lottie, "id", "guess_start_lottie"));
        l.b(findViewById2, "contentView.findViewById(R.id.guess_start_lottie)");
        this.c = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById2, LottieAnimationView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guess_start_webp, "id", "guess_start_webp"));
        l.b(findViewById3, "contentView.findViewById(R.id.guess_start_webp)");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById3, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.clock_layout, "id", "clock_layout"));
        l.b(findViewById4, "contentView.findViewById(R.id.clock_layout)");
        this.f = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById4, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.progress_bg_image, "id", "progress_bg_image"));
        l.b(findViewById5, "contentView.findViewById(R.id.progress_bg_image)");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(findViewById5, ImageView.class, "com.byted.broadcast.lite");
        View findViewById6 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.progress_view, "id", "progress_view"));
        l.b(findViewById6, "contentView.findViewById(R.id.progress_view)");
        this.h = (CircleProgressView) ZeusTransformUtils.preCheckCast(findViewById6, CircleProgressView.class, "com.byted.broadcast.lite");
        View findViewById7 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.clock_text, "id", "clock_text"));
        l.b(findViewById7, "contentView.findViewById(R.id.clock_text)");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
        View findViewById8 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tip_text, "id", "tip_text"));
        l.b(findViewById8, "contentView.findViewById(R.id.tip_text)");
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById8, TextView.class, "com.byted.broadcast.lite");
        View findViewById9 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.title_text, "id", "title_text"));
        l.b(findViewById9, "contentView.findViewById(R.id.title_text)");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById9, TextView.class, "com.byted.broadcast.lite");
        View findViewById10 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.prepare_word_layout, "id", "prepare_word_layout"));
        l.b(findViewById10, "contentView.findViewById(R.id.prepare_word_layout)");
        this.l = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById10, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById11 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.prepare_word_anim, "id", "prepare_word_anim"));
        l.b(findViewById11, "contentView.findViewById(R.id.prepare_word_anim)");
        this.m = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById11, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById12 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.end_layout, "id", "end_layout"));
        l.b(findViewById12, "contentView.findViewById(R.id.end_layout)");
        this.n = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById12, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById13 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anser_text, "id", "anser_text"));
        l.b(findViewById13, "contentView.findViewById(R.id.anser_text)");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(findViewById13, TextView.class, "com.byted.broadcast.lite");
        View findViewById14 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.answer_image, "id", "answer_image"));
        l.b(findViewById14, "contentView.findViewById(R.id.answer_image)");
        this.p = (ImageView) ZeusTransformUtils.preCheckCast(findViewById14, ImageView.class, "com.byted.broadcast.lite");
        View findViewById15 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.draw_view, "id", "draw_view"));
        l.b(findViewById15, "contentView.findViewById(R.id.draw_view)");
        this.q = (LiveGuessDrawPlayView) ZeusTransformUtils.preCheckCast(findViewById15, LiveGuessDrawPlayView.class, "com.byted.broadcast.lite");
        f();
    }

    private final void f() {
        CircleProgressView circleProgressView = this.h;
        if (circleProgressView == null) {
            l.c("mClockProgress");
        }
        circleProgressView.setBorderWidth(an.a(2));
        CircleProgressView circleProgressView2 = this.h;
        if (circleProgressView2 == null) {
            l.c("mClockProgress");
        }
        circleProgressView2.setBorderColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_clock_progress_color, "color", "ttlive_clock_progress_color")));
        CircleProgressView circleProgressView3 = this.h;
        if (circleProgressView3 == null) {
            l.c("mClockProgress");
        }
        circleProgressView3.setCounterClockWise(true);
    }

    public void b(Object[] objArr) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        this.r = com.bytedance.android.live.core.utils.l.a(aVar).c();
        this.s = (LiveMode) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        this.dataCenter.a("cmd_broadcast_start_draw_animation", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        if (this.s == LiveMode.AUDIO) {
            a((View) null);
        }
    }

    public final void a(View view) {
        IRenderView renderView;
        if (this.context == null) {
            return;
        }
        this.v = 0;
        if (view == null) {
            ILivePlayerClient currentClient = LiveRoomPlayer.getCurrentClient();
            view = (currentClient == null || (renderView = currentClient.getRenderView()) == null) ? null : renderView.getSelfView();
        }
        this.b = view;
        LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
        if (liveGuessDrawPlayView == null) {
            l.c("mDrawView");
        }
        liveGuessDrawPlayView.a();
        j();
    }

    public final void b() {
        if (this.context == null) {
            return;
        }
        this.v = -1;
        this.b = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        d(true);
    }

    private final void j() {
        e().a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, "com.byted.broadcast.lite"));
        e().b().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, "com.byted.broadcast.lite"));
    }

    private final void k() {
        e().d();
        e().a().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        e().b().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public final void a(String str) {
        l.d(str, "message");
        if (this.v == -1 || this.context == null) {
            return;
        }
        LiveGuessDrawSeiDataParser.a.a(str, an.a(275), an.a(343), (IDrawingSeiDataParserListener) ZeusTransformUtils.preCheckCast(this, IDrawingSeiDataParserListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.drawsomething.IDrawingSeiDataParserListener
    public void a(DrawingSEIData drawingSEIData) {
        if (drawingSEIData == null || drawingSEIData.getState() == 0 || this.v == -1 || this.context == null) {
            return;
        }
        Logger.d("LiveGuessDrawPlayWidget", "onSeiDataParseSuccess, mState=" + this.v + ", data=" + drawingSEIData);
        int i2 = this.v;
        if ((i2 == 0 || i2 == 6) && drawingSEIData.getState() == 2 && !drawingSEIData.isFull()) {
            return;
        }
        int i3 = this.v;
        if ((i3 == 0 || i3 == 6) && drawingSEIData.getState() == 3) {
            return;
        }
        DrawingSEIData a2 = (drawingSEIData.getState() != 2 || drawingSEIData.isFull()) ? drawingSEIData : LiveGuessDrawUtil.a.a((DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite"), drawingSEIData);
        if (a2 != null) {
            a2.setFull(drawingSEIData.isFull());
        }
        e().b().setValue(a2);
    }

    @Override // com.bytedance.android.livesdk.drawsomething.IDrawingSeiDataParserListener
    public void a(Throwable th) {
        l.d(th, "e");
        LiveGuessDrawMonitor.a.a(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(DrawingSEIData drawingSEIData) {
        String str;
        Room currentRoom;
        Room currentRoom2;
        if (drawingSEIData != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("onSeiDataChange, state=");
            sb.append(drawingSEIData.getState());
            sb.append(",lines=");
            List lines = drawingSEIData.getLines();
            Long l = null;
            sb.append(lines != null ? Integer.valueOf(lines.size()) : null);
            sb.append(',');
            sb.append("isfull=");
            sb.append(drawingSEIData.isFull());
            sb.append(",time=");
            sb.append(drawingSEIData.getTime());
            sb.append(",duration=");
            sb.append(drawingSEIData.getDuration());
            Logger.d("LiveGuessDrawPlayWidget", sb.toString());
            C();
            int state = drawingSEIData.getState();
            if (state == 0) {
                e().a().postValue(6);
            } else if (state != 1) {
                if (state != 2) {
                    if (state == 3) {
                        int i2 = this.v;
                        if (i2 == 1 || i2 == 6) {
                            return;
                        } else {
                            e().a().postValue(5);
                        }
                    } else if (state == 4) {
                        e().a().postValue(6);
                    }
                } else if (this.v == 1) {
                    return;
                } else {
                    e().a().postValue(4);
                }
            } else if (this.v == 1) {
                return;
            } else {
                e().a().postValue(3);
            }
            DrawingExtra extra = drawingSEIData.getExtra();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(extra != null ? extra.getAnswer() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                MutableLiveData<String> c2 = e().c();
                DrawingExtra extra2 = drawingSEIData.getExtra();
                c2.postValue(extra2 != null ? extra2.getAnswer() : null);
            }
            n[] nVarArr = new n[3];
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            if (mVar != null && (currentRoom2 = mVar.getCurrentRoom()) != null) {
                l = Long.valueOf(currentRoom2.getId());
            }
            nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(l));
            com.bytedance.android.live.room.m mVar2 = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            if (mVar2 == null || (currentRoom = mVar2.getCurrentRoom()) == null || (str = currentRoom.getOwnerUserId()) == null) {
                str = "";
            }
            nVarArr[1] = t.a("anchor_id", str);
            nVarArr[2] = t.a("seiData", drawingSEIData.toString());
            com.bytedance.android.livesdk.log.j.b().a("ttvlive_gameplay", (Map) ZeusTransformUtils.preCheckCast(ak.c(nVarArr), Map.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == 1) {
            if (this.v == 1) {
                return;
            } else {
                m();
            }
        } else if (num.intValue() == 2) {
            n();
        } else if (num.intValue() == 3) {
            int i2 = this.v;
            if (i2 == 4 || i2 == 3) {
                return;
            } else {
                c();
            }
        } else if (num.intValue() == 4) {
            int i3 = this.v;
            if (i3 == 1) {
                return;
            }
            if (i3 != 4) {
                LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
                if (liveGuessDrawPlayView == null) {
                    l.c("mDrawView");
                }
                liveGuessDrawPlayView.a();
            }
            d();
        } else if (num.intValue() == 5) {
            if (this.v == 5) {
                return;
            } else {
                a(false);
            }
        } else if (num.intValue() == 6) {
            int i4 = this.v;
            if (i4 == 6 || i4 == 0) {
                return;
            } else {
                b(false);
            }
        }
        this.v = num.intValue();
    }

    public void c() {
        if (!this.u) {
            e().a().postValue(1);
            return;
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            l.c("mEndLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"), 8);
        TextView textView = this.k;
        if (textView == null) {
            l.c("mTitleText");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 8);
        y();
    }

    public void d() {
        DrawingExtra extra;
        DrawingExtra extra2;
        if (!this.u) {
            e().a().postValue(1);
            return;
        }
        A();
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            l.c("mEndLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"), 8);
        TextView textView = this.k;
        if (textView == null) {
            l.c("mTitleText");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout == null) {
            l.c("mGuessDrawContainer");
        }
        relativeLayout.setBackgroundColor(-1);
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 == null) {
            l.c("mGuessDrawContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        DrawingSEIData drawingSEIData = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
        String str = null;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((drawingSEIData == null || (extra2 = drawingSEIData.getExtra()) == null) ? null : extra2.getHint(), CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView2 = this.j;
            if (textView2 == null) {
                l.c("mTipText");
            }
            textView2.setAlpha(1.0f);
            TextView textView3 = this.j;
            if (textView3 == null) {
                l.c("mTipText");
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"), 0);
            TextView textView4 = this.j;
            if (textView4 == null) {
                l.c("mTipText");
            }
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_draw_guess_tip, "string", "ttlive_draw_guess_tip"));
            Object[] objArr = new Object[1];
            DrawingSEIData drawingSEIData2 = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
            if (drawingSEIData2 != null && (extra = drawingSEIData2.getExtra()) != null) {
                str = extra.getHint();
            }
            objArr[0] = str;
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(w.a(a2, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        }
        o();
        LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
        if (liveGuessDrawPlayView == null) {
            l.c("mDrawView");
        }
        liveGuessDrawPlayView.setAlpha(1.0f);
        LiveGuessDrawPlayView liveGuessDrawPlayView2 = this.q;
        if (liveGuessDrawPlayView2 == null) {
            l.c("mDrawView");
        }
        liveGuessDrawPlayView2.a((DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite"));
    }

    public void a(boolean z2) {
        if (!this.u) {
            e().a().postValue(1);
            return;
        }
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout == null) {
            l.c("mGuessDrawContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 0);
        LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
        if (liveGuessDrawPlayView == null) {
            l.c("mDrawView");
        }
        liveGuessDrawPlayView.setAlpha(1.0f);
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 == null) {
            l.c("mGuessDrawContainer");
        }
        relativeLayout2.setBackgroundColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_game_end_panel_color, "color", "ttlive_game_end_panel_color")));
        x();
        B();
    }

    public void b(boolean z2) {
        if (this.u) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_draw_guess_game_end, "string", "ttlive_draw_guess_game_end"));
        }
        d(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveGuessDrawPlayWidget.this.dataCenter == null) {
                return;
            }
            if (!LiveGuessDrawPlayWidget.this.r) {
                LiveGuessDrawPlayWidget.this.e().a().postValue(2);
                return;
            }
            LiveGuessDrawPlayWidget.this.u = false;
            LiveGuessDrawPlayWidget.this.dataCenter.a("cmd_broadcast_finish_draw_animation", 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveGuessDrawPlayWidget.c(LiveGuessDrawPlayWidget.this), View.class, "com.byted.broadcast.lite"), 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        this.contentView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"), 200L);
    }

    private final void m() {
        if (this.u) {
            return;
        }
        this.u = true;
        SettingKey<DrawSEIPolicy> settingKey = LiveConfigSettingKeys.DRAW_SEI_POLICY_SETTING;
        l.b(settingKey, "LiveConfigSettingKeys.DRAW_SEI_POLICY_SETTING");
        Uri parse = Uri.parse(((DrawSEIPolicy) ZeusTransformUtils.preCheckCast(settingKey.getValue(), DrawSEIPolicy.class, "com.byted.broadcast.lite")).getStartGameAnimationUrl());
        HSImageView hSImageView = this.d;
        if (hSImageView == null) {
            l.c("mStartGameAnimation");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), 0);
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new g(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(parse).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView2 = this.d;
        if (hSImageView2 == null) {
            l.c("mStartGameAnimation");
        }
        hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayWidget$startGameStartAnimation$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "lastFrame", "", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        private int b = -1;

        g() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LiveGuessDrawPlayWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayWidget$startGameStartAnimation$controllerListener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "onAnimationFrame", "", "drawable", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "", "onAnimationStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            final /* synthetic */ g a;
            final /* synthetic */ Animatable b;

            a(g gVar, Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                this.a = gVar;
                this.b = animatable2;
            }

            public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                LiveGuessDrawPlayWidget.this.l();
            }

            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
                if (i < this.a.b) {
                    this.b.stop();
                }
                this.a.b = i;
            }
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                LiveGuessDrawPlayWidget.this.l();
            } else {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(this, animatable2), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
        }

        public void onFailure(String id, Throwable throwable) {
            LiveGuessDrawPlayWidget.this.l();
            LiveGuessDrawMonitor.a.b(throwable);
        }
    }

    private final void n() {
        if (this.v == -1) {
            return;
        }
        HSImageView hSImageView = this.d;
        if (hSImageView == null) {
            l.c("mStartGameAnimation");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout == null) {
            l.c("mGuessDrawContainer");
        }
        relativeLayout.setBackgroundColor(-1);
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 == null) {
            l.c("mGuessDrawContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        c(true);
        DrawingSEIData drawingSEIData = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
        if (drawingSEIData != null && drawingSEIData.getState() == 1) {
            e().a().postValue(3);
        } else {
            DrawingSEIData drawingSEIData2 = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
            if (drawingSEIData2 != null && drawingSEIData2.getState() == 2) {
                e().a().postValue(4);
            } else {
                DrawingSEIData drawingSEIData3 = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
                if (drawingSEIData3 != null && drawingSEIData3.getState() == 3) {
                    e().a().postValue(5);
                } else {
                    DrawingSEIData drawingSEIData4 = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
                    if (drawingSEIData4 != null && drawingSEIData4.getState() == 4) {
                        e().a().postValue(6);
                    }
                }
            }
        }
        this.dataCenter.a("cmd_draw_guess_game_state_change", new LiveGuessDrawEvent(0, (int) UIUtils.dip2Px(this.context, 429)));
    }

    private final void o() {
        DrawingSEIData drawingSEIData = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
        Integer valueOf = drawingSEIData != null ? Integer.valueOf(drawingSEIData.getDuration()) : null;
        DrawingSEIData drawingSEIData2 = (DrawingSEIData) ZeusTransformUtils.preCheckCast(e().b().getValue(), DrawingSEIData.class, "com.byted.broadcast.lite");
        Integer valueOf2 = drawingSEIData2 != null ? Integer.valueOf(drawingSEIData2.getTime()) : null;
        if (valueOf == null || valueOf2 == null || valueOf.intValue() < 0 || valueOf2.intValue() < 0 || l.a(valueOf2.intValue(), valueOf.intValue()) > 0) {
            return;
        }
        q();
        a(valueOf2.intValue());
        TextView textView = this.i;
        if (textView == null) {
            l.c("mClockText");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(valueOf2.intValue()), CharSequence.class, "com.byted.broadcast.lite"));
        if (valueOf2.intValue() <= 10) {
            TextView textView2 = this.i;
            if (textView2 == null) {
                l.c("mClockText");
            }
            textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_clock_progress_color, "color", "ttlive_clock_progress_color")));
        } else {
            TextView textView3 = this.i;
            if (textView3 == null) {
                l.c("mClockText");
            }
            textView3.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_colck_text_color, "color", "ttlive_colck_text_color")));
        }
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout == null) {
            l.c("mClockLayout");
        }
        relativeLayout.setAlpha(1.0f);
        RelativeLayout relativeLayout2 = this.f;
        if (relativeLayout2 == null) {
            l.c("mClockLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        RelativeLayout relativeLayout3 = this.f;
        if (relativeLayout3 == null) {
            l.c("mClockLayout");
        }
        relativeLayout3.clearAnimation();
        float intValue = (valueOf2.intValue() / valueOf.intValue()) * 360.0f;
        CircleProgressView circleProgressView = this.h;
        if (circleProgressView == null) {
            l.c("mClockProgress");
        }
        circleProgressView.setProgress(intValue);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(intValue, 0.0f);
        this.t = ofFloat;
        if (ofFloat != null) {
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(valueOf2.intValue() * 1000);
        }
        ValueAnimator valueAnimator3 = this.t;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircleProgressView e = LiveGuessDrawPlayWidget.e(LiveGuessDrawPlayWidget.this);
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            e.setProgress(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            if (animatedValue2 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            if (((int) ((Float) ZeusTransformUtils.preCheckCast(animatedValue2, Float.class, "com.byted.broadcast.lite")).floatValue()) == 0) {
                LiveGuessDrawPlayWidget.this.p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        x();
    }

    private final void q() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
    }

    private final void x() {
        q();
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout == null) {
            l.c("mClockLayout");
        }
        if (relativeLayout.getAlpha() == 0.0f) {
            return;
        }
        RelativeLayout relativeLayout2 = this.f;
        if (relativeLayout2 == null) {
            l.c("mClockLayout");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(relativeLayout2, "alpha", 1.0f, 0.0f, 0.0f);
        TextView textView = this.j;
        if (textView == null) {
            l.c("mTipText");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(150L);
        animatorSet.start();
    }

    private final void a(int i2) {
        Disposable disposable;
        if (i2 <= 0) {
            return;
        }
        Disposable disposable2 = this.x;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.x) != null) {
            disposable.dispose();
        }
        this.x = com.bytedance.android.livesdk.utils.c.b.a(0L, i2, 1000L, 1000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new f(), Action.class, "com.byted.broadcast.lite")).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Action {
        f() {
        }

        public final void run() {
            LiveGuessDrawPlayWidget.this.e().a().postValue(5);
        }
    }

    private final void y() {
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout == null) {
            l.c("mGuessDrawContainer");
        }
        relativeLayout.setBackgroundColor(-1);
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 == null) {
            l.c("mGuessDrawContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            l.c("mPrepareWordLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"), 0);
        z();
    }

    private final void z() {
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse("asset://com.ss.android.ies.live.sdk/prepare_word.webp")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.m;
        if (hSImageView == null) {
            l.c("mPrepareWordAnimation");
        }
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    private final void A() {
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            l.c("mPrepareWordLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"), 8);
    }

    private final void B() {
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            l.c("mEndLayout");
        }
        if (linearLayout.getVisibility() == 0) {
            return;
        }
        LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
        if (liveGuessDrawPlayView == null) {
            l.c("mDrawView");
        }
        if (liveGuessDrawPlayView.getWidth() > 0) {
            LiveGuessDrawPlayView liveGuessDrawPlayView2 = this.q;
            if (liveGuessDrawPlayView2 == null) {
                l.c("mDrawView");
            }
            if (liveGuessDrawPlayView2.getHeight() > 0) {
                ImageView imageView = this.p;
                if (imageView == null) {
                    l.c("mAnswerImage");
                }
                LiveGuessDrawPlayView liveGuessDrawPlayView3 = this.q;
                if (liveGuessDrawPlayView3 == null) {
                    l.c("mDrawView");
                }
                imageView.setImageBitmap(com.bytedance.android.livesdk.gift.effect.c.a.a.b((View) ZeusTransformUtils.preCheckCast(liveGuessDrawPlayView3, View.class, "com.byted.broadcast.lite")));
            }
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(e().c().getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.o;
            if (textView == null) {
                l.c("mAnswerText");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(w.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_draw_guess_game_answer, "string", "ttlive_draw_guess_game_answer")), new Object[]{e().c().getValue()}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        LiveGuessDrawPlayView liveGuessDrawPlayView4 = this.q;
        if (liveGuessDrawPlayView4 == null) {
            l.c("mDrawView");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(liveGuessDrawPlayView4, "alpha", 1.0f, 0.0f, 0.0f);
        l.b(ofFloat, "alphaDraw");
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 == null) {
            l.c("mEndLayout");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(linearLayout2, "alpha", 0.0f, 1.0f, 1.0f);
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        TextView textView2 = this.k;
        if (textView2 == null) {
            l.c("mTitleText");
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f, 1.0f);
        l.b(ofFloat2, "alphaEnd");
        ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(create, TimeInterpolator.class, "com.byted.broadcast.lite"));
        l.b(ofFloat3, "alphaEndTip");
        ofFloat3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(create, TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet.start();
    }

    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/drawsomething/LiveGuessDrawPlayWidget$showEndLayout$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
        }

        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveGuessDrawPlayWidget.g(LiveGuessDrawPlayWidget.this), View.class, "com.byted.broadcast.lite"), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveGuessDrawPlayWidget.h(LiveGuessDrawPlayWidget.this), View.class, "com.byted.broadcast.lite"), 0);
        }
    }

    private final void C() {
        Disposable disposable;
        Disposable disposable2 = this.w;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.w) != null) {
            disposable.dispose();
        }
        l.b(LiveConfigSettingKeys.DRAW_SEI_POLICY_SETTING, "LiveConfigSettingKeys.DRAW_SEI_POLICY_SETTING");
        this.w = com.bytedance.android.livesdk.utils.c.b.a(0L, ((DrawSEIPolicy) ZeusTransformUtils.preCheckCast(r0.getValue(), DrawSEIPolicy.class, "com.byted.broadcast.lite")).getHeartBeatTimeoutThreshold(), 1000L, 1000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new h(), Action.class, "com.byted.broadcast.lite")).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGuessDrawPlayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Action {
        h() {
        }

        public final void run() {
            LiveGuessDrawPlayWidget.this.e().a().postValue(6);
            LiveGuessDrawMonitor.a.a(LiveGuessDrawPlayWidget.this.v, (Throwable) ZeusTransformUtils.preCheckCast(new Exception(), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c(boolean z2) {
        View view;
        if (this.s == LiveMode.AUDIO || (view = this.b) == null) {
            return;
        }
        int b2 = an.b();
        Context context = this.context;
        l.b(context, "context");
        int dimension = (b2 - ((int) ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_draw_guess_window_width, "dimen", "ttlive_draw_guess_window_width")))) - z;
        Context context2 = this.context;
        l.b(context2, "context");
        float dimension2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_draw_guess_window_bottom_top_margin, "dimen", "ttlive_draw_guess_window_bottom_top_margin"));
        Context context3 = this.context;
        l.b(context3, "context");
        int dimension3 = (int) (dimension2 - ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_draw_guess_window_height, "dimen", "ttlive_draw_guess_window_height")));
        com.bytedance.android.livesdk.ak.a a2 = com.bytedance.android.livesdk.ak.a.a();
        Context context4 = this.context;
        l.b(context4, "context");
        int dimension4 = (int) ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_draw_guess_window_container_top_margin, "dimen", "ttlive_draw_guess_window_container_top_margin"));
        int b3 = an.b();
        int a3 = an.a();
        Context context5 = this.context;
        l.b(context5, "context");
        a2.a(new DragVideoEvent(z2, view, dimension, dimension3, new Rect(0, dimension4, b3, a3 - ((int) ZeusTransformUtils.getResources(context5, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin")))), true));
    }

    private final void d(boolean z2) {
        Disposable disposable;
        Disposable disposable2;
        if (z2) {
            k();
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        Object b2 = this.dataCenter.b("data_height_before_game_started_dp", Integer.valueOf((int) UIUtils.dip2Px(this.context, NormalGiftView.ALPHA_180)));
        l.b(b2, "dataCenter.get(WidgetCon…t,180.toFloat()).toInt())");
        aVar.a("cmd_draw_guess_game_state_change", new LiveGuessDrawEvent(1, ((Number) ZeusTransformUtils.preCheckCast(b2, Number.class, "com.byted.broadcast.lite")).intValue()));
        int i2 = this.v;
        if (i2 == 4 || i2 == 3 || i2 == 5 || i2 == 2) {
            c(false);
        }
        this.v = 0;
        LiveGuessDrawPlayView liveGuessDrawPlayView = this.q;
        if (liveGuessDrawPlayView == null) {
            l.c("mDrawView");
        }
        liveGuessDrawPlayView.a();
        HSImageView hSImageView = this.d;
        if (hSImageView == null) {
            l.c("mStartGameAnimation");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout == null) {
            l.c("mClockLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
        TextView textView = this.j;
        if (textView == null) {
            l.c("mTipText");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 == null) {
            l.c("mGuessDrawContainer");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 8);
        this.u = false;
        Disposable disposable3 = this.w;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.w) != null) {
            disposable2.dispose();
        }
        Disposable disposable4 = this.x;
        if (disposable4 == null || disposable4.isDisposed() || (disposable = this.x) == null) {
            return;
        }
        disposable.dispose();
    }

    public void a_() {
        if (this.s == LiveMode.AUDIO) {
            b();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (this.context == null || !this.r) {
            return;
        }
        if (l.a(dVar != null ? dVar.a() : null, "cmd_broadcast_start_draw_animation")) {
            m();
        }
    }
}
