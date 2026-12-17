package com.bytedance.android.livesdk.chatroom.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.event.ShowFansClubGuideEvent;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.barrage.AvatarAnimationController;
import com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController;
import com.bytedance.android.livesdk.barrage.HeartAnimationController;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.barrage.ThankAnimationController;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.chatroom.event.bf;
import com.bytedance.android.livesdk.chatroom.presenter.i;
import com.bytedance.android.livesdk.chatroom.utils.FollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.view.MaxWidthLinearLayout;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.fans.FansService;
import com.bytedance.android.livesdk.fans.JoinFansGuideHelper;
import com.bytedance.android.livesdk.fansclub.LiveFansClubApi;
import com.bytedance.android.livesdk.fansclub.b;
import com.bytedance.android.livesdk.message.model.FansclubStatisticMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.am;
import com.bytedance.android.livesdk.message.model.ao;
import com.bytedance.android.livesdk.message.model.er;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.facebook.drawee.d.q;
import com.ss.alog.middleware.ALogService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRoomUserInfoWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, i.a, b.a, WeakHandler.IHandler {
    private static final String b = "com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget";
    private RelativeLayout A;
    private View B;
    private ProgressBar C;
    private HSImageView D;
    private HSImageView E;
    private ImageView F;
    private TextView G;
    private TextView H;
    private TextView I;
    private int J;
    private FragmentActivity K;
    private WeakHandler L;
    private String M;
    private View N;
    private TextView O;
    private TextView P;
    private View Q;
    private long R;
    private long S;
    private long T;
    private String X;
    private com.bytedance.ies.e.a Y;
    private User Z;
    private com.bytedance.android.livesdk.chatroom.presenter.i aA;
    private ViewGroup.MarginLayoutParams aB;
    private boolean aa;
    private int ab;
    private ViewStub ac;
    private View ad;
    private List<Animator> ae;
    private boolean af;
    private LiveRoomUserInfoFansWidget aj;
    private LiveRoomUserInfoFansWidgetV2 ak;
    private View.OnClickListener al;
    private View.OnClickListener am;
    private View.OnClickListener an;
    private String ao;
    private long ap;
    private int aq;
    private boolean ar;
    private com.bytedance.android.livesdk.fansclub.b as;
    private AvatarAnimationController at;
    private HeartAnimationController au;
    private ThankAnimationController av;
    private DiggCountFlipperLayoutController aw;
    private AvatarBorderController ax;
    private int ay;
    private com.bytedance.android.livesdk.user.f k;
    private Room l;
    private boolean m;
    private boolean n;
    private String o;
    private View p;
    private View q;
    private View r;
    private View s;
    private View t;
    private View u;
    private ImageView w;
    private HSImageView x;
    private View y;
    private ImageView z;
    public static final String a = "UserInfo_" + LiveRoomUserInfoWidget.class.getSimpleName();
    private static final int d = an.a(32.0f);
    private static final int e = an.a(34.0f);
    private static final int f = an.a(36.0f);
    private static final int g = an.a(28.0f);
    private static final int h = an.a(36.0f);
    private static final int i = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_info_inside_spacing, "dimen", "ttlive_user_info_inside_spacing"));
    private final String c = "res://com.ss.android.ies.live.sdk/" + ZeusTransformUtils.mapRes(R.drawable.ttlive_media_follow_success_left, "drawable", "ttlive_media_follow_success_left");
    private final CompositeDisposable j = new CompositeDisposable();
    private int v = 40;
    private boolean U = true;
    private boolean V = false;
    private boolean W = false;
    private boolean ag = false;
    private boolean ah = false;
    private boolean ai = false;
    private boolean az = false;

    private void a(long j) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(FansclubStatisticMessage fansclubStatisticMessage) {
        if (fansclubStatisticMessage == null) {
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(ao aoVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    public void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public Animator startShowAnimation() {
        return null;
    }

    static /* synthetic */ long g(LiveRoomUserInfoWidget liveRoomUserInfoWidget) {
        long j = liveRoomUserInfoWidget.T;
        liveRoomUserInfoWidget.T = 1 + j;
        return j;
    }

    static /* synthetic */ long h(LiveRoomUserInfoWidget liveRoomUserInfoWidget) {
        long j = liveRoomUserInfoWidget.T;
        liveRoomUserInfoWidget.T = j - 1;
        return j;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        ImageView imageView;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1741164106:
                if (a2.equals("data_user_in_room")) {
                    c = 0;
                    break;
                }
                break;
            case 294674590:
                if (a2.equals("data_keyboard_status_douyin")) {
                    c = 1;
                    break;
                }
                break;
            case 506917167:
                if (a2.equals("data_login_event")) {
                    c = 2;
                    break;
                }
                break;
            case 687774237:
                if (a2.equals("data_anchor_total_user_count_str")) {
                    c = 3;
                    break;
                }
                break;
            case 1060055221:
                if (a2.equals("data_keyboard_status")) {
                    c = 4;
                    break;
                }
                break;
            case 1102839345:
                if (a2.equals("data_xt_followed_change")) {
                    c = 5;
                    break;
                }
                break;
            case 1247726949:
                if (a2.equals("data_current_room_ticket_count")) {
                    c = 6;
                    break;
                }
                break;
            case 2143307222:
                if (a2.equals("cmd_wanna_follow_anchor")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                Object b2 = dVar.b();
                if (ZeusTransformUtils.instanceOf(b2, User.class)) {
                    this.Z = (User) ZeusTransformUtils.preCheckCast(b2, User.class, "com.byted.broadcast.lite");
                }
                if (!ZeusTransformUtils.instanceOf(b2, User.class) || this.m) {
                    return;
                }
                A();
                if (this.Z.getFansClub() == null || this.Z.getFansClub().getData() == null || !TextUtils.equals(this.Z.getFansClub().getData().anchorId, this.l.getOwnerUserId())) {
                    return;
                }
                this.aa = true;
                this.ab = this.Z.getFansClub().getData().userFansClubStatus;
                return;
            case 1:
                UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case 2:
                if (((ab) ZeusTransformUtils.preCheckCast(dVar.b(), ab.class, "com.byted.broadcast.lite")).a) {
                    ((ac) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().b(this.l.getOwner().getId()).observeOn(AndroidSchedulers.mainThread()).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$sWBUhyesV7OeO3NFLoK2OPtM1tk
                        public final Object apply(Object obj) {
                            User a3;
                            a3 = LiveRoomUserInfoWidget.a((com.bytedance.android.live.network.response.b) obj);
                            return a3;
                        }
                    }).as(autoDispose()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$3IRX0Zn0TP3ABk7q1dW6oOvCSMM
                        public final void accept(Object obj) {
                            LiveRoomUserInfoWidget.this.b((User) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$eJnJAB0CRw6s8loUBOAwoLcGoE0
                        public final void accept(Object obj) {
                            LiveRoomUserInfoWidget.d((Throwable) obj);
                        }
                    });
                    return;
                }
                return;
            case 3:
                b((String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite"));
                return;
            case 4:
                this.p.setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case 5:
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(dVar.b(), Long.class, "com.byted.broadcast.lite")).longValue();
                this.T = longValue;
                this.I.setText(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_label, "string", "ttlive_fans_label"), com.bytedance.android.live.core.utils.j.g(longValue)));
                break;
            case 6:
                b(((Long) ZeusTransformUtils.preCheckCast(dVar.b(), Long.class, "com.byted.broadcast.lite")).longValue());
                return;
            case 7:
                break;
            default:
                return;
        }
        if (this.t.getVisibility() == 0 || ((imageView = this.w) != null && imageView.getVisibility() == 0)) {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(User user) throws Exception {
        if (isViewValid()) {
            User from = User.from(user);
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
            room.getOwner().setFollowInfo(from.getFollowInfo());
            if (from.isFollowingByRoomAuth(room.getRoomAuthStatus())) {
                this.s.setVisibility(8);
                b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
                D();
                a(2L);
                return;
            }
            if (this.V) {
                d();
                return;
            }
            b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
            c(0);
            this.C.setVisibility(8);
            this.G.setVisibility(0);
            this.s.setVisibility(0);
            this.y.setVisibility(8);
        }
    }

    public int getLayoutId() {
        int i2;
        String str;
        if (E()) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_user_info_broadcast, "layout", "ttlive_module_live_room_user_info_broadcast");
        }
        if (r.a(this.dataCenter)) {
            i2 = R.layout.ttlive_module_live_room_user_info_new_style;
            str = "ttlive_module_live_room_user_info_new_style";
        } else {
            i2 = R.layout.ttlive_module_live_room_user_info;
            str = "ttlive_module_live_room_user_info";
        }
        return ZeusTransformUtils.mapRes(i2, "layout", str);
    }

    public void a(Object... objArr) {
        this.p = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.q = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.ac = (ViewStub) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_follow_tip_container, "id", "fans_follow_tip_container")), ViewStub.class, "com.byted.broadcast.lite");
        this.r = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.name_layout, "id", "name_layout"));
        this.s = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow_layout, "id", "follow_layout"));
        this.t = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow"));
        this.u = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow_image, "id", "follow_image"));
        this.C = (ProgressBar) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.follow_progress, "id", "follow_progress")), ProgressBar.class, "com.byted.broadcast.lite");
        this.y = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans, "id", "fans"));
        this.z = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_image, "id", "fans_image")), ImageView.class, "com.byted.broadcast.lite");
        this.x = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_animator, "id", "media_follow_animator")), HSImageView.class, "com.byted.broadcast.lite");
        this.A = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_rank_list_layout, "id", "fans_rank_list_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.B = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_rank_list_background, "id", "fans_rank_list_background"));
        this.D = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite");
        this.E = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_ceremony_border, "id", "iv_ceremony_border")), HSImageView.class, "com.byted.broadcast.lite");
        this.F = (ImageView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.user_verify_label, "id", "user_verify_label")), ImageView.class, "com.byted.broadcast.lite");
        this.G = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.H = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number, "id", "ticket_number")), TextView.class, "com.byted.broadcast.lite");
        this.I = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_number, "id", "fans_number")), TextView.class, "com.byted.broadcast.lite");
        this.N = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number_new_style, "id", "ticket_number_new_style"));
        this.O = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number_left, "id", "ticket_number_left")), TextView.class, "com.byted.broadcast.lite");
        this.P = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number_right, "id", "ticket_number_right")), TextView.class, "com.byted.broadcast.lite");
        this.Q = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.user_no_beauty_label, "id", "user_no_beauty_label"));
        if (FollowMoveDownUtils.a.c() && this.ai) {
            UIUtils.updateLayoutMargin(this.p, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f), -3, -3, -3);
        }
        if (UIUtils.getScreenWidth(this.context) < 500) {
            this.G.setMaxWidth(100);
        }
        this.G.setMinWidth(d);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$O20DmV-SWKV-bGNawPs0Hfc-kIY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomUserInfoWidget.this.e(view);
            }
        };
        this.al = onClickListener;
        this.y.setOnClickListener(onClickListener);
        this.am = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$SEf7c_tKced9WvekOt1SggX5ji0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomUserInfoWidget.this.d(view);
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$wT49J7dlTM5CZ1Dd8YYxvLqPHNA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomUserInfoWidget.this.c(view);
            }
        };
        this.an = onClickListener2;
        RelativeLayout relativeLayout = this.A;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(onClickListener2);
        }
        this.J = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.dimen.ttlive_live_room_owner_head_size, "dimen", "ttlive_live_room_owner_head_size"));
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$puRgj7bYL2gOyV97M9R5JbBMWvQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomUserInfoWidget.this.b(view);
            }
        });
        if (this.ai) {
            l();
        }
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$eCTpiAqMcCqIz2Jmz9ilh2_nnHM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomUserInfoWidget.this.a(view);
            }
        });
        this.M = this.context.getSharedPreferences("feed_live_span", 0).getInt("span_count", 0) > 1 ? "live_small_picture" : "live_big_picture";
        if (r.a(this.dataCenter)) {
            this.q.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_layout_optimize_new_style, "drawable", "ttlive_bg_user_layout_optimize_new_style")));
            if (ZeusTransformUtils.instanceOf(this.r, MaxWidthLinearLayout.class)) {
                ((MaxWidthLinearLayout) ZeusTransformUtils.preCheckCast(this.r, MaxWidthLinearLayout.class, "com.byted.broadcast.lite")).setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 80.0f));
            }
        }
        AvatarAnimationController provideDiggAvatarAnimationController = ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideDiggAvatarAnimationController(new AvatarAnimationController.a() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$3-bT2kH8BhhqiAaN72pTVpYK-h0
            @Override // com.bytedance.android.livesdk.barrage.AvatarAnimationController.a
            public final FrameLayout provideContainer() {
                FrameLayout R;
                R = LiveRoomUserInfoWidget.this.R();
                return R;
            }
        });
        this.at = provideDiggAvatarAnimationController;
        provideDiggAvatarAnimationController.a(this.dataCenter);
        if (!this.ai) {
            HeartAnimationController provideDiggHeartAnimationController = ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideDiggHeartAnimationController(new HeartAnimationController.a() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.1
                @Override // com.bytedance.android.livesdk.barrage.HeartAnimationController.a
                public FrameLayout a() {
                    return (FrameLayout) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.digg_heart_animation_container, "id", "digg_heart_animation_container")), FrameLayout.class, "com.byted.broadcast.lite");
                }

                @Override // com.bytedance.android.livesdk.barrage.HeartAnimationController.a
                public View b() {
                    if (LiveRoomUserInfoWidget.this.aw != null) {
                        return LiveRoomUserInfoWidget.this.aw.a();
                    }
                    if (LiveRoomUserInfoWidget.this.I == null || LiveRoomUserInfoWidget.this.I.getVisibility() != 0) {
                        return (LiveRoomUserInfoWidget.this.N == null || LiveRoomUserInfoWidget.this.N.getVisibility() != 0) ? LiveRoomUserInfoWidget.this.H : LiveRoomUserInfoWidget.this.N;
                    }
                    return LiveRoomUserInfoWidget.this.I;
                }

                @Override // com.bytedance.android.livesdk.barrage.HeartAnimationController.a
                public View c() {
                    return LiveRoomUserInfoWidget.this.r;
                }
            });
            this.au = provideDiggHeartAnimationController;
            provideDiggHeartAnimationController.a(this.dataCenter);
            ThankAnimationController provideDiggThankAnimationController = ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideDiggThankAnimationController(new ThankAnimationController.a() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.8
                @Override // com.bytedance.android.livesdk.barrage.ThankAnimationController.a
                public FrameLayout a() {
                    return (FrameLayout) ZeusTransformUtils.preCheckCast(LiveRoomUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.digg_thank_container, "id", "digg_thank_container")), FrameLayout.class, "com.byted.broadcast.lite");
                }

                @Override // com.bytedance.android.livesdk.barrage.ThankAnimationController.a
                public View b() {
                    return LiveRoomUserInfoWidget.this.p;
                }
            });
            this.av = provideDiggThankAnimationController;
            provideDiggThankAnimationController.a(this.dataCenter);
        }
        this.as = new com.bytedance.android.livesdk.fansclub.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        a("fans_club_button");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_audience_open", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        a("fans_club_anima");
        HashMap hashMap = new HashMap();
        Room room = this.l;
        hashMap.put("anchor_id", room != null ? room.getOwnerUserId() : "");
        Room room2 = this.l;
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room2 != null ? String.valueOf(room2.getId()) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_anima_click", hashMap, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        a(FansService.FAN_RANK_LIST_REQUEST);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fansranklist_guideanimation_click", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.af = true;
        if (JoinFansGuideHelper.a.b() && w()) {
            this.dataCenter.a("data_user_follow_sate", 32);
        }
        this.W = true;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FrameLayout R() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.digg_avatar_animation_container, "id", "digg_avatar_animation_container")), FrameLayout.class, "com.byted.broadcast.lite");
    }

    private void f() {
        if (this.ai) {
            k();
            return;
        }
        try {
            this.s.setBackgroundDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void j() {
        ((TextView) ZeusTransformUtils.preCheckCast(this.t, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_random_cancel_text, "color", "ttlive_pk_random_cancel_text")));
        a(this.s, 40);
        a(this.y, 40);
        this.v = 40;
        if (this.ai) {
            c();
            return;
        }
        if (an.getResources().getBoolean(ZeusTransformUtils.mapRes(R.bool.ttlive_with_plus_prefix, "bool", "ttlive_with_plus_prefix"))) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.t, TextView.class, "com.byted.broadcast.lite")).setCompoundDrawablesWithIntrinsicBounds(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_follow_button_image_white_46, "drawable", "ttlive_follow_button_image_white_46")), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(this.t, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_normal_follow_btn_text, "color", "ttlive_normal_follow_btn_text")));
        a(this.s, 54);
        a(this.t, 42);
        a(this.r, 52);
        this.v = 54;
    }

    public void c() {
        if (FollowMoveDownUtils.a.d()) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.t, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        } else if (FollowMoveDownUtils.a.e()) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.t, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_random_cancel_text, "color", "ttlive_pk_random_cancel_text")));
        }
        if (FollowMoveDownUtils.a.c()) {
            a(this.s, 49);
            a(this.y, 49);
            a(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")), 49);
            a(findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")), 49);
            this.v = 49;
        }
    }

    private void k() {
        if (this.l.isMediaRoom() && FollowMoveDownUtils.a.c()) {
            this.s.setBackgroundResource(0);
            findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setAlpha(1.0f);
            findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setAlpha(0.0f);
            if (FollowMoveDownUtils.a.d()) {
                ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")), ImageView.class, "com.byted.broadcast.lite")).setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
                return;
            } else {
                if (FollowMoveDownUtils.a.e()) {
                    ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")), ImageView.class, "com.byted.broadcast.lite")).setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_transparent, "drawable", "ttlive_bg_live_follow_transparent")));
                    return;
                }
                return;
            }
        }
        try {
            if (FollowMoveDownUtils.a.d()) {
                this.s.setBackgroundDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
            } else if (FollowMoveDownUtils.a.e()) {
                this.s.setBackgroundDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_transparent, "drawable", "ttlive_bg_live_follow_transparent")));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void l() {
        UIUtils.setViewVisibility(this.H, 8);
        View view = this.N;
        if (view != null) {
            view.setVisibility(8);
        }
        UIUtils.setViewVisibility(this.I, 8);
    }

    private void a(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i2);
        view.setLayoutParams(layoutParams);
    }

    public void b(Object... objArr) {
        int i2;
        String str;
        Room room;
        Room room2 = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.l = room2;
        this.ay = room2.anchorTabType;
        this.m = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.U = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        C();
        this.ai = FollowMoveDownUtils.a.a() && !this.m && this.U;
        this.o = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.k = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_center"), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        this.K = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite");
        RoomAuthStatus roomAuthStatus = this.l.getRoomAuthStatus();
        this.n = roomAuthStatus != null && roomAuthStatus.useHostInfo == 1;
        if (!this.m && !this.U) {
            this.q.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_layout_land, "drawable", "ttlive_bg_user_layout_land")));
        } else if (!E() && r.a(this.dataCenter)) {
            this.q.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_layout_optimize_new_style, "drawable", "ttlive_bg_user_layout_optimize_new_style")));
        } else {
            this.q.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_layout, "drawable", "ttlive_bg_user_layout")));
        }
        this.y.setVisibility(8);
        this.s.setVisibility(0);
        this.contentView.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$QtJU52x7ofVQdBQhNAWmUqznzEY
            @Override // java.lang.Runnable
            public final void run() {
                LiveRoomUserInfoWidget.this.Q();
            }
        });
        if (this.Q != null) {
            if (this.l.isUnusedEffect()) {
                this.Q.setVisibility(0);
                com.bytedance.android.livesdk.log.h.a().a("no_beauty_icon_show", new Object[]{Room.class});
            } else {
                this.Q.setVisibility(8);
            }
        }
        this.t.setVisibility(0);
        View view = this.y;
        if (this.m) {
            i2 = R.string.ttlive_live_fans_desc;
            str = "ttlive_live_fans_desc";
        } else {
            i2 = R.string.ttlive_live_fans_club_join;
            str = "ttlive_live_fans_club_join";
        }
        LiveAccessibilityHelper.a(view, an.a(ZeusTransformUtils.mapRes(i2, "string", str)));
        f();
        j();
        this.C.setVisibility(8);
        if (!this.m) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("anchor_id", this.l.getOwnerUserId());
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, this.l.getIdStr());
                hashMap.put("rank_type", new String[]{"money", "fans", "nothing", "room_money"}[3]);
                TTLiveSDKContext.getHostService().d().logV3("livesdk_live_room_info", hashMap);
            } catch (Exception e2) {
                Logger.throwException(e2);
            }
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).setLiveContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Room room3 = this.l;
        if (room3 != null) {
            a(room3.getOwnerUserId(), this.l.getOwnerUnionId());
        }
        this.as.a2((b.a) this);
        if (this.m) {
            b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
            this.s.setVisibility(8);
            D();
        }
        q();
        if (this.I != null) {
            this.T = n();
            this.I.setText(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_label, "string", "ttlive_fans_label"), com.bytedance.android.live.core.utils.j.g(this.T)));
        }
        if (this.m) {
            this.j.add(((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.broadcast.api.model.l.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$0QEjja2vGuszxEf2eqpyyyfwUGw
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.this.a((com.bytedance.android.live.broadcast.api.model.l) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$0SJfUHTJowijHnn7eg1pGVWOgOQ
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.c((Throwable) obj);
                }
            }));
            a(10L);
        } else {
            this.j.add(this.k.i().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$2hskvKG6Q1jHUIhk2wMSMbQrP_A
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.this.a((com.bytedance.android.live.base.model.user.l) obj);
                }
            }));
            this.j.add(this.k.c(this.l.getOwner().getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$WzklKv3JRfhXBGy14bmG-QiSz7w
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.this.b((FollowPair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                public final void accept(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            }));
            this.j.add(((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(x.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$F2UXzDL32tS2rI97MsmXZGOhhds
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.this.a((x) obj);
                }
            }));
            if (this.l.getOwner() != null && this.l.getOwner().isFollowingByRoomAuth(this.l.mRoomAuthStatus)) {
                a(2L);
            }
        }
        p();
        this.L = new WeakHandler(this.context.getMainLooper(), this);
        this.Y = com.bytedance.ies.e.a.a(this.context, "live_fans_club_tips");
        this.dataCenter.b("data_login_event", this).b("data_keyboard_status", this).b("data_keyboard_status_douyin", this).a("data_user_in_room", this).a("cmd_dismiss_dialog_end", this).a("data_xt_followed_change", this).a("cmd_wanna_follow_anchor", this);
        if (!this.m) {
            this.j.add(this.k.c(this.l.getOwner().getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<FollowPair>() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.9
                public /* synthetic */ void accept(Object obj) throws Exception {
                    a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
                }

                public void a(FollowPair followPair) {
                    if (LiveRoomUserInfoWidget.this.I != null) {
                        if (followPair != null && (followPair.getFollowStatus() == 1 || followPair.getFollowStatus() == 2)) {
                            LiveRoomUserInfoWidget.g(LiveRoomUserInfoWidget.this);
                        } else if (followPair != null && followPair.getFollowStatus() == 0) {
                            LiveRoomUserInfoWidget.h(LiveRoomUserInfoWidget.this);
                        }
                        LiveRoomUserInfoWidget.this.I.setText(LiveRoomUserInfoWidget.this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_label, "string", "ttlive_fans_label"), com.bytedance.android.live.core.utils.j.g(LiveRoomUserInfoWidget.this.T)));
                    }
                }
            }, com.bytedance.android.live.core.rxutils.j.b()));
        }
        this.at.b();
        if (!this.ai) {
            this.au.b();
            this.av.b();
        }
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null && (room = this.l) != null) {
            this.ax = new AvatarBorderController(dVar, room.getOwnerUserId(), new Function1() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$p1YJVsJZyUtD7cSSBbDUWw84eKw
                public final Object invoke(Object obj) {
                    kotlin.ab b2;
                    b2 = LiveRoomUserInfoWidget.this.b((ImageModel) obj);
                    return b2;
                }
            });
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.rank.model.j.class).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$6Tr0EmDFk22ePvLufT0zHBKXt5A
            public final void accept(Object obj) {
                LiveRoomUserInfoWidget.this.a((com.bytedance.android.livesdk.rank.model.j) obj);
            }
        });
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            a(LandscapeRootViewChangeEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$KDaxNDRj-32lSxAcC9IwF-9oi8I
                public final void accept(Object obj) {
                    LiveRoomUserInfoWidget.this.a((LandscapeRootViewChangeEvent) obj);
                }
            });
        }
        F();
        G();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        this.D.getLocationOnScreen(new int[2]);
        float a2 = !this.U ? an.a(60.0f) : 0.0f;
        AvatarAnimationController avatarAnimationController = this.at;
        if (avatarAnimationController != null) {
            avatarAnimationController.a(new PointF(r0[0] - a2, r0[1]), this.D.getMeasuredWidth(), this.D.getMeasuredHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.broadcast.api.model.l lVar) throws Exception {
        if (this.Q == null) {
            return;
        }
        if (lVar.a()) {
            this.Q.setVisibility(0);
            com.bytedance.android.livesdk.log.h.a().a("no_beauty_icon_show", new Object[]{Room.class});
        } else {
            this.Q.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
        com.bytedance.android.live.core.b.a.b(b, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        if (!isViewValid() || this.k.d()) {
            return;
        }
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(FollowPair followPair) throws Exception {
        if (isViewValid()) {
            if (this.s.getVisibility() == 8 && followPair != null && followPair.getFollowStatus() == 0) {
                Object onFollowStatusChange = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).onFollowStatusChange();
                if (ZeusTransformUtils.instanceOf(onFollowStatusChange, PublishSubject.class)) {
                    ((PublishSubject) ZeusTransformUtils.preCheckCast(onFollowStatusChange, PublishSubject.class, "com.byted.broadcast.lite")).onNext(false);
                }
            } else if (this.s.getVisibility() == 0 && followPair != null && followPair.getFollowStatus() != 0) {
                Object onFollowStatusChange2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).onFollowStatusChange();
                if (ZeusTransformUtils.instanceOf(onFollowStatusChange2, PublishSubject.class)) {
                    ((PublishSubject) ZeusTransformUtils.preCheckCast(onFollowStatusChange2, PublishSubject.class, "com.byted.broadcast.lite")).onNext(true);
                }
            }
            a(followPair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(x xVar) throws Exception {
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).insertFakeFanClubPushMessage(this.l.getId(), xVar.a(), TextUtils.isEmpty(xVar.b()) ? "join_fans_club" : xVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ kotlin.ab b(ImageModel imageModel) {
        a(imageModel);
        return kotlin.ab.a;
    }

    private void m() {
        if (this.m) {
            return;
        }
        if (this.U && FollowMoveDownUtils.a.c() && this.l.isMediaRoom()) {
            this.y.setVisibility(8);
            if (this.l.getOwner() != null) {
                findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setVisibility(0);
                findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setVisibility(0);
                if (this.l.getOwner().isFollowingByRoomAuth(this.l.mRoomAuthStatus)) {
                    this.t.setVisibility(8);
                    findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setAlpha(0.0f);
                    findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setAlpha(1.0f);
                    findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")).setAlpha(1.0f);
                    findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")).setVisibility(0);
                    return;
                }
                this.t.setVisibility(0);
                findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setAlpha(1.0f);
                findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setAlpha(0.0f);
                findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")).setVisibility(8);
                return;
            }
            return;
        }
        findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setVisibility(8);
        findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setVisibility(8);
        findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")).setVisibility(8);
    }

    private long n() {
        Room room = this.l;
        if (room == null || room.getOwner() == null || this.l.getOwner().getFollowInfo() == null) {
            return 0L;
        }
        return this.l.getOwner().getFollowInfo().getFollowerCount();
    }

    public void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        if (this.U || this.contentView == null) {
            return;
        }
        this.containerView.setClipChildren(false);
        this.containerView.setClipToPadding(false);
        UIUtils.updateLayoutMargin(this.contentView, an.a(2.0f), -3, -3, -3);
        this.contentView.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$puD-h1Mq50immWpGnbrn8rONfdo
            @Override // java.lang.Runnable
            public final void run() {
                LiveRoomUserInfoWidget.this.P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        this.D.getLocationOnScreen(new int[2]);
        float a2 = com.bytedance.android.livesdk.utils.b.a.a(this.U) ? an.a(12.0f) : 0.0f;
        AvatarAnimationController avatarAnimationController = this.at;
        if (avatarAnimationController != null) {
            avatarAnimationController.a(new PointF(r0[0] - a2, r0[1]), this.D.getMeasuredWidth(), this.D.getMeasuredHeight());
        }
    }

    public void a(com.bytedance.android.livesdk.rank.model.j jVar) {
        z();
    }

    private <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    private void b(int i2) {
        ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = i2;
            this.r.setLayoutParams(layoutParams);
        }
    }

    public void a_() {
        TextView textView;
        if (!this.ai) {
            this.av.c();
            this.au.c();
        }
        this.av.c();
        this.au.c();
        this.at.c();
        AvatarBorderController avatarBorderController = this.ax;
        if (avatarBorderController != null) {
            avatarBorderController.a();
            this.ax = null;
        }
        LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
        if (liveRoomUserInfoFansWidget != null) {
            liveRoomUserInfoFansWidget.a_();
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.a_();
            this.ak = null;
        }
        this.ag = false;
        this.ah = false;
        View view = this.Q;
        if (view != null) {
            view.setVisibility(8);
        }
        DiggCountFlipperLayoutController diggCountFlipperLayoutController = this.aw;
        if (diggCountFlipperLayoutController != null) {
            diggCountFlipperLayoutController.c();
            this.aw = null;
        }
        this.j.clear();
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        this.R = 0L;
        this.S = 0L;
        this.T = 0L;
        this.V = false;
        this.Z = null;
        List<Animator> list = this.ae;
        if (list != null) {
            Iterator<Animator> it = list.iterator();
            while (it.hasNext()) {
                ((Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, "com.byted.broadcast.lite")).cancel();
            }
        }
        WeakHandler weakHandler = this.L;
        if (weakHandler != null) {
            weakHandler.removeCallbacksAndMessages((Object) null);
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).setLiveContext((Context) null);
        try {
            if (this.D != null && this.contentView.getParent() == null) {
                if (this.D.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")) != null) {
                    a("updateUserInfo unload", (User) ZeusTransformUtils.preCheckCast(this.D.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request")), User.class, "com.byted.broadcast.lite"));
                }
                this.D.setImageDrawable((Drawable) null);
                this.D.setBackgroundDrawable((Drawable) null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.as.detachView();
        if (this.aB == null || (textView = this.G) == null) {
            return;
        }
        textView.getLayoutParams().height = this.aB.height;
        UIUtils.updateLayoutMargin(this.G, this.aB.leftMargin, this.aB.topMargin, this.aB.rightMargin, this.aB.bottomMargin);
        this.aB = null;
    }

    public void q_() {
        if (!this.ai) {
            this.av.d();
            this.au.d();
        }
        DiggCountFlipperLayoutController diggCountFlipperLayoutController = this.aw;
        if (diggCountFlipperLayoutController != null) {
            diggCountFlipperLayoutController.d();
        }
        this.av.d();
        this.au.d();
        this.at.d();
    }

    public void d() {
        if (isViewValid()) {
            if (!TTLiveSDKContext.getHostService().g().d()) {
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "live_detail");
                bundle.putString("action_type", "follow");
                bundle.putString("source", "live");
                bundle.putString("v1_source", "follow");
                this.V = true;
                TTLiveSDKContext.getHostService().g().a(this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
                return;
            }
            if (this.K != null) {
                TTLiveSDKContext.getHostService().c().checkAndShowGuide(this.K, "live", ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_push_dialog_tips_live, "string", "ttlive_push_dialog_tips_live")));
            }
            final User owner = this.l.getOwner();
            IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
            iInternalFollowTool.makeFollowByRoom(this.context, this.l, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$dzdmodO2-XxLW-4sAmhWj_fz3DE
                public final Object invoke(Object obj) {
                    com.bytedance.android.livesdk.user.b a2;
                    a2 = LiveRoomUserInfoWidget.this.a(owner, (Boolean) obj);
                    return a2;
                }
            }).observeOn(AndroidSchedulers.mainThread()).compose(getAutoUnbindTransformer()).subscribe(new io.reactivex.Observer<FollowPair>(this, iInternalFollowTool) { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.10
                final /* synthetic */ IInternalFollowTool a;
                final /* synthetic */ LiveRoomUserInfoWidget b;

                public void onComplete() {
                }

                public void onSubscribe(Disposable disposable) {
                }

                {
                    IInternalFollowTool iInternalFollowTool2 = (IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = iInternalFollowTool2;
                }

                public /* synthetic */ void onNext(Object obj) {
                    a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
                }

                public void a(FollowPair followPair) {
                    this.a.showToastWithFollowStateSyncCheck(this.b.context, this.b.l, followPair);
                    this.b.a(followPair);
                }

                public void onError(Throwable th) {
                    if (this.b.isViewValid()) {
                        this.b.c(0);
                        this.b.C.setVisibility(8);
                        o.a(this.b.context, th);
                    }
                }
            });
            c(8);
            a(2L);
            if (this.ag && (JoinFansGuideHelper.a.a() || (JoinFansGuideHelper.a.b() && w()))) {
                this.s.setVisibility(4);
            } else {
                this.C.setVisibility(0);
            }
            a(owner);
            if (this.dataCenter != null) {
                this.dataCenter.a("cmd_wanna_follow_anchor", new bf());
            }
            com.bytedance.android.livesdk.log.model.a(this.dataCenter, "follow", this.l.getOwnerUserId(), String.valueOf(this.l.getId()));
            if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.l.getId()))) {
                com.bytedance.android.livesdk.log.model.a(this.dataCenter, "draw_ad", "click", this.l.getOwnerUserId(), String.valueOf(this.l.getId()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.b a(User user, Boolean bool) {
        return ((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.o().a(user.getId()), b.a.class, "com.byted.broadcast.lite")).c(this.l.getRequestId()), e.b.class, "com.byted.broadcast.lite")).d(this.o), e.b.class, "com.byted.broadcast.lite")).e("live"), e.b.class, "com.byted.broadcast.lite")).a(this.l.getId()), e.b.class, "com.byted.broadcast.lite")).a(this.K), e.b.class, "com.byted.broadcast.lite")).f("live_detail"), e.b.class, "com.byted.broadcast.lite")).g("follow"), e.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), e.b.class, "com.byted.broadcast.lite")).d();
    }

    private void a(User user) {
        if (!FollowMoveDownUtils.a.a() || this.W) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("growth_deepevent", String.valueOf(1));
                hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("live_type", ar.a.a(this.l.getStreamType()));
                hashMap.putAll(ar.a.a(this.l));
                if (this.l.getAutoCover() != 0) {
                    hashMap.put("cover_type", this.l.getAutoCover() == 1 ? "autocover" : "other");
                }
                if (FollowMoveDownUtils.a.c()) {
                    hashMap.put("request_page", "left_bottom");
                }
                com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", hashMap, new Object[]{p.class, new com.bytedance.android.livesdk.u.c.e("live", user.getId()), new s().b("live_interact").a("live_detail"), Room.class, u.class, com.bytedance.android.livesdk.log.model.j.a()});
                this.W = false;
            } catch (Exception e2) {
                Logger.e(b, e2.toString());
            }
        }
    }

    private void o() {
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.l.getOwner().getId());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_ANCHOR_AVATAR;
        userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
        com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
    }

    private void a(ImageModel imageModel) {
        HSImageView hSImageView = this.E;
        if (hSImageView == null) {
            return;
        }
        if (imageModel != null) {
            com.bytedance.android.live.core.utils.x.b(hSImageView, imageModel);
        } else {
            hSImageView.setImageDrawable((Drawable) null);
        }
    }

    private void p() {
        if (isViewValid()) {
            User owner = this.l.getOwner();
            a("updateUserInfo load", owner);
            if (owner != null) {
                this.D.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_image_request, "id", "ttlive_tag_image_request"), owner);
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.D, owner.getAvatarThumbByRoomAuth(this.l.mRoomAuthStatus), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"), new z.a() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.11
                    public void a(ImageModel imageModel) {
                        com.bytedance.android.live.core.b.a.e("updateUserInfo image start", imageModel == null ? "null" : imageModel.toString());
                    }

                    public void a(ImageModel imageModel, int i2, int i3, boolean z) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(imageModel == null ? "null" : imageModel.toString());
                        sb.append(" width ");
                        sb.append(i2);
                        sb.append(" height ");
                        sb.append(i3);
                        com.bytedance.android.live.core.b.a.e("updateUserInfo image success", sb.toString());
                    }

                    public void a(ImageModel imageModel, Exception exc) {
                        com.bytedance.android.live.core.b.a.b("updateUserInfo image failed", imageModel == null ? "null" : imageModel.toString(), exc);
                    }
                });
                UIUtils.setViewVisibility(this.F, 8);
                com.bytedance.android.live.base.model.user.d border = owner.getBorder();
                if (border != null) {
                    a(border.a());
                } else {
                    a((ImageModel) null);
                }
                this.G.setText(owner.getRealNickNameByRoomAuth(this.l.mRoomAuthStatus));
                if (owner.isFollowingByRoomAuth(this.l.mRoomAuthStatus)) {
                    this.s.setVisibility(8);
                    if (this.l.isMediaRoom()) {
                        this.s.setVisibility(0);
                    }
                    if (JoinFansGuideHelper.a.a() || (JoinFansGuideHelper.a.b() && w())) {
                        this.y.setVisibility(4);
                    } else {
                        D();
                    }
                }
                if (TextUtils.equals(TTLiveSDKContext.getHostService().g().b(), owner.getId())) {
                    this.s.setVisibility(8);
                }
            }
        }
    }

    private void a(String str, User user) {
        String str2 = "null";
        String str3 = str2;
        if (user != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("{\"uri\":");
            sb.append("\"");
            sb.append(user.getAvatarThumb() != null ? user.getAvatarThumbByRoomAuth(this.l.mRoomAuthStatus).toString() : "");
            sb.append("\"");
            sb.append(",");
            sb.append("\"anchor_id\":");
            sb.append("\"");
            sb.append(user.getId());
            sb.append("\"");
            sb.append(",");
            sb.append("\"name\":");
            sb.append("\"");
            sb.append(user.getRealNickNameByRoomAuth(this.l.mRoomAuthStatus));
            sb.append("\"");
            sb.append(",");
            sb.append("\"mUserHead visible\":");
            sb.append("\"");
            HSImageView hSImageView = this.D;
            Object obj = str2;
            if (hSImageView != null) {
                obj = Integer.valueOf(hSImageView.getVisibility());
            }
            sb.append(obj);
            sb.append("\"");
            sb.append("\"}");
            str3 = sb.toString();
        }
        com.bytedance.android.live.core.b.a.e(str, str3);
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
        if (com.bytedance.android.livesdk.floatwindow.g.b("msg_view") != null) {
        }
    }

    private void q() {
        if (!isViewValid() || this.H == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FollowPair followPair) {
        if (isViewValid()) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
            room.getOwner().setFollowStatus(followPair.getFollowStatus());
            if (followPair.isSyncFollow() && room.getOwner().getHostInfo() != null && room.getOwner().getHostInfo().getFollowInfo() != null) {
                room.getOwner().getHostInfo().getFollowInfo().setFollowStatus(followPair.getFollowStatus());
            }
            if (!room.getOwner().isFollowingByRoomAuth(room.mRoomAuthStatus)) {
                x();
            } else {
                y();
            }
        }
    }

    public void e() {
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(this.c).a(new com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f>() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.12
            public /* synthetic */ void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable) {
                a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
            }

            public void a(String str, @Nullable com.facebook.imagepipeline.g.f fVar, @Nullable Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                    ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a(new com.facebook.fresco.animation.b.c() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.12.1
                        public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                            LiveRoomUserInfoWidget.this.x.setVisibility(8);
                        }
                    });
                }
            }
        }), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.x.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(q.b.g);
        this.x.setController(j);
        this.x.setVisibility(0);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")), ImageView.class, "com.byted.broadcast.lite");
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")), TextView.class, "com.byted.broadcast.lite");
        textView.setAlpha(0.0f);
        textView.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        ofFloat2.setDuration(150L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        ofFloat3.setDuration(150L);
        ofFloat3.setStartDelay(1000L);
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        animatorSet.start();
    }

    private void x() {
        if (FollowMoveDownUtils.a.c() && this.l.isMediaRoom()) {
            findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_bg, "id", "media_normal_bg")).setAlpha(1.0f);
            findViewById(ZeusTransformUtils.mapRes(R.id.media_success_bg, "id", "media_success_bg")).setAlpha(0.0f);
            findViewById(ZeusTransformUtils.mapRes(R.id.media_already_follow, "id", "media_already_follow")).setVisibility(8);
            this.s.setVisibility(0);
            this.t.setVisibility(0);
            return;
        }
        a(false);
        this.s.setVisibility(0);
        c(0);
        this.C.setVisibility(8);
        b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
        this.y.setVisibility(8);
        LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
        if (liveRoomUserInfoFansWidget != null) {
            liveRoomUserInfoFansWidget.l();
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.j();
        }
    }

    private void y() {
        boolean z;
        FansClubData fansClubData;
        if (FollowMoveDownUtils.a.c() && this.l.isMediaRoom()) {
            this.C.setVisibility(8);
            this.t.setVisibility(8);
            e();
            return;
        }
        a(true);
        this.G.setMaxWidth((int) UIUtils.dip2Px(this.context, 120.0f));
        c(0);
        this.s.setVisibility(8);
        this.C.setVisibility(8);
        b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        D();
        if (user != null && user.getFansClub() != null) {
            if (FansClubData.isValid(user.getFansClub().getData())) {
                fansClubData = user.getFansClub().getData();
            } else {
                fansClubData = user.getFansClub().getPreferData() != null ? (FansClubData) ZeusTransformUtils.preCheckCast(user.getFansClub().getPreferData().get(1), FansClubData.class, "com.byted.broadcast.lite") : null;
            }
            if (FansClubData.isValid(fansClubData) && fansClubData.level > 0) {
                z = false;
                if (!z && this.af && B()) {
                    b(true);
                    this.af = false;
                    return;
                }
                return;
            }
        }
        z = true;
        if (!z) {
        }
    }

    private void a(boolean z) {
        if (this.ai) {
            return;
        }
        if (z) {
            a(this.r, 80);
            this.G.setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 80.0f));
        } else {
            a(this.r, 66);
            this.G.setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 66.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i2) {
        UIUtils.setViewVisibility(this.t, i2);
    }

    private void b(boolean z) {
        ViewStub viewStub;
        if (JoinFansGuideHelper.a.b() && w()) {
            LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
            if (liveRoomUserInfoFansWidgetV2 != null) {
                liveRoomUserInfoFansWidgetV2.a(this.r, this.t);
                return;
            }
            return;
        }
        if (JoinFansGuideHelper.a.a()) {
            LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
            if (liveRoomUserInfoFansWidget != null) {
                liveRoomUserInfoFansWidget.a(this.r, this.t);
                return;
            }
            return;
        }
        if (this.ae == null) {
            this.ae = new ArrayList();
        }
        this.y.setAlpha(0.0f);
        UIUtils.setViewVisibility(this.ad, 0);
        if (this.ad == null && (viewStub = this.ac) != null) {
            this.ad = viewStub.inflate();
        }
        ViewGroup.LayoutParams layoutParams = this.ad.getLayoutParams();
        layoutParams.width = this.q.getWidth();
        this.ad.setLayoutParams(layoutParams);
        this.ad.setOnClickListener(this.am);
        final View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.fans_follow_tip_layout, "id", "fans_follow_tip_layout"));
        UIUtils.setViewVisibility(findViewById, 0);
        UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_tips_desc_new, "id", "fans_club_tips_desc_new")), TextView.class, "com.byted.broadcast.lite"), 0);
        final int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 82.0f);
        final int width = this.s.getWidth();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                View view = findViewById;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    int i2 = dip2Px;
                    layoutParams2.width = (int) (((i2 - r2) * floatValue) + width);
                    findViewById.setLayoutParams(layoutParams2);
                    findViewById.setAlpha(floatValue);
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setStartDelay(!z ? 4000L : 1500L);
        ofFloat2.setDuration(500L);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                View view = findViewById;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    int i2 = dip2Px;
                    layoutParams2.width = (int) (((i2 - r2) * floatValue) + width);
                    findViewById.setLayoutParams(layoutParams2);
                    findViewById.setAlpha(floatValue);
                    if (LiveRoomUserInfoWidget.this.y != null) {
                        LiveRoomUserInfoWidget.this.y.setAlpha(1.0f - floatValue);
                    }
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(LiveRoomUserInfoWidget.this.ad, 8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                UIUtils.setViewVisibility(LiveRoomUserInfoWidget.this.ad, 8);
                LiveRoomUserInfoWidget.this.y.setAlpha(1.0f);
                LiveRoomUserInfoWidget.this.r.setAlpha(1.0f);
            }
        });
        animatorSet.playSequentially(ofFloat, ofFloat2);
        animatorSet.start();
        HashMap hashMap = new HashMap();
        Room room = this.l;
        hashMap.put("anchor_id", room != null ? room.getOwnerUserId() : "");
        Room room2 = this.l;
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room2 != null ? String.valueOf(room2.getId()) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_anima_show", hashMap, new Object[0]);
        this.ae.add(animatorSet);
    }

    private void a(final String str) {
        this.dataCenter.a("cmd_show_fans_club_dialog", new com.bytedance.android.livesdk.chatroom.model.j());
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        ((ac) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().a(a2.getId(), a2.getUnionId(), this.l.getId(), this.l.getOwnerUserId(), this.l.getOwnerUnionId()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$YqobpqPd0nIWVlzCIitqjEqx3Ks
            public final void accept(Object obj) {
                LiveRoomUserInfoWidget.this.a(str, (com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$LiveRoomUserInfoWidget$4j4xCZIA3P2bLlQdvQCQh55zL-U
            public final void accept(Object obj) {
                LiveRoomUserInfoWidget.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, com.bytedance.android.live.network.response.b bVar) throws Exception {
        String str2;
        User user = (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
        this.Z = user;
        if (user.getFansClub() != null && this.Z.getFansClub().getData() != null && TextUtils.equals(this.Z.getFansClub().getData().anchorId, this.l.getOwnerUserId())) {
            this.aa = true;
            this.ab = this.Z.getFansClub().getData().userFansClubStatus;
        } else {
            this.aa = false;
        }
        if (this.l == null || this.dataCenter == null) {
            return;
        }
        if (str.equals(FansService.FAN_RANK_LIST_REQUEST)) {
            str2 = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.FANS_GROUP_RANK_LIST_URL.getValue(), String.class, "com.byted.broadcast.lite");
        } else if (this.m) {
            str2 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_anchor_url", LiveSettingKeys.LIVE_FANS_GROUP_ANCHOR_URL.getValue()), String.class, "com.byted.broadcast.lite");
        } else {
            str2 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_audience_url", LiveSettingKeys.LIVE_FANS_GROUP_URL.getValue()), String.class, "com.byted.broadcast.lite");
        }
        Uri parse = Uri.parse(str2);
        boolean b2 = com.bytedance.android.live.network.impl.utils.f.a().b();
        String str3 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        if (b2) {
            parse = parse.buildUpon().appendQueryParameter("from_mock_room", IHostAction.IBeautyValueChangeService.GENDER_FEMALE).build();
        }
        if (str.equals(FansService.FAN_RANK_LIST_REQUEST)) {
            parse = parse.buildUpon().appendQueryParameter("isAnchor", this.m ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE).build();
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).showFansEntranceDialogForDH(this.context, parse.toString(), this.l.getId(), this.l.getOwnerUserId(), this.aa, this.U, str, this.o, "top", com.bytedance.android.livesdk.utils.r.f(this.dataCenter));
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.l.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.l.getId()));
        if (!this.aa) {
            str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_fans", str3);
        hashMap.put("fans_status", String.valueOf(this.ab));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_entrance_click", hashMap, new Object[0]);
    }

    private void z() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List urls;
        if (isViewValid()) {
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                t tVar = (t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite");
                String str7 = "";
                String str8 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                String str9 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                com.bytedance.android.livesdk.log.k.a(str8, str9, hashMap);
                String str10 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
                String str11 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_method"), String.class, "com.byted.broadcast.lite");
                String str12 = (TextUtils.isEmpty(str10) && tVar.a().containsKey("enter_from_merge") && (str10 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) ? "" : str10;
                String str13 = (TextUtils.isEmpty(str11) && tVar.a().containsKey("enter_method") && (str11 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_method"), String.class, "com.byted.broadcast.lite")) == null) ? "" : str11;
                if (this.m) {
                    str = com.bytedance.android.livesdk.fansclub.c.c;
                } else if (this.ar) {
                    str = com.bytedance.android.livesdk.fansclub.c.b;
                } else {
                    str = com.bytedance.android.livesdk.fansclub.c.a;
                }
                String str14 = str;
                ImageModel avatarThumbByRoomAuth = this.l.getOwner().getAvatarThumbByRoomAuth(this.l.mRoomAuthStatus);
                String str15 = (avatarThumbByRoomAuth == null || (urls = avatarThumbByRoomAuth.getUrls()) == null || urls.size() <= 0) ? "" : (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
                if (ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.log.filter.y.class)) {
                    HashMap hashMap2 = new HashMap();
                    a3.a(hashMap2);
                    if (!hashMap2.containsKey(DefaultLivePlayerActivity.LOG_PB) || (str5 = (String) ZeusTransformUtils.preCheckCast(hashMap2.get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite")) == null) {
                        str5 = "";
                    }
                    if (!hashMap2.containsKey("request_id") || (str6 = (String) ZeusTransformUtils.preCheckCast(hashMap2.get("request_id"), String.class, "com.byted.broadcast.lite")) == null || str6.contains("\"")) {
                        str2 = "";
                        str7 = str5;
                    } else {
                        str7 = str5;
                        str2 = str6;
                    }
                } else {
                    str2 = "";
                }
                try {
                    str15 = URLEncoder.encode(str15, "utf-8");
                    str4 = URLEncoder.encode(str7, "utf-8");
                    str3 = str15;
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                    str3 = str15;
                    str4 = str7;
                }
                ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite")).showFansEntranceDialogForXT(this.context, str14, this.l.getId(), this.l.getOwnerUserId(), this.U, this.m, this.aq, this.l.getOwner().getRealNickNameByRoomAuth(this.l.mRoomAuthStatus), this.ap, this.ar, this.ao, str3, str12, str13, str4, str2, (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_action_type"), String.class, "com.byted.broadcast.lite"));
                HashMap hashMap3 = new HashMap();
                hashMap3.put("anchor_id", this.l.getOwnerUserId());
                hashMap3.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.l.getId()));
                hashMap3.put("is_fans", this.aa ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_entrance_click", hashMap3, new Object[0]);
            }
        }
    }

    private void A() {
        User user;
        if (this.m || (user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite")) == null || !com.bytedance.android.livesdk.chatroom.utils.c.a(this.l, user)) {
            return;
        }
        b(false);
    }

    private boolean B() {
        String id = this.l.getOwner().getId();
        if (this.Y.a(id, 0) == 1 || this.y == null) {
            return false;
        }
        this.Y.b(id, 1);
        return true;
    }

    private void a(String str, String str2) {
        this.j.add(((LiveFansClubApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(LiveFansClubApi.class), LiveFansClubApi.class, "com.byted.broadcast.lite")).queryFansClubMe(str, str2).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.fansclub.a>>() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.5
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.fansclub.a> dVar) throws Exception {
                if (dVar == null || dVar.data == null) {
                    return;
                }
                if (!TextUtils.isEmpty(((com.bytedance.android.livesdk.fansclub.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.fansclub.a.class, "com.byted.broadcast.lite")).a())) {
                    LiveRoomUserInfoWidget.this.X = ((com.bytedance.android.livesdk.fansclub.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.fansclub.a.class, "com.byted.broadcast.lite")).a();
                    if (LiveRoomUserInfoWidget.this.m) {
                        LiveRoomUserInfoWidget.this.dataCenter.a("data_fans_club_anchor_url", LiveRoomUserInfoWidget.this.X);
                    } else {
                        LiveRoomUserInfoWidget.this.dataCenter.a("data_fans_club_audience_url", LiveRoomUserInfoWidget.this.X);
                    }
                }
                if (LiveRoomUserInfoWidget.this.m) {
                    return;
                }
                LiveRoomUserInfoWidget.this.a(com.bytedance.android.livesdk.fansclub.h.a(((com.bytedance.android.livesdk.fansclub.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.fansclub.a.class, "com.byted.broadcast.lite")).b()));
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.6
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                LiveRoomUserInfoWidget.this.a((FansClubData) null);
            }
        }));
    }

    private boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        return room != null && room.isMediaRoom() && booleanValue;
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(com.bytedance.android.livesdk.message.model.an anVar) {
        User user;
        User user2 = anVar.c;
        if (TTLiveSDKContext.getHostService().g().d()) {
            com.bytedance.android.live.base.model.user.h a2 = TTLiveSDKContext.getHostService().g().a();
            if (user2 == null || a2 == null) {
                return;
            }
            if (TextUtils.equals(a2.getId(), user2.getId())) {
                this.aa = true;
                this.ab = 1;
            }
            if (TextUtils.equals(a2.getId(), user2.getId()) && this.l.getOwner() != null && !this.l.getOwner().isFollowingByRoomAuth(this.l.mRoomAuthStatus)) {
                this.ag = true;
                d();
            }
            if (FansService.getFansClubRequestPage().equals("weekly_rank")) {
                com.bytedance.android.livesdk.log.h.a().a("contribution_list_join_club", new Object[]{s.class, Room.class});
            }
            if (TextUtils.equals(a2.getId(), user2.getId()) && (user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite")) != null) {
                user.setFansClub(user2.getFansClub());
            }
            if (this.m) {
                return;
            }
            LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
            if (liveRoomUserInfoFansWidget != null) {
                liveRoomUserInfoFansWidget.a(anVar);
            }
            LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
            if (liveRoomUserInfoFansWidgetV2 != null) {
                liveRoomUserInfoFansWidgetV2.a(anVar);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(am amVar) {
        if (amVar != null && !this.isViewValid) {
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(RankListAwardMessage rankListAwardMessage) {
        if (!this.ai && rankListAwardMessage != null && this.isViewValid && !this.U) {
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void b(com.bytedance.android.livesdk.message.model.an anVar) {
        this.ab = 1;
        if (this.m) {
            return;
        }
        LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
        if (liveRoomUserInfoFansWidget != null) {
            liveRoomUserInfoFansWidget.b(anVar);
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.b(anVar);
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void c(com.bytedance.android.livesdk.message.model.an anVar) {
        if (this.m) {
            return;
        }
        LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
        if (liveRoomUserInfoFansWidget != null) {
            liveRoomUserInfoFansWidget.c(anVar);
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.ak;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.c(anVar);
        }
    }

    private void C() {
        if (this.l.isMediaRoom() && FollowMoveDownUtils.a.c() && this.U) {
            return;
        }
        if (JoinFansGuideHelper.a.b() && w()) {
            enableSubWidgetManager();
            if (this.ak == null) {
                this.ak = new LiveRoomUserInfoFansWidgetV2();
            }
            this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.new_fans_container, "id", "new_fans_container"), this.ak, false);
            this.ak.a(this.al, this.am);
            return;
        }
        if (!JoinFansGuideHelper.a.a() || this.m) {
            return;
        }
        enableSubWidgetManager();
        this.aj = new LiveRoomUserInfoFansWidget(this.al, this.am);
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.new_fans_container, "id", "new_fans_container"), this.aj, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FansClubData fansClubData) {
        Room room = this.l;
        if (room == null || room.getOwner() == null) {
            return;
        }
        LiveRoomUserInfoFansWidget liveRoomUserInfoFansWidget = this.aj;
        if (liveRoomUserInfoFansWidget != null) {
            liveRoomUserInfoFansWidget.a(fansClubData, this.l.getOwner().isFollowingByRoomAuth(this.l.mRoomAuthStatus));
        }
        if (this.ak != null) {
            this.dataCenter.a("data_query_user_follow_sate", fansClubData);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.i.a
    public void a(er erVar) {
        if (erVar != null && this.isViewValid) {
            if (erVar.c) {
                this.S = erVar.b.longValue();
                a(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_ticket_label, "string", "ttlive_current_room_ticket_label"), erVar.b.longValue());
            } else {
                b(erVar.b.longValue());
            }
        }
    }

    private void D() {
        if (FollowMoveDownUtils.a.c() && this.l.isMediaRoom() && !this.m) {
            return;
        }
        if (!this.m) {
            if (this.aj != null) {
                this.y.setVisibility(4);
                if (this.ag) {
                    return;
                }
                this.aj.k();
                return;
            }
            if (this.ak != null) {
                this.y.setVisibility(4);
                if (this.ag) {
                    return;
                }
                this.ak.f();
                return;
            }
            this.y.setVisibility(0);
            return;
        }
        this.y.setVisibility(0);
        if (this.ah) {
            return;
        }
        this.ah = true;
        HashMap hashMap = new HashMap();
        hashMap.put("style", String.valueOf(0));
        boolean z = this.m;
        String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Room room = this.l;
        hashMap.put("anchor_id", room != null ? room.getOwnerUserId() : "");
        Room room2 = this.l;
        if (room2 != null) {
            str = String.valueOf(room2.getId());
        }
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_icon_show", hashMap, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E() {
        return (com.bytedance.android.live.core.utils.l.c(this.dataCenter) || com.bytedance.android.live.core.utils.l.e(this.dataCenter) || com.bytedance.android.live.core.utils.l.d(this.dataCenter)) && !a(this.dataCenter);
    }

    private void F() {
        int i2;
        String str;
        if (this.U) {
            Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (this.m) {
                i2 = R.dimen.ttlive_user_name_layout_width_portrait_broadcast;
                str = "ttlive_user_name_layout_width_portrait_broadcast";
            } else {
                i2 = R.dimen.ttlive_user_name_layout_width_portrait_audience;
                str = "ttlive_user_name_layout_width_portrait_audience";
            }
            this.r.getLayoutParams().width = resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(i2, "dimen", str));
            View view = this.r;
            view.setLayoutParams(view.getLayoutParams());
        }
    }

    private void G() {
        if (this.l == null || this.dataCenter == null) {
            ALogService.eSafely(a, "init user info failed; room=null");
            return;
        }
        H();
        com.bytedance.android.livesdk.chatroom.presenter.i iVar = new com.bytedance.android.livesdk.chatroom.presenter.i(this.l, this.dataCenter, this.m);
        this.aA = iVar;
        iVar.a2((i.a) this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.i.a
    public void a(int i2) {
        ALogService.iSafely(a, "render anchorTabType; type=" + i2);
        if (this.ai) {
            L();
            return;
        }
        switch (i2) {
            case 1:
                I();
                return;
            case 2:
                J();
                return;
            case 3:
                K();
                return;
            case 4:
                L();
                return;
            case 5:
                M();
                return;
            case 6:
                N();
                return;
            default:
                return;
        }
    }

    private void H() {
        boolean O = O();
        UIUtils.setViewVisibility(this.O, O ? 0 : 8);
        UIUtils.setViewVisibility(this.P, O ? 0 : 8);
        UIUtils.setViewVisibility(this.H, O ? 8 : 0);
        UIUtils.setViewVisibility(this.N, O ? 0 : 8);
        if (O && !this.m) {
            TextView textView = this.O;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#b3ffffff"));
            }
            TextView textView2 = this.P;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#b3ffffff"));
            }
        }
        UIUtils.setViewVisibility(this.G, 0);
    }

    private void I() {
        long ticket;
        this.dataCenter.b("data_current_room_ticket_count", this);
        Room room = this.l;
        if (room != null && room.getStats() != null && this.dataCenter != null) {
            long j = 0;
            try {
                if (this.dataCenter.e("data_current_room_ticket_count") != null) {
                    ticket = ((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_current_room_ticket_count", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
                } else {
                    ticket = this.l.getStats().getTicket();
                }
                j = ticket;
            } catch (Exception e2) {
                ALogService.wSafely(a, "renderTicket failed; fallback ticket to 0", e2);
            }
            b(j);
            return;
        }
        ALogService.wSafely(a, "renderTicket failed; element is null");
    }

    private void b(long j) {
        if (this.S > j) {
            return;
        }
        this.S = j;
        a(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_ticket_label, "string", "ttlive_current_room_ticket_label"), j);
    }

    private void a(int i2, long j) {
        if (O()) {
            UIUtils.setText(this.O, c(j));
            UIUtils.setText(this.P, this.context.getString(i2, ""));
        } else {
            this.H.setText(this.context.getString(i2, c(j)));
        }
    }

    private void J() {
        String str = "";
        this.dataCenter.b("data_anchor_total_user_count_str", this);
        if (this.dataCenter.e("data_anchor_total_user_count_str") != null) {
            try {
                str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_anchor_total_user_count_str", ""), String.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                ALogService.wSafely(a, "render pv failed with exception", e2);
            }
            if (!TextUtils.isEmpty(str)) {
                b(str);
                return;
            }
        }
        Room room = this.l;
        if (room != null) {
            b(com.bytedance.android.livesdk.utils.u.b(room));
        } else {
            ALogService.wSafely(a, "render pv failed; element is null");
        }
    }

    private void b(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.az) {
                return;
            } else {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
        }
        if (O()) {
            UIUtils.setText(this.O, str);
            UIUtils.setText(this.P, this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_total_user_label, "string", "ttlive_current_room_total_user_label"), ""));
            String nickName = this.l.getOwner() != null ? this.l.getOwner().getNickName() : "";
            TextView textView = this.P;
            String text = textView != null ? textView.getText() : "";
            TextView textView2 = this.O;
            CharSequence text2 = textView2 != null ? textView2.getText() : "";
            LiveAccessibilityHelper.a(this.q, nickName + ((Object) text) + ((Object) text2));
        } else {
            this.H.setText(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_total_user_label, "string", "ttlive_current_room_total_user_label"), str));
        }
        this.az = true;
    }

    private void K() {
        c("new");
    }

    private void a(ViewGroup.LayoutParams layoutParams) {
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(layoutParams.width, layoutParams.height);
            this.aB = marginLayoutParams2;
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            this.aB.bottomMargin = marginLayoutParams.bottomMargin;
            this.aB.rightMargin = marginLayoutParams.rightMargin;
            this.aB.leftMargin = marginLayoutParams.leftMargin;
        }
    }

    private void L() {
        TextView textView = this.G;
        if (textView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        a(layoutParams);
        layoutParams.height = an.a(36.0f);
        UIUtils.updateLayoutMargin(this.G, -3, 0, -3, 0);
        this.G.setLayoutParams(layoutParams);
        UIUtils.setViewVisibility(this.O, 8);
        UIUtils.setViewVisibility(this.P, 8);
        UIUtils.setViewVisibility(this.N, 8);
        UIUtils.setViewVisibility(this.I, 8);
        UIUtils.setViewVisibility(this.H, 8);
    }

    private void M() {
        I();
        c("flip");
    }

    private void N() {
        J();
        c("flip");
    }

    private void c(final String str) {
        DiggCountFlipperLayoutController provideDiggCountFlipperLayoutController = ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideDiggCountFlipperLayoutController(new DiggCountFlipperLayoutController.a() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget.7
            @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
            /* renamed from: a */
            public String getB() {
                return str;
            }

            @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
            public View b() {
                if (LiveRoomUserInfoWidget.this.E()) {
                    return null;
                }
                return (LiveRoomUserInfoWidget.this.N == null || LiveRoomUserInfoWidget.this.N.getVisibility() != 0) ? LiveRoomUserInfoWidget.this.H : LiveRoomUserInfoWidget.this.N;
            }

            @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
            public View c() {
                if (LiveRoomUserInfoWidget.this.E() && LiveRoomUserInfoWidget.this.O != null && LiveRoomUserInfoWidget.this.O.getVisibility() == 0) {
                    return LiveRoomUserInfoWidget.this.O;
                }
                return null;
            }

            @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
            public View d() {
                if (LiveRoomUserInfoWidget.this.E() && LiveRoomUserInfoWidget.this.P != null && LiveRoomUserInfoWidget.this.P.getVisibility() == 0) {
                    return LiveRoomUserInfoWidget.this.P;
                }
                return null;
            }
        });
        this.aw = provideDiggCountFlipperLayoutController;
        provideDiggCountFlipperLayoutController.a(this.dataCenter);
        this.aw.b();
    }

    private String c(long j) {
        return com.bytedance.android.live.network.impl.utils.f.a().b() ? "-" : com.bytedance.android.live.core.utils.j.f(j);
    }

    private boolean O() {
        return com.bytedance.android.live.core.utils.l.c(this.dataCenter) || com.bytedance.android.live.core.utils.l.d(this.dataCenter) || com.bytedance.android.live.core.utils.l.e(this.dataCenter) || r.a(this.dataCenter);
    }
}
