package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: LiveGiftDialogRvAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 62\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00020\u0001:\u00016B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u0019J\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0014\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020 J\u0014\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\"\u001a\u00020\u0007J\u0012\u0010#\u001a\u00020\u00072\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u0003J\"\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u0007H\u0016J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u000e\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020 J\b\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00172\u0010\u00100\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0019J\"\u00101\u001a\u00020\u00172\u0010\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\"\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\u0006\u00104\u001a\u00020(2\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0006\u00105\u001a\u00020\u0017R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogRvAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/BaseLiveGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "context", "Landroid/content/Context;", "mPanelType", "", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Landroid/content/Context;ILcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "mInflater", "Landroid/view/LayoutInflater;", "mPanels", "", "getMPanels", "()Ljava/util/List;", "mViewModel", "<set-?>", "maxPosition", "getMaxPosition", "()I", "addAll", "", "list", "", "clear", "clearSelected", "convertPosition", "position", "findPanelById", "id", "", "findPanelByPosition", "pos", "findPosition", "panel", "getGiftViewHolder", "viewType", "parent", "Landroid/view/ViewGroup;", "getItemCount", "getItemViewType", "getPanelPosition", "targetPanelId", "isPanelListNotEmpty", "", "notifyDataSetChangedByDiff", "newPanels", "onBindViewHolder", "liveGiftViewHolder", "onCreateViewHolder", "viewGroup", "resetToNormalSelected", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftDialogRvAdapter extends RecyclerView.Adapter<b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> {
    public static final a a = new a(null);
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> b;
    private final LayoutInflater c;
    private final r d;
    private int e;
    private final Context f;
    private final int g;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public LiveGiftDialogRvAdapter(Context context, int i, r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(rVar, "viewModel");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = wrapperContext;
        this.g = i;
        this.b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        LayoutInflater from = LayoutInflater.from(wrapperContext);
        kotlin.jvm.internal.l.b(from, "LayoutInflater.from(context)");
        this.c = from;
        this.d = rVar;
        this.e = -1;
    }

    public final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a() {
        return this.b;
    }

    public b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(ViewGroup viewGroup, int i) {
        int dip2Px;
        kotlin.jvm.internal.l.d(viewGroup, "viewGroup");
        b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a2 = a(i, viewGroup);
        View view = a2.itemView;
        kotlin.jvm.internal.l.b(view, "holder.itemView");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            boolean j = this.d.j();
            Point point = new Point();
            if (ZeusTransformUtils.instanceOf(context.getSystemService("window"), WindowManager.class)) {
                Object systemService = context.getSystemService("window");
                if (systemService == null) {
                    throw new u("null cannot be cast to non-null type android.view.WindowManager");
                }
                ((WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite")).getDefaultDisplay().getSize(point);
            }
            if (j) {
                dip2Px = point.x / 4;
            } else {
                dip2Px = ((int) UIUtils.dip2Px(context, 398)) / 4;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(dip2Px, (int) UIUtils.dip2Px(context, ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP, 110), Number.class, "com.byted.broadcast.lite")).intValue()));
            View view2 = a2.itemView;
            kotlin.jvm.internal.l.b(view2, "holder.itemView");
            view2.setLayoutParams(layoutParams);
        }
        return a2;
    }

    private final b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(int i, ViewGroup viewGroup) {
        GiftPluginType giftPluginType;
        b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a2;
        Map<GiftPluginType, IGiftPlugin> e;
        if (com.bytedance.android.livesdk.gift.util.a.b() != null && (giftPluginType = (GiftPluginType) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.business.h.a().get(Integer.valueOf(i)), GiftPluginType.class, "com.byted.broadcast.lite")) != null) {
            IGiftInternalService b = com.bytedance.android.livesdk.gift.util.a.b();
            IGiftPlugin iGiftPlugin = (b == null || (e = b.e()) == null) ? null : (IGiftPlugin) ZeusTransformUtils.preCheckCast(e.get(giftPluginType), IGiftPlugin.class, "com.byted.broadcast.lite");
            if (iGiftPlugin != null && (a2 = iGiftPlugin.a(this.c)) != null) {
                return a2;
            }
        }
        if (i == 2) {
            View inflate = ZeusTransformUtils.inflate(this.c, ZeusTransformUtils.mapRes(R.layout.ttlive_base_prop_view_holder_new_vertical, "layout", "ttlive_base_prop_view_holder_new_vertical"), (ViewGroup) null, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(inflate, "mInflater.inflate(\n     …ull\n                    )");
            return (b) ZeusTransformUtils.preCheckCast(new VerticalPropViewHolderOptimize(inflate, this.d), b.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(this.c, ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_view_holder_new_vertical, "layout", "ttlive_base_gift_view_holder_new_vertical"), (ViewGroup) null, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate2, "mInflater.inflate(\n     …ull\n                    )");
        return (b) ZeusTransformUtils.preCheckCast(new VerticalGiftViewHolderOptimize(inflate2, this.d), b.class, "com.byted.broadcast.lite");
    }

    public void a(b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> bVar, int i) {
        kotlin.jvm.internal.l.d(bVar, "liveGiftViewHolder");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            if (bVar2.a == 0) {
                View view = bVar.itemView;
                kotlin.jvm.internal.l.b(view, "liveGiftViewHolder.itemView");
                view.setVisibility(4);
                if (this.g == 5 && b() && ZeusTransformUtils.instanceOf(bVar, BackpackCheckRecordLiveGiftViewHolder.class)) {
                    View view2 = bVar.itemView;
                    kotlin.jvm.internal.l.b(view2, "liveGiftViewHolder.itemView");
                    view2.setVisibility(0);
                }
            }
            bVar.a(bVar2, i);
            if (i > this.e) {
                this.e = i;
            }
        }
    }

    private final boolean b() {
        if (this.g == 5) {
            return false;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(0), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        return bVar == null || bVar.a != 0;
    }

    public int getItemCount() {
        return this.b.size();
    }

    public final void a(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        this.b.clear();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d = com.bytedance.android.livesdk.gift.util.f.d();
            if (d != null && d.s() == bVar.s()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2 = com.bytedance.android.livesdk.gift.util.f.d();
                bVar.a(d2 != null ? d2.C() : null);
            } else {
                bVar.a(b.a.IDLE);
            }
            this.b.add(bVar);
        }
        notifyDataSetChanged();
    }

    public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a(long j) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> it = this.b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.s() == j) {
                return bVar;
            }
        }
        return null;
    }

    public final int a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        kotlin.jvm.internal.l.d(bVar, "panel");
        return this.b.indexOf(bVar);
    }

    public int getItemViewType(int position) {
        if (position < 0 || position >= this.b.size()) {
            return super.getItemViewType(position);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(position), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        return bVar != null ? bVar.a : super.getItemViewType(position);
    }

    /* compiled from: LiveGiftDialogRvAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftDialogRvAdapter$Companion;", "", "()V", "ITEM_GIFT_HEIGHT_DIP_VALUE", "", "LANDSCAPE_WIDTH", "PAGE_COUNT", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
