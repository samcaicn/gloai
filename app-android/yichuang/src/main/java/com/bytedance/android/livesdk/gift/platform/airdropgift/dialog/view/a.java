package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: AirDropGiftAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> {
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> a;
    private final LayoutInflater b;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i c;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, g.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a((g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, g.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b((g) ZeusTransformUtils.preCheckCast(viewHolder, g.class, "com.byted.broadcast.lite"));
    }

    public a(Context context, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.b = LayoutInflater.from(context2);
        this.c = iVar;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> onCreateViewHolder(ViewGroup viewGroup, int i) {
        g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a = a(i, viewGroup);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return a;
        }
        boolean j = this.c.j();
        Point point = new Point();
        if (ZeusTransformUtils.instanceOf(context.getSystemService("window"), WindowManager.class)) {
            ((WindowManager) ZeusTransformUtils.preCheckCast(context.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite")).getDefaultDisplay().getSize(point);
        }
        a.itemView.setLayoutParams(new ViewGroup.LayoutParams((j ? point.x : (int) UIUtils.dip2Px(context, 398.0f)) / 4, (int) UIUtils.dip2Px(context, ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP, 110), Integer.class, "com.byted.broadcast.lite")).intValue())));
        return a;
    }

    private g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(int i, ViewGroup viewGroup) {
        if (i == 2) {
            return new c(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_airdrop_prop_view_holder_new, "layout", "ttlive_base_airdrop_prop_view_holder_new"), (ViewGroup) null, "com.byted.broadcast.lite"), this.c);
        }
        return new b(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_airdrop_gift_view_holder_new, "layout", "ttlive_base_airdrop_gift_view_holder_new"), viewGroup, false, "com.byted.broadcast.lite"), this.c);
    }

    public void a(g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> gVar, int i) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            return;
        }
        if (bVar.a == 0) {
            gVar.itemView.setVisibility(4);
        }
        gVar.a((g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) bVar);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public void a(g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> gVar) {
        gVar.a(this.c);
        gVar.l();
        super.onViewAttachedToWindow(gVar);
    }

    public void b(g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> gVar) {
        gVar.a((g.a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) null);
        gVar.k();
        super.onViewDetachedFromWindow(gVar);
    }

    public void a() {
        this.a.clear();
    }

    public void b() {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> it = this.a.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a(b.a.IDLE);
            }
        }
    }

    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a(long j) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> it = this.a.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.s() == j) {
                return bVar;
            }
        }
        return null;
    }

    public int a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        for (int i = 0; i < this.a.size(); i++) {
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).equals(bVar)) {
                return i;
            }
        }
        return -1;
    }

    public int getItemViewType(int i) {
        if (i < 0 || i >= this.a.size()) {
            return super.getItemViewType(i);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        return bVar != null ? bVar.a : super.getItemViewType(i);
    }

    private List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> a(Collection<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        int size = (((collection2.size() - 1) / 3) + 1) * 3;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b[] bVarArr = new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            bVarArr[i2] = new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.e();
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            int i3 = i + 1;
            if (i < size) {
                bVarArr[i] = bVar;
            }
            i = i3;
        }
        return Arrays.asList(bVarArr);
    }

    public void a(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list, boolean z) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> arrayList;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (z) {
            arrayList = a(list2);
        } else {
            arrayList = new ArrayList(list2);
        }
        DiffUtil.calculateDiff(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.b(this.a, arrayList)).dispatchUpdatesTo(this);
        this.a.clear();
        this.a.addAll(arrayList);
    }
}
