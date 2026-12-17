package com.bytedance.android.livesdk.chatroom.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.view.JoinFansTipAnimationView;
import com.bytedance.android.livesdk.fans.JoinFansGuideHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: LiveRoomUserInfoFansWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0013\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u0002:\u0002\u0081\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0012\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010+H\u0002J\n\u0010]\u001a\u0004\u0018\u00010^H\u0002J\b\u0010_\u001a\u00020UH\u0016J\u0012\u0010`\u001a\u00020[2\b\u0010a\u001a\u0004\u0018\u00010bH\u0002J\b\u0010c\u001a\u00020[H\u0002J\u0006\u0010d\u001a\u00020[J\u0010\u0010e\u001a\u00020[2\u0006\u0010f\u001a\u00020UH\u0002J\u0010\u0010g\u001a\u00020[2\u0006\u0010f\u001a\u00020UH\u0002J\u0010\u0010h\u001a\u00020[2\u0006\u0010i\u001a\u00020UH\u0002J\u0012\u0010j\u001a\u00020[2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0012\u0010k\u001a\u00020[2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u001d\u0010l\u001a\u00020[2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010nH\u0016¢\u0006\u0002\u0010pJ\u0012\u0010q\u001a\u00020[2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u001d\u0010r\u001a\u00020[2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010nH\u0016¢\u0006\u0002\u0010pJ\b\u0010s\u001a\u00020[H\u0016J\u000e\u0010t\u001a\u00020[2\u0006\u0010u\u001a\u00020UJ\u0018\u0010v\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010+2\u0006\u0010w\u001a\u00020=J\u0010\u0010x\u001a\u00020[2\u0006\u0010f\u001a\u00020UH\u0002J\u0006\u0010y\u001a\u00020[J\b\u0010z\u001a\u00020[H\u0002J\u0010\u0010{\u001a\u00020[2\u0006\u0010f\u001a\u00020UH\u0002J\u0018\u0010|\u001a\u00020[2\u0006\u0010}\u001a\u00020\b2\u0006\u0010~\u001a\u00020\bH\u0016J\b\u0010\u007f\u001a\u00020[H\u0002J\t\u0010\u0080\u0001\u001a\u00020[H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001a\u00106\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R\u001c\u00109\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\n\"\u0004\b;\u0010\fR\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010!\"\u0004\bD\u0010#R\u001a\u0010E\u001a\u00020FX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010'\"\u0004\bM\u0010)R\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010T\u001a\u00020UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006\u0082\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/fans/ILiveRoomUserInfoFans;", "mFansIconClick", "Landroid/view/View$OnClickListener;", "mFansAnimClick", "(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "mAnchorInfoView", "Landroid/view/View;", "getMAnchorInfoView", "()Landroid/view/View;", "setMAnchorInfoView", "(Landroid/view/View;)V", "mAnimatorList", "Ljava/util/ArrayList;", "Landroid/animation/Animator;", "Lkotlin/collections/ArrayList;", "getMAnimatorList", "()Ljava/util/ArrayList;", "setMAnimatorList", "(Ljava/util/ArrayList;)V", "mFansAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getMFansAvatar", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setMFansAvatar", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "mFansAvatarBorder", "getMFansAvatarBorder", "setMFansAvatarBorder", "mFansAvatarLayout", "Landroid/widget/RelativeLayout;", "getMFansAvatarLayout", "()Landroid/widget/RelativeLayout;", "setMFansAvatarLayout", "(Landroid/widget/RelativeLayout;)V", "mFansAvatarText", "Landroid/widget/TextView;", "getMFansAvatarText", "()Landroid/widget/TextView;", "setMFansAvatarText", "(Landroid/widget/TextView;)V", "mFansClubData", "Lcom/bytedance/android/live/base/model/user/FansClubData;", "getMFansClubData", "()Lcom/bytedance/android/live/base/model/user/FansClubData;", "setMFansClubData", "(Lcom/bytedance/android/live/base/model/user/FansClubData;)V", "mFansIcon", "getMFansIcon", "setMFansIcon", "mFansIconLayout", "getMFansIconLayout", "setMFansIconLayout", "mFansIconLevel", "getMFansIconLevel", "setMFansIconLevel", "mFollowView", "getMFollowView", "setMFollowView", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mJoinFansAnimationLayout", "getMJoinFansAnimationLayout", "setMJoinFansAnimationLayout", "mJoinFansAnimationView", "Lcom/bytedance/android/livesdk/chatroom/view/JoinFansTipAnimationView;", "getMJoinFansAnimationView", "()Lcom/bytedance/android/livesdk/chatroom/view/JoinFansTipAnimationView;", "setMJoinFansAnimationView", "(Lcom/bytedance/android/livesdk/chatroom/view/JoinFansTipAnimationView;)V", "mJoinFansTipAnimationText", "getMJoinFansTipAnimationText", "setMJoinFansTipAnimationText", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mStyle", "", "getMStyle", "()I", "setMStyle", "(I)V", "adjustFansLayoutByData", "", "data", "getFansGuideText", "", "getLayoutId", "handleFansClubMessage", "message", "Lcom/bytedance/android/livesdk/message/model/FansclubMessage;", "hideJoinFansTipAnimation", "hideLayout", "loadFansActiveIcon", "level", "loadFansInActiveIcon", "logShow", "style", "onFansLevelUp", "onFansRenew", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onJoinFansClub", "onLoad", "onUnload", "setBackGroundAlpha", "alpha", "setFansClubData", "refreshLayout", "showFansActiveIcon", "showFansIcon", "showFansIconScaleAnimation", "showFansInactiveIcon", "showJoinFansTip", "anchorView", "followView", "showJoinFansTipAnimation", "showNotFansIcon", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRoomUserInfoFansWidget extends LiveRecyclableWidget {
    public static final a k = new a(null);
    private static final int u = an.a(36.0f);
    private static final int v = an.a(77.0f);
    public RelativeLayout a;
    public HSImageView b;
    public TextView c;
    public RelativeLayout d;
    public HSImageView e;
    public HSImageView f;
    public TextView g;
    public RelativeLayout h;
    public JoinFansTipAnimationView i;
    public TextView j;
    private View l;
    private View m;
    private boolean n;
    private Room o;
    private ArrayList<Animator> p;
    private FansClubData q;
    private int r;
    private final View.OnClickListener s;
    private final View.OnClickListener t;

    public LiveRoomUserInfoFansWidget(View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        View.OnClickListener onClickListener3 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener4 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener2, View.OnClickListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(onClickListener3, "mFansIconClick");
        kotlin.jvm.internal.l.d(onClickListener4, "mFansAnimClick");
        this.s = onClickListener3;
        this.t = onClickListener4;
        this.r = -1;
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$Companion;", "", "()V", "FANS_ICON_STYLE_DEFAULT", "", "FANS_ICON_STYLE_NEW_ACTIVE", "FANS_ICON_STYLE_NEW_INACTIVE", "FANS_ICON_STYLE_NEW_NOT_FANS", "JOIN_FANS_TIP_INIT_WIDTH", "getJOIN_FANS_TIP_INIT_WIDTH", "()I", "JOIN_FANS_TIP_TARGET_WIDTH", "getJOIN_FANS_TIP_TARGET_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a() {
            return LiveRoomUserInfoFansWidget.u;
        }

        public final int b() {
            return LiveRoomUserInfoFansWidget.v;
        }
    }

    public final RelativeLayout b() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        return relativeLayout;
    }

    public final RelativeLayout c() {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        return relativeLayout;
    }

    public final RelativeLayout d() {
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationLayout");
        }
        return relativeLayout;
    }

    public final JoinFansTipAnimationView e() {
        JoinFansTipAnimationView joinFansTipAnimationView = this.i;
        if (joinFansTipAnimationView == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationView");
        }
        return joinFansTipAnimationView;
    }

    /* renamed from: f, reason: from getter */
    public final View getL() {
        return this.l;
    }

    /* renamed from: j, reason: from getter */
    public final FansClubData getQ() {
        return this.q;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_user_info_fans, "layout", "ttlive_module_live_room_user_info_fans");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon_layout, "id", "fans_icon_layout"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById(R.id.fans_icon_layout)");
        this.a = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.fans_icon)");
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_level, "id", "fans_level"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById(R.id.fans_level)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_avatar_layout, "id", "fans_avatar_layout"));
        kotlin.jvm.internal.l.b(findViewById4, "contentView.findViewById(R.id.fans_avatar_layout)");
        this.d = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById4, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_avatar, "id", "fans_avatar"));
        kotlin.jvm.internal.l.b(findViewById5, "contentView.findViewById(R.id.fans_avatar)");
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById5, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById6 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_avatar_border, "id", "fans_avatar_border"));
        kotlin.jvm.internal.l.b(findViewById6, "contentView.findViewById(R.id.fans_avatar_border)");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById6, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById7 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_avatar_level, "id", "fans_avatar_level"));
        kotlin.jvm.internal.l.b(findViewById7, "contentView.findViewById(R.id.fans_avatar_level)");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
        View findViewById8 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_tip_layout, "id", "join_fans_tip_layout"));
        kotlin.jvm.internal.l.b(findViewById8, "contentView.findViewById….id.join_fans_tip_layout)");
        this.h = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById8, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById9 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_animation_view, "id", "join_fans_animation_view"));
        kotlin.jvm.internal.l.b(findViewById9, "contentView.findViewById…join_fans_animation_view)");
        this.i = (JoinFansTipAnimationView) ZeusTransformUtils.preCheckCast(findViewById9, JoinFansTipAnimationView.class, "com.byted.broadcast.lite");
        View findViewById10 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_tip, "id", "join_fans_tip"));
        kotlin.jvm.internal.l.b(findViewById10, "contentView.findViewById(R.id.join_fans_tip)");
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById10, TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        int i;
        String str;
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.o = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        boolean z = false;
        if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        this.n = z;
        TextView textView = this.j;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mJoinFansTipAnimationText");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(p(), CharSequence.class, "com.byted.broadcast.lite"));
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        relativeLayout.setOnClickListener(this.s);
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        relativeLayout2.setOnClickListener(this.s);
        RelativeLayout relativeLayout3 = this.a;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        View view = (View) ZeusTransformUtils.preCheckCast(relativeLayout3, View.class, "com.byted.broadcast.lite");
        if (this.n) {
            i = R.string.ttlive_live_fans_desc;
            str = "ttlive_live_fans_desc";
        } else {
            i = R.string.ttlive_live_fans_club_join;
            str = "ttlive_live_fans_club_join";
        }
        LiveAccessibilityHelper.a(view, an.a(ZeusTransformUtils.mapRes(i, "string", str)));
        RelativeLayout relativeLayout4 = this.h;
        if (relativeLayout4 == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationLayout");
        }
        relativeLayout4.setOnClickListener(this.t);
    }

    public final void a(FansClubData fansClubData, boolean z) {
        if (z) {
            a(fansClubData);
        }
        this.q = fansClubData;
    }

    public final void k() {
        a(this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FansClubData fansClubData) {
        if (fansClubData != null) {
            int i = fansClubData.level;
            int i2 = fansClubData.userFansClubStatus;
            if (i2 == 1 && i > 0) {
                a(i);
            } else if (i2 == 2) {
                c(i);
            } else {
                o();
            }
            this.q = fansClubData;
            return;
        }
        o();
    }

    private final void a(int i) {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        RelativeLayout relativeLayout3 = this.d;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        relativeLayout3.setScaleX(1.0f);
        b(i);
        e(2);
    }

    private final void b(int i) {
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (a2 == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
        }
        User user = (User) ZeusTransformUtils.preCheckCast(a2, User.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = this.e;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mFansAvatar");
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(hSImageView, ImageView.class, "com.byted.broadcast.lite");
        ImageModel avatarThumb = user.getAvatarThumb();
        HSImageView hSImageView2 = this.e;
        if (hSImageView2 == null) {
            kotlin.jvm.internal.l.c("mFansAvatar");
        }
        int width = hSImageView2.getWidth();
        HSImageView hSImageView3 = this.e;
        if (hSImageView3 == null) {
            kotlin.jvm.internal.l.c("mFansAvatar");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, avatarThumb, width, hSImageView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        HSImageView hSImageView4 = this.f;
        if (hSImageView4 == null) {
            kotlin.jvm.internal.l.c("mFansAvatarBorder");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon_with_border, "drawable", "ttlive_user_fansclub_icon_with_border"));
        TextView textView = this.g;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mFansAvatarText");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void c(int i) {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout2 = this.a;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        d(i);
        e(3);
    }

    private final void d(int i) {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        relativeLayout.setScaleX(1.0f);
        HSImageView hSImageView = this.b;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mFansIcon");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon_inactive, "drawable", "ttlive_user_fansclub_icon_inactive"));
        TextView textView = this.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mFansIconLevel");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void o() {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout2 = this.a;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 0);
        RelativeLayout relativeLayout3 = this.a;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        relativeLayout3.setScaleX(1.0f);
        HSImageView hSImageView = this.b;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mFansIcon");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon, "drawable", "ttlive_user_fansclub_icon"));
        e(1);
    }

    private final void e(int i) {
        String str;
        if (this.r == i) {
            return;
        }
        this.r = i;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("style", String.valueOf(i));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_anchor", this.n ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room = this.o;
        if (room == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.o;
        map2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2 != null ? Long.valueOf(room2.getId()) : null));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_icon_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final String p() {
        String c2 = JoinFansGuideHelper.a.c();
        return (!JoinFansGuideHelper.a.a() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c2, CharSequence.class, "com.byted.broadcast.lite"))) ? an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_club_join, "string", "ttlive_live_fans_club_join")) : c2;
    }

    public void a(View view, View view2) {
        kotlin.jvm.internal.l.d(view, "anchorView");
        kotlin.jvm.internal.l.d(view2, "followView");
        this.l = view;
        this.m = view2;
        q();
    }

    private final void q() {
        String str;
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 0);
        this.p = new ArrayList<>();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat, "showTipAnimator");
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.26f, 0.0f, 0.6f, 0.2f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new g(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        TextView textView = this.j;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mJoinFansTipAnimationText");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat2, "tipTextShowAlpha");
        ofFloat2.setDuration(100L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.l, "alpha", 1.0f, 0.3f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat3, "anchorInfoHideAlpha");
        ofFloat3.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new h(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room = this.o;
        if (room == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.o;
        map2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2 != null ? Long.valueOf(room2.getId()) : null));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_anima_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        ArrayList<Animator> arrayList = this.p;
        if (arrayList != null) {
            arrayList.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            ViewGroup.LayoutParams layoutParams = LiveRoomUserInfoFansWidget.this.d().getLayoutParams();
            layoutParams.width = (int) ((floatValue * (LiveRoomUserInfoFansWidget.k.b() - LiveRoomUserInfoFansWidget.k.a())) + LiveRoomUserInfoFansWidget.k.a());
            LiveRoomUserInfoFansWidget.this.d().setLayoutParams(layoutParams);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$showJoinFansTipAnimation$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveRoomUserInfoFansWidget.this.e().a();
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$showJoinFansTipAnimation$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveRoomUserInfoFansWidget.this.x();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            View l = LiveRoomUserInfoFansWidget.this.getL();
            if (l != null) {
                l.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "hideTipAnimator");
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.26f, 0.0f, 0.6f, 0.2f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        TextView textView = this.j;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mJoinFansTipAnimationText");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat2, "tipTextHideAlpha");
        ofFloat2.setDuration(100L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 0.3f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat3, "anchorInfoShowAlpha");
        ofFloat3.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(3000L);
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        ArrayList<Animator> arrayList = this.p;
        if (arrayList != null) {
            arrayList.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            ViewGroup.LayoutParams layoutParams = LiveRoomUserInfoFansWidget.this.d().getLayoutParams();
            layoutParams.width = (int) ((floatValue * (LiveRoomUserInfoFansWidget.k.b() - LiveRoomUserInfoFansWidget.k.a())) + LiveRoomUserInfoFansWidget.k.a());
            LiveRoomUserInfoFansWidget.this.d().setLayoutParams(layoutParams);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$hideJoinFansTipAnimation$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveRoomUserInfoFansWidget.this.e().b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            LiveRoomUserInfoFansWidget.this.e().b();
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$hideJoinFansTipAnimation$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoFansWidget.this.d(), View.class, "com.byted.broadcast.lite"), 8);
            LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = LiveRoomUserInfoFansWidget.this;
            liveRoomUserInfoFansWidget.a(liveRoomUserInfoFansWidget.getQ());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            View l = LiveRoomUserInfoFansWidget.this.getL();
            if (l != null) {
                l.setAlpha(1.0f);
            }
        }
    }

    public void a(com.bytedance.android.livesdk.message.model.an anVar) {
        User user;
        FansClubMember fansClub;
        FansClubData data;
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user2 = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user2 == null || a2 == null || !kotlin.jvm.internal.l.a(user2.getId(), a2.getId())) {
                return;
            }
            int i = (anVar == null || (user = anVar.c) == null || (fansClub = user.getFansClub()) == null || (data = fansClub.getData()) == null) ? 1 : data.level;
            b(i > 0 ? i : 1);
            HSImageView hSImageView = this.b;
            if (hSImageView == null) {
                kotlin.jvm.internal.l.c("mFansIcon");
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon, "drawable", "ttlive_user_fansclub_icon"));
            y();
        }
    }

    private final void y() {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(relativeLayout, "scaleX", 0.0f, 1.0f);
        RelativeLayout relativeLayout2 = this.a;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(relativeLayout2, "scaleX", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(400L);
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.48f, 0.08f, 0.52f, 0.92f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        ArrayList<Animator> arrayList = this.p;
        if (arrayList != null) {
            arrayList.add(animatorSet);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidget$showFansIconScaleAnimation$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoFansWidget.this.c(), View.class, "com.byted.broadcast.lite"), 0);
            LiveRoomUserInfoFansWidget.this.c().setScaleX(0.0f);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoFansWidget.this.b(), View.class, "com.byted.broadcast.lite"), 0);
            LiveRoomUserInfoFansWidget.this.b().setScaleX(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoFansWidget.this.b(), View.class, "com.byted.broadcast.lite"), 8);
            LiveRoomUserInfoFansWidget.this.c().setScaleX(1.0f);
            LiveRoomUserInfoFansWidget.this.b().setScaleX(0.0f);
        }
    }

    public void b(com.bytedance.android.livesdk.message.model.an anVar) {
        d(anVar);
    }

    public void c(com.bytedance.android.livesdk.message.model.an anVar) {
        User user;
        FansClubMember fansClub;
        FansClubData data;
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user2 = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user2 == null || a2 == null || !kotlin.jvm.internal.l.a(user2.getId(), a2.getId())) {
                return;
            }
            int i = (anVar == null || (user = anVar.c) == null || (fansClub = user.getFansClub()) == null || (data = fansClub.getData()) == null) ? 1 : data.level;
            a(i > 0 ? i : 1);
        }
    }

    private final void d(com.bytedance.android.livesdk.message.model.an anVar) {
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user == null || a2 == null || !kotlin.jvm.internal.l.a(user.getId(), a2.getId())) {
                return;
            }
            FansClubMember fansClub = user.getFansClub();
            a(fansClub != null ? fansClub.getData() : null);
        }
    }

    public final void l() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            kotlin.jvm.internal.l.c("mFansIconLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.l.c("mFansAvatarLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout3 = this.h;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationLayout");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(relativeLayout3, View.class, "com.byted.broadcast.lite"), 8);
    }

    public void a_() {
        this.r = -1;
        JoinFansTipAnimationView joinFansTipAnimationView = this.i;
        if (joinFansTipAnimationView == null) {
            kotlin.jvm.internal.l.c("mJoinFansAnimationView");
        }
        joinFansTipAnimationView.b();
        ArrayList<Animator> arrayList = this.p;
        if (arrayList != null) {
            Iterator<Animator> it = arrayList.iterator();
            while (it.hasNext()) {
                Animator animator = (Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, "com.byted.broadcast.lite");
                animator.cancel();
                animator.removeAllListeners();
            }
            arrayList.clear();
        }
        l();
        this.q = (FansClubData) ZeusTransformUtils.preCheckCast((Object) null, FansClubData.class, "com.byted.broadcast.lite");
    }
}
