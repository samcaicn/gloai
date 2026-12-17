package com.bytedance.android.livesdk.chatroom.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.IGiftWidget;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameSEIWidget;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.profit.api.IProfitContext;
import com.bytedance.android.live.profit.api.InteractionLayerInfo;
import com.bytedance.android.live.profit.goldbox.ITobGoldBoxService;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.live.recharge.widget.RechargeWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.textmessage.api.ITextAudioService;
import com.bytedance.android.live.textmessage.util.g;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.IShareDialogListener;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.barrage.IBarrageWidget;
import com.bytedance.android.livesdk.ceremony.view.CeremonyBorderWidget;
import com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.api.StreamControlApi;
import com.bytedance.android.livesdk.chatroom.authroutine.IAuthActionRoutine;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.EmptyActionRoutine;
import com.bytedance.android.livesdk.chatroom.bl.c;
import com.bytedance.android.livesdk.chatroom.debug.DebugTestInfoWidget;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.event.DialogExpandEvent;
import com.bytedance.android.livesdk.chatroom.event.HideTopIndicatorEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveGuessDrawEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.chatroom.event.aw;
import com.bytedance.android.livesdk.chatroom.event.bb;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.model.am;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordGestureHelper;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.ui.a;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall;
import com.bytedance.android.livesdk.chatroom.view.SandboxWatermarkView;
import com.bytedance.android.livesdk.chatroom.viewmodel.CommonPopupModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomGuideModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.CommonGuideWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.CommonToastWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.EmptyGiftWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.EndWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.EnterAnimWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.FollowGuideWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.GuardWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveSceneWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.RoomPushWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopLeftActivityBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.UserPermissionCheckWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.VerifyCodeWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.DrawerGuideUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.DutyGiftToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastStatus;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarBehaviorData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.NewMessageCommand;
import com.bytedance.android.livesdk.chatroom.widget.AnimationLayer;
import com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateLandscapeWidget;
import com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateWidget;
import com.bytedance.android.livesdk.chatroom.widget.DebugInfoView;
import com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget;
import com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget;
import com.bytedance.android.livesdk.chatroom.widget.RoomContextInjector;
import com.bytedance.android.livesdk.chatroom.widget.ToastWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltManager;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.commonpop.CommonPopupAction;
import com.bytedance.android.livesdk.commonpop.CommonPopupMessageWidget;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveLynxProfileScheme;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.dislike.event.DislikeMenuEvent;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget;
import com.bytedance.android.livesdk.lottie.CommonLottieAnimationWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bf;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdk.message.model.ck;
import com.bytedance.android.livesdk.message.model.cp;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.ds;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdk.message.model.ed;
import com.bytedance.android.livesdk.message.model.ee;
import com.bytedance.android.livesdk.message.model.ep;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.k;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.commerce.param.IECEventParams;
import com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.event.NetworkChangeEvent;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.eventbus.LogEvent;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ILayoutConstraint;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.android.livesdkapi.util.WeakReferenceWrapper;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbsInteractionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends DialogFragment implements Observer<com.bytedance.ies.sdk.widgets.d>, com.bytedance.android.live.gift.b.c, com.bytedance.android.live.room.e, c.b, com.bytedance.android.livesdk.chatroom.view.a, com.bytedance.android.livesdk.chatroom.view.b, StickerWrapperWidget.a, OnBackPressedListener, WeakHandler.IHandler, com.bytedance.ies.a.a {
    private static final int a;
    private static boolean bU;
    protected InRoomBannerManager A;
    protected IShortTermIconFramework B;
    protected com.bytedance.ies.sdk.widgets.g C;
    protected LiveRecyclableWidget D;
    protected LiveToolbarWidget E;
    protected ICommentWidget F;
    protected LiveRoomUserInfoWidget G;
    protected FrameLayout H;
    protected ActivityTopRightBannerWidget I;
    protected int J;
    protected boolean K;
    protected LottieAnimationView L;
    protected View M;
    protected boolean N;
    protected boolean O;
    protected View P;
    protected GameAbsInteractionDelegate Q;
    protected boolean R;
    protected com.bytedance.android.live.pushstream.b S;
    protected LiveRecordWidget T;
    protected View U;
    protected float V;
    protected boolean W;
    protected boolean X;
    protected boolean Y;
    protected int Z;
    private User aA;
    private boolean aB;
    private List<com.bytedance.android.livesdk.l.a> aC;
    private com.bytedance.android.live.room.i aD;
    private boolean aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    private com.bytedance.android.livesdk.room.b.d aI;
    private com.bytedance.android.livesdk.room.b.c aJ;
    private SandboxWatermarkView aK;
    private com.bytedance.android.livesdk.common.h aL;
    private v aM;
    private DialogFragment aN;
    private z aO;
    private ak aP;
    private LiveDialogFragment aQ;
    private Dialog aR;
    private EnterAnimWidget aS;
    private StickerWrapperWidget aT;
    private LiveRoomNotifyWidget aU;
    private DutyGiftToolbarWidget aV;
    private FansRankListAnimationWidget aW;
    private com.bytedance.android.livesdk.rank.f aX;
    private GuardWidget aY;
    private Widget aZ;
    protected boolean aa;
    protected int ab;
    protected boolean ac;
    protected boolean ad;
    protected com.bytedance.android.live.textmessage.util.g ae;
    protected boolean af;
    com.bytedance.android.live.gift.b.b ag;
    public int ah;
    protected e.a ai;
    private EnterRoomExtra aj;
    private AnimationLayer ak;
    private View al;
    private View am;
    private View an;
    private View ao;
    private RelativeLayout.LayoutParams ap;
    private LiveDialogFragment aq;
    private boolean ar;
    private View as;
    private FrameLayout at;
    private com.bytedance.android.livesdk.chatroom.presenter.e au;
    private com.bytedance.android.livesdk.chatroom.presenter.j av;
    private com.bytedance.android.livesdk.chatroom.presenter.m aw;
    private VCDAuthorizationNotifyWidget ax;
    private GestureDetector ay;
    private com.bytedance.android.livesdk.v.a az;
    private EnumC0069a b;
    private int bA;
    private com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.v bB;
    private boolean bC;
    private boolean bD;
    private boolean bE;
    private int bF;
    private int bG;
    private List<com.bytedance.android.live.liveinteract.plantform.model.d> bH;
    private ILivePromotionActionListener bI;
    private IAuthActionRoutine bJ;
    private DialogInterface.OnKeyListener bK;
    private SingleObserver<com.bytedance.android.live.base.model.user.h> bL;
    private Dialog bM;
    private com.bytedance.android.live.gift.b.a bN;
    private boolean bO;
    private int bP;
    private int bQ;
    private int bR;
    private int bS;
    private boolean bT;
    private List<com.bytedance.android.livesdk.chatroom.g.f> bV;
    private com.bytedance.android.livesdk.chatroom.g.f bW;
    private List<View.OnTouchListener> bX;
    private List<DialogInterface.OnKeyListener> bY;
    private Runnable bZ;
    private RadioWidget ba;
    private RoomPushWidget bb;
    private IBarrageWidget bc;
    private RechargeWidget bd;
    private com.bytedance.android.live.broadcast.api.c.a be;
    private CommonToastWidget bf;
    private FollowGuideWidget bg;
    private UserPermissionCheckWidget bh;
    private EndWidget bi;
    private CommonGuideWidget bj;
    private IInteractGameSEIWidget bk;
    private com.bytedance.android.livesdk.user.f bl;
    private LinearLayout bm;
    private TextView bn;
    private TextView bo;
    private com.bytedance.android.live.broadcast.api.a.a bp;
    private com.bytedance.android.live.broadcast.api.c.e bq;
    private boolean br;
    private View bs;
    private View bt;
    private int bu;
    private boolean bv;
    private long bw;
    private DebugInfoView bx;
    private int by;
    private String bz;
    private EnumC0069a c;
    private Runnable ca;
    private Runnable cb;
    private final SingleObserver<com.bytedance.android.live.base.model.user.h> cc;
    private boolean cd;
    private LiveRecordGestureHelper ce;
    private View.OnTouchListener cf;
    private boolean cg;
    private com.bytedance.android.livesdk.m.a ch;
    private boolean ci;
    private String d;
    protected Room e;
    protected boolean f;
    protected boolean g;
    protected boolean h;
    protected boolean i;
    protected boolean j;
    protected boolean k;
    protected int l;
    public int m;
    protected View n;
    protected AnchorPauseTipsView o;
    protected View p;
    protected FrameLayout q;
    protected View r;
    protected GestureDetectLayout s;
    protected View t;
    protected HSImageView u;
    protected final CompositeDisposable v;
    protected WeakHandler w;
    protected LiveMode x;
    protected com.bytedance.ies.sdk.widgets.a y;
    protected RoomContext z;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(User user) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.chatroom.event.aj ajVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, String str3, JSONObject jSONObject) {
    }

    private boolean ak() {
        return true;
    }

    public void A() {
    }

    public abstract boolean B();

    public abstract GameAbsInteractionDelegate D();

    public boolean F() {
        return false;
    }

    public void M() {
    }

    public void a(float f) {
    }

    @Override // com.bytedance.android.live.room.e
    public void a(int i) {
    }

    public void a(int i, RelativeLayout.LayoutParams layoutParams, String str) {
    }

    public abstract void a(View view, Bundle bundle);

    public void a(View view, com.bytedance.android.livesdk.message.model.aq aqVar) {
    }

    public void a(RoomBannerBarEvent roomBannerBarEvent) {
    }

    public void a(RoomTopRightBannerEvent roomTopRightBannerEvent) {
    }

    public void a(c.f fVar) {
    }

    public void a(ShareParams.Builder builder) {
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.af afVar) {
    }

    public void a(HideTopIndicatorEvent hideTopIndicatorEvent) {
    }

    public void a(com.bytedance.android.livesdk.message.model.aa aaVar) {
    }

    public void a(dp dpVar) {
    }

    public void a(String str, int i, String str2) {
    }

    public void a(String str, am.a aVar) {
    }

    public void a(boolean z) {
    }

    public abstract boolean a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    public abstract boolean a(boolean z, boolean z2, boolean z3);

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void j(float f) {
    }

    public void b(int i) {
    }

    public void b(View view) {
    }

    public void b(com.bytedance.android.livesdk.message.model.aa aaVar) {
    }

    public void b(boolean z) {
    }

    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    public void c(MotionEvent motionEvent) {
    }

    public abstract boolean c(String str);

    @Override // com.bytedance.android.live.room.e
    public Fragment d() {
        return this;
    }

    public void d(String str) {
    }

    public void d(boolean z) {
    }

    public boolean d(MotionEvent motionEvent) {
        return false;
    }

    public View f() {
        return null;
    }

    public boolean h() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public void n() {
    }

    public void o() {
    }

    public void p() {
    }

    public void q() {
    }

    public abstract boolean s();

    public abstract boolean t();

    public abstract String u();

    public abstract g.a w();

    public void x() {
    }

    public a() {
        EnumC0069a enumC0069a = EnumC0069a.NORMAL;
        this.b = enumC0069a;
        this.c = enumC0069a;
        this.m = 0;
        this.v = new CompositeDisposable();
        this.w = new WeakHandler(this);
        this.aB = false;
        this.aC = new ArrayList();
        this.aE = false;
        this.aF = false;
        this.aG = false;
        this.aH = false;
        this.br = false;
        this.bv = false;
        this.bw = 0L;
        this.R = false;
        this.bC = false;
        this.bD = false;
        this.bE = false;
        this.bF = 24;
        this.bG = 0;
        this.Z = -1;
        this.bH = new ArrayList();
        this.aa = false;
        this.ab = 0;
        this.ac = false;
        this.ad = false;
        this.ae = new com.bytedance.android.live.textmessage.util.g();
        this.bK = new DialogInterface.OnKeyListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.1
            private boolean b = false;

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                Logger.d("AbsInteractionFragment", "onKey called " + i + " event " + keyEvent.toString());
                Iterator it = a.this.bY.iterator();
                while (it.hasNext()) {
                    DialogInterface.OnKeyListener onKeyListener = (DialogInterface.OnKeyListener) ZeusTransformUtils.preCheckCast(it.next(), DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite");
                    if (onKeyListener != null) {
                        onKeyListener.onKey(dialogInterface2, i, keyEvent);
                    }
                }
                if ((i == 25 || i == 24) && !a.this.k()) {
                    com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.TobGoldBoxHelper.a(0, i, keyEvent));
                    return false;
                }
                if (keyEvent.getAction() == 0) {
                    this.b = true;
                    return false;
                }
                if (4 != i || !this.b) {
                    return false;
                }
                a.this.onBackPressed();
                this.b = false;
                return true;
            }
        };
        this.bL = new SingleObserver<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.11
            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                a.this.v.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.base.model.user.h hVar) {
                com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
                if (!a.this.S() || hVar2 == null) {
                    return;
                }
                User user = (User) ZeusTransformUtils.preCheckCast(hVar2, User.class, "com.byted.broadcast.lite");
                a.this.aA = user;
                a.this.y.a("data_user_in_room", a.this.aA);
                ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(a.this.aA.getUserAttr());
                com.bytedance.android.livesdk.ao.b.aq.setValue(Boolean.valueOf(a.this.aA.getRoomAutoGiftThanks()));
                com.bytedance.android.live.base.model.user.k userAttr = a.this.aA.getUserAttr();
                if (userAttr != null && a.this.F != null) {
                    a.this.F.a(userAttr.a());
                }
                ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().setUserAttr(userAttr);
                a.this.a(user);
            }

            public void onError(Throwable th) {
                a.this.a(th);
                a.this.a((User) null);
            }
        };
        this.bM = null;
        this.af = true;
        this.bT = false;
        this.bV = new ArrayList();
        this.ag = new com.bytedance.android.live.gift.b.b() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.3
            public void a() {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
                a.this.y.a("cmd_show_recharge_dialog", new av(0, "live_detail"));
            }

            public void a(Exception exc) {
                com.bytedance.android.live.core.utils.o.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc);
            }

            public void a(com.bytedance.android.livesdk.gift.model.j jVar) {
                a.this.a();
                if (ba.a() != null && com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
                    ba.a().a(((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getGiftMessage(a.this.e.getId(), jVar, a.this.aA));
                }
                String str = (String) ZeusTransformUtils.preCheckCast(a.this.y.e("log_action_type"), String.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
                String str2 = a2.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                String str3 = a2.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                hashMap.put("event_type", "core");
                hashMap.put("event_belong", "live_interact");
                hashMap.put("event_page", "live_detail");
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(a.this.e.getId()));
                hashMap.put("enter_from", str3);
                hashMap.put("anchor_id", a.this.e.getOwner().getId());
                hashMap.put("gift_id", String.valueOf(jVar.d()));
                if (a.this.e != null) {
                    hashMap.put("live_type", com.bytedance.android.livesdk.utils.LiveTypeUtils.a.a(a.this.e.getStreamType()));
                }
                hashMap.put("gift_type", "convenient_gift");
                hashMap.put("source", str2);
                hashMap.put("request_page", "shortcut");
                hashMap.put("event_type", "other");
                hashMap.put("event_module", "bottom_tab");
                String str4 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                hashMap.put("money", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                hashMap.put("gift_cnt", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                hashMap.put("action_type", str);
                hashMap.put("room_orientation", String.valueOf(!a.this.B() ? 1 : 0));
                HashMap hashMap2 = new HashMap();
                hashMap2.put(Long.valueOf(jVar.d()), 1);
                hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a.a(hashMap2));
                hashMap.put("is_first_consume", String.valueOf(com.bytedance.android.livesdk.at.a.a.a(TTLiveSDKContext.getHostService().g().a())));
                hashMap.put("growth_deepevent", String.valueOf(1));
                if (!((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                    str4 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                hashMap.put("is_gaming", str4);
                if (a.this.e.getAutoCover() != 0) {
                    hashMap.put("cover_type", a.this.e.getAutoCover() == 1 ? "autocover" : "other");
                }
                hashMap.put("to_user_id", a.this.e.getOwner().getId());
                hashMap.put("to_user_type", "anchor");
                hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(a.this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
                hashMap.put("from_room_id", l.-CC.a("from_room_id", com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class)));
                hashMap.putAll(com.bytedance.android.livesdk.utils.LiveTypeUtils.a.a(a.this.e));
                LiveAccessibilityHelper.a(hashMap, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_send_gift", hashMap, new Object[]{com.bytedance.android.livesdk.log.model.LiveShareLog.class, com.bytedance.android.livesdk.log.model.u.class});
            }

            public void b() {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_send_failed, "string", "ttlive_live_fast_gift_send_failed"));
            }
        };
        this.bX = new ArrayList();
        this.bY = new ArrayList();
        this.ca = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.n();
            }
        };
        this.cb = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$TMNixZXtqr9KWaF0sFfq4LsqElw
            @Override // java.lang.Runnable
            public final void run() {
                a.this.aA();
            }
        };
        this.cc = new SingleObserver<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.7
            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                a.this.v.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.base.model.user.h hVar) {
                com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
                if (!a.this.S() || hVar2 == null) {
                    return;
                }
                a.this.am();
            }

            public void onError(Throwable th) {
                a.this.a(th);
                a.this.a((User) null);
            }
        };
        this.cd = false;
        this.cf = new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!a.this.i(motionEvent.getAction() != 0) && !a.this.d(motionEvent) && !a.this.ay.onTouchEvent(motionEvent) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                    a.this.q();
                }
                if (a.this.ce != null) {
                    a.this.ce.a(motionEvent);
                }
                Iterator it = a.this.bX.iterator();
                while (it.hasNext()) {
                    View.OnTouchListener onTouchListener = (View.OnTouchListener) ZeusTransformUtils.preCheckCast(it.next(), View.OnTouchListener.class, "com.byted.broadcast.lite");
                    if (onTouchListener != null) {
                        onTouchListener.onTouch(view, motionEvent);
                    }
                }
                return false;
            }
        };
        this.cg = false;
        this.ch = new com.bytedance.android.livesdk.m.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$33WDgIYYGEj_1XRIeTiIYSD7YWo
            public final void onRedPacketDismiss() {
                a.this.ax();
            }
        };
        this.ci = false;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    static {
        a = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 ? 160 : NormalGiftView.ALPHA_180;
        bU = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsInteractionFragment.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum EnumC0069a {
        NORMAL,
        RADIO,
        RADIO_INTERACT,
        PK;

        public static EnumC0069a valueOf(String str) {
            return (EnumC0069a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0069a.class, str), EnumC0069a.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        return this.bD || this.bC;
    }

    @Override // com.bytedance.android.live.room.e
    public void a(com.bytedance.ies.sdk.widgets.a aVar, boolean z, e.a aVar2, EnterRoomExtra enterRoomExtra) {
        this.y = aVar;
        this.e = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.aj = enterRoomExtra;
        G();
        if (this.d == null) {
            this.d = "";
        }
        this.ai = aVar2;
    }

    @Override // com.bytedance.android.live.room.e
    public void a(RoomContext roomContext) {
        this.z = roomContext;
    }

    public void a(com.bytedance.android.livesdk.chatroom.g.f fVar) {
        com.bytedance.android.livesdk.chatroom.g.f fVar2 = (com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite");
        if (this.bV.contains(fVar2)) {
            return;
        }
        this.bV.add(fVar2);
    }

    @Override // com.bytedance.android.live.room.e
    public void a(LiveMode liveMode) {
        this.x = liveMode;
    }

    public void a(boolean z, int i) {
        GameAbsInteractionDelegate gameAbsInteractionDelegate;
        this.j = z;
        this.l = i;
        if (!this.R || (gameAbsInteractionDelegate = this.Q) == null) {
            return;
        }
        gameAbsInteractionDelegate.a(z, i);
    }

    public void G() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        Bundle b2 = com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.b(arguments, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (b2 != null) {
            this.bw = b2.getLong("live.intent.extra.ENTER_LIVE_TIME", 0L);
        }
        this.d = arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate((Bundle) null);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_full_screen_dialog, "style", "ttlive_full_screen_dialog"));
        setCancelable(false);
        com.bytedance.android.livesdk.utils.LiveActivityHelper.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        i();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        if (this.x == null) {
            this.x = LiveMode.VIDEO;
        }
        boolean a2 = com.bytedance.android.livesdk.chatroom.game.d.a(this.e, this.z);
        this.R = a2;
        if (a2) {
            this.Q = D();
        }
        if (TTLiveSDKContext.getHostService() != null) {
            this.bl = TTLiveSDKContext.getHostService().g();
        }
        G();
        this.bP = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_list_right_margin, "dimen", "ttlive_message_list_right_margin"));
        this.bQ = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_list_right_margin_interacting, "dimen", "ttlive_message_list_right_margin_interacting"));
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            this.bR = (int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_message_view_height, "dimen", "ttlive_radio_message_view_height"));
            this.bS = (int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_message_view_height, "dimen", "ttlive_radio_interact_message_view_height"));
        } else {
            this.bR = com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_height_audio_full_screen, "dimen", "ttlive_text_message_widget_height_audio_full_screen")) : com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_height_audio_non_full_screen, "dimen", "ttlive_text_message_widget_height_audio_non_full_screen"));
            this.bS = 0;
        }
        H();
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null) {
            aVar.a("log_enter_live_source", this.d);
            this.y.a("log_live_feed_layout", ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSharedPreferences("feed_live_span", 0).getInt("span_count", 0) > 1 ? "live_small_picture" : "live_big_picture");
            this.y.a("log_streaming_type", this.x.logStreamingType);
            this.y.a("data_text_message_widget_slide", Boolean.valueOf(F()));
            if (this.y.b("data_backtrack_service", (Object) null) == null) {
                com.bytedance.ies.sdk.widgets.a aVar2 = this.y;
                aVar2.a("data_backtrack_service", new com.bytedance.android.livesdk.chatroom.backtrack.i(aVar2, com.bytedance.android.livesdk.chatroom.backtrack.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))));
            }
        }
        com.bytedance.android.livesdk.utils.ntp.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        TTLiveSDKContext.getHostService().k().updateAnimatedFrameScheduler(false);
        com.bytedance.android.live.linkpk.c.h().au = System.currentTimeMillis();
        E();
        final IHostCommerceServiceLive i = TTLiveSDKContext.getHostService().i();
        if (i != null) {
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.t.class).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$_W1HjCZblHh9CuBNOmAuciKMzxU
                public final void accept(Object obj) {
                    a.a(i, (com.bytedance.android.live.browser.jsbridge.event.t) obj);
                }
            });
        }
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$QrCS8nyhcrdnQA24IldvXUWkfNo
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onCreate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IHostCommerceServiceLive iHostCommerceServiceLive, com.bytedance.android.live.browser.jsbridge.event.t tVar) throws Exception {
        IHostCommerceServiceLive iHostCommerceServiceLive2 = (IHostCommerceServiceLive) ZeusTransformUtils.wrapperContextForParams(iHostCommerceServiceLive, IHostCommerceServiceLive.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(tVar.a(), com.bytedance.android.live.browser.jsbridge.event.u.class)) {
            iHostCommerceServiceLive2.sendMessage(new JSONObject().put("SendTextEvent", true), (Function1) null);
        }
    }

    private void E() {
        LiveZygoteEventHub liveZygoteEventHub;
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar == null || (liveZygoteEventHub = (LiveZygoteEventHub) ZeusTransformUtils.preCheckCast(aVar.b("zygote_event_hub", (Object) null), LiveZygoteEventHub.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        liveZygoteEventHub.j().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$pgBGNo8D0mY66WZ0w0Xl4JRNMw4
            public final void onChanged(Object obj) {
                a.this.a(obj);
            }
        });
        liveZygoteEventHub.p().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$T8pt9CNpRlOClN9PazftzV78VwY
            public final void onChanged(Object obj) {
                a.this.b((Boolean) obj);
            }
        });
        liveZygoteEventHub.o().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$FlVSS5uWb_tPH58g6JWHd4DemRY
            public final void onChanged(Object obj) {
                a.this.a((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, EnterRoomExtra.class)) {
            a((EnterRoomExtra) ZeusTransformUtils.preCheckCast(obj, EnterRoomExtra.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        UIUtils.setViewVisibility(f(), 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool.booleanValue()) {
            UIUtils.setViewVisibility(f(), 0);
        }
    }

    public void i() {
        a(com.bytedance.android.live.textmessage.b.a.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$_IHhyQvfyyUQs5Z8hjYjPW44cOA
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.textmessage.b.a) obj);
            }
        });
        a(HorizontalPlayEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$Vm5Y1NV2u3hplG2ZA11mnauSFng
            public final void accept(Object obj) {
                a.this.a((HorizontalPlayEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.aa.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$c_ZqyrSOtcb21yeVD36s8Lgbn3k
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.aa) obj);
            }
        });
        a(DialogExpandEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$o7jj8BQ6lbg_2lKI4jAAalfYAvY
            public final void accept(Object obj) {
                a.this.a((DialogExpandEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.ab.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$Ft-wQ1RbSw4RKf3O7WZV6WCy-lE
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.ab) obj);
            }
        });
        a(NetworkChangeEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$jTRIaYF3EnVpUJSVQmTHDg7wOO4
            public final void accept(Object obj) {
                a.this.a((NetworkChangeEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.ak.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$VwKwJBFAkPNZfz4U_35mZoCJdR8
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.ak) obj);
            }
        });
        a(com.bytedance.android.live.browser.jsbridge.event.p.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$7cmxlpitgi4fXuOCTAsQAXhHG7A
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.p) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.am.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$0tF7qCiljBGfTNBfQd7KqEJpocU
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.am) obj);
            }
        });
        a(com.bytedance.android.livesdk.event.i.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$0eoELIrJS4neOYwK5K2hZXjmtIc
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.event.i) obj);
            }
        });
        a(com.bytedance.android.livesdk.TobGoldBoxHelper.k.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$iacC43JQ2qxL3DCYHLQJk_QJPl0
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.TobGoldBoxHelper.k) obj);
            }
        });
        a(com.bytedance.android.livesdk.kickout.a.b.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$NPKlS8vt1d8R8_Y8xYKJ5aRQwFM
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.kickout.a.b) obj);
            }
        });
        a(UserProfileEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$S7Loxi2_cpn9LEK-pDxZxy1N0pk
            public final void accept(Object obj) {
                a.this.a((UserProfileEvent) obj);
            }
        });
        a(com.bytedance.android.live.browser.jsbridge.event.k.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$fkKTBYt_JbWnz2kS8IT9PUKHzAk
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.k) obj);
            }
        });
        a(com.bytedance.android.live.browser.jsbridge.event.f.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$1P0HiXWCLKmWAbgSASTuNKaWq1o
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.f) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.q.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$4tvzLjiDC-wN57-UDAhUkb7R13Y
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.q) obj);
            }
        });
        a(com.bytedance.android.live.broadcast.api.model.g.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$5PM6o4-059RRTe90UnexEzy5B9A
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.broadcast.api.model.g) obj);
            }
        });
        a(HideTopIndicatorEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$kbaOvwYDnrAuK9Ya5rhZ6GA_5pM
            public final void accept(Object obj) {
                a.this.a((HideTopIndicatorEvent) obj);
            }
        });
        a(com.bytedance.android.live.browser.jsbridge.event.y.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$kptRk06_FBZH6prVbFp94mGFA5A
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.y) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.aj.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$02x_-9E9ZrOv3XUAfazQGYvOGxo
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.aj) obj);
            }
        });
        a(DislikeMenuEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$D0vVkg1aASEZx6Misu51vPnyK30
            public final void accept(Object obj) {
                a.this.a((DislikeMenuEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.an.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$yJz9aTTxZVWM0-gm8WBTDhzxQTw
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.an) obj);
            }
        });
        a(ToolbarClearScreenEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$txhk-KKakY1m2kbC5AAIin2uY5k
            public final void accept(Object obj) {
                a.this.a((ToolbarClearScreenEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.event.l.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$lHJXKWqFat_vviacE6jMonYP35k
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.chatroom.event.l) obj);
            }
        });
        a(com.bytedance.android.livesdk.TobGoldBoxHelper.d.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$AlduLuFjCrjT06I8vWR7UBFBApE
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.livesdk.TobGoldBoxHelper.d) obj);
            }
        });
        a(RoomTopRightBannerEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$OV3Al3xB5mEtpoGxgrtCgQHhCVk
            public final void accept(Object obj) {
                a.this.a((RoomTopRightBannerEvent) obj);
            }
        });
        a(RoomBannerBarEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$5dUR_OT_d1mzJYhD0WVYFjg2L8U
            public final void accept(Object obj) {
                a.this.a((RoomBannerBarEvent) obj);
            }
        });
        a(com.bytedance.android.live.browser.jsbridge.event.b.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$7Jb0pn1YHrQ41NlJTDcRi0Vq4b0
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.browser.jsbridge.event.b) obj);
            }
        });
    }

    public void H() {
        this.J = B() ? com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_portrait_enter_animate_container_bottom_margin, "dimen", "ttlive_portrait_enter_animate_container_bottom_margin")) : 0;
    }

    public <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onViewCreated(final View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        boolean z = aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (!J() && com.bytedance.android.live.core.utils.aq.a && com.bytedance.android.live.core.utils.aq.b && !z) {
            view.setFitsSystemWindows(false);
        } else {
            view.setFitsSystemWindows(true);
        }
        view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$vbvp3SqjjrBUni0qiS2BR3ZyCAE
            @Override // java.lang.Runnable
            public final void run() {
                a.this.f(view);
            }
        });
        a(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        this.bA = view.getHeight();
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RoomContext roomContext = this.z;
        if (roomContext == null || roomContext.isCleared()) {
            RoomContext roomContext2 = this.z;
            com.bytedance.android.live.core.b.a.d("AbsInteractionFragment", "RoomContext is not valid, this=" + hashCode() + " context=" + (roomContext2 != null ? roomContext2.hashCode() : 0));
            return;
        }
        a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$DM_2SFX7-KMsdRoTGlq4rimhkpM
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.this.j(iLiveRoomController);
            }
        });
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$7Rf4niP92hnue9scf8AyZBc_Llc
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onActivityCreated();
            }
        });
        a(bundle);
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onContextAttached((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    private void a(Bundle bundle) {
        View view = getView();
        if (view == null) {
            return;
        }
        if (ba.a() != null) {
            ba.a().a();
            com.bytedance.android.livesdk.log.j.b().b("ttlive_msg", "start query message");
        }
        this.bu = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getScaledTouchSlop() * 3;
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar == null || this.z == null) {
            return;
        }
        final boolean z = true;
        aVar.a("cmd_show_user_profile", this).b("data_user_in_room", this).b("data_screen_record_is_open", this).a("cmd_interact_audio", this).a("cmd_live_radio", this).b("cmd_widget_loaded", this).a("cmd_video_orientation_changed", this, true).a("cmd_ktv_lyrics_show", this).b("cmd_pk_state_change", this).b("cmd_multi_state_change", this).b("cmd_equal_talkroom_state_change", this).b("cmd_video_talkroom_state_change", this).a("cmd_normal_gift_widget_layout_change", this, true).a("cmd_enter_widget_layout_change", this, true).b("cmd_refresh_user_in_room", this).a("cmd_sticker_is_selected", this).b("data_login_event", this).a("cmd_interact_player_view_change", this).a("cmd_show_fans_club_setting", this).a("cmd_adjust_video_interact_stream_bottom", this).b("cmd_duty_gift_changed", this).a("cmd_close_h5_dialog", this).a("data_room_banner_status", this).a("data_room_pk_disable", this).a("data_media_introduction_showing", this).a("data_room_comment_status", this).a("data_activity_top_right_banner_show", this).a("data_member_count", this).a("data_member_count_str", this).a("data_ktv_state", this).a("data_is_score_open", this).a("data_effect_game_state", this).a("data_right_bottom_banner_container_show", this).a("data_right_bottom_banner_show", this).a("data_promotion_right_card_container_show", this).a("data_live_scene_shown", this).a("data_bottom_right_state", this).a("cmd_update_live_hotspot_show", this).a("cmd_update_live_challenge", this).a("mic_room_widget_entry_show", this).a("mic_room_widget_show", this).a("data_online_changed_list", this).a("data_link_state", this).a("cmd_draw_guess_game_state_change", this).b("cmd_specific_behavior_loaded", this).b("cmd_specific_behavior_un_loaded", this).b("cmd_specific_view_loaded", this).b("cmd_specific_widget_loaded", this);
        com.bytedance.android.live.linkpk.c.h().a("data_pk_state", this);
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.y != null) {
            RoomContextInitHelper.a(this.z, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.y, false);
        }
        b(view, bundle);
        this.z.C().b(Long.valueOf(System.currentTimeMillis()));
        a(this.aj);
        view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$P1fdgOKfCeMrbUU-kG6VJ_AE5Tg
            @Override // java.lang.Runnable
            public final void run() {
                a.this.ad();
            }
        });
        if (getDialog() != null) {
            Window window = getDialog().getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setSoftInputMode(50);
            }
            getDialog().setOnKeyListener(this.bK);
        }
        if (com.bytedance.android.livesdk.chatroom.debug.a.a()) {
            this.bx = (DebugInfoView) ZeusTransformUtils.preCheckCast(((ViewStub) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_view, "id", "debug_view")), ViewStub.class, "com.byted.broadcast.lite")).inflate(), DebugInfoView.class, "com.byted.broadcast.lite");
        }
        Runnable runnable = this.bZ;
        if (runnable != null) {
            view.post(runnable);
            this.bZ = null;
        }
        v();
        if (B()) {
            c cVar = new c();
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.e().a(ToolbarButton.SHARE, cVar);
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_pending_show_share_dialog", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                cVar.onClick(null);
                this.y.a("data_pending_show_share_dialog", false);
            }
        }
        if (com.bytedance.android.livesdk.utils.b.b()) {
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.b().a(ToolbarButton.ANCHOR_BACKTRACK, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.f());
        }
        as();
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(60000L, TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$L6z0IKvKNOJi1lsxf-vt6DcFafM
            public final void accept(Object obj) {
                ((a) obj).r();
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("enter_from_effect_ad", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !PangleAdLogger.a.a().a(this.e.getId())) {
            z = false;
        }
        view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$j4H1Xuky-D0U34oqsE9rNR_xve8
            @Override // java.lang.Runnable
            public final void run() {
                a.this.n(z);
            }
        });
    }

    public void a(View view) {
        GestureDetectLayout gestureDetectLayout = (GestureDetectLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), GestureDetectLayout.class, "com.byted.broadcast.lite");
        this.s = gestureDetectLayout;
        gestureDetectLayout.setEnableSlide(F());
        this.s.setSlideAction(new GestureDetectLayout.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$0auSBZcN1WBMEmlL2wP3jV_eRq0
            public final void onSlide(int i) {
                a.this.j(i);
            }
        });
        this.n = view.findViewById(ZeusTransformUtils.mapRes(R.id.interaction_layout, "id", "interaction_layout"));
        this.u = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bg_anchor_interact, "id", "bg_anchor_interact")), HSImageView.class, "com.byted.broadcast.lite");
        this.ak = (AnimationLayer) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.animation_layer, "id", "animation_layer")), AnimationLayer.class, "com.byted.broadcast.lite");
        RoomContext roomContext = this.z;
        if (roomContext != null) {
            roomContext.g().a(this.ak);
        }
        this.o = (AnchorPauseTipsView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_pause_tips_view, "id", "anchor_pause_tips_view")), AnchorPauseTipsView.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_page_container, "id", "broadcast_pause_page_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.p = ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLiveStatusErrorView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), false).getView();
        frameLayout.addView(this.p, new ViewGroup.LayoutParams(-1, -1));
        UIUtils.setViewVisibility(this.p, 8);
        this.as = view.findViewById(ZeusTransformUtils.mapRes(R.id.intercept_view, "id", "intercept_view"));
        this.at = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), FrameLayout.class, "com.byted.broadcast.lite");
        d(view);
        this.U = view.findViewById(ZeusTransformUtils.mapRes(R.id.ktv_container, "id", "ktv_container"));
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.q = frameLayout2;
        this.ap = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(frameLayout2.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        this.al = view.findViewById(ZeusTransformUtils.mapRes(R.id.top_left_activity_banner_container, "id", "top_left_activity_banner_container"));
        this.am = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_envelope_container, "id", "red_envelope_container"));
        this.H = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.an = view.findViewById(ZeusTransformUtils.mapRes(R.id.top_level_portal_container, "id", "top_level_portal_container"));
        this.ao = view.findViewById(ZeusTransformUtils.mapRes(R.id.top_level_lottery_container, "id", "top_level_lottery_container"));
        this.L = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.illegal_shadow_animation, "id", "illegal_shadow_animation")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.bm = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.small_illegal_dialog_layout, "id", "small_illegal_dialog_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.bn = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.small_illegal_dialog_title, "id", "small_illegal_dialog_title")), TextView.class, "com.byted.broadcast.lite");
        this.bo = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.small_illegal_dialog_content, "id", "small_illegal_dialog_content")), TextView.class, "com.byted.broadcast.lite");
        this.aK = (SandboxWatermarkView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.sandbox_watermark, "id", "sandbox_watermark")), SandboxWatermarkView.class, "com.byted.broadcast.lite");
        this.bs = view.findViewById(ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container"));
        this.bt = view.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"));
        this.M = view.findViewById(ZeusTransformUtils.mapRes(R.id.water_mark_container, "id", "water_mark_container"));
    }

    public final void b(View view, Bundle bundle) {
        IGiftWidget iGiftWidget;
        BroadcastPauseStateWidget broadcastPauseStateWidget;
        GameAbsInteractionDelegate gameAbsInteractionDelegate;
        Widget a2;
        GameAbsInteractionDelegate gameAbsInteractionDelegate2;
        Map a3;
        this.Z = ((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_xt_broadcast_type", -1), Integer.class, "com.byted.broadcast.lite")).intValue();
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "prepare load widget");
        com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.filter.t.class);
        String str = (a4 == null || (a3 = a4.a()) == null || !a3.containsKey("source")) ? "" : (String) ZeusTransformUtils.preCheckCast(a3.get("source"), String.class, "com.byted.broadcast.lite");
        RoomContext roomContext = this.z;
        if (roomContext != null && roomContext.D().c() == null) {
            if (com.bytedance.android.live.m.e.a(ITextAudioService.class) != null) {
                this.z.D().b(((ITextAudioService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextAudioService.class), ITextAudioService.class, "com.byted.broadcast.lite")).getTextAudioManager(this.y));
            } else {
                com.bytedance.android.live.core.b.a.e("AbsInteractionFragment", "init TextAudioManager error, TextAudioService is null");
            }
        }
        this.aL = com.bytedance.android.livesdk.common.h.a((Fragment) this, view, bundle);
        com.bytedance.ies.sdk.widgets.g a5 = com.bytedance.ies.sdk.widgets.g.a(this, view);
        this.C = a5;
        a5.a(com.bytedance.android.livesdk.m.a());
        this.C.a(this.y);
        this.C.a(new RoomContextInjector(this.z));
        if (this.R && (gameAbsInteractionDelegate2 = this.Q) != null) {
            gameAbsInteractionDelegate2.a(this.C);
        }
        this.B = (IShortTermIconFramework) ZeusTransformUtils.preCheckCast(this.z.l().c(), IShortTermIconFramework.class, "com.byted.broadcast.lite");
        j();
        b(str);
        this.z.m().a(new Function1() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$i4EV08qTdk-xRcdxGTwgMDtPVRI
            public final Object invoke(Object obj) {
                kotlin.ab a6;
                a6 = a.this.a((IProfitContext) obj);
                return a6;
            }
        });
        StickerWrapperWidget d = StickerWrapperWidget.d(com.bytedance.android.live.core.utils.l.b(this.y, false));
        this.aT = d;
        d.a(this);
        this.bd = new RechargeWidget();
        a(this.y);
        this.bf = new CommonToastWidget();
        this.bi = new EndWidget();
        if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
            iGiftWidget = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getGiftWidget((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this, this.y);
        } else {
            this.C.a(new EmptyGiftWidget());
            iGiftWidget = null;
        }
        if (s() && iGiftWidget != null) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.video_animate_container, "id", "video_animate_container"), iGiftWidget, false);
            if (!B() && C().c() && (a2 = iGiftWidget.a()) != null) {
                this.C.a(((LandscapeSpiltManager) ZeusTransformUtils.preCheckCast(C().b(), LandscapeSpiltManager.class, "com.byted.broadcast.lite")).d(), a2);
            }
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.common_lottie_animation_container, "id", "common_lottie_animation_container"), new CommonLottieAnimationWidget(), false);
        if (this.e.mRoomAuthStatus != null) {
            UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), this.e.mRoomAuthStatus.enableChat ? 0 : 4);
        }
        if (!this.e.isMediaRoom() && this.e.getRoomAuthStatus() != null && this.e.getRoomAuthStatus().enableBanner == 1 && !J()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.top_left_activity_banner_container, "id", "top_left_activity_banner_container"), TopLeftActivityBannerWidget.class);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.al.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            UIUtils.updateLayoutMargin(this.al, com.bytedance.android.live.core.utils.an.a(6.0f), -3, -3, -3);
            layoutParams.addRule(1, ZeusTransformUtils.mapRes(R.id.guard_container, "id", "guard_container"));
            this.al.setLayoutParams(layoutParams);
        }
        J();
        if (this.e.mRoomAuthStatus != null && this.e.mRoomAuthStatus.enableBanner != 2) {
            if (this.e.isD3Room()) {
                UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), 8);
            } else {
                UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), 0);
            }
        } else {
            UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), 8);
        }
        y();
        if (B() && !this.e.isMediaRoom()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.task_indicator_container, "id", "task_indicator_container"), TopRightBannerWidget.class);
        }
        this.aU = (LiveRoomNotifyWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.global_notification, "id", "global_notification"), LiveRoomNotifyWidget.class), LiveRoomNotifyWidget.class, "com.byted.broadcast.lite");
        this.bb = (RoomPushWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.room_push_layout, "id", "room_push_layout"), RoomPushWidget.class), RoomPushWidget.class, "com.byted.broadcast.lite");
        if (h()) {
            this.bc = ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideNewBarrageWidget();
            Room room = this.e;
            if (room != null && !room.isMediaRoom()) {
                this.C.a(ZeusTransformUtils.mapRes(R.id.barrage_layout, "id", "barrage_layout"), this.bc);
            }
        }
        Room room2 = this.e;
        if (room2 != null && !room2.isMediaRoom()) {
            this.aS = (EnterAnimWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.enter_animate_container, "id", "enter_animate_container"), EnterAnimWidget.class, this.R ? this.Q.c() : true, new Object[]{Integer.valueOf(this.J)}), EnterAnimWidget.class, "com.byted.broadcast.lite");
        }
        boolean a6 = com.bytedance.android.livesdk.chatroom.utils.r.a(this.y);
        if (!B()) {
            if (C().c()) {
                this.F = (ICommentWidget) ZeusTransformUtils.preCheckCast(this.C.a(((LandscapeSpiltManager) ZeusTransformUtils.preCheckCast(C().b(), LandscapeSpiltManager.class, "com.byted.broadcast.lite")).c(), ((ICommentService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ICommentService.class), ICommentService.class, "com.byted.broadcast.lite")).getLandScapeCommentWidgetClass()), ICommentWidget.class, "com.byted.broadcast.lite");
            } else {
                Room room3 = this.e;
                if (room3 != null && !room3.isMediaRoom() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.F = (ICommentWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"), ((ICommentService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ICommentService.class), ICommentService.class, "com.byted.broadcast.lite")).getLandScapeCommentWidgetClass()), ICommentWidget.class, "com.byted.broadcast.lite");
                } else {
                    this.F = (ICommentWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"), ((ICommentService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ICommentService.class), ICommentService.class, "com.byted.broadcast.lite")).getCommentWidgetClass()), ICommentWidget.class, "com.byted.broadcast.lite");
                }
            }
        } else {
            this.F = (ICommentWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"), ((ICommentService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ICommentService.class), ICommentService.class, "com.byted.broadcast.lite")).getCommentWidgetClass()), ICommentWidget.class, "com.byted.broadcast.lite");
        }
        UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), 8);
        if (C().c()) {
            UIUtils.setViewVisibility(((LandscapeSpiltManager) ZeusTransformUtils.preCheckCast(C().b(), LandscapeSpiltManager.class, "com.byted.broadcast.lite")).c(), 8);
        }
        if (ab()) {
            if (!this.e.isMediaRoom() || B()) {
                UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), 0);
                if (C().c()) {
                    UIUtils.setViewVisibility(((LandscapeSpiltManager) ZeusTransformUtils.preCheckCast(C().b(), LandscapeSpiltManager.class, "com.byted.broadcast.lite")).c(), 0);
                }
                com.bytedance.android.livesdk.log.j.b().b("ttlive_comment", "CommentWidget is load.");
            }
        } else {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_comment", "CommentWidget is not load, chat is disabled.");
        }
        if (view != null) {
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.daily_rank, "id", "daily_rank"));
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.ver_daily_rank, "id", "ver_daily_rank"));
            UIUtils.updateLayoutMargin(findViewById, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, -3, -3);
            UIUtils.updateLayoutMargin(findViewById2, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, -3, -3);
        }
        Room room4 = this.e;
        if (room4 != null && !room4.isMediaRoom()) {
            a(view, (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite"), a6);
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.z.h().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Room room5 = this.e;
        if (!((room5 != null && room5.isMediaRoom()) || booleanValue) && !a6) {
            if (!J()) {
                this.C.a(ZeusTransformUtils.mapRes(R.id.ver_daily_rank, "id", "ver_daily_rank"), com.bytedance.android.livesdk.chatroom.utils.t.a(8));
                com.bytedance.android.livesdk.chatroom.utils.t.a(this.C, ZeusTransformUtils.mapRes(R.id.daily_rank, "id", "daily_rank"), 0);
            }
            this.aY = (GuardWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.guard_container, "id", "guard_container"), GuardWidget.class), GuardWidget.class, "com.byted.broadcast.lite");
        }
        if (U()) {
            this.ba = (RadioWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.radio_view_container, "id", "radio_view_container"), RadioWidget.class), RadioWidget.class, "com.byted.broadcast.lite");
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        boolean z = aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        BroadcastPauseConfig broadcastPauseConfig = (BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite");
        if (broadcastPauseConfig != null && broadcastPauseConfig.getEnable() && !z) {
            broadcastPauseStateWidget = null;
        } else if (B()) {
            broadcastPauseStateWidget = (BroadcastPauseStateWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.broadcast_pause_page_container, "id", "broadcast_pause_page_container"), BroadcastPauseStateWidget.class), BroadcastPauseStateWidget.class, "com.byted.broadcast.lite");
        } else {
            broadcastPauseStateWidget = (BroadcastPauseStateWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.broadcast_pause_page_container, "id", "broadcast_pause_page_container"), BroadcastPauseStateLandscapeWidget.class), BroadcastPauseStateWidget.class, "com.byted.broadcast.lite");
        }
        LiveMode liveMode = this.x;
        if (liveMode != null && broadcastPauseStateWidget != null) {
            broadcastPauseStateWidget.a(liveMode);
        }
        com.bytedance.android.livesdk.utils.k.a();
        if (com.bytedance.android.livesdk.utils.k.a() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.DEBUG_INFO_IN_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && view != null) {
            UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_test_info_container, "id", "debug_test_info_container")), 0);
            this.C.a(ZeusTransformUtils.mapRes(R.id.debug_test_info_container, "id", "debug_test_info_container"), DebugTestInfoWidget.class);
        }
        boolean z2 = BDLiveSdk.appLog() != null && BDLiveSdk.appLog().isTob();
        com.bytedance.android.livesdk.provider.a.b.a.a().a(this.e);
        ITobGoldBoxService iTobGoldBoxService = (ITobGoldBoxService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITobGoldBoxService.class), ITobGoldBoxService.class, "com.byted.broadcast.lite");
        if (z2 && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LITE_LIVE_TOB_TASK_CENTER_ENTRANCE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !z && !this.e.isMediaRoom() && h() && iTobGoldBoxService != null && getView().findViewById(ZeusTransformUtils.mapRes(R.id.tob_gold_box_container, "id", "tob_gold_box_container")) != null && com.bytedance.android.livesdk.provider.a.b.a.a().c()) {
            this.aZ = iTobGoldBoxService.provideGoldBoxWidgetPortrait();
            this.C.a(ZeusTransformUtils.mapRes(R.id.tob_gold_box_container, "id", "tob_gold_box_container"), this.aZ);
        }
        Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(this.y.e("data_room_back"), Bundle.class, "com.byted.broadcast.lite");
        if (bundle2 != null) {
            bundle2.getLong("live.intent.extra.ROOM_ID", 0L);
        }
        this.bh = (UserPermissionCheckWidget) ZeusTransformUtils.preCheckCast(this.C.a(UserPermissionCheckWidget.class), UserPermissionCheckWidget.class, "com.byted.broadcast.lite");
        this.C.a(((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).provideBridgeSupportWidgetClass());
        this.bj = new CommonGuideWidget();
        this.C.a(this.bd).a(ZeusTransformUtils.mapRes(R.id.live_decoration_container, "id", "live_decoration_container"), this.aT).a(this.bf).a(ZeusTransformUtils.mapRes(R.id.common_guide_layout, "id", "common_guide_layout"), this.bj);
        a(view, bundle);
        if (this.R && (gameAbsInteractionDelegate = this.Q) != null) {
            gameAbsInteractionDelegate.a(view, bundle);
        }
        a((com.bytedance.android.livesdk.chatroom.g.f) this.ba);
        m(false);
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class) && h()) {
            this.C.a((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), CommonPopupMessageWidget.class);
        }
        if (this.e.isMediaRoom()) {
            b(view);
        }
        this.C.a(VerifyCodeWidget.class);
        this.C.a(ZeusTransformUtils.mapRes(R.id.digg_widget_container, "id", "digg_widget_container"), ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideDigg2Widget());
        A();
        this.C.a(ZeusTransformUtils.mapRes(R.id.end_widget_container, "id", "end_widget_container"), this.bi);
        if (!this.e.isMediaRoom()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.live_scene_container, "id", "live_scene_container"), LiveSceneWidget.class, false);
        }
        if (B()) {
            T();
            LiveMode liveMode2 = LiveMode.VIDEO;
        }
        this.C.a(new CommonShortTouchWidget(this.aC));
        this.C.a(new ToastWidget());
        X();
        if (!TTLiveSDKContext.getHostService().g().d() && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            Z().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.C, this.z);
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null && iMicRoomService.isMicRoom(this.e) && this.e.officialChannelInfo.backupRoomId == this.e.getId()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.mic_room_backup_container, "id", "mic_room_backup_container"), iMicRoomService.getMicRoomBackUpRoomWidget());
        }
        try {
            new JSONObject().put("c", 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.ceremony_border_container, "id", "ceremony_border_container"), new CeremonyBorderWidget());
        this.C.a(ZeusTransformUtils.mapRes(R.id.ceremony_border_container, "id", "ceremony_border_container"), new CeremonyPrizeNoticeWidget());
        Log.d("test-saas-zj", "roomid = : " + this.e.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ kotlin.ab a(IProfitContext iProfitContext) {
        ((IProfitContext) ZeusTransformUtils.wrapperContextForParams(iProfitContext, IProfitContext.class, "com.byted.broadcast.lite")).a().a(new InteractionLayerInfo(this, this.C));
        return kotlin.ab.a;
    }

    private void X() {
        if (TTLiveSDKContext.getHostService().g().d()) {
            String b2 = TTLiveSDKContext.getHostService().g().b();
            if (!TextUtils.isEmpty(b2)) {
                a(b2, TTLiveSDKContext.getHostService().g().a());
                return;
            } else {
                ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().l().observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$hslJDB1GXzlaOi-O_eOppSBS_zM
                    public final void accept(Object obj) {
                        a.this.d((com.bytedance.android.live.base.model.user.h) obj);
                    }
                }, com.bytedance.android.live.core.rxutils.j.b());
                return;
            }
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fS.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.fS.setValue("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            if (TTLiveSDKContext.getHostService().g().d()) {
                String b2 = TTLiveSDKContext.getHostService().g().b();
                if (!TextUtils.isEmpty(b2)) {
                    a(b2, TTLiveSDKContext.getHostService().g().a());
                    return;
                }
            }
            IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
            if (iAuthAbility != null) {
                String openId = iAuthAbility.getOpenId();
                if (TextUtils.isEmpty(openId)) {
                    return;
                }
                a(openId, hVar2);
            }
        }
    }

    private void a(String str, com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (e(str)) {
            b(hVar2);
        } else {
            a(hVar2);
        }
    }

    private void a(com.bytedance.android.live.base.model.user.h hVar) {
        String nickName;
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (hVar2 == null || Y() || (nickName = hVar2.getNickName()) == null) {
            return;
        }
        String str = "*";
        if (nickName.length() > 1) {
            str = nickName.charAt(0) + "*" + nickName.charAt(nickName.length() - 1);
        } else if (nickName.length() == 1) {
            str = nickName + "*";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DAILY_ENTER_TIP_FORMAT.getValue(), String.class, "com.byted.broadcast.lite");
        String a2 = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_account_daily_enter_text, "string", "ttlive_account_daily_enter_text"), new Object[]{str});
        if (!TextUtils.isEmpty(str2) && str2.contains("%s")) {
            a2 = String.format(str2, str);
        }
        au.c(a2);
        com.bytedance.android.livesdk.ao.b.fT.setValue(Long.valueOf(System.currentTimeMillis()));
    }

    private boolean Y() {
        Long l = (Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fT.getValue(), Long.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(new Date(l.longValue()));
        calendar2.setTime(new Date(currentTimeMillis));
        return calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1);
    }

    private boolean e(String str) {
        String str2 = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fS.getValue(), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                com.bytedance.android.livesdk.ao.b.fS.setValue("");
            }
            return false;
        }
        if (str.equals(str2)) {
            return false;
        }
        com.bytedance.android.livesdk.ao.b.fS.setValue(str);
        return true;
    }

    private void b(com.bytedance.android.live.base.model.user.h hVar) {
        String nickName;
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (hVar2 == null || (nickName = hVar2.getNickName()) == null) {
            return;
        }
        String str = "*";
        if (nickName.length() > 1) {
            str = nickName.charAt(0) + "*" + nickName.charAt(nickName.length() - 1);
        } else if (nickName.length() == 1) {
            str = nickName + "*";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_AUTH_TIP_FORMAT.getValue(), String.class, "com.byted.broadcast.lite");
        String a2 = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_success_text, "string", "ttlive_account_auth_success_text"), new Object[]{str});
        if (!TextUtils.isEmpty(str2) && str2.contains("%s")) {
            a2 = String.format(str2, str);
        }
        au.c(a2);
        com.bytedance.android.livesdk.ao.b.fT.setValue(Long.valueOf(System.currentTimeMillis()));
    }

    private IAuthActionRoutine Z() {
        if (this.bJ == null) {
            this.bJ = aa();
        }
        return this.bJ;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void n(boolean z) {
        this.F.b(z);
    }

    private IAuthActionRoutine aa() {
        return new EmptyActionRoutine();
    }

    public void a(View view, IMicRoomService iMicRoomService, boolean z) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        if (z) {
            c(view);
        } else {
            c(iMicRoomService2, view);
        }
    }

    public void j() {
        I();
    }

    public void I() {
        InRoomBannerManager inRoomBannerManager = new InRoomBannerManager(this);
        this.A = inRoomBannerManager;
        inRoomBannerManager.a(Integer.valueOf(com.bytedance.android.livesdk.utils.r.g(this.y)));
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(this.A.a(Long.valueOf(this.e.getId())).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$-2nDpZpc1P_-DVmhOuCEa2iFpO8
            public final void accept(Object obj) {
                a.this.a((InRoomBannerManager.Data) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InRoomBannerManager.Data data) throws Exception {
        if (data.getData() == null || data.getData().b() == null || Lists.isEmpty(data.getData().b().b())) {
            this.bO = false;
        } else {
            this.bO = true;
        }
    }

    public void b(String str) {
        this.y.a("data_room", this.e).a("data_room_id", Long.valueOf(this.e.getId())).a("data_is_portrait", Boolean.valueOf(B())).a("data_live_mode", this.x).a("data_user_center", this.bl).a("data_in_room_banner_manager", this.A).a("data_enter_source", str);
        this.z.a().a(this.e);
    }

    private boolean ab() {
        GameAbsInteractionDelegate gameAbsInteractionDelegate;
        if (!this.R || (gameAbsInteractionDelegate = this.Q) == null) {
            return this.e.getRoomAuthStatus() == null || this.e.getRoomAuthStatus().isEnableChat();
        }
        return gameAbsInteractionDelegate.d();
    }

    private void h(boolean z) {
        View findViewById;
        if (this.e == null || getView() == null || !z || com.bytedance.android.live.m.e.a(IMicRoomService.class) == null || !((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("mic_room_widget_entry_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (findViewById = getView().findViewById(ZeusTransformUtils.mapRes(R.id.mic_room_container, "id", "mic_room_container"))) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.leftMargin = com.bytedance.android.live.core.utils.an.a(6.0f);
        findViewById.setLayoutParams(marginLayoutParams);
    }

    private void c(View view) {
        if (view == null) {
            return;
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (!J()) {
            a(iMicRoomService, view);
        } else {
            if (iMicRoomService != null && iMicRoomService.isMicRoom(this.e)) {
                this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), iMicRoomService.getMicRoomOfficialInfoWidget());
            } else {
                this.G = (LiveRoomUserInfoWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), LiveRoomUserInfoWidget.class, false), LiveRoomUserInfoWidget.class, "com.byted.broadcast.lite");
                this.aW = (FansRankListAnimationWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.fans_rank_list_anim_container, "id", "fans_rank_list_anim_container"), FansRankListAnimationWidget.class, false), FansRankListAnimationWidget.class, "com.byted.broadcast.lite");
            }
            if (iMicRoomService != null) {
                if (iMicRoomService.isMicRoom(this.e)) {
                    this.C.a(ZeusTransformUtils.mapRes(R.id.landscape_mic_room_container, "id", "landscape_mic_room_container"), iMicRoomService.getMicRoomAnchorWidget());
                } else {
                    this.C.a(iMicRoomService.getMicRoomEnterOfficialWidget());
                }
            }
        }
        this.aY = (GuardWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.guard_container, "id", "guard_container"), GuardWidget.class), GuardWidget.class, "com.byted.broadcast.lite");
        if (view != null) {
            UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f), -3, -3, -3);
            UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_right_widget_container, "id", "top_right_widget_container")), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f), -3);
            UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.daily_rank, "id", "daily_rank")), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, -3, -3);
            UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.ver_daily_rank, "id", "ver_daily_rank")), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, -3, -3);
        }
    }

    public void a(IMicRoomService iMicRoomService, View view) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.utils.t.a(this.C, ZeusTransformUtils.mapRes(R.id.top_right_widget_container, "id", "top_right_widget_container"), 1);
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.z.h().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.e.getRoomAuthStatus().hourRank != 2 && !booleanValue) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.ver_daily_rank, "id", "ver_daily_rank"), com.bytedance.android.livesdk.chatroom.utils.t.a(8));
            com.bytedance.android.livesdk.chatroom.utils.t.a(this.C, ZeusTransformUtils.mapRes(R.id.daily_rank, "id", "daily_rank"), 0);
        }
        if (iMicRoomService2 == null || !iMicRoomService2.isMicRoom(this.e)) {
            this.G = (LiveRoomUserInfoWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), LiveRoomUserInfoWidget.class, false), LiveRoomUserInfoWidget.class, "com.byted.broadcast.lite");
            this.aW = (FansRankListAnimationWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.fans_rank_list_anim_container, "id", "fans_rank_list_anim_container"), FansRankListAnimationWidget.class, false), FansRankListAnimationWidget.class, "com.byted.broadcast.lite");
        }
    }

    public void c(IMicRoomService iMicRoomService, View view) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        if (!J()) {
            b(iMicRoomService2, view);
            return;
        }
        if (iMicRoomService2 != null && iMicRoomService2.isMicRoom(this.e)) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), iMicRoomService2.getMicRoomOfficialInfoWidget());
        } else {
            this.G = (LiveRoomUserInfoWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), LiveRoomUserInfoWidget.class, false), LiveRoomUserInfoWidget.class, "com.byted.broadcast.lite");
            this.aW = (FansRankListAnimationWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.fans_rank_list_anim_container, "id", "fans_rank_list_anim_container"), FansRankListAnimationWidget.class, false), FansRankListAnimationWidget.class, "com.byted.broadcast.lite");
        }
        if (iMicRoomService2 != null) {
            if (iMicRoomService2.isMicRoom(this.e)) {
                this.C.a(ZeusTransformUtils.mapRes(R.id.landscape_mic_room_container, "id", "landscape_mic_room_container"), iMicRoomService2.getMicRoomAnchorWidget());
            } else {
                this.C.a(iMicRoomService2.getMicRoomEnterOfficialWidget());
            }
        }
    }

    public void b(IMicRoomService iMicRoomService, View view) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        this.aX = com.bytedance.android.livesdk.chatroom.utils.t.a(this.C.a(ZeusTransformUtils.mapRes(R.id.top_right_widget_container, "id", "top_right_widget_container"), com.bytedance.android.livesdk.chatroom.utils.t.a(1)));
        if (iMicRoomService2 == null || !iMicRoomService2.isMicRoom(this.e)) {
            this.G = (LiveRoomUserInfoWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), LiveRoomUserInfoWidget.class, false), LiveRoomUserInfoWidget.class, "com.byted.broadcast.lite");
            this.aW = (FansRankListAnimationWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.fans_rank_list_anim_container, "id", "fans_rank_list_anim_container"), FansRankListAnimationWidget.class, false), FansRankListAnimationWidget.class, "com.byted.broadcast.lite");
        }
    }

    public boolean J() {
        return !h();
    }

    private void a(com.bytedance.ies.sdk.widgets.a aVar) {
        IHostCommerceServiceLive i;
        if (R() == null || R().getOwner() == null || (i = TTLiveSDKContext.getHostService().i()) == null) {
            return;
        }
        this.bI = new ILivePromotionActionListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$47yGVYRtHY5fIye6REmpuLoGt3o
            public final void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
                a.a(str, str2, str3, jSONObject);
            }
        };
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Room R = R();
        if (R != null) {
            com.bytedance.android.livesdk.commerce.a aVar2 = new com.bytedance.android.livesdk.commerce.a(R);
            aVar2.a(com.bytedance.android.livesdk.chatroom.utils.n.a());
            aVar2.c(com.bytedance.android.livesdk.chatroom.utils.n.c());
            aVar2.d(com.bytedance.android.livesdk.chatroom.utils.n.b());
            aVar2.e(com.bytedance.android.livesdk.chatroom.utils.n.d());
            aVar2.f(com.bytedance.android.livesdk.chatroom.utils.n.e());
            aVar2.g(com.bytedance.android.livesdk.chatroom.utils.n.f());
            aVar2.d(com.bytedance.android.livesdk.chatroom.utils.n.g());
            aVar2.b(com.bytedance.android.livesdk.utils.LiveActivityHelper.a.a());
            aVar2.h(ac());
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
            if (a2 != null) {
                aVar2.a(a2.a());
            }
            i.onEnterCommerceLiveRoomSuccess(this, R.getOwner().getId(), String.valueOf(R.getId()), new com.bytedance.android.livesdk.commerce.b(booleanValue, B(), aVar, R, aVar2, (ILivePromotionActionListener) ZeusTransformUtils.preCheckCast(WeakReferenceWrapper.wrap(this.bI), ILivePromotionActionListener.class, "com.byted.broadcast.lite")));
            com.bytedance.android.livesdk.lifecycle.a aVar3 = (com.bytedance.android.livesdk.lifecycle.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.lifecycle.a.class), com.bytedance.android.livesdk.lifecycle.a.class, "com.byted.broadcast.lite");
            if (aVar3 != null) {
                aVar3.onEnterLiveRoomSuccess(this, R.getOwner().getId(), String.valueOf(R.getId()), new com.bytedance.android.livesdk.j.a.a(this, booleanValue, B(), aVar, R, aVar2, (ILivePromotionActionListener) ZeusTransformUtils.preCheckCast(WeakReferenceWrapper.wrap(this.bI), ILivePromotionActionListener.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.chatroom.ui.a.30
                    final /* synthetic */ a a;

                    {
                        IECEventParams iECEventParams = (IECEventParams) ZeusTransformUtils.wrapperContextForParams(aVar2, IECEventParams.class, "com.byted.broadcast.lite");
                        ILivePromotionActionListener iLivePromotionActionListener = (ILivePromotionActionListener) ZeusTransformUtils.wrapperContextForParams(r16, ILivePromotionActionListener.class, "com.byted.broadcast.lite");
                        this.a = this;
                    }
                });
            }
        }
    }

    private String ac() {
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.aa.class);
        if (ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.log.filter.ac.class)) {
            return ((com.bytedance.android.livesdk.log.filter.ac) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.log.filter.ac.class, "com.byted.broadcast.lite")).b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ad() {
        float dip2Px;
        if (!S() || getView() == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        g.a w = w();
        if (this.N) {
            this.N = false;
            w.a(false);
        }
        boolean af = af();
        if (U() && !this.e.isWithLinkMic() && !ae() && !af) {
            int d = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_message_view_height, "dimen", "ttlive_radio_message_view_height"));
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 281.0f);
                d = ((an() - dip2Px2) - ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 76.0f))) - com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin"));
            }
            b(com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_message_view_width, "dimen", "ttlive_radio_message_view_width")), d);
            w.a(d);
            this.bR = d;
        } else if (U() && (this.e.isWithLinkMic() || af)) {
            int d2 = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_message_view_height, "dimen", "ttlive_radio_interact_message_view_height"));
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 528.0f);
                } else {
                    dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 478.0f);
                }
                d2 = (an() - ((int) dip2Px)) - com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin"));
            }
            b(-1, d2);
            w.a(d2);
            this.bS = d2;
        } else {
            LiveRecyclableWidget liveRecyclableWidget = this.D;
            if (liveRecyclableWidget != null && liveRecyclableWidget.containerView != null) {
                this.D.containerView.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.31
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!a.this.S() || a.this.D == null || a.this.D.containerView == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = a.this.D.containerView.getLayoutParams();
                        a.this.a("init", "height: " + layoutParams.height + ", width: " + layoutParams.width);
                    }
                });
            }
        }
        a(w);
    }

    private boolean ae() {
        return this.e.linkMap != null && this.e.linkMap.containsKey(String.valueOf(1));
    }

    private boolean af() {
        return com.bytedance.android.live.core.utils.an.a(308.0f) + (com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin")) + com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_message_view_height, "dimen", "ttlive_radio_message_view_height"))) > (getView() != null ? getView().getHeight() : UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
    }

    public void l() {
        GameAbsInteractionDelegate gameAbsInteractionDelegate;
        Runnable runnable = this.bZ;
        if (runnable != null) {
            this.at.post(runnable);
            this.bZ = null;
        }
        v();
        com.ss.ugc.live.b.a.c.d a2 = ba.a();
        if (a2 != null) {
            try {
                a2.a();
                boolean z = Looper.myLooper() != Looper.getMainLooper();
                String name = Thread.currentThread().getName();
                com.bytedance.android.livesdk.log.j.b().b("ttlive_msg", "start query message, isMain=" + z + ", name=" + name);
            } catch (Exception e) {
                if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isLocalTest()) {
                    throw e;
                }
            }
        }
        if (this.e.getOwner() != null && !this.ar) {
            this.ar = true;
        }
        this.ay = new GestureDetector((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new b());
        this.ce = new LiveRecordGestureHelper((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.s.a(this.cf);
        com.bytedance.android.livesdk.chatroom.presenter.e eVar = new com.bytedance.android.livesdk.chatroom.presenter.e(this.y);
        this.au = eVar;
        eVar.a(this);
        com.bytedance.android.livesdk.chatroom.presenter.j jVar = new com.bytedance.android.livesdk.chatroom.presenter.j();
        this.av = jVar;
        jVar.a(this);
        com.bytedance.android.livesdk.chatroom.presenter.m mVar = new com.bytedance.android.livesdk.chatroom.presenter.m(this.y);
        this.aw = mVar;
        mVar.attachView(this);
        if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
            com.bytedance.android.live.gift.b.a giftGuidePresenter = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getGiftGuidePresenter(this.y);
            this.bN = giftGuidePresenter;
            giftGuidePresenter.attachView(this);
        }
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a(this);
        if (this.R && (gameAbsInteractionDelegate = this.Q) != null) {
            gameAbsInteractionDelegate.a();
        }
        aj();
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        c(g.a());
        if (g.d()) {
            al();
        } else {
            a((User) null);
        }
        ((com.bytedance.android.live.core.rxutils.autodispose.v) ZeusTransformUtils.preCheckCast(g.i().observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$Ll4dPWPVxZF9GcMU6ysND_3ey94
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.base.model.user.l) obj);
            }
        });
        com.bytedance.android.live.core.performance.c.b(c.a.h);
        com.bytedance.android.live.core.performance.b.a().a(c.a.h.name());
        com.bytedance.android.live.core.performance.c.b(c.a.k);
        com.bytedance.android.live.core.performance.b.a().a(c.a.k.name());
        a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.C.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000);
        ILivePlayerClient currentClient = LiveRoomPlayer.getCurrentClient();
        if (currentClient != null) {
            final IRoomEventHub eventHub = currentClient.getEventHub();
            a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$SxF-nEaLiKcBEZ23w4uShmycxn8
                @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                public final void call(ILiveRoomController iLiveRoomController) {
                    a.b(eventHub, iLiveRoomController);
                }
            });
        }
        ah();
        com.bytedance.android.live.core.b.a.c("AbsInteractionFragment", "room entered " + this.e.getIdStr());
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$wnImN5CyIUlY-7lYeueP8GG5TPM
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.i(iLiveRoomController);
            }
        });
        com.bytedance.android.livesdk.w.a a3 = com.bytedance.android.livesdk.w.b.a.a();
        if (a3 != null) {
            a3.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        c(lVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(IRoomEventHub iRoomEventHub, ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onRoomEventHubAttached((IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(iRoomEventHub, IRoomEventHub.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onWidgetLoadFinished();
    }

    public com.bytedance.android.livesdk.room.b.d K() {
        if (this.aI == null) {
            this.aI = new com.bytedance.android.livesdk.room.b.d(z(), (IShortTermIconFramework) ZeusTransformUtils.preCheckCast(this.z.l().c(), IShortTermIconFramework.class, "com.byted.broadcast.lite"), this.y);
        }
        return this.aI;
    }

    public Map<ILayoutConstraint, com.bytedance.android.livesdk.room.placeholder.widget.a> z() {
        return new HashMap();
    }

    private ILiveRoomFunctionHandler ag() {
        return new com.bytedance.android.livesdk.room.b.b(this.y);
    }

    private boolean b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (bU || !DrawerGuideUtils.a.g() || !com.bytedance.android.livesdk.chatroom.utils.k.a(getArguments(), R()) || com.bytedance.android.livesdk.slideuptip.b.a()) {
            return false;
        }
        final am amVar = new am((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (amVar.a()) {
            return false;
        }
        com.bytedance.android.live.room.i iVar = this.aD;
        if (iVar != null) {
            iVar.a();
        }
        amVar.b();
        amVar.setCancelable(true);
        amVar.setCanceledOnTouchOutside(true);
        amVar.show();
        amVar.a(new View.OnClickListener(this, amVar, runnable2) { // from class: com.bytedance.android.livesdk.chatroom.ui.a.32
            final /* synthetic */ am a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ a c;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.c = this;
                this.b = runnable3;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.a.dismiss();
                this.b.run();
            }
        });
        amVar.b(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.33
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("toast"));
                Bundle bundle = new Bundle();
                bundle.putString("pull_type", "toast");
                com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, a.this.y);
                amVar.dismiss();
                if (a.this.e == null || a.this.e.author() == null) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(a.this.e.getId()));
                hashMap.put("anchor_id", a.this.e.author().getId());
                com.bytedance.android.livesdk.log.h.a().a("livesdk_exit_room_pop_click", hashMap, new Object[0]);
            }
        });
        Room room = this.e;
        if (room != null && room.author() != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.e.getId()));
            hashMap.put("anchor_id", this.e.author().getId());
            com.bytedance.android.livesdk.log.h.a().a("livesdk_exit_room_pop_show", hashMap, new Object[0]);
        }
        return true;
    }

    private boolean c(Runnable runnable) {
        String str;
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        str = "";
        if (a2 != null && ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.log.filter.t.class)) {
            com.bytedance.android.livesdk.log.filter.t tVar = (com.bytedance.android.livesdk.log.filter.t) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.log.filter.t.class, "com.byted.broadcast.lite");
            String str2 = tVar.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
            str = tVar.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
            if (TextUtils.isEmpty(str)) {
                str = str2;
            } else {
                str = str2 + "_" + str;
            }
        }
        if (((com.bytedance.android.livesdk.config.c) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.CLOSE_GUIDE_CONFIG.getValue(), com.bytedance.android.livesdk.config.c.class, "com.byted.broadcast.lite")).e == null || !Arrays.asList(((com.bytedance.android.livesdk.config.c) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.CLOSE_GUIDE_CONFIG.getValue(), com.bytedance.android.livesdk.config.c.class, "com.byted.broadcast.lite")).e).contains(str)) {
            return false;
        }
        GuideRoomQuitDialog guideRoomQuitDialog = new GuideRoomQuitDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (guideRoomQuitDialog.a()) {
            return false;
        }
        guideRoomQuitDialog.setOnDismissListener(new DialogInterface.OnDismissListener(this, runnable2) { // from class: com.bytedance.android.livesdk.chatroom.ui.a.34
            final /* synthetic */ Runnable a;
            final /* synthetic */ a b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                this.a.run();
            }
        });
        guideRoomQuitDialog.setCancelable(false);
        guideRoomQuitDialog.setCanceledOnTouchOutside(false);
        guideRoomQuitDialog.show();
        bU = true;
        return true;
    }

    public void v() {
        this.aC.add(new com.bytedance.android.livesdk.l.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$94xd_yue0aG5mzUJRO5uFuIK6oY
            @Override // com.bytedance.android.livesdk.l.a
            public final boolean intercept(Runnable runnable, boolean z) {
                boolean b2;
                b2 = a.this.b(runnable, z);
                return b2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (z) {
            return false;
        }
        return c(runnable2) || b(runnable2);
    }

    public boolean a(com.bytedance.android.live.gift.b.b bVar, long j, String str, long j2) {
        com.bytedance.android.live.gift.b.b bVar2 = (com.bytedance.android.live.gift.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.gift.b.b.class, "com.byted.broadcast.lite");
        if (((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).getDigging()) {
            return false;
        }
        try {
        } catch (Throwable th) {
            Logger.e(th.getMessage());
        }
        if (getParentFragment() != null && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getParentFragment().getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.livesdk.gift.model.c cVar = null;
            if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
                cVar = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(j);
            }
            if (cVar == null) {
                return false;
            }
            if (this.bM == null) {
                this.bM = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getGiftGuideDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getParentFragment().getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.e, TTLiveSDKContext.getHostService().g().a(), bVar2, j, str, j2, this.d, this.y);
            }
            Dialog dialog = this.bM;
            if (dialog != null && !dialog.isShowing() && !com.bytedance.android.livesdk.slideuptip.b.a()) {
                this.bM.show();
                com.bytedance.android.livesdk.c.a().b();
                this.bM.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        com.bytedance.android.livesdk.c.a().c();
                        a.this.y.a("cmd_start_count_authorization", true);
                    }
                });
                return true;
            }
            return false;
        }
        return false;
    }

    public void a() {
        Dialog dialog = this.bM;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.bM.dismiss();
        this.bM = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        char c2;
        Room room;
        if (!S() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        switch (a2.hashCode()) {
            case -2095376959:
                if (a2.equals("cmd_update_live_challenge")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1989081898:
                if (a2.equals("cmd_enter_widget_layout_change")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1836833765:
                if (a2.equals("cmd_widget_loaded")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1834997871:
                if (a2.equals("data_member_count_str")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1540323875:
                if (a2.equals("cmd_pk_state_change")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1381247050:
                if (a2.equals("data_promotion_right_card_container_show")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -1363554791:
                if (a2.equals("mic_room_widget_entry_show")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -1130046128:
                if (a2.equals("cmd_interact_player_view_change")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -1093702240:
                if (a2.equals("data_online_changed_list")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -1091008631:
                if (a2.equals("cmd_multi_state_change")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -993227351:
                if (a2.equals("cmd_duty_gift_changed")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -970251873:
                if (a2.equals("data_member_count")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -797556114:
                if (a2.equals("cmd_close_h5_dialog")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -497602355:
                if (a2.equals("cmd_draw_guess_game_state_change")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case -435307162:
                if (a2.equals("cmd_specific_behavior_un_loaded")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -424351287:
                if (a2.equals("cmd_show_fans_club_setting")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case -271145422:
                if (a2.equals("cmd_interact_audio")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case -261927283:
                if (a2.equals("cmd_video_talkroom_state_change")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case -131538915:
                if (a2.equals("data_effect_game_state")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case -81738768:
                if (a2.equals("cmd_adjust_video_interact_stream_bottom")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 256598095:
                if (a2.equals("cmd_update_live_hotspot_show")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 297505362:
                if (a2.equals("data_right_bottom_banner_container_show")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case 309908432:
                if (a2.equals("data_media_introduction_showing")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            case 373304631:
                if (a2.equals("cmd_specific_view_loaded")) {
                    c2 = 23;
                    break;
                }
                c2 = 65535;
                break;
            case 428857016:
                if (a2.equals("cmd_specific_widget_loaded")) {
                    c2 = 24;
                    break;
                }
                c2 = 65535;
                break;
            case 506917167:
                if (a2.equals("data_login_event")) {
                    c2 = 25;
                    break;
                }
                c2 = 65535;
                break;
            case 694542470:
                if (a2.equals("cmd_equal_talkroom_state_change")) {
                    c2 = 26;
                    break;
                }
                c2 = 65535;
                break;
            case 985679695:
                if (a2.equals("data_bottom_right_state")) {
                    c2 = 27;
                    break;
                }
                c2 = 65535;
                break;
            case 1008814090:
                if (a2.equals("cmd_refresh_user_in_room")) {
                    c2 = 28;
                    break;
                }
                c2 = 65535;
                break;
            case 1041829802:
                if (a2.equals("data_ktv_state")) {
                    c2 = 29;
                    break;
                }
                c2 = 65535;
                break;
            case 1287703121:
                if (a2.equals("cmd_ktv_lyrics_show")) {
                    c2 = 30;
                    break;
                }
                c2 = 65535;
                break;
            case 1420969527:
                if (a2.equals("data_is_score_open")) {
                    c2 = 31;
                    break;
                }
                c2 = 65535;
                break;
            case 1446063636:
                if (a2.equals("data_right_bottom_banner_show")) {
                    c2 = ' ';
                    break;
                }
                c2 = 65535;
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = '!';
                    break;
                }
                c2 = 65535;
                break;
            case 1631824572:
                if (a2.equals("cmd_video_orientation_changed")) {
                    c2 = '\"';
                    break;
                }
                c2 = 65535;
                break;
            case 1699934400:
                if (a2.equals("data_live_scene_shown")) {
                    c2 = '#';
                    break;
                }
                c2 = 65535;
                break;
            case 1722450802:
                if (a2.equals("cmd_show_user_profile")) {
                    c2 = '$';
                    break;
                }
                c2 = 65535;
                break;
            case 1853533171:
                if (a2.equals("data_room_pk_disable")) {
                    c2 = '%';
                    break;
                }
                c2 = 65535;
                break;
            case 1871873441:
                if (a2.equals("data_room_comment_status")) {
                    c2 = '&';
                    break;
                }
                c2 = 65535;
                break;
            case 1896837901:
                if (a2.equals("cmd_live_radio")) {
                    c2 = '\'';
                    break;
                }
                c2 = 65535;
                break;
            case 1939188655:
                if (a2.equals("data_screen_record_is_open")) {
                    c2 = '(';
                    break;
                }
                c2 = 65535;
                break;
            case 1995521258:
                if (a2.equals("cmd_specific_behavior_loaded")) {
                    c2 = ')';
                    break;
                }
                c2 = 65535;
                break;
            case 2002249609:
                if (a2.equals("cmd_sticker_is_selected")) {
                    c2 = '*';
                    break;
                }
                c2 = 65535;
                break;
            case 2016519596:
                if (a2.equals("mic_room_widget_show")) {
                    c2 = '+';
                    break;
                }
                c2 = 65535;
                break;
            case 2085465782:
                if (a2.equals("data_room_banner_status")) {
                    c2 = ',';
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 6:
            case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                if (((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_live_scene_shown", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    h(true);
                    return;
                }
                return;
            case 1:
                b(((bj) ZeusTransformUtils.preCheckCast(dVar.b(), bj.class, "com.byted.broadcast.lite")).a());
                return;
            case 2:
                l();
                return;
            case 3:
                this.bz = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite");
                return;
            case 4:
                if (h()) {
                    b((com.bytedance.android.livesdk.chatroom.event.u) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.u.class, "com.byted.broadcast.lite"));
                }
                a((com.bytedance.android.livesdk.chatroom.event.u) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.u.class, "com.byted.broadcast.lite"));
                return;
            case 5:
                this.ad = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                y();
                return;
            case 7:
                if (h()) {
                    com.bytedance.android.live.liveinteract.api.b.b.a aVar = (com.bytedance.android.live.liveinteract.api.b.b.a) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.liveinteract.api.b.b.a.class, "com.byted.broadcast.lite");
                    this.aa = aVar.a();
                    this.ab = aVar.b();
                    this.af = !aVar.a();
                    a(-1, aVar.a() ? this.bQ : this.bP, aVar.a() ? "video_interact_on" : "video_interact_off");
                    l(!aVar.a());
                    return;
                }
                return;
            case '\b':
                this.bH = (List) ZeusTransformUtils.preCheckCast(this.y.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite");
                return;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                c((com.bytedance.android.livesdk.chatroom.event.af) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.af.class, "com.byted.broadcast.lite"));
                b((com.bytedance.android.livesdk.chatroom.event.af) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.af.class, "com.byted.broadcast.lite"));
                return;
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                m(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case 11:
                this.by = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                return;
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                LiveDialogFragment liveDialogFragment = this.aq;
                if (liveDialogFragment != null) {
                    liveDialogFragment.dismissAllowingStateLoss();
                    return;
                }
                return;
            case '\r':
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                    a((LiveGuessDrawEvent) ZeusTransformUtils.preCheckCast(dVar.b(), LiveGuessDrawEvent.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 14:
                ah();
                a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$t-0eSYFxh8YmIAO98lyzmk0QrP8
                    @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                    public final void call(ILiveRoomController iLiveRoomController) {
                        a.this.g(iLiveRoomController);
                    }
                });
                return;
            case 15:
                a((com.bytedance.android.livesdk.chatroom.event.l) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.l.class, "com.byted.broadcast.lite"));
                return;
            case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                com.bytedance.android.live.liveinteract.api.b.a.d dVar2 = (com.bytedance.android.live.liveinteract.api.b.a.d) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.liveinteract.api.b.a.d.class, "com.byted.broadcast.lite");
                String str = dVar2.a ? "audio_interact_on" : "audio_interact_off";
                if (this.bS == 0) {
                    ai();
                }
                if (this.bS == -1) {
                    this.bS = -2;
                }
                a(dVar2.a ? this.bS : this.bR, -1, str);
                b(dVar2.a);
                return;
            case 17:
                b((bc) ZeusTransformUtils.preCheckCast(dVar.b(), bc.class, "com.byted.broadcast.lite"));
                a((bc) ZeusTransformUtils.preCheckCast(dVar.b(), bc.class, "com.byted.broadcast.lite"));
                break;
            case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                this.bD = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                return;
            case 19:
                e(((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            case 21:
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                    this.ac = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    y();
                    return;
                }
                return;
            case 22:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                if (getView() != null) {
                    Room room2 = this.e;
                    if (room2 != null && room2.mRoomAuthStatus != null && this.e.mRoomAuthStatus.enableBanner != 2) {
                        UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), booleanValue ? 4 : 0);
                    }
                    y();
                    Room room3 = this.e;
                    if (room3 == null || room3.mRoomAuthStatus == null || !this.e.mRoomAuthStatus.enableChat) {
                        return;
                    }
                    UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), booleanValue ? 4 : 0);
                    return;
                }
                return;
            case 23:
                ah();
                a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$c_PBi9tRYCEWaYyADzeBFHCdwME
                    @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                    public final void call(ILiveRoomController iLiveRoomController) {
                        a.this.f(iLiveRoomController);
                    }
                });
                return;
            case 24:
                ah();
                a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$htkUJeMccpscXi4vcWgX282Fo5k
                    @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                    public final void call(ILiveRoomController iLiveRoomController) {
                        a.this.e(iLiveRoomController);
                    }
                });
                return;
            case NormalGiftView.INVALIDATE_DELAYED_TIME /* 25 */:
                if (((com.bytedance.android.livesdk.chatroom.event.ab) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.ab.class, "com.byted.broadcast.lite")).a) {
                    al();
                    return;
                }
                return;
            case 26:
                a((com.bytedance.android.livesdk.chatroom.event.k) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.k.class, "com.byted.broadcast.lite"));
                return;
            case 27:
                y();
                return;
            case 28:
                if (TTLiveSDKContext.getHostService().g().d()) {
                    al();
                    return;
                }
                return;
            case 29:
                this.bC = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                return;
            case 30:
                c(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_NO_PASS /* 31 */:
                d(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_MACHINE /* 32 */:
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 && ZeusTransformUtils.instanceOf(dVar.b(), be.class) && ((be) ZeusTransformUtils.preCheckCast(dVar.b(), be.class, "com.byted.broadcast.lite")).b == 0) {
                    this.ac = ((be) ZeusTransformUtils.preCheckCast(dVar.b(), be.class, "com.byted.broadcast.lite")).a;
                    y();
                    return;
                }
                return;
            case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_HUMAN /* 33 */:
                break;
            case '\"':
                bb bbVar = (bb) ZeusTransformUtils.preCheckCast(dVar.b(), bb.class, "com.byted.broadcast.lite");
                a(bbVar.a(), bbVar.b());
                return;
            case '#':
                h(((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case '$':
                b((UserProfileEvent) ZeusTransformUtils.preCheckCast(dVar.b(), UserProfileEvent.class, "com.byted.broadcast.lite"));
                return;
            case '%':
                this.N = true;
                this.O = false;
                ad();
                return;
            case '&':
                if (getView() == null || (room = this.e) == null || room.mRoomAuthStatus == null) {
                    return;
                }
                UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), this.e.mRoomAuthStatus.enableChat ? 0 : 8);
                return;
            case '\'':
                a(((com.bytedance.android.live.liveinteract.api.b.a.d) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.liveinteract.api.b.a.d.class, "com.byted.broadcast.lite")).a, false);
                return;
            case '(':
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
                if (this.f) {
                    Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(this.y.e("data_keyboard_status"), Boolean.class, "com.byted.broadcast.lite");
                    if (bool == null) {
                        bool = false;
                    }
                    if (bool2 == null) {
                        bool2 = false;
                    }
                    if (bool.booleanValue()) {
                        return;
                    }
                    bool2.booleanValue();
                    return;
                }
                return;
            case ')':
                ah();
                a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$XzN74q3-RH2Yfeuzpt5TyZjyukA
                    @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                    public final void call(ILiveRoomController iLiveRoomController) {
                        a.this.h(iLiveRoomController);
                    }
                });
                return;
            case '*':
                a((com.bytedance.android.live.broadcast.api.model.n) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.broadcast.api.model.n.class, "com.byted.broadcast.lite"));
                return;
            case '+':
                ((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                return;
            case ',':
                if (getView() != null) {
                    Room room4 = this.e;
                    if (room4 != null && room4.mRoomAuthStatus != null && this.e.mRoomAuthStatus.enableBanner != 2) {
                        UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), 0);
                        UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container")), 0);
                    } else {
                        UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), 4);
                        UIUtils.setViewVisibility(getView().findViewById(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container")), 4);
                    }
                    y();
                    return;
                }
                return;
            default:
                return;
        }
        a((c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_pk_state", c.f.b), c.f.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(ILiveRoomController iLiveRoomController) {
        ILiveRoomController iLiveRoomController2 = (ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite");
        ToolbarBehaviorData toolbarBehaviorData = (ToolbarBehaviorData) ZeusTransformUtils.preCheckCast(this.y.b("cmd_specific_behavior_loaded", (Object) null), ToolbarBehaviorData.class, "com.byted.broadcast.lite");
        if (toolbarBehaviorData != null) {
            iLiveRoomController2.onSpecificBehaviorLoad(toolbarBehaviorData.getA(), toolbarBehaviorData.getB(), toolbarBehaviorData.getC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(ILiveRoomController iLiveRoomController) {
        ILiveRoomController iLiveRoomController2 = (ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite");
        ToolbarBehaviorData toolbarBehaviorData = (ToolbarBehaviorData) ZeusTransformUtils.preCheckCast(this.y.b("cmd_specific_behavior_un_loaded", (Object) null), ToolbarBehaviorData.class, "com.byted.broadcast.lite");
        if (toolbarBehaviorData != null) {
            iLiveRoomController2.onSpecificBehaviorUnload(toolbarBehaviorData.getA(), toolbarBehaviorData.getB(), toolbarBehaviorData.getC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onSpecificViewAttached((String) ZeusTransformUtils.preCheckCast(this.y.b("cmd_specific_view_loaded", ""), String.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onSpecificWidgetLoadFinished((String) ZeusTransformUtils.preCheckCast(this.y.b("cmd_specific_widget_loaded", ""), String.class, "com.byted.broadcast.lite"));
    }

    private void ah() {
        a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$1QIWIymjODfYzUQ45wYvrPe4pYQ
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.this.d(iLiveRoomController);
            }
        });
        a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$X4Pgj8L_CfWX2ceCjmHDOWh6IsY
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.this.c(iLiveRoomController);
            }
        });
        a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$mxbzpKXdwIpN5jQ8Iibhq_dEbBk
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.this.b(iLiveRoomController);
            }
        });
        if (!this.aG) {
            a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$QhCi1eiIFGuoxIBm77Q_WSsTnqo
                @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                public final void call(ILiveRoomController iLiveRoomController) {
                    a.this.a(iLiveRoomController);
                }
            });
            this.aG = true;
        }
        if (this.aH) {
            return;
        }
        if (this.e == null) {
            this.e = (Room) ZeusTransformUtils.preCheckCast(this.y.e("data_room"), Room.class, "com.byted.broadcast.lite");
        }
        Room room = this.e;
        ILivePlayerClient curPlayer = room != null ? LiveRoomPlayer.curPlayer(room.getId(), false) : null;
        final IRoomEventHub eventHub = curPlayer != null ? curPlayer.getEventHub() : null;
        if (eventHub != null) {
            a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$aq-SBkASJG3ivSVotSEjhLI4edg
                @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
                public final void call(ILiveRoomController iLiveRoomController) {
                    a.a(eventHub, iLiveRoomController);
                }
            });
            this.aH = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onRoomStatusChanged(av());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(ILiveRoomController iLiveRoomController) {
        ILiveRoomController iLiveRoomController2 = (ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite");
        if (this.aE) {
            return;
        }
        ILiveRoomViewHandler K = K();
        if (com.bytedance.android.livesdk.utils.k.a()) {
            K = new com.bytedance.android.livesdk.room.b.a(K);
        }
        iLiveRoomController2.onViewHandlerAttached(K);
        this.aE = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ILiveRoomController iLiveRoomController) {
        com.ss.ugc.live.b.a.c.d dVar;
        ILiveRoomController iLiveRoomController2 = (ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite");
        if (this.aJ == null && (dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.y.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite")) != null) {
            this.aJ = new com.bytedance.android.livesdk.room.b.c(dVar);
        }
        com.bytedance.android.livesdk.room.b.c cVar = this.aJ;
        if (cVar == null || this.aF) {
            return;
        }
        iLiveRoomController2.onMessageHandlerAttached(cVar);
        this.aF = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onFunctionHandlerAttached(ag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IRoomEventHub iRoomEventHub, ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onRoomEventHubAttached((IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(iRoomEventHub, IRoomEventHub.class, "com.byted.broadcast.lite"));
    }

    private void ai() {
        float dip2Px;
        this.bS = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_message_view_height, "dimen", "ttlive_radio_interact_message_view_height"));
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1 || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 528.0f);
        } else {
            dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 478.0f);
        }
        this.bS = (an() - ((int) dip2Px)) - com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin"));
    }

    public void a(g.a aVar) {
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        if (a2 != null) {
            this.ae.a(aVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
            this.ae.a(aVar, this.t, a2);
            if (this.e.isMediaRoom() && this.e.getRoomAuthStatus().enableGift && h()) {
                return;
            }
            a(a2.height, a2.bottomMargin);
        }
    }

    public void y() {
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        if (a2 != null) {
            g.a w = w();
            this.ae.a(w, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
            this.ae.a(w, this.t, a2);
            if (this.e.isMediaRoom() && this.e.getRoomAuthStatus().enableGift && h()) {
                return;
            }
            a(a2.height, a2.bottomMargin);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.chatroom.event.l lVar) {
        z zVar = this.aO;
        if (zVar == null) {
            this.aO = z.a(this.aA, B(), this.y, lVar.b, lVar.a);
        } else {
            zVar.a(lVar.b, lVar.a);
        }
        this.aO.show(getChildFragmentManager(), z.a);
    }

    private void a(com.bytedance.android.live.broadcast.api.model.n nVar) {
        if (S()) {
            this.w.removeMessages(100);
            if (nVar.a == null || TextUtils.equals("", nVar.a.getRealId())) {
                return;
            }
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("sticker_id", String.valueOf(nVar.a.getId()));
            hashMap.put("is_video_sticker", String.valueOf(nVar.a.isVideoUsedSticker() ? 1 : 0));
            hashMap.put("impr_position", String.valueOf(nVar.c));
            hashMap.put("tab", nVar.b);
            com.bytedance.android.livesdk.log.h.a().a("live_take_sticker_select", a(hashMap), new Object[]{new com.bytedance.android.livesdk.log.model.s().b("live_take").f("click").a("live_take_detail")});
            Message message = new Message();
            message.obj = nVar.a;
            message.what = 100;
            this.w.sendMessageDelayed(message, 30000L);
        }
    }

    private void a(Sticker sticker) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("sticker_id", String.valueOf(sticker.getId()));
        hashMap.put("is_video_sticker", String.valueOf(sticker.isVideoUsedSticker() ? 1 : 0));
        com.bytedance.android.livesdk.log.h.a().a("live_take_sticker_effective_use", a(hashMap), new Object[]{new com.bytedance.android.livesdk.log.model.s().b("live_take").f("click").a("live_take_detail")});
    }

    private HashMap<String, String> a(HashMap<String, String> hashMap) {
        Room room = this.e;
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room != null ? room.getId() : 0L));
        return hashMap;
    }

    private void a(boolean z, boolean z2) {
        int d;
        if (z && ((!z2 || this.b != EnumC0069a.RADIO_INTERACT) && (z2 || this.b != EnumC0069a.RADIO))) {
            this.c = this.b;
            this.b = z2 ? EnumC0069a.RADIO_INTERACT : EnumC0069a.RADIO;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.q.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (z2) {
                d = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_banner_view_margin_bottom_for_radio_interact, "dimen", "ttlive_banner_view_margin_bottom_for_radio_interact"));
            } else if (LiveRoomFollowMoveDownUtils.a.b()) {
                d = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_bottom_follow_move_down_style_v2, "dimen", "ttlive_top_left_banner_padding_bottom_follow_move_down_style_v2"));
            } else {
                d = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_bottom, "dimen", "ttlive_top_left_banner_padding_bottom"));
            }
            layoutParams.bottomMargin = d;
            layoutParams.rightMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_banner_view_margin_right_for_radio_interact, "dimen", "ttlive_banner_view_margin_right_for_radio_interact"));
            this.q.setLayoutParams(layoutParams);
            ao();
        } else if (!z && this.b != EnumC0069a.NORMAL) {
            EnumC0069a enumC0069a = this.c;
            this.b = enumC0069a;
            if (enumC0069a == EnumC0069a.NORMAL) {
                this.q.setLayoutParams(this.ap);
                ao();
            } else if (this.b == EnumC0069a.RADIO) {
                this.b = EnumC0069a.NORMAL;
                a(true, false);
            }
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        if (this.af) {
            a(a2);
            a("adjust_right_bottom_banner", (String) null);
        }
        this.ae.a(w(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w(), this.t, a2);
    }

    public void a(View.OnTouchListener onTouchListener) {
        View.OnTouchListener onTouchListener2 = (View.OnTouchListener) ZeusTransformUtils.wrapperContextForParams(onTouchListener, View.OnTouchListener.class, "com.byted.broadcast.lite");
        if (onTouchListener2 == null || this.bX.contains(onTouchListener2)) {
            return;
        }
        this.bX.add(onTouchListener2);
    }

    public void a(DialogInterface.OnKeyListener onKeyListener) {
        DialogInterface.OnKeyListener onKeyListener2 = (DialogInterface.OnKeyListener) ZeusTransformUtils.wrapperContextForParams(onKeyListener, DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite");
        if (onKeyListener2 == null || this.bY.contains(onKeyListener2)) {
            return;
        }
        this.bY.add(onKeyListener2);
    }

    public void L() {
        if (this.bB == null && t()) {
            this.bB = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.v((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.S, this.T, this.e, getView() != null ? getView().findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")) : null);
            if (B()) {
                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.b().a(ToolbarButton.RECORD, this.bB);
            } else {
                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.a().a(ToolbarButton.RECORD, this.bB);
                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.c().a(ToolbarButton.RECORD_LANDSCAPE, this.bB);
            }
        }
    }

    @Override // com.bytedance.android.live.room.e
    public void onActivityResult(int i, int i2, Intent intent) {
        RadioWidget radioWidget = this.ba;
        if (radioWidget != null) {
            radioWidget.onActivityResult(i, i2, intent);
        }
        com.bytedance.android.live.broadcast.api.c.e eVar = this.bq;
        if (eVar != null) {
            eVar.a(i, i2, intent);
        }
    }

    private void aj() {
        Room room = this.e;
        if (room == null || room.getOwner() == null || this.ar) {
            return;
        }
        this.ar = true;
    }

    public void a(final EnterRoomExtra enterRoomExtra) {
        WeakHandler weakHandler;
        final com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.y.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (enterRoomExtra == null || enterRoomExtra.memberMessage == null || dVar == null || (weakHandler = this.w) == null) {
            return;
        }
        weakHandler.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$U1AVSP8XgBHA3xV4lOp2XibVf-o
            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(dVar, enterRoomExtra);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.ss.ugc.live.b.a.c.d dVar, EnterRoomExtra enterRoomExtra) {
        ((com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite")).a(enterRoomExtra.memberMessage, true);
        this.y.a("data_is_need_to_filter_self_enter_msg", true);
    }

    @Override // com.bytedance.android.live.room.e
    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return;
        }
        if (this.aL != null) {
            this.bZ = null;
            runnable2.run();
        } else {
            this.bZ = runnable2;
        }
    }

    public void a(long j) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.TobGoldBoxHelper.k(false, 2));
        if (this.w.hasMessages(200)) {
            this.w.removeMessages(200);
        }
        this.w.sendEmptyMessageDelayed(200, j);
    }

    public void f(boolean z) {
        if (z) {
            if (S()) {
                ak akVar = this.aP;
                if ((akVar == null || !akVar.isShowing()) && !((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).getDigging()) {
                    RoomContext roomContext = this.z;
                    if (roomContext != null && ((Boolean) ZeusTransformUtils.preCheckCast(roomContext.v().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        com.bytedance.android.live.core.b.a.c("follow_guide", "intercept remind follow since hasShownLinkFollowGuide");
                        return;
                    }
                    if (this.aP == null) {
                        this.aP = new ak((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), B(), this.e, this.d);
                    }
                    this.aP.a(this.y);
                    if (this.aP.getWindow() != null) {
                        this.aP.getWindow().setDimAmount(0.0f);
                    }
                    this.aP.show();
                    com.bytedance.android.livesdk.log.h.a().a("follow_popup_show", new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
                    return;
                }
                return;
            }
            return;
        }
        ak akVar2 = this.aP;
        if (akVar2 != null && akVar2.isShowing()) {
            this.aP.dismiss();
            this.y.a("cmd_start_count_authorization", true);
        }
        this.aP = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aA() {
        f(false);
    }

    public void onResume() {
        super.onResume();
        x();
        com.bytedance.android.livesdk.v.a aVar = this.az;
        if (aVar != null) {
            aVar.a();
        }
        this.h = false;
    }

    public void onPause() {
        super.onPause();
        com.bytedance.android.livesdk.v.a aVar = this.az;
        if (aVar != null) {
            aVar.b();
        }
        this.h = true;
    }

    public void onStop() {
        super.onStop();
        com.bytedance.android.livesdk.ak.a.a().a(new AudioCommentStopPlayEvent());
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$YttGfoSExlA-Fm8UDOhSMVsc2gg
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onStop();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
            int b2 = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b();
            if (30003 == b2) {
                d("query_user_room_finish");
                a(new com.bytedance.android.livesdk.chatroom.event.y(7, this.e));
                return;
            }
            if (50001 == b2) {
                ICommentWidget iCommentWidget = this.F;
                if (iCommentWidget != null) {
                    iCommentWidget.a(true);
                    return;
                }
                return;
            }
            if (50002 == b2) {
                d(10);
            } else if (30005 == b2) {
                ar();
            } else if (30006 == b2) {
                o();
            }
        }
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.k kVar) {
        int i;
        int i2;
        if (TextUtils.isEmpty(kVar.b())) {
            return;
        }
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics();
        int i3 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int i4 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (B()) {
            i2 = kVar.a() > 0 ? kVar.a() : i4 / 2;
            i = i3;
        } else {
            i = i4;
            i2 = i;
        }
        a(new com.bytedance.android.livesdk.chatroom.event.am(kVar.b(), "", B() ? 80 : 8388613, i, i2, 0));
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.am amVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (amVar == null || TextUtils.isEmpty(amVar.a())) {
            return;
        }
        int d = amVar.d();
        if (d <= 0) {
            d = B() ? 300 : 240;
        }
        int e = amVar.e();
        if (e <= 0) {
            e = B() ? 400 : 320;
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        String str8 = "";
        if (a2 == null || !ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.log.filter.t.class)) {
            str = "";
            str2 = str;
            str3 = str2;
        } else {
            com.bytedance.android.livesdk.log.filter.t tVar = (com.bytedance.android.livesdk.log.filter.t) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.log.filter.t.class, "com.byted.broadcast.lite");
            str2 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            str3 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
            str = tVar.a().containsKey("event_page") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("event_page"), String.class, "com.byted.broadcast.lite") : "";
        }
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a3 == null || !ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.log.filter.y.class)) {
            str4 = "";
            str5 = str4;
            str6 = str5;
        } else {
            com.bytedance.android.livesdk.log.filter.y yVar = (com.bytedance.android.livesdk.log.filter.y) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.livesdk.log.filter.y.class, "com.byted.broadcast.lite");
            String str9 = yVar.a().containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, "com.byted.broadcast.lite") : "";
            if (yVar.a().containsKey(DefaultLivePlayerActivity.LOG_PB)) {
                str7 = "";
                str8 = (String) ZeusTransformUtils.preCheckCast(yVar.a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite");
            } else {
                str7 = "";
            }
            if (yVar.a().containsKey("request_id")) {
                String str10 = (String) ZeusTransformUtils.preCheckCast(yVar.a().get("request_id"), String.class, "com.byted.broadcast.lite");
                str5 = str8;
                str4 = str9;
                str6 = str10;
            } else {
                str5 = str8;
                str4 = str9;
                str6 = str7;
            }
        }
        UrlBuilder urlBuilder = new UrlBuilder(amVar.a());
        urlBuilder.addParam("language", Locale.CHINA.getLanguage());
        urlBuilder.addParam("enter_from", str2);
        urlBuilder.addParam("source_v3", str3);
        urlBuilder.addParam("anchor_id", str4);
        urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, str5);
        urlBuilder.addParam("request_id", str6);
        urlBuilder.addParam("event_page", str);
        urlBuilder.addParam("event_belong", "live_interact");
        this.aq = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(urlBuilder.build()).c(d).d(e).f(amVar.f()).e(amVar.g()).g(amVar.c()).h(amVar.i()).a(amVar.b()).e(amVar.j()).a(amVar.h()).a();
        LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.aq);
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.f fVar) {
        if (fVar == null || fVar.a == null) {
            return;
        }
        a(fVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ShareReportResult shareReportResult) {
        com.ss.ugc.live.b.a.c.d dVar;
        if (shareReportResult == null || shareReportResult.getDeltaIntimacy() <= 0 || this.e == null || (dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.y.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        dVar.a(com.bytedance.android.livesdk.chatroom.bl.b.a(this.e.getId(), shareReportResult.getDisplayText(), this.aA), true);
    }

    public void onDestroyView() {
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.b();
        this.v.clear();
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null) {
            aVar.a(this);
        }
        com.bytedance.android.live.linkpk.c.h().a(this);
        this.f = false;
        com.bytedance.android.live.gift.b.a aVar2 = this.bN;
        if (aVar2 != null) {
            aVar2.detachView();
        }
        this.w.removeMessages(100);
        super.onDestroyView();
        this.bZ = null;
        GestureDetectLayout gestureDetectLayout = this.s;
        if (gestureDetectLayout != null) {
            gestureDetectLayout.setSlideAction((GestureDetectLayout.a) null);
        }
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$kJ6opBAZefm7ufjLKqOY0N_9yFc
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onDestroyView();
            }
        });
    }

    public void onDestroy() {
        IAnchorBacktrackService iAnchorBacktrackService;
        this.aB = false;
        Q();
        com.bytedance.android.livesdk.lifecycle.a aVar = (com.bytedance.android.livesdk.lifecycle.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.lifecycle.a.class), com.bytedance.android.livesdk.lifecycle.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            Room room = this.e;
            aVar.onInteractionFragmentDestroy((room == null || room.getIdStr() == null) ? "unknown" : this.e.getIdStr());
        }
        this.ai = null;
        com.bytedance.android.livesdk.chatroom.presenter.j jVar = this.av;
        if (jVar != null) {
            jVar.a();
        }
        v vVar = this.aM;
        if (vVar != null && vVar.isShowing()) {
            this.aM.dismiss();
        }
        this.aM = null;
        GameAbsInteractionDelegate gameAbsInteractionDelegate = this.Q;
        if (gameAbsInteractionDelegate != null) {
            gameAbsInteractionDelegate.b();
            this.Q = null;
        }
        z zVar = this.aO;
        if (zVar != null && zVar.isShowing()) {
            this.aO.dismiss();
        }
        f(false);
        com.bytedance.android.livesdk.chatroom.presenter.e eVar = this.au;
        if (eVar != null) {
            eVar.a();
        }
        com.bytedance.android.livesdk.chatroom.presenter.m mVar = this.aw;
        if (mVar != null) {
            mVar.detachView();
        }
        this.w.removeCallbacksAndMessages((Object) null);
        com.bytedance.android.live.broadcast.api.a.a aVar2 = this.bp;
        if (aVar2 != null) {
            aVar2.a();
        }
        com.bytedance.android.live.broadcast.api.a.a aVar3 = this.bp;
        if (aVar3 != null) {
            aVar3.a();
        }
        TTLiveSDKContext.getHostService().k().updateAnimatedFrameScheduler(true);
        this.bX.clear();
        this.bY.clear();
        this.bV.clear();
        this.bW = null;
        com.bytedance.ies.sdk.widgets.a aVar4 = this.y;
        if (aVar4 != null && (iAnchorBacktrackService = (IAnchorBacktrackService) ZeusTransformUtils.preCheckCast(aVar4.b("data_backtrack_service", (Object) null), IAnchorBacktrackService.class, "com.byted.broadcast.lite")) != null) {
            iAnchorBacktrackService.release();
            this.y.a("data_backtrack_service", (Object) null);
        }
        super.onDestroy();
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$dH-yp4IUL5g8IjOt0uVt3AFS8KU
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onDestroy();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.view.a
    public void c(com.bytedance.android.livesdk.message.model.aa aaVar) {
        if (this.f) {
            int a2 = aaVar.a();
            if (3 == a2) {
                d("control_message_action_end");
                a(new com.bytedance.android.livesdk.chatroom.event.y(7, this.e));
                return;
            }
            if (4 != a2) {
                if (1 == a2) {
                    b(aaVar);
                    return;
                } else {
                    if (2 == a2) {
                        a(aaVar);
                        return;
                    }
                    return;
                }
            }
            com.bytedance.android.livesdk.chatroom.event.y yVar = new com.bytedance.android.livesdk.chatroom.event.y(7);
            yVar.a(this.e);
            yVar.a(aaVar);
            a(yVar);
            if (!StringUtils.isEmpty(aaVar.c())) {
                au.a(aaVar.c(), 1);
            }
            a("control_message_room_banned", 0, aaVar.c());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.view.b
    public void a(com.bytedance.android.livesdk.message.model.i iVar) {
        cp cpVar;
        User a2;
        if (!this.f || iVar == null) {
            return;
        }
        switch (AnonymousClass29.a[iVar.getMessageType().ordinal()]) {
            case 1:
                if (iVar.isCurrentRoom(this.e.getId()) && (a2 = (cpVar = (cp) ZeusTransformUtils.preCheckCast(iVar, cp.class, "com.byted.broadcast.lite")).a()) != null && TextUtils.equals(a2.getId(), TTLiveSDKContext.getHostService().g().b())) {
                    if (3 == cpVar.b() || 9 == cpVar.b()) {
                        ICommentWidget iCommentWidget = this.F;
                        if (iCommentWidget != null) {
                            iCommentWidget.a(true);
                        }
                        k(true);
                        return;
                    }
                    if (4 == cpVar.b() || 10 == cpVar.b()) {
                        ICommentWidget iCommentWidget2 = this.F;
                        if (iCommentWidget2 != null) {
                            iCommentWidget2.a(false);
                        }
                        k(false);
                        return;
                    }
                    if (5 == cpVar.b()) {
                        j(true);
                        return;
                    }
                    if (6 == cpVar.b()) {
                        j(false);
                        return;
                    } else if (7 == cpVar.b()) {
                        d(11);
                        return;
                    } else {
                        if (11 == cpVar.b()) {
                            o();
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                LiveRoomNotifyWidget liveRoomNotifyWidget = this.aU;
                if (liveRoomNotifyWidget != null) {
                    liveRoomNotifyWidget.a((dz) ZeusTransformUtils.preCheckCast(iVar, dz.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a(iVar);
                return;
            case 6:
                if (this.bg == null) {
                    FollowGuideWidget followGuideWidget = new FollowGuideWidget(B());
                    this.bg = followGuideWidget;
                    this.C.a(followGuideWidget);
                }
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.b(R(), iVar);
                return;
            case 7:
                b((dp) ZeusTransformUtils.preCheckCast(iVar, dp.class, "com.byted.broadcast.lite"));
                return;
            case 8:
                this.y.a("data_dou_plus_promote_message", iVar);
                return;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                this.y.a("data_live_ecom_message", iVar);
                return;
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                this.y.a("data_d_live_message", iVar);
                return;
            case 11:
                this.y.a("data_hs_fraternity_bubble", iVar);
                return;
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                this.y.a("data_d_live_message", iVar);
                return;
            case 13:
                a((ds) ZeusTransformUtils.preCheckCast(iVar, ds.class, "com.byted.broadcast.lite"));
                return;
            case 14:
                if (this.ax == null) {
                    VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = new VCDAuthorizationNotifyWidget(B());
                    this.ax = vCDAuthorizationNotifyWidget;
                    this.C.a(vCDAuthorizationNotifyWidget);
                }
                if (this.ax.a(iVar)) {
                    com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a(iVar);
                    return;
                }
                return;
            case 15:
                au().a((ed) ZeusTransformUtils.preCheckCast(iVar, ed.class, "com.byted.broadcast.lite"));
                return;
            case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                at();
                return;
            case 17:
                ee eeVar = (ee) ZeusTransformUtils.preCheckCast(iVar, ee.class, "com.byted.broadcast.lite");
                com.bytedance.ies.sdk.widgets.a aVar = this.y;
                boolean z = aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                String str = eeVar.j == null ? "" : eeVar.j;
                com.bytedance.ies.sdk.widgets.a aVar2 = this.y;
                if (aVar2 != null) {
                    if (!z) {
                        str = eeVar.g;
                    }
                    aVar2.a("data_anchor_total_user_count_str", str);
                    return;
                }
                return;
            case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                if (((com.bytedance.android.livesdk.message.model.v) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.v.class, "com.byted.broadcast.lite")).a == 3 && ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(this.y.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
                    toolbarBroadcastStatus.c(true);
                    this.y.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                    return;
                }
                return;
            case 19:
                a((ck) ZeusTransformUtils.preCheckCast(iVar, ck.class, "com.byted.broadcast.lite"));
                return;
            case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                AudienceVideoResolutionManager.a(iVar, (LifecycleOwner) this);
                return;
            case 21:
                com.bytedance.android.livesdk.provider.a.a().a((ep) ZeusTransformUtils.preCheckCast(iVar, ep.class, "com.byted.broadcast.lite"));
                return;
            default:
                return;
        }
    }

    private void a(ds dsVar) {
        Room room;
        if (dsVar == null || (room = this.e) == null) {
            return;
        }
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if (roomAuthStatus == null) {
            roomAuthStatus = new RoomAuthStatus();
            this.e.setRoomAuthStatus(roomAuthStatus);
        }
        roomAuthStatus.setEnableUserCard(dsVar.a());
        com.bytedance.android.live.base.d.a aVar = (com.bytedance.android.live.base.d.a) ZeusTransformUtils.preCheckCast(this.y.b("data_user_info_callback", (Object) null), com.bytedance.android.live.base.d.a.class, "com.byted.broadcast.lite");
        if (aVar != null && !dsVar.a()) {
            com.bytedance.android.live.base.d.b bVar = com.bytedance.android.live.base.d.b.a;
            com.bytedance.android.live.base.d.b.a(aVar);
        } else {
            com.bytedance.android.live.base.d.b bVar2 = com.bytedance.android.live.base.d.b.a;
            com.bytedance.android.live.base.d.b.a();
        }
        this.y.a("data_user_card_change", Boolean.valueOf(dsVar.a()));
    }

    private void a(ck ckVar) {
        if (ckVar == null || this.e == null) {
            return;
        }
        f(ckVar.a());
    }

    private void f(final String str) {
        com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", "handleStreamControlMessage controlMessage: " + str + ", mRoom: " + this.e + ", mIsViewValid: " + this.f);
        if (!this.f || this.e == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            am.a aVar = (am.a) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, am.a.class), am.a.class, "com.byted.broadcast.lite");
            if (aVar != null && c(aVar.a)) {
                com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", "handleStreamControlMessage filterRequired: " + aVar.d + ", random: " + aVar.g);
                if (!aVar.d) {
                    a(str, aVar);
                    return;
                } else if (aVar.g > 0) {
                    ((com.bytedance.android.live.core.rxutils.autodispose.ac) ZeusTransformUtils.preCheckCast(Single.timer(aVar.g, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$AcLELwFfNhNP92m9bYc4Z7a2yos
                        public final void accept(Object obj) {
                            a.this.a(str, (Long) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$a2pDfGNf7HvxUn3ztxNFBzXgQV0
                        public final void accept(Object obj) {
                            com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", (Throwable) obj);
                        }
                    });
                    return;
                } else {
                    g(str);
                    return;
                }
            }
            com.bytedance.android.live.core.b.a.e("AbsInteractionFragment", "handleStreamControlMessage no need handle controlParams: " + aVar);
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("AbsInteractionFragment", "handleStreamControlMessage e: " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Long l) throws Exception {
        g(str);
    }

    private void g(String str) {
        com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", "requestStreamControl mRoom : " + this.e + ", controlParams: " + str + ", mIsViewValid: " + this.f);
        if (!this.f || this.e == null || TextUtils.isEmpty(str)) {
            return;
        }
        ((StreamControlApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(StreamControlApi.class), StreamControlApi.class, "com.byted.broadcast.lite")).requestStreamControl(this.e.getId(), this.e.getStreamId(), str).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$KtRk8HFYPd4Aj6heGRkOuy_ivQQ
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", "requestStreamControl result : " + dVar);
        if (dVar == null || dVar.data == 0) {
            return;
        }
        f(((com.bytedance.android.livesdk.chatroom.model.am) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.am.class, "com.byted.broadcast.lite")).a());
    }

    @Override // com.bytedance.android.livesdk.chatroom.bl.c.b
    public void a(BaseMessage baseMessage) {
        if (baseMessage == null) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, com.bytedance.android.livesdk.message.model.y.class)) {
            this.bf.a((com.bytedance.android.livesdk.message.model.y) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.y.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, com.bytedance.android.livesdk.message.model.ap.class)) {
            if (((CommonPopupModel) ZeusTransformUtils.preCheckCast(this.z.y().a(), CommonPopupModel.class, "com.byted.broadcast.lite")).getA()) {
                return;
            }
            if (this.bg == null) {
                FollowGuideWidget followGuideWidget = new FollowGuideWidget(B());
                this.bg = followGuideWidget;
                this.C.a(followGuideWidget);
            }
            this.bg.a(this.e, (com.bytedance.android.livesdk.message.model.ap) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.ap.class, "com.byted.broadcast.lite"), this.y);
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, bf.class)) {
            a((bf) ZeusTransformUtils.preCheckCast(baseMessage, bf.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, com.bytedance.android.livesdk.message.model.w.class)) {
            this.bj.a((com.bytedance.android.livesdk.message.model.w) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.w.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, com.bytedance.android.livesdk.message.model.f.class)) {
            VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = this.ax;
            if (vCDAuthorizationNotifyWidget != null) {
                vCDAuthorizationNotifyWidget.a(this.e, baseMessage);
                return;
            } else {
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
                return;
            }
        }
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
    }

    public boolean onBackPressed() {
        if (i(true)) {
            return true;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_media_introduction_showing", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            IMediaService iMediaService = (IMediaService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaService.class), IMediaService.class, "com.byted.broadcast.lite");
            if (iMediaService != null) {
                iMediaService.hideMediaIntroduction(this.P);
            }
            return true;
        }
        BottomGuideModel bottomGuideModel = (BottomGuideModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this).get(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite");
        if (Boolean.TRUE.equals(bottomGuideModel.a().getValue())) {
            bottomGuideModel.a().setValue(false);
            return true;
        }
        RoomContext roomContext = this.z;
        if (roomContext != null && ((CommonPopupModel) ZeusTransformUtils.preCheckCast(roomContext.y().a(), CommonPopupModel.class, "com.byted.broadcast.lite")).getA()) {
            com.bytedance.android.livesdk.ak.a.a().a(new CommonPopupAction());
            return true;
        }
        d(8);
        d("back_press_to_finish_live");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(boolean z) {
        com.bytedance.android.live.room.n nVar = (com.bytedance.android.live.room.n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().h().a(com.bytedance.android.live.room.n.class), com.bytedance.android.live.room.n.class, "com.byted.broadcast.lite");
        if (nVar == null || !nVar.b()) {
            return false;
        }
        if (!z) {
            return true;
        }
        nVar.a();
        return true;
    }

    public void a(com.bytedance.android.livesdk.event.i iVar) {
        int a2 = iVar.a();
        User user = (User) ZeusTransformUtils.preCheckCast(this.y.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        if (user != null) {
            user.setPayScores(user.getPayScores() + a2);
            user.setNeverRecharge(false);
        }
        this.y.a("data_first_charge_in_room", new FirstChargeCheck());
        this.y.a("data_user_in_room", user);
        a(user);
    }

    public void a(DialogExpandEvent dialogExpandEvent) {
        if (getView() == null || dialogExpandEvent == null) {
            return;
        }
        if (dialogExpandEvent.getA() < 0) {
            ValueAnimator ofInt = ValueAnimator.ofInt(0, dialogExpandEvent.getA());
            ofInt.setDuration(300L);
            ofInt.setInterpolator(new AccelerateInterpolator());
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (valueAnimator == null || !ZeusTransformUtils.instanceOf(valueAnimator.getAnimatedValue(), Integer.class)) {
                        return;
                    }
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                    if (a.this.t == null || !a.this.f) {
                        return;
                    }
                    a.this.t.setTranslationY(intValue);
                }
            });
            ofInt.start();
            com.bytedance.android.livesdk.ak.a.a().a(new HideTopIndicatorEvent(false));
            return;
        }
        ValueAnimator ofInt2 = ValueAnimator.ofInt(-dialogExpandEvent.getA(), 0);
        ofInt2.setDuration(300L);
        ofInt2.setInterpolator(new AccelerateInterpolator());
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator == null || !ZeusTransformUtils.instanceOf(valueAnimator.getAnimatedValue(), Integer.class)) {
                    return;
                }
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (a.this.t == null || !a.this.f) {
                    return;
                }
                if (Math.abs(intValue) < 10) {
                    a.this.t.setTranslationY(0.0f);
                } else {
                    a.this.t.setTranslationY(intValue);
                }
            }
        });
        ofInt2.start();
        com.bytedance.android.livesdk.ak.a.a().a(new HideTopIndicatorEvent(true));
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.aa aaVar) {
        int i;
        if (getView() == null) {
            return;
        }
        View view = this.t;
        RelativeLayout.LayoutParams layoutParams = view != null ? (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite") : null;
        int a2 = this.ae.a();
        int i2 = 0;
        if (aaVar.b) {
            if (layoutParams != null && B()) {
                int i3 = this.ah;
                if (i3 == 0) {
                    i3 = layoutParams.height;
                }
                this.ah = i3;
                if (layoutParams.height > a2 || layoutParams.height == -1) {
                    this.ah = layoutParams.height;
                    layoutParams.height = a2;
                    Boolean bool = false;
                    LiveRecyclableWidget liveRecyclableWidget = this.D;
                    if (liveRecyclableWidget != null) {
                        bool = liveRecyclableWidget.r_();
                    }
                    this.t.setLayoutParams(layoutParams);
                    if (bool.booleanValue()) {
                        this.D.s_();
                    }
                }
            }
            this.as.setVisibility(0);
            final View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$Bx7e6wHqMTz-xByJIYc0ZS6TNfE
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean a3;
                    a3 = a.this.a(view2, motionEvent);
                    return a3;
                }
            };
            this.as.setOnTouchListener(onTouchListener);
            C().a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$5MVUmvBgG93SUjrcwMKR4qkL3B0
                public final void accept(Object obj) {
                    a.a(onTouchListener, (LandscapeSpiltManager) obj);
                }
            });
            if (ak()) {
                if (B()) {
                    i2 = (-aaVar.a) - com.bytedance.android.live.core.utils.an.a(4.0f);
                    if (LiveRoomFollowMoveDownUtils.a.c()) {
                        i2 += com.bytedance.android.live.core.utils.an.a(48.0f);
                    }
                } else {
                    int i4 = -(aaVar.a + com.bytedance.android.live.core.utils.an.a(48.0f));
                    if (!m()) {
                        i2 = i4;
                    }
                }
                g(i2);
            } else {
                this.n.setTranslationY(B() ? -aaVar.a : -(aaVar.a + com.bytedance.android.live.core.utils.an.a(48.0f)));
            }
            this.w.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$S_mEklLGve2h3tUBp0yLo87IQ48
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.az();
                }
            });
        } else {
            if (layoutParams != null && B() && (i = this.ah) != 0) {
                layoutParams.height = i;
                this.t.setLayoutParams(layoutParams);
                this.ah = 0;
            }
            this.as.setVisibility(8);
            C().a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$tN3ncwfsP50Mt22uOKni5LvB1m8
                public final void accept(Object obj) {
                    a.a((LandscapeSpiltManager) obj);
                }
            });
            if (ak()) {
                g(0);
            } else {
                this.n.setTranslationY(0.0f);
            }
            this.w.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$jkgChLhZ_T_v75d5y2jeGQk_Vs4
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.ay();
                }
            });
        }
        a(aaVar.b ? "input_event" : "input_close", "translateY:" + String.valueOf(aaVar.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return false;
        }
        ICommentWidget iCommentWidget = this.F;
        if (iCommentWidget != null) {
            iCommentWidget.b();
        }
        if (ZeusTransformUtils.instanceOf(this.aT, AnchorStickerWrapperWidget.class)) {
            ((AnchorStickerWrapperWidget) ZeusTransformUtils.preCheckCast(this.aT, AnchorStickerWrapperWidget.class, "com.byted.broadcast.lite")).a();
        }
        this.as.setVisibility(8);
        C().a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$NIvP5vo7DvS0uUozZaXaGOL5H_M
            public final void accept(Object obj) {
                a.b((LandscapeSpiltManager) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(LandscapeSpiltManager landscapeSpiltManager) {
        landscapeSpiltManager.getF().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(View.OnTouchListener onTouchListener, LandscapeSpiltManager landscapeSpiltManager) {
        View.OnTouchListener onTouchListener2 = (View.OnTouchListener) ZeusTransformUtils.wrapperContextForParams(onTouchListener, View.OnTouchListener.class, "com.byted.broadcast.lite");
        landscapeSpiltManager.getF().setVisibility(0);
        landscapeSpiltManager.getF().setOnTouchListener(onTouchListener2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void az() {
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null) {
            aVar.a("data_keyboard_status", true);
            if (ak()) {
                this.y.a("data_keyboard_status_douyin", true);
            }
        }
        this.z.d().a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LandscapeSpiltManager landscapeSpiltManager) {
        landscapeSpiltManager.getF().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ay() {
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null) {
            aVar.a("data_keyboard_status", false);
            if (ak()) {
                this.y.a("data_keyboard_status_douyin", false);
            }
        }
        this.z.d().a(false);
    }

    private void g(int i) {
        LiveRecyclableWidget liveRecyclableWidget = this.D;
        if (liveRecyclableWidget != null && liveRecyclableWidget.containerView != null) {
            this.D.containerView.setTranslationY(i);
        }
        EnterAnimWidget enterAnimWidget = this.aS;
        if (enterAnimWidget != null && enterAnimWidget.containerView != null) {
            this.aS.containerView.setTranslationY(i);
        }
        RoomPushWidget roomPushWidget = this.bb;
        if (roomPushWidget != null && roomPushWidget.containerView != null) {
            this.bb.containerView.setTranslationY(i);
        }
        View view = this.P;
        if (view != null) {
            view.setTranslationY(i);
        }
    }

    private void a(bf bfVar) {
        Room room = this.e;
        if ((room != null && room.isMediaRoom()) || com.bytedance.android.livesdk.slideuptip.b.a() || ((CommonPopupModel) ZeusTransformUtils.preCheckCast(this.z.y().a(), CommonPopupModel.class, "com.byted.broadcast.lite")).getA()) {
            return;
        }
        Room room2 = this.e;
        if (room2 != null && room2.getRoomAuthStatus() != null && !this.e.getRoomAuthStatus().enableGift) {
            com.bytedance.android.live.core.b.a.e("AbsInteractionFragment", "handleGuideMessage roomAuthStatus enableGift is true");
            return;
        }
        if (bfVar.a() != 1 && bfVar.a() != 3) {
            if (bfVar.a() == 2) {
                this.w.post(this.ca);
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
                return;
            }
            return;
        }
        com.bytedance.android.live.gift.b.a aVar = this.bN;
        if (aVar == null || aVar.a(bfVar)) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
    }

    private void b(dp dpVar) {
        GameAbsInteractionDelegate gameAbsInteractionDelegate;
        if (!this.f || dpVar == null) {
            return;
        }
        int a2 = dpVar.a();
        if (a2 == 2) {
            a(dpVar);
            return;
        }
        if (a2 == 3) {
            if (!this.K) {
                if (this.e.isLiveTypeAudio()) {
                    UIUtils.setViewVisibility(this.o, 8);
                } else {
                    UIUtils.setViewVisibility(this.p, 8);
                }
                a(false, "live illegal deblock from RemindMessage.");
            }
            this.L.setVisibility(8);
            this.L.cancelAnimation();
            this.e.setMosaicStatus(0);
            e.a aVar = this.ai;
            if (aVar != null) {
                aVar.a(dpVar);
                return;
            }
            return;
        }
        if (a2 != 4) {
            if (a2 != 5) {
                return;
            }
            au().a(dpVar, this.x);
        } else {
            if (dpVar.j == null) {
                return;
            }
            if (this.R && (gameAbsInteractionDelegate = this.Q) != null && gameAbsInteractionDelegate.a(this.ai, dpVar)) {
                return;
            }
            new al.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_notice_layout, "layout", "ttlive_dialog_room_center_notice_layout")).a(com.bytedance.android.live.core.utils.an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_notice, "drawable", "ttlive_ic_notice")), (View.OnClickListener) null).a(com.bytedance.android.livesdk.chatroom.textmessage.e.a(dpVar.i, "").toString()).b(com.bytedance.android.livesdk.chatroom.textmessage.e.a(dpVar.j, "").toString()).a(false).b(false).a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.xggame_game_race_event_subscribe_success_confirm, "string", "xggame_game_race_event_subscribe_success_confirm")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$0zLUqGUowArjfF51aEBhTVLEyME
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    a.b(dialogInterface, i);
                }
            }).a().show();
            com.bytedance.android.livesdk.log.h.a().a("livesdk_feedback_alert_show", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    public void a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "anchor_pause_tips_status");
        hashMap.put("view_status", z ? "show" : "hide");
        hashMap.put("reason", str);
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", hashMap);
    }

    private void j(boolean z) {
        int i;
        String str;
        TTLiveSDKContext.getHostService().g().a(z ? 1 : 0);
        User user = this.aA;
        if (user == null) {
            al();
            return;
        }
        if (user.getUserAttr() == null) {
            this.aA.setUserAttr(new com.bytedance.android.live.base.model.user.k());
        }
        this.aA.getUserAttr().b(z);
        com.bytedance.ies.sdk.widgets.a aVar = this.y;
        if (aVar != null) {
            aVar.a("data_user_in_room", this.aA);
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.aA.getUserAttr());
        if (z) {
            i = R.string.ttlive_room_manage_admin_set;
            str = "ttlive_room_manage_admin_set";
        } else {
            i = R.string.ttlive_room_manage_admin_cancel;
            str = "ttlive_room_manage_admin_cancel";
        }
        au.a(ZeusTransformUtils.mapRes(i, "string", str));
    }

    private void k(boolean z) {
        int i;
        String str;
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (a2.getUserAttr() != null) {
            a2.getUserAttr().a(z);
        }
        User user = this.aA;
        if (user == null) {
            al();
            return;
        }
        if (user.getUserAttr() == null) {
            this.aA.setUserAttr(new com.bytedance.android.live.base.model.user.k());
        }
        this.aA.getUserAttr().a(z);
        if (z) {
            i = R.string.ttlive_live_room_manage_ban_talk;
            str = "ttlive_live_room_manage_ban_talk";
        } else {
            i = R.string.ttlive_live_room_manage_ban_talk_cancel;
            str = "ttlive_live_room_manage_ban_talk_cancel";
        }
        au.a(ZeusTransformUtils.mapRes(i, "string", str));
    }

    private void al() {
        if (TextUtils.isEmpty(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            TTLiveSDKContext.getHostService().g().k().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(this.cc);
        } else {
            am();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void am() {
        TTLiveSDKContext.getHostService().g().a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(), this.e.getId(), this.e.getOwnerUserId(), this.e.getOwnerUnionId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$SiFQTTZT9ONB1OgbcGaLZQnsqEM
            public final Object apply(Object obj) {
                User a2;
                a2 = a.a((com.bytedance.android.live.network.response.b) obj);
                return a2;
            }
        }).subscribe(this.bL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    public void a(UserProfileEvent userProfileEvent) {
        boolean booleanValue;
        String str;
        int i;
        if (this.f) {
            v vVar = this.aM;
            if (vVar == null || !vVar.isShowing()) {
                DialogFragment dialogFragment = this.aN;
                if ((dialogFragment == null || dialogFragment.getDialog() == null || !this.aN.getDialog().isShowing()) && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                    if (com.bytedance.android.live.liveinteract.api.l.b(intValue, 2)) {
                        booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_intimate_chat_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    } else if (com.bytedance.android.live.liveinteract.api.l.b(intValue, 8)) {
                        booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_audio_chat_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    } else {
                        booleanValue = com.bytedance.android.live.liveinteract.api.l.b(intValue, 32) ? ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_big_party_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
                    }
                    if (userProfileEvent != null && !Lists.isEmpty(this.bH) && booleanValue) {
                        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.bH.iterator();
                        while (it.hasNext()) {
                            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                            if (dVar != null && dVar.a() != null && ((userProfileEvent.user != null && TextUtils.equals(userProfileEvent.user.getId(), dVar.a().getId())) || TextUtils.equals(userProfileEvent.userId, dVar.a().getId()))) {
                                userProfileEvent.showSendGift = true;
                                break;
                            }
                        }
                    } else if (userProfileEvent != null && !booleanValue) {
                        userProfileEvent.showSendGift = false;
                    }
                    if (userProfileEvent.isFallbackFromLynx()) {
                        v a2 = v.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), B(), this.e, this.aA, userProfileEvent);
                        this.aM = a2;
                        a2.a(userProfileEvent.interactLogLabel);
                        this.aM.b(this.d);
                        this.aM.a(this.y);
                        this.aM.show(getFragmentManager(), v.a);
                        return;
                    }
                    if (userProfileEvent.user != null) {
                        str = userProfileEvent.user.getId();
                    } else {
                        str = userProfileEvent.userId;
                    }
                    User user = this.aA;
                    boolean z = (user == null || user.getUserAttr() == null || !this.aA.getUserAttr().b()) ? false : true;
                    boolean equals = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() ? TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), str) : false;
                    Room room = this.e;
                    if (!a(z, equals, room != null && TextUtils.equals(room.getOwnerUserId(), str)) || TextUtils.equals(userProfileEvent.getClickUserPosition(), UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR) || TextUtils.equals(userProfileEvent.getClickUserPosition(), UserProfileEvent.POSITION_PK_RIGHT_ANCHOR) || userProfileEvent.showProfileInfoCard()) {
                        i = 0;
                    } else {
                        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && (TextUtils.equals(userProfileEvent.mSource, UserProfileEvent.SOURCE_COMMENT) || TextUtils.equals(userProfileEvent.mSource, UserProfileEvent.SOURCE_BARRAGE))) {
                            com.bytedance.android.livesdk.chatroom.widget.j.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), B(), this.e, userProfileEvent);
                        } else {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_ban_user_card_tip, "string", "ttlive_anchor_ban_user_card_tip"));
                        }
                        i = 1;
                    }
                    if (com.bytedance.android.livesdk.al.h.k().j().isRecording() && com.bytedance.android.livesdk.al.h.k().j().isClearScreen()) {
                        i = 1;
                    }
                    if (Room.isValid(this.e)) {
                        User user2 = (User) ZeusTransformUtils.preCheckCast(this.y.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
                        String id = this.e.getOwner().getId();
                        boolean z2 = (user2 == null || TextUtils.isEmpty(user2.getId()) || !TextUtils.equals(user2.getId(), id)) ? false : true;
                        boolean z3 = !TextUtils.isEmpty(str) && TextUtils.equals(str, id);
                        String str2 = z2 ? z3 ? "anchor_c_anchor" : "anchor_c_audience" : z3 ? "audience_c_anchor" : "audience_c_audience";
                        HashMap hashMap = new HashMap();
                        hashMap.put("click_type", str2);
                        hashMap.put("request_page", str2);
                        hashMap.put("to_user_id", String.valueOf(str));
                        hashMap.put("profile_hide", String.valueOf(i));
                        hashMap.put("send_gift", String.valueOf(userProfileEvent.showSendGift ? 1 : 0));
                        hashMap.put("to_user_type", z3 ? "anchor" : "guest");
                        com.bytedance.ies.sdk.widgets.a aVar = this.y;
                        if (aVar != null) {
                            hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
                        }
                        if (!TextUtils.isEmpty(userProfileEvent.mEventModule)) {
                            hashMap.put("event_module", userProfileEvent.mEventModule);
                        }
                        if (userProfileEvent.order != -1) {
                            hashMap.put("order", String.valueOf(userProfileEvent.order));
                        }
                        hashMap.put("from_room_id", l.-CC.a("from_room_id", com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class)));
                        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_click_user", hashMap, new Object[]{com.bytedance.android.livesdk.log.model.LiveShareLog.class, Room.class, new com.bytedance.android.livesdk.log.model.s().a("live_detail").b("live_interact"), new com.bytedance.android.livesdk.u.c.c().a(userProfileEvent.mClickUserPosition), new com.bytedance.android.livesdk.log.model.v(), com.bytedance.android.livesdk.log.model.j.a()});
                        JSONObject jSONObject = new JSONObject();
                        try {
                            LiveLynxProfileScheme liveLynxProfileScheme = (LiveLynxProfileScheme) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PROFILE_DIALOG_LYNX_SCHEME.getValue(), LiveLynxProfileScheme.class, "com.byted.broadcast.lite");
                            jSONObject.put("type", (liveLynxProfileScheme == null || !liveLynxProfileScheme.getA()) ? "native" : "lynx");
                            jSONObject.put("path", liveLynxProfileScheme.getA() ? Uri.parse(Uri.parse(liveLynxProfileScheme.getB()).getQueryParameter(IHostAction.BUNDLE_URL)).getPath() : "");
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        com.bytedance.android.live.core.monitor.f.a("ttlive_monitor_click_user", 0, jSONObject);
                        if (i != 0) {
                            return;
                        }
                        com.bytedance.android.live.core.monitor.f.a("ttlive_monitor_click_user_pre_show", 0, jSONObject);
                        DialogFragment showLynxProfileDialog = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).showLynxProfileDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, this.d, userProfileEvent, B() ? 1 : 0, z2, Collections.emptyMap());
                        if (showLynxProfileDialog != null) {
                            this.aN = showLynxProfileDialog;
                            showLynxProfileDialog.show(getFragmentManager(), "LiveProfileLynx");
                            return;
                        }
                        v a3 = v.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), B(), this.e, this.aA, userProfileEvent);
                        this.aM = a3;
                        a3.a(userProfileEvent.interactLogLabel);
                        this.aM.b(this.d);
                        this.aM.a(this.y);
                        this.aM.show(getFragmentManager(), v.a);
                    }
                }
            }
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.ab abVar) {
        this.y.a("data_login_event", abVar);
    }

    public void a(com.bytedance.android.livesdk.TobGoldBoxHelper.d dVar) {
        b(dVar.a(), false);
    }

    private void b(UserProfileEvent userProfileEvent) {
        if (userProfileEvent == null) {
            return;
        }
        userProfileEvent.interactLogLabel = (String) ZeusTransformUtils.preCheckCast(this.y.e("Log_interact_lable"), String.class, "com.byted.broadcast.lite");
        a(userProfileEvent);
    }

    public void a(com.bytedance.android.livesdk.TobGoldBoxHelper.k kVar) {
        if (this.aD != null) {
            if (kVar.getType() == 2 || SystemClock.elapsedRealtime() - this.aD.b() <= ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.C.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000) {
                this.aB = kVar.a();
            }
        }
    }

    public void a(com.bytedance.android.livesdk.kickout.a.b bVar) {
        com.bytedance.android.livesdk.rank.f fVar;
        if (!bVar.a() || TextUtils.isEmpty(bVar.b()) || (fVar = this.aX) == null) {
            return;
        }
        fVar.a(bVar.b());
    }

    public void a(NetworkChangeEvent networkChangeEvent) {
        if (this.f) {
            return;
        }
        boolean z = 1 == networkChangeEvent.networkType;
        boolean z2 = networkChangeEvent.networkType == 0;
        if (z) {
            M();
        } else if (z2) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
        }
    }

    public void d(int i) {
        a(new com.bytedance.android.livesdk.chatroom.event.y(i));
    }

    private void a(com.bytedance.android.livesdk.chatroom.event.y yVar) {
        com.bytedance.android.livesdk.ak.a.a().a(yVar);
    }

    public void handleMsg(Message message) {
        if (this.f) {
            if (ZeusTransformUtils.instanceOf(message.obj, com.bytedance.android.live.base.c.b.class)) {
                a((Throwable) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
                Logger.d("AbsInteractionFragment", "unknown exception " + ((Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite")).toString());
                return;
            }
            if (message.what == 100) {
                a((Sticker) ZeusTransformUtils.preCheckCast(message.obj, Sticker.class, "com.byted.broadcast.lite"));
                this.y.a("data_has_sticker_effective", true);
            } else if (message.what == 200) {
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.TobGoldBoxHelper.k(true, 2));
            }
        }
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.b bVar) {
        UIUtils.setViewVisibility(this.q, bVar.a() > 0 ? 0 : 8);
        y();
    }

    public void a(com.bytedance.android.live.textmessage.b.a aVar) {
        dr drVar;
        RoomPushWidget roomPushWidget;
        if (!this.f || (drVar = aVar.a) == null || (roomPushWidget = this.bb) == null) {
            return;
        }
        roomPushWidget.a(drVar.i(), drVar.h());
    }

    public void a(HorizontalPlayEvent horizontalPlayEvent) {
        if (!this.f || B()) {
            return;
        }
        if (horizontalPlayEvent.what == 3) {
            this.y.a("cmd_clear_gift_message", new com.bytedance.android.livesdk.chatroom.model.j());
        } else if (horizontalPlayEvent.what == 4) {
            this.y.a("cmd_resume_gift_message", new com.bytedance.android.livesdk.chatroom.model.j());
        }
    }

    public void c(boolean z) {
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) == null) {
            return;
        }
        if (z) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStart("ktv", (Map) null);
        } else {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("ktv");
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.u uVar) {
        if (this.f) {
            if (uVar.a == 0) {
                if (this.e.isLiveTypeAudio()) {
                    getView().findViewById(ZeusTransformUtils.mapRes(R.id.radio_view_container, "id", "radio_view_container")).setVisibility(8);
                }
            } else if (uVar.a == 1) {
                if (!(ZeusTransformUtils.instanceOf(uVar.b, Boolean.class) && ((Boolean) ZeusTransformUtils.preCheckCast(uVar.b, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) && this.e.isLiveTypeAudio()) {
                    getView().findViewById(ZeusTransformUtils.mapRes(R.id.radio_view_container, "id", "radio_view_container")).setVisibility(0);
                }
            }
        }
    }

    public void a(bc bcVar) {
        if (!this.f) {
        }
    }

    public void b(com.bytedance.android.livesdk.chatroom.event.af afVar) {
        if (this.f) {
            g.a w = w();
            if (afVar.c == 1) {
                N();
                w.a(an(), afVar.d, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? 124.0f : 84.0f));
                a(afVar);
            } else if (afVar.c == 2) {
                O();
                w.a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a));
                p();
            }
        }
    }

    public void e(int i) {
        HSImageView hSImageView = this.u;
        if (hSImageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(hSImageView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.topMargin = i;
            int b2 = com.bytedance.android.live.core.utils.an.b();
            if (com.bytedance.android.live.core.utils.b.b.b() && com.bytedance.android.live.core.utils.b.b.a() == 0) {
                b2 = 0;
            }
            layoutParams.width = b2;
            layoutParams.gravity |= 1;
            this.u.setLayoutParams(layoutParams);
        }
    }

    private void a(LiveGuessDrawEvent liveGuessDrawEvent) {
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        int b2 = liveGuessDrawEvent.getB();
        g.a w = w();
        if (b2 == 0) {
            this.y.a("data_height_before_game_started_dp", Integer.valueOf(this.t.getLayoutParams().height));
            int i = this.bA;
            if (i <= 0) {
                i = getView().getHeight();
            }
            w.a(i, liveGuessDrawEvent.getC(), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? 84.0f : 4.0f));
        } else {
            w.a(this.ae.a());
        }
        a(w);
    }

    private void b(com.bytedance.android.livesdk.chatroom.event.u uVar) {
        int intValue;
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        g.a w = w();
        if (uVar.a == 0) {
            if (ZeusTransformUtils.instanceOf(uVar.b, Integer.class)) {
                int an = an();
                int i = 0;
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                    intValue = ((Integer) ZeusTransformUtils.preCheckCast(uVar.b, Integer.class, "com.byted.broadcast.lite")).intValue() + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 26.0f));
                } else {
                    intValue = ((Integer) ZeusTransformUtils.preCheckCast(uVar.b, Integer.class, "com.byted.broadcast.lite")).intValue();
                    if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        i = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 60.0f);
                    }
                }
                int i2 = ((an - intValue) - i) - a2.bottomMargin;
                String str = "iaHeight:" + an + " height:" + i2 + " topMargin:" + intValue + " bottomMargin:" + a2.bottomMargin;
                if (i2 < ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f))) {
                    i2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f);
                    str = str + " fallback_height: " + i2;
                }
                w.a(i2);
                a("pk_on", str);
            }
        } else if (uVar.a == 1) {
            int a3 = this.ae.a();
            w.a(a3);
            a("pk_off", "height:" + a3);
        }
        a(a2);
        this.ae.a(w, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w, this.t, a2);
        a(a2.height, a2.bottomMargin);
        EnterAnimWidget enterAnimWidget = this.aS;
        if (enterAnimWidget != null) {
            enterAnimWidget.a(uVar);
        }
        h(a2.height + a2.bottomMargin);
    }

    private int an() {
        int i = this.bA;
        if (i <= 0) {
            i = getView().getHeight();
        }
        if (i > 0) {
            return i;
        }
        int screenHeight = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.b.a.d("AbsInteractionFragment.adjustTextMessage", "failed to obtain iaHeight");
        return screenHeight;
    }

    private void a(com.bytedance.android.livesdk.chatroom.event.k kVar) {
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        if (kVar.c == 0) {
            this.bG = a2.height;
            a2.height = ((com.bytedance.android.live.core.utils.an.a() - kVar.d) - com.bytedance.android.live.core.utils.an.a(46.0f)) - a2.bottomMargin;
        } else if (kVar.c == 1) {
            a2.height = this.bG;
        }
        this.ae.a(w(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w(), this.t, a2);
    }

    private void b(bc bcVar) {
        View view;
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (view = this.t) == null) {
            return;
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(view);
        if (bcVar.c == 0) {
            this.bF = a2.rightMargin;
            a2.rightMargin = com.bytedance.android.live.core.utils.an.a(((com.bytedance.android.live.core.utils.an.e(com.bytedance.android.live.core.utils.an.a()) - 200.0f) / 6.0f) + 10.0f);
        } else if (bcVar.c == 1) {
            a2.rightMargin = this.bF;
        }
        this.ae.a(w(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w(), this.t, a2);
    }

    private void c(com.bytedance.android.livesdk.chatroom.event.af afVar) {
        int i;
        float dip2Px;
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        g.a w = w();
        if (afVar.c == 1) {
            int i2 = 0;
            int an = an();
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                i = afVar.d + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 46.0f));
            } else {
                i = afVar.d;
                if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 130.0f);
                } else {
                    dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 84.0f);
                }
                i2 = (int) dip2Px;
            }
            int i3 = ((an - i) - i2) - a2.bottomMargin;
            String str = "iaHeight:" + an + " height:" + i3 + " topMargin:" + i + " bottomMargin:" + a2.bottomMargin;
            if (i3 < ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f))) {
                i3 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f);
                str = str + " fallback_height: " + i3;
            }
            w.a(i3);
            a("pk_on", str);
        } else if (afVar.c == 2) {
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a);
            w.a(dip2Px2);
            a("pk_off", "height:" + dip2Px2);
        }
        a(a2);
        this.ae.a(w, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w, this.t, a2);
        a(a2.height, a2.bottomMargin);
    }

    public void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "on_adjust_text_message_widget");
        if (str != null) {
            hashMap.put("adjust_reason", str);
        }
        if (str2 != null) {
            hashMap.put("adjust_param", str2);
        }
        com.bytedance.android.livesdk.log.j.b().a("ttlive_room", hashMap);
    }

    private void b(int i, int i2) {
        ViewGroup viewGroup;
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), ViewGroup.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.width = i;
        layoutParams.height = i2;
        a(layoutParams);
        viewGroup.setLayoutParams(layoutParams);
        a(layoutParams.height, layoutParams.bottomMargin);
        h(layoutParams.height + layoutParams.bottomMargin);
        a("audio_live_mode", "width:" + i + " height:" + i2);
    }

    private void a(int i, int i2, String str) {
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams a2 = this.ae.a(this.t);
        a(i2, a2, str);
        a(a2);
        g.a w = w();
        if (i != -1) {
            w.a(i);
        }
        this.ae.a(w, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2);
        this.ae.a(w, this.t, a2);
        a(a2.height, a2.bottomMargin);
        h(a2.height + a2.bottomMargin);
        a(str, "height:" + i + ", rightMargin:" + i2);
    }

    public void a(int i, int i2) {
        if (i != -1 || (i = this.t.getHeight()) >= 0) {
            bj bjVar = new bj();
            int i3 = i + i2;
            bjVar.a(((int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_view_padding_bottom, "dimen", "ttlive_gift_anim_view_padding_bottom"))) + i3);
            this.y.a("cmd_normal_gift_layout_bottom_margin_update", bjVar);
            b(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.q.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
        if (z) {
            layoutParams2.addRule(12);
            layoutParams2.bottomMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_bottom, "dimen", "ttlive_top_left_banner_padding_bottom"));
            if (LiveRoomFollowMoveDownUtils.a.b()) {
                layoutParams2.bottomMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_bottom_follow_move_down_style_v2, "dimen", "ttlive_top_left_banner_padding_bottom_follow_move_down_style_v2"));
            }
            layoutParams2.addRule(11);
            layoutParams2.rightMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_right, "dimen", "ttlive_top_left_banner_padding_right"));
        } else {
            layoutParams2.addRule(10);
            layoutParams2.topMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_top, "dimen", "ttlive_top_left_banner_padding_top"));
            layoutParams2.addRule(11);
            layoutParams2.rightMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_banner_padding_left, "dimen", "ttlive_top_left_banner_padding_left"));
        }
        this.q.setLayoutParams(layoutParams2);
    }

    private void ao() {
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.q.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.width = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_large_banner_width, "dimen", "ttlive_top_left_large_banner_width"));
        layoutParams.height = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_large_banner_height, "dimen", "ttlive_top_left_large_banner_height"));
        this.q.setLayoutParams(layoutParams);
    }

    private void a(RelativeLayout.LayoutParams layoutParams) {
        if (this.bO && this.af && B()) {
            layoutParams.width = -1;
            layoutParams.rightMargin = com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_view_dynamic_padding_right, "dimen", "ttlive_text_message_view_dynamic_padding_right"));
        }
    }

    private void h(int i) {
        this.y.a("cmd_update_sticker_position", new aw(i));
    }

    public void N() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.b == EnumC0069a.PK) {
            return;
        }
        this.c = this.b;
        this.b = EnumC0069a.PK;
    }

    public void O() {
        if (this.b == EnumC0069a.NORMAL) {
            return;
        }
        this.b = this.c;
    }

    @Override // com.bytedance.android.live.room.e
    public boolean a(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Iterator<com.bytedance.android.livesdk.l.a> it = this.aC.iterator();
        while (it.hasNext()) {
            if (((com.bytedance.android.livesdk.l.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.l.a.class, "com.byted.broadcast.lite")).intercept(runnable2, z)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsInteractionFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (motionEvent == null || motionEvent2 == null) {
                return false;
            }
            Logger.d("AbsInteractionFragment", String.format("onScroll, Event1={%f, %f}, Event2={%f, %f}, distanceX=%f, distanceY=%f", Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Float.valueOf(motionEvent2.getX()), Float.valueOf(motionEvent2.getY()), Float.valueOf(f), Float.valueOf(f2)));
            a.this.a(f);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return a.this.a(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            a.this.aq();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            a.this.c(motionEvent);
            if (a.this.e.getRoomAuthStatus().enableDigg && !a.this.k) {
                return a.this.a(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            if (a.this.e == null) {
                return;
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(26, a.this.e));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (a.this.k) {
                return false;
            }
            return a.this.a(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return a.this.b(motionEvent);
        }
    }

    public boolean a(MotionEvent motionEvent) {
        return ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).onDiggTap(motionEvent);
    }

    public void a(float f, float f2) {
        if (P() && B()) {
            boolean a2 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            boolean z = (a2 && f < 0.0f) || (!a2 && f > 0.0f);
            int width = this.n.getWidth();
            if (a2) {
                width = -width;
            }
            if (z) {
                this.n.animate().x(width).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.9
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(true));
                    }
                }).start();
                if (!this.k) {
                    this.k = true;
                    HashMap hashMap = new HashMap();
                    hashMap.put("clear_type", "draw");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_screen_clear", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
                }
                a(true);
                c(8);
                f(0);
                return;
            }
            this.n.animate().x(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(false));
                }
            }).start();
            if (this.k) {
                this.k = false;
                HashMap hashMap2 = new HashMap();
                hashMap2.put("clear_type", "draw");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_screen_clear_cancel", hashMap2, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
            }
            a(false);
            c(0);
            f(8);
            if (com.bytedance.android.livesdk.chatroom.utils.k.a(getArguments(), R())) {
                if ((!TextUtils.equals(com.bytedance.android.livesdk.chatroom.e.a().getReqFrom(), "homepage_follow") || TTLiveSDKContext.getHostService().g().d()) && this.n.getTranslationX() == 0.0f && Math.abs(f) > 200.0f && Math.abs(f2) > 100.0f) {
                    Bundle bundle = new Bundle();
                    bundle.putString("pull_type", "draw");
                    com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("draw"));
                    com.bytedance.android.livesdk.drawer.b.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), true, bundle, this.y);
                    DrawerGuideUtils.a.l();
                }
            }
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.an anVar) {
        if (!this.f || ((com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService.class), com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService.class, "com.byted.broadcast.lite")).isPlayingGame(com.bytedance.android.live.broadcast.api.model.j.j)) {
            return;
        }
        b(anVar.a, true);
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.y yVar) {
        if (yVar == null) {
            return;
        }
        if (this.bg == null) {
            FollowGuideWidget followGuideWidget = new FollowGuideWidget(B());
            this.bg = followGuideWidget;
            this.C.a(followGuideWidget);
        }
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.b(R(), (BaseMessage) yVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final DislikeMenuEvent dislikeMenuEvent) {
        if (dislikeMenuEvent == null || dislikeMenuEvent.getRoom() == null) {
            return;
        }
        int type = dislikeMenuEvent.getType();
        if (type != 0 && type != 1) {
            if (type != 3) {
                return;
            }
            a(dislikeMenuEvent.getRoom(), dislikeMenuEvent.getB());
        } else {
            final boolean z = dislikeMenuEvent.getType() == 0;
            if (!TTLiveSDKContext.getHostService().g().d()) {
                this.v.add(TTLiveSDKContext.getHostService().g().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setFromType(0).setSource("follow").build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$yQLp2UjEv2_-3olpHRJvS6MTOzc
                    public final void accept(Object obj) {
                        a.this.a(dislikeMenuEvent, z, (com.bytedance.android.live.base.model.user.h) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$PNglVPBmMugU0lurIXKphiVf_Kg
                    public final void accept(Object obj) {
                        a.b((Throwable) obj);
                    }
                }));
            } else {
                a(dislikeMenuEvent, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DislikeMenuEvent dislikeMenuEvent, boolean z, com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        a(dislikeMenuEvent, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    private void a(Room room, com.bytedance.android.live.base.model.user.e eVar) {
        if (room == null || eVar == null) {
            return;
        }
        ShareParams.Builder buildUponRoom = ShareParams.buildUponRoom(room);
        String ap = ap();
        if (!TextUtils.isEmpty(ap)) {
            buildUponRoom.setRoomMemberCountStr(ap);
        }
        buildUponRoom.setUserId(eVar.c());
        if (buildUponRoom.getRequestId() == null && com.bytedance.android.livesdk.log.h.a().a(Room.class) != null && com.bytedance.android.livesdk.log.h.a().a(Room.class).a() != null && com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id") != null && ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id"), String.class)) {
            buildUponRoom.setRequestId((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id"), String.class, "com.byted.broadcast.lite"));
        }
        TTLiveSDKContext.getHostService().e().a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), eVar, buildUponRoom.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new com.bytedance.android.livesdk.user.g<Object>() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.12
            public void onSubscribe(Disposable disposable) {
                a.this.v.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }
        });
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_success, "string", "ttlive_send_success"));
    }

    private String ap() {
        String a2;
        if (!TextUtils.isEmpty(this.bz)) {
            a2 = this.bz;
        } else {
            int i = this.by;
            a2 = i != 0 ? com.bytedance.android.live.core.utils.j.a(i) : "";
        }
        return (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || TextUtils.isEmpty(a2)) ? a2 : ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_share_room_member_count, "string", "ttlive_share_room_member_count"), a2);
    }

    private void a(final DislikeMenuEvent dislikeMenuEvent, boolean z) {
        final Room room;
        if (dislikeMenuEvent == null || (room = dislikeMenuEvent.getRoom()) == null) {
            return;
        }
        IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
        if (z) {
            iInternalFollowTool.makeFollowByRoom((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$vbsObAfariRPsudGrktEF6kDGP4
                public final Object invoke(Object obj) {
                    com.bytedance.android.livesdk.user.b b2;
                    b2 = a.this.b(room, (Boolean) obj);
                    return b2;
                }
            }).subscribe(new com.bytedance.android.livesdk.user.g<FollowPair>(this, iInternalFollowTool, room) { // from class: com.bytedance.android.livesdk.chatroom.ui.a.13
                final /* synthetic */ IInternalFollowTool a;
                final /* synthetic */ Room b;
                final /* synthetic */ a c;

                public void onComplete() {
                }

                {
                    IInternalFollowTool iInternalFollowTool2 = (IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.a = iInternalFollowTool2;
                    this.b = room;
                }

                public /* synthetic */ void onNext(Object obj) {
                    a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
                }

                public void onSubscribe(Disposable disposable) {
                    Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                    super.onSubscribe(disposable2);
                    this.c.v.add(disposable2);
                }

                public void a(FollowPair followPair) {
                    this.a.showToastWithFollowStateSyncCheck((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b, followPair);
                    super.onNext(followPair);
                }
            });
            com.bytedance.android.livesdk.log.model.a(this.y, "follow", this.e.getOwnerUserId(), String.valueOf(this.e.getId()));
            if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.e.getId()))) {
                com.bytedance.android.livesdk.log.model.a(this.y, "draw_ad", "click", this.e.getOwnerUserId(), String.valueOf(this.e.getId()));
                return;
            }
            return;
        }
        iInternalFollowTool.makeUnFollowByRoom((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$AKYWGGixLxW16ZkaTUPLATe89P4
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.j a2;
                a2 = a.this.a(room, (Boolean) obj);
                return a2;
            }
        }).subscribe(new com.bytedance.android.livesdk.user.g<FollowPair>() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.14
            public /* synthetic */ void onNext(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                super.onSubscribe(disposable2);
                a.this.v.add(disposable2);
            }

            public void a(FollowPair followPair) {
                if ("homepage_follow".equals(dislikeMenuEvent.getEnterFrom())) {
                    com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(38, dislikeMenuEvent.getRoom()));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.b b(Room room, Boolean bool) {
        return ((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.o().a(room.getOwnerUserId()), b.a.class, "com.byted.broadcast.lite")).c(room.getRequestId()), e.b.class, "com.byted.broadcast.lite")).d("live_detail"), e.b.class, "com.byted.broadcast.lite")).e("live"), e.b.class, "com.byted.broadcast.lite")).a(room.getId()), e.b.class, "com.byted.broadcast.lite")).a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), e.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), e.b.class, "com.byted.broadcast.lite")).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.j a(Room room, Boolean bool) {
        return ((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(((k.b) ZeusTransformUtils.preCheckCast(f.-CC.q().a(room.getOwnerUserId()), k.b.class, "com.byted.broadcast.lite")).c("live"), k.b.class, "com.byted.broadcast.lite")).a((int) room.getOwner().getFollowInfo().getFollowStatus()), k.b.class, "com.byted.broadcast.lite")).a(room.getId()), k.b.class, "com.byted.broadcast.lite")).d("live_detail"), k.b.class, "com.byted.broadcast.lite")).e("unfollow"), k.b.class, "com.byted.broadcast.lite")).a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), k.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), k.b.class, "com.byted.broadcast.lite")).e();
    }

    private void b(boolean z, boolean z2) {
        if (B() || z2) {
            this.k = z;
            boolean a2 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int width = this.n.getWidth();
            if (a2) {
                width = -width;
            }
            this.n.setVisibility(8);
            if (z) {
                if (!z2 || B()) {
                    this.n.setX(width);
                }
                UIUtils.setViewVisibility(this.bs, 8);
                i(8);
                this.y.a("cmd_show_screen", false);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(true));
                return;
            }
            if (!z2 || B()) {
                this.n.setX(0.0f);
            }
            UIUtils.setViewVisibility(this.bs, 0);
            i(0);
            this.n.setVisibility(0);
            this.y.a("cmd_show_screen", true);
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(false));
        }
    }

    private void i(int i) {
        Room room;
        Room room2 = this.e;
        if (((room2 == null || room2.getRoomAuthStatus() == null || this.e.getRoomAuthStatus().isEnableChat()) && (B() || (room = this.e) == null || room.getRoomAuthStatus() == null || this.e.getRoomAuthStatus().isEnableLandscapeChat()) && (B() || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.livesdk.utils.b.b.a())) ? false : true) {
            UIUtils.setViewVisibility(this.bt, 8);
        } else {
            UIUtils.setViewVisibility(this.bt, i);
        }
    }

    @Override // com.bytedance.android.live.room.e
    public boolean e() {
        return this.k;
    }

    public boolean P() {
        return !com.bytedance.android.livesdk.al.h.k().j().isRecording();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq() {
        if (S()) {
            try {
                ((InputMethodManager) ZeusTransformUtils.preCheckCast(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")).hideSoftInputFromWindow(this.n.getWindowToken(), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void Q() {
        com.bytedance.android.livesdk.v.a aVar = this.az;
        if (aVar != null) {
            aVar.a(true);
            this.az.b();
        }
    }

    private void ar() {
        if (this.f) {
            new j.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), 0).b(ZeusTransformUtils.mapRes(R.string.ttlive_live_title, "string", "ttlive_live_title")).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_broadcaster_enter_failed, "string", "ttlive_live_broadcaster_enter_failed")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_holding_room, "string", "ttlive_live_holding_room"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$oiCOia8WQxrIPw20rY1UADKpryM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    a.a(dialogInterface, i);
                }
            }).a(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$AQ7IFEVlHdZjeeJK3x1iyioi8K0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    a.this.a(dialogInterface);
                }
            }).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        d("query_user_holding_living");
        d(8);
    }

    @Override // com.bytedance.android.live.room.e
    public void b() {
        if (!this.f || this.C == null) {
            return;
        }
        this.y.a("cmd_stop_special_gift", true);
    }

    public void c() {
        ICommentWidget iCommentWidget = this.F;
        if (iCommentWidget != null) {
            iCommentWidget.b();
        }
        LiveDialogFragment liveDialogFragment = this.aq;
        if (liveDialogFragment != null) {
            liveDialogFragment.dismissAllowingStateLoss();
        }
        com.bytedance.android.live.broadcast.api.c.e eVar = this.bq;
        if (eVar != null) {
            eVar.a();
        }
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).dismissAllWebDialogs();
        }
    }

    public void c(float f) {
        com.bytedance.android.live.broadcast.api.c.a aVar = this.be;
        if (aVar != null) {
            aVar.a(f);
        }
        if (com.bytedance.android.livesdk.chatroom.debug.a.a()) {
            this.bx.a(f);
        }
    }

    @Override // com.bytedance.android.live.room.e
    public void a(com.bytedance.android.live.room.i iVar) {
        this.aD = (com.bytedance.android.live.room.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.android.live.room.i.class, "com.byted.broadcast.lite");
    }

    public Room R() {
        return this.e;
    }

    public boolean S() {
        return this.f;
    }

    public LiveMode T() {
        return this.x;
    }

    public boolean U() {
        return this.x == LiveMode.AUDIO;
    }

    public com.bytedance.android.livesdk.chatroom.g.f V() {
        if (this.bW == null) {
            this.bW = new com.bytedance.android.livesdk.chatroom.g.f() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.15
                @Override // com.bytedance.android.livesdk.chatroom.g.f
                public void a(String str, boolean z) {
                    Iterator it = a.this.bV.iterator();
                    while (it.hasNext()) {
                        ((com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite")).a(str, z);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.g.f
                public void b(String str, boolean z) {
                    Iterator it = a.this.bV.iterator();
                    while (it.hasNext()) {
                        ((com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite")).b(str, z);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.g.f
                public void a(User user, boolean z) {
                    Iterator it = a.this.bV.iterator();
                    while (it.hasNext()) {
                        ((com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite")).a(user, z);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.g.f
                public void a(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
                    List<com.bytedance.android.live.liveinteract.plantform.model.d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                    Iterator it = a.this.bV.iterator();
                    while (it.hasNext()) {
                        ((com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite")).a(list2);
                    }
                }
            };
        }
        return this.bW;
    }

    public List<com.bytedance.android.livesdk.l.a> W() {
        return this.aC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsInteractionFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class c implements n.b {
        private View b;
        private Observer<com.bytedance.ies.sdk.widgets.d> c;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        private c() {
            this.c = new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.c.1
                public /* synthetic */ void onChanged(Object obj) {
                    a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
                }

                public void a(com.bytedance.ies.sdk.widgets.d dVar) {
                    if (c.this.b == null || dVar == null || !ZeusTransformUtils.instanceOf(dVar.b(), com.bytedance.android.livesdk.message.model.aq.class)) {
                        return;
                    }
                    a.this.a(c.this.b, (com.bytedance.android.livesdk.message.model.aq) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.message.model.aq.class, "com.byted.broadcast.lite"));
                }
            };
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            this.b = view;
            if (a.this.e == null || a.this.e.getOwner() == null || a.this.e.getOwner().getSecret() != 1) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(a.this.e.getId()));
            hashMap.put("anchor_id", a.this.e.getOwnerUserId());
            if (a.this.aA != null) {
                hashMap.put("user_id", a.this.aA.getId());
            }
            com.bytedance.android.live.core.monitor.f.a("ttlive_privateAccount_share_show", 0, hashMap);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            aVar.c("data_hs_fraternity_bubble", this.c);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            View view;
            if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class) && (view = this.b) != null) {
                UIUtils.setViewVisibility(view, ((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class, "com.byted.broadcast.lite")).a());
                return;
            }
            if (ZeusTransformUtils.instanceOf(aVar, NewMessageCommand.class)) {
                View view2 = this.b;
                View findViewById = view2 != null ? view2.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot")) : null;
                int a = ((NewMessageCommand) ZeusTransformUtils.preCheckCast(aVar, NewMessageCommand.class, "com.byted.broadcast.lite")).a();
                if (findViewById != null) {
                    findViewById.setVisibility(a);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.bytedance.android.live.core.utils.ak.a() && !com.bytedance.android.live.network.impl.utils.f.a().c()) {
                if (com.bytedance.android.live.core.utils.l.c(a.this.y) || com.bytedance.android.live.core.utils.l.d(a.this.y) || com.bytedance.android.live.core.utils.l.e(a.this.y)) {
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_share_click", new Object[]{Room.class});
                }
                String str = (String) ZeusTransformUtils.preCheckCast(a.this.y.e("log_action_type"), String.class, "com.byted.broadcast.lite");
                HashMap hashMap = new HashMap();
                hashMap.put("position", "detail_bottom_bar");
                com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
                if (a != null) {
                    hashMap.putAll(a.a());
                }
                com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
                if (a2 != null) {
                    hashMap.putAll(a2.a());
                }
                if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                ShareParams.Builder buildUponRoom = ShareParams.buildUponRoom(a.this.e);
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && a.this.by != 0) {
                    buildUponRoom.setRoomMemberCountStr(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_share_room_member_count, "string", "ttlive_share_room_member_count"), com.bytedance.android.live.core.utils.j.a(a.this.by)));
                }
                buildUponRoom.setUserId(a.this.bl.b());
                if (buildUponRoom.getRequestId() == null && com.bytedance.android.livesdk.log.h.a().a(Room.class) != null && com.bytedance.android.livesdk.log.h.a().a(Room.class).a() != null && com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id") != null && ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id"), String.class)) {
                    buildUponRoom.setRequestId((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.log.h.a().a(Room.class).a().get("request_id"), String.class, "com.byted.broadcast.lite"));
                }
                b();
                a();
                a.this.a(buildUponRoom);
                TTLiveSDKContext.getHostService().e().b((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), buildUponRoom.setShareDialogListener(new IShareDialogListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.c.2
                    @Override // com.bytedance.android.livehostapi.business.depend.share.IShareDialogListener
                    public void onShareDialogDismiss() {
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.share.IShareDialogListener
                    public void onShareDialogShow() {
                    }
                }).setEnablePromotion(a.this.e == null || a.this.e.getStreamType() != LiveMode.MEDIA).setLogV3Params(hashMap).setLogV3ActionType(str).setShowVipIMRedDot(com.bytedance.android.livesdk.vipim.a.a.a().a()).build(), new IShareCallback() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.c.3
                    @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
                    public void onFail(Throwable th) {
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
                    public void onSuccess(String str2, String str3) {
                        c cVar = c.this;
                        cVar.a(a.this.e.getId(), str3, 1);
                        c.this.a(str2, str3);
                        if (TextUtils.equals("vip_im", str2)) {
                            com.bytedance.android.livesdk.vipim.a.a.a().a(false);
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("inquiry_form", "share");
                            com.bytedance.android.livesdk.log.h.a().a("livesdk_VIPinquiry_click", hashMap2, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
                        }
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
                    public boolean interceptReportAction(ShareParams shareParams) {
                        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
                            return false;
                        }
                        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.ap(a.this.e.getOwner().getId(), a.this.e.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId()));
                        return true;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j, String str, int i) {
            ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendShare(j, new com.bytedance.android.livesdk.utils.x().a("target_id", String.valueOf(a(str))).a("share_type", String.valueOf(i)).a()).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$c$1KRBUhNughjqDDd5XtIUZnJ2kxE
                public final void accept(Object obj) {
                    a.c.this.a((com.bytedance.android.live.network.response.d) obj);
                }
            }, com.bytedance.android.live.core.rxutils.j.b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
            a.this.a((ShareReportResult) ZeusTransformUtils.preCheckCast(dVar.data, ShareReportResult.class, "com.byted.broadcast.lite"));
        }

        private void a() {
            com.bytedance.android.live.base.model.user.h a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            if (a.this.e == null || a.this.e.getOwner() == null || a == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("report_type", "report_anchor");
            hashMap.put("show_type", UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
            hashMap.put("to_user_id", a.this.e.getOwner().getId());
            boolean isVcdContentAuthorized = a.isVcdContentAuthorized();
            String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            hashMap.put("is_reporting_user_authorized", isVcdContentAuthorized ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (!a.this.e.getOwner().isVcdContentAuthorized()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_reported_user_authorized", str);
            hashMap.put("room_layout", ((long) a.this.e.getRoomLayout()) == 1 ? "media" : "normal");
            int i = AnonymousClass29.b[a.this.e.getStreamType().ordinal()];
            hashMap.put("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_report_icon_show", hashMap, new Object[]{Room.class, new com.bytedance.android.livesdk.log.model.s()});
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int a(String str) {
            char c;
            if (str == null) {
                return -1;
            }
            str.hashCode();
            switch (str.hashCode()) {
                case -791575966:
                    if (str.equals(IHostShare.WEIXIN)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3616:
                    if (str.equals(IHostShare.QQ)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 108102557:
                    if (str.equals(IHostShare.QZONE)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 113011944:
                    if (str.equals(IHostShare.WEIBO)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1355475581:
                    if (str.equals(IHostShare.WEIXIN_MOMENT)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return 3;
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 5;
                case 4:
                    return 4;
                default:
                    return -1;
            }
        }

        private void b() {
            HashMap hashMap = new HashMap();
            if (a.this.e != null) {
                if (a.this.e.getOwner() != null) {
                    hashMap.put("anchor_id", a.this.e.getOwner().getId());
                }
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(a.this.e.getId()));
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_click_more_button", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2) {
            HashMap hashMap = new HashMap();
            hashMap.put("share_platform", str);
            hashMap.put("is_pyramid_sale", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.put("type", str2);
            hashMap.put("share_type", str2);
            hashMap.put("request_page", "normal");
            com.bytedance.android.livesdk.log.h.a().a("share", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class, com.bytedance.android.livesdk.log.model.j.a()});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsInteractionFragment.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a$29, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass29 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LiveMode.values().length];
            b = iArr;
            try {
                iArr[LiveMode.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[LiveMode.THIRD_PARTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MessageType.values().length];
            a = iArr2;
            try {
                iArr2[MessageType.MEMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MessageType.ROOM_NOTIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MessageType.COMMON_TOAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[MessageType.GUIDE_MESSAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[MessageType.COMMON_GUIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[MessageType.FOLLOW_GUIDE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[MessageType.REMIND.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[MessageType.DOU_PLUS_MESSAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[MessageType.LIVE_ECOM_MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[MessageType.RECOMMEND_USER_MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[MessageType.FRATERNITY_MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[MessageType.CEREMONY_MESSAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[MessageType.ROOM_AUTH_MESSAGE.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[MessageType.AUTH_NOTIFY_MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[MessageType.COVER_MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[MessageType.ROOM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[MessageType.USER_SEQ.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[MessageType.COMMERCE_MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[MessageType.STREAM_CONTROL_MESSAGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[MessageType.PULL_STREAM_UPDATE.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[MessageType.TRACK_REPORT_MESSAGE.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.q qVar) {
        b(qVar.a, false);
    }

    public void a(com.bytedance.android.live.broadcast.api.model.g gVar) {
        c(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container"), gVar.a ? 4 : 0);
        if (gVar.a) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_comment_error", "set comment to go by AbsInteractionFragment#HideTextMessageEvent");
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.ak akVar) {
        if (TextUtils.isEmpty(akVar.a())) {
            return;
        }
        int e = (int) com.bytedance.android.live.core.utils.an.e((int) (com.bytedance.android.live.core.utils.an.b() * 0.8f));
        this.aQ = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(akVar.a()).c(e).d((e * 4) / 3).f(5).g(17).a(true).a();
        if (getFragmentManager() != null) {
            this.aQ.show(getFragmentManager(), "PackagePurchase");
        }
    }

    public void a(ToolbarClearScreenEvent toolbarClearScreenEvent) {
        if (B()) {
            boolean a2 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int width = this.n.getWidth();
            if (a2) {
                width = -width;
            }
            if (toolbarClearScreenEvent.getA()) {
                this.n.animate().x(width).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.16
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        a.this.f(0);
                        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(true));
                    }
                }).start();
                this.k = true;
                a(true);
                c(8);
                return;
            }
            this.n.animate().x(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.17
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    a.this.c(0);
                    com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(false));
                }
            }).start();
            this.k = false;
            a(false);
            f(8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget.a
    public void g(boolean z) {
        int i = z ? 4 : 0;
        c(ZeusTransformUtils.mapRes(R.id.top_widget_container, "id", "top_widget_container"), i);
        c(ZeusTransformUtils.mapRes(R.id.private_info_container, "id", "private_info_container"), i);
        c(ZeusTransformUtils.mapRes(R.id.daily_rank, "id", "daily_rank"), i);
        c(ZeusTransformUtils.mapRes(R.id.ver_daily_rank, "id", "ver_daily_rank"), i);
        c(ZeusTransformUtils.mapRes(R.id.top_left_activity_banner_container, "id", "top_left_activity_banner_container"), i);
    }

    private void c(int i, int i2) {
        View findViewById;
        View view = this.n;
        if (view == null || (findViewById = view.findViewById(i)) == null) {
            return;
        }
        findViewById.setVisibility(i2);
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.p pVar) {
        Dialog dialog = this.aR;
        if (dialog == null || !dialog.isShowing()) {
            JSONObject b2 = pVar.b();
            try {
                b2.put("anchor_id", this.e.getOwner().getId());
            } catch (Exception e) {
                com.bytedance.android.live.core.b.a.b("AbsInteractionFragment", e);
            }
            Bundle bundle = new Bundle();
            bundle.putString("KEY_REQUEST_PAGE", "live_detail");
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.y.e("data_room"), Room.class, "com.byted.broadcast.lite");
            Dialog consumeDialog = ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).getConsumeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), bundle, b2, new IWalletService.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.18
            }, pVar.a(), room != null ? room.getId() : 0L);
            this.aR = consumeDialog;
            if (consumeDialog != null) {
                consumeDialog.show();
            }
        }
    }

    private void as() {
        this.bm.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.19
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.bm.setVisibility(8);
                a.this.l(true);
                a.this.y.a("cmd_show_illegal_dialog", new Object());
            }
        });
        this.L.setImageAssetsFolder("images/");
        this.L.setAnimation("illegal_live_shadow_loading.json");
        this.L.loop(true);
    }

    private void m(boolean z) {
        a((LiveWidget) this.E, z ? 8 : 0);
        a((LiveWidget) this.F, z ? 8 : 0);
        a((LiveWidget) this.aV, z ? 0 : 8);
        com.bytedance.android.livesdk.log.j b2 = com.bytedance.android.livesdk.log.j.b();
        StringBuilder sb = new StringBuilder();
        sb.append("CommentWidget status Changed, isShow:");
        sb.append(!z);
        b2.b("ttlive_comment", sb.toString());
    }

    private void a(LiveWidget liveWidget, int i) {
        if (liveWidget == null || liveWidget.contentView == null) {
            return;
        }
        liveWidget.contentView.setVisibility(i);
    }

    public void f(final int i) {
        View view = getView();
        if (view == null) {
            return;
        }
        final View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_clear_screen_close, "id", "ttlive_clear_screen_close"));
        final View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_view_clear_screen, "id", "ttlive_view_clear_screen"));
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.water_mark_container, "id", "water_mark_container"));
        if (findViewById == null || findViewById2 == null || findViewById3 == null) {
            return;
        }
        if (i == 0) {
            UIUtils.setViewVisibility(findViewById3, i);
            UIUtils.setViewVisibility(findViewById2, i);
            UIUtils.setViewVisibility(findViewById, i);
            LiveAccessibilityHelper.a(findViewById, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_broadcast_close, "string", "ttlive_live_broadcast_close")));
        }
        if (com.bytedance.android.livesdk.chatroom.utils.r.a(this.y)) {
            findViewById.animate().alpha(i == 0 ? 1.0f : 0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.20
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    int i2 = i;
                    if (i2 == 8) {
                        UIUtils.setViewVisibility(findViewById, i2);
                    }
                }
            }).start();
            if (i == 0) {
                UIUtils.setClickListener(true, view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_clear_screen_close, "id", "ttlive_clear_screen_close")), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.21
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(6));
                    }
                });
            }
        }
        if ((i == 0 && e()) || !(i == 0 || e())) {
            findViewById3.animate().alpha(i == 0 ? 1.0f : 0.0f).setDuration(300L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.22
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    int i2 = i;
                    if (i2 == 8) {
                        UIUtils.setViewVisibility(findViewById, i2);
                    }
                }
            }).start();
        }
        findViewById2.animate().alpha(i != 0 ? 0.0f : 1.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.23
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                int i2 = i;
                if (i2 == 8) {
                    UIUtils.setViewVisibility(findViewById2, i2);
                }
            }
        }).start();
        if (i == 0) {
            UIUtils.setClickListener(true, view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_view_clear_screen, "id", "ttlive_view_clear_screen")), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$cyD-Z78HPrW6xldueuOkaZHOZws
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.this.e(view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("clear_type", "click_button");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_screen_clear_cancel", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
        this.n.animate().x(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.24
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.f(false));
            }
        }).start();
        this.k = false;
        a(false);
        c(0);
        f(8);
    }

    public void c(final int i) {
        View view;
        View view2 = this.bt;
        if (view2 == null || (view = this.bs) == null) {
            return;
        }
        if (i == 0) {
            UIUtils.setViewVisibility(view, 0);
            if (ab()) {
                UIUtils.setViewVisibility(this.bt, 0);
                this.bt.animate().alpha(1.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.25
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }
                }).start();
            }
            this.bs.animate().alpha(1.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.26
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }
            }).start();
            return;
        }
        view2.animate().alpha(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.27
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (i == 8) {
                    UIUtils.setViewVisibility(a.this.bt, 8);
                }
            }
        }).start();
        this.bs.animate().alpha(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.a.28
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (i == 8) {
                    UIUtils.setViewVisibility(a.this.bs, 8);
                }
            }
        }).start();
    }

    public void r() {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(this.e.author().getId()));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.e.getId()));
        hashMap.put("duration", String.valueOf(this.aD.c()));
        com.bytedance.android.livesdk.log.model.a(this.y, "live_watch_onemin", hashMap);
        if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.e.getId()))) {
            com.bytedance.android.livesdk.log.model.a(this.y, "draw_ad", "click", hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ax() {
        this.cg = false;
    }

    private void at() {
        String u;
        if (this.ci || !S() || (u = u()) == null) {
            return;
        }
        final com.bytedance.android.livesdk.message.model.s a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(this.e.getId(), this.e.getOwner(), u);
        this.w.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$QAafUUsf6b4zRSCzxE5Ucn02lyU
            @Override // java.lang.Runnable
            public final void run() {
                a.a(com.bytedance.android.livesdk.message.model.s.this);
            }
        }, 2000L);
        this.ci = true;
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", "live_message");
        com.bytedance.android.livesdk.log.h.a().a("live_timetable_show", hashMap, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.livesdk.message.model.s sVar) {
        if (ba.a() != null) {
            ba.a().a(sVar, true);
        }
    }

    @Override // com.bytedance.android.live.room.e
    public View g() {
        Room room = this.e;
        if (room == null || !room.isMediaRoom()) {
            return null;
        }
        n.b c2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.a().c(ToolbarButton.CLOSE_ROOM);
        if (ZeusTransformUtils.instanceOf(c2, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.m.class)) {
            return ((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.m) ZeusTransformUtils.preCheckCast(c2, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.m.class, "com.byted.broadcast.lite")).a;
        }
        return null;
    }

    public void a(String str) {
        IInteractGameSEIWidget iInteractGameSEIWidget = this.bk;
        if (iInteractGameSEIWidget != null) {
            iInteractGameSEIWidget.a(str);
        }
    }

    private com.bytedance.android.live.broadcast.api.c.e au() {
        if (this.bq == null) {
            this.bq = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).createCoverController(this, this.e);
        }
        return this.bq;
    }

    public com.bytedance.android.live.core.utils.a.d<LandscapeSpiltManager> C() {
        return com.bytedance.android.live.core.utils.a.d.a();
    }

    private void d(View view) {
        if (this.at == null || !J() || view == null) {
            return;
        }
        this.at.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$D8Kt7PNr8JvssWQkXaairnCzEEI
            @Override // java.lang.Runnable
            public final void run() {
                a.this.aw();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aw() {
        int paddingLeft;
        if (this.at == null || !ZeusTransformUtils.instanceOf(this.P, ViewGroup.class) || (paddingLeft = this.at.getPaddingLeft()) <= 0) {
            return;
        }
        this.at.setClipToPadding(false);
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.P, ViewGroup.class, "com.byted.broadcast.lite");
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                UIUtils.updateLayoutMargin(childAt, -paddingLeft, -3, -3, -3);
                return;
            }
        }
    }

    void a(RoomControllerCall roomControllerCall) {
        RoomControllerCall roomControllerCall2 = (RoomControllerCall) ZeusTransformUtils.wrapperContextForParams(roomControllerCall, RoomControllerCall.class, "com.byted.broadcast.lite");
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, "com.byted.broadcast.lite");
        Room room = this.e;
        if (room == null || iExternalFunctionInjector == null) {
            return;
        }
        roomControllerCall2.call(iExternalFunctionInjector.getLiveRoomController(room.getRoomTag()));
    }

    private RoomState av() {
        Bundle bundle = new Bundle();
        Room R = R();
        bundle.putBoolean("EXTRA_IS_D_ROOM", false);
        bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE", R.hasCommerceGoods);
        User owner = R.getOwner();
        bundle.putBoolean("EXTRA_BOOL_ANCHOR_HAS_COMMERCE_PERMISSION", owner != null && owner.isWithCommercePermission());
        if (getArguments() != null) {
            bundle.putBoolean("EXTRA_BOOL_SLIDED_IN_VIEW_PAGER", getArguments().getBoolean("is_slide_to_next_room", false));
        }
        if (R.roomCart != null) {
            bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO", true);
            bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_INIT_GOOD", R.roomCart.containCart);
            bundle.putInt("EXTRA_INT_TOTAL_SHOPPING_GOOD", R.roomCart.total);
            bundle.putInt("EXTRA_INT_FLASH_SHOPPING_GOOD", R.roomCart.flashTotal);
            bundle.putString("EXTRA_STRING_CART_ICON", R.roomCart.cartIcon);
            bundle.putInt("EXTRA_INT_SHOW_CART", R.roomCart.showCart);
        }
        bundle.putBoolean("EXTRA_BOOL_FROM_AD", false);
        com.bytedance.android.livesdk.commerce.a aVar = new com.bytedance.android.livesdk.commerce.a(R);
        aVar.a(com.bytedance.android.livesdk.chatroom.utils.n.a());
        aVar.e(com.bytedance.android.livesdk.chatroom.utils.n.d());
        aVar.f(com.bytedance.android.livesdk.chatroom.utils.n.e());
        aVar.g(com.bytedance.android.livesdk.chatroom.utils.n.f());
        aVar.d(com.bytedance.android.livesdk.chatroom.utils.n.b());
        aVar.c(com.bytedance.android.livesdk.chatroom.utils.n.c());
        aVar.d(com.bytedance.android.livesdk.chatroom.utils.n.g());
        aVar.b(com.bytedance.android.livesdk.utils.LiveActivityHelper.a.a());
        aVar.h(ac());
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a2 != null) {
            aVar.a(a2.a());
        }
        if (com.bytedance.android.livesdk.utils.r.b(this.y)) {
            aVar.b(com.bytedance.android.livesdk.utils.r.c(this.y));
        }
        if (com.bytedance.android.livesdk.utils.r.d(this.y)) {
            aVar.c(com.bytedance.android.livesdk.utils.r.f(this.y));
        }
        if (com.bytedance.android.livesdk.utils.r.e(this.y) && R != null) {
            com.bytedance.android.livesdk.log.model.a(this.y, "detail_ad", "show", R.getOwnerUserId(), String.valueOf(R.getId()));
        }
        HashMap hashMap = new HashMap();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.y;
        if (aVar2 != null) {
            hashMap.put("pop_type", aVar2.b("data_enter_room_pop_type", ""));
            try {
                String str = (String) ZeusTransformUtils.preCheckCast(this.y.b("data_enter_ecom_live_params", ""), String.class, "com.byted.broadcast.lite");
                JSONObject jSONObject = TextUtils.isEmpty(str) ? new JSONObject() : new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str2, jSONObject.optString(str2));
                }
            } catch (JSONException e) {
                com.bytedance.android.live.core.b.a.b("[build_room_state]", e);
            }
        }
        return a(bundle, R, aVar.getGeneralParams(), hashMap, ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("live_special_ad", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
    }

    public RoomState a(Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, boolean z) {
        return com.bytedance.android.livesdk.room.d.a.a(false, B(), bundle, room, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), z);
    }

    public void onStart() {
        super.onStart();
        a((RoomControllerCall) new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$BTRBdGFz2U66c21KfAekX2Hqwhw
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                iLiveRoomController.onStart();
            }
        });
    }

    private void c(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        String id = hVar2 != null ? hVar2.getId() : null;
        final com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        final UserState userState = new UserState(hVar2.getNickName(), hVar2.getAvatarUrl(), id, hVar2.getSecUid(), new Function0() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$eiSQzbJDVCakabuwFmoKV7MYYZw
            public final Object invoke() {
                Boolean a2;
                a2 = a.a(g);
                return a2;
            }
        }, this.x, (Map) null, (Bundle) null);
        a(new RoomControllerCall() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$a$ALtyQZLgUL0oOyJM3OT0EWylZUo
            @Override // com.bytedance.android.livesdk.chatroom.utils.RoomControllerCall
            public final void call(ILiveRoomController iLiveRoomController) {
                a.a(userState, iLiveRoomController);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(com.bytedance.android.livesdk.user.f fVar) {
        return Boolean.valueOf(((com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite")).d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(UserState userState, ILiveRoomController iLiveRoomController) {
        ((ILiveRoomController) ZeusTransformUtils.wrapperContextForParams(iLiveRoomController, ILiveRoomController.class, "com.byted.broadcast.lite")).onUserStatusChanged(userState);
    }
}
