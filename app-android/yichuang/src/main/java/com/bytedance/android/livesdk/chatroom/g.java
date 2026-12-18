package com.bytedance.android.livesdk.chatroom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.BundleCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.c.a;
import com.bytedance.android.live.core.c.g;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.EnterConfig;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.callback.TicketCallback;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.api.FusionGuideConfig;
import com.bytedance.android.livesdk.api.PreBroadcastApi;
import com.bytedance.android.livesdk.api.PreConditionResponse;
import com.bytedance.android.livesdk.authorize.AuthRewardTreasureBoxDialog;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.DelayAuthActionRoutine;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomManager;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.g_;
import com.bytedance.android.livesdk.chatroom.utils.ChannelIdUtils;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.utils.w;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomGuideManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.CrossRoomCountdownProvider;
import com.bytedance.android.livesdk.chatroom.viewmodule.IndividualTaskManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.DrawerGuideUtils;
import com.bytedance.android.livesdk.chatroom.widget.l;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.LiveToBFeatureConfig;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdk.config.feed.LiveFeedDynamic;
import com.bytedance.android.livesdk.dislike.DislikeOptionsPopupWindow;
import com.bytedance.android.livesdk.dislike.event.DislikeMenuEvent;
import com.bytedance.android.livesdk.floatview.FieldUtils;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.list.MultiRoomIdListProvider;
import com.bytedance.android.livesdk.live.RoomWatchTimer;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.live.model.LiveInnerUrl;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.player.aj;
import com.bytedance.android.livesdk.player.l;
import com.bytedance.android.livesdk.slideuptip.a;
import com.bytedance.android.livesdk.slideuptip.b;
import com.bytedance.android.livesdk.u.b.ab;
import com.bytedance.android.livesdk.u.b.ac;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.b.u;
import com.bytedance.android.livesdk.u.c.aa;
import com.bytedance.android.livesdk.u.c.o;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.v;
import com.bytedance.android.livesdk.u.c.z;
import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.utils.ag;
import com.bytedance.android.livesdk.utils.ai;
import com.bytedance.android.livesdk.utils.ao;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.AppLifeCycleMonitor;
import com.bytedance.android.livesdkapi.ILiveRoomListener;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.IInteractStateChangeListener;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveSlideEvent;
import com.bytedance.android.livesdkapi.depend.live.IRoomAction;
import com.bytedance.android.livesdkapi.depend.live.IRoomEventListener;
import com.bytedance.android.livesdkapi.depend.live.IVerticalCardFeedEvent;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.AdDataParams;
import com.bytedance.android.livesdkapi.depend.model.live.FeedLoadMoreEvent;
import com.bytedance.android.livesdkapi.depend.model.live.LiveSwipeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomList;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.NeedScrollList;
import com.bytedance.android.livesdkapi.feed.RoomPreloadDataSource;
import com.bytedance.android.livesdkapi.model.LiveSlideThresholdSecondPart;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IBackPress;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveRoomFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends com.bytedance.android.live.core.f.a implements ILiveRoomPageFragment, ILiveRoomPlayFragment.LiveRoomListener, IVerticalCardFeedEvent, IBackPress {
    private static boolean M = false;
    private static boolean N = true;
    private static int h = 0;
    private static int i = 0;
    private static boolean s = true;
    private com.bytedance.android.livesdk.chatroom.a_.a A;
    private boolean B;
    private boolean C;
    private com.bytedance.android.livesdk.live.data.b G;
    private a H;
    private com.bytedance.android.livesdk.aa.a I;
    private AutoPageChangeManager J;
    private l Y;
    private String aa;
    private String ac;
    private LiveSwipeRefreshLayout ah;
    private boolean ai;
    private List<LiveSwipeData> aq;
    private boolean ar;
    LiveVerticalViewPager b;
    ViewGroup c;
    FrameLayout d;
    ILiveRoomListDataSource e;
    IRoomAction f;
    IRoomEventListener g;
    private int o;
    private int p;
    private String q;
    private b.a u;
    private b.a v;
    private com.bytedance.android.livesdk.chatroom.widget.l w;
    private PopupWindow x;
    private com.bytedance.android.livesdk.chatroom.viewmodule.l y;
    private ILiveRoomListProvider z;
    private boolean j = false;
    private Disposable k = null;
    private Disposable l = null;
    boolean a = false;
    private boolean m = false;
    private int n = 0;
    private int r = 0;
    private List<String> t = Arrays.asList("homepage_hot", "live_merge", "homepage_follow");
    private String D = "";
    private Runnable E = null;
    private boolean F = false;
    private boolean K = false;
    private boolean L = false;
    private boolean O = false;
    private boolean P = false;
    private boolean Q = false;
    private ao R = new ao();
    private PublishSubject<Boolean> S = PublishSubject.create();
    private PublishSubject<Boolean> T = PublishSubject.create();
    private ao.a U = new ao.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.1
        public void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
            if (networkType == NetworkUtils.NetworkType.NONE) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_toast_network_exception, "string", "ttlive_toast_network_exception"));
                com.bytedance.android.livesdk.chatroom.detail.f.a(1);
            }
            if (NetworkUtils.isMobile((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_network_on_mobile, "string", "ttlive_live_network_on_mobile"), 1, true);
                g.this.P();
            }
        }
    };
    private ILiveRecordService.RecordStatusChangeListener V = new ILiveRecordService.RecordStatusChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$1nJXWwGuH4foX70iY5Vzz7zTE0g
        public final void onChange(ILiveRecordService.RecordStatus recordStatus) {
            g.this.a(recordStatus);
        }
    };
    private final Observer<Boolean> W = new Observer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.g_.6
        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                com.bytedance.android.livesdk.performance.c_.a().b();
                com.bytedance.android.livesdk.performance.c_.a().a(true);
            } else {
                com.bytedance.android.livesdk.performance.c_.a().registerReceiver();
            }
        }
    };
    private int X = -1;
    private long Z = 0;
    private long ab = 0;
    private boolean ad = false;
    private boolean ae = false;
    private boolean af = false;
    private int ag = 0;
    private long aj = 0;
    private final Observer<Boolean> ak = new Observer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.g_.7
        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public void a(Boolean bool) {
            Context context;
            if (!bool.booleanValue() || (context = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || VideoFloatWindowHelper.a.a(context)) {
                return;
            }
            g.this.e();
        }
    };
    private final Runnable al = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.11
        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList(100);
            List roomList = g.this.z != null ? g.this.z.getRoomList() : null;
            if (roomList != null) {
                ArrayList arrayList2 = new ArrayList(roomList);
                if (!Lists.isEmpty(arrayList2)) {
                    try {
                        int currentItem = g.this.b.getCurrentItem();
                        if (currentItem >= 0 && currentItem < arrayList2.size()) {
                            arrayList.addAll(arrayList2.subList(Math.max(0, currentItem - 50), currentItem));
                            arrayList.addAll(arrayList2.subList(currentItem + 1, Math.min(arrayList2.size(), currentItem + 50)));
                        }
                        arrayList.addAll(arrayList2);
                    } catch (Throwable th) {
                        com.bytedance.android.live.core.b_.a.a(4, "LiveRoomFragment", th.getStackTrace());
                    }
                }
            }
            if (g.this.G != null) {
                g.this.G.a(arrayList);
            }
        }
    };
    private final Handler am = new Handler(Looper.getMainLooper());
    private boolean an = false;
    private IInteractStateChangeListener ao = new IInteractStateChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$b9yVrjBGbnKKSI02kahKqPf_rbI
        public final void onChange(boolean z) {
            g.this.c(z);
        }
    };
    private boolean ap = true;

    private boolean A() {
        return false;
    }

    private String C() {
        return "";
    }

    private static void e(Bundle bundle) {
    }

    public String b() {
        return "live.pref.SHOW_SCROLL_TIPS";
    }

    public boolean dislike(Room room) {
        return false;
    }

    public void loadMoreFromFeed(FeedLoadMoreEvent feedLoadMoreEvent) {
    }

    public Fragment self() {
        return this;
    }

    static /* synthetic */ b.a a(g gVar, b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        gVar.v = aVar2;
        return aVar2;
    }

    static /* synthetic */ Disposable a(g gVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        gVar.k = disposable2;
        return disposable2;
    }

    static /* synthetic */ void a(g gVar, ILiveRoomPlayFragment iLiveRoomPlayFragment) {
        gVar.a((ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(g gVar, String str, String str2, ILiveRoomPlayFragment iLiveRoomPlayFragment, Bundle bundle, int i2) {
        gVar.a(str, str2, (ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite"), bundle, i2);
    }

    public static g a(long j, Bundle bundle) {
        try {
            if (com.bytedance.android.live.m.e.a(IHostCommerceServiceLive.class) != null) {
                ((IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostCommerceServiceLive.class), IHostCommerceServiceLive.class, "com.byted.broadcast.lite")).callInjection();
                com.bytedance.android.live.core.b_.a.c("LiveRoomFragment", "IHostCommerceServiceLive#callInjection success");
            } else {
                com.bytedance.android.live.core.b_.a.c("LiveRoomFragment", "IHostCommerceServiceLive is null");
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "IHostCommerceServiceLive#callInjection - crash - " + e.getMessage());
        }
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE", System.currentTimeMillis());
        d(bundle2);
        bundle2.putLong("live.intent.extra.ROOM_ID", j);
        c(bundle2);
        b(bundle2);
        g gVar = new g();
        ag.a.a(false);
        String string = bundle2.getString("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB", "");
        if (!TextUtils.isEmpty(string)) {
            ag.a.a(string);
        }
        a(bundle2);
        gVar.setArguments(bundle2);
        return gVar;
    }

    private static void a(Bundle bundle) {
        if (com.bytedance.android.livesdk.utils.a.b.a()) {
            String b = h.b(bundle);
            if (!TextUtils.isEmpty(b)) {
                bundle.remove("live.intent.extra.PULL_STREAM_DATA");
                BundleCompat.putBinder(bundle, "live.intent.extra.PULL_STREAM_DATA", new com.bytedance.android.live.m.c(b));
            }
            StreamUrl c = h.c(bundle);
            if (c != null) {
                bundle.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
                BundleCompat.putBinder(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new com.bytedance.android.live.m.c(c));
            }
            SparseArray<Bundle> d = h.d(bundle);
            if (d != null) {
                bundle.remove("live.intent.extra.MORE_BUNDLE");
                BundleCompat.putBinder(bundle, "live.intent.extra.MORE_BUNDLE", new com.bytedance.android.live.m.c(d));
            }
            Bundle a2 = h.a(bundle);
            if (a2 != null) {
                bundle.remove("live.intent.extra.ENTER_LIVE_EXTRA");
                BundleCompat.putBinder(bundle, "live.intent.extra.ENTER_LIVE_EXTRA", new com.bytedance.android.live.m.c(a2));
            }
        }
    }

    private static void b(Bundle bundle) {
        com.bytedance.android.live.core.feed.a.d().a();
        if (bundle.containsKey("source") && TextUtils.equals(bundle.getString("source"), "ad_union")) {
            bundle.putBoolean("enter_from_effect_ad", true);
            if (bundle.containsKey("ad_data_params") && !TextUtils.isEmpty(bundle.getString("ad_data_params"))) {
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                boolean z = false;
                try {
                    AdDataParams adDataParams = (AdDataParams) ZeusTransformUtils.preCheckCast(new Gson().fromJson(bundle.getString("ad_data_params"), AdDataParams.class), AdDataParams.class, "com.byted.broadcast.lite");
                    if (adDataParams != null) {
                        z = a(adDataParams.getLiveSDKInfoExtra(), (HashMap<String, String>) hashMap2);
                        hashMap.put("ad_id", String.valueOf(adDataParams.getAid()));
                        hashMap.put("value", String.valueOf(adDataParams.getCid()));
                        hashMap.put("log_extra", adDataParams.getLog_extra());
                        hashMap.put("IESLiveEffectAdTrackExtraServiceKey", LiveAdUtils.a(adDataParams.getLog_extra(), String.valueOf(adDataParams.getCid())));
                        String str = PangleAdLogger.a.a().a(bundle.getLong("live.intent.extra.ROOM_ID", 0L)) ? "union_ad" : "effective_ad";
                        hashMap.put("is_other_channel", str);
                        if (z) {
                            if (!hashMap2.containsKey("ad_id")) {
                                hashMap2.put("ad_id", String.valueOf(adDataParams.getAid()));
                            }
                            if (!hashMap2.containsKey("IESLiveEffectAdTrackExtraServiceKey")) {
                                hashMap2.put("IESLiveEffectAdTrackExtraServiceKey", LiveAdUtils.a((String) ZeusTransformUtils.preCheckCast(hashMap2.get("log_extra"), String.class, "com.byted.broadcast.lite"), String.valueOf(adDataParams.getCid())));
                            }
                            if (!TextUtils.equals(str, (CharSequence) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), CharSequence.class, "com.byted.broadcast.lite"))) {
                                com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "configIntentFromPangolin:adRawString is_other_channel unexpected: channel=" + str + ", remote=" + ((String) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), String.class, "com.byted.broadcast.lite")));
                            }
                        }
                    }
                } catch (Exception e) {
                    com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "穿山甲配置数据格式有问题 - crash - " + e.getMessage());
                }
                if (z) {
                    bundle.putSerializable("live_effect_ad_log_extra_map", hashMap2);
                } else {
                    bundle.putSerializable("live_effect_ad_log_extra_map", hashMap);
                }
            }
            Bundle a2 = h.a(bundle);
            if ("top_portrait".equals(a2.getString("enter_method")) || a2 == null) {
                return;
            }
            a2.putString("enter_from_merge", "ad_union");
            a2.putString("enter_method", "h5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.android.live.core.feed.a.d().b();
        bundle.putBoolean("enter_from_effect_ad", true);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        boolean z = false;
        try {
            LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) ZeusTransformUtils.preCheckCast(new Gson().fromJson(str, LiveFeedAdParams.class), LiveFeedAdParams.class, "com.byted.broadcast.lite");
            if (liveFeedAdParams != null) {
                z = a(liveFeedAdParams.getLiveSDKInfoExtra(), (HashMap<String, String>) hashMap2);
                hashMap.put("ad_id", liveFeedAdParams.getAdId());
                hashMap.put("value", liveFeedAdParams.getCreativeId());
                hashMap.put("log_extra", liveFeedAdParams.getLogExtra());
                hashMap.put("IESLiveEffectAdTrackExtraServiceKey", LiveAdUtils.a(liveFeedAdParams.getLogExtra(), liveFeedAdParams.getCreativeId()));
                String str2 = PangleAdLogger.a.a().a(bundle.getLong("live.intent.extra.ROOM_ID", 0L)) ? "union_ad" : "effective_ad";
                if (z) {
                    if (!hashMap2.containsKey("ad_id")) {
                        hashMap2.put("ad_id", liveFeedAdParams.getAdId());
                    }
                    if (!hashMap2.containsKey("IESLiveEffectAdTrackExtraServiceKey")) {
                        hashMap2.put("IESLiveEffectAdTrackExtraServiceKey", LiveAdUtils.a((String) ZeusTransformUtils.preCheckCast(hashMap2.get("log_extra"), String.class, "com.byted.broadcast.lite"), liveFeedAdParams.getCreativeId()));
                    }
                    if (!TextUtils.equals(str2, (CharSequence) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), CharSequence.class, "com.byted.broadcast.lite"))) {
                        com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "adRawString is_other_channel unexpected: channel=" + str2 + ", remote=" + ((String) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), String.class, "com.byted.broadcast.lite")) + "; set as remote");
                        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), CharSequence.class, "com.byted.broadcast.lite"))) {
                            str2 = (String) ZeusTransformUtils.preCheckCast(hashMap2.get("is_other_channel"), String.class, "com.byted.broadcast.lite");
                        }
                    }
                }
                hashMap.put("is_other_channel", str2);
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "穿山甲配置数据格式有问题 - crash - " + e.getMessage());
        }
        Log.i("LiveRoomFragment", "configAdLogParamsFromServer: useServerMap=" + z);
        if (z) {
            bundle.putSerializable("live_effect_ad_log_extra_map", hashMap2);
        } else {
            bundle.putSerializable("live_effect_ad_log_extra_map", hashMap);
        }
        bundle.putString("data_live_effect_ad_log_extra_string", str);
    }

    private static boolean a(String str, HashMap<String, String> hashMap) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("is_other_channel", "");
            String optString2 = jSONObject.optString("log_extra", "");
            String optString3 = jSONObject.optString("value", "");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str2, jSONObject.optString(str2));
                }
                return true;
            }
            com.bytedance.android.live.core.b_.a.c("LiveRoomFragment", "configAdLiveSdkInfoExtra: check liveSDKInfoExtra");
            return false;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("LiveRoomFragment", "configAdLiveSdkInfoExtra - crash - " + e.getMessage());
            return false;
        }
    }

    private static void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        String b = h.b(bundle);
        String string = bundle.getString("live.intent.extra.PULL_SHARE_URL");
        String string2 = bundle.getString("live.intent.extra.PULL_DEFAULT_RESOLUTION");
        String string3 = bundle.getString("live.intent.extra.PULL_STREAM_URL");
        String string4 = bundle.getString("live.intent.extra.PULL_SDK_PARAMS");
        if (!TextUtils.isEmpty(string)) {
            b = string;
        }
        if ((TextUtils.isEmpty(b) || TextUtils.isEmpty(string2)) && (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string4))) {
            return;
        }
        bundle.putBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", true);
    }

    private static void d(Bundle bundle) {
        String str;
        com.bytedance.android.livesdk.live.b.a a2 = com.bytedance.android.livesdk.al.h.k().d().a(false);
        if ((a2 == null || TextUtils.isEmpty(a2.a) || !(a2.a.equals(EntryType.FEED.typeName) || a2.a.equals(EntryType.FEED_WITH_PREVIEW.typeName))) && bundle != null) {
            String string = bundle.getString("enter_from", "");
            String string2 = bundle.getString("enter_from_merge", "");
            String string3 = bundle.getString("enter_method", "");
            Bundle a3 = h.a(bundle);
            String string4 = a3 != null ? a3.getString("enter_from_merge", "") : "";
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                return;
            }
            if (!TextUtils.isEmpty(string)) {
                str = "from_" + string;
            } else if (!TextUtils.isEmpty(string2)) {
                str = "from_merge_" + string2;
            } else if (!TextUtils.isEmpty(string4)) {
                str = "extra_from_merge_" + string4;
            } else {
                str = "method_" + string3;
            }
            com.bytedance.android.livesdk.al.h.k().d().a(new com.bytedance.android.livesdk.live.b.a(str));
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_room, "layout", "ttlive_fragment_live_room"), viewGroup, false, "com.byted.broadcast.lite");
        this.b = (LiveVerticalViewPager) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager")), LiveVerticalViewPager.class, "com.byted.broadcast.lite");
        this.c = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.back_to_pre_room_widget_v2, "id", "back_to_pre_room_widget_v2")), ViewGroup.class, "com.byted.broadcast.lite");
        this.y = new com.bytedance.android.livesdk.chatroom.viewmodule.l((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), getLifecycle(), this.c);
        if (3 == ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            com.bytedance.android.livesdk.chatroom.widget.a.c.a().a("key_live_room_vp_container", this.b);
        }
        this.d = (FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (getArguments() != null) {
            this.a = getArguments().getBoolean("enter_preview_smooth", false);
        }
        if (this.a) {
            this.d.setBackgroundColor(0);
        } else {
            this.d.setBackgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.liveuikit_black, "color", "liveuikit_black")));
        }
        LiveSwipeRefreshLayout liveSwipeRefreshLayout = (LiveSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.swipe_refresh, "id", "swipe_refresh")), LiveSwipeRefreshLayout.class, "com.byted.broadcast.lite");
        this.ah = liveSwipeRefreshLayout;
        liveSwipeRefreshLayout.a(this.b, this.d);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ILiveRecordService.RecordStatus recordStatus) {
        LiveVerticalViewPager liveVerticalViewPager = this.b;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.setCanScrollByRecord(recordStatus != ILiveRecordService.RecordStatus.RECORDING);
        }
    }

    public void onCreate(Bundle bundle) {
        this.ab = System.currentTimeMillis();
        com.bytedance.android.live.core.performance.c.a(c.a.d);
        com.bytedance.android.live.core.performance.b.a().a(c.a.d.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.performance.b.a().b(c.a.d.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        super.onCreate((Bundle) null);
        e(getArguments());
        hashMap.put("time", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        hashMap.put("location", "live detail after super oncreate");
        if (TTLiveSDKContext.getHostService() == null) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                fragmentActivity.finish();
                return;
            }
            return;
        }
        TTLiveSDKContext.getHostService().d().logV3("feed_enter_room", hashMap);
        this.Y = new l();
        if (AppConstants.IS_I18N) {
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                a(122, "app constants is both I18N and vigo");
                this.f.exitRoom();
                return;
            }
            return;
        }
        this.e = LiveRoomListDataSource.instance();
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).registerInteractStateChangeListener(this.ao);
        hashMap.put("time", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        hashMap.put("location", "finish live detail oncreate");
        TTLiveSDKContext.getHostService().d().logV3("feed_enter_room", hashMap);
        N();
        this.R.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.R.a(this.U);
        if (TTLiveSDKContext.getHostService().b().appConfig().isNetworkStateChanged()) {
            N = true;
        }
        e.a().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), getArguments());
        a("onCreate");
        com.bytedance.android.livesdk.b_.a().e();
        this.u = new b.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$YR2eVut1fFu7rbVOGQ_OYCDJ6Qw
            public final boolean show(boolean z) {
                boolean g;
                g = g.this.g(z);
                return g;
            }
        };
        this.v = new b.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$5upRD5ndTyZdA5_V9SP9FE-XQgk
            public final boolean show(boolean z) {
                boolean f;
                f = g.this.f(z);
                return f;
            }
        };
        com.bytedance.android.livesdk.al.h.k().j().addRecordStatsChangeListener(this.V);
        a(com.bytedance.android.livesdk.chatroom.event.f.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$hWTPKgKT4bWgwKjlwUwOqMYhyqg
            public final void accept(Object obj) {
                g.this.a((com.bytedance.android.livesdk.chatroom.event.f) obj);
            }
        });
        DelayAuthActionRoutine.a.a();
        IEnterConfigManager enterConfigManager = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager();
        Bundle a2 = h.a(getArguments());
        if (a2 != null) {
            EnterConfig a3 = EnterConfig.a.a(a2);
            enterConfigManager.a(a3, hashCode());
            if (a3.getD() != CoinTaskStatus.UNKNOWN) {
                com.bytedance.android.livesdk.u.h.a().a(z.class, new ab());
                com.bytedance.android.livesdk.u.b.i a4 = com.bytedance.android.livesdk.u.h.a().a(z.class);
                a4.a("task_source", a3.getD().getLogName());
                a4.a("pop_type", "task_area");
            }
        }
        if (getArguments() == null) {
            return;
        }
        long j = getArguments().getLong("live.intent.extra.ROOM_ID");
        long j2 = getArguments().getLong("csj.reward_countdown_duration_ms");
        CrossRoomCountdownProvider.a.a().a(String.valueOf(j), j2);
        getArguments().remove("csj.reward_countdown_duration_ms");
        AuthRewardTreasureBoxDialog.a.a(j2);
        com.bytedance.android.livesdk.provider.a.b.a.a().a(j2);
        com.bytedance.android.livesdk.provider.a.b.a.a().b(getArguments().getString("live_tob_task_key"));
        getArguments().remove("live_tob_task_key");
        com.bytedance.android.livesdk.provider.a.b.a.a().c(getArguments().getString("live_tob_task_local_extra"));
        getArguments().remove("live_tob_task_local_extra");
        com.bytedance.android.livesdk.provider.a.b.a.a().a(getArguments().getString("live_tob_task_center_config"));
        getArguments().remove("live_tob_task_center_config");
        com.bytedance.android.livesdk.performance.c_.a().a(false);
        AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().observe(this, this.W);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g(boolean z) {
        if (z) {
            boolean y = y();
            if (y && com.bytedance.android.livesdk.slideuptip.b.j().cancelTime > 0) {
                a(com.bytedance.android.livesdk.slideuptip.b.j().cancelTime * 1000);
            }
            return y;
        }
        Q();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean f(boolean z) {
        if (z) {
            boolean y = y();
            if (y && com.bytedance.android.livesdk.slideuptip.b.j().cancelTime > 0) {
                a(com.bytedance.android.livesdk.slideuptip.b.j().cancelTime * 1000);
            }
            return y;
        }
        Q();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
        com.bytedance.android.livesdk.chatroom.viewmodule.l lVar;
        if (this.c == null || (lVar = this.y) == null) {
            return;
        }
        lVar.a(fVar.a);
    }

    private void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("page_name", g.class.getName());
        com.bytedance.android.livesdk.u.j.b().b("ttlive_page", hashMap);
    }

    public <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        boolean z = false;
        if (getArguments() != null && getArguments().getBoolean("enter_from_dou_plus", false)) {
            z = true;
        }
        bundle.putBoolean("enter_from_dou_plus", z);
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsAnchor(false);
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsLive(false);
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).startTimerMonitor(hashCode());
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onEnterRoom();
        }
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().setSoftInputMode(48);
            a(1);
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().addFlags(128);
        }
        if (bundle != null && getArguments() != null) {
            getArguments().putBoolean("enter_from_dou_plus", bundle.getBoolean("enter_from_dou_plus", false));
        }
        f(getArguments());
        if (this.y != null) {
            this.y.a(getArguments() != null ? getArguments().getLong("live.intent.extra.ROOM_ID") : 0L, getArguments() != null ? getArguments().getLong("live.intent.extra.FROM_PORTAL_ID") : 0L);
        }
        com.bytedance.android.livesdk.slideuptip.a.a.a(new b.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$Tzq-P2Lpg6clm0wk5jNg5Fngng8
            public final boolean show(boolean z) {
                boolean e;
                e = g.this.e(z);
                return e;
            }
        });
        a.a f = com.bytedance.android.livesdk.slideuptip.a.a.f();
        if (f != null && glide.a() && glide.c()) {
            com.bytedance.android.livesdk.slideuptip.a.a.b(new b.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$IRv4s72g5zbmkIdu9u83NcVMQtU
                public final boolean show(boolean z) {
                    boolean d;
                    d = g.this.d(z);
                    return d;
                }
            });
        }
        if (((LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), LiveToBFeatureConfig.class, "com.byted.broadcast.lite")).getC()) {
            f();
        }
        if (BDLiveSdk.getAppInfo().isDebug()) {
            int i2 = i;
            if (i2 == 0) {
                i = ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).hashCode();
                return;
            }
            if (i2 != ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).hashCode()) {
                com.bytedance.android.live.core.b_.a.d("LiveRoomFragment", "start live in different activity,check it!");
            }
            i = ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e(boolean z) {
        if (z) {
            boolean w = w();
            long j = com.bytedance.android.livesdk.slideuptip.a.a.j();
            if ((j > 0) & w) {
                this.am.postDelayed(new $$Lambda$g$ZFHrMeSh1WGrHYsR0vTnjQQJJGs(this), j);
            }
            return w;
        }
        t();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d(boolean z) {
        ILiveRoomPlayFragment currentFragment;
        if (z) {
            LiveVerticalViewPager liveVerticalViewPager = this.b;
            if (liveVerticalViewPager == null || liveVerticalViewPager.getCurrentItem() != 0 || (currentFragment = getCurrentFragment()) == null || currentFragment.getFragment() == null || currentFragment.getFragment().getArguments() == null || "slide".equals(currentFragment.getFragment().getArguments().getString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", ""))) {
                return false;
            }
            boolean x = x();
            if (x) {
                com.bytedance.android.livesdk.slideuptip.a.a.b("tobsdk_livesdk_minus_time_guide_show");
                this.am.postDelayed(new $$Lambda$g$ZFHrMeSh1WGrHYsR0vTnjQQJJGs(this), 3000L);
            }
            return x;
        }
        t();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (r2.equals(r7.getLocalClassName()) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return false;
        }
        String playActivityName = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getPlayActivityName();
        boolean z = true;
        boolean z2 = playActivityName.equals(activity2.getClass().getName()) || playActivityName.equals(activity2.getLocalClassName());
        if (z2 || activity2.getClass().getSuperclass() == null || activity2.getClass().getSuperclass().getSuperclass() == null) {
            return z2;
        }
        String simpleName = activity2.getClass().getSuperclass().getSuperclass().getSimpleName();
        if (!TextUtils.equals(simpleName, "GenerateProxyAppCompatActivity") && !TextUtils.equals(simpleName, "GenerateProxyActivity")) {
            return z2;
        }
        try {
            Activity activity3 = (Activity) ZeusTransformUtils.preCheckCast(FieldUtils.readField(activity2, "mTargetActivity"), Activity.class, "com.byted.broadcast.lite");
            if (activity3 != null) {
                if (!playActivityName.equals(activity3.getClass().getName())) {
                }
                return z;
            }
            z = z2;
            return z;
        } catch (Exception e) {
            com.bytedance.android.livesdk.u.j.b().a("LiveRoomFragment", e);
            return z2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AppLifeCycleMonitor.INSTANCE.getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (currentFragment == null || fragmentActivity == null || activity == null || !a(activity)) {
            return;
        }
        ai.b().a(getArguments(), currentFragment.getFragment().getArguments(), currentFragment.getCurRoom());
        try {
            fragmentActivity.finish();
            com.bytedance.android.livesdk.provider.a.a().a(1000, false);
        } catch (Throwable th) {
            com.bytedance.android.livesdk.u.j.b().a("LiveRoomFragment", th);
        }
    }

    private void f() {
        AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().observeForever(this.ak);
    }

    public static int a() {
        return h;
    }

    public void onPause() {
        h--;
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).isFinishing()) {
            if (ZeusTransformUtils.instanceOf(this.z, NeedScrollList.class)) {
                int currentItem = this.b.getCurrentItem();
                if (currentItem >= 0 && currentItem < this.z.size()) {
                    long j = this.z.getRoomArgs(currentItem).getLong("live.intent.extra.ROOM_ID", 0L);
                    if (j != 0) {
                        ((NeedScrollList) ZeusTransformUtils.preCheckCast(this.z, NeedScrollList.class, "com.byted.broadcast.lite")).updatePos(j);
                    }
                }
            } else if (this.X == 0 && ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DOUBLE_STEAM_INNER_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                M();
            }
        }
        super.onPause();
        e.a().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
    }

    public void onStop() {
        com.bytedance.android.livesdk.chatroom.widget.l lVar = this.w;
        if (lVar != null) {
            lVar.c();
        }
        super.onStop();
        if (((LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), LiveToBFeatureConfig.class, "com.byted.broadcast.lite")).getD() && !AppLifeCycleMonitor.INSTANCE.isScreenDisplayOn((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) && a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AppLifeCycleMonitor.INSTANCE.getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"))) {
            e();
        }
    }

    public void onDestroy() {
        Room currentRoom;
        IEnterConfigManager enterConfigManager;
        ag.a.a(true);
        if (((LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), LiveToBFeatureConfig.class, "com.byted.broadcast.lite")).getC()) {
            AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().removeObserver(this.ak);
        }
        com.bytedance.android.livesdk.u.h.a().b();
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        Room curRoom = currentFragment != null ? currentFragment.getCurRoom() : null;
        com.bytedance.android.livesdk.al.h.k().j().addRecordStatsChangeListener(this.V);
        com.bytedance.android.livesdk.al.h.k().j().release();
        com.bytedance.android.live.core.gift.a.d().a();
        super.onDestroy();
        m();
        LiveBackRoomManager.a.b((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        if (com.bytedance.android.live.m.e.a(IPushStreamService.class) != null) {
            ((IPushStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPushStreamService.class), IPushStreamService.class, "com.byted.broadcast.lite")).releaseRecordLiveStream();
        }
        m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar != null) {
            mVar.removeInteractStateChangeListener(this.ao);
        }
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("stream");
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onExitRoom();
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).stopTimerMonitor(hashCode());
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).release(hashCode());
        }
        AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().removeObserver(this.W);
        com.bytedance.android.live.core.feed.a.d().a();
        if (!this.O && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && !((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            h();
            ILiveRoomListDataSource iLiveRoomListDataSource = this.e;
            if (iLiveRoomListDataSource != null) {
                iLiveRoomListDataSource.setCurrentRoomList((ILiveRoomListProvider) null);
            }
            com.bytedance.android.livesdk.chatroom.helper.a.a = null;
        } else {
            final FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                fragmentActivity.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$4md11aleng1z1GMRNuuTZ1L4-_o
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        g.this.a(fragmentActivity, lifecycleOwner, event);
                    }
                });
            }
        }
        if (this.F) {
            this.F = false;
        } else if (mVar != null && ((currentRoom = mVar.getCurrentRoom()) == null || curRoom == null || currentRoom.getId() == curRoom.getId())) {
            mVar.setCurrentRoom(null);
            HashMap hashMap = new HashMap();
            hashMap.put("is_null", true);
            hashMap.put("from", "LiveRoomFragment");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_set_current_room", new Object[]{hashMap});
        }
        com.bytedance.android.livesdk.m_.a().b();
        if (!TextUtils.isEmpty(this.D)) {
            this.D = "";
        }
        if (ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveRoomListener.class) && !this.O) {
            ((ILiveRoomListener) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveRoomListener.class, "com.byted.broadcast.lite")).onFragmentDestroy();
        }
        this.R.a();
        this.R.b(this.U);
        a aVar = this.H;
        if (aVar != null) {
            a.a(aVar, (ILiveRoomPlayFragment) null);
            this.H = null;
            this.E = null;
        }
        com.bytedance.android.livesdk.slideuptip.b.c();
        com.bytedance.android.livesdk.u.d.a().b();
        com.bytedance.android.livesdk.chatroom.viewmodule.l lVar = this.y;
        if (lVar != null) {
            lVar.b();
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        DrawerGuideUtils.a.k();
        com.bytedance.android.livesdk.slideuptip.a.a.h();
        com.bytedance.android.livesdk.u.c.j.a().e();
        if (mVar != null && (enterConfigManager = mVar.getEnterConfigManager()) != null) {
            enterConfigManager.a(hashCode());
        }
        BottomGuideManager.a(true);
        IndividualTaskManager.a(true);
        com.bytedance.android.livesdk.u.h.a().b(z.class);
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2.isFinishing() && event.equals(Lifecycle.Event.ON_DESTROY)) {
            h();
            ILiveRoomListDataSource iLiveRoomListDataSource = this.e;
            if (iLiveRoomListDataSource != null) {
                iLiveRoomListDataSource.setCurrentRoomList((ILiveRoomListProvider) null);
            }
            com.bytedance.android.livesdk.chatroom.helper.a.a = null;
        }
    }

    private void g() {
        com.bytedance.android.livesdk.ao.b.gP.setValue(null);
        com.bytedance.android.livesdk.ao.b.gQ.setValue(null);
        com.bytedance.android.livesdk.ao.b.gR.setValue(null);
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onResume() {
        h++;
        super.onResume();
        n();
        this.O = false;
        if (this.u != null) {
            com.bytedance.android.livesdk.slideuptip.b.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), getArguments(), this.z, this.B, this.u);
            this.u = null;
        }
    }

    public boolean onBackPressed() {
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        if (currentFragment == null || !currentFragment.onBackPressed()) {
            return o();
        }
        return true;
    }

    public ILiveRoomPlayFragment getCurrentFragment() {
        LiveVerticalViewPager liveVerticalViewPager;
        com.bytedance.android.livesdk.chatroom.a_.a aVar = this.A;
        if (aVar == null || aVar.getCount() == 0 || (liveVerticalViewPager = this.b) == null) {
            return null;
        }
        return this.A.b(liveVerticalViewPager.getCurrentItem());
    }

    public void setRoomAction(IRoomAction iRoomAction) {
        IRoomAction iRoomAction2 = (IRoomAction) ZeusTransformUtils.wrapperContextForParams(iRoomAction, IRoomAction.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.utils.k.a()) {
            throw new IllegalStateException("DEPRECATED");
        }
        this.f = iRoomAction2;
    }

    public void setRoomEventListener(IRoomEventListener iRoomEventListener) {
        this.g = (IRoomEventListener) ZeusTransformUtils.wrapperContextForParams(iRoomEventListener, IRoomEventListener.class, "com.byted.broadcast.lite");
    }

    public IRoomAction roomAction() {
        return this.f;
    }

    public IRoomEventListener roomEventListener() {
        return this.g;
    }

    public void startRoom(String str) {
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        if (currentFragment == null) {
            return;
        }
        LiveRoomState curState = currentFragment.getCurState();
        if (curState == LiveRoomState.LIVE_STARTED || curState == LiveRoomState.DETACHED) {
            currentFragment.initLogger(currentFragment.getFragment().getArguments());
            Bundle arguments = getArguments();
            if (arguments != null) {
                c(arguments.getString("live.intent.extra.ENTER_LIVE_SOURCE"), h.a(arguments));
                com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
                if (a2 != null) {
                    a2.a("action_type", str);
                }
                if (curState == LiveRoomState.LIVE_STARTED) {
                    return;
                }
            }
        }
        if (this.K) {
            this.K = false;
            n();
            return;
        }
        Bundle arguments2 = currentFragment.getFragment().getArguments();
        if (arguments2 != null && arguments2.getBoolean("enter_from_detail_live")) {
            com.bytedance.android.livesdk.u.b.i a3 = com.bytedance.android.livesdk.u.h.a().a(s.class);
            Bundle a4 = h.a(arguments2);
            if (a4 != null) {
                String string = a4.getString("enter_method");
                if (!TextUtils.isEmpty(string)) {
                    a3.a("enter_method", string);
                }
            }
        }
        if (TextUtils.equals(str, "click")) {
            currentFragment.startRoom();
            return;
        }
        a aVar = this.H;
        if (aVar != null) {
            aVar.a(currentFragment);
        }
    }

    public void stopRoom() {
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.stopRoom();
        }
    }

    public boolean isNestedOutside() {
        return this.j;
    }

    public void setNestedOutside(boolean z) {
        this.j = z;
    }

    private void h() {
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            com.bytedance.android.livesdk.u.j.b().b("ttlive_room_exit", "resetViews cause to hide interaction");
            currentFragment.stopRoom();
        }
        try {
            this.b.setAdapter((PagerAdapter) null);
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveRoomFragment", e.getStackTrace());
        }
        com.bytedance.android.livesdk.chatroom.a_.a aVar = this.A;
        if (aVar != null) {
            aVar.a();
            this.A = null;
        }
        ILiveRoomListProvider iLiveRoomListProvider = this.z;
        if (iLiveRoomListProvider != null) {
            iLiveRoomListProvider.release();
            this.z = null;
        }
        if (this.J != null) {
            this.J = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x0289, code lost:
    
        if (r3.b() != 2) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0451  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        boolean z;
        String str5;
        boolean z2;
        FeedDraw defaultInstance;
        String innerUrl;
        String str6;
        String str7;
        boolean z3;
        int i2;
        IEnterConfigManager.a a2;
        boolean canDraw;
        int i3;
        String str8;
        boolean z4;
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        int i6;
        boolean z7;
        String reqFrom;
        com.bytedance.android.livesdk.u.b.i a3;
        String string;
        String string2;
        Room currentRoom;
        com.bytedance.android.live.core.feed.a.d().a();
        h();
        com.bytedance.android.livesdk.chatroom.helper.a.a(bundle);
        this.ad = false;
        this.ae = false;
        this.af = false;
        this.ac = "";
        String b = (TTLiveSDKContext.getHostService() == null || TTLiveSDKContext.getHostService().g() == null) ? "" : TTLiveSDKContext.getHostService().g().b();
        if (!TextUtils.isEmpty(b) && (currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom()) != null && currentRoom.getOwner() != null && TextUtils.equals(currentRoom.getOwner().getId(), b)) {
            Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_anchor_can_not_jump, "string", "ttlive_live_schema_anchor_can_not_jump"), 0).show();
            this.F = true;
            a(123, getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_schema_anchor_can_not_jump, "string", "ttlive_live_schema_anchor_can_not_jump")));
            a(String.valueOf(b), currentRoom.getId(), "user_is_broadcasting");
            this.f.exitRoom();
            return;
        }
        com.bytedance.android.live.core.c.g.a(a.a.b, g.b.a, "进房成功", bundle.getString("live.intent.extra.EXTRA_ENTER_ROOM_FROM_SCHEMA"), "LiveRoomFragment");
        String string3 = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE");
        String string4 = bundle.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
        if (bundle.containsKey("live.intent.extra.EXTRA_PENETRATE_PARAMS_CLICK")) {
            com.bytedance.android.livesdk.u.h.a().a((HashMap) ZeusTransformUtils.preCheckCast(bundle.getSerializable("live.intent.extra.EXTRA_PENETRATE_PARAMS_CLICK"), HashMap.class, "com.byted.broadcast.lite"));
        }
        this.aa = string4;
        long j2 = bundle.getLong("live.intent.extra.FROM_ROOM_ID", 0L);
        Bundle a4 = h.a(bundle);
        if (a4 != null) {
            this.Z = a4.getLong("live.intent.extra.ENTER_LIVE_TIME", 0L);
            String string5 = a4.getString("enter_from_merge");
            String string6 = a4.getString("enter_method");
            str = "";
            String string7 = a4.getString("ugp_tasktoken", str);
            if (!TextUtils.isEmpty(string7)) {
                com.bytedance.android.live.core.gift.a.d().a(string7);
            }
            str2 = string5;
            str3 = string6;
        } else {
            str = "";
            a4 = new Bundle();
            str2 = string3;
            str3 = str;
        }
        if (bundle.getSerializable("live_effect_ad_log_extra_map") != null) {
            bundle.putBoolean("enter_from_effect_ad", true);
        }
        if (!a4.containsKey("enter_from_merge")) {
            a4.putString("enter_from_merge", getArguments().getString("enter_from_merge", str));
        }
        if (!a4.containsKey("enter_method")) {
            a4.putString("enter_method", getArguments().getString("enter_method", str));
        }
        if (a4.getBoolean("live.intent.extra.IS_MULTI", false)) {
            bundle.putBoolean("live.intent.extra.IS_MULTI", true);
        }
        if (a4.getInt("live.intent.extra.POSITION", 0) != 0) {
            bundle.putInt("live.intent.extra.POSITION", a4.getInt("live.intent.extra.POSITION", 0));
        }
        if (bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) != -1) {
            a4.putInt("live.intent.extra.ENTER_LIVE_ORDER", bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1));
        }
        a4.putString("live_cell_position", bundle.getString("live_cell_position"));
        this.P = a4.getBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM", false);
        if (StringUtils.isEmpty(a4.getString("live.intent.extra.WINDOW_MODE", str))) {
            a4.putString("live.intent.extra.WINDOW_MODE", bundle.getString("live.intent.extra.WINDOW_MODE", str));
        }
        if (a4.containsKey("from_lable")) {
            a4.getString("from_lable", str);
        }
        String string8 = bundle.getString("double_stream_feed_url");
        boolean z8 = !TextUtils.isEmpty(string8);
        if (TextUtils.isEmpty(bundle.getString("anchor_id"))) {
            str4 = string8;
        } else {
            str4 = string8;
            a4.putString("anchor_id", bundle.getString("anchor_id"));
        }
        if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.REQUEST_ID", str))) {
            a4.putString("request_id", bundle.getString("live.intent.extra.REQUEST_ID", str));
        }
        if ("homepage_follow".equals(str2) && ("live_cell_cover".equals(str3) || TextUtils.equals("live_cell", str3))) {
            j = j2;
            z = true;
        } else {
            j = j2;
            z = false;
        }
        boolean z9 = "homepage_hot".equals(str2) && "live_cell".equals(str3);
        if ("general_search".equals(str2) && "drawer_cover".equals(str3)) {
            str5 = string4;
            z2 = true;
        } else {
            str5 = string4;
            z2 = false;
        }
        boolean z10 = "live_challenge".equals(str2) && "live_cell".equals(str3);
        com.bytedance.android.live.j.a.b bVar = (com.bytedance.android.live.j.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.j.a.b.class), com.bytedance.android.live.j.a.b.class, "com.byted.broadcast.lite");
        if (!bundle.getBoolean("live.intent.extra.FORCE_NO_RECOMMEND_DRAW", false) && !z10) {
            if (!z2 || bVar == null || !bVar.a()) {
            }
            if (r.c(bundle)) {
                bundle.putBoolean("live.intent.extra.IS_MULTI", false);
            } else {
                String b2 = r.b(bundle);
                if (!StringUtils.isEmpty(b2)) {
                    innerUrl = b2;
                    str6 = innerUrl;
                    str7 = null;
                    z3 = true;
                } else if (z8) {
                    z3 = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DOUBLE_STEAM_INNER_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0;
                    str6 = b2;
                    innerUrl = str4;
                    str7 = null;
                } else {
                    if (z) {
                        if (LiveConfigSettingKeys.LIVE_FOLLOW_DRAW_URL.getValue() == null) {
                            innerUrl = FeedDraw.defaultInstance(((IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite")).getHostDomain()).getUrl();
                        } else {
                            innerUrl = ((FeedDraw) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FOLLOW_DRAW_URL.getValue(), FeedDraw.class, "com.byted.broadcast.lite")).getUrl();
                        }
                        z3 = !TextUtils.isEmpty(innerUrl);
                        str6 = b2;
                        str7 = null;
                        i2 = 1;
                    } else if (z9) {
                        innerUrl = LiveConfigSettingKeys.LIVE_RECOMMEND_DRAW_URL.getValue() != null ? ((FeedDraw) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RECOMMEND_DRAW_URL.getValue(), FeedDraw.class, "com.byted.broadcast.lite")).getUrl() : str4;
                        z3 = !TextUtils.isEmpty(innerUrl);
                        str6 = b2;
                        str7 = null;
                        i2 = -1;
                    } else {
                        LiveInnerUrl a5 = LiveInnerUrl.INSTANCE.a(str2, str3);
                        if (a5 != null && !TextUtils.isEmpty(a5.getInnerUrl())) {
                            String innerUrl2 = a5.getInnerUrl();
                            str6 = b2;
                            z3 = true;
                            i2 = 2;
                            str7 = a5.getReqFrom();
                            innerUrl = innerUrl2;
                        } else if (a4.getBoolean("live.intent.extra.CURRENT_ROOM_IS_DRAW", false) && !TextUtils.isEmpty(a4.getString("live.intent.extra.CURRENT_ROOM_INNER_URL", str))) {
                            innerUrl = a4.getString("live.intent.extra.CURRENT_ROOM_INNER_URL");
                            str6 = b2;
                            i2 = a4.getInt("live.intent.extra.CURRENT_ROOM_DRAW_TYPE", -1);
                            str7 = null;
                            z3 = true;
                        } else {
                            if (LiveConfigSettingKeys.LIVE_FEED_DRAW.getValue() != null) {
                                defaultInstance = (FeedDraw) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_DRAW.getValue(), FeedDraw.class, "com.byted.broadcast.lite");
                            } else {
                                defaultInstance = FeedDraw.defaultInstance(((IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite")).getHostDomain());
                            }
                            innerUrl = defaultInstance.getInnerUrl(FeedDraw.conventRequestFrom(str2, str3, a4));
                            str6 = b2;
                            str7 = null;
                            z3 = false;
                            i2 = 2;
                        }
                    }
                    a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
                    if (a2 != null && a2.getC()) {
                        innerUrl = ChannelIdUtils.a(innerUrl, !a2.getS() ? "165001" : "164001");
                    }
                    if (a4.containsKey("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW")) {
                        innerUrl = a4.getString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW");
                    } else {
                        if (com.bytedance.android.live.core.feed.c.a()) {
                            LiveFeedDynamic a6 = com.bytedance.android.live.core.feed.c.a(str2, str3, com.bytedance.android.live.core.feed.g.b);
                            String liveFeedUrl = a6.getLiveFeedUrl();
                            canDraw = a6.getCanDraw();
                            innerUrl = liveFeedUrl;
                            this.X = !canDraw ? i2 : -1;
                            a4.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", canDraw);
                            a4.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", this.X);
                            a4.putString("live.intent.extra.PRE_ROOM_INNER_URL", innerUrl);
                            this.B = false;
                            boolean z11 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
                            i3 = bundle.getInt("live.intent.extra.POSITION", 0);
                            if (i3 < 0) {
                                i3 = 0;
                            }
                            long[] longArray = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                            boolean[] booleanArray = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
                            int i7 = i3;
                            if (!this.P && com.bytedance.android.livesdk.chatroom.helper.a.a != null) {
                                this.z = com.bytedance.android.livesdk.chatroom.helper.a.a;
                                str8 = str6;
                                z4 = canDraw;
                            } else {
                                if (canDraw) {
                                    str8 = str6;
                                    z4 = canDraw;
                                    if (z11) {
                                        this.z = this.e.getLiveRoomListProvider();
                                    } else {
                                        if (longArray != null && longArray.length >= 1) {
                                            if (w.a(str3) && !w.a(r.d(getArguments()), longArray)) {
                                                this.z = new com.bytedance.android.livesdk.list.a(bundle);
                                                z5 = false;
                                                a(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                            } else {
                                                long j3 = bundle.getLong("live.intent.extra.ROOM_ID");
                                                boolean z12 = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
                                                if (booleanArray != null && longArray.length == booleanArray.length) {
                                                    for (int i8 = 0; i8 < longArray.length; i8++) {
                                                        if (longArray[i8] == j3 && z12 == booleanArray[i8]) {
                                                            i4 = i8;
                                                            break;
                                                        }
                                                    }
                                                    i4 = i7;
                                                    this.z = new MultiRoomIdListProvider(getLifecycle(), longArray, booleanArray, bundle);
                                                    a(longArray);
                                                    i5 = i4;
                                                    z6 = true;
                                                } else {
                                                    for (int i9 = 0; i9 < longArray.length; i9++) {
                                                        if (longArray[i9] == j3) {
                                                            i4 = i9;
                                                            break;
                                                        }
                                                    }
                                                    i4 = i7;
                                                    this.z = new MultiRoomIdListProvider(getLifecycle(), longArray, booleanArray, bundle);
                                                    a(longArray);
                                                    i5 = i4;
                                                    z6 = true;
                                                }
                                                RoomPreloadDataSource.getInstance().reset();
                                                this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                                                this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                                                a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                                                if (a3 != null) {
                                                }
                                                c(string3, a4);
                                                if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                                                    a4.putString("ecom_live_params", string2);
                                                }
                                                string = a4.getString("live_auth_extra_info", str);
                                                if (!TextUtils.isEmpty(string)) {
                                                }
                                                a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                                            }
                                        } else {
                                            this.z = new com.bytedance.android.livesdk.list.a(bundle);
                                            z5 = false;
                                            a(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                        }
                                        z6 = z11;
                                        i5 = i7;
                                        RoomPreloadDataSource.getInstance().reset();
                                        this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                                        this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                                        a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                                        if (a3 != null) {
                                        }
                                        c(string3, a4);
                                        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                                        }
                                        string = a4.getString("live_auth_extra_info", str);
                                        if (!TextUtils.isEmpty(string)) {
                                        }
                                        a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                                    }
                                } else {
                                    z4 = canDraw;
                                    str8 = str6;
                                    if ((bundle.getBoolean("enter_from_live_follow", false) && longArray != null && longArray.length > 0) || (w.a(str3) && w.a(r.d(getArguments()), longArray))) {
                                        long j4 = bundle.getLong("live.intent.extra.ROOM_ID");
                                        boolean z13 = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
                                        if (booleanArray != null && longArray.length == booleanArray.length) {
                                            i6 = 0;
                                            while (i6 < longArray.length) {
                                                if (longArray[i6] == j4 && z13 == booleanArray[i6]) {
                                                    break;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                            i6 = i7;
                                            this.z = new MultiRoomIdListProvider(getLifecycle(), longArray, booleanArray, bundle);
                                            a(longArray);
                                            z7 = z11;
                                        } else {
                                            for (int i10 = 0; i10 < longArray.length; i10++) {
                                                if (longArray[i10] == j4) {
                                                    i6 = i10;
                                                    break;
                                                }
                                            }
                                            i6 = i7;
                                            this.z = new MultiRoomIdListProvider(getLifecycle(), longArray, booleanArray, bundle);
                                            a(longArray);
                                            z7 = z11;
                                        }
                                        RoomPreloadDataSource.getInstance().reset();
                                        this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                                        this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                                        a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                                        if (a3 != null) {
                                            a3.a("from_user_id");
                                            String string9 = bundle.getString("share_user_id", null);
                                            if (!TextUtils.isEmpty(string9)) {
                                                a3.a("from_user_id", string9);
                                            }
                                        }
                                        c(string3, a4);
                                        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (string2 = bundle.getString("ecom_live_params", null)) != null && string2.length() > 0) {
                                            a4.putString("ecom_live_params", string2);
                                        }
                                        string = a4.getString("live_auth_extra_info", str);
                                        if (!TextUtils.isEmpty(string)) {
                                            bundle.putString("live_auth_extra_info", string);
                                        }
                                        a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                        this.z = new DrawRoomListProvider(bundle, innerUrl, str7);
                                    } else {
                                        String str9 = z8 ? "draw" : str;
                                        if ("drawer_cover".equals(str3) && TextUtils.isEmpty(str9)) {
                                            if (!TextUtils.isEmpty(a4.getString("drawer_inner_req_from"))) {
                                                reqFrom = a4.getString("drawer_inner_req_from");
                                            } else {
                                                reqFrom = e.a().getReqFrom();
                                            }
                                            str9 = TextUtils.isEmpty(reqFrom) ? str : reqFrom + "_draw";
                                        }
                                        this.z = new DrawRoomListProvider(bundle, innerUrl, str9);
                                    }
                                    i6 = i7;
                                    z7 = true;
                                    z6 = z7;
                                    i5 = i6;
                                }
                                z5 = false;
                                RoomPreloadDataSource.getInstance().reset();
                                this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                                this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                                a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                                if (a3 != null) {
                                }
                                c(string3, a4);
                                if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                                }
                                string = a4.getString("live_auth_extra_info", str);
                                if (!TextUtils.isEmpty(string)) {
                                }
                                a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                            }
                            z5 = false;
                            z6 = z11;
                            i5 = i7;
                            RoomPreloadDataSource.getInstance().reset();
                            this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                            this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                            a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                            if (a3 != null) {
                            }
                            c(string3, a4);
                            if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            }
                            string = a4.getString("live_auth_extra_info", str);
                            if (!TextUtils.isEmpty(string)) {
                            }
                            a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                        }
                        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_URL_USE_NEW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            innerUrl = com.bytedance.android.live.core.feed.e.a(innerUrl, str2, str3);
                        }
                    }
                    canDraw = z3;
                    this.X = !canDraw ? i2 : -1;
                    a4.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", canDraw);
                    a4.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", this.X);
                    a4.putString("live.intent.extra.PRE_ROOM_INNER_URL", innerUrl);
                    this.B = false;
                    boolean z112 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
                    i3 = bundle.getInt("live.intent.extra.POSITION", 0);
                    if (i3 < 0) {
                    }
                    long[] longArray2 = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                    boolean[] booleanArray2 = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
                    int i72 = i3;
                    if (!this.P) {
                    }
                    if (canDraw) {
                    }
                    z5 = false;
                    RoomPreloadDataSource.getInstance().reset();
                    this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                    this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                    a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                    if (a3 != null) {
                    }
                    c(string3, a4);
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    }
                    string = a4.getString("live_auth_extra_info", str);
                    if (!TextUtils.isEmpty(string)) {
                    }
                    a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
                }
                i2 = 0;
                a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
                if (a2 != null) {
                    innerUrl = ChannelIdUtils.a(innerUrl, !a2.getS() ? "165001" : "164001");
                }
                if (a4.containsKey("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW")) {
                }
                canDraw = z3;
                this.X = !canDraw ? i2 : -1;
                a4.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", canDraw);
                a4.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", this.X);
                a4.putString("live.intent.extra.PRE_ROOM_INNER_URL", innerUrl);
                this.B = false;
                boolean z1122 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
                i3 = bundle.getInt("live.intent.extra.POSITION", 0);
                if (i3 < 0) {
                }
                long[] longArray22 = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                boolean[] booleanArray22 = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
                int i722 = i3;
                if (!this.P) {
                }
                if (canDraw) {
                }
                z5 = false;
                RoomPreloadDataSource.getInstance().reset();
                this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
                this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
                a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
                if (a3 != null) {
                }
                c(string3, a4);
                if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                }
                string = a4.getString("live_auth_extra_info", str);
                if (!TextUtils.isEmpty(string)) {
                }
                a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
            }
        }
        str6 = str;
        innerUrl = str4;
        str7 = null;
        z3 = false;
        i2 = -1;
        a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        if (a2 != null) {
        }
        if (a4.containsKey("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW")) {
        }
        canDraw = z3;
        this.X = !canDraw ? i2 : -1;
        a4.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", canDraw);
        a4.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", this.X);
        a4.putString("live.intent.extra.PRE_ROOM_INNER_URL", innerUrl);
        this.B = false;
        boolean z11222 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
        i3 = bundle.getInt("live.intent.extra.POSITION", 0);
        if (i3 < 0) {
        }
        long[] longArray222 = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
        boolean[] booleanArray222 = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
        int i7222 = i3;
        if (!this.P) {
        }
        if (canDraw) {
        }
        z5 = false;
        RoomPreloadDataSource.getInstance().reset();
        this.K = bundle.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", z5);
        this.L = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", z5);
        a3 = com.bytedance.android.livesdk.u.h.a().a(p.class);
        if (a3 != null) {
        }
        c(string3, a4);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DISABLE_FIRST_ECOM_TO_DRAW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
        }
        string = a4.getString("live_auth_extra_info", str);
        if (!TextUtils.isEmpty(string)) {
        }
        a(i5, z6, string3, str5, j, false, str2, str3, a4, str8, z4, false);
    }

    private void a(long... jArr) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            Room room = RoomPreloadDataSource.getInstance().getRoom(j);
            if (room != null) {
                arrayList.add(room);
            }
        }
        if (Lists.isEmpty(arrayList)) {
            return;
        }
        this.z.addPreloadRooms(arrayList);
        this.e.setCurrentRoomList(this.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x035d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(String str, Bundle bundle) {
        long j;
        String str2;
        String str3;
        String str4;
        String str5;
        g(getArguments());
        if (bundle != null) {
            com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
            if (a2 != null) {
                a2.a("source");
                a2.a("enter_from");
                a2.a("enter_from_merge");
                a2.a("video_id");
                a2.a("superior_page_from");
                a2.a("push_type");
                a2.a("instation_push_type");
                a2.a("from_room_id");
                a2.a("enter_method");
                a2.a("top_message_type");
                a2.a("card_id");
                a2.a("card_position");
                a2.a("is_other_channel");
                a2.a("search_id");
                a2.a("search_type");
                a2.a("drawer_page");
                a2.a("enter_type");
                a2.a("anchor_type");
                a2.a("live_reason");
                a2.a("video_point_type");
                if (bundle.containsKey("video_point_type")) {
                    str2 = "card_id";
                    a2.a("video_point_type", bundle.getString("video_point_type"));
                } else {
                    str2 = "card_id";
                }
                if (bundle.containsKey("enter_method")) {
                    String string = bundle.getString("enter_method", "");
                    a2.a("enter_method", string);
                    if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                        if (!TextUtils.equals(com.bytedance.android.livesdk.chatroom.a_.a(getArguments()), "jump_source_room_back")) {
                            ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).b(string);
                        } else {
                            ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).b("");
                        }
                    }
                } else if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                    ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).b("");
                }
                if (bundle.containsKey("match_type")) {
                    String string2 = bundle.getString("match_type", "");
                    if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                        ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).c(string2);
                    }
                } else if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                    ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).c("");
                }
                if (bundle.containsKey("enter_from_merge")) {
                    a2.a("enter_from_merge", bundle.getString("enter_from_merge", ""));
                }
                if (bundle.containsKey("source")) {
                    String string3 = bundle.getString("source", "");
                    bundle.remove("source");
                    a2.a("source", String.valueOf(string3));
                }
                a2.a("enter_from", str);
                if (bundle.containsKey("enter_from")) {
                    a2.a("enter_from", bundle.getString("enter_from", ""));
                }
                j = 0;
                if (bundle.containsKey("from_room_id")) {
                    long j2 = bundle.getLong("from_room_id", 0L);
                    bundle.remove("from_room_id");
                    a2.a("from_room_id", String.valueOf(j2));
                }
                if (bundle.containsKey("video_id")) {
                    long j3 = bundle.getLong("video_id", 0L);
                    String valueOf = String.valueOf(j3);
                    if (j3 == 0) {
                        valueOf = bundle.getString("video_id");
                    }
                    bundle.remove("video_id");
                    a2.a("video_id", valueOf);
                }
                if (bundle.containsKey("superior_page_from")) {
                    String string4 = bundle.getString("superior_page_from", "");
                    bundle.remove("superior_page_from");
                    a2.a("superior_page_from", string4);
                }
                if (bundle.containsKey("push_type")) {
                    String string5 = bundle.getString("push_type", "");
                    bundle.remove("push_type");
                    a2.a("push_type", string5);
                }
                if (bundle.containsKey("instation_push_type")) {
                    int i2 = bundle.getInt("instation_push_type", 0);
                    bundle.remove("instation_push_type");
                    a2.a("instation_push_type", String.valueOf(i2));
                }
                if (bundle.containsKey("top_message_type")) {
                    String string6 = bundle.getString("top_message_type", "");
                    bundle.remove("top_message_type");
                    a2.a("top_message_type", string6);
                }
                if (bundle.containsKey("previous_enter_from_merge") && !a2.a().containsKey("previous_enter_from_merge")) {
                    String string7 = bundle.getString("previous_enter_from_merge");
                    bundle.remove("previous_enter_from_merge");
                    a2.a("previous_enter_from_merge", string7);
                }
                if (bundle.containsKey("previous_enter_method") && !a2.a().containsKey("previous_enter_method")) {
                    String string8 = bundle.getString("previous_enter_method");
                    bundle.remove("previous_enter_method");
                    a2.a("previous_enter_method", string8);
                }
                if (bundle.containsKey("gd_label")) {
                    a2.a("gd_label", bundle.getString("gd_label", ""));
                }
                String str6 = str2;
                if (bundle.containsKey(str6)) {
                    a2.a(str6, bundle.getString(str6));
                }
                if (bundle.containsKey("card_position")) {
                    a2.a("card_position", bundle.getString("card_position"));
                }
                if (bundle.containsKey("live_reason")) {
                    a2.a("live_reason", bundle.getString("live_reason", ""));
                }
                if (bundle.containsKey("challenge_page")) {
                    a2.a("challenge_page", bundle.getString("challenge_page"));
                }
                if (bundle.containsKey("tag_id")) {
                    a2.a("tag_id", bundle.getString("tag_id"));
                }
                if (bundle.containsKey("hotspot_title")) {
                    a2.a("hotspot_title", bundle.getString("hotspot_title"));
                }
                if (getArguments() != null && getArguments().containsKey("search_type")) {
                    a2.a("search_type", getArguments().getString("search_type"));
                }
                if (getArguments() == null || !getArguments().getBoolean("enter_from_effect_ad", false)) {
                    str3 = "is_other_channel";
                } else {
                    str3 = "is_other_channel";
                    a2.a(str3, "effective_ad");
                }
                if (getArguments() != null && getArguments().getBoolean("enter_from_dou_plus", false)) {
                    a2.a(str3, "dou_plus");
                }
                if (PangleAdLogger.a.a().a(getArguments() != null ? getArguments().getLong("live.intent.extra.ROOM_ID") : 0L)) {
                    getArguments().putString(str3, "union_ad");
                    g(getArguments());
                }
                if (getArguments() != null) {
                    str4 = "enter_type";
                    if (getArguments().containsKey(str4)) {
                        a2.a(str4, getArguments().getString(str4));
                        if (getArguments() == null) {
                            str5 = "anchor_type";
                            if (getArguments().containsKey(str5)) {
                                a2.a(str5, getArguments().getString(str5));
                                if (bundle.containsKey("drawer_page")) {
                                    a2.a("drawer_page", bundle.getString("drawer_page", ""));
                                }
                            }
                        } else {
                            str5 = "anchor_type";
                        }
                        if (bundle.containsKey(str5)) {
                            a2.a(str5, bundle.getString(str5));
                        }
                        if (bundle.containsKey("drawer_page")) {
                        }
                    }
                } else {
                    str4 = "enter_type";
                }
                if (bundle.containsKey(str4)) {
                    a2.a(str4, bundle.getString(str4));
                }
                if (getArguments() == null) {
                }
                if (bundle.containsKey(str5)) {
                }
                if (bundle.containsKey("drawer_page")) {
                }
            } else {
                j = 0;
            }
            com.bytedance.android.livesdk.u.b.i a3 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.m.class);
            if (a3 != null) {
                a3.a("order");
                a3.a("is_auto_play");
                a3.a("first_request_page");
                if (bundle.containsKey("live.intent.extra.LIVE_END_ORDER")) {
                    String string9 = bundle.getString("live.intent.extra.LIVE_END_ORDER", "");
                    bundle.remove("live.intent.extra.LIVE_END_ORDER");
                    a3.a("order", string9);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_IS_AUTO_PLAY")) {
                    String string10 = bundle.getString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", "");
                    bundle.remove("live.intent.extra.LIVE_END_IS_AUTO_PLAY");
                    a3.a("is_auto_play", string10);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE")) {
                    String string11 = bundle.getString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "");
                    bundle.remove("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE");
                    a3.a("first_request_page", string11);
                }
            }
            com.bytedance.android.livesdk.u.b.i a4 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.k.class);
            if (ZeusTransformUtils.instanceOf(a4, com.bytedance.android.livesdk.u.b.m.class)) {
                ((com.bytedance.android.livesdk.u.b.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.u.b.m.class, "com.byted.broadcast.lite")).a(getArguments() != null ? getArguments().getLong("live.intent.extra.ROOM_ID") : j);
            }
            com.bytedance.android.livesdk.u.b.i a5 = com.bytedance.android.livesdk.u.h.a().a(o.class);
            if (a5 != null) {
                o oVar = new o();
                long[] longArray = bundle.getLongArray("live_drawer_search_room_id");
                if (longArray != null && longArray.length > 0) {
                    String[] stringArray = bundle.getStringArray("live_drawer_search_id");
                    if (bundle.containsKey("live_drawer_search_id")) {
                        bundle.remove("live_drawer_search_id");
                    }
                    String[] stringArray2 = bundle.getStringArray("live_drawer_search_result_id");
                    if (bundle.containsKey("live_drawer_search_result_id")) {
                        bundle.remove("live_drawer_search_result_id");
                    }
                    int i3 = 0;
                    while (i3 < longArray.length) {
                        String str7 = (stringArray == null || i3 >= stringArray.length) ? "" : stringArray[i3];
                        String str8 = (stringArray2 == null || i3 >= stringArray2.length) ? "" : stringArray2[i3];
                        oVar.c().put(Long.valueOf(longArray[i3]), str7);
                        oVar.b().put(Long.valueOf(longArray[i3]), str8);
                        i3++;
                    }
                } else {
                    a5.a().clear();
                }
                a5.a(oVar);
            }
            com.bytedance.android.livesdk.u.b.i a6 = com.bytedance.android.livesdk.u.h.a().a(s.class);
            if (a6 != null) {
                a6.a("from_room_id", String.valueOf(getArguments() != null ? getArguments().getLong("live.intent.extra.ROOM_ID") : j));
            }
        }
        if (getArguments() == null || !getArguments().containsKey("sort_type")) {
            return;
        }
        com.bytedance.android.livesdk.u.g.a().a(getArguments().getLong("live.intent.extra.ROOM_ID"), "sort_type", getArguments().getString("sort_type"));
        getArguments().remove("sort_type");
    }

    private void a(int i2, boolean z, final String str, final String str2, final long j, boolean z2, final String str3, String str4, final Bundle bundle, String str5, boolean z3, boolean z4) {
        ILiveRoomListProvider iLiveRoomListProvider;
        if (this.z == null) {
            a(124, "list provider is null");
            a("", 0L, "room_list_provider_error");
            this.f.exitRoom();
            return;
        }
        if ("live_timing_task".equals(str3) && getArguments().getInt("campaign_task_timer_interval") >= 1) {
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getLifecycle().addObserver(new RoomWatchTimer(getArguments().getInt("campaign_task_timer_interval"), getArguments().getInt("campaign_task_timer_left_times"), getArguments().getString("campaign_task_token")));
        }
        this.A = new com.bytedance.android.livesdk.chatroom.a_.a(this, getChildFragmentManager(), this.z, this.b, str, bundle, str3, str5, str4, i2) { // from class: com.bytedance.android.livesdk.chatroom.g_.8
            final /* synthetic */ String a;
            final /* synthetic */ Bundle b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ g g;

            {
                ILiveRoomList iLiveRoomList = (ILiveRoomList) ZeusTransformUtils.wrapperContextForParams(r5, ILiveRoomList.class, "com.byted.broadcast.lite");
                this.g = this;
                this.a = str;
                this.b = bundle;
                this.c = str3;
                this.d = str5;
                this.e = str4;
                this.f = i2;
            }

            @Override // com.bytedance.android.livesdk.chatroom.a_.a
            public Object instantiateItem(ViewGroup viewGroup, int i3) {
                long currentTimeMillis = System.currentTimeMillis();
                ILiveRoomPlayFragment iLiveRoomPlayFragment = (ILiveRoomPlayFragment) ZeusTransformUtils.preCheckCast(super.instantiateItem(viewGroup, i3), ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
                iLiveRoomPlayFragment.setLiveRoomListener(this.g);
                if (iLiveRoomPlayFragment.getFragment() != null) {
                    iLiveRoomPlayFragment.getFragment().getArguments().putString("live.intent.extra.ENTER_LIVE_SOURCE", this.a);
                    iLiveRoomPlayFragment.getFragment().getArguments().putString("enter_from", this.b.getString("enter_from"));
                    iLiveRoomPlayFragment.getFragment().getArguments().putString("enter_from_merge", this.c);
                    iLiveRoomPlayFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.d);
                    iLiveRoomPlayFragment.getFragment().getArguments().putString("enter_method", this.e);
                    iLiveRoomPlayFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", currentTimeMillis);
                    if (this.g.J()) {
                        iLiveRoomPlayFragment.getFragment().getArguments().putString("scene_id", "1005");
                    }
                    if (this.f == i3) {
                        iLiveRoomPlayFragment.getFragment().getArguments().putBoolean("first_enter_room", true);
                    }
                    h.a(iLiveRoomPlayFragment.getFragment().getArguments(), this.b);
                    iLiveRoomPlayFragment.setScrollStatusObservable(this.g.T);
                    iLiveRoomPlayFragment.setRefreshStatusObservable(this.g.S);
                    int i4 = this.g.getArguments().getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", -1);
                    if (i4 == -1) {
                        aq.b = false;
                    } else {
                        aq.b = true;
                        iLiveRoomPlayFragment.getFragment().getArguments().putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", i4);
                    }
                }
                return iLiveRoomPlayFragment;
            }

            public void notifyDataSetChanged() {
                super.notifyDataSetChanged();
                this.g.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnonymousClass8.this.g.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnonymousClass8.this.g.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).isFinishing()) {
                            return;
                        }
                        if (AnonymousClass8.this.g.getCurrentFragment() != null && AnonymousClass8.this.g.H != null) {
                            AnonymousClass8.this.g.H.onPageSelected(AnonymousClass8.this.g.b.getCurrentItem());
                        }
                        AnonymousClass8.this.g.j();
                    }
                });
                if (this.g.v != null) {
                    com.bytedance.android.livesdk.slideuptip.b.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.g.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.g.z, this.g.B, this.g.v);
                    g.a(this.g, (b.a) null);
                }
            }
        };
        this.b.setOffscreenPageLimit(1);
        try {
            this.b.setAdapter(this.A);
        } catch (Exception unused) {
        }
        this.ag = i2;
        this.b.a(i2, false);
        a aVar = new a(str);
        this.H = aVar;
        this.b.setOnPageChangeListener(aVar);
        if (z || ((iLiveRoomListProvider = this.z) != null && iLiveRoomListProvider.size() > 1)) {
            com.bytedance.android.livesdk.aa.g a2 = com.bytedance.android.livesdk.aa.f.a(this.d, this.b);
            this.I = a2;
            final View b = a2.b();
            if (this.a) {
                UIUtils.setViewVisibility(b, 8);
            }
            com.bytedance.android.livesdk.aa.a aVar2 = this.I;
            if (aVar2 != null) {
                aVar2.a(new com.bytedance.android.livesdk.aa.c() { // from class: com.bytedance.android.livesdk.chatroom.g_.9
                    @Override // com.bytedance.android.livesdk.aa.c
                    public void a(com.bytedance.android.livesdk.aa.a aVar3, int i3, float f) {
                        UIUtils.setViewVisibility(b, 0);
                    }

                    @Override // com.bytedance.android.livesdk.aa.c
                    public void a() {
                        com.bytedance.android.livesdk.u.h.a().a("end", new Object[]{new s(), Room.class});
                    }
                });
                this.I.a(true);
            }
            this.b.bringToFront();
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.bringToFront();
            }
        }
        this.E = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$yif5uD_Ba-D5SZTjciqDrduZ9dw
            @Override // java.lang.Runnable
            public final void run() {
                g.this.a(str2, bundle, str3, str, j);
            }
        };
        n();
        B();
        this.b.setOverScrollListener(new LiveVerticalViewPager.f() { // from class: com.bytedance.android.livesdk.chatroom.g_.10
            private long b = 0;

            public void a() {
                com.bytedance.android.livesdk.u.h.a().a("top", new Object[]{new s(), Room.class});
            }

            public void b() {
                if (System.currentTimeMillis() - this.b <= 2500) {
                    return;
                }
                this.b = System.currentTimeMillis();
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), g.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_swipe_room_no_more_below_tips, "string", "ttlive_swipe_room_no_more_below_tips")));
                }
                g.this.i();
            }
        });
        this.J = new AutoPageChangeManager(this, this.b, this.A);
        a(str3, str4, z3);
        if (((LiveSlideThresholdSecondPart) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_SLIDE_THRESHOLD_SECOND_PART_SETTING.getValue(), LiveSlideThresholdSecondPart.class, "com.byted.broadcast.lite")).openSlideUpDistanceTest) {
            this.b.e();
        }
        if (((LiveSlideThresholdSecondPart) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_SLIDE_THRESHOLD_SECOND_PART_SETTING.getValue(), LiveSlideThresholdSecondPart.class, "com.byted.broadcast.lite")).openSlideUpAngleTest) {
            this.b.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Bundle bundle, String str2, String str3, long j) {
        String str4;
        String str5;
        boolean z;
        boolean z2;
        String str6;
        Bundle bundle2;
        String str7;
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.getFragment() != null) {
            this.E = null;
            a aVar = this.H;
            if (aVar == null) {
                com.bytedance.android.livesdk.u.j.b().c("LiveRoomFragment", "mPageChangeListener is null !");
                return;
            }
            a.a(aVar, currentFragment);
            D();
            if (getArguments() != null && currentFragment.getFragment().getArguments() != null) {
                String string = getArguments().getString("data_live_effect_ad_log_extra_string");
                if (!TextUtils.isEmpty(string)) {
                    b(string, currentFragment.getFragment().getArguments());
                }
            }
            String string2 = getArguments().getString("live.intent.extra.ENTER_TYPE", r.a(getArguments()) ? "draw" : "click");
            currentFragment.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", string2);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.PAGE_DELAY_TYPE", str);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_FEED_STYLE", this.aa);
            String string3 = getArguments().getString("enter_from_merge_recommend", "");
            Bundle a2 = h.a(getArguments());
            if (TextUtils.isEmpty(string3) && a2 != null) {
                string3 = a2.getString("enter_from_merge_recommend", "");
            }
            String string4 = getArguments().getString("live_ad_to_ecom_json", "");
            if (!TextUtils.isEmpty(string4)) {
                currentFragment.getFragment().getArguments().putString("live_ad_to_ecom_json", string4);
            }
            h(currentFragment.getFragment().getArguments());
            long j2 = getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", 0L);
            String string5 = getArguments().getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "");
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", j2);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", string5);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_END", System.currentTimeMillis());
            if (a2 != null) {
                String string6 = a2.getString("live_reason", "");
                if (!TextUtils.isEmpty(string6)) {
                    if (a2 != null) {
                        a2.putString("live_reason", string6);
                    } else {
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("live_reason", string6);
                        h.a(currentFragment.getFragment().getArguments(), bundle3);
                    }
                }
            }
            long j3 = getArguments().getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", 0L);
            String string7 = getArguments().getString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "");
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", j3);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_PREVIEW_ENTER_ROOM_STAR_TIME", j3);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", string7);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_INNER_TIME", this.ab);
            currentFragment.getFragment().getArguments().putString("enter_from_merge_recommend", string3);
            AutoPageChangeManager autoPageChangeManager = this.J;
            if (autoPageChangeManager != null) {
                autoPageChangeManager.a(true);
            }
            currentFragment.startRoom();
            boolean z3 = bundle != null && bundle.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false);
            boolean z4 = bundle != null && bundle.getBoolean("live.intent.extra.EXTRA_LIVE_ENTER_NEED_LOG_SHOW", false);
            boolean equals = "live_treasure_box_task".equals(str2);
            if (z4 || TextUtils.equals(string2, "draw") || z3 || TextUtils.equals(str2, "ad_union") || equals) {
                str4 = string2;
                str5 = "com.byted.broadcast.lite";
                z = equals;
                a(str3, string2, currentFragment, currentFragment.getFragment().getArguments(), 0);
                z2 = true;
            } else {
                com.bytedance.android.livesdk.u.b.i a3 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.t.class);
                if (ZeusTransformUtils.instanceOf(a3, u.class)) {
                    ((u) ZeusTransformUtils.preCheckCast(a3, u.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.u.c.t(0, this.r));
                }
                str4 = string2;
                str5 = "com.byted.broadcast.lite";
                z = equals;
                z2 = false;
            }
            if ("live_treasure_box_task".equals(str2)) {
                com.bytedance.android.livesdk.u.j.b().a("tqh_coin_task", "setup: needLogShow=" + z4 + "; firstEnterType=" + str4 + "; isFromBack=" + z3 + "; enterMerge=" + str2 + "; realEnterLog=" + z2 + "; enterFromLiteCoinTask=" + z);
            }
            if (currentFragment.getCurState() == null || currentFragment.getCurState() == LiveRoomState.IDLE) {
                Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), str5), Context.class, str5), ZeusTransformUtils.mapRes(R.string.ttlive_live_enter_failed, "string", "ttlive_live_enter_failed"), 0).show();
                a("", 0L, "init_state_invalid");
                this.f.exitRoom();
            }
            if (DrawerGuideUtils.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), str5), Context.class, str5))) {
                v();
            }
            if (DrawerGuideUtils.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), str5), Context.class, str5))) {
                Disposable disposable = this.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.k = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(DrawerGuideUtils.a.j(), TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY))), y.class, str5)).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$bBKKIaOQ9wB2GjhQyJQHKV7_464
                    public final void accept(Object obj) {
                        g.this.J((g) obj);
                    }
                }, com.bytedance.android.live.core.rxutils.j.b());
            }
            if (bundle != null) {
                Bundle bundle4 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1");
                if (bundle4 != null) {
                    str7 = bundle4.getString("live.intent.extra.ENTER_LIVE_SOURCE_V1", str3);
                    bundle4.remove("live.intent.extra.ENTER_LIVE_SOURCE_V1");
                } else {
                    str7 = str3;
                }
                bundle2 = bundle4;
                str6 = str7;
            } else {
                str6 = str3;
                bundle2 = null;
            }
            com.bytedance.android.livesdk.u.b.i a4 = com.bytedance.android.livesdk.u.h.a().a(s.class);
            if (a4 != null) {
                a4.a("action_type", str4);
            }
            a(str6, j, str4, currentFragment.getFragment().getArguments(), bundle2);
            l();
        }
        if (this.B) {
            return;
        }
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(g gVar) throws Exception {
        if (DrawerGuideUtils.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            v();
        }
    }

    private void a(String str, String str2, boolean z) {
        com.bytedance.android.livesdk.u.j.b().a("LiveRoomFragment", String.format("pullToRefresh disabled. enterMerge: %s, enterMethod: %s, isDraw: %s", str, str2, String.valueOf(z)));
        this.ah.setEnabled(this.ai);
    }

    private void b(boolean z) {
        LiveVerticalViewPager liveVerticalViewPager;
        LiveSwipeRefreshLayout liveSwipeRefreshLayout = this.ah;
        if (liveSwipeRefreshLayout == null) {
            return;
        }
        boolean z2 = false;
        if (z) {
            liveSwipeRefreshLayout.setEnabled(false);
            return;
        }
        if (this.ai && (liveVerticalViewPager = this.b) != null && liveVerticalViewPager.getCurrentItem() == 0) {
            z2 = true;
        }
        liveSwipeRefreshLayout.setEnabled(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_draw_load_to_bottom", new Object[]{new s(), new v(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.bytedance.android.livesdk.chatroom.a_.a aVar;
        int currentItem = this.b.getCurrentItem();
        if (currentItem >= 0 && (aVar = this.A) != null && aVar.getCount() - currentItem <= k()) {
            this.z.loadMore(currentItem);
        }
    }

    private int k() {
        com.bytedance.android.live.base.model.feed.b bVar = (com.bytedance.android.live.base.model.feed.b) ZeusTransformUtils.preCheckCast(CoreSettingKeys.LIVE_FEED_PRELOAD.getValue(), com.bytedance.android.live.base.model.feed.b.class, "com.byted.broadcast.lite");
        int c = bVar != null ? bVar.c() : 0;
        if (c <= 0) {
            return 2;
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        m();
        this.am.postDelayed(this.al, 180000L);
    }

    private void m() {
        this.am.removeCallbacks(this.al);
    }

    private void n() {
        LiveVerticalViewPager liveVerticalViewPager;
        if (this.E == null || (liveVerticalViewPager = this.b) == null || this.K) {
            return;
        }
        liveVerticalViewPager.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$hVVLUxrca3K90StsQj0gSm908ec
            @Override // java.lang.Runnable
            public final void run() {
                g.this.S();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        Runnable runnable = this.E;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public void playNext(boolean z) {
        if (this.b.getCurrentItem() < this.A.getCount() - 1) {
            LiveVerticalViewPager liveVerticalViewPager = this.b;
            liveVerticalViewPager.a(liveVerticalViewPager.getCurrentItem() + 1, true);
        } else if (z) {
            a(125, "no next");
            this.f.exitRoom();
        }
    }

    public void saveBackRoomInfo(String str) {
        if (TextUtils.equals(str, "room_back") || TextUtils.equals(str, "jump_source_mic_room") || getArguments() == null || this.b == null || this.z == null) {
            return;
        }
        if (getArguments().getLongArray("live.intent.extra.ENTER_ROOM_IDS") != null) {
            getArguments().putInt("live.intent.extra.POSITION", this.b.getCurrentItem());
        }
        Room curRoom = getCurrentFragment() != null ? getCurrentFragment().getCurRoom() : null;
        if (curRoom != null) {
            if (!TextUtils.isEmpty(curRoom.adRawString)) {
                b(curRoom.adRawString, getArguments());
            }
            LiveBackRoomManager.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).saveRoomInfo(curRoom.getId(), str, ArgumentsBuilder.buildRoomArgs(getArguments(), curRoom));
        }
    }

    public void jump2Other(long j, String str, Bundle bundle, String str2, boolean z) {
        Bundle buildBundle;
        bundle.putLong("live.intent.extra.ENTER_LIVE_TIME", this.Z);
        bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        bundle.putBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", z);
        if (z) {
            buildBundle = LiveRoomIntentBuilder.buildBundle(LiveBackRoomManager.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).popRoomInfo(), j, str, bundle);
        } else {
            buildBundle = LiveRoomIntentBuilder.buildBundle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), j, str, bundle);
        }
        if (buildBundle == null) {
            return;
        }
        ILiveRoomPlayFragment currentFragment = getCurrentFragment();
        buildBundle.putInt("orientation", bundle.getInt("orientation", 0));
        if (currentFragment != null && currentFragment.getFragment() != null) {
            long j2 = currentFragment.getFragment().getArguments().getLong("live.intent.extra.ROOM_ID", 0L);
            if (j2 != 0) {
                buildBundle.putLong("live.intent.extra.FROM_ROOM_ID", j2);
            }
            Object obj = currentFragment.getFragment().getArguments().get("live.intent.extra.USER_ID");
            if (obj != null && buildBundle.get("live.intent.extra.USER_ID") == null) {
                buildBundle.putString("live.intent.extra.USER_ID", String.valueOf(obj));
            }
            buildBundle.putString("enter_live_from_page", currentFragment.getFragment().getArguments().getString("enter_live_from_page"));
        }
        this.O = true;
        buildBundle.putInt("live.intent.extra.SCREEN_ORIENTATION", 1);
        long j3 = bundle.getLong("live.intent.extra.FROM_PORTAL_ID");
        if (j3 > 0) {
            buildBundle.putLong("live.intent.extra.FROM_PORTAL_ID", j3);
        }
        if (bundle.getBoolean("is_mic_room_refresh", false)) {
            buildBundle.putBoolean("is_mic_room_refresh", true);
            buildBundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
        }
        if (bundle.getBoolean("from_mic_room", false)) {
            buildBundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
        }
        if (!z) {
            r.a(buildBundle, getArguments());
            buildBundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS"));
            buildBundle.putString("extra_live_room_enter_source", str2);
            buildBundle.putString("extra_live_new_room_back_source", str2);
        } else {
            buildBundle.putString("extra_live_room_enter_source", "room_back");
            buildBundle.putString("extra_live_new_room_back_source", "jump_source_room_back");
        }
        TTLiveSDKContext.getHostService().f().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), j, buildBundle);
        if (!this.L || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).finish();
    }

    public void leave4Profile(String str) {
        this.D = str;
        this.f.exitRoom();
    }

    public boolean onInterceptUserClose() {
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (com.bytedance.android.livesdk.chatroom.utils.k.a(getArguments(), getCurrentFragment() != null ? getCurrentFragment().getCurRoom() : null) && !com.bytedance.android.livesdk.slideuptip.b.a() && !DrawerGuideUtils.a.h()) {
            com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (a2.a("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 2) {
                a2.a("live.pref.SHOW_ENTRANCE_GUIDE", 3).c();
                u();
                return true;
            }
        }
        if (com.bytedance.android.livesdk.slideuptip.b.f() || this.z.size() <= 1 || this.B) {
            return false;
        }
        String b = b();
        com.bytedance.ies.e.a a3 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (!a3.a(b, true)) {
            Q();
            return false;
        }
        a3.a(b, false).c();
        y();
        return true;
    }

    private void a(final Room room) {
        if (room == null) {
            return;
        }
        ((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite")).dislikeRoomForDouyin(room.getId(), room.getOwner().getId(), room.getRequestId(), "", K(), L(), "", "", "", "", 2).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$N6ucWsceTcYH3enc9UKoPnMdp8s
            public final void accept(Object obj) {
                g.this.a(room, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$6skThuOTXEiYOw_mhsxoyiG8ErE
            public final void accept(Object obj) {
                g.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, com.bytedance.android.live.network.response.d dVar) throws Exception {
        ILiveRoomListProvider iLiveRoomListProvider = this.z;
        if (iLiveRoomListProvider != null && iLiveRoomListProvider.size() > 1) {
            this.z.removeRoom(room.getId());
        }
        au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_dislike_video_success_douyin, "string", "ttlive_dislike_video_success_douyin"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    public void douyinDislike(Room room, boolean z) {
        if (room == null || isNestedOutside()) {
            return;
        }
        this.z.removeRoom(room.getId());
    }

    public boolean dislikeOrHideScreen(Room room, boolean z) {
        a(room, z);
        return true;
    }

    public void dislikeOrFollow(Room room, boolean z, String str) {
        if (room == null) {
            return;
        }
        if (z) {
            b(room, str);
        } else {
            a(room, str);
        }
    }

    public void showClearScreenTips() {
        this.d.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$NWKOwQA2EN5pkvnWSM7VpBp1JkU
            @Override // java.lang.Runnable
            public final void run() {
                g.this.z();
            }
        });
    }

    public void onInputStateChange(boolean z) {
        this.an = z;
        B();
    }

    public void hideAllTips() {
        PopupWindow popupWindow = this.x;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.x.dismiss();
        }
        Q();
    }

    public boolean onInterceptBackRoom() {
        return o();
    }

    private boolean o() {
        com.bytedance.android.livesdk.chatroom.viewmodule.l lVar;
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_BACK_PRE_ROOM_INTERCEPTOR.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (lVar = this.y) != null && lVar.a("draw");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (a2.a("live.pref.PREF_SHOW_DISLIKE_TIPS", true)) {
            a2.a("live.pref.PREF_SHOW_DISLIKE_TIPS", false).c();
            View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_popup_window_dislike_live_tips, "layout", "ttlive_popup_window_dislike_live_tips"), (ViewGroup) null, "com.byted.broadcast.lite");
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anim_view, "id", "anim_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(lottieAnimationView.getLayoutParams(), LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) ((((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView().getHeight() / 2.0f) - (ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_dislike_live_tips_content_height, "dimen", "ttlive_dislike_live_tips_content_height")) / 2.0f));
            final PopupWindow popupWindow = new PopupWindow(inflate, -1, -1, true);
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$FkHGvoFwNNTWth7Gn9-6JjHohfo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    popupWindow.dismiss();
                }
            });
            popupWindow.showAtLocation(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView(), 51, 0, 0);
            lottieAnimationView.getClass();
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$n0MfDnx0016qF6akkiAGV6-PJQ0
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    lottieAnimationView.cancelAnimation();
                }
            });
            lottieAnimationView.setAnimation("dislike_live_tips.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    private void q() {
        HashMap hashMap = new HashMap();
        hashMap.put("layer_show_page", "live_detail");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_click_trans_layer", hashMap, new Object[]{s.class, Room.class});
    }

    private void b(Room room) {
        String str;
        if (room == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", K());
        hashMap.put("enter_method", L());
        if (room.getOwner() != null) {
            str = room.getOwner().getId() + "";
        } else {
            str = "";
        }
        hashMap.put("anchor_id", str);
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room.getRoomId() + "");
        hashMap.put("request_id", room.getRequestId() + "");
        hashMap.put("action_type", "click");
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        hashMap.put("room_in_or_out", "out");
        boolean z = !(room == null || TextUtils.isEmpty(room.adRawString)) || "ad_link_goldcoin".equals(K());
        if (!TextUtils.isEmpty(com.bytedance.android.livesdk.u.c.j.a().c())) {
            z = true;
        }
        hashMap.put("is_ad", z ? "yes_ad" : "no_ad");
        hashMap.put("to_user_id", room.getOwnerUserId());
        com.bytedance.android.livesdk.u.h.a().a("livesdk_dislike", hashMap, new Object[]{s.class, Room.class, com.bytedance.android.livesdk.u.c.j.a()});
    }

    private void c(Room room) {
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", "long_press");
        hashMap.put("live_type", ar.a.a(room.getStreamType()));
        hashMap.putAll(ar.a.a(room));
        com.bytedance.android.livesdk.u.h.a().a("livesdk_follow", hashMap, new Object[]{s.class, Room.class, com.bytedance.android.livesdk.u.c.j.a()});
    }

    private void r() {
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", "long_press");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_unfollow", hashMap, new Object[]{s.class, Room.class, com.bytedance.android.livesdk.u.c.j.a()});
    }

    private void a(final Room room, String str) {
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_popup_window_follow_and_dislike_with_mask, "layout", "ttlive_popup_window_follow_and_dislike_with_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dis_btn, "id", "dis_btn"));
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_options_follow_btn, "id", "live_options_follow_btn"));
        DislikeOptionsPopupWindow dislikeOptionsPopupWindow = new DislikeOptionsPopupWindow(inflate, -1, -1, true, room, str);
        this.x = dislikeOptionsPopupWindow;
        dislikeOptionsPopupWindow.setClippingEnabled(false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$hsUd1Bk3r9N2tE8bfuM4wK8WmIs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.c(view);
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$L1ONwybXA0CCq3UxKmg37nR-Uro
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.c(room, view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$Cam4ofU5sI6PGF_40YTJPmun9gQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.b(room, view);
            }
        });
        this.x.showAtLocation(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView(), 51, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        this.x.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Room room, View view) {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            a(room);
            b(room);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_network_ss_error_unknown, "string", "ttlive_network_ss_error_unknown"));
        }
        this.x.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Room room, View view) {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ak.a.a().a(new DislikeMenuEvent(0, room, ""));
            c(room);
        }
        this.x.dismiss();
    }

    private void b(final Room room, String str) {
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_popup_window_unfollow_with_mask, "layout", "ttlive_popup_window_unfollow_with_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_options_unfollow_btn, "id", "live_options_unfollow_btn"));
        DislikeOptionsPopupWindow dislikeOptionsPopupWindow = new DislikeOptionsPopupWindow(inflate, -1, -1, true, room, str);
        this.x = dislikeOptionsPopupWindow;
        dislikeOptionsPopupWindow.setClippingEnabled(false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$fISZN2h5N0yONmH0QFlDEAyOnpo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.b(view);
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$kZ6AxmheV8aFMeN4Pqf345wg6V8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.a(room, view);
            }
        });
        this.x.showAtLocation(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView(), 51, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.x.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, View view) {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ak.a.a().a(new DislikeMenuEvent(1, room, ""));
            r();
        }
        this.x.dismiss();
    }

    private void a(Room room, final boolean z) {
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_popup_window_menu_with_mask, "layout", "ttlive_popup_window_menu_with_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.menu_title, "id", "menu_title"));
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dis_btn, "id", "dis_btn"));
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_options_sreport_btn, "id", "live_options_sreport_btn"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.screen_btn, "id", "screen_btn")), TextView.class, "com.byted.broadcast.lite");
        PopupWindow popupWindow = new PopupWindow(inflate, -1, -1, true);
        this.x = popupWindow;
        popupWindow.setClippingEnabled(false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$9X0RLttOsufxnLasEqtVJBSkYm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.a(view);
            }
        });
        findViewById.setVisibility(8);
        findViewById2.setVisibility(8);
        findViewById3.setVisibility(8);
        if (z) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_restore_screen, "string", "ttlive_restore_screen"));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_btn_clear_screen_cancel, "drawable", "ttlive_bg_btn_clear_screen_cancel")), (Drawable) null, (Drawable) null);
        } else {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_clear_screen, "string", "ttlive_clear_screen"));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_btn_clear_screen, "drawable", "ttlive_bg_btn_clear_screen")), (Drawable) null, (Drawable) null);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$r5Gyq5JmQVuNNNjUMSZf7azPV2E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.a(z, view);
            }
        });
        ReportConfig reportConfig = (ReportConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_CONFIG.getValue(), ReportConfig.class, "com.byted.broadcast.lite");
        if (reportConfig == null) {
            return;
        }
        List list = reportConfig.longPressShowList;
        if (list != null) {
            if (!list.contains("dislike")) {
                findViewById2.setVisibility(8);
            }
            if (!list.contains("report")) {
                findViewById3.setVisibility(8);
            }
            if (!list.contains("clear_screen")) {
                textView.setVisibility(8);
            }
        }
        if (findViewById2.getVisibility() == 8 && findViewById3.getVisibility() == 8 && textView.getVisibility() == 8) {
            return;
        }
        this.x.showAtLocation(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView(), 51, 0, 0);
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.x.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, View view) {
        com.bytedance.android.livesdk.ak.a.a().a(new ToolbarClearScreenEvent(!z));
        this.x.dismiss();
        HashMap hashMap = new HashMap();
        hashMap.put("clear_type", "long_press_button");
        com.bytedance.android.livesdk.u.h.a().a(z ? "livesdk_screen_clear_cancel" : "livesdk_screen_clear", hashMap, new Object[]{new s(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void Q() {
        t();
        com.bytedance.android.livesdk.slideuptip.b.i();
        DrawerGuideUtils.a.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        com.bytedance.android.livesdk.chatroom.widget.l lVar = this.w;
        if (lVar != null) {
            lVar.setClickable(false);
            this.w.b();
            this.d.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.12
                @Override // java.lang.Runnable
                public void run() {
                    if (!g.this.isViewValid() || g.this.w == null) {
                        return;
                    }
                    g.this.d.removeView(g.this.w);
                    g.this.w.c();
                    g.this.w = null;
                }
            }, 320L);
        }
        com.bytedance.android.livesdk.b_.a().c();
        b(false);
    }

    private void u() {
        com.bytedance.android.livesdk.chatroom.widget.l lVar = this.w;
        if (lVar != null) {
            this.d.removeView(lVar);
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            com.bytedance.android.livesdk.chatroom.widget.l lVar2 = new com.bytedance.android.livesdk.chatroom.widget.l(context);
            this.w = lVar2;
            lVar2.a("ttlive_dy_drawer_hand_guide.json", "entranceguideimages");
            this.w.setDestText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_left_to_open_drawer, "string", "ttlive_slide_left_to_open_drawer")));
            this.w.a();
            this.w.setClickListener(new l.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$UaRfNrvCDdfM1C4VEUh_g1e3t7o
                @Override // com.bytedance.android.livesdk.chatroom.widget.l.a
                public final void onClick() {
                    g.this.R();
                }
            });
            this.d.addView(this.w);
            com.bytedance.android.livesdk.b_.a().b();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null && currentRoom.author() != null) {
                HashMap hashMap = new HashMap();
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
                hashMap.put("anchor_id", currentRoom.author().getId());
                com.bytedance.android.livesdk.u.h.a().a("livesdk_guide_draw_show", hashMap, new Object[0]);
            }
            DrawerGuideUtils.a.a(new $$Lambda$g$twsdiuTNomXxozqiiIecjutfgU(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() {
        this.w.setClickable(false);
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Room curRoom = getCurrentFragment() != null ? getCurrentFragment().getCurRoom() : null;
        if (!com.bytedance.android.livesdk.chatroom.utils.k.a(getArguments(), curRoom) || com.bytedance.android.livesdk.slideuptip.b.a() || com.bytedance.android.livesdk.b_.a().d() || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation() == 0) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.widget.l lVar = this.w;
        if (lVar != null) {
            this.d.removeView(lVar);
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            com.bytedance.android.livesdk.slideuptip.c cVar = new com.bytedance.android.livesdk.slideuptip.c(context, this.b);
            this.w = cVar;
            ((com.bytedance.android.livesdk.slideuptip.c) ZeusTransformUtils.preCheckCast(cVar, com.bytedance.android.livesdk.slideuptip.c.class, "com.byted.broadcast.lite")).d();
            this.w.a("ttlive_dy_drawer_hand_guide_new.json", "newentranceguideimages");
            this.w.setDestText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_left_to_open_drawer, "string", "ttlive_slide_left_to_open_drawer")));
            this.w.a();
            this.w.setClickable(false);
            this.w.setEnabled(false);
            this.d.addView(this.w);
            com.bytedance.android.livesdk.b_.a().b();
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
                DrawerGuideUtils.a.k();
            }
            DrawerGuideUtils.a.a(new $$Lambda$g$twsdiuTNomXxozqiiIecjutfgU(this));
            this.l = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(DrawerGuideUtils.a.i(), TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$-Ea2kafR44ySy1VMbQTYyRN8R4U
                public final void accept(Object obj) {
                    g.this.I((g) obj);
                }
            }, com.bytedance.android.live.core.rxutils.j.b());
            if (curRoom == null || curRoom.author() == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(curRoom.getId()));
            hashMap.put("anchor_id", curRoom.author().getId());
            com.bytedance.android.livesdk.u.h.a().a("livesdk_guide_draw_show", hashMap, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(g gVar) throws Exception {
        Q();
    }

    private boolean w() {
        ILiveRoomListProvider iLiveRoomListProvider;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (iLiveRoomListProvider = this.z) == null || iLiveRoomListProvider.size() <= 1 || this.B) {
            return false;
        }
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_up_and_down_to_switch_video_coin_task, "string", "ttlive_slide_up_and_down_to_switch_video_coin_task"));
        this.ae = true;
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2, "Gesture_SlideUp_Op_No_Fade_Out.json", new $$Lambda$g$ZFHrMeSh1WGrHYsR0vTnjQQJJGs(this));
        return true;
    }

    private boolean x() {
        ILiveRoomListProvider iLiveRoomListProvider;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (iLiveRoomListProvider = this.z) == null || iLiveRoomListProvider.size() <= 1 || this.B) {
            return false;
        }
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_up_and_down_to_switch_video_cut_treasure_box_time, "string", "ttlive_slide_up_and_down_to_switch_video_cut_treasure_box_time"));
        this.af = true;
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a2, "Gesture_SlideUp_Op_No_Fade_Out.json", new $$Lambda$g$ZFHrMeSh1WGrHYsR0vTnjQQJJGs(this));
        return true;
    }

    private boolean y() {
        Context context;
        if (DelayAuthActionRoutine.a.b() || BottomGuideManager.b() || IndividualTaskManager.b() || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        String str = com.bytedance.android.livesdk.slideuptip.b.e() ? "Gesture_SlideUp_Op_No_Fade_Out.json" : "Gesture_SlideUp.json";
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_up_and_down_to_switch_video, "string", "ttlive_slide_up_and_down_to_switch_video"));
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null && appLog.isTob()) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_up_and_down_to_switch_video_op_csj, "string", "ttlive_slide_up_and_down_to_switch_video_op_csj"));
        } else if (com.bytedance.android.livesdk.slideuptip.b.e()) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slide_up_and_down_to_switch_video_op, "string", "ttlive_slide_up_and_down_to_switch_video_op"));
        }
        com.bytedance.android.livesdk.slideuptip.b.b(K(), L());
        this.ad = true;
        a(context, a2, str, new $$Lambda$g$twsdiuTNomXxozqiiIecjutfgU(this));
        return true;
    }

    private void a(Context context, String str, String str2, Runnable runnable) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.widget.l lVar = this.w;
        if (lVar != null) {
            this.d.removeView(lVar);
        }
        if (com.bytedance.android.livesdk.slideuptip.b.e()) {
            com.bytedance.android.livesdk.slideuptip.c cVar = new com.bytedance.android.livesdk.slideuptip.c(context2, this.b);
            cVar.a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 14.0f));
            cVar.setRepeatCount(com.bytedance.android.livesdk.slideuptip.b.h());
            cVar.setAnimatorListener(new AnimatorListenerAdapter(this, runnable2) { // from class: com.bytedance.android.livesdk.chatroom.g_.2
                final /* synthetic */ Runnable a;
                final /* synthetic */ g b;

                {
                    Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = runnable3;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z) {
                    this.a.run();
                }
            });
            this.w = cVar;
        } else {
            this.w = new com.bytedance.android.livesdk.chatroom.widget.l(context2);
        }
        this.w.a(str2, "images/");
        this.w.setDestText(str);
        this.w.a();
        this.w.setClickable(true);
        com.bytedance.android.livesdk.chatroom.widget.l lVar2 = this.w;
        runnable2.getClass();
        lVar2.setClickListener(new l.a() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g3ca4VEt7ETLPXe7-d-0tI7PUsY
            @Override // com.bytedance.android.livesdk.chatroom.widget.l.a
            public final void onClick() {
                runnable2.run();
            }
        });
        this.d.addView(this.w);
        com.bytedance.android.livesdk.b_.a().b();
        com.bytedance.android.livesdk.slideuptip.a.a.b(true);
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (TTLiveSDKContext.getHostService().b().appConfig().enableHotsoonCityLiveVideoMix() != 1 || !isViewValid()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z) {
        B();
    }

    private void B() {
        LiveVerticalViewPager liveVerticalViewPager = this.b;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.setEnabled((this.C || this.B || this.an || A()) ? false : true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0313  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, long j, String str2, Bundle bundle, Bundle bundle2) {
        String str3;
        Bundle bundle3;
        String str4;
        String str5;
        String str6;
        String str7;
        HashMap hashMap;
        String str8;
        Bundle bundle4;
        Bundle bundle5;
        String str9;
        long j2;
        boolean z;
        long j3;
        String string = bundle.getString("live.intent.extra.REQUEST_ID");
        Bundle a2 = h.a(bundle);
        if (TextUtils.isEmpty(string)) {
            string = a2 != null ? a2.getString("request_id") : "";
        }
        String string2 = a2 != null ? a2.getString("request_page") : "";
        String string3 = a2 != null ? a2.getString("anchor_type") : "";
        String string4 = bundle.getString("live.intent.extra.LOG_PB");
        if (TextUtils.isEmpty(string4)) {
            string4 = bundle.getString(DefaultLivePlayerActivity.LOG_PB);
        }
        String string5 = bundle.getString("live.intent.extra.USER_FROM");
        String str10 = string3;
        long j4 = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        bundle.getString("live.intent.extra.USER_ID", "");
        String string6 = bundle.getString("anchor_id", "");
        String string7 = bundle.getString("live.intent.extra.SOURCE_EXTRA");
        String str11 = string2;
        String string8 = bundle.getString("scene_id");
        String C = C();
        bundle.getString("card_id");
        bundle.getString("card_position");
        String string9 = bundle.getString("enter_from_merge_recommend");
        Bundle a3 = h.a(bundle);
        if (a3 != null) {
            Bundle bundle6 = a3.getBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1");
            r24 = bundle6 != null ? bundle6.getString("pull_type") : null;
            str3 = (bundle6 == null || !bundle6.containsKey("subtab")) ? str : (String) ZeusTransformUtils.preCheckCast(bundle6.get("subtab"), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(string6)) {
                string6 = a3.getString("anchor_id", "");
            }
        } else {
            str3 = str;
        }
        String str12 = r24;
        int i2 = a2 != null ? a2.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) : -1;
        if (a2 != null) {
            str4 = a2.getString("hotspot_title");
            bundle3 = a2;
        } else {
            bundle3 = a2;
            str4 = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", string);
            jSONObject.put(DefaultLivePlayerActivity.LOG_PB, string4);
            str5 = str4;
            try {
                jSONObject.put("source", string5);
                str6 = str12;
                str7 = string4;
                try {
                    jSONObject.put("from_room_id", j);
                    jSONObject.put("enter_type", str2);
                    if (!C.equals(str3)) {
                        jSONObject.put("is_fix", str3);
                    }
                    if (!TextUtils.isEmpty(string7)) {
                        jSONObject.put("moment_room_source", string7);
                    }
                    if (bundle2 != null) {
                        Iterator<String> it = bundle2.keySet().iterator();
                        while (it.hasNext()) {
                            String str13 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                            jSONObject.put(str13, String.valueOf(bundle2.get(str13)));
                        }
                    }
                    if (com.bytedance.android.livesdk.u.h.a().a(s.class).a().containsKey("video_id")) {
                        jSONObject.put("video_id", com.bytedance.android.livesdk.u.h.a().a(s.class).a().get("video_id"));
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                str6 = str12;
                str7 = string4;
                hashMap = new HashMap();
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j4));
                hashMap.put("anchor_id", string6);
                hashMap.put("room_type", "normal");
                hashMap.put("request_id", string);
                hashMap.put(DefaultLivePlayerActivity.LOG_PB, str7);
                if (!TextUtils.isEmpty(string7)) {
                }
                Bundle arguments = getArguments();
                String str14 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                hashMap.put("is_preview", arguments.getString("is_preview", IHostAction.IBeautyValueChangeService.GENDER_MALE));
                hashMap.put("is_sale", "unknown");
                hashMap.put("orientation", String.valueOf(getArguments().getInt("orientation")));
                if (!TextUtils.isEmpty(str6)) {
                    hashMap.put("pull_type", str6);
                }
                if (bundle == null) {
                }
                str8 = "";
                if (!this.ap) {
                }
                if (!TextUtils.isEmpty(string8)) {
                    hashMap.put("scene_id", string8);
                }
                hashMap.put("growth_deepevent", String.valueOf(1));
                hashMap.put("live_cover_mode", this.aa);
                hashMap.put("request_page", str11);
                hashMap.put("anchor_type", str10);
                bundle4 = bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
                if (bundle4 == null) {
                }
                if ("draw".equals(str2)) {
                    hashMap.put("previous_page", this.ac);
                }
                if (StringUtils.equal(string9, "pop_card")) {
                }
                if (i2 != -1) {
                }
                hashMap.put("trending_topic", str5);
                if (bundle3 == null) {
                }
                if (!TextUtils.isEmpty(str9)) {
                }
                if (bundle5 != null) {
                    hashMap.put("is_live_record", bundle5.getString("is_live_record"));
                }
                if (bundle5 != null) {
                    hashMap.put("is_watched_record", bundle5.getString("is_watched_record"));
                }
                if (!TextUtils.isEmpty(bundle.getString("is_live_recall"))) {
                }
                if (bundle == null) {
                }
                if (bundle != null) {
                    hashMap.put("xg_uid", String.valueOf(bundle.getLong("xg_uid")));
                }
                if (bundle != null) {
                    hashMap.put("is_media", !bundle.getBoolean("is_media", false) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                }
                if (bundle5 == null && bundle5.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
                }
                hashMap.put("is_return", str14);
                if (bundle5 != null) {
                    hashMap.put("cover_type", bundle5.getString("cover_type", str8));
                }
                boolean z2 = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM", false);
                bundle.remove("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM");
                hashMap.put("is_auto", !z2 ? "10" : "-1");
                z = bundle.getBoolean("is_mic_room_refresh", false);
                if (z) {
                }
                if ("live_treasure_box_task".equals(bundle.getString("enter_from_merge", str8))) {
                }
                com.bytedance.android.livesdk.u.c.a(bundle, "live_play", string6, String.valueOf(j3));
            }
        } catch (Exception unused3) {
            str5 = str4;
        }
        hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j4));
        hashMap.put("anchor_id", string6);
        hashMap.put("room_type", "normal");
        hashMap.put("request_id", string);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, str7);
        if (!TextUtils.isEmpty(string7)) {
            hashMap.put("moment_room_source", string7);
        }
        Bundle arguments2 = getArguments();
        String str142 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        hashMap.put("is_preview", arguments2.getString("is_preview", IHostAction.IBeautyValueChangeService.GENDER_MALE));
        hashMap.put("is_sale", "unknown");
        hashMap.put("orientation", String.valueOf(getArguments().getInt("orientation")));
        if (!TextUtils.isEmpty(str6) && TextUtils.equals("click", str2)) {
            hashMap.put("pull_type", str6);
        }
        if (bundle == null && bundle.containsKey("live.intent.extra.WINDOW_MODE")) {
            str8 = "";
            hashMap.put("live_window_mode", bundle.getString("live.intent.extra.WINDOW_MODE", str8));
        } else {
            str8 = "";
        }
        if (!this.ap) {
            if (a3 != null) {
                if (!TextUtils.isEmpty(a3.getString("request_id"))) {
                    hashMap.put("request_id", a3.getString("request_id"));
                }
                if (!TextUtils.isEmpty(a3.getString(DefaultLivePlayerActivity.LOG_PB))) {
                    hashMap.put(DefaultLivePlayerActivity.LOG_PB, a3.getString(DefaultLivePlayerActivity.LOG_PB));
                }
            }
            r.a(this.ap, bundle);
            this.ap = false;
        } else {
            com.bytedance.android.livesdk.u.b.i a4 = com.bytedance.android.livesdk.u.h.a().a(Room.class);
            if (ZeusTransformUtils.instanceOf(a4, com.bytedance.android.livesdk.u.b.y.class)) {
                ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).b(String.valueOf(j4));
                ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).c(TTLiveSDKContext.getHostService().g().b());
            }
            r.a(this.ap, bundle);
        }
        if (!TextUtils.isEmpty(string8) && "draw".equals(str2)) {
            hashMap.put("scene_id", string8);
        }
        hashMap.put("growth_deepevent", String.valueOf(1));
        hashMap.put("live_cover_mode", this.aa);
        hashMap.put("request_page", str11);
        hashMap.put("anchor_type", str10);
        bundle4 = bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        if (bundle4 == null && bundle4.getBundle("log_extra") != null) {
            String string10 = bundle4.getBundle("log_extra").getString("enter_from_merge", str8);
            if (!TextUtils.isEmpty(string10)) {
                hashMap.put("previous_page", string10);
                this.ac = string10;
            }
        } else if ("draw".equals(str2) && !StringUtils.isEmpty(this.ac)) {
            hashMap.put("previous_page", this.ac);
        }
        if (StringUtils.equal(string9, "pop_card")) {
            hashMap.put("is_popcard", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        if (i2 != -1) {
            hashMap.put("order", String.valueOf(i2));
        }
        hashMap.put("trending_topic", str5);
        if (bundle3 == null) {
            bundle5 = bundle3;
            str9 = bundle5.getString("room_level", str8);
        } else {
            bundle5 = bundle3;
            str9 = str8;
        }
        if (!TextUtils.isEmpty(str9)) {
            hashMap.put("room_level", str9);
        }
        if (bundle5 != null && !TextUtils.isEmpty(bundle5.getString("is_live_record"))) {
            hashMap.put("is_live_record", bundle5.getString("is_live_record"));
        }
        if (bundle5 != null && !TextUtils.isEmpty(bundle5.getString("is_watched_record"))) {
            hashMap.put("is_watched_record", bundle5.getString("is_watched_record"));
        }
        if (!TextUtils.isEmpty(bundle.getString("is_live_recall"))) {
            hashMap.put("is_live_recall", bundle.getString("is_live_recall"));
        }
        if (bundle == null) {
            j2 = 0;
            if (bundle.getLong("anchor_aid") != 0) {
                hashMap.put("anchor_aid", String.valueOf(bundle.getLong("anchor_aid")));
            }
        } else {
            j2 = 0;
        }
        if (bundle != null && bundle.getLong("xg_uid") != j2) {
            hashMap.put("xg_uid", String.valueOf(bundle.getLong("xg_uid")));
        }
        if (bundle != null && bundle.containsKey("is_media")) {
            hashMap.put("is_media", !bundle.getBoolean("is_media", false) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        }
        if (bundle5 == null && bundle5.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
            str142 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        hashMap.put("is_return", str142);
        if (bundle5 != null && !StringUtils.isEmpty(bundle5.getString("cover_type", str8))) {
            hashMap.put("cover_type", bundle5.getString("cover_type", str8));
        }
        boolean z22 = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM", false);
        bundle.remove("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM");
        hashMap.put("is_auto", !z22 ? "10" : "-1");
        z = bundle.getBoolean("is_mic_room_refresh", false);
        if (z) {
            j3 = j4;
            com.bytedance.android.livesdk.u.h.a().a("rec_live_play", hashMap, new Object[]{p.class, com.bytedance.android.livesdk.u.c.m.class, com.bytedance.android.livesdk.u.c.t.class, new o().a(j3), new com.bytedance.android.livesdk.u.c.k().a(j3), new s().b("live_view").g(str2), com.bytedance.android.livesdk.u.c.j.a()});
        } else {
            j3 = j4;
        }
        if ("live_treasure_box_task".equals(bundle.getString("enter_from_merge", str8))) {
            com.bytedance.android.livesdk.u.j.b().a("tqh_coin_task", "logAudienceEnter: enterType=" + str2 + "; fromMicRoomRefresh=" + z);
        }
        com.bytedance.android.livesdk.u.c.a(bundle, "live_play", string6, String.valueOf(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        I();
        Serializable serializable = bundle.getSerializable("live_effect_ad_log_extra_map");
        if (ZeusTransformUtils.instanceOf(serializable, HashMap.class)) {
            HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(serializable, HashMap.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.u.c.j.a().a(LiveAdUtils.a((String) ZeusTransformUtils.preCheckCast(hashMap.get("log_extra"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(hashMap.get("value"), String.class, "com.byted.broadcast.lite")));
            com.bytedance.android.livesdk.u.c.j.a().b((String) ZeusTransformUtils.preCheckCast(hashMap.get("is_other_channel"), String.class, "com.byted.broadcast.lite"));
        }
        String string = bundle.getString("IESLiveEffectAdTrackExtraServiceKey");
        if (!TextUtils.isEmpty(string)) {
            com.bytedance.android.livesdk.u.c.j.a().a(string);
        }
        String string2 = bundle.getString("is_other_channel");
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        com.bytedance.android.livesdk.u.c.j.a().b(string2);
    }

    private void a(String str, String str2, ILiveRoomPlayFragment iLiveRoomPlayFragment, Bundle bundle, int i2) {
        long j;
        int i3;
        ILiveRoomListProvider iLiveRoomListProvider;
        int i4;
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        String string = bundle.getString("live.intent.extra.REQUEST_ID");
        Bundle a3 = h.a(bundle);
        if (TextUtils.isEmpty(string)) {
            string = a3 != null ? a3.getString("request_id") : "";
        }
        String string2 = bundle.getString("live.intent.extra.LOG_PB");
        long j2 = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        String string3 = bundle.getString("anchor_id", "");
        String str3 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from"), String.class, "com.byted.broadcast.lite");
        String str4 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("source"), String.class, "com.byted.broadcast.lite");
        String string4 = bundle.getString("live.intent.extra.SOURCE_EXTRA");
        boolean z = bundle.getBoolean("live.intent.extra.IS_THIRD_PARTY", false);
        String string5 = bundle.getString("scene_id");
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j2));
        hashMap.put("anchor_id", string3);
        com.bytedance.android.livesdk.u.b.i a4 = com.bytedance.android.livesdk.u.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a4, com.bytedance.android.livesdk.u.b.y.class)) {
            ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).b(String.valueOf(j2));
            ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).c(TTLiveSDKContext.getHostService().g().b());
        }
        String string6 = bundle.getString("enter_from_merge", "");
        String string7 = bundle.getString("enter_method", "");
        String string8 = bundle.getString("enter_from_merge_recommend");
        String string9 = a3 != null ? a3.getString("hotspot_title") : "";
        hashMap.put("request_id", string);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, string2);
        hashMap.put("streaming_type", z ? "thirdparty" : "general");
        hashMap.put("action_type", str2);
        hashMap.put("enter_from_merge", string6);
        hashMap.put("enter_method", string7);
        hashMap.put("live_cover_mode", this.aa);
        if (!TextUtils.isEmpty(string4)) {
            hashMap.put("moment_room_source", string4);
        }
        if (TextUtils.isEmpty(string2) && ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.u.h.a().a(Room.class), com.bytedance.android.livesdk.u.b.y.class)) {
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.u.h.a().a(Room.class), com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).d(String.valueOf(j2)));
        }
        if (!TextUtils.isEmpty(string5) && "draw".equals(str2)) {
            hashMap.put("scene_id", string5);
        }
        boolean equals = "draw".equals(str2);
        String str5 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        if (equals) {
            hashMap.put("orientation", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        }
        if (bundle != null && bundle.containsKey("live.intent.extra.WINDOW_MODE")) {
            hashMap.put("live_window_mode", bundle.getString("live.intent.extra.WINDOW_MODE", ""));
        }
        if (StringUtils.equal(string8, "pop_card")) {
            hashMap.put("is_popcard", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        Bundle a5 = h.a(bundle);
        if (a5 != null && (i4 = a5.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1)) != -1) {
            hashMap.put("order", String.valueOf(i4));
        }
        if (!TextUtils.isEmpty(this.ac)) {
            hashMap.put("previous_page", this.ac);
        }
        AutoPageChangeManager autoPageChangeManager = this.J;
        int i5 = (autoPageChangeManager == null || !autoPageChangeManager.a()) ? 0 : 1;
        if (bundle != null) {
            j = 0;
            if (bundle.getLong("anchor_aid") != 0) {
                hashMap.put("anchor_aid", String.valueOf(bundle.getLong("anchor_aid")));
            }
        } else {
            j = 0;
        }
        if (bundle != null && bundle.getLong("xg_uid") != j) {
            hashMap.put("xg_uid", String.valueOf(bundle.getLong("xg_uid")));
        }
        hashMap.put("is_auto_pass", String.valueOf(i5));
        hashMap.put("trending_topic", string9);
        Room room = null;
        if (com.bytedance.android.livesdk.u.h.a().a(Room.class) != null) {
            room = ((com.bytedance.android.livesdk.u.b.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.u.h.a().a(Room.class), com.bytedance.android.livesdk.u.b.y.class, "com.byted.broadcast.lite")).a(j2);
            if (room != null || (iLiveRoomListProvider = this.z) == null || iLiveRoomListProvider.getRoomList() == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (this.z.getRoomList().size() > i3) {
                    room = (Room) ZeusTransformUtils.preCheckCast(this.z.getRoomList().get(i3), Room.class, "com.byted.broadcast.lite");
                }
            }
            if (room != null) {
                hashMap.put("room_layout", room.isMediaRoom() ? "media" : "normal");
                hashMap.put("live_type", ar.a.a(room.getStreamType()));
                hashMap.putAll(ar.a.a(room));
            }
        } else {
            i3 = i2;
        }
        if (a3 != null && a3.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
            str5 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        hashMap.put("is_return", str5);
        boolean z2 = bundle.getBoolean("is_mic_room_refresh", false);
        if (i3 > this.r) {
            this.r = i3;
        }
        com.bytedance.android.livesdk.u.b.i a6 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.t.class);
        if (ZeusTransformUtils.instanceOf(a6, u.class)) {
            ((u) ZeusTransformUtils.preCheckCast(a6, u.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.u.c.t(i3, this.r));
        }
        if (!z2) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", hashMap, new Object[]{p.class, com.bytedance.android.livesdk.u.c.t.class, new s().a(str3).b("live_view").f("core").c(str4), com.bytedance.android.livesdk.u.c.j.a()});
            if (room != null && PangleAdLogger.a.a().a(room.getId())) {
                PangleAdLogger.a.a().a(room, "draw_ad", Integer.valueOf(i2));
                PangleAdLogger.a.a().b(room, "draw_ad", Integer.valueOf(i2));
            }
        }
        if ("live_treasure_box_task".equals(string6)) {
            com.bytedance.android.livesdk.u.j.b().a("tqh_coin_task", "logShow: micRoomRefresh=" + z2 + "; enterType=" + str2);
        }
    }

    public void a(int i2) {
        this.C = i2 == 0;
        B();
    }

    private void a(ILiveRoomPlayFragment iLiveRoomPlayFragment) {
        ILiveRoomPlayFragment iLiveRoomPlayFragment2 = (ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
        if (iLiveRoomPlayFragment2 == null || iLiveRoomPlayFragment2.getFragment() == null || iLiveRoomPlayFragment2.getFragment().getArguments() == null) {
            return;
        }
        iLiveRoomPlayFragment2.getFragment().getArguments().putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", this.aj);
        iLiveRoomPlayFragment2.getFragment().getArguments().putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_slide");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveRoomFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        private int h;
        private final String i;
        private int b = -1;
        private ILiveRoomPlayFragment c = null;
        private ILiveRoomPlayFragment d = null;
        private int e = 0;
        private int f = 0;
        private int g = 0;
        private boolean j = false;
        private long k = 0;
        private boolean l = false;
        private int m = 0;
        private boolean n = false;

        static /* synthetic */ void a(a aVar, ILiveRoomPlayFragment iLiveRoomPlayFragment) {
            aVar.b((ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite"));
        }

        a(String str) {
            this.h = g.this.ag;
            this.i = str;
        }

        private void b(ILiveRoomPlayFragment iLiveRoomPlayFragment) {
            this.c = (ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
        }

        private void a() {
            if (this.n) {
                return;
            }
            HashMap hashMap = new HashMap();
            ILiveRoomPlayFragment iLiveRoomPlayFragment = this.c;
            if (iLiveRoomPlayFragment != null && iLiveRoomPlayFragment.getFragment() != null && this.c.getFragment().getArguments() != null) {
                long j = this.c.getFragment().getArguments().getLong("live.intent.extra.ROOM_ID", 0L);
                if (j != 0) {
                    hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j));
                }
                Object obj = this.c.getFragment().getArguments().get("live.intent.extra.USER_ID");
                if (obj != null) {
                    hashMap.put("anchor_id", String.valueOf(obj));
                }
                hashMap.put("enter_from_merge", g.this.K());
                hashMap.put("enter_method", g.this.L());
            }
            com.bytedance.android.livesdk.u.h.a().a("livesdk_draw_room_bottom", hashMap, new Object[]{new t()});
            this.n = true;
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (g.this.I != null && ZeusTransformUtils.instanceOf(g.this.I.a(), ViewPager.OnPageChangeListener.class)) {
                ((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(g.this.I.a(), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite")).onPageScrolled(i, f, i2);
            }
            if (i2 > 0 && ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 3 && g.this.b.getScrollSource() == 1) {
                a();
                this.m = 1;
            }
            if (((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLivePlayerOptimizer().getEnableMultiPlayer()) {
                int count = g.this.A.getCount();
                if (!this.l) {
                    double d = f;
                    if (d > 0.05d && d < 0.5d) {
                        int i3 = i + 1;
                        if (i3 >= count) {
                            return;
                        }
                        ILiveRoomPlayFragment b = g.this.A.b(i3);
                        this.d = b;
                        if (b != null) {
                            g.a(g.this, b);
                            if (this.d.getFragment().getArguments() != null) {
                                this.d.getFragment().getArguments().putBoolean("is_slide_to_next_room", true);
                            }
                            this.d.prePullStream();
                            this.l = true;
                        }
                    } else if (d < 0.95d && d > 0.5d) {
                        ILiveRoomPlayFragment b2 = g.this.A.b(i);
                        this.d = b2;
                        if (b2 != null) {
                            g.a(g.this, b2);
                            if (this.d.getFragment().getArguments() != null) {
                                this.d.getFragment().getArguments().putBoolean("is_slide_to_next_room", true);
                            }
                            this.d.prePullStream();
                            this.l = true;
                        }
                    }
                }
            }
            int i4 = this.b;
            if (i == i4 && f < 1.0E-10f) {
                ILiveRoomPlayFragment b3 = g.this.A.b(i);
                if (b3 != this.c) {
                    a(i, b3);
                    g.this.c(i);
                }
                int i5 = this.g;
                if (i5 < 0 || i == i5) {
                    return;
                }
                if (i < i5) {
                    this.f = 0;
                } else {
                    this.f++;
                }
                this.g = i;
                if (this.f > 15) {
                    this.g = -1;
                    g.this.p();
                    return;
                }
                return;
            }
            if (i4 != -1 && i != i4 && f < 1.0E-10f) {
                ILiveRoomPlayFragment b4 = g.this.A.b(i);
                ILiveRoomPlayFragment iLiveRoomPlayFragment = this.d;
                if (b4 != iLiveRoomPlayFragment) {
                    if (iLiveRoomPlayFragment != null) {
                        iLiveRoomPlayFragment.stopPlayerForNextRoomPrePullStream();
                    }
                    a(i, b4);
                    return;
                }
                return;
            }
            if (!this.l || f >= 1.0E-10f) {
                return;
            }
            ILiveRoomPlayFragment b5 = g.this.A.b(i);
            ILiveRoomPlayFragment iLiveRoomPlayFragment2 = this.d;
            if (b5 == iLiveRoomPlayFragment2 || iLiveRoomPlayFragment2 == null) {
                return;
            }
            iLiveRoomPlayFragment2.stopPlayerForNextRoomPrePullStream();
            this.l = false;
        }

        public void onPageSelected(int i) {
            if (i != 0) {
                g.this.b(i);
            }
            g.this.ah.setEnabled(i == 0 && g.this.ai);
            ILiveRoomPlayFragment b = g.this.A.b(i);
            if (b != null && b.getFragment() != null && b.getFragment().getArguments() != null) {
                if (this.m == 1) {
                    b.getFragment().getArguments().putInt("slide_to_room_source", 1);
                } else {
                    b.getFragment().getArguments().putInt("slide_to_room_source", 0);
                }
                if (g.this.z.getRoomList().size() > i) {
                    Room room = (Room) ZeusTransformUtils.preCheckCast(g.this.z.getRoomList().get(i), Room.class, "com.byted.broadcast.lite");
                    String string = b.getFragment().getArguments().getString("data_live_effect_ad_log_extra_string");
                    if (!TextUtils.isEmpty(string)) {
                        room.adRawString = string;
                    }
                    if (!TextUtils.isEmpty(room.adRawString)) {
                        g.b(room.adRawString, b.getFragment().getArguments());
                    }
                }
            }
            if (this.e == 0) {
                g.this.c(i);
            }
            if (b == this.c || b == null) {
                return;
            }
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                com.bytedance.android.livesdk.u.j.b().c("LiveRoomFragment", "onPageSelected getContext==null");
                return;
            }
            if (b.getFragment().getArguments() != null) {
                b.getFragment().getArguments().putBoolean("is_slide_to_next_room", true);
            }
            com.bytedance.android.livesdk.u.a.a.a().a(g.this.b, i);
            this.j = this.h < i;
            if (g.this.J != null) {
                g.this.J.a(this.j);
            }
            if (this.j) {
                com.bytedance.android.livesdk.slideuptip.a.a.e();
            }
            if (this.j && i == 1) {
                com.bytedance.android.livesdk.slideuptip.a.a.c(true);
            } else {
                com.bytedance.android.livesdk.slideuptip.a.a.c(false);
            }
            this.h = i;
            this.b = i;
            b.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", System.currentTimeMillis());
            b.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "slide");
            b.updateEnterRoomMonitor();
            b.updateCurrentController();
            if (!((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLivePlayerOptimizer().getEnableMultiPlayer()) {
                ILiveRoomPlayFragment iLiveRoomPlayFragment = this.c;
                if (iLiveRoomPlayFragment != null) {
                    iLiveRoomPlayFragment.stopPlayerForNextRoomPrePullStream();
                }
                ILiveRoomPlayFragment iLiveRoomPlayFragment2 = this.d;
                if (iLiveRoomPlayFragment2 != null) {
                    iLiveRoomPlayFragment2.stopPlayerForNextRoomPrePullStream();
                }
                g.a(g.this, b);
                this.d = b;
                if (ZeusTransformUtils.instanceOf(b, glide.class)) {
                    ((f) ZeusTransformUtils.preCheckCast(this.d, glide.class, "com.byted.broadcast.lite")).a().getF().a("draw");
                }
                this.d.prePullStream();
            }
            if (this.e == 0) {
                a(i, b);
            }
            if (ZeusTransformUtils.instanceOf(g.this.z, DrawRoomListProvider.class) && ((DrawRoomListProvider) ZeusTransformUtils.preCheckCast(g.this.z, DrawRoomListProvider.class, "com.byted.broadcast.lite")).a(i)) {
                g.this.i();
            }
        }

        public void onPageScrollStateChanged(int i) {
            ILiveRoomPlayFragment iLiveRoomPlayFragment;
            if (i == 2) {
                this.k = SystemClock.elapsedRealtime();
                g.this.aj = System.currentTimeMillis();
                if (this.l && (iLiveRoomPlayFragment = this.d) != null) {
                    iLiveRoomPlayFragment.updateStartTimeForLog(g.this.aj);
                }
            }
            if (i == 0) {
                this.k = 0L;
                g.this.aj = 0L;
                this.n = false;
                this.m = 0;
            }
            int i2 = this.e;
            if (i != i2 && i == 1) {
                int i3 = ((com.bytedance.android.livesdk.config.j) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_GC_INHIBITION.getValue(), com.bytedance.android.livesdk.config.j.class, "com.byted.broadcast.lite")).b;
                if (i3 > 0) {
                    ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).requestBlockGc((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i3);
                }
                g.this.T.onNext(true);
            } else if (i != i2 && i == 0) {
                g.this.T.onNext(false);
            }
            this.e = i;
            ILiveRoomPlayFragment iLiveRoomPlayFragment2 = this.c;
            if (iLiveRoomPlayFragment2 != null) {
                iLiveRoomPlayFragment2.onPageScrollStateChanged(i);
            }
            if (this.h != g.this.A.getCount() - 1) {
                com.bytedance.android.live.core.performance.b a = com.bytedance.android.live.core.performance.b.a();
                String name = c.a.e.name();
                g gVar = g.this;
                a.a(name, gVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i);
            }
        }

        public void a(ILiveRoomPlayFragment iLiveRoomPlayFragment) {
            ILiveRoomPlayFragment iLiveRoomPlayFragment2 = (ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(iLiveRoomPlayFragment2, glide.class) && ((f) ZeusTransformUtils.preCheckCast(iLiveRoomPlayFragment2, glide.class, "com.byted.broadcast.lite")).a() != null) {
                ((f) ZeusTransformUtils.preCheckCast(iLiveRoomPlayFragment2, glide.class, "com.byted.broadcast.lite")).a().a = true;
            }
            a(this.h, iLiveRoomPlayFragment2);
        }

        private void b() {
            Fragment fragment;
            ILiveRoomPlayFragment iLiveRoomPlayFragment = this.c;
            if (iLiveRoomPlayFragment == null || (fragment = iLiveRoomPlayFragment.getFragment()) == null) {
                return;
            }
            Bundle arguments = fragment.getArguments();
            if (arguments == null || !arguments.getBoolean("live.intent.extra.EXTRA_PENETRATE_PARAMS_EFFECT_DRAW", false)) {
                com.bytedance.android.livesdk.u.h.a().b();
            }
        }

        private void a(int i, ILiveRoomPlayFragment iLiveRoomPlayFragment) {
            ILiveRoomPlayFragment iLiveRoomPlayFragment2 = (ILiveRoomPlayFragment) ZeusTransformUtils.wrapperContextForParams(iLiveRoomPlayFragment, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
            b();
            com.bytedance.android.live.core.performance.c.a(c.a.e);
            com.bytedance.android.live.core.performance.b a = com.bytedance.android.live.core.performance.b.a();
            String name = c.a.e.name();
            g gVar = g.this;
            a.b(name, gVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.performance.b a2 = com.bytedance.android.live.core.performance.b.a();
            String name2 = c.a.e.name();
            g gVar2 = g.this;
            a2.a(name2, gVar2, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).recordEnterStart(EntryType.SLIDE);
            long currentTimeMillis = System.currentTimeMillis();
            ILiveRoomPlayFragment iLiveRoomPlayFragment3 = this.c;
            if (iLiveRoomPlayFragment3 != null) {
                if (iLiveRoomPlayFragment3.getFragment() != null) {
                    this.c.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STOP_KEY_TYPE", com.bytedance.android.livesdk.chatroom.helper.c.a(iLiveRoomPlayFragment2));
                }
                com.bytedance.android.livesdk.u.j.b().b("ttlive_room_exit", "change page cause to hide interaction");
                this.c.stopRoomWithoutReleasePlayer();
                if (this.c.getFragment() != null) {
                    this.c.getFragment().getArguments().remove("live.intent.extra.ENTER_TYPE");
                    this.c.getFragment().getArguments().remove("live.intent.extra.PAGE_DELAY_TYPE");
                }
                if (g.s) {
                    boolean unused = g.s = false;
                    com.bytedance.ies.e.a a3 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    String b = g.this.b();
                    if (a3.a(b, true) && g.this.ag == 0) {
                        a3.a(b, false).c();
                    } else if (a3.a(b, true) && g.this.ag > 0) {
                        if (!this.j) {
                            boolean unused2 = g.s = true;
                        } else {
                            a3.a(b, false).c();
                        }
                    }
                    g.this.Q();
                    if (g.this.ad) {
                        com.bytedance.android.livesdk.slideuptip.b.a(g.this.K(), g.this.L());
                        g.this.ad = false;
                    }
                }
                if (g.this.ae && this.j) {
                    com.bytedance.android.livesdk.slideuptip.a.a.a("tobsdk_livesdk_slide_task_guide_use");
                    g.this.ae = false;
                }
                if (g.this.af && this.j) {
                    com.bytedance.android.livesdk.slideuptip.a.a.b("tobsdk_livesdk_minus_time_guide_use");
                    g.this.af = false;
                }
            }
            if (iLiveRoomPlayFragment2 != null && iLiveRoomPlayFragment2.getFragment() != null) {
                if (this.c != null) {
                    iLiveRoomPlayFragment2.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", "draw");
                    iLiveRoomPlayFragment2.getFragment().getArguments().putString("live.intent.extra.PAGE_DELAY_TYPE", "slide");
                    iLiveRoomPlayFragment2.getFragment().getArguments().putString("enter_live_from_page", this.c.getFragment().getArguments().getString("enter_live_from_page"));
                    iLiveRoomPlayFragment2.getFragment().getArguments().putInt("current_room_position", i);
                    iLiveRoomPlayFragment2.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_FEED_STYLE", g.this.aa);
                    iLiveRoomPlayFragment2.getFragment().getArguments().putBoolean("live.intent.extra.EXTRA_PENETRATE_PARAMS_EFFECT_DRAW", this.c.getFragment().getArguments().getBoolean("live.intent.extra.EXTRA_PENETRATE_PARAMS_EFFECT_DRAW"));
                    if (this.k != 0) {
                        iLiveRoomPlayFragment2.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_SLIDE_ANIM_DURATION", SystemClock.elapsedRealtime() - this.k);
                        this.k = 0L;
                    }
                    g.a(g.this, iLiveRoomPlayFragment2);
                    iLiveRoomPlayFragment2.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", currentTimeMillis);
                    iLiveRoomPlayFragment2.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "slide");
                    List roomList = g.this.z.getRoomList();
                    if (!af.a(roomList) && i >= 0 && i < roomList.size()) {
                        Room room = (Room) ZeusTransformUtils.preCheckCast(roomList.get(i), Room.class, "com.byted.broadcast.lite");
                        if (room.isFromRecommendCard) {
                            iLiveRoomPlayFragment2.getFragment().getArguments().putString("enter_from_merge_recommend", "pop_card");
                        }
                        if (!TextUtils.isEmpty(room.liveReason)) {
                            Bundle a4 = h.a(iLiveRoomPlayFragment2.getFragment().getArguments());
                            if (a4 != null) {
                                a4.putString("live_reason", room.liveReason);
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("live_reason", room.liveReason);
                                iLiveRoomPlayFragment2.getFragment().getArguments().putBundle("live_reason", bundle);
                            }
                        }
                    }
                    if (!StringUtils.isEmpty(g.this.ac) && StringUtils.isEmpty(iLiveRoomPlayFragment2.getFragment().getArguments().getString("previous_page", ""))) {
                        iLiveRoomPlayFragment2.getFragment().getArguments().putString("previous_page", g.this.ac);
                    }
                }
                g.this.H();
                iLiveRoomPlayFragment2.updateCurrentController();
                iLiveRoomPlayFragment2.startRoom();
                if (this.c != null) {
                    com.bytedance.android.livesdk.u.b.i a5 = com.bytedance.android.livesdk.u.h.a().a(s.class);
                    if (a5 != null) {
                        a5.a("action_type", "draw");
                        Bundle arguments = iLiveRoomPlayFragment2.getFragment().getArguments();
                        if (arguments != null) {
                            long j = arguments.getLong("live.intent.extra.ROOM_ID");
                            if (e.a().isFirstRoom(j) || PangleAdLogger.a.a().a(j)) {
                                g gVar3 = g.this;
                                gVar3.g(gVar3.getArguments());
                            }
                        }
                        if (arguments != null && arguments.getBoolean("enter_from_effect_ad")) {
                            g.this.g(arguments);
                        }
                    }
                    if (ZeusTransformUtils.instanceOf(g.this.z, MultiRoomIdListProvider.class)) {
                        String string = g.this.z.getRoomArgs(i).getString("anchor_id");
                        if (!TextUtils.isEmpty(string)) {
                            iLiveRoomPlayFragment2.getFragment().getArguments().putString("anchor_id", string);
                        }
                    }
                    if (DrawerGuideUtils.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        g.this.v();
                    }
                    if (DrawerGuideUtils.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        if (g.this.k != null) {
                            g.this.k.dispose();
                        }
                        g.a(g.this, ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(DrawerGuideUtils.a.j(), TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(g.this.getLifecycle(), Lifecycle.Event.ON_DESTROY))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$a$E5NLeShn5Tpx34mi7ex9lHOZDug
                            public final void accept(Object obj) {
                                g.a.this.a((g.a) obj);
                            }
                        }, com.bytedance.android.live.core.rxutils.j.b()));
                    }
                    g.this.h(iLiveRoomPlayFragment2.getFragment().getArguments());
                    g.a(g.this, this.i, "draw", iLiveRoomPlayFragment2, iLiveRoomPlayFragment2.getFragment().getArguments(), i);
                    g.this.a(this.i, 0L, "draw", iLiveRoomPlayFragment2.getFragment().getArguments(), (Bundle) null);
                    Bundle arguments2 = iLiveRoomPlayFragment2.getFragment().getArguments();
                    if (g.this.J() && arguments2 != null) {
                        ((DrawRoomListProvider) ZeusTransformUtils.preCheckCast(g.this.z, DrawRoomListProvider.class, "com.byted.broadcast.lite")).a(arguments2.getLong("live.intent.extra.ROOM_ID", 0L));
                    }
                }
            }
            g.this.b.setCanScroll(true);
            this.c = iLiveRoomPlayFragment2;
            this.b = -1;
            this.l = false;
            g.this.j();
            g.this.l();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(a aVar) throws Exception {
            if (DrawerGuideUtils.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                g.this.v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Bundle bundle) {
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || !appLog.isTob()) {
            return;
        }
        String string = bundle != null ? bundle.getString("live_ad_to_ecom_json", "") : "";
        IEnterConfigManager enterConfigManager = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager();
        int i2 = -1;
        if (enterConfigManager != null && enterConfigManager.a() != null) {
            i2 = enterConfigManager.a().getI();
        }
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(aa.class);
        if (ZeusTransformUtils.instanceOf(a2, ac.class)) {
            aa aaVar = new aa(string);
            aaVar.a(i2);
            a2.a(aaVar);
        }
    }

    private void D() {
        E();
        G();
    }

    private void E() {
        IAuthAbility iAuthAbility;
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_SAAS_BROADCAST_FUSION_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")) == null || TextUtils.isEmpty(iAuthAbility.getAccessToken())) {
            return;
        }
        ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getXTTicket(new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomFragment.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.g$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass3 implements TicketCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Throwable th) throws Exception {
        }

        AnonymousClass3() {
        }

        @Override // com.bytedance.android.livehostapi.foundation.callback.TicketCallback
        public void onGetValidTicketInfo(String str, boolean z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((PreBroadcastApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PreBroadcastApi.class), PreBroadcastApi.class, "com.byted.broadcast.lite")).getPrecondition(str, "watch_v2", z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$3$chW_SVc1KwimlPO_Nw2JL_MHlGI
                public final void accept(Object obj) {
                    g.AnonymousClass3.this.a((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$3$DwmSi14zYLVvPVcms3_YzzwUQlA
                public final void accept(Object obj) {
                    g.AnonymousClass3.a((Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
            if (dVar.data != 0) {
                g.this.q = ((PreConditionResponse) ZeusTransformUtils.preCheckCast(dVar.data, PreConditionResponse.class, "com.byted.broadcast.lite")).getA();
                if (((PreConditionResponse) ZeusTransformUtils.preCheckCast(dVar.data, PreConditionResponse.class, "com.byted.broadcast.lite")).getB() != null) {
                    FusionGuideConfig b = ((PreConditionResponse) ZeusTransformUtils.preCheckCast(dVar.data, PreConditionResponse.class, "com.byted.broadcast.lite")).getB();
                    g.this.n = b.getA().intValue();
                    g.this.o = b.getB().intValue();
                    g.this.p = b.getC().intValue();
                    g.this.b(0);
                    com.bytedance.android.livesdk.ao.b.gP.setValue(b.getD());
                    com.bytedance.android.livesdk.ao.b.gQ.setValue(b.getE());
                    com.bytedance.android.livesdk.ao.b.gR.setValue(b.getF());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        if (this.m || this.n != i2 + 1 || TextUtils.isEmpty(this.q)) {
            return;
        }
        this.m = true;
        ((y) ZeusTransformUtils.preCheckCast(Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$5-P6mJ11oAzH0DxExZWTYe0hY5U
            public final void accept(Object obj) {
                g.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        F();
    }

    private void F() {
        if (!at.b(((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gO.getValue(), Long.class, "com.byted.broadcast.lite")).longValue())) {
            com.bytedance.android.livesdk.ao.b.gM.setValue(0);
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gM.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue >= this.o || intValue2 >= this.p) {
            return;
        }
        com.bytedance.android.livesdk.al.h.k().i().handle((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.q);
        com.bytedance.android.livesdk.ao.b.gM.setValue(Integer.valueOf(intValue + 1));
        com.bytedance.android.livesdk.ao.b.gN.setValue(Integer.valueOf(intValue2 + 1));
        com.bytedance.android.livesdk.ao.b.gO.setValue(Long.valueOf(System.currentTimeMillis()));
    }

    private void G() {
        ((y) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.provideservices.b().registerJsEventSubscriber("broadcast_merge_auth.auth_success").as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$wb-xLnMxzpjikmYzA-h6RyPnL_Q
            public final void accept(Object obj) {
                g.this.a((SubscriberJsEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SubscriberJsEvent subscriberJsEvent) throws Exception {
        if (subscriberJsEvent != null) {
            this.q = null;
            com.bytedance.android.livesdk.ao.b.gP.setValue(null);
            com.bytedance.android.livesdk.ao.b.gQ.setValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (a2 != null) {
            a2.a("is_other_channel");
        }
        if (getArguments() != null) {
            getArguments().putString("is_preview", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        }
        I();
    }

    private void I() {
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (a2 != null) {
            a2.a("is_other_channel");
        }
        com.bytedance.android.livesdk.u.b.i a3 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.j.class);
        if (a3 != null) {
            a3.a("is_other_channel");
            a3.a("IESLiveEffectAdTrackExtraServiceKey");
        }
        com.bytedance.android.livesdk.u.c.j.a().e();
    }

    public void onConfigurationChanged(Configuration configuration) {
        com.bytedance.android.livesdk.chatroom.viewmodule.l lVar;
        super.onConfigurationChanged(configuration);
        this.C = configuration.orientation == 2;
        B();
        if (this.c != null && (lVar = this.y) != null) {
            lVar.a(this.C);
        }
        if (com.bytedance.android.livesdk.slideuptip.b.e()) {
            Q();
        }
        b(this.C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i2) {
        int size;
        long j;
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getIntent().putExtra("has_page_slide", true);
        }
        if (ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveSlideEvent.class)) {
            if (ZeusTransformUtils.instanceOf(this.z, MultiRoomIdListProvider.class)) {
                size = this.z.size();
                j = ((MultiRoomIdListProvider) ZeusTransformUtils.preCheckCast(this.z, MultiRoomIdListProvider.class, "com.byted.broadcast.lite")).a(i2);
            } else {
                size = this.z.getRoomList() != null ? this.z.getRoomList().size() : 0;
                j = this.z.getRoomList() != null ? this.z.getRoomList().indexOf(Integer.valueOf(i2)) : 0L;
            }
            if (i2 < 0 || size <= i2 || j == 0 || !ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveSlideEvent.class)) {
                return;
            }
            ((ILiveSlideEvent) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ILiveSlideEvent.class, "com.byted.broadcast.lite")).onViewPagerSlide(i2, j);
        }
    }

    public void setVerticalCardFeedParams(List<LiveSwipeData> list, boolean z) {
        this.aq = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.ar = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J() {
        return ZeusTransformUtils.instanceOf(this.z, DrawRoomListProvider.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String K() {
        Bundle a2;
        Bundle arguments = getArguments();
        return (arguments == null || (a2 = h.a(arguments)) == null) ? "" : a2.getString("enter_from_merge", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String L() {
        Bundle a2;
        Bundle arguments = getArguments();
        return (arguments == null || (a2 = h.a(arguments)) == null) ? "" : a2.getString("enter_method", "");
    }

    private void M() {
        int indexOf;
        if (this.X != 0) {
            return;
        }
        ILiveRoomListProvider iLiveRoomListProvider = null;
        ILiveRoomListDataSource iLiveRoomListDataSource = this.e;
        if (iLiveRoomListDataSource != null && iLiveRoomListDataSource.getLiveRoomListProvider() != null) {
            iLiveRoomListProvider = this.e.getLiveRoomListProvider();
        }
        int currentItem = this.b.getCurrentItem();
        if (currentItem <= 0 || currentItem >= this.z.size() || iLiveRoomListProvider == null || (indexOf = iLiveRoomListProvider.indexOf(this.z.getRoomArgs(0))) < 0) {
            return;
        }
        iLiveRoomListProvider.alterSpecificItem(indexOf, ((DrawRoomListProvider) ZeusTransformUtils.preCheckCast(this.z, DrawRoomListProvider.class, "com.byted.broadcast.lite")).b(currentItem));
    }

    private void a(int i2, String str) {
        com.bytedance.android.livesdk.player.l lVar = this.Y;
        if (lVar != null) {
            lVar.a(new aj(i2, str, -1L));
        }
    }

    private void N() {
        if (this.f == null) {
            this.f = new IRoomAction() { // from class: com.bytedance.android.livesdk.chatroom.g_.4
                public void exitRoom() {
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity != null) {
                        CrossRoomCountdownProvider.a.a().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                        IHostCommerceServiceLive i2 = TTLiveSDKContext.getHostService().i();
                        if (i2 != null) {
                            try {
                                i2.sendMessage(new JSONObject().put("onExitRoom", true), (Function1) null);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        fragmentActivity.finish();
                    }
                }
            };
        }
        if (this.g == null) {
            this.g = new IRoomEventListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.5
                public void onDislikeItem(long j) {
                }

                public void onEnterRoom() {
                }

                public void onFirsFrame() {
                    g.this.O();
                }

                public void onLiveEnd(View view, View view2) {
                    aq.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                }

                public void onInteractionViewsAdapt(boolean z, View view, View view2, View view3, View view4) {
                    Window window;
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity == null || (window = ZeusTransformUtils.getWindow(fragmentActivity, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    if (z) {
                        if (n.a(fragmentActivity)) {
                            window.clearFlags(1024);
                            return;
                        }
                        return;
                    }
                    ZeusTransformUtils.getWindow(fragmentActivity, "com.byted.broadcast.lite").setFlags(1024, 1024);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (!NetworkUtils.isMobile((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || this.Q) {
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_network_on_mobile, "string", "ttlive_live_network_on_mobile"), 1, true);
        P();
        this.Q = true;
        com.bytedance.android.livesdk.config.u.a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        com.bytedance.android.livesdk.u.h.a().a("livesdk_no_wifi_toast", new Object[]{new s(), Room.class});
    }

    private void a(String str, long j, String str2) {
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (a2 == null || a2.a() == null || a2.a().get("enter_method") == null || getArguments() == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (TextUtils.isEmpty(str)) {
            str = arguments.getString("live.intent.extra.USER_ID");
        }
        String string = arguments.getString("livesdk_live_push_status", "");
        if (j == 0) {
            j = arguments.getLong("live.intent.extra.ROOM_ID", 0L);
        }
        if (a2.a().get("enter_method") == null || !TextUtils.equals(a2.a().get("enter_method").toString(), "push")) {
            return;
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_push_error", l.a.a().a("anchor_id", str).a("anchor_status", str2).a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)).a("push_lookup_status", string).b(), new Object[0]);
    }

    private void a(long j) {
        this.am.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$g$c2WpgxTsGXoPX5whfZkMcgBS_s0
            @Override // java.lang.Runnable
            public final void run() {
                g.this.Q();
            }
        }, j);
    }

    public AutoPageChangeManager c() {
        return this.J;
    }
}
