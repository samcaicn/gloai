package com.android.ttcjpaysdk.integrated.counter.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.IntegratedFactory;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.viewholder.BaseViewHolder;
import com.android.ttcjpaysdk.integrated.counter.viewholder.MethodViewHolder;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayMethodAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0015\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aJ\b\u0010\u001b\u001a\u00020\u0006H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "getContext", "()Landroid/content/Context;", "inflate", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "methodAdapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/MethodAdapterProxy;", "onMethodAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "getOnMethodAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "setOnMethodAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;)V", "dataChangedNotify", "", "list", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "getItemCount", "getItemId", "", "position", "getItemViewType", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "OnMethodAdapterListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayMethodAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final Context context;
    private final LayoutInflater inflate;
    private MethodAdapterProxy methodAdapter;
    private OnMethodAdapterListener onMethodAdapterListener;
    private final int type;

    /* compiled from: CJPayMethodAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "", "onClickCreditPayVoucherItem", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickIconTips", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "onCombinePayClick", "paymentMethodInfo", "onSelectBindCard", "onSelectPaymentMethodInfo", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnMethodAdapterListener {
        void onClickCreditPayVoucherItem(PaymentMethodInfo info);

        void onClickIconTips(IconTips info);

        void onCombinePayClick(PaymentMethodInfo paymentMethodInfo);

        void onSelectBindCard(PaymentMethodInfo info);

        void onSelectPaymentMethodInfo(PaymentMethodInfo info);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    public CJPayMethodAdapter(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.context = wrapperContext;
        this.type = i;
        this.inflate = LayoutInflater.from(wrapperContext);
        this.methodAdapter = IntegratedFactory.INSTANCE.getMethodAdapter(wrapperContext, i);
    }

    public final Context getContext() {
        return this.context;
    }

    public final OnMethodAdapterListener getOnMethodAdapterListener() {
        return this.onMethodAdapterListener;
    }

    public final void setOnMethodAdapterListener(OnMethodAdapterListener onMethodAdapterListener) {
        this.onMethodAdapterListener = (OnMethodAdapterListener) ZeusTransformUtils.wrapperContextForParams(onMethodAdapterListener, OnMethodAdapterListener.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        MethodAdapterProxy methodAdapterProxy = this.methodAdapter;
        if (methodAdapterProxy != null) {
            return methodAdapterProxy.getItemCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        MethodAdapterProxy methodAdapterProxy = this.methodAdapter;
        if (methodAdapterProxy != null) {
            return methodAdapterProxy.getItemViewType(position);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        MethodAdapterProxy methodAdapterProxy = this.methodAdapter;
        RecyclerView.ViewHolder onCreateViewHolder = methodAdapterProxy != null ? methodAdapterProxy.onCreateViewHolder(parent, viewType) : null;
        if (ZeusTransformUtils.instanceOf(onCreateViewHolder, BaseViewHolder.class)) {
            ((BaseViewHolder) ZeusTransformUtils.preCheckCast(onCreateViewHolder, BaseViewHolder.class, "com.byted.broadcast.lite")).setOnMethodAdapterListener(this.onMethodAdapterListener);
        }
        if (onCreateViewHolder != null) {
            return onCreateViewHolder;
        }
        View inflate = ZeusTransformUtils.inflate(this.inflate, ZeusTransformUtils.mapRes(R.layout.cj_pay_item_method_normal_layout, "layout", "cj_pay_item_method_normal_layout"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflate.inflate(R.layout…al_layout, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new MethodViewHolder(inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        MethodAdapterProxy methodAdapterProxy = this.methodAdapter;
        if (methodAdapterProxy != null) {
            methodAdapterProxy.onBindViewHolder(holder, position);
        }
    }

    public final void dataChangedNotify(ArrayList<PaymentMethodInfo> list) {
        l.d(list, "list");
        MethodAdapterProxy methodAdapterProxy = this.methodAdapter;
        if (methodAdapterProxy != null) {
            methodAdapterProxy.dataChangedNotify(list);
        }
        notifyDataSetChanged();
    }
}
