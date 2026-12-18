package com.bytedance.android.livesdk.chatroom;

import android.animation.ObjectAnimator;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;
import com.bytedance.android.livehostapi.business.depend.floatwindow.IFloatWindowPermissionCallback;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.authorize.autoauth.AutoAuthorizeManager;
import com.bytedance.android.livesdk.chatroom.detail.InteractionTopMarginController;
import com.bytedance.android.livesdk.chatroom.detail.e;
import com.bytedance.android.livesdk.chatroom.end.LiveAudienceEndFragmentV2;
import com.bytedance.android.livesdk.chatroom.event.LandscapeSpiltAreaShowEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEndEvent;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.chatroom.event.ac;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.event.bb;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomEngine;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.action.RoomSchemaObserver;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.LivePlayerWidget;
import com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView;
import com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.StartInteractionTask;
import com.bytedance.android.livesdk.chatroom.ui.StopInteractionTask;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.p;
import com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.dislike.DislikeOptionsDialog;
import com.bytedance.android.livesdk.drawsomething.LiveGuessDrawPlayWidget;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.notification.PauseByNotifyEvent;
import com.bytedance.android.livesdk.notification.SwitchPlayStatusByNotifyEvent;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.player.room.IRoomPlayer;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.am;
import com.bytedance.android.livesdk.utils.ap;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdkapi.ILiveParentLoadingView;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IStartLiveManager;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.eventbus.LogEvent;
import com.bytedance.android.livesdkapi.eventbus.SwitchScreenAndOpenRechargeEvent;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEngine;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.n;

