package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.gift.util.GuideHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.ranges.IntRange;
import kotlin.u;

/* compiled from: LiveGiftListVerticalWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001!\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0012H\u0002J\b\u0010&\u001a\u00020$H\u0002J*\u0010'\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u001d2\u0006\u0010*\u001a\u00020+H\u0002J,\u0010,\u001a\u001e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00120-j\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0012`/2\u0006\u00100\u001a\u00020\u0012H\u0002J\b\u00101\u001a\u00020\u0012H\u0016J\u0010\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0012H\u0002J\u0016\u00104\u001a\u0004\u0018\u0001052\n\u00106\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0002J\u0012\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u000109H\u0002J\u0010\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020<H\u0002J\u001f\u0010=\u001a\u00020$2\u0010\u0010>\u001a\f\u0012\u0006\b\u0001\u0012\u00020@\u0018\u00010?H\u0016¢\u0006\u0002\u0010AJ\u001f\u0010B\u001a\u00020$2\u0010\u0010>\u001a\f\u0012\u0006\b\u0001\u0012\u00020@\u0018\u00010?H\u0016¢\u0006\u0002\u0010AJ\u001e\u0010C\u001a\u00020$2\f\u0010D\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\u0006\u0010E\u001a\u00020+H\u0002J\u0010\u0010F\u001a\u00020$2\u0006\u0010G\u001a\u00020\u0012H\u0002J\b\u0010H\u001a\u00020$H\u0016J\u001a\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010E\u001a\u00020+H\u0002J\u0018\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020.2\u0006\u0010N\u001a\u00020OH\u0002J\u0016\u0010P\u001a\u00020$2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020.0RH\u0002J\u0016\u0010S\u001a\u00020$2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020U0RH\u0002J\u0016\u0010V\u001a\u00020$2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020U0RH\u0002J\u001a\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020\u00122\b\b\u0002\u0010Y\u001a\u00020+H\u0002J\u0018\u0010Z\u001a\u00020$2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010RH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"¨\u0006\\"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "mViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "guideHelper", "Lcom/bytedance/android/livesdk/gift/util/GuideHelper;", "mAdapter", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogViewPagerAdapter;", "mBottomMaskView", "Landroid/widget/ImageView;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mMaskView", "mNoDataView", "mPagePosition", "", "mPageType", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "mRecyclerViewAdapter", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogRvAdapter;", "getMRecyclerViewAdapter", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogRvAdapter;", "mSelectedPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "mViewPager", "Landroidx/viewpager/widget/ViewPager;", "pageChangeListener", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$pageChangeListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$pageChangeListener$1;", "changeIconPositionWhenHide", "", "position", "changeMaskViewPosition", "changeViewIcon", "newPanel", "buffPanel", "needShowChangeIconAnim", "", "getCurrentGift", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "pageType", "getLayoutId", "getSwitchRows", "num", "getViewHolderByPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleGiftViewHolder;", "panel", "handleState", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "noDataViewShowAnim", "page", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPanelSelected", "selectedPanel", "stayWithCurrentPosition", "onTabSelected", "currentTab", "onUnload", "toggleSelected", "selected", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "updateCachedGiftBanner", "giftId", "banner", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "updateGiftStructInfo", "giftIdList", "", "updatePropCount", "propPanels", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "updatePropTime", "updateRowLocation", "type", "changeTab", "updateViewPagerData", "data", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftListVerticalWidget extends LiveRecyclableWidget {
    private final CompositeDisposable a;
    private ViewPager b;
    private final LiveGiftDialogViewPagerAdapter c;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d;
    private GuideHelper e;
    private int f;
    private ImageView g;
    private int h;
    private ImageView i;
    private ImageView j;
    private Disposable k;
    private final i l;
    private final r m;

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$onLoad$1$d$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<kotlin.n<? extends Long, ? extends GiftBanner>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
        }

        public final void a(kotlin.n<Long, GiftBanner> nVar) {
            LiveGiftListVerticalWidget.this.a(((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).longValue(), (GiftBanner) ZeusTransformUtils.preCheckCast(nVar.d(), GiftBanner.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "list", "", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$onLoad$1$d2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<List<? extends Long>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<Long> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            LiveGiftListVerticalWidget liveGiftListVerticalWidget = LiveGiftListVerticalWidget.this;
            kotlin.jvm.internal.l.b(list2, "list");
            LiveGiftListVerticalWidget.a(liveGiftListVerticalWidget, list2);
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Observer<GiftStateMachineConfig.g> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftListVerticalWidget.a(LiveGiftListVerticalWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Observer<GiftStateMachineConfig.g> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftListVerticalWidget.a(LiveGiftListVerticalWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Observer<GiftStateMachineConfig.g> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftListVerticalWidget.a(LiveGiftListVerticalWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Observer<GiftStateMachineConfig.g> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftListVerticalWidget.a(LiveGiftListVerticalWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ void a(LiveGiftListVerticalWidget liveGiftListVerticalWidget, GiftStateMachineConfig.g gVar) {
        liveGiftListVerticalWidget.a((GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(LiveGiftListVerticalWidget liveGiftListVerticalWidget, List list) {
        liveGiftListVerticalWidget.a((List<Long>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public LiveGiftListVerticalWidget(r rVar) {
        kotlin.jvm.internal.l.d(rVar, "mViewModel");
        this.m = rVar;
        this.a = new CompositeDisposable();
        this.c = new LiveGiftDialogViewPagerAdapter(rVar);
        this.e = new GuideHelper();
        this.l = new i();
    }

    private final LiveGiftDialogRvAdapter b() {
        return this.c.b();
    }

    private final RecyclerView c() {
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            return (RecyclerView) ZeusTransformUtils.preCheckCast(viewPager.findViewWithTag(Integer.valueOf(com.bytedance.android.livesdk.gift.util.f.c())), RecyclerView.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$pageChangeListener$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "position", "p1", "", "p2", "onPageSelected", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int p0) {
        }

        public void onPageScrolled(int position, float p1, int p2) {
        }

        i() {
        }

        public void onPageSelected(int position) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(s.c(com.bytedance.android.livesdk.gift.util.f.k(), position), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage != null) {
                LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter = LiveGiftListVerticalWidget.this.c;
                Context context = LiveGiftListVerticalWidget.this.context;
                kotlin.jvm.internal.l.b(context, "context");
                liveGiftDialogViewPagerAdapter.a(context, giftPage.pageType);
                if (giftPage.pageType != com.bytedance.android.livesdk.gift.util.f.c()) {
                    com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.C0119b(giftPage.pageType, false, false, false, false, 30, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                }
                if (com.bytedance.android.livesdk.gift.util.f.a(giftPage.pageType).isEmpty()) {
                    LiveGiftListVerticalWidget.this.a(giftPage);
                } else {
                    ImageView imageView = LiveGiftListVerticalWidget.this.g;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
                LiveGiftListVerticalWidget.a(LiveGiftListVerticalWidget.this, giftPage.pageType, false, 2, (Object) null);
                int i = LiveGiftListVerticalWidget.this.h == 0 ? 1 : LiveGiftListVerticalWidget.this.h;
                int i2 = LiveGiftListVerticalWidget.this.f;
                String a = com.bytedance.android.livesdk.gift.d.a_.a(LiveGiftListVerticalWidget.this.c(giftPage.pageType));
                kotlin.jvm.internal.l.b(a, "GiftInfoLogUtil.mapToStr…rrentGift(page.pageType))");
                int i3 = giftPage.pageType;
                int i4 = LiveGiftListVerticalWidget.this.h;
                LiveGiftListVerticalWidget liveGiftListVerticalWidget = LiveGiftListVerticalWidget.this;
                int d = liveGiftListVerticalWidget.d(liveGiftListVerticalWidget.c(giftPage.pageType).size());
                LiveGiftListVerticalWidget liveGiftListVerticalWidget2 = LiveGiftListVerticalWidget.this;
                GiftLogUtils.a(com.bytedance.android.livesdk.gift.platform.core.utils.f.a(LiveGiftListVerticalWidget.this.dataCenter, null, 2, null), position + 1, i2, a, "click", i3, i4, d + liveGiftListVerticalWidget2.d(liveGiftListVerticalWidget2.c(i).size()), LiveGiftListVerticalWidget.this.c(giftPage.pageType).size() + LiveGiftListVerticalWidget.this.c(i).size());
                LiveGiftListVerticalWidget.this.f = position;
                LiveGiftListVerticalWidget.this.h = giftPage.pageType;
                LiveGiftListVerticalWidget.this.e.a();
            }
        }
    }

    public void a(Object[] objArr) {
        ILiveGiftListResInterpolator iLiveGiftListResInterpolator = (ILiveGiftListResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveGiftListResInterpolator.class), ILiveGiftListResInterpolator.class, "com.byted.broadcast.lite");
        this.b = (ViewPager) ZeusTransformUtils.preCheckCast(findViewById(iLiveGiftListResInterpolator.a()), ViewPager.class, "com.byted.broadcast.lite");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(iLiveGiftListResInterpolator.d()), ImageView.class, "com.byted.broadcast.lite");
        this.i = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mask_view, "id", "mask_view")), ImageView.class, "com.byted.broadcast.lite");
        this.j = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mask_view_bottom, "id", "mask_view_bottom")), ImageView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        d();
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            viewPager.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(this.c, PagerAdapter.class, "com.byted.broadcast.lite"));
        }
        ViewPager viewPager2 = this.b;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(this.l, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_gift_dialog_empty, "drawable", "ttlive_gift_dialog_empty"))), Number.class, "com.byted.broadcast.lite")).intValue();
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setImageResource(intValue);
        }
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null) {
            Disposable subscribe = a2.g().c().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            Disposable subscribe2 = a2.n().c().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
            this.a.add(subscribe);
            this.a.add(subscribe2);
        }
        com.bytedance.android.livesdk.gift.util.a.a("GiftListViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"), true);
        com.bytedance.android.livesdk.gift.util.a.a("GiftTabViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"), true);
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite"), true);
        com.bytedance.android.livesdk.gift.util.a.a("GiftExtraViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"), true);
    }

    static /* synthetic */ void a(LiveGiftListVerticalWidget liveGiftListVerticalWidget, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        liveGiftListVerticalWidget.a(i2, z);
    }

    private final void a(int i2, boolean z) {
        ViewPager viewPager = this.b;
        RecyclerView recyclerView = viewPager != null ? (RecyclerView) ZeusTransformUtils.preCheckCast(viewPager.findViewWithTag(Integer.valueOf(i2)), RecyclerView.class, "com.byted.broadcast.lite") : null;
        if (recyclerView != null) {
            this.c.a(recyclerView, i2, z, false);
        }
    }

    private final void d() {
        if (com.bytedance.android.livesdk.gift.platform.core.utils.e.a()) {
            ImageView imageView = this.i;
            if (imageView != null) {
                ae.e((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"), ay.b(42));
                return;
            }
            return;
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            ae.g((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"), ay.b(51));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j, GiftBanner giftBanner) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> it = com.bytedance.android.livesdk.gift.util.f.e().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                Object y = bVar.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                if (cVar.d() == j) {
                    cVar.a(giftBanner);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(java.util.List<java.lang.Long> r5) {
        /*
            r4 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        Le:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r5.next()
            java.lang.Class<java.lang.Number> r2 = java.lang.Number.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r0 = r4.b()
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r0 = r0.a(r2)
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r2 = r4.b()
            r3 = 0
            if (r2 == 0) goto L40
            int r0 = r2.a(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L41
        L40:
            r0 = r3
        L41:
            if (r0 == 0) goto L5a
            java.lang.Class<java.lang.Number> r2 = java.lang.Number.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            androidx.recyclerview.widget.RecyclerView r2 = r4.c()
            if (r2 == 0) goto L5a
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.findViewHolderForAdapterPosition(r0)
            goto L5b
        L5a:
            r0 = r3
        L5b:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r2)
            if (r2 != 0) goto L64
            goto L65
        L64:
            r3 = r0
        L65:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a> r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize) r0
            if (r0 == 0) goto Le
            r0.h()
            goto Le
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListVerticalWidget.a(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(java.util.List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> r6) {
        /*
            r5 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L16:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r6.next()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r2 = r5.b()
            if (r2 == 0) goto Lc0
            long r3 = r0.s()
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r2 = r2.a(r3)
            if (r2 == 0) goto Lc0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r3 = r5.b()
            r4 = 0
            if (r3 == 0) goto L48
            int r2 = r3.a(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L49
        L48:
            r2 = r4
        L49:
            if (r2 == 0) goto L62
            java.lang.Class<java.lang.Number> r3 = java.lang.Number.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            androidx.recyclerview.widget.RecyclerView r3 = r5.c()
            if (r3 == 0) goto L62
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r3.findViewHolderForAdapterPosition(r2)
            goto L63
        L62:
            r2 = r4
        L63:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c> r3 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)
            if (r3 == 0) goto L91
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c> r3 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)
            if (r3 != 0) goto L74
            goto L75
        L74:
            r4 = r2
        L75:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize) r2
            if (r2 == 0) goto L16
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r3 = com.bytedance.android.livesdk.gift.model.Prop.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.model.Prop r0 = (com.bytedance.android.livesdk.gift.model.Prop) r0
            int r0 = r0.count
            r2.b(r0)
            goto L16
        L91:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g> r3 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultPropViewHolderNewKt.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)
            if (r3 == 0) goto L16
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g> r3 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultPropViewHolderNewKt.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)
            if (r3 != 0) goto La2
            goto La3
        La2:
            r4 = r2
        La3:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultPropViewHolderNewKt.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultPropViewHolderNewKt) r2
            if (r2 == 0) goto L16
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r3 = com.bytedance.android.livesdk.gift.model.Prop.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.gift.model.Prop r0 = (com.bytedance.android.livesdk.gift.model.Prop) r0
            int r0 = r0.count
            r2.a(r0)
            goto L16
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListVerticalWidget.b(java.util.List):void");
    }

    private final void a(GiftStateMachineConfig.g gVar) {
        LiveGiftDialogRvAdapter b2;
        List<? extends GiftPage> list;
        List<? extends GiftPage> list2;
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (gVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.b.class)) {
            GiftStateMachineConfig.GiftListData a2 = ((GiftStateMachineConfig.e.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.b.class, "com.byted.broadcast.lite")).getA();
            if (a2 != null && a2.getIsSend()) {
                List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> c2 = ((GiftStateMachineConfig.e.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.b.class, "com.byted.broadcast.lite")).getA().c();
                if (c2 == null) {
                    c2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                d(c2);
                List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> c3 = ((GiftStateMachineConfig.e.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.b.class, "com.byted.broadcast.lite")).getA().c();
                if (c3 == null) {
                    c3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                b(c3);
            } else {
                if (((GiftStateMachineConfig.e.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.b.class, "com.byted.broadcast.lite")).getB()) {
                    List<GiftPage> a3 = ((GiftStateMachineConfig.e.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.b.class, "com.byted.broadcast.lite")).a();
                    if (a3 != null) {
                        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite");
                        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                        for (Object obj : iterable) {
                            if (((GiftPage) ZeusTransformUtils.preCheckCast(obj, GiftPage.class, "com.byted.broadcast.lite")).display) {
                                collection.add(obj);
                            }
                        }
                        list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
                    } else {
                        list2 = null;
                    }
                    c(list2);
                }
                RecyclerView c4 = c();
                if (c4 != null) {
                    a(com.bytedance.android.livesdk.gift.util.f.c(), false);
                    this.e.a(c4);
                }
            }
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.c.class)) {
            GiftStateMachineConfig.GiftListData a4 = ((GiftStateMachineConfig.e.c) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.c.class, "com.byted.broadcast.lite")).getA();
            if (a4 != null && a4.getIsSend()) {
                List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> c5 = ((GiftStateMachineConfig.e.c) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.c.class, "com.byted.broadcast.lite")).getA().c();
                if (c5 == null) {
                    c5 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                d(c5);
            }
            if (!((GiftStateMachineConfig.e.c) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.c.class, "com.byted.broadcast.lite")).getB()) {
                List<GiftPage> a5 = ((GiftStateMachineConfig.e.c) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.c.class, "com.byted.broadcast.lite")).a();
                if (a5 != null) {
                    Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(a5, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    for (Object obj2 : iterable2) {
                        if (((GiftPage) ZeusTransformUtils.preCheckCast(obj2, GiftPage.class, "com.byted.broadcast.lite")).display) {
                            collection2.add(obj2);
                        }
                    }
                    list = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
                } else {
                    list = null;
                }
                c(list);
                com.bytedance.android.livesdk.gift.util.b.a();
            }
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            if (((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).getD()) {
                LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter = this.c;
                Context context = this.context;
                kotlin.jvm.internal.l.b(context, "context");
                liveGiftDialogViewPagerAdapter.b(context, ((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).getA());
                RecyclerView c6 = c();
                if (c6 != null) {
                    c6.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                }
                RecyclerView c7 = c();
                RecyclerView.LayoutManager layoutManager = c7 != null ? c7.getLayoutManager() : null;
                if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                    layoutManager = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPosition(0);
                }
            }
            a(((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).getA());
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.g.class)) {
            a(this, b.a.IDLE, false, 2, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.f.class)) {
            a(((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).a(), ((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).d());
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.C0118a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f2 = ((GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite")).f();
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e2 = ((GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite")).e();
            if (this.d == null) {
                a(e2, false);
            }
            if (f2 == null) {
                a(e2, e2, ((GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite")).getC());
            } else {
                a(e2, f2, ((GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite")).getC());
            }
            if (((GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite")).getD()) {
                if (ZeusTransformUtils.instanceOf(e2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                    Object y = e2.y();
                    if (y == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                    }
                    ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).c(false);
                }
                LiveGiftDialogRvAdapter b3 = b();
                Integer valueOf = b3 != null ? Integer.valueOf(b3.a(e2)) : null;
                if (valueOf == null || (b2 = b()) == null) {
                    return;
                }
                b2.notifyItemRangeChanged(valueOf.intValue(), 1);
            }
        }
    }

    private final void a(int i2) {
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            viewPager.setCurrentItem(this.c.a(i2));
        }
    }

    private final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, boolean z) {
        b.a C;
        if (this.d != null) {
            Long valueOf = bVar != null ? Long.valueOf(bVar.s()) : null;
            if (!kotlin.jvm.internal.l.a(valueOf, this.d != null ? Long.valueOf(r2.s()) : null)) {
                a(b.a.IDLE, z);
            }
        }
        this.d = bVar;
        if (bVar == null || (C = bVar.C()) == null) {
            return;
        }
        a(C, z);
    }

    private final void b(int i2) {
        RecyclerView c2;
        RecyclerView c3;
        RecyclerView c4;
        RecyclerView c5;
        RecyclerView c6 = c();
        RecyclerView.LayoutManager layoutManager = c6 != null ? c6.getLayoutManager() : null;
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            View findViewByPosition = layoutManager.findViewByPosition(i2);
            if (findViewByPosition != null) {
                kotlin.jvm.internal.l.b(findViewByPosition, "layoutManager.findViewBy…ition(position) ?: return");
                if (i2 < ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstCompletelyVisibleItemPosition()) {
                    if (com.bytedance.android.livesdk.gift.platform.core.utils.e.a() && this.m.j()) {
                        RecyclerView c7 = c();
                        if (c7 != null) {
                            c7.smoothScrollBy(0, (findViewByPosition.getBottom() - findViewByPosition.getHeight()) - ay.b(43));
                            return;
                        }
                        return;
                    }
                    RecyclerView c8 = c();
                    if (c8 != null) {
                        c8.smoothScrollBy(0, (findViewByPosition.getBottom() - findViewByPosition.getHeight()) - ay.b(2));
                        return;
                    }
                    return;
                }
                if (!this.m.j()) {
                    if (!com.bytedance.android.livesdk.gift.platform.core.utils.e.a()) {
                        if (findViewByPosition.getBottom() <= an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height")) || (c5 = c()) == null) {
                            return;
                        }
                        c5.smoothScrollBy(0, (findViewByPosition.getBottom() - an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height"))) + ay.b(51));
                        return;
                    }
                    if (findViewByPosition.getBottom() <= an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height")) || (c4 = c()) == null) {
                        return;
                    }
                    c4.smoothScrollBy(0, (findViewByPosition.getBottom() - an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height"))) + ay.b(38));
                    return;
                }
                if (!com.bytedance.android.livesdk.gift.platform.core.utils.e.a() && this.m.j()) {
                    if (findViewByPosition.getBottom() <= an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height")) - an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_bottom_bar_bottom_height, "dimen", "ttlive_gift_bottom_bar_bottom_height")) || (c3 = c()) == null) {
                        return;
                    }
                    c3.smoothScrollBy(0, (findViewByPosition.getBottom() - an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height"))) + an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_bottom_bar_bottom_height, "dimen", "ttlive_gift_bottom_bar_bottom_height")));
                    return;
                }
                if (findViewByPosition.getBottom() <= an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height")) || (c2 = c()) == null) {
                    return;
                }
                c2.smoothScrollBy(0, findViewByPosition.getBottom() - an.getResources().getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_list_widget_height, "dimen", "ttlive_gift_list_widget_height")));
                return;
            }
            return;
        }
        RecyclerView c9 = c();
        if (c9 != null) {
            c9.scrollToPosition(i2);
        }
    }

    static /* synthetic */ void a(LiveGiftListVerticalWidget liveGiftListVerticalWidget, b.a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        liveGiftListVerticalWidget.a(aVar, z);
    }

    private final void a(b.a aVar, boolean z) {
        LiveGiftDialogRvAdapter b2;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a2;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = this.d;
        if (bVar == null || (b2 = b()) == null || (a2 = b2.a(bVar.s())) == null) {
            return;
        }
        a2.a(aVar);
        LiveGiftDialogRvAdapter b3 = b();
        if (b3 != null) {
            int a3 = b3.a(a2);
            if (!z) {
                if (aVar == b.a.NORMAL_SELECTED) {
                    b(a3);
                } else {
                    if (aVar != b.a.IDLE) {
                        if (c() == null) {
                            this.c.a(com.bytedance.android.livesdk.gift.util.f.c(), a3);
                        } else {
                            RecyclerView c2 = c();
                            RecyclerView.LayoutManager layoutManager = c2 != null ? c2.getLayoutManager() : null;
                            if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                                int findFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstCompletelyVisibleItemPosition();
                                int findLastCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastCompletelyVisibleItemPosition();
                                if (findFirstCompletelyVisibleItemPosition > a3 || findLastCompletelyVisibleItemPosition < a3) {
                                    if (com.bytedance.android.livesdk.gift.platform.core.utils.e.a() && this.m.j()) {
                                        ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(a3, ay.b(43));
                                    } else {
                                        ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(a3, ay.b(2));
                                    }
                                    a(com.bytedance.android.livesdk.gift.util.f.c(), false);
                                }
                            }
                            RecyclerView c3 = c();
                            if (c3 != null) {
                                c3.scrollToPosition(a3);
                            }
                        }
                    } else {
                        this.d = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                    }
                }
            }
            LiveGiftDialogRvAdapter b4 = b();
            if (b4 != null) {
                b4.notifyItemRangeChanged(a3, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GiftPage giftPage) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$noDataViewShowAnim$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                ImageView imageView = LiveGiftListVerticalWidget.this.g;
                if (imageView != null) {
                    imageView.setAlpha(floatValue);
                    return;
                }
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Float");
        }
    }

    /* compiled from: LiveGiftListVerticalWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftListVerticalWidget$noDataViewShowAnim$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            ImageView imageView = LiveGiftListVerticalWidget.this.g;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    private final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2, boolean z) {
        if (bVar == null) {
            return;
        }
        n a2 = a(bVar);
        if (ZeusTransformUtils.instanceOf(a2, DefaultGiftViewHolderNewKt.class)) {
            ((DefaultGiftViewHolderNewKt) ZeusTransformUtils.preCheckCast(a2, DefaultGiftViewHolderNewKt.class, "com.byted.broadcast.lite")).a(bVar2, z);
        } else if (ZeusTransformUtils.instanceOf(a2, VerticalGiftViewHolderOptimize.class)) {
            ((VerticalGiftViewHolderOptimize) ZeusTransformUtils.preCheckCast(a2, VerticalGiftViewHolderOptimize.class, "com.byted.broadcast.lite")).a(bVar2, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> r5) {
        /*
            r4 = this;
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l r0 = r4.c
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r0 = r0.b()
            r1 = 0
            if (r0 == 0) goto L70
            long r2 = r5.s()
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r5 = r0.a(r2)
            if (r5 == 0) goto L70
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l r0 = r4.c
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k r0 = r0.b()
            if (r0 == 0) goto L24
            int r5 = r0.a(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L25
        L24:
            r5 = r1
        L25:
            java.lang.String r0 = "com.byted.broadcast.lite"
            if (r5 == 0) goto L54
            java.lang.Class<java.lang.Number> r2 = java.lang.Number.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r0)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            androidx.viewpager.widget.ViewPager r2 = r4.b
            if (r2 == 0) goto L54
            int r3 = com.bytedance.android.livesdk.gift.util.f.c()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            android.view.View r2 = r2.findViewWithTag(r3)
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r3 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L54
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r2.findViewHolderForAdapterPosition(r5)
            goto L55
        L54:
            r5 = r1
        L55:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r5, r2)
            if (r2 != 0) goto L5e
            goto L5f
        L5e:
            r1 = r5
        L5f:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a> r5 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a r5 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize) r5
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n> r1 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r1, r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n r5 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n) r5
            return r5
        L70:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListVerticalWidget.a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b):com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n");
    }

    private final void c(List<? extends GiftPage> list) {
        ImageView imageView;
        List<? extends GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            this.c.a(list2);
            LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter = this.c;
            Context context = this.context;
            kotlin.jvm.internal.l.b(context, "context");
            liveGiftDialogViewPagerAdapter.a(context, com.bytedance.android.livesdk.gift.util.f.c());
        }
        LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter2 = this.c;
        Context context2 = this.context;
        kotlin.jvm.internal.l.b(context2, "context");
        liveGiftDialogViewPagerAdapter2.a(context2);
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.a(com.bytedance.android.livesdk.gift.util.f.c()), Collection.class, "com.byted.broadcast.lite")).isEmpty()) || (imageView = this.g) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public void a_() {
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        this.a.clear();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public int getLayoutId() {
        return ((ILiveGiftListResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveGiftListResInterpolator.class), ILiveGiftListResInterpolator.class, "com.byted.broadcast.lite")).i();
    }

    private final void d(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list) {
        GiftContext a2;
        q<Map<Long, Long>> q;
        Map map;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.util.f.c() == 5) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g gVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite");
                if ((!ZeusTransformUtils.instanceOf(gVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class) ? null : gVar) != null && (a2 = com.bytedance.android.livesdk.gift.util.a.a()) != null && (q = a2.q()) != null && (map = (Map) ZeusTransformUtils.preCheckCast(q.c(), Map.class, "com.byted.broadcast.lite")) != null) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<Long, Integer> c(int i2) {
        IntRange intRange;
        int first;
        int last;
        RecyclerView recyclerView;
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a2 = com.bytedance.android.livesdk.gift.util.f.a(i2);
        HashMap<Long, Integer> hashMap = new HashMap<>();
        if (a2.isEmpty()) {
            return hashMap;
        }
        ViewPager viewPager = this.b;
        RecyclerView.LayoutManager layoutManager = (viewPager == null || (recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(viewPager.findViewWithTag(Integer.valueOf(i2)), RecyclerView.class, "com.byted.broadcast.lite")) == null) ? null : recyclerView.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            int findFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstCompletelyVisibleItemPosition();
            int findLastCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition == -1 && findLastCompletelyVisibleItemPosition == -1) {
                findFirstCompletelyVisibleItemPosition = 0;
                findLastCompletelyVisibleItemPosition = Math.min(a2.size() - 1, 7);
            }
            if (findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition) {
                while (true) {
                    if (findFirstCompletelyVisibleItemPosition >= 0 && findFirstCompletelyVisibleItemPosition < a2.size()) {
                        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(a2.get(findFirstCompletelyVisibleItemPosition), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class) && ZeusTransformUtils.instanceOf(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class, "com.byted.broadcast.lite")).y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class, "com.byted.broadcast.lite")).y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                            if (cVar == null) {
                                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                            }
                            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(cVar.d()), Integer.valueOf(findFirstCompletelyVisibleItemPosition));
                        } else if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class) && ZeusTransformUtils.instanceOf(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite")).y(), Prop.class)) {
                            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite");
                            if (prop == null) {
                                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                            }
                            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(prop.id), Integer.valueOf(findFirstCompletelyVisibleItemPosition));
                        }
                    }
                    if (findFirstCompletelyVisibleItemPosition == findLastCompletelyVisibleItemPosition) {
                        break;
                    }
                    findFirstCompletelyVisibleItemPosition++;
                }
            }
            if (hashMap.isEmpty() && (intRange = (IntRange) ZeusTransformUtils.preCheckCast(this.c.a().get(Integer.valueOf(i2)), IntRange.class, "com.byted.broadcast.lite")) != null && (first = intRange.getFirst()) <= (last = intRange.getLast())) {
                while (true) {
                    if (first >= 0 && first < a2.size()) {
                        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(a2.get(first), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                        if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class) && ZeusTransformUtils.instanceOf(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class, "com.byted.broadcast.lite")).y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                            com.bytedance.android.livesdk.gift.model.c cVar2 = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class, "com.byted.broadcast.lite")).y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                            if (cVar2 == null) {
                                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                            }
                            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(cVar2.d()), Integer.valueOf(first));
                        }
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 % 4 != 0) {
            return (i2 / 4) + 1;
        }
        return i2 / 4;
    }
}
