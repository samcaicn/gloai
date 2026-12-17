package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.RowLocation;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ai;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.u;

/* compiled from: LiveGiftDialogViewPagerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 W2\u00020\u0001:\u0001WB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002J \u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0006H\u0002J \u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u0010(\u001a\u00020\u00062\u0006\u00100\u001a\u000201H\u0016J\u0012\u00102\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u0006H\u0002J\b\u00103\u001a\u00020\"H\u0002J\u0016\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020+2\u0006\u0010'\u001a\u00020\u0006J\b\u00106\u001a\u00020\u0006H\u0016J\b\u00107\u001a\u0004\u0018\u00010\tJ>\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00062\u001c\u0010;\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030=\u0012\u0004\u0012\u00020\"0<H\u0002J\u000e\u0010>\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006J\b\u0010?\u001a\u00020@H\u0002J\u0010\u0010A\u001a\u00020\u00062\u0006\u00100\u001a\u000201H\u0016J\u0018\u0010B\u001a\u0002012\u0006\u0010.\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0006H\u0016J\u0018\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u000201H\u0016J\"\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u001bH\u0002J\u001a\u0010J\u001a\u00020\"2\b\u0010H\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0006H\u0002J*\u0010K\u001a\u00020\"2\u0006\u0010H\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010I\u001a\u00020\u001b2\b\b\u0002\u0010L\u001a\u00020\u001bJ\u0016\u0010M\u001a\u00020\"2\u0006\u00105\u001a\u00020+2\u0006\u0010'\u001a\u00020\u0006J\u0014\u0010N\u001a\u00020\"2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00140PJ\u0016\u0010Q\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010R\u001a\u00020\"2\u0006\u00105\u001a\u00020+J\u0018\u0010S\u001a\u00020\"2\u0006\u0010T\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0006H\u0002J\u0010\u0010V\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006X"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "GIFT_SHOW_PERCENT", "", "adapterCache", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogRvAdapter;", "currentGiftPositionRange", "Lkotlin/ranges/IntRange;", "getCurrentGiftPositionRange", "()Ljava/util/Map;", "setCurrentGiftPositionRange", "(Ljava/util/Map;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "giftPageList", "", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "giftPositionRange", "giftPositionRangeForCurrent", "giftShowMap", "", "giftShowRowRange", "isFlushedPage", "", "isSendUseredInfo", "positionCache", "scrollStartTime", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "changeCurrentPosition", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "pageType", "position", "createRecyclerView", "ctx", "Landroid/content/Context;", "adapter", "destroyItem", "container", "Landroid/view/ViewGroup;", "obj", "", "findAdapterByPageType", "flushCache", "flushPage", "context", "getCount", "getCurrentRecyclerViewAdapter", "getDiffAndLogGift", "old", "new", "action", "Lkotlin/Function2;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getIndexByGiftType", "getItemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getItemPosition", "instantiateItem", "isViewFromObject", "k", "Landroid/view/View;", v.a, "logScroll", "recyclerView", "changeTab", "logScrollForStrategy", "onScrolledFun", "init", "putPage", "putPages", "pages", "", "putPositionCache", "putProp", "updateRowLocation", "startPosition", "endPosition", "updateTabContent", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftDialogViewPagerAdapter extends PagerAdapter {
    private final Map<Integer, Boolean> b;
    private final List<GiftPage> c;
    private final Map<Integer, Integer> d;
    private final Map<Integer, LiveGiftDialogRvAdapter> e;
    private IntRange f;
    private IntRange g;
    private Map<Integer, IntRange> h;
    private long i;
    private final int j;
    private Disposable k;
    private boolean l;
    private final Map<Integer, Long> m;
    private IntRange n;
    private final r o;
    public static final a a = new a(null);
    private static final int p = p;
    private static final int p = p;
    private static final int q = q;
    private static final int q = q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftDialogViewPagerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "index", "", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "invoke", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogViewPagerAdapter$logScroll$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function2<Integer, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>, ab> {
        final /* synthetic */ RecyclerView b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView recyclerView, int i, boolean z) {
            super(2);
            this.b = recyclerView;
            this.c = i;
            this.d = z;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
            kotlin.jvm.internal.l.d(bVar, "panel");
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(i);
            if (!ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, SimpleSweepGiftViewHolder.class)) {
                findViewHolderForAdapterPosition = null;
            }
            SimpleSweepGiftViewHolder simpleSweepGiftViewHolder = (SimpleSweepGiftViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, SimpleSweepGiftViewHolder.class, "com.byted.broadcast.lite");
            GiftLogUtils.a(bVar.s(), ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class), i, simpleSweepGiftViewHolder != null ? simpleSweepGiftViewHolder.k() : false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftDialogViewPagerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        final /* synthetic */ RecyclerView b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        d(RecyclerView recyclerView, int i, boolean z) {
            this.b = recyclerView;
            this.c = i;
            this.d = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            Disposable disposable = LiveGiftDialogViewPagerAdapter.this.k;
            if (disposable != null) {
                disposable.dispose();
            }
            LiveGiftDialogViewPagerAdapter.this.a(this.b, this.c, this.d);
            LiveGiftDialogViewPagerAdapter.this.a(this.b, this.c);
        }
    }

    public LiveGiftDialogViewPagerAdapter(r rVar) {
        kotlin.jvm.internal.l.d(rVar, "viewModel");
        this.o = rVar;
        this.b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.e = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.f = new IntRange(-1, -1);
        this.g = new IntRange(-1, -1);
        this.h = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.j = q;
        this.m = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.n = new IntRange(-1, -1);
    }

    public final Map<Integer, IntRange> a() {
        return this.h;
    }

    /* compiled from: LiveGiftDialogViewPagerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogViewPagerAdapter$Companion;", "", "()V", "GIFT_END_SHOW_PERCENT", "", "GIFT_START_SHOW_PERCENT", "ITEMS_PER_ROW", "PAGE_COUNT", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(int i, int i2) {
        this.d.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public Object instantiateItem(ViewGroup container, int position) {
        kotlin.jvm.internal.l.d(container, "container");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(container.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int i = ((GiftPage) ZeusTransformUtils.preCheckCast(this.c.get(position), GiftPage.class, "com.byted.broadcast.lite")).pageType;
        LiveGiftDialogRvAdapter liveGiftDialogRvAdapter = (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
        if (liveGiftDialogRvAdapter == null) {
            liveGiftDialogRvAdapter = new LiveGiftDialogRvAdapter(context, i, this.o);
        }
        this.e.put(Integer.valueOf(i), liveGiftDialogRvAdapter);
        b(i);
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(container.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "container.context");
        RecyclerView a2 = a(context2, liveGiftDialogRvAdapter, i);
        a2.setTag(Integer.valueOf(i));
        RecyclerView.LayoutManager layoutManager = a2.getLayoutManager();
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), Integer.class, "com.byted.broadcast.lite");
        a(layoutManager, a2, i, num != null ? num.intValue() : 0);
        container.addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"));
        return a2;
    }

    private final void a(RecyclerView.LayoutManager layoutManager, RecyclerView recyclerView, int i, int i2) {
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            int findFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstCompletelyVisibleItemPosition();
            int findLastCompletelyVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition > i2 || findLastCompletelyVisibleItemPosition < i2) {
                if (com.bytedance.android.livesdk.gift.platform.core.utils.e.a() && this.o.j()) {
                    ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(i2, ay.b(43));
                } else {
                    ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(i2, ay.b(2));
                }
                a(recyclerView, i, false, true);
                return;
            }
        }
        recyclerView.scrollToPosition(i2);
    }

    public void destroyItem(ViewGroup container, int position, Object obj) {
        kotlin.jvm.internal.l.d(container, "container");
        kotlin.jvm.internal.l.d(obj, "obj");
        if (ZeusTransformUtils.instanceOf(obj, RecyclerView.class)) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite")).getLayoutManager();
            if (!ZeusTransformUtils.instanceOf(layoutManager, GridLayoutManager.class)) {
                layoutManager = null;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite");
            if (gridLayoutManager != null) {
                int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
                Object tag = ((RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite")).getTag();
                if (tag == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                this.d.put(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(tag, Integer.class, "com.byted.broadcast.lite")).intValue()), Integer.valueOf(findFirstVisibleItemPosition));
            }
            container.removeView((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        }
    }

    public int getItemPosition(Object obj) {
        kotlin.jvm.internal.l.d(obj, "obj");
        if (!ZeusTransformUtils.instanceOf(obj, RecyclerView.class)) {
            return -1;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(Integer.valueOf(((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).pageType));
        }
        if (!s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), ((RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite")).getTag())) {
            return -2;
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.c, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            int i2 = ((GiftPage) ZeusTransformUtils.preCheckCast(this.c.get(i), GiftPage.class, "com.byted.broadcast.lite")).pageType;
            Object tag = ((RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite")).getTag();
            if (ZeusTransformUtils.instanceOf(tag, Integer.class) && i2 == ((Integer) ZeusTransformUtils.preCheckCast(tag, Integer.class, "com.byted.broadcast.lite")).intValue()) {
                return i;
            }
        }
        return -1;
    }

    public boolean isViewFromObject(View k, Object v) {
        kotlin.jvm.internal.l.d(k, "k");
        kotlin.jvm.internal.l.d(v, v.a);
        return kotlin.jvm.internal.l.a(k, v);
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        if (!this.e.containsKey(5)) {
            this.e.put(5, new LiveGiftDialogRvAdapter(context2, 5, this.o));
        }
        LiveGiftDialogRvAdapter liveGiftDialogRvAdapter = (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(5), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
        if (liveGiftDialogRvAdapter != null) {
            liveGiftDialogRvAdapter.a(com.bytedance.android.livesdk.gift.util.f.a(5));
        }
    }

    private final void c() {
        Iterator<Map.Entry<Integer, LiveGiftDialogRvAdapter>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                collection.add(Integer.valueOf(((GiftPage) ZeusTransformUtils.preCheckCast(it2.next(), GiftPage.class, "com.byted.broadcast.lite")).pageType));
            }
            if (!((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).contains(entry.getKey())) {
                it.remove();
            }
        }
    }

    public final void a(List<? extends GiftPage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "pages");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (((GiftPage) ZeusTransformUtils.preCheckCast(obj, GiftPage.class, "com.byted.broadcast.lite")).display) {
                collection.add(obj);
            }
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        this.c.clear();
        this.c.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
        c();
        notifyDataSetChanged();
        this.b.clear();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            int i = ((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).pageType;
        }
    }

    public final void a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return;
        }
        this.b.put(Integer.valueOf(i), true);
        b(context2, i);
    }

    public final void b(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        if (!this.e.containsKey(Integer.valueOf(i))) {
            this.e.put(Integer.valueOf(i), new LiveGiftDialogRvAdapter(context2, i, this.o));
        }
        LiveGiftDialogRvAdapter liveGiftDialogRvAdapter = (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
        if (liveGiftDialogRvAdapter != null) {
            liveGiftDialogRvAdapter.a(com.bytedance.android.livesdk.gift.util.f.a(i));
        }
        notifyDataSetChanged();
    }

    public int getCount() {
        return this.c.size();
    }

    private final RecyclerView a(Context context, LiveGiftDialogRvAdapter liveGiftDialogRvAdapter, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_view_vertical_recycler_view, "layout", "ttlive_view_vertical_recycler_view"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.support.v7.widget.RecyclerView");
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate, RecyclerView.class, "com.byted.broadcast.lite");
        recyclerView.getRecycledViewPool().setMaxRecycledViews(1, 12);
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(liveGiftDialogRvAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSGridLayoutManager(context2, 4, 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        recyclerView.addItemDecoration(d());
        recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new b(recyclerView, this, liveGiftDialogRvAdapter, context2, i), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        return recyclerView;
    }

    /* compiled from: LiveGiftDialogViewPagerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J \u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogViewPagerAdapter$createRecyclerView$1$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "cancelHandler", "Landroid/os/Handler;", "getCancelHandler", "()Landroid/os/Handler;", "cancelRunnable", "Ljava/lang/Runnable;", "getCancelRunnable", "()Ljava/lang/Runnable;", "curState", "", "getCurState", "()I", "setCurState", "(I)V", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "onScrolled", "dx", "dy", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends RecyclerView.OnScrollListener {
        final /* synthetic */ RecyclerView a;
        final /* synthetic */ LiveGiftDialogViewPagerAdapter b;
        final /* synthetic */ LiveGiftDialogRvAdapter c;
        final /* synthetic */ Context d;
        final /* synthetic */ int e;
        private final Handler f;
        private final Runnable g;
        private int h;

        b(RecyclerView recyclerView, LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter, LiveGiftDialogRvAdapter liveGiftDialogRvAdapter, Context context, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = recyclerView;
            this.b = liveGiftDialogViewPagerAdapter;
            this.c = liveGiftDialogRvAdapter;
            this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.e = i;
            this.f = new Handler();
            this.g = (Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.l.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(-1);
                    b.this.a.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                }
            }, Runnable.class, "com.byted.broadcast.lite");
            this.h = -1;
        }

        public final void a(int i) {
            this.h = i;
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            if (i != 0 || i2 != 0) {
                this.b.a(recyclerView, this.e, false, true);
            }
            this.f.removeCallbacks(this.g);
            if (this.h == 2) {
                this.f.postDelayed(this.g, 20L);
            }
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
            this.h = i;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                layoutManager = null;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
            if (linearLayoutManager != null) {
                this.b.b(linearLayoutManager.findFirstCompletelyVisibleItemPosition(), linearLayoutManager.findLastCompletelyVisibleItemPosition());
            }
            if (i != 0) {
                if (i == 1) {
                    this.b.i = System.currentTimeMillis();
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f.postDelayed(this.g, 20L);
                    return;
                }
            }
            if ((!kotlin.jvm.internal.l.a(this.b.f, new IntRange(-1, -1))) && (!kotlin.jvm.internal.l.a(this.b.f, (IntRange) ZeusTransformUtils.preCheckCast(this.b.a().get(Integer.valueOf(this.e)), IntRange.class, "com.byted.broadcast.lite")))) {
                GiftLogUtils.a.a(this.e, new IntRange((this.b.f.getFirst() / 4) + 1, (this.b.f.getLast() / 4) + 1), this.b.f.getLast() - this.b.f.getFirst(), (System.currentTimeMillis() - this.b.i) / 1000, 0, "");
                LiveGiftDialogViewPagerAdapter liveGiftDialogViewPagerAdapter = this.b;
                IntRange intRange = (IntRange) ZeusTransformUtils.preCheckCast(liveGiftDialogViewPagerAdapter.a().get(Integer.valueOf(this.e)), IntRange.class, "com.byted.broadcast.lite");
                if (intRange == null) {
                    intRange = new IntRange(-1, -1);
                }
                liveGiftDialogViewPagerAdapter.f = intRange;
            }
        }
    }

    public final void a(RecyclerView recyclerView, int i, boolean z, boolean z2) {
        kotlin.jvm.internal.l.d(recyclerView, "recyclerView");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2 = com.bytedance.android.livesdk.gift.util.f.d();
        if (d2 != null) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.c(d2), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        if (!this.l && !z2) {
            this.l = true;
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.w(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        if (z) {
            this.g = new IntRange(-1, -1);
            this.f = new IntRange(-1, -1);
            this.k = com.bytedance.android.live.core.rxutils.ObservableCompat.a.a(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(recyclerView, i, z), Consumer.class, "com.byted.broadcast.lite"));
        } else {
            a(recyclerView, i, z);
            a(recyclerView, i);
        }
    }

    private final RecyclerView.ItemDecoration d() {
        return (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new TopPaddingDecoration((com.bytedance.android.livesdk.gift.platform.core.utils.e.a() && this.o.j()) ? ay.b(44) : 0, 0), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite");
    }

    private final void b(int i) {
        LiveGiftDialogRvAdapter c2 = c(i);
        if (c2 != null) {
            c2.notifyDataSetChanged();
        }
    }

    public final int a(int i) {
        Iterator<GiftPage> it = this.c.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).pageType == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private final LiveGiftDialogRvAdapter c(int i) {
        return (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
    }

    public final LiveGiftDialogRvAdapter b() {
        return (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(com.bytedance.android.livesdk.gift.util.f.c())), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RecyclerView recyclerView, int i, boolean z) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
        if (linearLayoutManager != null) {
            int first = this.f.getFirst();
            int last = this.f.getLast();
            int a2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.d.a(linearLayoutManager, recyclerView, this.j);
            int b2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.d.b(linearLayoutManager, recyclerView, this.j);
            if (first == 0 || first > a2) {
                first = a2;
            }
            if (last == 0 || last < b2) {
                last = b2;
            }
            this.f = new IntRange(first, last);
            a(this.g, new IntRange(a2, b2), i, (Function2<? super Integer, ? super com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>, ab>) ZeusTransformUtils.preCheckCast(new c(recyclerView, i, z), Function2.class, "com.byted.broadcast.lite"));
            this.g = new IntRange(a2, b2);
            this.h.put(Integer.valueOf(i), new IntRange(a2, b2));
            if (z) {
                b(a2, b2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RecyclerView recyclerView, int i) {
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class) ? layoutManager : null, LinearLayoutManager.class, "com.byted.broadcast.lite");
        if (linearLayoutManager != null) {
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = q;
            int a2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.d.a(linearLayoutManager, recyclerView, i2);
            int b2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.d.b(linearLayoutManager, recyclerView, i2);
            Map<? extends Integer, ? extends Long> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator<Map.Entry<Integer, Long>> it = this.m.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(entry.getKey(), Number.class, "com.byted.broadcast.lite")).intValue();
                long longValue = ((Number) ZeusTransformUtils.preCheckCast(entry.getValue(), Number.class, "com.byted.broadcast.lite")).longValue();
                if (new IntRange(a2, b2).contains(intValue)) {
                    map.put(Integer.valueOf(intValue), Long.valueOf(longValue));
                }
            }
            this.m.clear();
            this.m.putAll(map);
            int i3 = p;
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(new IntRange(com.bytedance.android.livesdk.gift.platform.business.effect.c.d.a(linearLayoutManager, recyclerView, i3), com.bytedance.android.livesdk.gift.platform.business.effect.c.d.b(linearLayoutManager, recyclerView, i3)), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                int nextInt = ((ai) ZeusTransformUtils.preCheckCast(it2, ai.class, "com.byted.broadcast.lite")).nextInt();
                if (!this.m.containsKey(Integer.valueOf(nextInt))) {
                    this.m.put(Integer.valueOf(nextInt), Long.valueOf(currentTimeMillis));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i, int i2) {
        IntRange intRange;
        GiftContext a2;
        w<RowLocation> s;
        if (kotlin.jvm.internal.l.a(new IntRange(i, i2), new IntRange(0, 0))) {
            intRange = new IntRange(0, 0);
        } else {
            intRange = new IntRange((i / 4) + 1, (i2 / 4) + 1);
        }
        if ((!kotlin.jvm.internal.l.a(intRange, this.n)) && (a2 = com.bytedance.android.livesdk.gift.util.a.a()) != null && (s = a2.s()) != null) {
            s.a(new RowLocation((i / 4) + 1, (i2 / 4) + 1));
        }
        this.n = intRange;
    }

    private final void a(IntRange intRange, IntRange intRange2, int i, Function2<? super Integer, ? super com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>, ab> function2) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a2;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar;
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first <= last) {
            while (first != -1) {
                if (!intRange.contains(first)) {
                    LiveGiftDialogRvAdapter liveGiftDialogRvAdapter = (LiveGiftDialogRvAdapter) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), LiveGiftDialogRvAdapter.class, "com.byted.broadcast.lite");
                    if (liveGiftDialogRvAdapter == null || (a2 = liveGiftDialogRvAdapter.a()) == null || (bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(s.c(a2, first), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    } else {
                        function22.invoke(Integer.valueOf(first), bVar);
                    }
                }
                if (first == last) {
                    return;
                } else {
                    first++;
                }
            }
        }
    }
}
