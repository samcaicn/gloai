package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.j;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveGiftListWidgetV1.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001:B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0003J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0018\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014H\u0002J\u0012\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\bH\u0002J\u001d\u0010(\u001a\u00020\u001e2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\u001d\u0010-\u001a\u00020\u001e2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\u0016\u0010.\u001a\u00020\u001e2\f\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014H\u0002J$\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\b2\u0012\u00102\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0018\u000103H\u0002J\b\u00104\u001a\u00020\u001eH\u0016J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006;"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftListWidgetV1;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "mAdapter", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogAdapter;", "mCurPosition", "", "mCurrentPageType", "mHasPagerBottomShower", "", "mIsVertical", "mNoDataView", "Landroid/view/View;", "mPageNum", "mPagerBottomShower", "Lcom/bytedance/android/livesdk/chatroom/ui/RtlViewPagerShower;", "mPanels", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mSelectedId", "", "mSelectedPanel", "mTotalPages", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "attachSnapHelper", "", "getLayoutId", "getViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "target", "handleStateChange", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "log", "page", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPanelSelected", "selectedPanel", "onTabSelected", "pageType", "panelList", "", "onUnload", "toggleSelected", "selected", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "updatePage", "curPosition", "GiftSSGridLayoutManager", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftListWidgetV1 extends LiveRecyclableWidget {
    private final ArrayList<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a;
    private RecyclerView b;
    private j c;
    private RtlViewPagerShower d;
    private View e;
    private int f;
    private int g;
    private int h;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> i;
    private long j;
    private int k;
    private boolean l;
    private boolean m;
    private final r n;

    /* compiled from: LiveGiftListWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
            LiveGiftListWidgetV1.this.a(eVar);
        }
    }

    public void a(Object[] objArr) {
        this.b = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list")), RecyclerView.class, "com.byted.broadcast.lite");
        this.d = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite");
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.no_data_view, "id", "no_data_view"));
    }

    public void b(Object[] objArr) {
        RecyclerView.LayoutManager layoutManager;
        this.n.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e>) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
        this.l = this.n.j();
        this.m = false;
        this.c = new j(this.context, this.n);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.c, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            if (this.l) {
                Context context = this.context;
                l.b(context, "context");
                layoutManager = (RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new a(this, context, 2, 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite");
            } else {
                layoutManager = (RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager(this.context, 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite");
            }
            recyclerView3.setLayoutManager(layoutManager);
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 != null) {
            recyclerView5.setItemViewCacheSize(16);
        }
        if (this.l) {
            b();
        }
        RtlViewPagerShower rtlViewPagerShower = this.d;
        if (rtlViewPagerShower != null) {
            rtlViewPagerShower.setMargin(0);
        }
        RtlViewPagerShower rtlViewPagerShower2 = this.d;
        if (rtlViewPagerShower2 != null) {
            Context context2 = this.context;
            l.b(context2, "context");
            Drawable drawable = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_normal, "drawable", "ttlive_bg_gift_pager_shower_normal"));
            Context context3 = this.context;
            l.b(context3, "context");
            rtlViewPagerShower2.a(drawable, ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_selected, "drawable", "ttlive_bg_gift_pager_shower_selected")));
        }
        this.n.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(2, null));
        this.n.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(4, null));
        this.n.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(3, null));
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.p(false, false, false, 7, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        this.n.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gift_content_widget, "layout", "ttlive_dialog_gift_content_widget");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        if (eVar == null) {
            return;
        }
        int a2 = eVar.a();
        if (a2 == 1) {
            GiftPage h = eVar.h();
            int i = h != null ? h.pageType : 1;
            a(i, (List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) eVar.g());
            if (i != this.k) {
                this.j = 0L;
                this.k = i;
                b(1);
                return;
            }
            return;
        }
        if (a2 == 2) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b2 = eVar.b();
            if (b2 != null) {
                a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>) b2);
                this.j = b2.s();
                return;
            }
            return;
        }
        if (a2 != 4) {
            if (a2 != 6) {
                return;
            }
            a(b.a.IDLE);
            this.j = 0L;
            return;
        }
        GiftPage h2 = eVar.h();
        a(h2 != null ? h2.pageType : 1, (List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) eVar.g());
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b3 = eVar.b();
        if (b3 != null) {
            this.n.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(6, b3));
        }
        a(b.a.IDLE);
        this.j = 0L;
    }

    private final void a(int i, List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list) {
        j jVar;
        List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        this.a.clear();
        this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        j jVar2 = this.c;
        if (jVar2 != null) {
            jVar2.b();
        }
        if (i != this.k && (jVar = this.c) != null) {
            jVar.a();
        }
        j jVar3 = this.c;
        if (jVar3 != null) {
            jVar3.a(list2, this.l);
        }
        int i2 = 8;
        if (!Lists.isEmpty(list2)) {
            this.f = 0;
            RtlViewPagerShower rtlViewPagerShower = this.d;
            if (rtlViewPagerShower != null) {
                rtlViewPagerShower.setVisibility(0);
            }
            int size = ((list2.size() - 1) / 8) + 1;
            this.h = size;
            RtlViewPagerShower rtlViewPagerShower2 = this.d;
            if (rtlViewPagerShower2 != null) {
                rtlViewPagerShower2.a(size, this.f);
            }
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            RtlViewPagerShower rtlViewPagerShower3 = this.d;
            if (rtlViewPagerShower3 != null) {
                if (this.h > 1 && this.m) {
                    i2 = 0;
                }
                rtlViewPagerShower3.setVisibility(i2);
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        RtlViewPagerShower rtlViewPagerShower4 = this.d;
        if (rtlViewPagerShower4 != null) {
            rtlViewPagerShower4.setVisibility(8);
        }
    }

    private final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        a(b.a.IDLE);
        this.i = bVar;
        a(b.a.NORMAL_SELECTED);
    }

    private final void a(b.a aVar) {
        j jVar;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = this.i;
        if (bVar == null || (jVar = this.c) == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a2 = jVar.a(bVar != null ? bVar.s() : 0L);
        if (a2 != null) {
            a2.a(aVar);
            if (ZeusTransformUtils.instanceOf(a2.y(), Prop.class)) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = this.i;
                if (ZeusTransformUtils.instanceOf(bVar2 != null ? bVar2.y() : null, Prop.class)) {
                    Object y = a2.y();
                    if (y == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                    }
                    Prop prop = (Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.i;
                    Object y2 = bVar3 != null ? bVar3.y() : null;
                    if (y2 == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                    }
                    prop.count = ((Prop) ZeusTransformUtils.preCheckCast(y2, Prop.class, "com.byted.broadcast.lite")).count;
                }
            }
            j jVar2 = this.c;
            int a3 = jVar2 != null ? jVar2.a(a2) : 0;
            j jVar3 = this.c;
            if (jVar3 != null) {
                jVar3.notifyItemRangeChanged(a3, 1);
            }
        }
    }

    /* compiled from: LiveGiftListWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftListWidgetV1$attachSnapHelper$snapHelper$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/pager/GridPagerSnapHelper;", "findSnapView", "Landroid/view/View;", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "findTargetSnapPosition", "", "velocityX", "velocityY", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.livesdk.gift.platform.core.ui.a.a {
        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.a, com.bytedance.android.livesdk.gift.platform.core.ui.a.c
        public int a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
            l.d(layoutManager, "layoutManager");
            LiveGiftListWidgetV1.this.g = super.a(layoutManager, i, i2);
            LiveGiftListWidgetV1 liveGiftListWidgetV1 = LiveGiftListWidgetV1.this;
            liveGiftListWidgetV1.a(liveGiftListWidgetV1.g);
            return LiveGiftListWidgetV1.this.g;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.a, com.bytedance.android.livesdk.gift.platform.core.ui.a.c
        public View a(RecyclerView.LayoutManager layoutManager) {
            l.d(layoutManager, "layoutManager");
            View a = super.a(layoutManager);
            if (a == null) {
                return null;
            }
            l.b(a, "super.findSnapView(layoutManager) ?: return null");
            LiveGiftListWidgetV1.this.g = layoutManager.getPosition(a);
            LiveGiftListWidgetV1 liveGiftListWidgetV1 = LiveGiftListWidgetV1.this;
            liveGiftListWidgetV1.a(liveGiftListWidgetV1.g);
            return a;
        }
    }

    private final void b() {
        c cVar = new c();
        cVar.a(2).b(4);
        cVar.a(this.b);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new b(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGiftListWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftListWidgetV1$attachSnapHelper$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends RecyclerView.OnScrollListener {
        b() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            if (newState == 0) {
                return;
            }
            LiveGiftListWidgetV1 liveGiftListWidgetV1 = LiveGiftListWidgetV1.this;
            liveGiftListWidgetV1.a(liveGiftListWidgetV1.g);
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        int i2 = i / 8;
        if (i2 < 0 || i2 >= this.h) {
            return;
        }
        if (i2 != this.f) {
            b(i2 + 1);
        }
        this.f = i2;
        RtlViewPagerShower rtlViewPagerShower = this.d;
        if (rtlViewPagerShower != null) {
            rtlViewPagerShower.a(i2);
        }
    }

    private final void b(int i) {
        int i2 = (i - 1) * 8;
        int i3 = i2 + 7;
        HashMap hashMap = new HashMap(8);
        if (i2 <= i3) {
            int i4 = i2;
            while (true) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(s.c((List) ZeusTransformUtils.preCheckCast(this.a, List.class, "com.byted.broadcast.lite"), i4), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                if (bVar != null) {
                    if (!(ZeusTransformUtils.instanceOf(bVar, f.class) && ZeusTransformUtils.instanceOf(((f) ZeusTransformUtils.preCheckCast(bVar, f.class, "com.byted.broadcast.lite")).y(), com.bytedance.android.livesdk.gift.model.c.class))) {
                        bVar = null;
                    }
                    if (bVar != null) {
                        Object y = bVar.y();
                        if (y == null) {
                            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                        }
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d()), Integer.valueOf((i4 - i2) + 1));
                    }
                }
                if (i4 == i3) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (this.k == 5 && i2 <= i3) {
            while (i2 >= 0 && i2 < this.a.size()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = this.a.get(i2);
                l.b(bVar2, "mPanels[i]");
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar3, g.class) && ZeusTransformUtils.instanceOf(((g) ZeusTransformUtils.preCheckCast(bVar3, g.class, "com.byted.broadcast.lite")).y(), Prop.class)) {
                    Prop prop = (Prop) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(bVar3, g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite");
                    if (prop == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                    }
                    if (prop.propType == 4) {
                        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(prop.count, prop.description);
                        return;
                    }
                }
                if (i2 == i3) {
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    /* compiled from: LiveGiftListWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftListWidgetV1$GiftSSGridLayoutManager;", "Lcom/bytedance/android/livesdk/chatroom/ui/SSGridLayoutManager;", "context", "Landroid/content/Context;", "spanCount", "", "orientation", "reverseLayout", "", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftListWidgetV1;Landroid/content/Context;IIZ)V", "mIsScrollEnabled", "canScrollHorizontally", "canScrollVertically", "setScrollEnabled", "", "flag", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class a extends SSGridLayoutManager {
        final /* synthetic */ LiveGiftListWidgetV1 a;
        private boolean b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.LiveGiftListWidgetV1 r3, android.content.Context r4, int r5, int r6, boolean r7) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r4, r0)
                r2.a = r3
                r2.<init>(r4, r5, r6, r7)
                r3 = 1
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.LiveGiftListWidgetV1.a.<init>(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.LiveGiftListWidgetV1, android.content.Context, int, int, boolean):void");
        }

        public boolean canScrollHorizontally() {
            return super.canScrollHorizontally() && this.b;
        }

        public boolean canScrollVertically() {
            return super.canScrollVertically() && this.b;
        }
    }
}
