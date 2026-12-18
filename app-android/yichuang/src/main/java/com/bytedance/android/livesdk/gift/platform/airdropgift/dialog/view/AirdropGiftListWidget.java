package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.n;
import kotlin.u;

/* compiled from: AirdropGiftListWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u00015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017H\u0002J\u0012\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u001d\u0010\"\u001a\u00020\u001a2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u001d\u0010'\u001a\u00020\u001a2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u0014\u0010(\u001a\u00020\u001a2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002J$\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00062\u0012\u0010,\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0018\u00010-H\u0002J\b\u0010.\u001a\u00020\u001aH\u0016J\b\u0010/\u001a\u00020\u001aH\u0002J\u0010\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftListWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "mViewModel", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "defaultPage", "", "emptyView", "Landroid/view/View;", "mAdapter", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirDropGiftAdapter;", "mCurPosition", "mCurrentPageType", "mMoreThanOneLine", "", "mPageNum", "mPagerBottomShower", "Lcom/bytedance/android/livesdk/chatroom/ui/RtlViewPagerShower;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mSelectedId", "", "mSelectedPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "mTotalPages", "attachSnapHelper", "", "getLayoutId", "getViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "target", "handleStateChange", "state", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPanelSelected", "selectedPanel", "onTabSelected", "pageType", "panelList", "", "onUnload", "showEmptyView", "toggleSelected", "selected", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "updatePage", "curPosition", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftListWidget extends LiveRecyclableWidget {
    public static final a a = new a(null);
    private RecyclerView b;
    private com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a c;
    private RtlViewPagerShower d;
    private View e;
    private final int f;
    private int g;
    private int h;
    private int i;
    private long j;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> k;
    private int l;
    private boolean m;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i n;

    /* compiled from: AirdropGiftListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "Lkotlin/ParameterName;", "name", "state", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class d extends j implements Function1<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c, ab> {
        d(AirdropGiftListWidget airdropGiftListWidget) {
            super(1, airdropGiftListWidget);
        }

        public final String getName() {
            return "handleStateChange";
        }

        public final kotlin.c.d getOwner() {
            return x.b(AirdropGiftListWidget.class);
        }

        public final String getSignature() {
            return "handleStateChange(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
            ((AirdropGiftListWidget) ZeusTransformUtils.preCheckCast(this.receiver, AirdropGiftListWidget.class, "com.byted.broadcast.lite")).a(cVar);
        }
    }

    public AirdropGiftListWidget(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        l.d(iVar, "mViewModel");
        this.n = iVar;
        this.f = 100;
        this.l = -1;
    }

    /* compiled from: AirdropGiftListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftListWidget$Companion;", "", "()V", "GIFT_COUNT_PER_PAGE", "", "PAGE_COLUMN", "PAGE_ROW", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.no_data_view, "id", "no_data_view"));
        l.b(findViewById, "findViewById(R.id.no_data_view)");
        this.e = findViewById;
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view"));
        l.b(findViewById2, "findViewById(R.id.recycler_view)");
        this.b = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById2, RecyclerView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower"));
        l.b(findViewById3, "findViewById(R.id.pager_bottom_shower)");
        this.d = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById3, RtlViewPagerShower.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_airdrop_gift_list_widget, "layout", "ttlive_airdrop_gift_list_widget");
    }

    public void b(Object[] objArr) {
        this.c = new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a(this.context, this.n);
        this.m = this.n.j() || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        c();
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            l.c("mRecyclerView");
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar = this.c;
        if (aVar == null) {
            l.c("mAdapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(aVar, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSGridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(16);
        recyclerView.setVerticalFadingEdgeEnabled(true);
        recyclerView.setFadingEdgeLength(ay.b(30));
        int b2 = ay.b(12);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        recyclerView.addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new Decoration(b2, context, this.n), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        this.n.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c>) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.d((Function1) ZeusTransformUtils.preCheckCast(new d((AirdropGiftListWidget) ZeusTransformUtils.preCheckCast(this, AirdropGiftListWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Observer.class, "com.byted.broadcast.lite"));
        this.n.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(24, null));
        this.n.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(3, null));
        this.n.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(5, Integer.valueOf(this.f)));
        RtlViewPagerShower rtlViewPagerShower = this.d;
        if (rtlViewPagerShower == null) {
            l.c("mPagerBottomShower");
        }
        rtlViewPagerShower.setMargin(((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_MARGIN, 0), Number.class, "com.byted.broadcast.lite")).intValue());
        n nVar = (n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_ICON, new n(Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_normal, "drawable", "ttlive_bg_gift_pager_shower_normal")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_selected, "drawable", "ttlive_bg_gift_pager_shower_selected")))), n.class, "com.byted.broadcast.lite");
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(nVar.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        RtlViewPagerShower rtlViewPagerShower2 = this.d;
        if (rtlViewPagerShower2 == null) {
            l.c("mPagerBottomShower");
        }
        rtlViewPagerShower2.a(ContextCompat.getDrawable(this.context, intValue), ContextCompat.getDrawable(this.context, intValue2));
    }

    public void a_() {
        this.n.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        if (cVar == null) {
            return;
        }
        int a2 = cVar.a();
        if (a2 == 1) {
            GiftPage f = cVar.f();
            int i = f != null ? glide.pageType : this.f;
            a(i, (List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) cVar.e());
            if (i != this.l) {
                this.j = 0L;
                this.l = i;
                return;
            }
            return;
        }
        if (a2 != 2) {
            if (a2 != 4) {
                if (a2 != 6) {
                    return;
                }
                a(b.a.IDLE);
                this.j = 0L;
                return;
            }
            GiftPage f2 = cVar.f();
            a(f2 != null ? f2.pageType : this.f, (List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) cVar.e());
            if (cVar.b() != null) {
                this.n.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(6, cVar.b()));
                return;
            }
            return;
        }
        AirdropGiftListWidget airdropGiftListWidget = (AirdropGiftListWidget) ZeusTransformUtils.preCheckCast(this, AirdropGiftListWidget.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> b2 = cVar.b();
        if (b2 != null) {
            l.b(b2, "state.selectedPanel ?: return");
            if (b2.s() == airdropGiftListWidget.j) {
                RecyclerView.ViewHolder a3 = airdropGiftListWidget.a(b2);
                if (ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.class)) {
                    int i2 = 0;
                    if (ZeusTransformUtils.instanceOf(b2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                        Object y = b2.y();
                        if (y == null) {
                            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                        }
                        i2 = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
                    } else if (ZeusTransformUtils.instanceOf(b2.y(), Prop.class)) {
                        Object y2 = b2.y();
                        if (y2 == null) {
                            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                        }
                        i2 = ((Prop) ZeusTransformUtils.preCheckCast(y2, Prop.class, "com.byted.broadcast.lite")).diamond;
                    }
                    int g = i2 * cVar.g();
                    if (g > 0) {
                        ((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.class, "com.byted.broadcast.lite")).a(g);
                    }
                }
            } else {
                airdropGiftListWidget.b(b2);
                airdropGiftListWidget.j = b2.s();
            }
            if (cVar.o()) {
                cVar.p();
            }
        }
    }

    private final RecyclerView.ViewHolder a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (bVar == null) {
            return null;
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar = this.c;
        if (aVar == null) {
            l.c("mAdapter");
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a2 = aVar.a(bVar.s());
        if (a2 == null) {
            return null;
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar2 = this.c;
        if (aVar2 == null) {
            l.c("mAdapter");
        }
        int a3 = aVar2.a(a2);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            l.c("mRecyclerView");
        }
        return recyclerView.findViewHolderForAdapterPosition(a3);
    }

    private final void a(int i, List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list) {
        List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            b();
            return;
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar = this.c;
        if (aVar == null) {
            l.c("mAdapter");
        }
        aVar.b();
        if (i != this.l) {
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar2 = this.c;
            if (aVar2 == null) {
                l.c("mAdapter");
            }
            aVar2.a();
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar3 = this.c;
        if (aVar3 == null) {
            l.c("mAdapter");
        }
        aVar3.a(list2, this.m);
        if (!Lists.isEmpty(list2)) {
            this.g = 0;
            RtlViewPagerShower rtlViewPagerShower = this.d;
            if (rtlViewPagerShower == null) {
                l.c("mPagerBottomShower");
            }
            rtlViewPagerShower.setVisibility(0);
            this.i = ((list2.size() - 1) / 3) + 1;
            RtlViewPagerShower rtlViewPagerShower2 = this.d;
            if (rtlViewPagerShower2 == null) {
                l.c("mPagerBottomShower");
            }
            rtlViewPagerShower2.a(this.i, this.g);
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                l.c("mRecyclerView");
            }
            recyclerView.setVisibility(0);
            RtlViewPagerShower rtlViewPagerShower3 = this.d;
            if (rtlViewPagerShower3 == null) {
                l.c("mPagerBottomShower");
            }
            rtlViewPagerShower3.setVisibility((this.i <= 1 || !this.m) ? 8 : 0);
            View view = this.e;
            if (view == null) {
                l.c("emptyView");
            }
            view.setVisibility(8);
            return;
        }
        b();
    }

    private final void b() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            l.c("mRecyclerView");
        }
        recyclerView.setVisibility(4);
        RtlViewPagerShower rtlViewPagerShower = this.d;
        if (rtlViewPagerShower == null) {
            l.c("mPagerBottomShower");
        }
        rtlViewPagerShower.setVisibility(4);
        View view = this.e;
        if (view == null) {
            l.c("emptyView");
        }
        view.setVisibility(0);
    }

    private final void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        a(b.a.IDLE);
        this.k = bVar;
        a(b.a.NORMAL_SELECTED);
    }

    private final void a(b.a aVar) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = this.k;
        if (bVar != null) {
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar2 = this.c;
            if (aVar2 == null) {
                l.c("mAdapter");
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a2 = aVar2.a(bVar.s());
            if (a2 != null) {
                a2.a(aVar);
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = this.k;
                if (bVar2 == null) {
                    l.a();
                }
                a2.b(bVar2.A());
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.k;
                if (a2 != bVar3) {
                    if (bVar3 == null) {
                        l.a();
                    }
                    bVar3.b(false);
                }
                com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar3 = this.c;
                if (aVar3 == null) {
                    l.c("mAdapter");
                }
                int a3 = aVar3.a(a2);
                RecyclerView recyclerView = this.b;
                if (recyclerView == null) {
                    l.c("mRecyclerView");
                }
                recyclerView.scrollToPosition(a3);
                com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.a aVar4 = this.c;
                if (aVar4 == null) {
                    l.c("mAdapter");
                }
                aVar4.notifyItemRangeChanged(a3, 1);
            }
        }
    }

    /* compiled from: AirdropGiftListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftListWidget$attachSnapHelper$snapHelper$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/pager/GridPagerSnapHelper;", "findSnapView", "Landroid/view/View;", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "findTargetSnapPosition", "", "velocityX", "velocityY", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.livesdk.gift.platform.core.ui.a_.a {
        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.a, com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
        public int a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
            l.d(layoutManager, "layoutManager");
            AirdropGiftListWidget.this.h = super.a(layoutManager, i, i2);
            AirdropGiftListWidget airdropGiftListWidget = AirdropGiftListWidget.this;
            airdropGiftListWidget.a(airdropGiftListWidget.h);
            return AirdropGiftListWidget.this.h;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.a, com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
        public View a(RecyclerView.LayoutManager layoutManager) {
            l.d(layoutManager, "layoutManager");
            View a = super.a(layoutManager);
            if (a == null) {
                return null;
            }
            l.b(a, "super.findSnapView(layoutManager) ?: return null");
            AirdropGiftListWidget.this.h = layoutManager.getPosition(a);
            AirdropGiftListWidget airdropGiftListWidget = AirdropGiftListWidget.this;
            airdropGiftListWidget.a(airdropGiftListWidget.h);
            return a;
        }
    }

    private final void c() {
        com.bytedance.android.livesdk.gift.platform.core.ui.a_.a aVar = (com.bytedance.android.livesdk.gift.platform.core.ui.a_.a) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.android.livesdk.gift.platform.core.ui.a_.a.class, "com.byted.broadcast.lite");
        aVar.a(1).b(3).c(15);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            l.c("mRecyclerView");
        }
        aVar.a(recyclerView);
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            l.c("mRecyclerView");
        }
        recyclerView2.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new b(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AirdropGiftListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftListWidget$attachSnapHelper$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends RecyclerView.OnScrollListener {
        b() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            if (newState == 0) {
                return;
            }
            AirdropGiftListWidget airdropGiftListWidget = AirdropGiftListWidget.this;
            airdropGiftListWidget.a(airdropGiftListWidget.h);
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        int i2 = i / 3;
        if (i2 < 0 || i2 >= this.i) {
            return;
        }
        this.g = i2;
        RtlViewPagerShower rtlViewPagerShower = this.d;
        if (rtlViewPagerShower == null) {
            l.c("mPagerBottomShower");
        }
        rtlViewPagerShower.a(this.g);
    }
}