/* compiled from: LivePlayFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends com.bytedance.android.live.core.f.a implements Observer<com.bytedance.ies.sdk.widgets.d>, e.a, ap.a, OnBackPressedListener, ILiveRoomPlayFragment, IRoomLifecycleObserver {
    private static final Boolean a = true;
    private LoadingAnimView A;
    private TextView B;
    private View C;
    private HSImageView D;
    private View E;
    private View F;
    private com.bytedance.android.live.room.e G;
    private ViewStub H;
    private LiveDialogFragment I;
    private DialogFragment J;
    private SwitchScreenAndOpenRechargeEvent K;
    private com.bytedance.android.live.room.f L;
    private DrawerLayout.DrawerListener M;
    private DrawerLayout N;
    private ILiveParentLoadingView O;
    private long P;
    private long Q;
    private Disposable R;
    private com.bytedance.ies.sdk.widgets.g S;
    private LiveGuessDrawPlayWidget T;
    private LivePlayerWidget U;
    private ILivePlayerClient V;
    private IRoomEngine W;
    private RoomSession X;
    private String Z;
    private HashMap<String, String> ab;
    private long ac;
    private long ad;
    private View ae;
    private Room ag;
    private com.bytedance.android.livesdk.chatroom.detail.e ah;
    private ViewGroup am;
    private AbsLivePlayerView an;
    private ILiveRoomPlayFragment.LiveRoomListener ap;
    private boolean b;
    private boolean c;
    private String e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private String l;
    private String m;
    private boolean n;
    private boolean o;
    private String p;
    private boolean q;
    private com.bytedance.ies.sdk.widgets.a r;
    private n<RoomContext, Disposable> s;
    private com.bytedance.android.livesdk.chatroom.detail.d t;
    private HSImageView w;
    private View x;
    private ViewGroup y;
    private CircularProgressView z;
    private boolean d = false;
    private final InteractionTopMarginController u = new InteractionTopMarginController();
    private boolean v = false;
    private final IStartLiveManager.IOnStartClickListener Y = new IStartLiveManager.IOnStartClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$d5wKxFsVXQfZUUa71IA1gIoUroM
        public final void onStartClicked() {
            glide.this.L();
        }
    };
    private final Handler aa = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.android.livesdk.chatroom.f.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 28) {
                return;
            }
            glide.this.W.startInteraction();
        }
    };
    private boolean af = false;
    private ap ai = null;
    private TelephonyManager aj = null;
    private int ak = 0;
    private boolean al = false;
    private CompositeDisposable ao = new CompositeDisposable();

    private boolean I() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
    }

    private void i() {
    }

    public Fragment getFragment() {
        return this;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
    }

    public void onCreate(Bundle bundle) {
        this.ad = System.currentTimeMillis();
        this.ab = new HashMap<>();
        super.onCreate(bundle);
        this.r = com.bytedance.ies.sdk.widgets.a.a(ViewModelProviders.of(this), this);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (aq.a && aq.b) {
            aq.a(arguments.getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", 0));
        }
        this.r.a("is_embedded_live_room", Boolean.valueOf(arguments.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM")));
        this.r.a("data_is_mic_room_pseudo_living", Boolean.valueOf(arguments.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false)));
        long j = arguments.getLong("live.intent.extra.FROM_PORTAL_ID");
        if (j > 0) {
            this.r.a("data_from_portal_id", Long.valueOf(j));
            com.bytedance.android.livesdk.log.j.b().a("ttlive_portal", "entering target room, portalId=" + j);
        }
        Bundle a2 = h.a(arguments);
        int i = arguments.getInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", 0);
        if (i == 0 && a2 != null) {
            i = a2.getInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", 0);
        }
        if (aq.a && aq.b && !((Boolean) ZeusTransformUtils.preCheckCast(this.r.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (aq.b()) {
                this.r.a("interaction_layer_margin_top", Integer.valueOf(i));
            } else {
                this.r.a("interaction_layer_margin_top", 0);
            }
        } else {
            this.r.a("interaction_layer_margin_top", Integer.valueOf(i));
        }
        String string = arguments.getString("ecom_live_params", "");
        this.r.a("data_enter_ecom_live_params", string);
        this.r.a("data_live_auth_extra_info", arguments.getString("live_auth_extra_info", ""));
        r.a(this.r, arguments);
        r.a(this.r, string);
        a(arguments);
        RoomEngine roomEngine = new RoomEngine(this.X);
        this.W = roomEngine;
        roomEngine.addLifecycleObserver(this);
        this.W.addLifecycleObserver(new RoomSchemaObserver(this.X, arguments));
        if (this.X.a(bundle)) {
            if (bundle.containsKey("live.REPORT_ANCHOR_URL")) {
                this.p = bundle.getString("live.REPORT_ANCHOR_URL", "");
            }
            setArguments(bundle);
        } else {
            bundle = arguments;
        }
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setStreamType(this.X.getZ());
        }
        am.a("LivePlayFragment", "create LivePlayFragment");
        this.ah = new com.bytedance.android.livesdk.chatroom.detail.e(this.aa, this);
        Bundle a3 = h.a(bundle);
        if (a3 != null) {
            this.c = a3.getBoolean("live.intent.extra.OPEN_GIFT_PANEL");
            a3.remove("live.intent.extra.OPEN_GIFT_PANEL");
            this.f = a3.getString("live.intent.extra.OPEN_GIFT_PAGE_TYPE");
            a3.remove("live.intent.extra.OPEN_GIFT_PAGE_TYPE");
            this.e = a3.getString("live.intent.extra.OPEN_GIFT_PANEL_TYPE");
            a3.remove("live.intent.extra.OPEN_GIFT_PANEL_TYPE");
            this.g = a3.getString("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID");
            a3.remove("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID");
            this.i = a3.getBoolean("live.intent.extra.OPEN_PROP_PANEL");
            a3.remove("live.intent.extra.OPEN_PROP_PANEL");
            this.j = a3.getBoolean("live.intent.extra.OPEN_FOLLOW_GUIDE");
            a3.remove("live.intent.extra.OPEN_FOLLOW_GUIDE");
            this.k = a3.getBoolean("live.intent.extra.OPEN_FANS_CLUB_GUIDE");
            a3.remove("live.intent.extra.OPEN_FANS_CLUB_GUIDE");
            this.l = a3.getString("live.intent.extra.FANS_CLUB_GUIDE_MSG");
            a3.remove("live.intent.extra.FANS_CLUB_GUIDE_MSG");
            this.m = a3.getString("live.intent.extra.FANS_CLUB_GUIDE_SOURCE");
            a3.remove("live.intent.extra.FANS_CLUB_GUIDE_SOURCE");
            this.h = a3.getString("pop_type");
            a3.remove("pop_type");
            this.r.a("data_enter_room_pop_type", this.h);
            this.n = a3.getBoolean("live.intent.extra.OPEN_PICK_PROFILE_PANEL");
            this.o = a3.getBoolean("live.intent.extra.OPEN_PICK_TOP");
            a3.remove("live.intent.extra.OPEN_PICK_PROFILE_PANEL");
            a3.remove("live.intent.extra.OPEN_PICK_TOP");
            boolean z = a3.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false);
            this.r.a("data_is_from_back_to_pre_room", Boolean.valueOf(z));
            long j2 = a3.getLong("live.intent.extra.PRE_ROOM_ID", 0L);
            if (z && a3.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && j2 == this.X.getAl()) {
                this.r.a("data_from_back_scene", a3.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", ""));
            }
        }
        com.bytedance.android.livesdk.chatroom.detail.d d = this.X.getK().getD();
        this.t = d;
        if (a3 != null && d != null) {
            a3.remove("ecom_live_params");
        }
        com.bytedance.android.live.core.b_.a.b("ttlive_room", "LivePlayFragment#onCreate, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        com.bytedance.android.livesdk.ao.b.at.setValue("");
        this.ab.put("time", String.valueOf(System.currentTimeMillis() - this.ad));
        this.ab.put("location", "finish live play oncreate");
        TTLiveSDKContext.getHostService().d().logV3("feed_enter_room", this.ab);
        com.bytedance.android.livesdk.chatroom.utils.r.a(getArguments(), this.r);
        a(this.t);
        if (ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class)) {
            this.O = (ILiveParentLoadingView) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class, "com.byted.broadcast.lite");
        }
        IEnterConfigManager.a a4 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        if (a4 == null || !a4.o()) {
            return;
        }
        new AutoAuthorizeManager((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), a4).a();
    }

    private void a(RoomControllerCall roomControllerCall) {
        RoomControllerCall roomControllerCall2 = (RoomControllerCall) ZeusTransformUtils.wrapperContextForParams(roomControllerCall, RoomControllerCall.class, "com.byted.broadcast.lite");
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, "com.byted.broadcast.lite");
        if (iExternalFunctionInjector != null) {
            roomControllerCall2.call(iExternalFunctionInjector.getLiveRoomController(String.valueOf(this.X.getAl())));
        }
    }

    private void c() {
        ILivePlayerClient curPlayer = LiveRoomPlayer.curPlayer(this.X.getAl(), this.X.getT());
        if (curPlayer != this.V) {
            this.V = curPlayer;
            if (this.X.getB()) {
                this.V.clearObservers();
            }
            this.X.getK().e();
            d();
        }
    }

    private void d() {
        ILivePlayerClient iLivePlayerClient = this.V;
        if (iLivePlayerClient == null) {
            return;
        }
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        eventHub.getSeiUpdate().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$1cXs21_inwafV78EuVY76W1YoJs
            public final void onChanged(Object obj) {
                glide.this.c((String) obj);
            }
        });
        if (Boolean.TRUE.equals(eventHub.getFirstFrame().getValue())) {
            f();
        }
        eventHub.getFirstFrame().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$-hL2UrvBRU2xKrNDVyF6t8rl18Q
            public final void onChanged(Object obj) {
                glide.this.j((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            f();
        }
    }

    private void e() {
        LiveZygoteEventHub j = this.X.getJ();
        j.f().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$JywXG3X4xviLV2qEfDLWcPf2kGU
            public final void onChanged(Object obj) {
                glide.this.i((Boolean) obj);
            }
        });
        j.m().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$VO4_oFmTX-dps-ULAxw849VkRAE
            public final void onChanged(Object obj) {
                glide.this.d((String) obj);
            }
        });
        j.e().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$C9eb62n51qllup8t_TgSLV3s4LU
            public final void onChanged(Object obj) {
                glide.this.h((Boolean) obj);
            }
        });
        j.h().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$i1otyI6iXQd9S9USgF8iLgVUMu8
            public final void onChanged(Object obj) {
                glide.this.d((Room) obj);
            }
        });
        j.i().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$73EWb0XnE_gGFQ2b5uqSTAS1Eyo
            public final void onChanged(Object obj) {
                glide.this.g((Boolean) obj);
            }
        });
        j.r().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$WxTTG5rU5ACKdyShi9-8bGQfGrA
            public final void onChanged(Object obj) {
                glide.this.f((Boolean) obj);
            }
        });
        j.s().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$UjDkHFJ26dxt-omI_REpJ2kAW7k
            public final void onChanged(Object obj) {
                glide.this.e((Boolean) obj);
            }
        });
        j.t().a(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$j6Iq4TsIKIIQI82TMjEG7MW0iaQ
            public final void onChanged(Object obj) {
                glide.this.d((Boolean) obj);
            }
        }, true);
        j.d().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$mJntkMhIwxLVgm1rrFL6Mplhs8A
            public final void onChanged(Object obj) {
                glide.this.c((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Boolean bool) {
        if (bool.booleanValue()) {
            C();
            a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$bOYmbW-rFWH6Org48Tv2gxVBeLk
                @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                public final void call(ILiveRoomController iLiveRoomController) {
                    glide.a(iLiveRoomController);
                }
            });
        } else {
            D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onLiveFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str) {
        if (str == null || getLiveRoomListener() == null) {
            return;
        }
        getLiveRoomListener().leave4Profile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Boolean bool) {
        H().roomAction().exitRoom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Room room) {
        com.bytedance.android.live.core.performance.c.a(c.a.k);
        com.bytedance.android.live.core.performance.b.a().a(c.a.k.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.performance.b.a().b(c.a.k.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (this.T != null && this.X.getZ() != LiveMode.AUDIO) {
            this.T.a(this.U.a.getRenderView().getSelfView());
        }
        a(room);
        if (getLiveRoomListener() != null) {
            getLiveRoomListener().showClearScreenTips();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Boolean bool) {
        if (this.T != null && this.X.getZ() != LiveMode.AUDIO) {
            this.T.b();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Boolean bool) {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Boolean bool) {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Boolean bool) {
        if (bool.booleanValue()) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Boolean bool) {
        if (VideoFloatWindowHelper.a.h() && bool != null && bool.booleanValue()) {
            y();
        }
    }

    private void f() {
        this.ab.put("time", String.valueOf(System.currentTimeMillis() - this.ad));
        this.ab.put("location", " after onPlayDisplayed");
        com.bytedance.android.livesdk.log.h.a().a("feed_enter_room", this.ab, new Object[0]);
        if (H().roomEventListener() != null) {
            H().roomEventListener().onFirsFrame();
        }
        l().j().b(ab.a);
    }

    private void a(Bundle bundle) {
        long j = 0;
        if (bundle.getLong("live.intent.extra.ROOM_ID", 0L) > 0) {
            j = bundle.getLong("live.intent.extra.ROOM_ID");
        } else if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.ROOM_ID", ""))) {
            try {
                j = Long.parseLong(bundle.getString("live.intent.extra.ROOM_ID"));
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.a(4, "LivePlayFragment", e.getStackTrace());
            }
        }
        RoomSession a2 = new RoomSession.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(new Function0() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$7PfqQqf4Tx2kHdEmj9sh8s4_Xco
            public final Object invoke() {
                RoomContext l;
                l = glide.this.l();
                return l;
            }
        }).a(j).a(bundle.getString("live.intent.extra.USER_ID", "")).a(this.r).a((LifecycleOwner) this).a(getArguments()).a();
        this.X = a2;
        a2.a(new $$Lambda$F1QfF1ke5cKj64KiKp7eDq3j_aQ(this));
        this.X.a(n());
        e();
        this.r.a("zygote_event_hub", this.X.getJ());
        RoomEngine roomEngine = new RoomEngine(this.X);
        this.W = roomEngine;
        roomEngine.addLifecycleObserver(this);
        IRoomPlayer.InitParams initParams = new IRoomPlayer.InitParams();
        initParams.setContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        LiveRoomPlayer.curRoomPlayer(this.X.getAl(), this.X.getT()).init(initParams);
        c();
        this.V.markStart();
    }

    public void onDestroy() {
        TelephonyManager telephonyManager;
        if (a.booleanValue()) {
            Log.d("LivePlayFragment", "onDestroy, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        }
        super.onDestroy();
        if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).removeFastGiftFromMap(this.X.getAl());
        }
        String valueOf = this.X.getAl() > 0 ? String.valueOf(this.X.getAl()) : null;
        com.bytedance.android.livesdk.lifecycle.a aVar = (com.bytedance.android.livesdk.lifecycle.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.lifecycle.a.class), com.bytedance.android.livesdk.lifecycle.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            if (valueOf == null) {
                valueOf = "unknown";
            }
            aVar.onEndSession(valueOf);
        }
        stopRoom();
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).dismissAllWebDialogs();
        if (com.bytedance.android.live.m.e.a(IBroadcastService.class) != null && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager() != null) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager().removePreStartLiveListener(this.Y);
        }
        LiveDialogFragment liveDialogFragment = this.I;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            this.I.dismiss();
        }
        DialogFragment dialogFragment = this.J;
        if (dialogFragment != null && dialogFragment.getDialog() != null && this.J.getDialog().isShowing()) {
            this.J.dismiss();
        }
        com.bytedance.android.livesdk.chatroom.detail.d dVar = this.t;
        if (dVar != null) {
            dVar.k();
        }
        DrawerLayout drawerLayout = this.N;
        if (drawerLayout != null) {
            drawerLayout.removeDrawerListener(this.M);
            this.N = null;
            this.M = null;
        }
        com.bytedance.android.livesdk.drawer.b.b(this.M);
        this.M = null;
        com.bytedance.android.livesdk.chatroom.detail.e eVar = this.ah;
        if (eVar != null) {
            eVar.b();
        }
        CircularProgressView circularProgressView = this.z;
        if (circularProgressView != null) {
            circularProgressView.c();
        }
        Disposable disposable = this.R;
        if (disposable != null && !disposable.isDisposed()) {
            this.R.dispose();
        }
        ILivePlayerClient iLivePlayerClient = this.V;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.resetMark();
        }
        PhoneStateListener phoneStateListener = this.ai;
        if (phoneStateListener != null && (telephonyManager = this.aj) != null) {
            telephonyManager.listen(phoneStateListener, 0);
            this.ai = null;
        }
        LiveRoomPlayer.destroyRoomPlayer(this.X.getAl(), this.X.getT(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        IHostLiveAd iHostLiveAd = (IHostLiveAd) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLiveAd.class), IHostLiveAd.class, "com.byted.broadcast.lite");
        if (iHostLiveAd != null) {
            iHostLiveAd.cleanLiveConfigItem(this.X.getAl());
            iHostLiveAd.cleanLivePlayerLiveAdItem(this.X.getAl());
        }
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setStreamType(this.X.getZ());
        }
        this.t = null;
        this.c = false;
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = null;
        this.m = null;
        this.v = false;
        this.W.destroy();
        com.bytedance.android.live.core.c.h.a().b();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("enter_method", "");
            String string2 = arguments.getString("enter_from_merge", "");
            if (TextUtils.equals(string, "live_cover")) {
                TextUtils.equals(string2, "homepage_follow");
            }
            this.X.getZ();
            LiveMode liveMode = LiveMode.THIRD_PARTY;
        }
        if (a.booleanValue()) {
            Log.i("LivePlayer", "Fragment onCreateView " + hashCode() + " room " + this.X.getAl());
        }
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_play, "layout", "ttlive_fragment_live_play"), viewGroup, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        this.am = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup2.findViewById(ZeusTransformUtils.mapRes(R.id.player_view_container, "id", "player_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
        View createLivePlayerView = LiveRoomPlayer.curRoomPlayer(this.X.getAl(), this.X.getT()).createLivePlayerView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.X.getAl());
        this.an = createLivePlayerView;
        this.am.addView(createLivePlayerView, new ViewGroup.LayoutParams(-1, -1));
        return viewGroup2;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ae = view;
        com.bytedance.android.live.core.b_.a.b("LivePlayFragment", hashCode() + " LivePlayFragment#onViewCreated, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        this.w = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_background_view, "id", "live_background_view")), HSImageView.class, "com.byted.broadcast.lite");
        this.E = view.findViewById(ZeusTransformUtils.mapRes(R.id.live_background_cover, "id", "live_background_cover"));
        this.y = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_loading_view_container, "id", "live_loading_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.z = (CircularProgressView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_loading_progress_view, "id", "live_loading_progress_view")), CircularProgressView.class, "com.byted.broadcast.lite");
        LoadingAnimView loadingAnimView = (LoadingAnimView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_loading_webp_view, "id", "live_loading_webp_view")), LoadingAnimView.class, "com.byted.broadcast.lite");
        this.A = loadingAnimView;
        loadingAnimView.setColor(-1);
        this.B = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_loading_text_view, "id", "live_loading_text_view")), TextView.class, "com.byted.broadcast.lite");
        this.H = (ViewStub) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.center_dialog_stub, "id", "center_dialog_stub")), ViewStub.class, "com.byted.broadcast.lite");
        this.D = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.radio_cover, "id", "radio_cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.F = view.findViewById(ZeusTransformUtils.mapRes(R.id.radio_cover_dark_background, "id", "radio_cover_dark_background"));
        if (o()) {
            this.z.setVisibility(8);
            this.B.setVisibility(8);
        } else {
            this.A.setVisibility(8);
        }
        com.bytedance.android.live.core.b_.a.b("LivePlayFragment", hashCode() + " LivePlayFragment#onViewCreated1, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.r.b("interaction_layer_margin_top", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue > 0) {
            this.u.a(view.findViewById(ZeusTransformUtils.mapRes(R.id.interaction_layer_top_margin_bg, "id", "interaction_layer_top_margin_bg")));
            this.u.a(intValue);
        }
        DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.C = douyinLoadingLayout;
        this.y.addView(douyinLoadingLayout);
        com.bytedance.android.live.core.b_.a.b("LivePlayFragment", hashCode() + " LivePlayFragment#onViewCreated2, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        this.W.addTask(new StartInteractionTask(this.X, this.D, this.F));
        this.W.addTask(new StopInteractionTask(this.X));
        com.bytedance.ies.sdk.widgets.g a2 = com.bytedance.ies.sdk.widgets.g.a(this, this.ae);
        this.S = a2;
        a2.a(com.bytedance.android.livesdk.m_.a());
        this.S.a(this.r);
        com.bytedance.android.live.core.b_.a.b("LivePlayFragment", hashCode() + " LivePlayFragment#onViewCreated3, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        k();
        g();
    }

    private void g() {
        this.U.a.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$VXXNvY_vkqljZ8uXcy8PZkszWpo
            @Override // java.lang.Runnable
            public final void run() {
                glide.this.K();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (isViewValid()) {
            this.x = ZeusTransformUtils.inflate(LayoutInflater.from((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_anchor_pause_mask, "layout", "ttlive_anchor_pause_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
            this.x.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.U.a.addView(this.x);
            this.x.setVisibility(8);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (this.X.getW() != ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation()) {
                ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).setRequestedOrientation(this.X.getW());
            }
        } catch (Exception unused) {
            com.bytedance.android.live.core.b_.a.c("ttlive_room", "setRequestedOrientation wrong");
        }
        this.aj = (TelephonyManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite");
        int checkSelfPermission = Build.VERSION.SDK_INT >= 23 ? ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).checkSelfPermission("android.permission.READ_PHONE_STATE") : 0;
        if (this.aj != null && checkSelfPermission == 0) {
            PhoneStateListener apVar = new ap(this);
            this.ai = apVar;
            this.aj.listen(apVar, 32);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment findFragmentByTag = childFragmentManager.findFragmentByTag("AbsInteractionFragment");
        if (findFragmentByTag != null) {
            childFragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
        }
    }

    public void a(SwitchScreenAndOpenRechargeEvent switchScreenAndOpenRechargeEvent) {
        if (this.K != null || this.G == null) {
            return;
        }
        this.K = switchScreenAndOpenRechargeEvent;
        a(new HorizontalPlayEvent(1));
    }

    private void a(com.bytedance.android.livesdk.chatroom.event.k kVar) {
        View findViewById = this.ae.findViewById(ZeusTransformUtils.mapRes(R.id.pk_background, "id", "pk_background"));
        if (kVar.c == 0) {
            this.X.g(true);
            findViewById.setBackgroundColor(Color.parseColor("#1F212C"));
            UIUtils.setViewVisibility(findViewById, 0);
        } else if (kVar.c == 1) {
            this.X.g(false);
            UIUtils.setViewVisibility(findViewById, 8);
        }
    }

    private void a(bc bcVar) {
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(this.ae.findViewById(ZeusTransformUtils.mapRes(R.id.video_talk_background, "id", "video_talk_background")), HSImageView.class, "com.byted.broadcast.lite");
        if (bcVar.c == 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.gravity = 17;
            this.y.setLayoutParams(layoutParams);
            if (Build.VERSION.SDK_INT >= 23) {
                hSImageView.setForeground((Drawable) null);
            }
            l.a(hSImageView, bc.a);
            UIUtils.setViewVisibility(hSImageView, 0);
            return;
        }
        if (bcVar.c == 1) {
            if (isDestroyed()) {
                return;
            }
            UIUtils.setViewVisibility(hSImageView, 8);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.gravity = 17;
            this.y.setLayoutParams(layoutParams2);
            return;
        }
        if (bcVar.c == 2) {
            if (Build.VERSION.SDK_INT >= 23) {
                hSImageView.setForeground((Drawable) null);
            }
            l.a(hSImageView, bc.a);
            UIUtils.setViewVisibility(hSImageView, 0);
        }
    }

    public void onResume() {
        super.onResume();
        j();
    }

    public void onPause() {
        if (a.booleanValue()) {
            Log.d("LivePlayFragment", "onPause, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        }
        this.t.n();
        super.onPause();
        j();
    }

    private void h() {
        this.t.o();
        if (this.af) {
            this.af = false;
            com.bytedance.android.live.core.b_.a.c("LivePlayFragment.onResume", "restarting detached live room from mix room");
            H().startRoom("draw");
        }
    }

    public void onStart() {
        if (a.booleanValue()) {
            Log.d("LivePlayFragment", "onStart, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        }
        super.onStart();
    }

    private void j() {
        if (isResumed() && this.al) {
            if (this.b) {
                return;
            }
            this.b = true;
            h();
            return;
        }
        if (this.b) {
            this.b = false;
            i();
        }
    }

    public void onExit(long j, String str, boolean z, Room room, RoomError roomError) {
        G();
        LivePlayerWidget livePlayerWidget = this.U;
        if (livePlayerWidget != null) {
            livePlayerWidget.k();
        }
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, "com.byted.broadcast.lite");
        EndReason.FINAL_CLEANUP reason = roomError.getReason();
        String obj = reason == null ? "" : reason.toString();
        if (room != null && reason != EndReason.FINAL_CLEANUP.INSTANCE) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_room_controller", "call onPostExitRoom,reason:" + obj);
            iExternalFunctionInjector.getLiveRoomController(room.getRoomTag()).onPostExitRoom();
            return;
        }
        if (reason == EndReason.FINAL_CLEANUP.INSTANCE) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_room_controller", "call FINAL_CLEANUP on roomId:" + j);
            return;
        }
        com.bytedance.android.livesdk.log.j.b().a("ttlive_room_controller", "call onPostExitRoom,reason:" + obj);
        iExternalFunctionInjector.getLiveRoomController(j + "").onPostExitRoom();
    }

    private void k() {
        if (this.X.getZ() != LiveMode.AUDIO) {
            this.T = (LiveGuessDrawPlayWidget) ZeusTransformUtils.preCheckCast(this.S.a(ZeusTransformUtils.mapRes(R.id.draw_guess_container, "id", "draw_guess_container"), LiveGuessDrawPlayWidget.class, false), LiveGuessDrawPlayWidget.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.live.core.b_.a.b("LivePlayFragment", hashCode() + " LivePlayFragment#prepareWidget, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        LivePlayerWidget livePlayerWidget = new LivePlayerWidget(this.X);
        this.U = livePlayerWidget;
        livePlayerWidget.f = new Function0() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$Iu9J5qE8ae8mN1T1C4vJOc9BA_0
            public final Object invoke() {
                IRoomEngine J;
                J = glide.this.J();
                return J;
            }
        };
        this.U.g = new $$Lambda$F1QfF1ke5cKj64KiKp7eDq3j_aQ(this);
        this.S.a(ZeusTransformUtils.mapRes(R.id.container, "id", "container"), this.U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RoomContext l() {
        if (this.s == null) {
            this.s = com.bytedance.live.datacontext.DataContexts.a(new Function0() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$gb2bxKh_NHdLIvoUYPiBCW7Kmb0
                public final Object invoke() {
                    return new RoomContext();
                }
            });
            com.bytedance.android.live.core.b_.a.c("LivePlayFragment", "CreateRoomContext this=" + hashCode() + " context=" + ((RoomContext) ZeusTransformUtils.preCheckCast(this.s.a(), RoomContext.class, "com.byted.broadcast.lite")).hashCode());
        }
        return (RoomContext) ZeusTransformUtils.preCheckCast(this.s.a(), RoomContext.class, "com.byted.broadcast.lite");
    }

    private void m() {
        if (this.s != null) {
            com.bytedance.android.live.core.b_.a.c("LivePlayFragment", "DisposeRoomContext this=" + hashCode() + " context=" + ((RoomContext) ZeusTransformUtils.preCheckCast(this.s.a(), RoomContext.class, "com.byted.broadcast.lite")).hashCode());
            ((Disposable) ZeusTransformUtils.preCheckCast(this.s.b(), Disposable.class, "com.byted.broadcast.lite")).dispose();
            this.s = null;
        }
    }

    public void startRoom() {
        if (a.booleanValue() && this.X != null) {
            Log.d("LivePlayFragment", "startRoom, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
        }
        this.ac = System.currentTimeMillis();
        if (!this.v) {
            a(HorizontalPlayEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$jpmZujZn9t8lu6wOKbbrNNSvwng
                public final void accept(Object obj) {
                    glide.this.a((HorizontalPlayEvent) obj);
                }
            });
            a(y.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$-CZYhSSMCgL6q86aP2M01mfFLeE
                public final void accept(Object obj) {
                    glide.this.a((y) obj);
                }
            });
            a(aa.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$I0dE2n0Xz2tQSZgdslsQUurjxNs
                public final void accept(Object obj) {
                    glide.this.a((aa) obj);
                }
            });
            a(JumpToOtherRoomEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$U9mzmK0hcaJwGLaBUVucKzTiyR8
                public final void accept(Object obj) {
                    glide.this.a((JumpToOtherRoomEvent) obj);
                }
            });
            a(ac.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$4RTfOkd6dCBzrVZsZps94G1b4I4
                public final void accept(Object obj) {
                    glide.this.a((ac) obj);
                }
            });
            a(LogEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$VmlDyOR_XMg9eYhPNz6zTagmsT8
                public final void accept(Object obj) {
                    glide.this.a((LogEvent) obj);
                }
            });
            a(com.bytedance.android.livesdk.chatroom.event.ap.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$eeUK0bJup4rScCUxSc7vjH_dkNg
                public final void accept(Object obj) {
                    glide.this.a((com.bytedance.android.livesdk.chatroom.event.ap) obj);
                }
            });
            a(LandscapeSpiltAreaShowEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$rFHPqJaJiXfrIQ6k_XZNox8VGeE
                public final void accept(Object obj) {
                    glide.this.a((LandscapeSpiltAreaShowEvent) obj);
                }
            });
            a(SwitchPlayStatusByNotifyEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$b5ehY1bvoN6FvfOel3Nzzbz-XtM
                public final void accept(Object obj) {
                    glide.this.a((SwitchPlayStatusByNotifyEvent) obj);
                }
            });
            a(PauseByNotifyEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$8ejGOS8gFZl-XLQ0nR-q7RpIM8M
                public final void accept(Object obj) {
                    glide.this.a((PauseByNotifyEvent) obj);
                }
            });
            a(SwitchScreenAndOpenRechargeEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$JSdgG3e4DNoAytVQAbtI6dMrdn0
                public final void accept(Object obj) {
                    glide.this.a((SwitchScreenAndOpenRechargeEvent) obj);
                }
            });
            this.v = true;
            if (com.bytedance.android.live.m.e.a(IBroadcastService.class) != null && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager() != null) {
                ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager().registerPreStartLiveListener(this.Y);
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.r;
        if (aVar == null) {
            return;
        }
        aVar.b("cmd_interact_state_change", this).b("data_interact_audience_video_translation", this).b("cmd_multi_state_change", this).b("cmd_video_talkroom_state_change", this).b("cmd_equal_talkroom_state_change", this).b("cmd_video_gift_start", this).b("cmd_pk_state_change", this).b("cmd_game_state_change", this).b("cmd_save_back_record_preview_info", this).b("cmd_video_replay_start", this);
        if (this.X != null) {
            l().a(this.r, this.X.getAl());
            this.X.a(new RoomEnterInfo(getArguments()));
        }
        IRoomEngine iRoomEngine = this.W;
        if (iRoomEngine != null) {
            iRoomEngine.enterRoom();
        }
        this.u.a(true);
    }

    private <T> void a(Class<T> cls, Consumer<T> consumer) {
        this.ao.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void stopRoom() {
        if (this.X != null) {
            if (a.booleanValue()) {
                Log.d("LivePlayFragment", "stopRoom, roomId=" + this.X.getAl() + ", userId=" + this.X.getAm());
            }
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "LivePlayFragment call stop room, roomId = " + this.X.getAl() + ", userId = " + this.X.getAm() + ", currPlayFragment[" + this + "]");
        }
        this.ao.clear();
        if (com.bytedance.android.live.m.e.a(IBroadcastService.class) != null && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager() != null) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).startLiveManager().removePreStartLiveListener(this.Y);
        }
        this.v = false;
        this.r.a(this);
        this.aa.removeCallbacksAndMessages(null);
        IRoomEngine iRoomEngine = this.W;
        if (iRoomEngine != null) {
            iRoomEngine.endRoom(EndReason.FINAL_CLEANUP.INSTANCE);
        }
        com.bytedance.android.live.linkpk.d.h().g();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().i();
        RoomSession roomSession = this.X;
        if (roomSession != null) {
            ba.a(roomSession.getAl());
            com.bytedance.android.live.linkpk.c.b(this.X.getAl());
        }
        this.u.a(false);
        m();
    }

    public void stopPlayerForNextRoomPrePullStream() {
        RoomSession roomSession = this.X;
        if (roomSession != null) {
            roomSession.n(true);
            this.X.getJ().v().setValue(false);
        }
    }

    public void stopRoomWithoutReleasePlayer() {
        LivePlayerWidget livePlayerWidget = this.U;
        if (livePlayerWidget != null) {
            livePlayerWidget.m();
        }
        com.bytedance.android.live.linkpk.d.h().g();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().i();
        this.u.a(false);
        m();
    }

    public LiveRoomState getCurState() {
        RoomSession roomSession = this.X;
        return roomSession != null ? roomSession.getD() : LiveRoomState.IDLE;
    }

    public void initLogger(Bundle bundle) {
        this.X.getK().a(bundle != null ? h.a(bundle) : null);
    }

    public Room getCurRoom() {
        if (p()) {
            return this.L.c();
        }
        return this.ag;
    }

    public void updateStatusBarHeight(int i) {
        this.u.a(i);
    }

    public void updateStartTimeForLog(long j) {
        RoomSession roomSession = this.X;
        if (roomSession == null) {
            return;
        }
        roomSession.getK().a(j);
    }

    public void prePullStream() {
        if (this.W == null) {
            return;
        }
        this.X.m();
        this.W.prePullStream();
    }

    public void updateEnterRoomMonitor() {
        RoomSession roomSession = this.X;
        if (roomSession == null) {
            return;
        }
        roomSession.getK().f();
        this.X.getJ().y().postValue(true);
    }

    public void updateCurrentController() {
        RoomSession roomSession = this.X;
        if (roomSession == null) {
            return;
        }
        LiveRoomPlayer.setCurInfo(roomSession.getAl(), this.X.getT());
        c();
    }

    public void setRefreshStatusObservable(Object obj) {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(((PublishSubject) ZeusTransformUtils.preCheckCast(obj, PublishSubject.class, "com.byted.broadcast.lite")).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$j_0F3YFRMCijMDmIddrueuxkdTA
            public final void accept(Object obj2) {
                glide.this.b((Boolean) obj2);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) throws Exception {
        if (this.r == null || !isViewValid()) {
            return;
        }
        this.r.a("data_is_refresh", bool);
    }

    public void setScrollStatusObservable(Object obj) {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(((PublishSubject) ZeusTransformUtils.preCheckCast(obj, PublishSubject.class, "com.byted.broadcast.lite")).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$xuAul9SxVm_gkXQK2oUKhlsaoz4
            public final void accept(Object obj2) {
                glide.this.a((Boolean) obj2);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        if (this.r != null && isViewValid()) {
            this.r.a("data_is_scroll", bool);
        }
        this.U.c(bool.booleanValue());
    }

    public boolean isViewValid() {
        return super.isViewValid();
    }

    private AutoPageChangeManager n() {
        Fragment parentFragment = getParentFragment();
        if (ZeusTransformUtils.instanceOf(parentFragment, g.class)) {
            return ((g) ZeusTransformUtils.preCheckCast(parentFragment, g.class, "com.byted.broadcast.lite")).c();
        }
        return null;
    }

    private boolean o() {
        return Build.VERSION.SDK_INT > 19 && !p();
    }

    private boolean p() {
        com.bytedance.android.live.room.f fVar = this.L;
        return fVar != null && fVar.b();
    }

    private void b(int i) {
        com.bytedance.android.live.linkpk.c.h().aB = true;
        this.W.fetchRoomStateForInteract();
    }

    private void q() {
        if (this.s == null) {
            return;
        }
        l().o().b(new IVideoViewSizeGetter() { // from class: com.bytedance.android.livesdk.chatroom.f.2
            @Override // com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter
            public Rect a() {
                Rect rect = new Rect();
                glide.this.U.a.getRenderView().getSelfView().getGlobalVisibleRect(rect);
                return rect;
            }

            @Override // com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter
            public int b() {
                return glide.this.X.getZ();
            }

            @Override // com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter
            public Rect c() {
                if (glide.this.getView() == null || glide.this.getView().findViewById(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container")) == null) {
                    return null;
                }
                Rect rect = new Rect();
                glide.this.getView().findViewById(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container")).getGlobalVisibleRect(rect);
                return rect;
            }
        });
    }

    public RoomSession a() {
        return this.X;
    }

    private void a(final Room room) {
        room.setRequestId(this.X.getF().getI());
        room.setLog_pb(this.X.getF().getJ());
        room.setUserFrom(this.X.getF().getK());
        if (this.G != null) {
            return;
        }
        e.a().a(room);
        FragmentManager childFragmentManager = getChildFragmentManager();
        com.bytedance.android.live.room.e a2 = InteractionFragmentFactory.a(room, this.X.getW() == 1);
        this.G = a2;
        a2.setArguments(getArguments());
        this.U.a(this.G);
        this.r.a("data_room", room);
        RoomContext l = l();
        l.a().a(room);
        this.r.a("data_room_logger", this.t);
        if (getArguments() != null) {
            this.r.a("enter_from_effect_ad", Boolean.valueOf(getArguments().getBoolean("enter_from_effect_ad", false)));
            Serializable serializable = getArguments().getSerializable("live_effect_ad_log_extra_map");
            if (ZeusTransformUtils.instanceOf(serializable, HashMap.class)) {
                HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(serializable, HashMap.class, "com.byted.broadcast.lite");
                if (!hashMap.isEmpty()) {
                    this.r.a("live_effect_ad_log_extra_map", hashMap);
                }
            }
            room.adRawString = getArguments().getString("data_live_effect_ad_log_extra_string", "");
        }
        this.ag = room;
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsAnchor(false);
        }
        MessageStyleFormatter.a(false);
        EnterRoomExtra enterRoomExtra = null;
        if (this.X.getAa() != null && this.X.getAa().c() != null) {
            enterRoomExtra = this.X.getAa().c().b;
        }
        this.G.a(this.r, false, new e.a() { // from class: com.bytedance.android.livesdk.chatroom.f.3
            @Override // com.bytedance.android.live.room.e.a
            public void a(int i) {
                if (glide.this.X.getD() != LiveRoomState.LIVE_STARTED) {
                    return;
                }
                if (i == 3) {
                    glide.this.X.b(true);
                } else if (i == 2) {
                    glide.this.X.b(false);
                }
            }

            @Override // com.bytedance.android.live.room.e.a
            public void a(dp dpVar) {
                if (dpVar == null || glide.this.X.getD() != LiveRoomState.LIVE_STARTED) {
                    return;
                }
                glide.this.a(dpVar);
            }
        }, enterRoomExtra);
        l.c().a(Boolean.valueOf(this.G.h()));
        this.G.a(l);
        this.G.a(this.t);
        this.G.a(this.X.getZ());
        s();
        childFragmentManager.beginTransaction().add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), this.G.d(), "AbsInteractionFragment").commitAllowingStateLoss();
        this.G.d().getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$QYWaX7-i6joYgq6Zp8PNHB8NK7o
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                glide.this.b(lifecycleOwner, event);
            }
        });
        this.G.a(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$i5lwQboV7AJZeg6InSLuOVD5xfU
            @Override // java.lang.Runnable
            public final void run() {
                glide.this.c(room);
            }
        });
        l().t().a(room);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        FragmentActivity fragmentActivity;
        if (!event.equals(Lifecycle.Event.ON_START) || this.G == null || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || fragmentActivity.getWindow() == null || this.X.getW() != 1 || this.G == null || H().roomEventListener() == null) {
            return;
        }
        if (this.G.g() != null) {
            H().roomEventListener().onInteractionViewsAdapt(true, this.G.d().getView(), this.G.g(), (View) null, this.G.f());
        } else if (com.bytedance.android.livesdk.chatroom.utils.r.d(getArguments()) && ZeusTransformUtils.instanceOf(al.a(), ak.class)) {
            n.b c = al.a().c(ToolbarButton.DOUYIN_CLOSE);
            H().roomEventListener().onInteractionViewsAdapt(true, this.G.d().getView(), ZeusTransformUtils.instanceOf(c, p.class) ? ((p) ZeusTransformUtils.preCheckCast(c, p.class, "com.byted.broadcast.lite")).a() : null, (View) null, this.G.f());
        } else {
            H().roomEventListener().onInteractionViewsAdapt(true, this.G.d().getView(), (View) null, (View) null, this.G.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:19|(1:21)(2:37|(1:39)(7:40|23|24|25|26|(1:28)|29))|22|23|24|25|26|(0)|29) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0186, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0187, code lost:
    
        com.bytedance.android.live.core.b_.a.a(4, "LivePlayFragment", r13.getStackTrace());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void c(com.bytedance.android.livesdkapi.depend.model.live.Room r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.f.c(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    private void r() {
        com.bytedance.android.live.room.e eVar = this.G;
        if (eVar == null) {
            return;
        }
        eVar.c();
        if (!isDestroyed()) {
            try {
                getChildFragmentManager().beginTransaction().remove(this.G.d()).commitNowAllowingStateLoss();
            } catch (Exception e) {
                com.bytedance.android.livesdk.log.j.b().a(6, e.getStackTrace());
            }
        }
        this.G = null;
        this.U.a((com.bytedance.android.live.room.e) null);
    }

    private void s() {
        ILivePlayerClient iLivePlayerClient;
        if (!I() && (iLivePlayerClient = this.V) != null && iLivePlayerClient.isPlaying()) {
            this.X.j(this.V.isVideoHorizontal());
        }
        this.r.a("cmd_video_orientation_changed", new bb(this.X.getX(), this.X.getY()));
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.e.a
    public void b() {
        if (!o()) {
            t();
            return;
        }
        com.bytedance.android.livesdk.chatroom.detail.e eVar = this.ah;
        if ((eVar == null || !eVar.a(getArguments())) && !this.X.getB()) {
            if (this.y.getVisibility() != 0) {
                this.y.setVisibility(0);
            }
            this.A.setVisibility(8);
            this.A.a();
            this.z.setVisibility(8);
            this.B.setVisibility(8);
            this.C.setVisibility(0);
            com.bytedance.android.livesdk.chatroom.detail.d dVar = this.t;
            if (dVar != null) {
                dVar.D();
            }
        }
    }

    private void t() {
        com.bytedance.android.livesdk.chatroom.detail.e eVar = this.ah;
        if (eVar != null) {
            eVar.a();
        }
        this.C.setVisibility(8);
        if (this.y.getVisibility() != 8) {
            this.y.setVisibility(8);
        }
        ILiveParentLoadingView iLiveParentLoadingView = this.O;
        if (iLiveParentLoadingView != null) {
            iLiveParentLoadingView.hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(dp dpVar) {
        RoomSession roomSession;
        if (!isAdded() || (roomSession = this.X) == null || roomSession.getJ() == null) {
            return;
        }
        boolean z = dpVar.a() == 2;
        if (z == this.X.getO()) {
            return;
        }
        this.X.c(z);
        if (this.X.getO()) {
            this.U.a("illegal Status");
            b(dpVar.a);
        } else {
            if (this.V != null && Boolean.TRUE.equals(this.V.getEventHub().getPlaying().getValue())) {
                this.U.a("recover from illegal status", false);
            }
            E();
        }
    }

    public void a(LandscapeSpiltAreaShowEvent landscapeSpiltAreaShowEvent) {
        a(!landscapeSpiltAreaShowEvent.getShow());
    }

    private void a(boolean z) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        boolean z2 = this.ag != null && TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), this.ag.getOwnerUserId());
        if (z) {
            if (com.bytedance.android.livesdk.utils.b.b.a(z2, this.ag.isMediaRoom())) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.U.a.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.leftMargin = 0;
                this.U.a.setLayoutParams(marginLayoutParams);
                return;
            }
            return;
        }
        Room room = this.ag;
        boolean z3 = (room == null || room.mRoomAuthStatus == null || !this.ag.mRoomAuthStatus.isEnableLandscapeChat()) ? false : true;
        com.bytedance.ies.sdk.widgets.a aVar = this.r;
        boolean z4 = aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (!com.bytedance.android.livesdk.utils.b.b.a(z2, this.ag.isMediaRoom()) || !z3 || z4 || u()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.U.a.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams2.rightMargin = (int) UIUtils.dip2Px(context, 174.0f);
        if (com.bytedance.android.live.core.utils.n.a(context)) {
            marginLayoutParams2.leftMargin = UIUtils.getStatusBarHeight(context);
        }
        this.U.a.setLayoutParams(marginLayoutParams2);
    }

    private boolean u() {
        return com.bytedance.android.livesdk.al.h.k().j().isRecording() && com.bytedance.android.livesdk.al.h.k().j().isClearScreen();
    }

    public void a(ac acVar) {
        if (this.X.getD() != LiveRoomState.LIVE_STARTED) {
            return;
        }
        this.U.a(acVar);
    }

    public void a(final y yVar) {
        ILivePlayerClient iLivePlayerClient;
        int b = yVar.b();
        if (b != 7) {
            if (b == 11) {
                this.W.endRoom(EndReason.USER_KICK_OUT.INSTANCE);
            } else if (b == 20) {
                this.W.endRoom(EndReason.WATCHER_KIT_OUT.INSTANCE);
            } else if (b == 32) {
                this.U.o();
            } else if (b == 35) {
                RoomError roomError = new RoomError(206);
                roomError.setErrMsg("enter room permission error");
                roomError.setRoomErrorCode(206);
                roomError.setReason(EndReason.ENTER_FAILED.INSTANCE);
                this.W.endRoom(roomError);
            } else if (b == 39) {
                this.af = true;
                this.W.endRoom(EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE);
            } else if (b == 42) {
                this.U.n();
            } else if (b == 47) {
                ILivePlayerClient iLivePlayerClient2 = this.V;
                if (iLivePlayerClient2 != null) {
                    iLivePlayerClient2.mute();
                    this.d = true;
                }
            } else if (b == 48 && (iLivePlayerClient = this.V) != null && this.d) {
                iLivePlayerClient.unmute();
            }
        } else if (yVar.a() == null || this.ag == null) {
            this.W.endRoom(new EndReason.LIVE_END());
        } else if (yVar.a().getId() == this.ag.getId()) {
            this.W.endRoom(new EndReason.LIVE_END());
        }
        if (isResumed()) {
            int b2 = yVar.b();
            if (b2 == 5 || b2 == 6 || b2 == 8 || b2 == 17) {
                if (!getUserVisibleHint()) {
                    return;
                }
                if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
                    if (this.X.getW() == 1) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
                        return;
                    } else {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_horizontal_change_tip, "string", "ttlive_record_recording_horizontal_change_tip"));
                        return;
                    }
                }
                if (this.X.getZ() == LiveMode.THIRD_PARTY && this.X.getW() == 0 && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
                    return;
                }
                if (this.X.getW() == 1) {
                    com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "try user close by LiveEvent, action = " + yVar.b());
                    Bundle c = yVar.c();
                    a(yVar.b(), c != null && c.getBoolean("DATA_BOOLEAN_SKIP_INTERCEPTOR"));
                } else {
                    com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "close action cause to hide interaction; id" + this.X.getAl());
                    a(new HorizontalPlayEvent(1));
                }
            } else if (b2 == 49) {
                this.W.endRoom(new EndReason.LIVE_END_NO_INTERCEPT());
            }
            if (this.X.getD() != LiveRoomState.LIVE_STARTED) {
                return;
            }
            int b3 = yVar.b();
            if (b3 == 10 || b3 == 24) {
                this.W.enterRoom();
                return;
            }
            if (b3 == 26) {
                if (getLiveRoomListener() == null) {
                    return;
                }
                if (H() != null && this.X.getW() != 0 && !this.G.e()) {
                    b(yVar.a());
                }
                if (getLiveRoomListener().dislike(yVar.a()) && getView() != null) {
                    getView().getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (b3 == 33) {
                this.U.n();
                return;
            }
            if (b3 == 30) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.r.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (com.bytedance.android.live.liveinteract.api.l.b(intValue, 2)) {
                    UIUtils.setViewVisibility(this.x, 0);
                    return;
                }
                if (com.bytedance.android.live.liveinteract.api.l.b(intValue, 4) || com.bytedance.android.live.liveinteract.api.l.b(intValue, 64)) {
                    return;
                }
                float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                if (Lists.notEmpty(this.X.u())) {
                    l.a(this.w, new ImageModel((String) null, this.X.u()), (com.facebook.imagepipeline.k.d) new aj(5, screenWidth, (aj.a) null));
                } else {
                    l.a(this.w, "res://" + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName() + "/" + ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"), (com.facebook.imagepipeline.k.d) new aj(5, screenWidth, (aj.a) null));
                }
                if (((BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite")).getEnable()) {
                    return;
                }
                this.U.a("anchor leave");
                return;
            }
            if (b3 == 31) {
                if (!((BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite")).getEnable()) {
                    this.U.a("anchor back", false);
                }
                UIUtils.setViewVisibility(this.x, 8);
                return;
            }
            if (b3 == 37) {
                Room a2 = yVar.a();
                if (a2 == null) {
                    return;
                }
                HashMap hashMap = new HashMap();
                Bundle arguments = getArguments();
                boolean z = arguments.getBoolean("enter_from_dou_plus", false);
                boolean z2 = arguments.getBoolean("enter_from_effect_ad", false);
                String str = "live_ad";
                if (z) {
                    Serializable serializable = arguments.getSerializable("live_douplus_log_extra");
                    if (ZeusTransformUtils.instanceOf(serializable, HashMap.class)) {
                        hashMap = (HashMap) ZeusTransformUtils.preCheckCast(serializable, HashMap.class, "com.byted.broadcast.lite");
                    }
                } else if (z2) {
                    Serializable serializable2 = arguments.getSerializable("live_effect_ad_log_extra_map");
                    if (ZeusTransformUtils.instanceOf(serializable2, HashMap.class)) {
                        hashMap = (HashMap) ZeusTransformUtils.preCheckCast(serializable2, HashMap.class, "com.byted.broadcast.lite");
                    }
                } else {
                    str = "";
                }
                ((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite")).dislikeRoomForDouyin(a2.getId(), a2.getOwner().getId(), a2.getRequestId(), "", this.t.i(), this.t.j(), (String) ZeusTransformUtils.preCheckCast(hashMap.get("ad_id"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(hashMap.get("value"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(hashMap.get("log_extra"), String.class, "com.byted.broadcast.lite"), str, 2).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$8Kh-PeKCzx7ZWtd11jCI5C48TQY
                    public final void accept(Object obj) {
                        glide.this.a(yVar, (com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$baxQJ54ddpY4aD10JTzaM8TZVLs
                    public final void accept(Object obj) {
                        glide.this.b((Throwable) obj);
                    }
                });
                if (H().roomEventListener() != null) {
                    H().roomEventListener().onDislikeItem(this.X.getAl());
                    return;
                }
                return;
            }
            if (b3 == 38 && getLiveRoomListener() != null) {
                getLiveRoomListener().douyinDislike(yVar.a(), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(y yVar, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (getLiveRoomListener() != null) {
            getLiveRoomListener().douyinDislike(yVar.a(), false);
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_dislike_video_success_douyin, "string", "ttlive_dislike_video_success_douyin"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    private boolean v() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_LONG_PRESS_IN_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private void b(Room room) {
        Context context;
        if (!v() || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || room == null || room.isStar() || room.isKoiRoom()) {
            return;
        }
        new DislikeOptionsDialog(context, room, this.t.i()).show();
    }

    public void a(JumpToOtherRoomEvent jumpToOtherRoomEvent) {
        if (getUserVisibleHint()) {
            if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
                return;
            }
            com.bytedance.android.livesdk.log.j.b().a("ttlive_room", "received JumpToOtherRoomEvent");
            if (jumpToOtherRoomEvent.roomId != this.X.getAl() || jumpToOtherRoomEvent.sameRoomRefresh) {
                long j = jumpToOtherRoomEvent.enterExtra.getLong("live.intent.extra.FROM_PORTAL_ID");
                if (j > 0) {
                    com.bytedance.android.livesdk.log.j.b().a("ttlive_portal", "preparing jump bundle, portalId=" + j + " originatingRoomId=" + this.X.getAl());
                    jumpToOtherRoomEvent.enterExtra.putInt("back_source", 4);
                    com.bytedance.android.livesdk.chatroom.helper.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.r, jumpToOtherRoomEvent.enterExtra);
                    jumpToOtherRoomEvent.enterExtra.putLong("live.intent.extra.ORIGINATING_ROOM_ID", this.X.getAl());
                }
                IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
                if (iMicRoomService != null && iMicRoomService.isMicRoom(getCurRoom())) {
                    jumpToOtherRoomEvent.enterExtra.putString("mic_room_jump_type", iMicRoomService.getChangeTypeForLog());
                }
                b(jumpToOtherRoomEvent);
            }
        }
    }

    private void a(v vVar) {
        if (!isResumed()) {
            if (vVar.a == 4) {
                this.U.a.setVisibility(0);
                return;
            }
            return;
        }
        if (this.X.getD() != LiveRoomState.LIVE_STARTED) {
            return;
        }
        if (3 == vVar.a) {
            this.U.a(true);
            this.U.o();
            this.U.a.setVisibility(4);
            t();
            return;
        }
        if (4 == vVar.a) {
            this.U.a.setVisibility(0);
            if (this.U.getS() && this.X.getJ().f().getValue() != Boolean.TRUE) {
                this.U.a(false);
                this.U.n();
            }
            if (this.X.getO()) {
                this.V.mute();
            }
        }
    }

    private void a(u uVar) {
        if (!isViewValid() || this.X == null) {
            return;
        }
        if (uVar.a == 0) {
            LivePlayerWidget livePlayerWidget = this.U;
            if (livePlayerWidget != null) {
                livePlayerWidget.b(true);
            }
            if (this.ag.isLiveTypeAudio()) {
                this.w.setVisibility(8);
                this.D.setVisibility(8);
                this.E.setVisibility(8);
                this.F.setVisibility(8);
            }
            if (this.X.getAi() != null) {
                this.X.getAi().getInAnchorInteractMode().setValue(true);
            }
            this.X.d(true);
            return;
        }
        if (uVar.a == 1) {
            LivePlayerWidget livePlayerWidget2 = this.U;
            if (livePlayerWidget2 != null) {
                livePlayerWidget2.b(false);
            }
            if (this.ag.isLiveTypeAudio()) {
                this.w.setVisibility(0);
                this.D.setVisibility(0);
                this.E.setVisibility(0);
                this.F.setVisibility(0);
            }
            if (this.X.getAi() != null) {
                this.X.getAi().getInAnchorInteractMode().setValue(false);
            }
            this.X.d(false);
            this.U.p();
            com.bytedance.ies.sdk.widgets.a aVar = this.r;
            if (aVar != null) {
                aVar.a("cmd_audience_add_pk_background", false);
            }
        }
    }

    private void b(u uVar) {
        if (isViewValid()) {
            if (uVar.a == 6) {
                this.X.f(true);
            } else if (uVar.a == 7) {
                this.X.f(false);
            }
            this.U.a(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "onGameStateChanged");
        }
    }

    private void a(af afVar) {
        if (isViewValid()) {
            if (afVar.c == 1) {
                LivePlayerWidget livePlayerWidget = this.U;
                if (livePlayerWidget != null) {
                    livePlayerWidget.b(true);
                }
                this.X.d(true);
                this.X.e(true);
            } else if (afVar.c == 2) {
                LivePlayerWidget livePlayerWidget2 = this.U;
                if (livePlayerWidget2 != null) {
                    livePlayerWidget2.b(false);
                }
                this.X.d(false);
                this.X.e(false);
            }
            ILivePlayerClient iLivePlayerClient = this.V;
            if (iLivePlayerClient != null) {
                kotlin.n videoSize = iLivePlayerClient.getVideoSize();
                if (((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                    return;
                }
                this.U.a(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "onPkStateChanged");
            }
        }
    }

    private void b(boolean z) {
        ILivePlayerClient iLivePlayerClient;
        if (!isViewValid() || (iLivePlayerClient = this.V) == null) {
            return;
        }
        kotlin.n videoSize = iLivePlayerClient.getVideoSize();
        if (((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0 || ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0 || getView().getWidth() <= 0 || getView().getHeight() <= 0 || this.q == z) {
            return;
        }
        this.q = z;
        w();
    }

    private void w() {
        ILivePlayerClient iLivePlayerClient;
        if ((this.X.getZ() == LiveMode.THIRD_PARTY && this.X.getW() == 0) || (iLivePlayerClient = this.V) == null) {
            return;
        }
        final kotlin.n videoSize = iLivePlayerClient.getVideoSize();
        if (((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            return;
        }
        this.U.a(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "onAudienceStateChange");
        if (this.X.getZ() > 0) {
            return;
        }
        if (getView().getWidth() == 0) {
            getView().post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.f.4
                @Override // java.lang.Runnable
                public void run() {
                    glide.this.a(((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                }
            });
        } else {
            a(((Integer) ZeusTransformUtils.preCheckCast(videoSize.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(videoSize.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        if (getView() == null || getView().getWidth() <= 0 || getView().getHeight() <= 0 || i <= 0 || i2 <= 0) {
            return;
        }
        float f = i;
        float width = getView().getWidth() / f;
        float f2 = i2;
        float height = getView().getHeight() / f2;
        if (width <= height) {
            width = height;
        }
        float width2 = ((f * width) - getView().getWidth()) / 2.0f;
        float height2 = ((f2 * width) - getView().getHeight()) / 2.0f;
        if (this.q) {
            int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
            if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 4) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 64)) {
                return;
            }
            ObjectAnimator.ofFloat(this.U.a.getRenderView().getSelfView(), "translationX", 0.0f, -width2).setDuration(800L).start();
            ObjectAnimator.ofFloat(this.U.a.getRenderView().getSelfView(), "translationY", 0.0f, -height2).setDuration(800L).start();
            return;
        }
        float translationX = this.U.a.getTranslationX();
        if (ZeusTransformUtils.instanceOf(this.U.a.getRenderView(), View.class)) {
            translationX = ((View) ZeusTransformUtils.preCheckCast(this.U.a.getRenderView(), View.class, "com.byted.broadcast.lite")).getTranslationX();
        }
        if (translationX != 0.0f) {
            ObjectAnimator.ofFloat(this.U.a.getRenderView().getSelfView(), "translationX", translationX, 0.0f).setDuration(800L).start();
        }
        float translationY = this.U.a.getTranslationY();
        if (ZeusTransformUtils.instanceOf(this.U.a.getRenderView(), View.class)) {
            translationY = ((View) ZeusTransformUtils.preCheckCast(this.U.a.getRenderView(), View.class, "com.byted.broadcast.lite")).getTranslationY();
        }
        if (translationY != 0.0f) {
            ObjectAnimator.ofFloat(this.U.a.getRenderView().getSelfView(), "translationY", translationY, 0.0f).setDuration(800L).start();
        }
    }

    public void a(HorizontalPlayEvent horizontalPlayEvent) {
        if (this.G == null) {
            return;
        }
        boolean z = false;
        if (horizontalPlayEvent.what == 2) {
            if (!isViewValid() || this.X.getW() == 0) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (this.G != null && fragmentActivity != null && fragmentActivity.getWindow() != null && H().roomEventListener() != null) {
                H().roomEventListener().onInteractionViewsAdapt(false, this.G.d().getView(), (View) null, (View) null, this.G.f());
            }
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "WHAT_SWITCH_TO_HORIZONTAL event to hide interaction; id" + this.X.getAl());
            this.r.a("data_screen_orientation", 0);
            r();
            if (fragmentActivity != null) {
                this.r.a("data_has_change_screen_orientation", true);
                fragmentActivity.setRequestedOrientation(0);
                b(0);
            }
            this.X.k(true);
            this.X.k(true);
            return;
        }
        if (horizontalPlayEvent.what == 1) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity2 != null && fragmentActivity2.getWindow() != null) {
                if (this.ag != null && ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b() == this.ag.getOwnerUserId()) {
                    z = true;
                }
                if (aq.a && aq.b && !z) {
                    fragmentActivity2.getWindow().clearFlags(1024);
                } else if (com.bytedance.android.live.core.utils.n.a(fragmentActivity2, !com.bytedance.android.live.core.utils.al.a(this.X.getW()), z)) {
                    fragmentActivity2.getWindow().clearFlags(1024);
                }
            }
            if (horizontalPlayEvent.source.equals("login")) {
                com.bytedance.android.livesdk.ao.b.at.setValue("");
            }
            if (!isViewValid() || this.X.getW() == 1) {
                return;
            }
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "WHAT_SWITCH_TO_PORTRAIT event to hide interaction; id" + this.X.getAl());
            this.r.a("data_screen_orientation", 1);
            r();
            if (fragmentActivity2 != null) {
                this.r.a("data_has_change_screen_orientation", true);
                fragmentActivity2.setRequestedOrientation(1);
                b(1);
            }
            this.X.k(true);
            if ("source_for_share_request_landscape".equals(horizontalPlayEvent.source)) {
                this.r.a("data_pending_show_share_dialog", true);
            }
            if ("source_for_live_recharge".equals(horizontalPlayEvent.source)) {
                this.r.a("cmd_pending_show_recharge_dialog", horizontalPlayEvent.extra);
            }
        }
    }

    public void a(SwitchPlayStatusByNotifyEvent switchPlayStatusByNotifyEvent) {
        ILivePlayerClient iLivePlayerClient;
        if (this.ag == null || !getUserVisibleHint() || this.U == null || this.X == null || (iLivePlayerClient = this.V) == null) {
            return;
        }
        boolean isMute = iLivePlayerClient.isMute();
        boolean z = false;
        boolean booleanValue = this.V.getEventHub().getPlaying().getValue() != null ? ((Boolean) ZeusTransformUtils.preCheckCast(this.V.getEventHub().getPlaying().getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
        if (!isMute && booleanValue) {
            z = true;
        }
        if (z) {
            this.U.o();
            return;
        }
        if (isMute) {
            this.V.unmute();
        }
        this.U.d(true);
    }

    public void a(PauseByNotifyEvent pauseByNotifyEvent) {
        ILivePlayerClient iLivePlayerClient;
        if (this.ag == null || !getUserVisibleHint() || this.U == null || this.X == null || (iLivePlayerClient = this.V) == null) {
            return;
        }
        if ((iLivePlayerClient.getEventHub().getPlaying().getValue() != null ? ((Boolean) ZeusTransformUtils.preCheckCast(this.V.getEventHub().getPlaying().getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false) && (!this.V.isMute())) {
            this.U.o();
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.ap apVar) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite")) && this.X.getD() == LiveRoomState.LIVE_STARTED) {
            if (!TTLiveSDKContext.getHostService().g().d()) {
                this.ao.add(TTLiveSDKContext.getHostService().g().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("report").build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$-45kV3FKoNfkwVWN51nR0smv_bQ
                    public final void accept(Object obj) {
                        glide.a((com.bytedance.android.live.base.model.user.h) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$QDZZMwNNPkSbOsPox3uty54reHM
                    public final void accept(Object obj) {
                        glide.a((Throwable) obj);
                    }
                }));
                return;
            }
            UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), String.class, "com.byted.broadcast.lite"));
            urlBuilder.addParam("web_bg_color", "%2300000000");
            urlBuilder.addParam("sec_target_anchor_id", apVar.a());
            urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, apVar.b());
            urlBuilder.addParam("user_id", apVar.c());
            urlBuilder.addParam("is_full_page", 0);
            urlBuilder.addParam("reported_user_id", TextUtils.isEmpty(apVar.d()) ? apVar.e() : apVar.d());
            urlBuilder.addParam("target_audience_id", apVar.d());
            urlBuilder.addParam("target_audience_open_id", apVar.d());
            urlBuilder.addParam("sec_target_audience_id", apVar.e());
            urlBuilder.addParam("report_scene", apVar.f());
            urlBuilder.addParam("show_type", apVar.g());
            urlBuilder.addParam("report_type", TextUtils.equals(apVar.a(), apVar.c()) ? "report_anchor" : "report_user");
            urlBuilder.addParam("is_reported_user_authorized", apVar.h() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            urlBuilder.addParam("anchor_ab_type", ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_ANCHOR_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            if (a2 != null) {
                urlBuilder.addParam("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite"));
                urlBuilder.addParam("enter_method", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite"));
                urlBuilder.addParam("action_type", (String) ZeusTransformUtils.preCheckCast(a2.a().get("action_type"), String.class, "com.byted.broadcast.lite"));
                if (a2.a().get("video_id") != null) {
                    urlBuilder.addParam("video_id", (String) ZeusTransformUtils.preCheckCast(a2.a().get("video_id"), String.class, "com.byted.broadcast.lite"));
                }
            }
            com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
            if (a2 != null) {
                urlBuilder.addParam("request_id", (String) ZeusTransformUtils.preCheckCast(a3.a().get("request_id"), String.class, "com.byted.broadcast.lite"));
                urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, (String) ZeusTransformUtils.preCheckCast(a3.a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite"));
                urlBuilder.addParam("anchor_id", (String) ZeusTransformUtils.preCheckCast(a3.a().get("anchor_id"), String.class, "com.byted.broadcast.lite"));
            }
            int i = AnonymousClass8.a[this.X.getZ().ordinal()];
            urlBuilder.addParam("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
            urlBuilder.addParam("room_layout", this.X.getM().isMediaRoom() ? "media" : "normal");
            String build = urlBuilder.build();
            if (this.X.getW() == 0) {
                this.p = build;
                com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "ReportAnchorEvent cause to hide interaction; id" + this.X.getAl());
                a(new HorizontalPlayEvent(1, "report"));
                return;
            }
            a(build);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    /* compiled from: LivePlayFragment.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.f$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LiveMode.values().length];
            a = iArr;
            try {
                iArr[LiveMode.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LiveMode.THIRD_PARTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a(String str) {
        if (isViewValid()) {
            LiveDialogFragment liveDialogFragment = this.I;
            if (liveDialogFragment == null || !liveDialogFragment.isShowing()) {
                DisplayMetrics displayMetrics = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics();
                int i = (int) (displayMetrics.widthPixels / displayMetrics.density);
                int i2 = (int) (displayMetrics.heightPixels / displayMetrics.density);
                if (i2 < i) {
                    i = i2;
                    i2 = i;
                }
                this.I = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str).c(i).d((int) (i2 * 0.7f)).g(80).d(true).b(true).h(0).e(false).a();
                LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.I);
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!TextUtils.isEmpty(this.p)) {
            a(this.p);
            this.p = "";
        }
        if (this.K != null && configuration.orientation == 1) {
            final boolean showGiftPanel = this.K.getShowGiftPanel();
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.r.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_bundle_is_anchor", booleanValue);
            bundle.putString("KEY_CHARGE_REASON", "click");
            this.J = ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), bundle, this.r, new com.bytedance.android.live.wallet.c() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$7koSRzyPjcaIbGtHdRAXbSnOwdo
                public final void onDismiss(DialogInterface dialogInterface) {
                    glide.this.a(showGiftPanel, dialogInterface);
                }
            });
            this.K = null;
        }
        this.u.b(configuration.orientation);
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, DialogInterface dialogInterface) {
        if (this.ag == null || !z || com.bytedance.android.live.m.e.a(IGiftCoreService.class) == null) {
            return;
        }
        ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(this.ag.getOwner());
    }

    public boolean onBackPressed() {
        HashMap hashMap = new HashMap();
        hashMap.put("leave_type", "draw");
        com.bytedance.android.livesdk.log.h.a().a("live_leave", hashMap, new Object[]{s.class, Room.class});
        if (!isAdded()) {
            return false;
        }
        List fragments = getChildFragmentManager().getFragments();
        if (fragments != null) {
            Iterator it = fragments.iterator();
            while (it.hasNext()) {
                Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(it.next(), Fragment.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(fragment, OnBackPressedListener.class) && ((OnBackPressedListener) ZeusTransformUtils.preCheckCast(fragment, OnBackPressedListener.class, "com.byted.broadcast.lite")).onBackPressed()) {
                    return true;
                }
            }
        }
        B();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        a(i, false);
    }

    private void a(final int i, boolean z) {
        IHostCommerceServiceLive i2;
        if (z || this.X.getO() || ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() == null || (i2 = TTLiveSDKContext.getHostService().i()) == null || !i2.shouldBlockEndSession((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), false)) {
            if (this.X.getD() == LiveRoomState.LIVE_STARTED && !this.X.getO()) {
                if (getLiveRoomListener() == null || !getLiveRoomListener().onInterceptUserClose()) {
                    if (z) {
                        d(i);
                    } else {
                        Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$PaV8eiEMAHUVqeUOXLgmptwgEjc
                            @Override // java.lang.Runnable
                            public final void run() {
                                glide.this.f(i);
                            }
                        };
                        if (!this.G.a(runnable, false)) {
                            runnable.run();
                        }
                    }
                }
            } else if (!z && i == 8 && getLiveRoomListener() != null && getLiveRoomListener().onInterceptBackRoom()) {
                return;
            } else {
                d(i);
            }
            B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(int i) {
        if (i == 8 && getLiveRoomListener() != null && getLiveRoomListener().onInterceptBackRoom()) {
            return;
        }
        d(i);
    }

    private void d(int i) {
        if (Build.VERSION.SDK_INT >= 21 && VideoFloatWindowHelper.a.h() && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.X.ah() != null) {
            e(i);
        } else {
            A();
        }
    }

    private void e(int i) {
        boolean z = com.bytedance.android.livesdk.floatwindow.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.co.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (i != 6 || z) {
            if (i == 8 && z) {
                z();
                return;
            } else {
                this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
                return;
            }
        }
        long longValue = ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gy.getValue(), Long.class, "com.byted.broadcast.lite")).longValue();
        LongSparseArray longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gz.getValue(), LongSparseArray.class, "com.byted.broadcast.lite");
        boolean z2 = (longSparseArray == null || longSparseArray.get(getCurRoom().getId()) == null) ? false : true;
        boolean z3 = System.currentTimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(l().C().c(), Long.class, "com.byted.broadcast.lite")).longValue() > TimeUnit.MINUTES.toMillis(1L);
        boolean z4 = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gA.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() >= 3;
        if (at.b(longValue) && z2 && z3 && !z4) {
            x();
        } else {
            this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
        }
    }

    private void x() {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        com.bytedance.android.uicomponent.modaldialog.Action aVar = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_toutiao_float_window_cancel, "string", "ttlive_toutiao_float_window_cancel")));
        aVar.a(new a.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$LGbfPq1eDBbl4MpTOYnDxOKW42I
            public final void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
                glide.this.b(bVar);
            }
        });
        arrayList.add(aVar);
        com.bytedance.android.uicomponent.modaldialog.Action aVar2 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar2.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_toutiao_float_window_open_now, "string", "ttlive_toutiao_float_window_open_now")));
        aVar2.a(new a.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$dFHi4gVmmtW4Ufc7LWpMRbJvQ2Y
            public final void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
                glide.this.a(bVar);
            }
        });
        arrayList.add(aVar2);
        com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog k = new b.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_toutiao_float_window_title, "string", "ttlive_toutiao_float_window_title"))).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_toutiao_float_window_content, "string", "ttlive_toutiao_float_window_content"))).a(arrayList).k();
        com.bytedance.android.livesdk.log.h.a().a("livesdk_small_window_popup_show", new HashMap(), new Object[]{s.class, Room.class});
        k.setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
        com.bytedance.android.livesdk.ao.b.gA.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gA.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() + 1));
        bVar.dismiss();
        this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            new PlaySettingDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).show();
            bVar.dismiss();
        }
    }

    private void y() {
        LongSparseArray<Long> longSparseArray;
        if (at.b(((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gy.getValue(), Long.class, "com.byted.broadcast.lite")).longValue())) {
            longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gz.getValue(), LongSparseArray.class, "com.byted.broadcast.lite");
        } else {
            longSparseArray = new LongSparseArray<>();
            com.bytedance.android.livesdk.ao.b.gy.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        if (getCurRoom() == null || longSparseArray == null) {
            return;
        }
        longSparseArray.put(getCurRoom().getId(), Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.ao.b.gz.setValue(longSparseArray);
    }

    private void z() {
        if (!getUserVisibleHint()) {
            Log.e("LivePlayFragment", "handleToutiaoFloatWindow getUserVisibleHint = false");
            this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
            return;
        }
        if (this.X == null) {
            Log.e("LivePlayFragment", "handleToutiaoFloatWindow roomsession == null");
            this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
            return;
        }
        if (getCurRoom() != null && getArguments() != null) {
            HashMap hashMap = new HashMap();
            com.bytedance.android.livesdk.log.h.a().a("livesdk_small_window_open", hashMap, new Object[]{s.class, Room.class});
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            String str = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
            String str2 = a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
            String str3 = a2.a().containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("action_type"), String.class, "com.byted.broadcast.lite") : "";
            if (str != null) {
                hashMap.put("enter_from_merge", str);
            }
            if (str2 != null) {
                hashMap.put("enter_method", str2);
            }
            if (str3 != null) {
                hashMap.put("action_type", str3);
            }
            hashMap.put("request_id", getCurRoom().getRequestId());
            hashMap.put("anchor_id", String.valueOf(getCurRoom().getOwnerUserId()));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(getCurRoom().getId()));
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, getCurRoom().getLog_pb());
            if (getCurRoom() != null) {
                hashMap.put("room_layout", getCurRoom().isMediaRoom() ? "media" : "normal");
                hashMap.put("live_type", ar.a.a(getCurRoom().getStreamType()));
                hashMap.put("windows_type", "in");
            }
            if (!(this.X.getJ().f().getValue() == Boolean.TRUE) && this.X.ah() != null && this.X.ah().isPlaying()) {
                kotlin.n videoSize = this.X.ah().getVideoSize();
                Log.e("LivePlayFragment", "handleToutiaoFloatWindow call hostapi");
                Room curRoom = getCurRoom();
                this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
                ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).showToutiaoFloatWindow(new FloatWindowContext(curRoom, videoSize, getArguments(), hashMap), new IFloatWindowPermissionCallback() { // from class: com.bytedance.android.livesdk.chatroom.f.5
                    @Override // com.bytedance.android.livehostapi.business.depend.floatwindow.IFloatWindowPermissionCallback
                    public void onGotoPermission() {
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.floatwindow.IFloatWindowPermissionCallback
                    public void onCancel() {
                        glide.this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
                    }
                });
                return;
            }
            this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
            return;
        }
        this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
    }

    private void A() {
        if (this.t != null && this.X.getD() == LiveRoomState.LIVE_STARTED) {
            this.t.p();
            this.t.d(this.r);
        }
        this.W.endRoom(EndReason.USER_CLOSE.INSTANCE);
    }

    private void B() {
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a2 != null && a2.a() != null && a2.a().containsKey("previous_enter_method")) {
            a2.a().remove("previous_enter_method");
        }
        if (a2 != null && a2.a() != null && a2.a().containsKey("previous_enter_from_merge")) {
            a2.a().remove("previous_enter_from_merge");
        }
        com.bytedance.android.livesdk.chatroom.detail.d dVar = this.t;
        if (dVar != null) {
            dVar.d(this.r);
        }
    }

    private void b(final JumpToOtherRoomEvent jumpToOtherRoomEvent) {
        if (this.X.getD() == LiveRoomState.LIVE_STARTED) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$coBuVhmHXKEpqGMy802ZcSXO7D4
                @Override // java.lang.Runnable
                public final void run() {
                    glide.this.c(jumpToOtherRoomEvent);
                }
            };
            if (this.G.a(runnable, true)) {
                return;
            }
            runnable.run();
            return;
        }
        this.W.endRoom(EndReason.JUMP_TO_OTHER.INSTANCE);
        if (getLiveRoomListener() != null) {
            getLiveRoomListener().jump2Other(jumpToOtherRoomEvent.roomId, jumpToOtherRoomEvent.enterLiveSource, jumpToOtherRoomEvent.enterExtra, jumpToOtherRoomEvent.jumpSource, jumpToOtherRoomEvent.isBackPreRoom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(JumpToOtherRoomEvent jumpToOtherRoomEvent) {
        this.W.endRoom(EndReason.JUMP_TO_OTHER.INSTANCE);
        if (getLiveRoomListener() != null) {
            getLiveRoomListener().jump2Other(jumpToOtherRoomEvent.roomId, jumpToOtherRoomEvent.enterLiveSource, jumpToOtherRoomEvent.enterExtra, jumpToOtherRoomEvent.jumpSource, jumpToOtherRoomEvent.isBackPreRoom);
        }
    }

    private void C() {
        int a2;
        if (isAdded() && isViewValid() && this.al) {
            if (n() == null || !((a2 = n().a(getArguments(), "reason_live_finish")) == 1 || a2 == 2)) {
                ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).setPlayingGame(false);
                com.bytedance.android.live.room.e eVar = this.G;
                if (eVar != null) {
                    eVar.c();
                }
                if (getLiveRoomListener() != null) {
                    getLiveRoomListener().hideAllTips();
                }
                com.bytedance.ies.sdk.widgets.a aVar = this.r;
                if (aVar != null) {
                    aVar.a("cmd_on_live_end_fragment_show", new Object());
                }
                t();
                if (this.ag != null) {
                    ((IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, "com.byted.broadcast.lite")).getLiveRoomController(this.ag.getRoomTag()).onLiveFinished();
                }
                com.bytedance.android.livesdk.lifecycle.a aVar2 = (com.bytedance.android.livesdk.lifecycle.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.lifecycle.a.class), com.bytedance.android.livesdk.lifecycle.a.class, "com.byted.broadcast.lite");
                if (aVar2 != null) {
                    Room room = this.ag;
                    aVar2.onEndSession((room == null || room.getIdStr() == null) ? "unknown" : this.ag.getIdStr());
                }
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity != null) {
                    fragmentActivity.sendBroadcast(new Intent("com.bytedance.android.livesdk.chatroom.miniapp.LiveStreamEndReceiver"));
                }
                if (this.X.getW() == 0) {
                    this.X.a(1);
                    ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).setRequestedOrientation(1);
                }
                com.bytedance.ies.sdk.widgets.a aVar3 = this.r;
                if (aVar3 != null) {
                    aVar3.a("cmd_on_live_end_fragment_show", new Object());
                }
                com.bytedance.android.livesdk.ak.a.a().a(new LiveEndEvent());
                if (this.L == null) {
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    Fragment findFragmentByTag = childFragmentManager.findFragmentByTag("LiveEndFragment");
                    if (findFragmentByTag == null) {
                        Room m = this.X.getM();
                        if (m == null) {
                            return;
                        }
                        if (!TextUtils.isEmpty(this.X.getF().getH()) && !TextUtils.equals(this.X.getF().getH(), m.getOwnerUserId())) {
                            this.X.h(true);
                        }
                        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
                        if (iMicRoomService != null) {
                            iMicRoomService.setPseudoLiving(this.X.getT());
                        }
                        LiveAudienceEndFragmentV2 liveAudienceEndFragmentV2 = new LiveAudienceEndFragmentV2();
                        this.L = liveAudienceEndFragmentV2;
                        liveAudienceEndFragmentV2.a(this.r);
                        this.L.a((iMicRoomService == null || !iMicRoomService.isMicRoom(m) || iMicRoomService.isLoyalAudience()) ? false : true);
                        this.L.a(m, new OnBackPressedListener() { // from class: com.bytedance.android.livesdk.chatroom.f.6
                            public boolean onBackPressed() {
                                com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "user close on end fragment");
                                glide.this.c(8);
                                return true;
                            }
                        }, this.t.h(), getArguments());
                        childFragmentManager.beginTransaction().add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), (Fragment) ZeusTransformUtils.preCheckCast(this.L, Fragment.class, "com.byted.broadcast.lite"), "LiveEndFragment").commitAllowingStateLoss();
                        ((Fragment) ZeusTransformUtils.preCheckCast(this.L, Fragment.class, "com.byted.broadcast.lite")).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$f$T56Nn5I3vmMLudR_BDZnVGy39bc
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                glide.this.a(lifecycleOwner, event);
                            }
                        });
                    } else {
                        this.L = (com.bytedance.android.live.room.f) ZeusTransformUtils.preCheckCast(findFragmentByTag, com.bytedance.android.live.room.f.class, "com.byted.broadcast.lite");
                    }
                    this.L.a(this.r);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (!event.equals(Lifecycle.Event.ON_START) || H().roomEventListener() == null || this.L == null) {
            return;
        }
        H().roomEventListener().onLiveEnd(this.L.getView(), this.L.a());
    }

    private void D() {
        if (this.L == null) {
            return;
        }
        if (!isDestroyed()) {
            getChildFragmentManager().beginTransaction().remove((Fragment) ZeusTransformUtils.preCheckCast(this.L, Fragment.class, "com.byted.broadcast.lite")).commitAllowingStateLoss();
        }
        this.L = null;
    }

    private void b(String str) {
        ILivePlayerClient iLivePlayerClient;
        if (!isViewValid() || (iLivePlayerClient = this.V) == null) {
            return;
        }
        iLivePlayerClient.mute();
    }

    private void E() {
        ILivePlayerClient iLivePlayerClient;
        if (!isViewValid() || (iLivePlayerClient = this.V) == null) {
            return;
        }
        iLivePlayerClient.unmute();
    }

    public void setUserVisibleHint(boolean z) {
        com.bytedance.ies.sdk.widgets.a aVar;
        super.setUserVisibleHint(z);
        this.al = z;
        j();
        if (getArguments() != null && h.a(getArguments()) != null) {
            Bundle a2 = h.a(getArguments());
            if (!z && a2 != null && a2.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && (aVar = this.r) != null) {
                aVar.a("data_from_back_scene", "");
            }
        }
        com.bytedance.android.live.room.f fVar = this.L;
        if (fVar != null) {
            fVar.setUserVisibleHint(z);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_OPTIMIZE_TTLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            bundle.putAll(getArguments());
        }
        bundle.putInt("live.SCREEN_ORIENTATION", this.X.getW());
        bundle.putString("live.REPORT_ANCHOR_URL", this.p);
        com.bytedance.ies.sdk.widgets.a aVar = this.r;
        bundle.putBoolean("enter_from_dou_plus", aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("enter_from_dou_plus", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        com.bytedance.ies.sdk.widgets.a aVar2 = this.r;
        bundle.putSerializable("live_douplus_log_extra", aVar2 == null ? null : (Serializable) ZeusTransformUtils.preCheckCast(aVar2.b("live_douplus_log_extra", new HashMap()), Serializable.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar3 = this.r;
        bundle.putBoolean("enter_from_effect_ad", aVar3 != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar3.b("enter_from_effect_ad", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        com.bytedance.ies.sdk.widgets.a aVar4 = this.r;
        bundle.putSerializable("live_effect_ad_log_extra_map", aVar4 != null ? (Serializable) ZeusTransformUtils.preCheckCast(aVar4.b("live_effect_ad_log_extra_map", new HashMap()), Serializable.class, "com.byted.broadcast.lite") : null);
        super.onSaveInstanceState(bundle);
    }

    public void a(aa aaVar) {
        if (getLiveRoomListener() != null) {
            getLiveRoomListener().onInputStateChange(aaVar.b);
        }
        b(aaVar);
    }

    private void b(aa aaVar) {
        int a2;
        int i;
        boolean a3 = com.bytedance.android.livesdk.utils.b.b.a(this.ag);
        boolean z = this.ag != null && TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), this.ag.getOwnerUserId());
        boolean z2 = this.X.getW() == 1;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (z2 || !com.bytedance.android.livesdk.utils.b.b.a(z, this.ag.isMediaRoom()) || !a3 || context == null) {
            return;
        }
        if (aaVar.b) {
            kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(this.r.b("data_video_size_pair", new kotlin.n(0, 0)), kotlin.n.class, "com.byted.broadcast.lite");
            if (((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0 || ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0) {
                a2 = an.a(498.0f);
            } else {
                a2 = an.b() - ((int) ((an.a() - (aaVar.a + an.a(48.0f))) * (((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue() / ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue())));
                if (com.bytedance.android.live.core.utils.n.a(context)) {
                    a2 -= an.c();
                }
            }
            i = aaVar.a + an.a(48.0f);
        } else {
            a2 = an.a(174.0f);
            i = 0;
        }
        UIUtils.updateLayoutMargin(this.U.a, com.bytedance.android.live.core.utils.n.a(context) ? UIUtils.getStatusBarHeight(context) : 0, -3, a2, i);
    }

    public void stopLiveAnimation() {
        com.bytedance.android.live.room.e eVar = this.G;
        if (eVar != null) {
            eVar.b();
        }
    }

    public void onPageScrollStateChanged(int i) {
        com.bytedance.android.live.room.e eVar = this.G;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -2119495053:
                if (a2.equals("cmd_video_replay_start")) {
                    c = 0;
                    break;
                }
                break;
            case -1924391290:
                if (a2.equals("cmd_game_state_change")) {
                    c = 1;
                    break;
                }
                break;
            case -1540323875:
                if (a2.equals("cmd_pk_state_change")) {
                    c = 2;
                    break;
                }
                break;
            case -1180299966:
                if (a2.equals("cmd_interact_state_change")) {
                    c = 3;
                    break;
                }
                break;
            case -1158979780:
                if (a2.equals("cmd_video_gift_start")) {
                    c = 4;
                    break;
                }
                break;
            case -1091008631:
                if (a2.equals("cmd_multi_state_change")) {
                    c = 5;
                    break;
                }
                break;
            case -422273786:
                if (a2.equals("data_interact_audience_video_translation")) {
                    c = 6;
                    break;
                }
                break;
            case -261927283:
                if (a2.equals("cmd_video_talkroom_state_change")) {
                    c = 7;
                    break;
                }
                break;
            case 694542470:
                if (a2.equals("cmd_equal_talkroom_state_change")) {
                    c = '\b';
                    break;
                }
                break;
            case 2068451544:
                if (a2.equals("cmd_save_back_record_preview_info")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                break;
            case 1:
                b((u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite"));
                return;
            case 2:
                a((u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite"));
                return;
            case 3:
                a((v) ZeusTransformUtils.preCheckCast(dVar.b(), v.class, "com.byted.broadcast.lite"));
                return;
            case 4:
                c(((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case 5:
                a((af) ZeusTransformUtils.preCheckCast(dVar.b(), af.class, "com.byted.broadcast.lite"));
                return;
            case 6:
                b(((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case 7:
                a((bc) ZeusTransformUtils.preCheckCast(dVar.b(), bc.class, "com.byted.broadcast.lite"));
                return;
            case '\b':
                a((com.bytedance.android.livesdk.chatroom.event.k) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.k.class, "com.byted.broadcast.lite"));
                return;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                F();
                break;
            default:
                return;
        }
        IMediaService iMediaService = (IMediaService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaService.class), IMediaService.class, "com.byted.broadcast.lite");
        if (iMediaService != null) {
            iMediaService.prepareReplayWidget(this.ae.findViewById(ZeusTransformUtils.mapRes(R.id.live_media_container, "id", "live_media_container")), true);
        }
    }

    private void F() {
        if (this.r != null) {
            com.bytedance.android.livesdk.audiencerecord.e eVar = new com.bytedance.android.livesdk.audiencerecord.e();
            eVar.a = this.U.a.getRenderView().getBitmap();
            eVar.b = this.U.a.getRenderView().getWidth();
            eVar.c = this.U.a.getRenderView().getHeight();
            this.r.a("data_save_back_record_preview_info", eVar);
        }
    }

    private void c(boolean z) {
        if (z) {
            this.Q = System.currentTimeMillis();
        } else if (this.Q > 0) {
            this.P += System.currentTimeMillis() - this.Q;
            this.Q = 0L;
        }
    }

    private void G() {
        if (this.ac <= 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.ac;
        long j = this.P;
        this.P = 0L;
        this.ac = 0L;
        if (j <= 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("duration_room", String.valueOf(currentTimeMillis));
        hashMap.put("duration_gift_effect", String.valueOf(j));
        hashMap.put("gift_effect_live_ratio", String.valueOf((j * 1.0d) / currentTimeMillis));
        hashMap.put("is_anchor", ((Boolean) ZeusTransformUtils.preCheckCast(this.r.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(getArguments().getInt("live.intent.extra.STREAM_TYPE", 0))));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_effect_show_summary", hashMap, new Object[]{Room.class, s.class});
    }

    public void a(int i) {
        ILivePlayerClient iLivePlayerClient;
        if (i != 0) {
            if (i == 2 && (iLivePlayerClient = this.V) != null) {
                iLivePlayerClient.mute();
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.V;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.unmute();
        }
    }

    public void setLiveRoomListener(ILiveRoomPlayFragment.LiveRoomListener liveRoomListener) {
        this.ap = (ILiveRoomPlayFragment.LiveRoomListener) ZeusTransformUtils.wrapperContextForParams(liveRoomListener, ILiveRoomPlayFragment.LiveRoomListener.class, "com.byted.broadcast.lite");
    }

    public ILiveRoomPlayFragment.LiveRoomListener getLiveRoomListener() {
        return this.ap;
    }

    private ILiveRoomPageFragment H() {
        Fragment parentFragment = getParentFragment();
        if (ZeusTransformUtils.instanceOf(parentFragment, g.class)) {
            return (ILiveRoomPageFragment) ZeusTransformUtils.preCheckCast(parentFragment, ILiveRoomPageFragment.class, "com.byted.broadcast.lite");
        }
        return new ILiveRoomPageFragment.Default();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LogEvent logEvent) {
        if (logEvent != null) {
            this.Z = logEvent.event;
        }
    }

    private void a(final com.bytedance.android.livesdk.chatroom.detail.d dVar) {
        if (com.bytedance.android.livesdk.chatroom.utils.k.a()) {
            DrawerLayout.SimpleDrawerListener simpleDrawerListener = new DrawerLayout.SimpleDrawerListener() { // from class: com.bytedance.android.livesdk.chatroom.f.7
                public void onDrawerOpened(View view) {
                    super.onDrawerOpened(view);
                    glide.this.r.a("DATA_DRAWER_LAYOUT_IS_OPEN", true);
                    if (glide.this.getUserVisibleHint() && glide.this.t != null) {
                        glide.this.t.n();
                        glide.this.t.e(glide.this.Z);
                    }
                    if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(glide.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                        com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(glide.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a("live.pref.SHOW_ENTRANCE_GUIDE", 3).c();
                    }
                    com.bytedance.android.livesdk.slideuptip.b.b();
                }

                public void onDrawerClosed(View view) {
                    com.bytedance.android.livesdk.chatroom.detail.d dVar2;
                    super.onDrawerClosed(view);
                    glide.this.r.a("DATA_DRAWER_LAYOUT_IS_OPEN", false);
                    if (!glide.this.getUserVisibleHint() || (dVar2 = dVar) == null) {
                        return;
                    }
                    dVar2.o();
                    dVar.f(glide.this.Z);
                    glide.this.Z = "";
                }
            };
            this.M = simpleDrawerListener;
            com.bytedance.android.livesdk.drawer.b.a(simpleDrawerListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.bytedance.android.live.room.e eVar = this.G;
        if (eVar == null || !eVar.h() || this.T == null || this.X.getZ() == LiveMode.AUDIO) {
            return;
        }
        this.T.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IRoomEngine J() {
        return this.W;
    }

    public void onEnter(Room room, EnterExtra enterExtra) {
        if (n() == null) {
            return;
        }
        n().b();
        getArguments().putBoolean("enter_room_succeed_tag", true);
        H().roomEventListener().onEnterRoom();
        if (this.am == null || this.an == null || !enterExtra.isOfficialChannel()) {
            return;
        }
        IRoomPlayer curRoomPlayer = LiveRoomPlayer.curRoomPlayer(this.X.getAl(), this.X.getT());
        this.an.getClient().stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        View createLivePlayerView = curRoomPlayer.createLivePlayerView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.X.getAl());
        this.an.getClient().stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.am.removeAllViews();
        this.am.addView(createLivePlayerView);
        this.U.a = createLivePlayerView;
        this.an = createLivePlayerView;
    }
}
