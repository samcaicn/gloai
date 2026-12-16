package com.bytedance.android.livesdk.feed.drawercategory;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livehostapi.business.depend.feed.ILiveDrawerLayoutInterceptor;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedPageCallback;
import com.bytedance.android.livesdk.feed.drawercategory.adapter.LiveDrawerPageAdapter;
import com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip;
import com.bytedance.android.livesdk.feed.drawercategory.util.LiveDrawerLogHelper;
import com.bytedance.android.livesdk.feed.drawercategory.vm.LiveDrawerTabViewModel;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.n;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LiveDrawerFeedPageFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001GB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020)H\u0002J\b\u0010-\u001a\u00020)H\u0002J\u0018\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0007H\u0002J\u0010\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u0007H\u0002J\u0012\u00103\u001a\u00020)2\b\u00104\u001a\u0004\u0018\u000105H\u0016J&\u00106\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u00020)H\u0002J\b\u0010=\u001a\u00020)H\u0016J\u0018\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u000bH\u0016J\u0010\u0010B\u001a\u00020)2\u0006\u0010/\u001a\u00020\u000bH\u0016J\b\u0010C\u001a\u00020)H\u0016J\u0010\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020\u0016H\u0016J\b\u0010F\u001a\u00020\u0016H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;", "drawerAction", "Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "(Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;)V", "backView", "Landroid/view/View;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "currentPosition", "", "dispose", "Lio/reactivex/disposables/Disposable;", "getDrawerAction", "()Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "setDrawerAction", "feedTabRepository", "Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "feedTabViewModel", "Lcom/bytedance/android/livesdk/feed/viewmodel/FeedTabViewModel;", "hasItemInDislikeMode", "", "isShotButtonAnimating", "lastClickStartLiveButtonTime", "", "pageAdapter", "Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerPageAdapter;", "pageContainer", "pagerTab", "Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerPagerSlidingTabStrip;", "searchView", "startLiveDouYinType1", "Landroid/widget/TextView;", "startLiveDouYinType2", "Landroid/widget/ImageView;", "tabViewModel", "Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;", "viewPage", "Lcom/bytedance/android/live/uikit/viewpager/SSViewPager;", "changeFeedDouyinStartIcon", "", "createFeedTabViewModelFactory", "Lcom/bytedance/android/livesdk/feed/tab/viewmodel/FeedTabViewModelFactory;", "feedStartLiveClickEvent", "goToLiveRecordPage", "handleBtnStartLiveAnimation", "direction", "view", "initView", "rootView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onLeave", "onResume", "onScrollStateChanged", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "onScrolledUpAndDown", "onStop", "setUserVisibleHint", "isVisibleToUser", "supportStartLive", "ViewPageTouchIntercept", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerFeedPageFragment extends com.bytedance.android.live.core.f.a implements ILiveDrawerFeedPageCallback {
    private SSViewPager a;
    private LiveDrawerPagerSlidingTabStrip b;
    private com.bytedance.android.livesdk.feed.repository.a c;
    private LiveDrawerPageAdapter d;
    private View e;
    private View f;
    private View g;
    private TextView h;
    private ImageView i;
    private long j;
    private com.bytedance.android.livesdk.feed.q.c k;
    private final CompositeDisposable l;
    private boolean m;
    private Disposable n;
    private LiveDrawerTabViewModel o;
    private int p;
    private boolean q;
    private IDrawerFeedAction r;
    private HashMap s;

    public void b() {
        HashMap hashMap = this.s;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "liveDrawerActionEvent", "Lcom/bytedance/android/livesdk/feed/drawer/LiveDrawerActionEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Consumer<com.bytedance.android.livesdk.feed.drawer.b> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.feed.drawer.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.drawer.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.feed.drawer.b bVar) {
            kotlin.jvm.internal.l.d(bVar, "liveDrawerActionEvent");
            int a = bVar.a();
            if (a == 0) {
                LiveDrawerFeedPageFragment.this.getR().closeDrawerDialog();
            } else {
                if (a != 1) {
                    return;
                }
                LiveDrawerFeedPageFragment.this.getR().disableDrawerSlide();
            }
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/feed/drawerfeed/event/DrawerItemLongPressEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<DrawerItemLongPressEvent> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((DrawerItemLongPressEvent) ZeusTransformUtils.preCheckCast(obj, DrawerItemLongPressEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(DrawerItemLongPressEvent drawerItemLongPressEvent) {
            kotlin.jvm.internal.l.d(drawerItemLongPressEvent, "event");
            if (drawerItemLongPressEvent.getA() != 0) {
                LiveDrawerFeedPageFragment.this.m = true;
            }
        }
    }

    public LiveDrawerFeedPageFragment(IDrawerFeedAction iDrawerFeedAction) {
        IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iDrawerFeedAction2, "drawerAction");
        this.r = iDrawerFeedAction2;
        this.l = new CompositeDisposable();
        this.c = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(LiveDrawerTabRepository.a.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final IDrawerFeedAction getR() {
        return this.r;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.bytedance.android.livesdk.feed.repository.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
        Disposable a2 = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.feed.drawer.b.class).compose(com.bytedance.android.live.core.rxutils.j.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"))).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
        Disposable a3 = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).compose(com.bytedance.android.live.core.rxutils.j.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"))).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite"));
        this.l.add(a2);
        this.l.add(a3);
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            this.o = (LiveDrawerTabViewModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(fragmentActivity).get(LiveDrawerTabViewModel.class), LiveDrawerTabViewModel.class, "com.byted.broadcast.lite");
        }
    }

    public void onResume() {
        super.onResume();
        c();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_layout, "layout", "ttlive_feed_drawer_layout"), container, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "rootView");
        a(inflate);
        return inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.view.View r15) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawercategory.LiveDrawerFeedPageFragment.a(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "position", "", "onTabClickBeforePageSelect"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements LiveDrawerPagerSlidingTabStrip.d {
        h() {
        }

        @Override // com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip.d
        public final void a(int i) {
            if (LiveDrawerFeedPageFragment.this.p == i) {
                LiveDrawerPageAdapter liveDrawerPageAdapter = LiveDrawerFeedPageFragment.this.d;
                Fragment item = liveDrawerPageAdapter != null ? liveDrawerPageAdapter.getItem(i) : null;
                if (!ZeusTransformUtils.instanceOf(item, LiveDrawerFeedCategoryFragment.class)) {
                    item = null;
                }
                LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(item, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite");
                if (liveDrawerFeedCategoryFragment != null) {
                    liveDrawerFeedCategoryFragment.x();
                }
                LiveDrawerPageAdapter liveDrawerPageAdapter2 = LiveDrawerFeedPageFragment.this.d;
                Fragment item2 = liveDrawerPageAdapter2 != null ? liveDrawerPageAdapter2.getItem(i) : null;
                if (item2 == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment");
                }
                LiveDrawerFeedPageFragment.this.a(((LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(item2, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite")).y() ? 1 : 0);
                return;
            }
            LiveDrawerFeedPageFragment.this.p = i;
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$initView$6", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "drag", "", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "p1", "", "p2", "onPageSelected", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements ViewPager.OnPageChangeListener {
        private boolean b;

        public void onPageScrolled(int position, float p1, int p2) {
        }

        i() {
        }

        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                this.b = false;
            } else {
                if (state != 1) {
                    return;
                }
                this.b = true;
            }
        }

        public void onPageSelected(int position) {
            ILiveOntologyInfoManager liveOntologyRecord;
            String enterFromMerge;
            LiveDrawerTabViewModel liveDrawerTabViewModel;
            ILiveOntologyInfoManager liveOntologyRecord2;
            String enterFromMerge2;
            com.bytedance.android.livesdk.feed.q.c cVar = LiveDrawerFeedPageFragment.this.k;
            List<com.bytedance.android.livesdk.feed.k.f> a = cVar != null ? cVar.a() : null;
            if (a == null || a.size() <= position) {
                return;
            }
            com.bytedance.android.livesdk.feed.k.f fVar = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(a.get(position), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
            String str = "drawer_null";
            if (this.b) {
                LiveDrawerLogHelper liveDrawerLogHelper = LiveDrawerLogHelper.a;
                com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
                if (mVar != null && (liveOntologyRecord2 = mVar.getLiveOntologyRecord()) != null && (enterFromMerge2 = liveOntologyRecord2.getEnterFromMerge()) != null) {
                    str = enterFromMerge2;
                }
                String g = fVar.g();
                kotlin.jvm.internal.l.b(g, "tab.replaceEvent");
                liveDrawerLogHelper.a(str, g, "drawer_cover", "draw");
            } else {
                LiveDrawerLogHelper liveDrawerLogHelper2 = LiveDrawerLogHelper.a;
                com.bytedance.android.live.room.m mVar2 = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
                if (mVar2 != null && (liveOntologyRecord = mVar2.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null) {
                    str = enterFromMerge;
                }
                String g2 = fVar.g();
                kotlin.jvm.internal.l.b(g2, "tab.replaceEvent");
                liveDrawerLogHelper2.a(str, g2, "drawer_cover", "click");
            }
            LiveDrawerFeedPageFragment.this.p = position;
            if (position >= 0 && position < a.size() && (liveDrawerTabViewModel = LiveDrawerFeedPageFragment.this.o) != null) {
                liveDrawerTabViewModel.a(((com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(a.get(position), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite")).h());
            }
            LiveDrawerPageAdapter liveDrawerPageAdapter = LiveDrawerFeedPageFragment.this.d;
            Fragment item = liveDrawerPageAdapter != null ? liveDrawerPageAdapter.getItem(position) : null;
            if (item == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment");
            }
            LiveDrawerFeedPageFragment.this.a(((LiveDrawerFeedCategoryFragment) ZeusTransformUtils.preCheckCast(item, LiveDrawerFeedCategoryFragment.class, "com.byted.broadcast.lite")).y() ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveDrawerFeedPageFragment.this.getR().closeDrawerDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveDrawerFeedPageFragment.this.getR().enterSearch();
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$initView$10", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILivePermissionCallback;", "onFailed", "", "e", "", "onSuccess", "canLive", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements ILivePermissionCallback {
        e() {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
        public void onFailed(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fo;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FEED_TO_START_LIVE");
            cVar.setValue(false);
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
        public void onSuccess(boolean canLive) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fo;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FEED_TO_START_LIVE");
            cVar.setValue(Boolean.valueOf(canLive));
            LiveDrawerFeedPageFragment.this.c();
            if (canLive) {
                com.bytedance.android.livesdk.u.h.a().a(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveDrawerFeedPageFragment.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveDrawerFeedPageFragment.this.e();
        }
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            return;
        }
        d();
    }

    public void onStop() {
        super.onStop();
        d();
    }

    public void onDestroy() {
        super.onDestroy();
        this.l.clear();
        this.r.setInterceptor(null);
        Disposable disposable = this.n;
        if (disposable == null || !disposable.isDisposed()) {
            Disposable disposable2 = this.n;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.n = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        SettingKey<Integer> settingKey = LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN;
        kotlin.jvm.internal.l.b(settingKey, "LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 0) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fo;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FEED_TO_START_LIVE");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                SettingKey<Integer> settingKey2 = LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN;
                kotlin.jvm.internal.l.b(settingKey2, "LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN");
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num2 != null && num2.intValue() == 1) {
                    TextView textView = this.h;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    ImageView imageView = this.i;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                        return;
                    }
                    return;
                }
                ImageView imageView2 = this.i;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView2 = this.h;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    return;
                }
                return;
            }
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d() {
        /*
            r8 = this;
            com.bytedance.android.livesdk.feed.drawercategory.d.a r0 = r8.o
            if (r0 == 0) goto L95
            com.bytedance.android.livesdk.feed.drawercategory.d.a$a r1 = new com.bytedance.android.livesdk.feed.drawercategory.d.a$a
            r1.<init>()
            com.bytedance.android.livesdk.feed.q.c r2 = r8.k
            java.lang.String r3 = "com.byted.broadcast.lite"
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L3e
            java.util.List r2 = r2.a()
            if (r2 == 0) goto L3e
            int r6 = r2.size()
            int r7 = r8.p
            if (r6 <= r7) goto L21
            r6 = 1
            goto L22
        L21:
            r6 = 0
        L22:
            if (r6 == 0) goto L25
            goto L26
        L25:
            r2 = r5
        L26:
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r6 = "it[currentPosition]"
            kotlin.jvm.internal.l.b(r2, r6)
            java.lang.Class<com.bytedance.android.livesdk.feed.k.f> r6 = com.bytedance.android.livesdk.feed.k.f.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r6, r3)
            com.bytedance.android.livesdk.feed.k.f r2 = (com.bytedance.android.livesdk.feed.k.f) r2
            long r6 = r2.h()
            goto L40
        L3e:
            r6 = -1
        L40:
            r1.a(r6)
            com.bytedance.android.livesdk.feed.drawercategory.a.c r2 = r8.d
            if (r2 == 0) goto L4e
            int r6 = r8.p
            androidx.fragment.app.Fragment r2 = r2.getItem(r6)
            goto L4f
        L4e:
            r2 = r5
        L4f:
            java.lang.Class<com.bytedance.android.livesdk.feed.drawercategory.ui.a> r6 = com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r6)
            if (r6 != 0) goto L58
            r2 = r5
        L58:
            java.lang.Class<com.bytedance.android.livesdk.feed.drawercategory.ui.a> r6 = com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r6, r3)
            com.bytedance.android.livesdk.feed.drawercategory.ui.a r2 = (com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment) r2
            if (r2 == 0) goto L67
            int r2 = r2.getO()
            goto L68
        L67:
            r2 = 0
        L68:
            r1.a(r2)
            com.bytedance.android.livesdk.feed.drawercategory.a.c r2 = r8.d
            if (r2 == 0) goto L76
            int r6 = r8.p
            androidx.fragment.app.Fragment r2 = r2.getItem(r6)
            goto L77
        L76:
            r2 = r5
        L77:
            java.lang.Class<com.bytedance.android.livesdk.feed.drawercategory.ui.a> r6 = com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r6)
            if (r6 != 0) goto L80
            goto L81
        L80:
            r5 = r2
        L81:
            java.lang.Class<com.bytedance.android.livesdk.feed.drawercategory.ui.a> r2 = com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r3)
            com.bytedance.android.livesdk.feed.drawercategory.ui.a r2 = (com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment) r2
            if (r2 == 0) goto L8f
            int r4 = r2.getN()
        L8f:
            r1.b(r4)
            r0.a(r1)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawercategory.LiveDrawerFeedPageFragment.d():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (System.currentTimeMillis() - this.j <= 3000) {
            return;
        }
        com.bytedance.android.livesdk.u.h.a().a(1);
        this.j = System.currentTimeMillis();
        IHostUser user = TTLiveSDK.hostService().user();
        kotlin.jvm.internal.l.b(user, "TTLiveSDK.hostService().user()");
        if (!user.isLogin()) {
            TTLiveSDK.hostService().user().login((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (ILoginCallback) ZeusTransformUtils.preCheckCast(new b(), ILoginCallback.class, "com.byted.broadcast.lite"), "", "", 0, "", "", "");
        } else {
            f();
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$feedStartLiveClickEvent$1", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "onCancel", "", "throwable", "", "onSuccess", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ILoginCallback {
        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onCancel(Throwable throwable) {
            kotlin.jvm.internal.l.d(throwable, "throwable");
        }

        b() {
        }

        /* compiled from: LiveDrawerFeedPageFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$feedStartLiveClickEvent$1$onSuccess$1", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILivePermissionCallback;", "onFailed", "", "e", "", "onSuccess", "canLive", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ILivePermissionCallback {
            a() {
            }

            @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
            public void onFailed(Throwable e) {
                kotlin.jvm.internal.l.d(e, "e");
                com.bytedance.android.livesdk.ao.b.fo.setValue(false);
                LiveDrawerFeedPageFragment.this.c();
            }

            @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
            public void onSuccess(boolean canLive) {
                com.bytedance.android.livesdk.ao.b.fo.setValue(Boolean.valueOf(canLive));
                LiveDrawerFeedPageFragment.this.c();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
        public void onSuccess(com.bytedance.android.live.base.model.user.h hVar) {
            kotlin.jvm.internal.l.d((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"), "user");
            TTLiveSDK.hostService().user().requestLivePermission((ILivePermissionCallback) ZeusTransformUtils.preCheckCast(new a(), ILivePermissionCallback.class, "com.byted.broadcast.lite"));
        }
    }

    private final void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "more_anchor");
            String str = "sslocal://openRecord?enter_from=urge_update&tab=live&source_params=" + jSONObject;
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str, new Bundle());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$ViewPageTouchIntercept;", "Lcom/bytedance/android/livehostapi/business/depend/feed/ILiveDrawerLayoutInterceptor;", "container", "Landroid/view/View;", "viewPage", "Landroidx/viewpager/widget/ViewPager;", "(Landroid/view/View;Landroid/support/v4/view/ViewPager;)V", "getContainer", "()Landroid/view/View;", "lastMotionX", "", "lastMotionY", "touchSlop", "", "getViewPage", "()Landroid/support/v4/view/ViewPager;", "isTouchPointInView", "", "view", "x", "y", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ILiveDrawerLayoutInterceptor {
        private float a;
        private float b;
        private int c;
        private final View d;
        private final ViewPager e;

        public a(View view, ViewPager viewPager) {
            kotlin.jvm.internal.l.d(viewPager, "viewPage");
            this.d = view;
            this.e = viewPager;
            ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(viewConfiguration, "configuration");
            this.c = viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.bytedance.android.livehostapi.business.depend.feed.ILiveDrawerLayoutInterceptor
        public boolean onInterceptTouchEvent(MotionEvent ev) {
            if (ev == null) {
                return false;
            }
            try {
                float rawX = ev.getRawX();
                float rawY = ev.getRawY();
                int action = ev.getAction();
                if (action == 0) {
                    this.a = rawX;
                    this.b = rawY;
                } else if (action == 2) {
                    if (!a(this.d, (int) rawX, (int) rawY)) {
                        return false;
                    }
                    float f = this.a;
                    if (rawX < f) {
                        return true;
                    }
                    float abs = Math.abs(rawX - f);
                    float abs2 = Math.abs(rawY - this.b);
                    float f2 = (abs * abs) + (abs2 * abs2);
                    int i = this.c;
                    return (((f2 > ((float) (i * i)) ? 1 : (f2 == ((float) (i * i)) ? 0 : -1)) > 0) && this.e.getCurrentItem() == 0) ? false : true;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            return true;
        }

        private final boolean a(View view, int i, int i2) {
            if (view == null) {
                return false;
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            return i4 <= i2 && view.getMeasuredHeight() + i4 >= i2 && i >= i3 && i <= view.getMeasuredWidth() + i3;
        }
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedPageCallback
    public void a(int i2) {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fo;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FEED_TO_START_LIVE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            SettingKey<Integer> settingKey = LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN_ANIMA;
            kotlin.jvm.internal.l.b(settingKey, "LiveFeedSettings.LIVE_FE…UYIN_START_LIVE_BTN_ANIMA");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                return;
            }
            SettingKey<Integer> settingKey2 = LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN;
            kotlin.jvm.internal.l.b(settingKey2, "LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 != null && num2.intValue() == 1) {
                TextView textView = this.h;
                if (textView == null) {
                    kotlin.jvm.internal.l.a();
                }
                a(i2, (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                return;
            }
            SettingKey<Integer> settingKey3 = LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN;
            kotlin.jvm.internal.l.b(settingKey3, "LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN");
            Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num3 != null && num3.intValue() == 2) {
                ImageView imageView = this.i;
                if (imageView == null) {
                    kotlin.jvm.internal.l.a();
                }
                a(i2, (View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedPageCallback
    public void a(RecyclerView recyclerView, int i2) {
        kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
        if (this.m) {
            com.bytedance.android.livesdk.ak.a.a().a(new DrawerItemLongPressEvent(0L));
            this.m = false;
        }
    }

    private final void a(int i2, View view) {
        if (this.q) {
            return;
        }
        boolean z = view.getVisibility() == 0;
        float a2 = an.a(100);
        if (i2 == 0) {
            if (z) {
                this.q = true;
                view.animate().setDuration(300).translationY(a2).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(view), Animator.AnimatorListener.class, "com.byted.broadcast.lite")).alpha(0.0f).start();
                return;
            }
            return;
        }
        if (i2 == 1 && !z) {
            this.q = true;
            view.setVisibility(0);
            view.setTranslationY(a2);
            view.animate().setDuration(300).translationY(0.0f).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite")).alpha(1.0f).start();
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$handleBtnStartLiveAnimation$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ View b;

        c(View view) {
            this.b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            this.b.setVisibility(8);
            LiveDrawerFeedPageFragment.this.q = false;
        }
    }

    /* compiled from: LiveDrawerFeedPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/feed/drawercategory/LiveDrawerFeedPageFragment$handleBtnStartLiveAnimation$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            LiveDrawerFeedPageFragment.this.q = false;
        }
    }

    private final com.bytedance.android.livesdk.feed.tab.d.a g() {
        return new com.bytedance.android.livesdk.feed.tab.d.a((com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(LiveDrawerTabRepository.a.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.k) ZeusTransformUtils.preCheckCast(new n(), com.bytedance.android.livesdk.feed.k.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.feed.n.c.a().c());
    }
}
