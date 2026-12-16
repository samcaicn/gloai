package com.bytedance.android.live.recharge.exchange.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.recharge.exchange.adapter.OnDealHolderSelectedListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsRechargeViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0018H&J\b\u0010\u001e\u001a\u00020\u0018H&J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/viewholder/AbsRechargeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mDeal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "getMDeal", "()Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "setMDeal", "(Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;)V", "mOnDealSelectedListener", "Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealHolderSelectedListener;", "getMOnDealSelectedListener", "()Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealHolderSelectedListener;", "setMOnDealSelectedListener", "(Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealHolderSelectedListener;)V", "mPosition", "", "getMPosition", "()I", "setMPosition", "(I)V", "bind", "", "chargeDeal", "position", "initSelectId", "", "onViewSelected", "onViewUnSelected", "setDealSelectedListener", "listener", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsRechargeViewHolder extends RecyclerView.ViewHolder {
    private ChargeDeal a;
    private int b;
    private OnDealHolderSelectedListener c;

    public abstract void c();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRechargeViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
    }

    /* renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final OnDealHolderSelectedListener getC() {
        return this.c;
    }

    public void a(ChargeDeal chargeDeal, int i, long j) {
        l.d(chargeDeal, "chargeDeal");
        this.a = chargeDeal;
        this.b = i;
    }

    public void a(OnDealHolderSelectedListener onDealHolderSelectedListener) {
        this.c = (OnDealHolderSelectedListener) ZeusTransformUtils.wrapperContextForParams(onDealHolderSelectedListener, OnDealHolderSelectedListener.class, "com.byted.broadcast.lite");
    }
}
