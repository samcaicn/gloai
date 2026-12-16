package com.bytedance.android.livesdk.feed.squarefeed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.feed.openui.view.HorizontalLiveListView;
import com.bytedance.android.livesdk.feed.squarefeed.ui.InterceptTouchLayout;
import com.bytedance.android.livesdk.feed.squarefeed.vm.OpenFeedViewModel;
import com.bytedance.android.livesdk.feed.squarefeed.vm.OpenRankViewModel;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.model.HorFollowListParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: BaseOpenFeedFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u0011H\u0002J\n\u0010I\u001a\u0004\u0018\u00010JH\u0004J\b\u0010K\u001a\u00020\u0011H&J\b\u0010L\u001a\u00020MH&J\b\u0010N\u001a\u00020\u000bH&J\b\u0010O\u001a\u00020PH&J\b\u0010Q\u001a\u00020GH\u0002J\b\u0010R\u001a\u00020GH\u0004J\u0010\u0010S\u001a\u00020G2\u0006\u0010T\u001a\u000206H&J\b\u0010U\u001a\u00020(H\u0016J\u0012\u0010V\u001a\u00020G2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J&\u0010Y\u001a\u0004\u0018\u0001062\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u001d2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\b\u0010]\u001a\u00020GH\u0016J\b\u0010^\u001a\u00020GH\u0016J\b\u0010_\u001a\u00020GH\u0002J\b\u0010`\u001a\u00020GH\u0016J\b\u0010a\u001a\u00020GH\u0002J\b\u0010b\u001a\u00020GH\u0016J\u001a\u0010c\u001a\u00020G2\u0006\u0010d\u001a\u0002062\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\b\u0010e\u001a\u00020\u000bH\u0016J\b\u0010f\u001a\u00020\u000bH\u0016J\u0012\u0010g\u001a\u00020G2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\u0010\u0010j\u001a\u00020G2\u0006\u0010k\u001a\u00020(H\u0016J\b\u0010l\u001a\u00020GH\u0002J\b\u0010m\u001a\u00020(H&J\u0010\u0010n\u001a\u00020G2\u0006\u0010o\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¤\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001dX¤\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u0004\u0018\u00010!X¤\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010-\u001a\u0004\u0018\u00010.X¤\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u0004\u0018\u000102X¤\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020(0CX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010E¨\u0006p"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/bytedance/android/livesdk/feed/squarefeed/IFeedListConfig;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "contentContainer", "Lcom/bytedance/android/livesdk/feed/squarefeed/ui/InterceptTouchLayout;", "getContentContainer", "()Lcom/bytedance/android/livesdk/feed/squarefeed/ui/InterceptTouchLayout;", "defaultFollowHeight", "", "feedDataKey", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "getFeedDataKey", "()Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "feedUrl", "", "getFeedUrl", "()Ljava/lang/String;", "setFeedUrl", "(Ljava/lang/String;)V", "followListView", "Lcom/bytedance/android/livesdk/feed/openui/view/HorizontalLiveListView;", "getFollowListView", "()Lcom/bytedance/android/livesdk/feed/openui/view/HorizontalLiveListView;", "setFollowListView", "(Lcom/bytedance/android/livesdk/feed/openui/view/HorizontalLiveListView;)V", "followListViewContainer", "Landroid/view/ViewGroup;", "getFollowListViewContainer", "()Landroid/view/ViewGroup;", "followUserCount", "Landroid/widget/TextView;", "getFollowUserCount", "()Landroid/widget/TextView;", "followViewAnimator", "Landroid/animation/ValueAnimator;", "followViewHeight", "fromRefresh", "", "getFromRefresh", "()Z", "setFromRefresh", "(Z)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "refreshLayout", "Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "getRefreshLayout", "()Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "root", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "statusViewValid", "timeOutRefreshViewModel", "Lcom/bytedance/android/livesdk/feed/viewmodel/TimeOutRefreshViewModel;", "getTimeOutRefreshViewModel", "()Lcom/bytedance/android/livesdk/feed/viewmodel/TimeOutRefreshViewModel;", "setTimeOutRefreshViewModel", "(Lcom/bytedance/android/livesdk/feed/viewmodel/TimeOutRefreshViewModel;)V", "visibleHintSubject", "Lio/reactivex/subjects/PublishSubject;", "getVisibleHintSubject", "()Lio/reactivex/subjects/PublishSubject;", "addLifecycleTraceLog", "", "methodName", "createFeedVMFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getEnterFromMerge", "getHorFollowViewParams", "Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "getLayoutRes", "getRefreshTimeout", "", "hideFollowView", "initFollowView", "initView", "rootView", "isViewValid", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "onDestroy", "onDestroyView", "onLeave", "onResume", "onReturn", "onStop", "onViewCreated", "view", "pageSize", "prefetchSize", "register", "disposable", "Lio/reactivex/disposables/Disposable;", "setUserVisibleHint", "isVisibleToUser", "showFollowView", "supportFollowListInFeed", "updateContainerInterceptState", "enableIntercept", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseOpenFeedFragment extends Fragment implements IFeedListConfig {
    private final PublishSubject<Boolean> a;
    private View b;
    private boolean c;
    private HorizontalLiveListView d;
    private int e;
    private boolean f;
    private ValueAnimator g;
    private final CompositeDisposable h;
    private com.bytedance.android.livesdk.feed.q.h i;
    private String j;
    private final int k;
    private HashMap l;

    public void B() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public abstract void a(View view);

    public abstract InterceptTouchLayout c();

    public abstract ViewGroup e();

    public abstract BannerSwipeRefreshLayout f();

    public abstract String i();

    public abstract RecyclerView m();

    public abstract TextView n();

    public abstract int r();

    public abstract long s();

    public abstract boolean t();

    public abstract HorFollowListParams u();

    @Override // com.bytedance.android.livesdk.feed.squarefeed.IFeedListConfig
    public int x() {
        return 10;
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.IFeedListConfig
    public int y() {
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "isEmpty", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$initFollowView$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Observer<Boolean> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (BaseOpenFeedFragment.this.getC() && l.a(bool, false)) {
                BaseOpenFeedFragment.this.a(false);
                TextView n = BaseOpenFeedFragment.this.n();
                if (n != null) {
                    n.setVisibility(8);
                }
            }
            if (l.a(bool, true)) {
                InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
                ViewGroup.LayoutParams layoutParams = c != null ? c.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? layoutParams : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = 0;
                }
            } else {
                InterceptTouchLayout c2 = BaseOpenFeedFragment.this.c();
                ViewGroup.LayoutParams layoutParams3 = c2 != null ? c2.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams3, RelativeLayout.LayoutParams.class) ? layoutParams3 : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams4 != null) {
                    layoutParams4.topMargin = BaseOpenFeedFragment.this.k;
                }
            }
            BaseOpenFeedFragment.this.b(l.a(bool, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "isError", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$initFollowView$2$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (l.a(bool, true)) {
                InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
                ViewGroup.LayoutParams layoutParams = c != null ? c.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? layoutParams : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = 0;
                }
                BaseOpenFeedFragment.this.b(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "roomCount", "", "onChanged", "(Ljava/lang/Integer;)V", "com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$initFollowView$2$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Observer<Integer> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            TextView n = BaseOpenFeedFragment.this.n();
            if (n != null) {
                n.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_room_count, "string", "ttlive_feed_room_count"), new Object[]{String.valueOf(num)}), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public BaseOpenFeedFragment() {
        PublishSubject<Boolean> create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        this.a = create;
        this.h = new CompositeDisposable();
        this.j = "";
        this.k = an.a(97.0f);
    }

    public final PublishSubject<Boolean> a() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final View getB() {
        return this.b;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: p, reason: from getter */
    public final HorizontalLiveListView getD() {
        return this.d;
    }

    /* renamed from: q, reason: from getter */
    public final com.bytedance.android.livesdk.feed.q.h getI() {
        return this.i;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.j = str;
    }

    /* renamed from: v, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f = false;
        this.i = (com.bytedance.android.livesdk.feed.q.h) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.feed.q.h.class), com.bytedance.android.livesdk.feed.q.h.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "tab_click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", i());
        com.bytedance.android.livesdk.feed.log.b.a().a("live_enter", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        b("onCreate()");
    }

    private final void b(String str) {
        if (getUserVisibleHint()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("page_name", com.bytedance.android.livesdk.feed.squarefeed.d.class.getName());
            com.bytedance.android.livesdk.feed.log.a.b().b("ttlive_page", map);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.f = true;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, r(), container, false, "com.byted.broadcast.lite");
        this.b = inflate;
        if (inflate != null) {
            a(inflate);
        }
        return this.b;
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        s();
        this.a.onNext(Boolean.valueOf(isVisibleToUser));
        if (isVisibleToUser) {
            d();
        } else {
            g();
        }
    }

    private final void d() {
        com.bytedance.android.livesdk.feed.q.h hVar = this.i;
        if (hVar != null) {
            hVar.c();
        }
    }

    private final void g() {
        com.bytedance.android.livesdk.feed.q.h hVar = this.i;
        if (hVar != null) {
            hVar.b();
        }
    }

    public void onStop() {
        super.onStop();
        g();
    }

    public void onResume() {
        super.onResume();
        d();
    }

    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u0002H\u0003\"\n\b\u0000\u0010\u0003*\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$createFeedVMFactory$1", "Landroidx/lifecycle/ViewModelProvider$Factory;", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroid/arch/lifecycle/ViewModel;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ViewModelProvider.Factory {
        a() {
        }

        public <T extends ViewModel> T create(Class<T> cls) {
            l.d(cls, "modelClass");
            if (cls.isAssignableFrom(OpenFeedViewModel.class)) {
                return (T) ZeusTransformUtils.preCheckCast(new OpenFeedViewModel((IFeedListConfig) ZeusTransformUtils.preCheckCast(BaseOpenFeedFragment.this, IFeedListConfig.class, "com.byted.broadcast.lite")), ViewModel.class, "com.byted.broadcast.lite");
            }
            if (cls.isAssignableFrom(OpenRankViewModel.class)) {
                return (T) ZeusTransformUtils.preCheckCast(new OpenRankViewModel((IFeedListConfig) ZeusTransformUtils.preCheckCast(BaseOpenFeedFragment.this, IFeedListConfig.class, "com.byted.broadcast.lite")), ViewModel.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("unknown model " + cls.getName()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final ViewModelProvider.Factory w() {
        return (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(new a(), ViewModelProvider.Factory.class, "com.byted.broadcast.lite");
    }

    public void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        CompositeDisposable compositeDisposable = this.h;
        if (disposable2 == null) {
            l.a();
        }
        compositeDisposable.add(disposable2);
    }

    /* renamed from: z, reason: from getter */
    public boolean getF() {
        return this.f;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f = false;
        B();
    }

    public void onDestroy() {
        super.onDestroy();
        this.h.clear();
    }

    public final void A() {
        TextView n = n();
        if (n != null) {
            n.setVisibility(8);
        }
        BannerSwipeRefreshLayout f2 = f();
        if (f2 != null) {
            f2.a(m());
        }
        if (t()) {
            HorFollowListParams u = u();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                l.a();
            }
            l.b(context, "context!!");
            this.d = new HorizontalLiveListView(u, context, null, 0);
            ViewGroup e2 = e();
            if (e2 != null) {
                e2.setVisibility(0);
                e2.removeAllViews();
                e2.addView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
            }
            HorizontalLiveListView horizontalLiveListView = this.d;
            if (horizontalLiveListView != null) {
                horizontalLiveListView.isEmpty().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(horizontalLiveListView, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
                horizontalLiveListView.isError().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(horizontalLiveListView, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
                horizontalLiveListView.a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(horizontalLiveListView, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
            }
            InterceptTouchLayout c2 = c();
            if (c2 != null) {
                c2.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new g(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
            }
            TextView n2 = n();
            if (n2 != null) {
                n2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            InterceptTouchLayout c3 = c();
            if (c3 != null) {
                c3.setInterceptTouchEvent(true);
                return;
            }
            return;
        }
        ViewGroup e3 = e();
        if (e3 != null) {
            e3.setVisibility(8);
        }
        InterceptTouchLayout c4 = c();
        if (c4 != null) {
            c4.setInterceptTouchEvent(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnTouchListener {
        g() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ViewGroup e = BaseOpenFeedFragment.this.e();
            if (e == null || e.getVisibility() != 0) {
                return false;
            }
            l.b(motionEvent, "event");
            if (motionEvent.getAction() != 1) {
                return true;
            }
            BaseOpenFeedFragment.this.j();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseOpenFeedFragment.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        InterceptTouchLayout c2 = c();
        if (c2 != null) {
            c2.setInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator scaleX;
        ViewPropertyAnimator scaleY;
        ViewPropertyAnimator duration;
        if (!getF() || this.e == 0) {
            return;
        }
        ViewGroup e2 = e();
        if (e2 != null) {
            e2.setVisibility(0);
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator duration2 = ValueAnimator.ofInt(0, this.k).setDuration(300L);
        this.g = duration2;
        if (duration2 != null) {
            duration2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new i(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator3 = this.g;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new j(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator4 = this.g;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
        TextView n = n();
        if (n == null || (animate = n.animate()) == null || (alpha = animate.alpha(0.0f)) == null || (scaleX = alpha.scaleX(0.01f)) == null || (scaleY = scaleX.scaleY(0.01f)) == null || (duration = scaleY.setDuration(300L)) == null) {
            return;
        }
        duration.start();
    }

    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$showFollowView$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            super.onAnimationEnd(animation);
            TextView n = BaseOpenFeedFragment.this.n();
            if (n != null) {
                n.setVisibility(8);
            }
            InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
            if (c != null) {
                c.setInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements ValueAnimator.AnimatorUpdateListener {
        j() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
            ViewGroup.LayoutParams layoutParams = c != null ? c.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? layoutParams : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams2.topMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            InterceptTouchLayout c2 = BaseOpenFeedFragment.this.c();
            if (c2 != null) {
                c2.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator scaleX;
        ViewPropertyAnimator scaleY;
        ViewPropertyAnimator duration;
        if (getF()) {
            ViewGroup e2 = e();
            this.e = e2 != null ? e2.getMeasuredHeight() : 0;
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator duration2 = ValueAnimator.ofInt(this.k, 0).setDuration(300L);
            this.g = duration2;
            if (duration2 != null) {
                duration2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator3 = this.g;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator4 = this.g;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
            TextView n = n();
            if (n != null) {
                n.setVisibility(0);
            }
            TextView n2 = n();
            if (n2 == null || (animate = n2.animate()) == null || (alpha = animate.alpha(1.0f)) == null || (scaleX = alpha.scaleX(1.0f)) == null || (scaleY = scaleX.scaleY(1.0f)) == null || (duration = scaleY.setDuration(300L)) == null) {
                return;
            }
            duration.start();
        }
    }

    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/feed/squarefeed/BaseOpenFeedFragment$hideFollowView$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            super.onAnimationEnd(animation);
            InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
            if (c != null) {
                c.setInterceptTouchEvent(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseOpenFeedFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            InterceptTouchLayout c = BaseOpenFeedFragment.this.c();
            ViewGroup.LayoutParams layoutParams = c != null ? c.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? layoutParams : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams2.topMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            InterceptTouchLayout c2 = BaseOpenFeedFragment.this.c();
            if (c2 != null) {
                c2.requestLayout();
            }
        }
    }
}
