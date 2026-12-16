package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: LiveGiftDialogAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j extends RecyclerView.Adapter<b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> {
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> a;
    private final LayoutInflater b;
    private final r c;
    private int d;
    private Disposable e;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a((b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b((b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"));
    }

    public j(Context context, r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.d = -1;
        this.b = LayoutInflater.from(context2);
        this.c = rVar;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> onCreateViewHolder(ViewGroup viewGroup, int i) {
        b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a = a(i, viewGroup);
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

    private b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(int i, ViewGroup viewGroup) {
        GiftPluginType giftPluginType;
        IGiftPlugin iGiftPlugin;
        b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a;
        if (com.bytedance.android.livesdk.gift.util.a.b() != null && (giftPluginType = (GiftPluginType) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.business.h.a().get(Integer.valueOf(i)), GiftPluginType.class, "com.byted.broadcast.lite")) != null && (iGiftPlugin = (IGiftPlugin) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.b().e().get(giftPluginType), IGiftPlugin.class, "com.byted.broadcast.lite")) != null && (a = iGiftPlugin.a(this.b)) != null) {
            return a;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (i == 2) {
                return new f(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_prop_view_holder_new, "layout", "ttlive_base_prop_view_holder_new"), (ViewGroup) null, "com.byted.broadcast.lite"), this.c);
            }
            return new c(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_view_holder_new, "layout", "ttlive_base_gift_view_holder_new"), viewGroup, false, "com.byted.broadcast.lite"), this.c);
        }
        if (i == 2) {
            return new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.d(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_panel_prop, "layout", "ttlive_item_panel_prop"), (ViewGroup) null, "com.byted.broadcast.lite"));
        }
        return new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.c(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_panel_gift, "layout", "ttlive_item_panel_gift"), (ViewGroup) null, "com.byted.broadcast.lite"), this.c);
    }

    public void a(b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> bVar, int i) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        if (bVar2.a == 0) {
            bVar.itemView.setVisibility(4);
        }
        bVar.a((b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) bVar2);
        if (i > this.d) {
            this.d = i;
        }
    }

    public int getItemCount() {
        return this.a.size();
    }

    public void a(b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> bVar) {
        bVar.a(this.c);
        bVar.b();
        super.onViewAttachedToWindow(bVar);
    }

    public void b(b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> bVar) {
        bVar.a((b.a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>) null);
        bVar.a();
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        super.onViewDetachedFromWindow(bVar);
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

    public int b(long j) {
        if (af.a(this.a)) {
            return -1;
        }
        for (int i = 0; i < this.a.size(); i++) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.s() == j) {
                return i;
            }
        }
        return -1;
    }

    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a(int i) {
        if (i < 0 || af.a(this.a) || i >= this.a.size()) {
            return null;
        }
        return (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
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
        int size = (((collection2.size() - 1) / 8) + 1) * 8;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b[] bVarArr = new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            bVarArr[i2] = new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.e();
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            int b = b(i);
            i++;
            if (b < size) {
                bVarArr[b] = bVar;
            }
        }
        return Arrays.asList(bVarArr);
    }

    private int b(int i) {
        int i2 = i / 8;
        int i3 = i % 8;
        return (i3 < 4 ? i3 * 2 : ((i3 - 4) * 2) + 1) + (i2 * 8);
    }

    public void a(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list, boolean z) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> arrayList;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (z) {
            arrayList = a(list2);
        } else {
            arrayList = new ArrayList(list2);
        }
        if (arrayList.size() != this.a.size()) {
            this.a.clear();
            this.a.addAll(arrayList);
            notifyDataSetChanged();
        } else {
            DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.b(this.a, arrayList));
            this.a.clear();
            this.a.addAll(arrayList);
            calculateDiff.dispatchUpdatesTo(this);
        }
    }
}
