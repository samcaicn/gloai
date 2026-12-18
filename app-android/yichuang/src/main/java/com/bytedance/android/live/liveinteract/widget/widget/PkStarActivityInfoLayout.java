package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bl;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGrade;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: PkStarActivityInfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001/B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0012\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010%\u001a\u00020\u001fH\u0014J\u0012\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J \u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u00162\u0006\u0010-\u001a\u00020.R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkStarActivityInfoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataCenter", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mAnchorUserInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleUserInfo;", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "mTimeOutDisposable", "Lio/reactivex/disposables/Disposable;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "battleNotifyInAnim", "", "linkBattleNotifyMessage", "Lcom/bytedance/android/livesdk/message/model/LinkBattleNotifyMessage;", "init", "onChanged", "kvData", "onDetachedFromWindow", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "updateByGrade", "skinType", "", "leftBattleUserInfo", "mIsAnchor", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkStarActivityInfoLayout extends ConstraintLayout implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private BattleUserInfo b;
    private Disposable c;
    private com.bytedance.android.live.linkpk.c d;
    private com.ss.ugc.live.b.a.c_.d e;
    private com.bytedance.ies.sdk.widgets.a f;
    private HashMap g;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkStarActivityInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout, "container");
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.default_info_container, "id", "default_info_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout2, "default_info_container");
            constraintLayout2.setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.notify_container, "id", "notify_container")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "notify_container");
            linearLayout.setVisibility(8);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getDataCenter, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF() {
        return this.f;
    }

    public final void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f = aVar;
        com.ss.ugc.live.b.a.c_.d dVar = aVar != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
        this.e = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINK_BATTLE_NOTIFY.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PkStarActivityInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkStarActivityInfoLayout$Companion;", "", "()V", "NOTIFY_ANIM_DURATION", "", "NOTIFY_ANIM_TRANSILATION_Y", "", "PK_START_ANIM_SCALE", "isInStarActivity", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a() {
            return com.bytedance.android.live.linkpk.c.h().q == ((int) 3) || com.bytedance.android.live.linkpk.c.h().q == ((int) 4);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkStarActivityInfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            com.bytedance.android.live.linkpk.c r3 = com.bytedance.android.live.linkpk.c.h()
            r2.d = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkStarActivityInfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_star_activity_info, "layout", "ttlive_view_pk_star_activity_info"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        this.d.a("data_pk_team_task_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_pk_team_task_running", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    private final void a(bl blVar) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "translationY", 0.0f, -an.a(23.0f));
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(c…RANSILATION_Y).toFloat())");
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f), Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(200L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet.start();
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(blVar), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = Observable.timer(blVar.d, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PkStarActivityInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/PkStarActivityInfoLayout$battleNotifyInAnim$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ bl b;

        b(bl blVar) {
            this.b = blVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout, "container");
            constraintLayout.setTranslationY(0.0f);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout2, "container");
            constraintLayout2.setAlpha(1.0f);
            ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout3, "container");
            constraintLayout3.setVisibility(0);
            ConstraintLayout constraintLayout4 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.default_info_container, "id", "default_info_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout4, "default_info_container");
            constraintLayout4.setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.tv_notify, "id", "tv_notify")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_notify");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.b.a, CharSequence.class, "com.byted.broadcast.lite"));
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(PkStarActivityInfoLayout.this.a(ZeusTransformUtils.mapRes(R.id.notify_container, "id", "notify_container")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "notify_container");
            linearLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r11, com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkStarActivityInfoLayout.a(long, com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo, boolean):void");
    }

    /* compiled from: PkStarActivityInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/widget/widget/PkStarActivityInfoLayout$updateByGrade$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ PkStarActivityInfoLayout b;
        final /* synthetic */ boolean c;

        d(String str, PkStarActivityInfoLayout pkStarActivityInfoLayout, boolean z) {
            this.a = str;
            this.b = pkStarActivityInfoLayout;
            this.c = z;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(this.a));
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
            map.put("is_anchor", this.c ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_level_month_bar_click", map, new Object[]{Room.class});
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!a.a()) {
            setVisibility(8);
            return;
        }
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode == 892185834) {
            if (a2.equals("data_pk_team_task_state")) {
                if (((c.h) ZeusTransformUtils.preCheckCast(dVar.b(), c.h.class, "com.byted.broadcast.lite")) == c.h.a) {
                    c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(this.d.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
                    if (fVar == c.f.e || fVar == c.f.f) {
                        setVisibility(8);
                        return;
                    } else {
                        setVisibility(0);
                        return;
                    }
                }
                setVisibility(8);
                return;
            }
            return;
        }
        if (hashCode == 1505611330) {
            if (a2.equals("data_pk_state") && ((c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite")) == c.f.e) {
                setVisibility(8);
                return;
            }
            return;
        }
        if (hashCode == 1845054424 && a2.equals("data_pk_team_task_running")) {
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                setVisibility(8);
            } else {
                setVisibility(0);
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        BattleStarActivityGrade battleStarActivityGrade;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bl.class) && ((bl) ZeusTransformUtils.preCheckCast(bVar2, bl.class, "com.byted.broadcast.lite")).b == bl.a.TypeStarActivity.ordinal()) {
            if (!a.a()) {
                setVisibility(8);
                return;
            }
            if (com.bytedance.android.live.linkpk.c.h().e("data_pk_team_task_state") != c.h.a) {
                setVisibility(8);
                return;
            }
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(this.d.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            if (fVar != null && (fVar == c.f.e || fVar == c.f.f)) {
                setVisibility(8);
                return;
            }
            BattleUserInfo battleUserInfo = this.b;
            if (battleUserInfo != null) {
                String str = null;
                if ((battleUserInfo != null ? battleUserInfo.grade : null) != null) {
                    BattleUserInfo battleUserInfo2 = this.b;
                    if (battleUserInfo2 != null && (battleStarActivityGrade = battleUserInfo2.grade) != null) {
                        str = battleStarActivityGrade.grade;
                    }
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence == null || charSequence.length() == 0)) {
                        a((bl) ZeusTransformUtils.preCheckCast(bVar2, bl.class, "com.byted.broadcast.lite"));
                        return;
                    }
                }
            }
            setVisibility(8);
        }
    }
}
