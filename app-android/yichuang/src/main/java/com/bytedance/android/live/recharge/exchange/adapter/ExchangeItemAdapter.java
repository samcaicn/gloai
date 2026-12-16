package com.bytedance.android.live.recharge.exchange.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.recharge.exchange.viewholder.AbsRechargeViewHolder;
import com.bytedance.android.live.recharge.exchange.viewholder.ExchangeItemViewHolder;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExchangeItemAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\u001c\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\u001c\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u0011R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/adapter/ExchangeItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/recharge/exchange/viewholder/ExchangeItemViewHolder;", "Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealHolderSelectedListener;", "mDealSelectedListener", "Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealSelectedListener;", "(Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealSelectedListener;)V", "mCurrentSelectedItem", "Lcom/bytedance/android/live/recharge/exchange/viewholder/AbsRechargeViewHolder;", "mData", "", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "mInitSelectId", "", "getItemCount", "", "onBindViewHolder", "", "viewHolder", "i", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "onSelected", "position", "setData", "data", "", "initSelectId", "unSelectAll", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangeItemAdapter extends RecyclerView.Adapter<ExchangeItemViewHolder> implements OnDealHolderSelectedListener {
    private final List<ChargeDeal> a;
    private long b;
    private AbsRechargeViewHolder c;
    private final OnDealSelectedListener d;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((ExchangeItemViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, ExchangeItemViewHolder.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public ExchangeItemAdapter(OnDealSelectedListener onDealSelectedListener) {
        OnDealSelectedListener onDealSelectedListener2 = (OnDealSelectedListener) ZeusTransformUtils.wrapperContextForParams(onDealSelectedListener, OnDealSelectedListener.class, "com.byted.broadcast.lite");
        l.d(onDealSelectedListener2, "mDealSelectedListener");
        this.d = onDealSelectedListener2;
        this.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public final void a(List<? extends ChargeDeal> list, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "data");
        this.b = j;
        this.a.clear();
        this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        notifyDataSetChanged();
    }

    public ExchangeItemViewHolder a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "viewGroup");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_item_cash_exchange, "layout", "ttlive_layout_item_cash_exchange"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(view…change, viewGroup, false)");
        return new ExchangeItemViewHolder(inflate);
    }

    public void a(ExchangeItemViewHolder exchangeItemViewHolder, int i) {
        l.d(exchangeItemViewHolder, "viewHolder");
        exchangeItemViewHolder.a((OnDealHolderSelectedListener) ZeusTransformUtils.preCheckCast(this, OnDealHolderSelectedListener.class, "com.byted.broadcast.lite"));
        exchangeItemViewHolder.a((ChargeDeal) ZeusTransformUtils.preCheckCast(this.a.get(i), ChargeDeal.class, "com.byted.broadcast.lite"), i, this.b);
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final void a() {
        AbsRechargeViewHolder absRechargeViewHolder = this.c;
        if (absRechargeViewHolder != null) {
            absRechargeViewHolder.c();
        }
        this.c = (AbsRechargeViewHolder) ZeusTransformUtils.preCheckCast((Object) null, AbsRechargeViewHolder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.recharge.exchange.adapter.OnDealHolderSelectedListener
    public void a(AbsRechargeViewHolder absRechargeViewHolder, int i) {
        l.d(absRechargeViewHolder, "viewHolder");
        if (l.a(this.c, absRechargeViewHolder)) {
            return;
        }
        AbsRechargeViewHolder absRechargeViewHolder2 = this.c;
        if (absRechargeViewHolder2 != null) {
            absRechargeViewHolder2.c();
        }
        this.c = absRechargeViewHolder;
        this.d.a((ChargeDeal) ZeusTransformUtils.preCheckCast(this.a.get(i), ChargeDeal.class, "com.byted.broadcast.lite"));
    }
}
