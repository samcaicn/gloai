package com.bytedance.android.livesdk.feed.squarefeed;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.feed.openui.view.HorizontalLiveListView;
import com.bytedance.android.livesdk.feed.openui.view.TTDislikeDialog;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.squarefeed.adapter.OpenFeedAdapter;
import com.bytedance.android.livesdk.feed.squarefeed.adapter.OpenFeedViewModelFactory;
import com.bytedance.android.livesdk.feed.squarefeed.ui.InterceptTouchLayout;
import com.bytedance.android.livesdk.feed.squarefeed.viewholder.IPreviewViewHolder;
import com.bytedance.android.livesdk.feed.squarefeed.vm.IOpenFeedViewModel;
import com.bytedance.android.livesdk.feed.squarefeed.vm.OpenFeedViewModel;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.ui.FeedTitleBar;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.constant.FeedChannel;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.HorFollowListParams;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: OpenFeedFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001yB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010@\u001a\u00020AH\u0002J\u0014\u0010B\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020E0CH\u0002J\b\u0010F\u001a\u00020DH\u0002J\u0018\u0010G\u001a\u00020A2\u0006\u00106\u001a\u0002072\u0006\u0010H\u001a\u00020\u000eH\u0002J\b\u0010I\u001a\u00020\u000eH\u0002J\b\u0010J\u001a\u00020\u0010H\u0016J\b\u0010K\u001a\u00020DH\u0016J\n\u0010L\u001a\u0004\u0018\u00010DH\u0016J\b\u0010M\u001a\u00020DH\u0016J\b\u0010N\u001a\u00020DH\u0016J\b\u0010O\u001a\u00020PH\u0016J\b\u0010Q\u001a\u00020RH\u0016J\n\u0010S\u001a\u0004\u0018\u00010TH\u0002J\b\u0010U\u001a\u00020\u000eH\u0016J\n\u0010V\u001a\u0004\u0018\u00010WH\u0016J\b\u0010X\u001a\u00020YH\u0016J\b\u0010Z\u001a\u00020\u0017H\u0002J\b\u0010[\u001a\u00020AH\u0002J\u0010\u0010\\u001a\u00020A2\u0006\u0010]\u001a\u00020^H\u0016J\b\u0010_\u001a\u00020*H\u0002J\u0010\u0010`\u001a\u00020A2\u0006\u0010a\u001a\u00020bH\u0002J\u0018\u0010c\u001a\u00020A2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020EH\u0016J\u0012\u0010g\u001a\u00020A2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\u0012\u0010j\u001a\u00020A2\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\b\u0010m\u001a\u00020AH\u0016J\u0010\u0010n\u001a\u00020A2\u0006\u0010o\u001a\u00020pH\u0002J\b\u0010q\u001a\u00020AH\u0016J\u001a\u0010r\u001a\u00020A2\u0006\u0010s\u001a\u00020^2\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\u0010\u0010t\u001a\u00020A2\u0006\u0010u\u001a\u00020*H\u0016J\b\u0010v\u001a\u00020AH\u0002J\b\u0010w\u001a\u00020AH\u0002J\b\u0010x\u001a\u00020*H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u0004\u0018\u00010 8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b!\u0010\"R\u001d\u0010$\u001a\u0004\u0018\u00010%8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b&\u0010'R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b-\u0010.R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u00106\u001a\u0004\u0018\u0001078TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\f\u001a\u0004\b8\u00109R\u001d\u0010;\u001a\u0004\u0018\u00010<8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b=\u0010>¨\u0006z"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/OpenFeedFragment;", "Lcom/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment;", "Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedActionCallback;", "()V", "adapter", "Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenFeedAdapter;", "contentContainer", "Lcom/bytedance/android/livesdk/feed/squarefeed/ui/InterceptTouchLayout;", "getContentContainer", "()Lcom/bytedance/android/livesdk/feed/squarefeed/ui/InterceptTouchLayout;", "contentContainer$delegate", "Lkotlin/Lazy;", "currentStayPosition", "", "currentTab", "Lcom/bytedance/android/livesdk/feed/model/ItemTab;", "dislikeRepository", "Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;", "getDislikeRepository", "()Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;", "dislikeRepository$delegate", "feedDataKey", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "getFeedDataKey", "()Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "feedDataKey$delegate", "feedTitleBar", "Lcom/bytedance/android/livesdk/feed/ui/FeedTitleBar;", "feedViewModel", "Lcom/bytedance/android/livesdk/feed/squarefeed/vm/OpenFeedViewModel;", "followListViewContainer", "Landroid/view/ViewGroup;", "getFollowListViewContainer", "()Landroid/view/ViewGroup;", "followListViewContainer$delegate", "followUserCount", "Landroid/widget/TextView;", "getFollowUserCount", "()Landroid/widget/TextView;", "followUserCount$delegate", "hasSyncGiftList", "", "mFeedTabRepository", "Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "getMFeedTabRepository", "()Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "mFeedTabRepository$delegate", "mPendingToPlay", "Ljava/lang/Runnable;", "mPerspectiveWindowListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "openFeedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "recyclerView$delegate", "refreshLayout", "Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "getRefreshLayout", "()Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "refreshLayout$delegate", "bindData", "", "buildEnterMap", "", "", "", "buildEnterSource", "checkAndPlay", "newPlayPosition", "findPlayPosition", "getCurrentItemTab", "getDrawFeedUrl", "getDrawerPage", "getEnterFromMerge", "getEnterMethod", "getFeedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "getHorFollowViewParams", "Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "getLayoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getLayoutRes", "getLiveConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "getRefreshTimeout", "", "initFeedDataKey", "initLiveGiftResource", "initView", "rootView", "Landroid/view/View;", "isPerspectiveEnable", "logDislike", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onAction", "action", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedActionCallback$FeedAction;", "param", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onRefreshStateChanged", "refreshState", "Lcom/bytedance/android/live/core/network/NetworkStat;", "onResume", "onViewCreated", "view", "setUserVisibleHint", "isVisibleToUser", "startPreview", "stopPreview", "supportFollowListInFeed", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedFragment extends BaseOpenFeedFragment implements IFeedLiveParams, IFeedActionCallback {
    public static final a a = new a(null);
    private OpenFeedParams b;
    private com.bytedance.android.livesdk.feed.k_.f d;
    private OpenFeedViewModel e;
    private OpenFeedAdapter g;
    private FeedTitleBar h;
    private boolean i;
    private RecyclerView.OnScrollListener p;
    private HashMap s;
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(m.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new s(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g m = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new r(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g n = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g o = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
    private int q = -1;
    private final Runnable r = (Runnable) ZeusTransformUtils.preCheckCast(new n(), Runnable.class, "com.byted.broadcast.lite");

    private final com.bytedance.android.livesdk.feed.repository.a D() {
        return (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(this.c.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void B() {
        HashMap hashMap = this.s;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public com.bytedance.android.livesdk.feed.k_.c C() {
        return (com.bytedance.android.livesdk.feed.k_.c) ZeusTransformUtils.preCheckCast(this.o.a(), com.bytedance.android.livesdk.feed.k_.c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public InterceptTouchLayout c() {
        return (InterceptTouchLayout) ZeusTransformUtils.preCheckCast(this.j.a(), InterceptTouchLayout.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public ViewGroup e() {
        return (ViewGroup) ZeusTransformUtils.preCheckCast(this.k.a(), ViewGroup.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public BannerSwipeRefreshLayout f() {
        return (BannerSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(this.l.a(), BannerSwipeRefreshLayout.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String k() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public RecyclerView m() {
        return (RecyclerView) ZeusTransformUtils.preCheckCast(this.m.a(), RecyclerView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public TextView n() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.n.a(), TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/live/core/network/NetworkStat;", "Lkotlin/ParameterName;", "name", "refreshState", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class b extends kotlin.jvm.internal.j implements Function1<com.bytedance.android.live.core.d.b, ab> {
        b(OpenFeedFragment openFeedFragment) {
            super(1, openFeedFragment);
        }

        public final String getName() {
            return "onRefreshStateChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(OpenFeedFragment.class);
        }

        public final String getSignature() {
            return "onRefreshStateChanged(Lcom/bytedance/android/live/core/network/NetworkStat;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.live.core.d.b bVar) {
            kotlin.jvm.internal.l.d(bVar, "p1");
            ((OpenFeedFragment) ZeusTransformUtils.preCheckCast(this.receiver, OpenFeedFragment.class, "com.byted.broadcast.lite")).a(bVar);
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function1<Room, ab> {
        o() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Room room) {
            kotlin.jvm.internal.l.d(room, "room");
            OpenFeedFragment.c(OpenFeedFragment.this).a(OpenFeedFragment.this.C(), String.valueOf(room.getId()));
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenFeedFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_douyin, "string", "ttlive_feed_dislike_video_douyin"));
            OpenFeedFragment.this.a(room);
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "error", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function2<Room, Throwable, ab> {
        p() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"), (Throwable) ZeusTransformUtils.preCheckCast(obj2, Throwable.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Room room, Throwable th) {
            kotlin.jvm.internal.l.d(room, "<anonymous parameter 0>");
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenFeedFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    public static final /* synthetic */ OpenFeedAdapter a(OpenFeedFragment openFeedFragment) {
        OpenFeedAdapter openFeedAdapter = openFeedFragment.g;
        if (openFeedAdapter == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        return openFeedAdapter;
    }

    public static final /* synthetic */ OpenFeedViewModel c(OpenFeedFragment openFeedFragment) {
        OpenFeedViewModel openFeedViewModel = openFeedFragment.e;
        if (openFeedViewModel == null) {
            kotlin.jvm.internal.l.c("feedViewModel");
        }
        return openFeedViewModel;
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/tab/repository/FeedTabRepository;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.livesdk.feed.tab.b.c> {
        public static final m a = new m();

        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.feed.tab.b.c invoke() {
            return com.bytedance.android.livesdk.feed.tab.b.c.a();
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.livesdk.feed.dislike.a> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.feed.dislike.a invoke() {
            return new com.bytedance.android.livesdk.feed.dislike.a((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/OpenFeedFragment$Companion;", "", "()V", "PREVIEW_DELAY_TIME", "", "newInstance", "Landroidx/fragment/app/Fragment;", "params", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Fragment a(OpenFeedParams openFeedParams) {
            kotlin.jvm.internal.l.d(openFeedParams, "params");
            OpenFeedFragment openFeedFragment = new OpenFeedFragment();
            openFeedFragment.b = openFeedParams;
            return (Fragment) ZeusTransformUtils.preCheckCast(openFeedFragment, Fragment.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/ui/InterceptTouchLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<InterceptTouchLayout> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterceptTouchLayout invoke() {
            View b = OpenFeedFragment.this.getB();
            if (b != null) {
                return (InterceptTouchLayout) ZeusTransformUtils.preCheckCast(b.findViewById(ZeusTransformUtils.mapRes(R.id.interceptor_layout, "id", "interceptor_layout")), InterceptTouchLayout.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/ViewGroup;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<ViewGroup> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewGroup invoke() {
            View b = OpenFeedFragment.this.getB();
            if (b != null) {
                return (ViewGroup) ZeusTransformUtils.preCheckCast(b.findViewById(ZeusTransformUtils.mapRes(R.id.follow_view_container, "id", "follow_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<BannerSwipeRefreshLayout> {
        s() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BannerSwipeRefreshLayout invoke() {
            View b = OpenFeedFragment.this.getB();
            if (b != null) {
                return (BannerSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(b.findViewById(ZeusTransformUtils.mapRes(R.id.swipe_refresh, "id", "swipe_refresh")), BannerSwipeRefreshLayout.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/recyclerview/widget/RecyclerView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<RecyclerView> {
        r() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RecyclerView invoke() {
            View b = OpenFeedFragment.this.getB();
            if (b != null) {
                return (RecyclerView) ZeusTransformUtils.preCheckCast(b.findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list")), RecyclerView.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<TextView> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            View b = OpenFeedFragment.this.getB();
            if (b != null) {
                return (TextView) ZeusTransformUtils.preCheckCast(b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_follow_user_count, "id", "tv_follow_user_count")), TextView.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.livesdk.feed.k_.c> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.feed.k_.c invoke() {
            return OpenFeedFragment.this.N();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public int r() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_open_fragment, "layout", "ttlive_feed_open_fragment");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment, com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String i() {
        OpenFeedParams openFeedParams = this.b;
        if ((openFeedParams != null ? openFeedParams.getFeedType() : null) == FeedType.FOLLOW_FEED) {
            return "homepage_follow";
        }
        OpenFeedParams openFeedParams2 = this.b;
        if (openFeedParams2 == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(openFeedParams2.getChannelName(), CharSequence.class, "com.byted.broadcast.lite")) || kotlin.jvm.internal.l.a(FeedChannel.DEFAULT.getChannelName(), openFeedParams2.getChannelName())) {
            return "live_channel";
        }
        return "live_channel_" + openFeedParams2.getChannelName();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public long s() {
        kotlin.jvm.internal.l.b(LiveFeedSettings.MAIN_REFRESH_TIME_OUT, "LiveFeedSettings.MAIN_REFRESH_TIME_OUT");
        return ((Number) ZeusTransformUtils.preCheckCast(r0.getValue(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void onCreate(Bundle savedInstanceState) {
        FeedStyle feedStyle;
        super.onCreate(savedInstanceState);
        ViewModel viewModel = ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), w()).get(OpenFeedViewModel.class);
        kotlin.jvm.internal.l.b(viewModel, "ViewModelProviders.of(th…eedViewModel::class.java)");
        this.e = (OpenFeedViewModel) ZeusTransformUtils.preCheckCast(viewModel, OpenFeedViewModel.class, "com.byted.broadcast.lite");
        OpenFeedParams openFeedParams = this.b;
        if (openFeedParams == null || (feedStyle = openFeedParams.getFeedStyle()) == null) {
            feedStyle = FeedStyle.SINGLE_LIST_X;
        }
        this.g = new OpenFeedViewModelFactory(feedStyle, (IFeedLiveParams) ZeusTransformUtils.preCheckCast(this, IFeedLiveParams.class, "com.byted.broadcast.lite"), C(), a(), (IFeedActionCallback) ZeusTransformUtils.preCheckCast(this, IFeedActionCallback.class, "com.byted.broadcast.lite")).a();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        OpenFeedAdapter openFeedAdapter = this.g;
        if (openFeedAdapter == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        openFeedAdapter.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void a(View view) {
        RecyclerView m2;
        RecyclerView m3;
        kotlin.jvm.internal.l.d(view, "rootView");
        this.h = (FeedTitleBar) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.feed_title_bar, "id", "feed_title_bar")), FeedTitleBar.class, "com.byted.broadcast.lite");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container"));
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        RecyclerView m4 = m();
        if (m4 != null) {
            m4.setLayoutManager(F());
        }
        OpenFeedAdapter openFeedAdapter = this.g;
        if (openFeedAdapter == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        com.bytedance.android.livesdk.feed.k_.c C = C();
        OpenFeedViewModel openFeedViewModel = this.e;
        if (openFeedViewModel == null) {
            kotlin.jvm.internal.l.c("feedViewModel");
        }
        openFeedAdapter.a(C, openFeedViewModel.k());
        OpenFeedAdapter openFeedAdapter2 = this.g;
        if (openFeedAdapter2 == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        OpenFeedViewModel openFeedViewModel2 = this.e;
        if (openFeedViewModel2 == null) {
            kotlin.jvm.internal.l.c("feedViewModel");
        }
        openFeedAdapter2.a((com.bytedance.android.live.core.e.d.a) ZeusTransformUtils.preCheckCast(openFeedViewModel2, com.bytedance.android.live.core.e.d.a_.class, "com.byted.broadcast.lite"));
        RecyclerView m5 = m();
        if (m5 != null) {
            OpenFeedAdapter openFeedAdapter3 = this.g;
            if (openFeedAdapter3 == null) {
                kotlin.jvm.internal.l.c("adapter");
            }
            m5.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(openFeedAdapter3, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView m6 = m();
        if (m6 != null) {
            m6.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new k(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        }
        if (J()) {
            RecyclerView.OnScrollListener onScrollListener = (RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new l(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite");
            this.p = onScrollListener;
            if (onScrollListener != null && (m3 = m()) != null) {
                m3.addOnScrollListener(onScrollListener);
            }
        }
        OpenFeedParams openFeedParams = this.b;
        if (openFeedParams != null) {
            if ((openFeedParams != null ? openFeedParams.getFeedStyle() : null) == FeedStyle.SIMPLE_LIST && (m2 = m()) != null) {
                m2.setPadding(an.a(12.0f), 0, an.a(12.0f), 0);
            }
        }
        A();
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/OpenFeedFragment$initView$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "onScrolled", "dx", "dy", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends RecyclerView.OnScrollListener {
        k() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            int i;
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                OpenFeedFragment.a(OpenFeedFragment.this).n();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (!ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class) || (i = ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPositions((int[]) null)[0]) < 0 || 2 < i) {
                    return;
                }
                ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite")).invalidateSpanAssignments();
                return;
            }
            OpenFeedFragment.a(OpenFeedFragment.this).o();
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            if (dx > 0 || dy > 0) {
                OpenFeedFragment.a(OpenFeedFragment.this).o();
            }
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/OpenFeedFragment$initView$2", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends RecyclerView.OnScrollListener {
        l() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                OpenFeedFragment.this.a(recyclerView, OpenFeedFragment.this.E());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public boolean t() {
        OpenFeedParams openFeedParams = this.b;
        return kotlin.jvm.internal.l.a(openFeedParams != null ? openFeedParams.getSupportFollowListInFeed() : null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RecyclerView recyclerView, int i2) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        if (!getUserVisibleHint() || i2 == -1) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            throw new u("null cannot be cast to non-null type android.support.v7.widget.GridLayoutManager");
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
        int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition() + 1;
        for (int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition < findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
            if (findFirstVisibleItemPosition != i2 && (findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(findFirstVisibleItemPosition)) != null && ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, IPreviewViewHolder.class)) {
                ((IPreviewViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, IPreviewViewHolder.class, "com.byted.broadcast.lite")).M_();
            }
        }
        int i3 = this.q;
        if (i2 == i3) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(i3);
            if (findViewHolderForAdapterPosition2 == null || !ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition2, IPreviewViewHolder.class)) {
                return;
            }
            ((IPreviewViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition2, IPreviewViewHolder.class, "com.byted.broadcast.lite")).L_();
            return;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition3 = recyclerView.findViewHolderForAdapterPosition(i2);
        if (findViewHolderForAdapterPosition3 == null || !ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition3, IPreviewViewHolder.class)) {
            return;
        }
        ((IPreviewViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition3, IPreviewViewHolder.class, "com.byted.broadcast.lite")).L_();
        this.q = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E() {
        RecyclerView m2;
        int i2;
        if (m() != null && (m2 = m()) != null) {
            RecyclerView.LayoutManager layoutManager = m2.getLayoutManager();
            if (layoutManager == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.GridLayoutManager");
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
            int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            int height = m2.getHeight() / 2;
            if (findFirstVisibleItemPosition < findLastVisibleItemPosition) {
                View findViewByPosition = gridLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                if (findViewByPosition != null && findViewByPosition.getTop() <= height && findViewByPosition.getBottom() >= height) {
                    return findFirstVisibleItemPosition;
                }
                if (findViewByPosition != null && findViewByPosition.getTop() > height && findFirstVisibleItemPosition - 1 >= 0) {
                    View findViewByPosition2 = gridLayoutManager.findViewByPosition(i2);
                    if (findViewByPosition2 == null) {
                        return findFirstVisibleItemPosition;
                    }
                    kotlin.jvm.internal.l.b(findViewByPosition2, "layoutManager.findViewBy…              ?: return i");
                    return findViewByPosition.getTop() - height < height - findViewByPosition2.getBottom() ? findFirstVisibleItemPosition : i2;
                }
                return gridLayoutManager.findFirstCompletelyVisibleItemPosition();
            }
        }
        return -1;
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/OpenFeedFragment$getLayoutManager$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends GridLayoutManager.SpanSizeLookup {
        j() {
        }

        public int getSpanSize(int position) {
            return OpenFeedFragment.a(OpenFeedFragment.this).getItemViewType(position) == ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small") ? 1 : 2;
        }
    }

    private final RecyclerView.LayoutManager F() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        gridLayoutManager.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) ZeusTransformUtils.preCheckCast(new j(), GridLayoutManager.SpanSizeLookup.class, "com.byted.broadcast.lite"));
        return (RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(gridLayoutManager, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        View findViewById;
        Boolean enableFeedBackIcon;
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        G();
        OpenFeedParams openFeedParams = this.b;
        if (openFeedParams != null) {
            boolean z = true;
            if (openFeedParams.getEnableFeedTitle()) {
                FeedTitleBar feedTitleBar = this.h;
                if (feedTitleBar != null) {
                    feedTitleBar.setVisibility(0);
                }
                FeedTitleBar feedTitleBar2 = this.h;
                if (feedTitleBar2 != null) {
                    OpenFeedParams openFeedParams2 = this.b;
                    String feedTitle = openFeedParams2 != null ? openFeedParams2.getFeedTitle() : null;
                    OpenFeedParams openFeedParams3 = this.b;
                    Drawable feedBackIcon = openFeedParams3 != null ? openFeedParams3.getFeedBackIcon() : null;
                    OpenFeedParams openFeedParams4 = this.b;
                    if (openFeedParams4 != null && (enableFeedBackIcon = openFeedParams4.getEnableFeedBackIcon()) != null) {
                        z = enableFeedBackIcon.booleanValue();
                    }
                    feedTitleBar2.a(feedTitle, feedBackIcon, z);
                }
                FeedTitleBar feedTitleBar3 = this.h;
                if (feedTitleBar3 != null) {
                    feedTitleBar3.setBackOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new q(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
        }
        FeedTitleBar feedTitleBar4 = this.h;
        if (feedTitleBar4 != null) {
            feedTitleBar4.setVisibility(8);
        }
        View b2 = getB();
        if (b2 == null || (findViewById = b2.findViewById(ZeusTransformUtils.mapRes(R.id.feed_divider, "id", "feed_divider"))) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenFeedFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        }
    }

    private final void G() {
        Observable<Object> d2;
        OpenFeedViewModel openFeedViewModel = this.e;
        if (openFeedViewModel == null) {
            kotlin.jvm.internal.l.c("feedViewModel");
        }
        IOpenFeedViewModel.a.a(openFeedViewModel, C(), M(), L(), null, 8, null);
        HorizontalLiveListView p2 = getD();
        if (p2 != null) {
            p2.refresh();
        }
        OpenFeedViewModel openFeedViewModel2 = this.e;
        if (openFeedViewModel2 == null) {
            kotlin.jvm.internal.l.c("feedViewModel");
        }
        if (openFeedViewModel2 != null) {
            LiveData c2 = openFeedViewModel2.c();
            kotlin.jvm.internal.l.b(c2, "it.refreshStat()");
            com.bytedance.android.livesdk.feed.squarefeed.h.a(this, c2, (Function1) ZeusTransformUtils.preCheckCast(new b((OpenFeedFragment) ZeusTransformUtils.preCheckCast(this, OpenFeedFragment.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.feed.q.h q2 = getI();
        a((q2 == null || (d2 = q2.d()) == null) ? null : d2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
        BannerSwipeRefreshLayout f2 = f();
        if (f2 != null) {
            f2.setOnRefreshListener((b.InterfaceC0030b) ZeusTransformUtils.preCheckCast(new d(), b.InterfaceC0030b.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Object> {
        c() {
        }

        public final void accept(Object obj) {
            OpenFeedViewModel c = OpenFeedFragment.c(OpenFeedFragment.this);
            if (c != null) {
                c.a("enter_auto");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onRefresh"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements b.InterfaceC0030b {
        d() {
        }

        @Override // com.bytedance.android.live.uikit.refresh.b.InterfaceC0030b
        public final void onRefresh() {
            OpenFeedViewModel c = OpenFeedFragment.c(OpenFeedFragment.this);
            if (c != null) {
                c.a("feed_refresh");
            }
            if (OpenFeedFragment.this.getD() != null) {
                OpenFeedFragment.this.a(true);
            }
            HorizontalLiveListView p = OpenFeedFragment.this.getD();
            if (p != null) {
                p.refresh();
            }
            if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenFeedFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                return;
            }
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenFeedFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.core.d.b bVar) {
        BannerSwipeRefreshLayout f2;
        BannerSwipeRefreshLayout f3;
        BannerSwipeRefreshLayout f4;
        if (bVar.a() && (f4 = f()) != null && !f4.a()) {
            BannerSwipeRefreshLayout f5 = f();
            if (f5 != null) {
                f5.setRefreshing(true);
            }
        } else if (!bVar.a() && (f2 = f()) != null && f2.a() && (f3 = f()) != null) {
            f3.setRefreshing(false);
        }
        if (bVar.a == b.a.b) {
            I();
        }
        if (bVar.a()) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_IS_LOAD_GIFT_AFTER_FEED_END;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_IS_LOAD_GIFT_AFTER_FEED_END");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_IS_…GIFT_AFTER_FEED_END.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                K();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void onResume() {
        super.onResume();
        I();
    }

    public void onPause() {
        super.onPause();
        H();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            I();
        } else {
            H();
        }
    }

    private final void H() {
        RecyclerView m2;
        if (!getF() || m() == null || (m2 = m()) == null) {
            return;
        }
        m2.removeCallbacks(this.r);
        RecyclerView.LayoutManager layoutManager = m2.getLayoutManager();
        if (layoutManager == null) {
            throw new u("null cannot be cast to non-null type android.support.v7.widget.GridLayoutManager");
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
        int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition() + 1;
        for (int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition < findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = m2.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
            if (findViewHolderForAdapterPosition != null && ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, IPreviewViewHolder.class)) {
                ((IPreviewViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, IPreviewViewHolder.class, "com.byted.broadcast.lite")).M_();
            }
        }
    }

    private final void I() {
        RecyclerView m2 = m();
        if (m2 != null) {
            m2.removeCallbacks(this.r);
        }
        RecyclerView m3 = m();
        if (m3 != null) {
            m3.postDelayed(this.r, 1000L);
        }
    }

    /* compiled from: OpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.g$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView.OnScrollListener onScrollListener;
            RecyclerView.Adapter adapter;
            RecyclerView.Adapter adapter2;
            if (OpenFeedFragment.this.isResumed() && OpenFeedFragment.this.getUserVisibleHint()) {
                RecyclerView m = OpenFeedFragment.this.m();
                if (((m == null || (adapter2 = m.getAdapter()) == null) ? null : Integer.valueOf(adapter2.getItemCount())) != null) {
                    RecyclerView m2 = OpenFeedFragment.this.m();
                    if ((m2 == null || (adapter = m2.getAdapter()) == null || adapter.getItemCount() != 0) && OpenFeedFragment.this.J() && (onScrollListener = OpenFeedFragment.this.p) != null) {
                        RecyclerView m3 = OpenFeedFragment.this.m();
                        if (m3 == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        onScrollListener.onScrollStateChanged(m3, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean J() {
        OpenFeedParams openFeedParams = this.b;
        return (openFeedParams != null ? openFeedParams.getFeedStyle() : null) == FeedStyle.SINGLE_LIST_X;
    }

    private final void K() {
        if (this.i) {
            return;
        }
        this.i = true;
        if (TTLiveService.getLiveService() != null) {
            TTLiveSDK.initGiftResource();
        }
    }

    private final Map<String, Object> L() {
        String channelName;
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        OpenFeedParams openFeedParams = this.b;
        if ((openFeedParams != null ? openFeedParams.getFeedType() : null) == FeedType.FOLLOW_FEED) {
            map.put("content_type", 3);
        } else {
            map.put("content_type", 0);
        }
        OpenFeedParams openFeedParams2 = this.b;
        if ((openFeedParams2 != null ? openFeedParams2.getFeedStyle() : null) == FeedStyle.SINGLE_LIST_X) {
            map.put("style", Integer.valueOf(FeedApi.a.a.a()));
        } else {
            OpenFeedParams openFeedParams3 = this.b;
            if ((openFeedParams3 != null ? openFeedParams3.getFeedStyle() : null) == FeedStyle.SIMPLE_LIST) {
                map.put("style", Integer.valueOf(FeedApi.a.f.a()));
            }
        }
        OpenFeedParams openFeedParams4 = this.b;
        if (openFeedParams4 != null && (channelName = openFeedParams4.getChannelName()) != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(channelName, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                OpenFeedParams openFeedParams5 = this.b;
                if (openFeedParams5 == null) {
                    kotlin.jvm.internal.l.a();
                }
                String channelName2 = openFeedParams5.getChannelName();
                if (channelName2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                map.put("channel_name", channelName2);
            }
        }
        return map;
    }

    private final String M() {
        String str;
        OpenFeedParams openFeedParams = this.b;
        if ((openFeedParams != null ? openFeedParams.getFeedStyle() : null) == FeedStyle.SINGLE_LIST_X) {
            str = "live_card";
        } else {
            OpenFeedParams openFeedParams2 = this.b;
            str = (openFeedParams2 != null ? openFeedParams2.getFeedStyle() : null) == FeedStyle.SIMPLE_LIST ? "main_tab" : "";
        }
        return i() + '-' + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.livesdk.feed.k_.c N() {
        String str;
        String a2;
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_live, "string", "ttlive_feed_live"));
        long j2 = 0;
        if (this.b != null) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_FEED_URL_USE_NEW;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_URL_USE_NEW");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LIVE_FEED_URL_USE_NEW.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                String i2 = i();
                String j3 = j();
                OpenFeedParams openFeedParams = this.b;
                if (openFeedParams == null) {
                    kotlin.jvm.internal.l.a();
                }
                a2 = com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a(i2, j3, openFeedParams.getFeedType());
            } else {
                OpenFeedParams openFeedParams2 = this.b;
                if (openFeedParams2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                int i3 = 1000;
                if (openFeedParams2.getFeedType() == FeedType.FOLLOW_FEED) {
                    i3 = 1001;
                } else {
                    OpenFeedParams openFeedParams3 = this.b;
                    if (openFeedParams3 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (openFeedParams3.getFeedType() != FeedType.COMMON_FEED) {
                        OpenFeedParams openFeedParams4 = this.b;
                        if (openFeedParams4 == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        if (openFeedParams4.getFeedType() == FeedType.HOT_FEED) {
                            OpenFeedParams openFeedParams5 = this.b;
                            if (openFeedParams5 == null) {
                                kotlin.jvm.internal.l.a();
                            }
                            if (openFeedParams5.getFeedStyle() == FeedStyle.SIMPLE_LIST) {
                                i3 = 1002;
                            }
                        }
                    }
                }
                a2 = com.bytedance.android.live.core.utils.FeedUrl.a.a(i3);
            }
            a(a2);
        } else {
            List<com.bytedance.android.livesdk.feed.k_.f> d2 = D().d();
            if (d2 != null && (!((Collection) ZeusTransformUtils.preCheckCast(d2, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                com.bytedance.android.livesdk.feed.k_.f fVar = (com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(d2.get(0), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite");
                this.d = fVar;
                if (fVar == null || (str = fVar.b()) == null) {
                    str = "";
                }
                a(str);
                com.bytedance.android.livesdk.feed.k_.f fVar2 = this.d;
                if (fVar2 == null || (a3 = fVar2.e()) == null) {
                    a3 = "";
                }
                com.bytedance.android.livesdk.feed.k_.f fVar3 = this.d;
                if (fVar3 != null) {
                    j2 = fVar3.h();
                }
            }
        }
        com.bytedance.android.livesdk.feed.k_.c a4 = com.bytedance.android.livesdk.feed.k_.c.a(a3, getJ(), j2);
        kotlin.jvm.internal.l.b(a4, "FeedDataKey.buildKey(name, feedUrl, tabId)");
        return a4;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    /* renamed from: d */
    public com.bytedance.android.livesdk.feed.k_.f getQ() {
        com.bytedance.android.livesdk.feed.k_.f fVar = this.d;
        return fVar != null ? fVar : new com.bytedance.android.livesdk.feed.k_.f();
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public FeedType g() {
        FeedType feedType;
        OpenFeedParams openFeedParams = this.b;
        return (openFeedParams == null || (feedType = openFeedParams.getFeedType()) == null) ? FeedType.COMMON_FEED : feedType;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public LiveCoverConfig h() {
        OpenFeedParams openFeedParams = this.b;
        if ((openFeedParams != null ? openFeedParams.getFeedStyle() : null) == FeedStyle.SINGLE_LIST_X) {
            OpenFeedParams openFeedParams2 = this.b;
            if (openFeedParams2 == null) {
                kotlin.jvm.internal.l.a();
            }
            boolean enableOperationLabel = openFeedParams2.getEnableOperationLabel();
            OpenFeedParams openFeedParams3 = this.b;
            if (openFeedParams3 == null) {
                kotlin.jvm.internal.l.a();
            }
            boolean enableContentLabel = openFeedParams3.getEnableContentLabel();
            OpenFeedParams openFeedParams4 = this.b;
            if (openFeedParams4 == null) {
                kotlin.jvm.internal.l.a();
            }
            boolean enableCategoryLabel = openFeedParams4.getEnableCategoryLabel();
            OpenFeedParams openFeedParams5 = this.b;
            LiveCoverConfigExtend liveCoverConfigExtend = new LiveCoverConfigExtend(enableOperationLabel, enableContentLabel, enableCategoryLabel, null, false, false, (openFeedParams5 == null || openFeedParams5.getEnableFeedTitle()) ? false : true, 56, null);
            OpenFeedParams openFeedParams6 = this.b;
            liveCoverConfigExtend.a(openFeedParams6 != null ? openFeedParams6.getLiveTagColor() : null);
            OpenFeedParams openFeedParams7 = this.b;
            liveCoverConfigExtend.b(openFeedParams7 != null ? openFeedParams7.getLiveTagRadius() : null);
            return (LiveCoverConfig) ZeusTransformUtils.preCheckCast(liveCoverConfigExtend, LiveCoverConfig.class, "com.byted.broadcast.lite");
        }
        OpenFeedParams openFeedParams8 = this.b;
        if ((openFeedParams8 != null ? openFeedParams8.getFeedStyle() : null) == FeedStyle.SIMPLE_LIST) {
            OpenFeedParams openFeedParams9 = this.b;
            if (openFeedParams9 == null) {
                kotlin.jvm.internal.l.a();
            }
            boolean enableContentLabel2 = openFeedParams9.getEnableContentLabel();
            OpenFeedParams openFeedParams10 = this.b;
            boolean z = (openFeedParams10 != null ? openFeedParams10.getFeedType() : null) == FeedType.HOT_FEED;
            OpenFeedParams openFeedParams11 = this.b;
            LiveCoverConfigExtend liveCoverConfigExtend2 = new LiveCoverConfigExtend(false, enableContentLabel2, false, null, false, z, (openFeedParams11 == null || openFeedParams11.getEnableFeedTitle()) ? false : true, 29, null);
            OpenFeedParams openFeedParams12 = this.b;
            liveCoverConfigExtend2.a(openFeedParams12 != null ? openFeedParams12.getLiveTagColor() : null);
            return (LiveCoverConfig) ZeusTransformUtils.preCheckCast(liveCoverConfigExtend2, LiveCoverConfig.class, "com.byted.broadcast.lite");
        }
        return new LiveCoverConfig(false, false, false, 7, (kotlin.jvm.internal.g) null);
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback
    public void a(IFeedActionCallback.b bVar, Object obj) {
        kotlin.jvm.internal.l.d(bVar, "action");
        kotlin.jvm.internal.l.d(obj, "param");
        if (bVar == IFeedActionCallback.b.DISLIKE_ROOM && ZeusTransformUtils.instanceOf(obj, IFeedActionCallback.a.class)) {
            OpenFeedParams openFeedParams = this.b;
            if ((openFeedParams != null ? openFeedParams.getFeedStyle() : null) != FeedStyle.SINGLE_LIST_X || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context, "context!!");
            new TTDislikeDialog(context, ((IFeedActionCallback.a) ZeusTransformUtils.preCheckCast(obj, IFeedActionCallback.a.class, "com.byted.broadcast.lite")).getA(), i(), j(), ((IFeedActionCallback.a) ZeusTransformUtils.preCheckCast(obj, IFeedActionCallback.a.class, "com.byted.broadcast.lite")).getB(), (Function1) ZeusTransformUtils.preCheckCast(new o(), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new p(), Function2.class, "com.byted.broadcast.lite")).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room) {
        String i2 = i();
        String j2 = j();
        if (j2 == null) {
            j2 = "";
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", i2);
        map.put("enter_method", j2);
        String ownerUserId = room.getOwnerUserId();
        if (ownerUserId == null) {
            ownerUserId = "";
        }
        map.put("anchor_id", ownerUserId);
        String valueOf = String.valueOf(room.getRoomId());
        if (valueOf == null) {
            valueOf = "";
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, valueOf);
        map.put("action_type", "click");
        String requestId = room.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        String log_pb = room.getLog_pb();
        if (log_pb == null) {
            log_pb = "";
        }
        map.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
        String ownerUserId2 = room.getOwnerUserId();
        map.put("to_user_id", ownerUserId2 != null ? ownerUserId2 : "");
        map.put("room_in_or_out", "out");
        map.put("is_ad", "no_ad");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_dislike", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class, com.bytedance.android.livesdk.log.model.j.a()});
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String j() {
        OpenFeedParams openFeedParams = this.b;
        return (openFeedParams != null ? openFeedParams.getFeedStyle() : null) == FeedStyle.SINGLE_LIST_X ? "live_card" : "";
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String l() {
        return getJ();
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.BaseOpenFeedFragment
    public HorFollowListParams u() {
        return new HorFollowListParams.Builder(i()).backgroundColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_feed_bg, "color", "ttlive_feed_bg"))).build();
    }
}
