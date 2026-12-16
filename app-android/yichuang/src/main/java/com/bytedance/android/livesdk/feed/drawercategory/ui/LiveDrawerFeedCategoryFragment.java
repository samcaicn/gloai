package com.bytedance.android.livesdk.feed.drawercategory.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.fresco.ImageTypeRecorder;
import com.bytedance.android.live.core.utils.t;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedPageCallback;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.drawercategory.LiveDrawerTabRepository;
import com.bytedance.android.livesdk.feed.drawercategory.adapter.LiveDrawerCategoryAdapter;
import com.bytedance.android.livesdk.feed.drawercategory.adapter.LiveDrawerCategoryAdapterProvider;
import com.bytedance.android.livesdk.feed.drawercategory.vm.LiveDrawerTabViewModel;
import com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.u;

/* compiled from: LiveDrawerFeedCategoryFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u001d\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B)\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0006\u0010,\u001a\u00020-J\n\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020\u0013H\u0014J\b\u00101\u001a\u00020\u0017H\u0016J\b\u00102\u001a\u000203H\u0014J\b\u00104\u001a\u00020\u0006H\u0016J\b\u00105\u001a\u00020\u0017H\u0016J\n\u00106\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u00107\u001a\u00020\u0017H\u0016J\b\u00108\u001a\u00020\u0017H\u0016J\b\u00109\u001a\u00020:H\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020=0<H\u0016J\b\u0010>\u001a\u00020\u0006H\u0016J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020BH\u0016J\b\u0010C\u001a\u00020\u0017H\u0016J\b\u0010D\u001a\u00020EH\u0014J\b\u0010F\u001a\u00020GH\u0014J\b\u0010H\u001a\u00020 H\u0014J\n\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u0010\u0010K\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017H\u0016J\b\u0010M\u001a\u00020\u0017H\u0016J\u0010\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001bH\u0002J\u0010\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020 H\u0016J\b\u0010S\u001a\u00020-H\u0014J\u0012\u0010T\u001a\u00020O2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J&\u0010W\u001a\u0004\u0018\u00010\u001b2\u0006\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010[2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\b\u0010\\\u001a\u00020OH\u0016J\u001a\u0010]\u001a\u00020O2\b\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010`\u001a\u00020:H\u0016J\b\u0010a\u001a\u00020OH\u0002J\b\u0010b\u001a\u00020OH\u0002J\b\u0010c\u001a\u00020OH\u0016J\u001a\u0010d\u001a\u00020O2\u0006\u0010e\u001a\u00020\u001b2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0006\u0010f\u001a\u00020OJ\u0010\u0010g\u001a\u00020O2\u0006\u0010h\u001a\u00020-H\u0017J\b\u0010i\u001a\u00020\u0017H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;", "Lcom/bytedance/android/livesdk/feed/drawerfeed/BaseDrawerFeedFragment;", "Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "Lcom/bytedance/android/livesdk/feed/drawerfeed/repository/LiveDrawerFeedRepository$IDrawerFeedRepositoryCallback;", "Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedTabCallback;", "itemTab", "Lcom/bytedance/android/livesdk/feed/model/ItemTab;", "drawerAction", "Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "tabViewModel", "Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;", "callBack", "Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;", "(Lcom/bytedance/android/livesdk/feed/model/ItemTab;Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;)V", "categoryAdapter", "Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerCategoryAdapter;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "dataModel", "Lcom/bytedance/android/livesdk/feed/viewmodel/FragmentFeedViewModel;", "dislikeModel", "Lcom/bytedance/android/livesdk/feed/viewmodel/DislikeTipViewModel;", "drawUrl", "", "liveFeedViewModel", "Lcom/bytedance/android/livesdk/feed/viewmodel/LiveFeedViewModel;", "loginLayout", "Landroid/view/View;", "loginObserver", "com/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$loginObserver$1", "Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$loginObserver$1;", "scrollOffset", "", "getScrollOffset", "()I", "setScrollOffset", "(I)V", "scrollPosition", "getScrollPosition", "setScrollPosition", "swipeRefresh", "Lcom/bytedance/android/livesdk/chatroom/ui/pullrefresh/DoubleBallSwipeRefreshLayout;", "timeOutRefreshViewModel", "Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTimeOutRefreshViewModel;", "canShowStartLive", "", "createDataVMFactory", "Lcom/bytedance/android/livesdk/feed/viewmodel/FeedViewModelFactory;", "createDataViewModel", "event", "getAdapter", "Lcom/bytedance/android/livesdk/feed/adapter/BaseFeedAdapter;", "getCurrentItemTab", "getDrawFeedUrl", "getDrawerPage", "getEnterFromMerge", "getEnterMethod", "getExtraId", "", "getExtraMap", "", "", "getFeedTabItem", "getFeedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "getFollowRoomList", "", "getInnerReqFrom", "getItemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getLayoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getLayoutRes", "getLiveConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "getLoadMoreUrl", "backUrl", "getReqFrom", "initView", "", "rootView", "isItemFromFeed", "position", "needDelayInit", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onItemShow", "feedItem", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "duration", "onLeave", "onReturn", "onStop", "onViewCreated", "view", "refresh", "setUserVisibleHint", "isVisibleToUser", IHostAction.BUNDLE_URL, "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerFeedCategoryFragment extends com.bytedance.android.livesdk.feed.drawerfeed.a implements ILiveDrawerFeedTabCallback, LiveDrawerFeedRepository.b, IFeedLiveParams {
    private com.bytedance.android.livesdk.feed.q.e e;
    private DoubleBallSwipeRefreshLayout f;
    private LiveDrawerCategoryAdapter g;
    private com.bytedance.android.livesdk.feed.drawercategory.vm.b h;
    private com.bytedance.android.livesdk.feed.q.b i;
    private String j;
    private com.bytedance.android.livesdk.feed.q.f k;
    private View l;
    private final CompositeDisposable m;
    private int n;
    private int o;
    private final i p;
    private com.bytedance.android.livesdk.feed.k.f q;
    private IDrawerFeedAction r;
    private LiveDrawerTabViewModel s;
    private ILiveDrawerFeedPageCallback t;
    private HashMap u;

    public void A() {
        HashMap hashMap = this.u;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.i
    public void a(FeedItem feedItem, long j2) {
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public LiveCoverConfig h() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String i() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String j() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String k() {
        return "";
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        /* compiled from: LiveDrawerFeedCategoryFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "res", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$h$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Predicate<com.bytedance.android.live.base.model.user.l> {
            public static final a a = new a();

            a() {
            }

            public /* synthetic */ boolean test(Object obj) {
                return a((com.bytedance.android.live.base.model.user.l) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.l.class, "com.byted.broadcast.lite"));
            }

            public final boolean a(com.bytedance.android.live.base.model.user.l lVar) {
                kotlin.jvm.internal.l.d(lVar, "res");
                return lVar.b() || lVar.a();
            }
        }

        /* compiled from: LiveDrawerFeedCategoryFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$h$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<com.bytedance.android.live.base.model.user.l> {
            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.base.model.user.l) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.l.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.live.base.model.user.l lVar) {
                kotlin.jvm.internal.l.b(lVar, "it");
                if (lVar.a()) {
                    View view = LiveDrawerFeedCategoryFragment.this.l;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    LiveDrawerFeedCategoryFragment.this.B();
                    LiveDrawerFeedCategoryFragment.this.x();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDrawerFeedCategoryFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setFromType(-1).setSource(FileUtils.FEED_CACHE).build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(LiveDrawerFeedCategoryFragment.this.p, Observer.class, "com.byted.broadcast.lite"));
            LiveDrawerFeedCategoryFragment.this.m.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().i().filter((Predicate) ZeusTransformUtils.preCheckCast(a.a, Predicate.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "obj", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<com.bytedance.android.livesdk.feed.k.c, Integer> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Integer.valueOf(a((com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite")));
        }

        public final int a(com.bytedance.android.livesdk.feed.k.c cVar) {
            kotlin.jvm.internal.l.d(cVar, "obj");
            return cVar.hashCode();
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "k", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", v.a, "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T1, T2, R> implements BiFunction<com.bytedance.android.livesdk.feed.k.c, List<FeedItem>, List<FeedItem>> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ Object apply(Object obj, Object obj2) {
            return a((com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(obj2, List.class, "com.byted.broadcast.lite"));
        }

        public final List<FeedItem> a(com.bytedance.android.livesdk.feed.k.c cVar, List<? extends FeedItem> list) {
            List<FeedItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            if (list2 == null) {
                kotlin.jvm.internal.l.a();
            }
            return list2;
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/live/core/network/NetworkStat;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements androidx.lifecycle.Observer<com.bytedance.android.live.core.d.b> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.core.d.b bVar) {
            IDrawerFeedAction iDrawerFeedAction;
            LiveDrawerFeedCategoryFragment.l(LiveDrawerFeedCategoryFragment.this).setRefreshing(bVar != null && bVar.a());
            if ((bVar != null ? bVar.a : null) == b.a.a || (iDrawerFeedAction = LiveDrawerFeedCategoryFragment.this.r) == null) {
                return;
            }
            iDrawerFeedAction.feedEnd();
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "res", "Lcom/bytedance/android/livesdk/feed/repository/BaseFeedRepository$ApiDataStatus;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements androidx.lifecycle.Observer<BaseFeedRepository.a> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((BaseFeedRepository.a) ZeusTransformUtils.preCheckCast(obj, BaseFeedRepository.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(BaseFeedRepository.a aVar) {
            LiveDrawerTabViewModel.a c;
            LiveDrawerTabViewModel.a c2;
            LiveDrawerTabViewModel.a c3;
            if (aVar == BaseFeedRepository.a.SUCCESS) {
                LiveDrawerTabViewModel liveDrawerTabViewModel = LiveDrawerFeedCategoryFragment.this.s;
                long a = (liveDrawerTabViewModel == null || (c3 = liveDrawerTabViewModel.getC()) == null) ? -1L : c3.getA();
                LiveDrawerTabViewModel liveDrawerTabViewModel2 = LiveDrawerFeedCategoryFragment.this.s;
                final int i = 0;
                final int c4 = (liveDrawerTabViewModel2 == null || (c2 = liveDrawerTabViewModel2.getC()) == null) ? 0 : c2.getC();
                LiveDrawerTabViewModel liveDrawerTabViewModel3 = LiveDrawerFeedCategoryFragment.this.s;
                if (liveDrawerTabViewModel3 != null && (c = liveDrawerTabViewModel3.getC()) != null) {
                    i = c.getB();
                }
                if (LiveDrawerFeedCategoryFragment.this.q.h() != a || c4 <= 0 || LiveDrawerFeedCategoryFragment.this.r().getItemCount() <= c4) {
                    return;
                }
                t.a().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.livesdk.feed.drawercategory.ui.a.j.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDrawerFeedCategoryFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
                            return;
                        }
                        RecyclerView recyclerView = LiveDrawerFeedCategoryFragment.this.c;
                        kotlin.jvm.internal.l.b(recyclerView, "recyclerView");
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if (!ZeusTransformUtils.instanceOf(layoutManager, GridLayoutManager.class)) {
                            layoutManager = null;
                        }
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
                        if (gridLayoutManager != null) {
                            gridLayoutManager.scrollToPositionWithOffset(c4, i);
                        }
                        LiveDrawerFeedCategoryFragment.this.c(i);
                        LiveDrawerFeedCategoryFragment.this.b(c4);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"), 50L);
                LiveDrawerTabViewModel liveDrawerTabViewModel4 = LiveDrawerFeedCategoryFragment.this.s;
                if (liveDrawerTabViewModel4 != null) {
                    liveDrawerTabViewModel4.a(new LiveDrawerTabViewModel.a());
                }
            }
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Consumer<Throwable> {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            th.printStackTrace();
        }
    }

    public static final /* synthetic */ com.bytedance.android.livesdk.feed.q.e h(LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment) {
        com.bytedance.android.livesdk.feed.q.e eVar = liveDrawerFeedCategoryFragment.e;
        if (eVar == null) {
            kotlin.jvm.internal.l.c("dataModel");
        }
        return eVar;
    }

    public static final /* synthetic */ DoubleBallSwipeRefreshLayout l(LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = liveDrawerFeedCategoryFragment.f;
        if (doubleBallSwipeRefreshLayout == null) {
            kotlin.jvm.internal.l.c("swipeRefresh");
        }
        return doubleBallSwipeRefreshLayout;
    }

    public LiveDrawerFeedCategoryFragment(com.bytedance.android.livesdk.feed.k.f fVar, IDrawerFeedAction iDrawerFeedAction, LiveDrawerTabViewModel liveDrawerTabViewModel, ILiveDrawerFeedPageCallback iLiveDrawerFeedPageCallback) {
        IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
        ILiveDrawerFeedPageCallback iLiveDrawerFeedPageCallback2 = (ILiveDrawerFeedPageCallback) ZeusTransformUtils.wrapperContextForParams(iLiveDrawerFeedPageCallback, ILiveDrawerFeedPageCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(fVar, "itemTab");
        kotlin.jvm.internal.l.d(iLiveDrawerFeedPageCallback2, "callBack");
        this.q = fVar;
        this.r = iDrawerFeedAction2;
        this.s = liveDrawerTabViewModel;
        this.t = iLiveDrawerFeedPageCallback2;
        this.g = new LiveDrawerCategoryAdapterProvider(this).a();
        this.j = "";
        this.m = new CompositeDisposable();
        this.p = new i();
    }

    public final void b(int i2) {
        this.n = i2;
    }

    /* renamed from: o, reason: from getter */
    public final int getN() {
        return this.n;
    }

    public final void c(int i2) {
        this.o = i2;
    }

    /* renamed from: p, reason: from getter */
    public final int getO() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public void onCreate(Bundle savedInstanceState) {
        String str;
        m mVar;
        ILiveOntologyInfoManager liveOntologyRecord;
        ILiveOntologyInfoManager liveOntologyRecord2;
        super.onCreate(savedInstanceState);
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar2 == null || (liveOntologyRecord2 = mVar2.getLiveOntologyRecord()) == null || (str = liveOntologyRecord2.getDrawerUrl()) == null) {
            str = "";
        }
        if (this.q.getType() == 1 && (mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")) != null && (liveOntologyRecord = mVar.getLiveOntologyRecord()) != null && liveOntologyRecord.isEnableReplaceRecommend()) {
            this.j = str;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.j, CharSequence.class, "com.byted.broadcast.lite"))) {
            String b2 = this.q.b();
            kotlin.jvm.internal.l.b(b2, "itemTab.url");
            this.j = b2;
        }
        com.bytedance.android.livesdk.feed.q.f fVar = (com.bytedance.android.livesdk.feed.q.f) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(this.b.a(this.q.h()), ViewModelProvider.Factory.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.feed.q.f.class), com.bytedance.android.livesdk.feed.q.f.class, "com.byted.broadcast.lite");
        this.k = fVar;
        if (fVar != null) {
            fVar.a();
        }
        com.bytedance.android.livesdk.feed.q.f fVar2 = this.k;
        if (fVar2 != null) {
            fVar2.a(this.j);
        }
        com.bytedance.android.livesdk.feed.q.f fVar3 = this.k;
        if (fVar3 != null) {
            fVar3.a(true);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, container, savedInstanceState);
        if (onCreateView == null) {
            kotlin.jvm.internal.l.a();
        }
        a(onCreateView);
        return onCreateView;
    }

    private final void a(View view) {
        View findViewById;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.swipe_refresh, "id", "swipe_refresh")), DoubleBallSwipeRefreshLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(doubleBallSwipeRefreshLayout, "rootView.swipe_refresh");
        this.f = doubleBallSwipeRefreshLayout;
        this.l = view.findViewById(ZeusTransformUtils.mapRes(R.id.login, "id", "login"));
        this.c.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new g(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        if (!this.q.i() || ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            return;
        }
        IDrawerFeedAction iDrawerFeedAction = this.r;
        if (iDrawerFeedAction != null) {
            iDrawerFeedAction.feedEnd();
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.l;
        if (view3 == null || (findViewById = view3.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_login, "id", "drawer_login"))) == null) {
            return;
        }
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$initView$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "onScrolled", "dx", "dy", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends RecyclerView.OnScrollListener {
        g() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState != 0) {
                com.bytedance.android.livesdk.feed.q.b bVar = LiveDrawerFeedCategoryFragment.this.i;
                if (bVar != null) {
                    bVar.a(recyclerView);
                }
            } else {
                com.bytedance.android.livesdk.feed.q.b bVar2 = LiveDrawerFeedCategoryFragment.this.i;
                if (bVar2 != null) {
                    bVar2.b(recyclerView);
                }
            }
            if (newState == 0) {
                LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = LiveDrawerFeedCategoryFragment.this;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager == null) {
                    throw new u("null cannot be cast to non-null type android.support.v7.widget.GridLayoutManager");
                }
                liveDrawerFeedCategoryFragment.b(((GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite")).findFirstCompletelyVisibleItemPosition());
                LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment2 = LiveDrawerFeedCategoryFragment.this;
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 == null) {
                    throw new u("null cannot be cast to non-null type android.support.v7.widget.GridLayoutManager");
                }
                View findViewByPosition = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager2, GridLayoutManager.class, "com.byted.broadcast.lite")).findViewByPosition(LiveDrawerFeedCategoryFragment.this.getN());
                liveDrawerFeedCategoryFragment2.c(findViewByPosition != null ? findViewByPosition.getTop() : 0);
            }
            LiveDrawerFeedCategoryFragment.this.t.a(recyclerView, newState);
            com.bytedance.android.livesdk.feed.l.a.a().a(newState);
            com.bytedance.android.live.core.performance.b a = com.bytedance.android.live.core.performance.b.a();
            String name = c.a.c.name();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(LiveDrawerFeedCategoryFragment.this, LifecycleOwner.class, "com.byted.broadcast.lite");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDrawerFeedCategoryFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            a.a(name, lifecycleOwner, context, newState);
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            if (dy > 20) {
                LiveDrawerFeedCategoryFragment.this.t.a(0);
            } else if (dy < -20) {
                LiveDrawerFeedCategoryFragment.this.t.a(1);
            }
        }
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$loginObserver$1", "Lcom/bytedance/android/livesdk/user/LiveEmptyObserver;", "Lcom/bytedance/android/live/base/model/user/IUser;", "onSubscribe", "", "d", "Lio/reactivex/disposables/Disposable;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h> {
        i() {
        }

        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(disposable, "d");
            super.onSubscribe(disposable);
            LiveDrawerFeedCategoryFragment.this.m.add(disposable);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public boolean q() {
        return this.q.i() && !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public com.bytedance.android.livesdk.feed.adapter.a r() {
        return (com.bytedance.android.livesdk.feed.adapter.a) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.feed.adapter.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public int s() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_category_live_fragment, "layout", "ttlive_feed_drawer_category_live_fragment");
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public RecyclerView.ItemDecoration t() {
        return (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.ui.a(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$getLayoutManager$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends GridLayoutManager.SpanSizeLookup {
        f() {
        }

        public int getSpanSize(int position) {
            return LiveDrawerFeedCategoryFragment.this.g.getItemViewType(position) == ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small") ? 1 : 2;
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public RecyclerView.LayoutManager u() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        gridLayoutManager.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) ZeusTransformUtils.preCheckCast(new f(), GridLayoutManager.SpanSizeLookup.class, "com.byted.broadcast.lite"));
        return (RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(gridLayoutManager, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Observable<Object> c2;
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.i = (com.bytedance.android.livesdk.feed.q.b) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(this.b.a(this.q.h()), ViewModelProvider.Factory.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.feed.q.b.class), com.bytedance.android.livesdk.feed.q.b.class, "com.byted.broadcast.lite");
        if (!this.q.i() && !this.q.j()) {
            com.bytedance.android.livesdk.feed.drawercategory.vm.b bVar = (com.bytedance.android.livesdk.feed.drawercategory.vm.b) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.feed.drawercategory.vm.b.class), com.bytedance.android.livesdk.feed.drawercategory.vm.b.class, "com.byted.broadcast.lite");
            this.h = bVar;
            Disposable subscribe = (bVar == null || (c2 = bVar.c()) == null) ? null : c2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(l.a, Consumer.class, "com.byted.broadcast.lite"));
            if (subscribe != null) {
                this.m.add(subscribe);
            }
        }
        this.a.x().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new j(), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "res", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<Object> {
        k() {
        }

        public final void accept(Object obj) {
            LiveDrawerFeedCategoryFragment.h(LiveDrawerFeedCategoryFragment.this).a("enter_auto");
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            F();
        } else {
            G();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public void onStop() {
        super.onStop();
        F();
    }

    private final void F() {
        com.bytedance.android.livesdk.feed.q.b bVar = this.i;
        if (bVar != null) {
            bVar.a();
        }
        com.bytedance.android.livesdk.feed.drawercategory.vm.b bVar2 = this.h;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    private final void G() {
        com.bytedance.android.livesdk.feed.drawercategory.vm.b bVar = this.h;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public com.bytedance.android.livesdk.feed.q.d v() {
        com.bytedance.android.livesdk.feed.q.e b2;
        IFeedRepository iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast((Object) null, IFeedRepository.class, "com.byted.broadcast.lite");
        LiveDrawerTabViewModel liveDrawerTabViewModel = this.s;
        if (liveDrawerTabViewModel != null && (b2 = liveDrawerTabViewModel.b(this.q.h())) != null) {
            iFeedRepository = b2.t();
        }
        if (iFeedRepository == null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.q.g(), CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.feed.repository.b a2 = com.bytedance.android.livesdk.feed.n.c.a().b().a(com.bytedance.android.livesdk.feed.k.c.a(this.q.g(), this.q.b(), this.q.h()));
            iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, IFeedRepository.class) ? a2 : null, IFeedRepository.class, "com.byted.broadcast.lite");
        }
        if (iFeedRepository == null) {
            iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(new LiveDrawerFeedRepository(com.bytedance.android.livesdk.feed.n.c.a().b(), (FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.core.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.a.e(), com.bytedance.android.live.core.a.a.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.core.a.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.a.f((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite"), (Function4) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.p.a(), Function4.class, "com.byted.broadcast.lite"), (BiFunction) ZeusTransformUtils.preCheckCast(b.a, BiFunction.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.a.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.core.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.a.e(), com.bytedance.android.live.core.a.a.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.feed.n.c.a().c(), null, (com.bytedance.android.livesdk.feed.d.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.d((com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(LiveDrawerTabRepository.a.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.feed.d.a.class, "com.byted.broadcast.lite"), (LiveDrawerFeedRepository.b) ZeusTransformUtils.preCheckCast(this, LiveDrawerFeedRepository.b.class, "com.byted.broadcast.lite")), IFeedRepository.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.livesdk.feed.repository.a aVar = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(LiveDrawerTabRepository.a.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "LiveFeedContext.appContext()");
        return new com.bytedance.android.livesdk.feed.q.d(iFeedRepository, aVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.m) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.android.livesdk.feed.m.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.g.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.feed.o.a(), com.bytedance.android.livesdk.feed.g.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment$createDataVMFactory$4", "Lcom/bytedance/android/livesdk/feed/IScrollTop;", "supportScrollTop", "", "feedDataKey", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.livesdk.feed.m {
        @Override // com.bytedance.android.livesdk.feed.m
        public boolean a(com.bytedance.android.livesdk.feed.k.c cVar) {
            return false;
        }

        c() {
        }
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a
    public com.bytedance.android.livesdk.feed.q.e w() {
        String str;
        com.bytedance.android.livesdk.feed.q.e b2;
        LiveDrawerTabViewModel liveDrawerTabViewModel = this.s;
        if (liveDrawerTabViewModel != null && (b2 = liveDrawerTabViewModel.b(this.q.h())) != null) {
            this.e = b2;
        } else {
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(this, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite");
            ViewModel viewModel = ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(liveDrawerFeedCategoryFragment, Fragment.class, "com.byted.broadcast.lite"), (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(liveDrawerFeedCategoryFragment.b.a(liveDrawerFeedCategoryFragment.q.h()).a((com.bytedance.android.livesdk.feed.g) ZeusTransformUtils.preCheckCast(liveDrawerFeedCategoryFragment, com.bytedance.android.livesdk.feed.g.class, "com.byted.broadcast.lite")), ViewModelProvider.Factory.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.feed.q.e.class);
            kotlin.jvm.internal.l.b(viewModel, "ViewModelProviders.of(th…eedViewModel::class.java)");
            liveDrawerFeedCategoryFragment.e = (com.bytedance.android.livesdk.feed.q.e) ZeusTransformUtils.preCheckCast(viewModel, com.bytedance.android.livesdk.feed.q.e.class, "com.byted.broadcast.lite");
            LiveDrawerTabViewModel liveDrawerTabViewModel2 = liveDrawerFeedCategoryFragment.s;
            if (liveDrawerTabViewModel2 != null) {
                long h2 = liveDrawerFeedCategoryFragment.q.h();
                com.bytedance.android.livesdk.feed.q.e eVar = liveDrawerFeedCategoryFragment.e;
                if (eVar == null) {
                    kotlin.jvm.internal.l.c("dataModel");
                }
                liveDrawerTabViewModel2.a(h2, eVar);
            }
        }
        com.bytedance.android.livesdk.feed.q.e eVar2 = this.e;
        if (eVar2 == null) {
            kotlin.jvm.internal.l.c("dataModel");
        }
        eVar2.c().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new d(), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        String z = z();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(z, CharSequence.class, "com.byted.broadcast.lite"))) {
            str = "";
        } else {
            str = z + "_";
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.f;
        if (doubleBallSwipeRefreshLayout == null) {
            kotlin.jvm.internal.l.c("swipeRefresh");
        }
        doubleBallSwipeRefreshLayout.setOnRefreshListener((c.b) ZeusTransformUtils.preCheckCast(new e(str), c.b.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.feed.q.e eVar3 = this.e;
        if (eVar3 == null) {
            kotlin.jvm.internal.l.c("dataModel");
        }
        return eVar3;
    }

    /* compiled from: LiveDrawerFeedCategoryFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onRefresh"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.ui.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements c.b {
        final /* synthetic */ String b;

        e(String str) {
            this.b = str;
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.b
        public final void a() {
            LiveDrawerFeedCategoryFragment.h(LiveDrawerFeedCategoryFragment.this).a(this.b + "feed_refresh");
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDrawerFeedCategoryFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDrawerFeedCategoryFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
            }
            if (com.bytedance.android.livesdk.feed.b.a) {
                ImageTypeRecorder.a().b();
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.m.clear();
    }

    public final void x() {
        String str;
        String z = z();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(z, CharSequence.class, "com.byted.broadcast.lite"))) {
            str = "";
        } else {
            str = z + "_";
        }
        com.bytedance.android.livesdk.feed.q.e eVar = this.e;
        if (eVar == null) {
            kotlin.jvm.internal.l.c("dataModel");
        }
        eVar.a(str + "click_top_tab");
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
        }
        if (com.bytedance.android.livesdk.feed.b.a) {
            ImageTypeRecorder.a().b();
        }
    }

    public final boolean y() {
        return !this.q.i() || ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a, com.bytedance.android.livesdk.feed.g
    /* renamed from: a, reason: from getter */
    public String getJ() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a, com.bytedance.android.livesdk.feed.g
    public String b() {
        String g2 = this.q.g();
        kotlin.jvm.internal.l.b(g2, "itemTab.replaceEvent");
        return g2;
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.a, com.bytedance.android.livesdk.feed.g
    public long c() {
        return this.q.h();
    }

    @Override // com.bytedance.android.livesdk.feed.g
    public Map<String, Object> f() {
        return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    /* renamed from: d, reason: from getter */
    public com.bytedance.android.livesdk.feed.k.f getQ() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public FeedType g() {
        return FeedType.COMMON_FEED;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String l() {
        return getJ();
    }

    @Override // com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.b
    public String a(String str) {
        PlaceHolder placeHolder;
        kotlin.jvm.internal.l.d(str, "backUrl");
        boolean z = true;
        if (this.q.getType() == 1) {
            return str;
        }
        int f2 = r().f();
        int i2 = 0;
        while (true) {
            if (i2 < f2) {
                FeedItem e2 = this.g.e(i2);
                if (e2 != null && e2.type == 11 && (placeHolder = e2.placeHolder) != null && placeHolder.type == 1) {
                    break;
                }
                i2++;
            } else {
                z = false;
                break;
            }
        }
        Log.d("FeedCategoryFragment", "useFeed = " + z + " size = " + r().f());
        if (!z) {
            return str;
        }
        String b2 = e().b();
        kotlin.jvm.internal.l.b(b2, "getFeedTabItem().url");
        return b2;
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback
    public com.bytedance.android.livesdk.feed.k.f e() {
        com.bytedance.android.livesdk.feed.k.f fVar;
        List<com.bytedance.android.livesdk.feed.k.f> d2 = LiveDrawerTabRepository.a.a().d();
        if (d2 != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(d2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                com.bytedance.android.livesdk.feed.k.f fVar2 = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(fVar2, "it");
                if (fVar2.getType() == 1) {
                    collection.add(next);
                }
            }
            List list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                list = null;
            }
            if (list != null && (fVar = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(list.get(0), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite")) != null) {
                return fVar;
            }
        }
        return ((LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(this, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite")).q;
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback
    public boolean a(int i2) {
        PlaceHolder placeHolder;
        if (this.q.getType() == 1) {
            return true;
        }
        if (r().getItemCount() >= i2 && i2 >= 0) {
            int i3 = 0;
            while (true) {
                FeedItem e2 = this.g.e(i3);
                if (e2 != null && (placeHolder = e2.placeHolder) != null && placeHolder.type == 1) {
                    return true;
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback
    public long[] n() {
        PlaceHolder placeHolder;
        ArrayList arrayList = new ArrayList();
        if (this.q.i()) {
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(this, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite");
            int f2 = liveDrawerFeedCategoryFragment.r().f();
            for (int i2 = 0; i2 < f2; i2++) {
                FeedItem e2 = liveDrawerFeedCategoryFragment.g.e(i2);
                if (e2 != null && e2.type == 11 && (placeHolder = e2.placeHolder) != null && placeHolder.type == 1) {
                    break;
                }
                if (e2 != null && e2.type == 1) {
                    Room room = e2.getRoom();
                    if ((room != null ? room.getId() : 0L) > 0) {
                        Room room2 = e2.getRoom();
                        kotlin.jvm.internal.l.b(room2, "item.room");
                        arrayList.add(Long.valueOf(room2.getId()));
                    }
                }
            }
        }
        return s.c((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
    }

    public String z() {
        String str;
        ILiveOntologyInfoManager liveOntologyRecord;
        m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar == null || (liveOntologyRecord = mVar.getLiveOntologyRecord()) == null || (str = liveOntologyRecord.getReqFrom()) == null) {
            str = "";
        }
        if (this.q.getType() == 1) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.q.o(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return str;
            }
            String o = this.q.o();
            kotlin.jvm.internal.l.b(o, "itemTab.reqFrom");
            return o;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.q.o(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return "";
        }
        String o2 = this.q.o();
        kotlin.jvm.internal.l.b(o2, "itemTab.reqFrom");
        return o2;
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback
    public String m() {
        String p = this.q.p();
        return p != null ? p : "";
    }
}
