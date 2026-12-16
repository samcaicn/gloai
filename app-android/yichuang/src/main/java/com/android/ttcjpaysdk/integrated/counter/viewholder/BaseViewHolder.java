package com.android.ttcjpaysdk.integrated.counter.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "onConfirmAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;", "getOnConfirmAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;", "setOnConfirmAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;)V", "onConfirmBannerAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "getOnConfirmBannerAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "setOnConfirmBannerAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;)V", "onDyPayConfirmAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "getOnDyPayConfirmAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "setOnDyPayConfirmAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;)V", "onMethodAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "getOnMethodAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "setOnMethodAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;)V", "bindData", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {
    private CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener;
    private CJPayConfirmAdapter.OnConfirmBannerAdapterListener onConfirmBannerAdapterListener;
    private CJPayConfirmAdapter.OnDyPayConfirmAdapterListener onDyPayConfirmAdapterListener;
    private CJPayMethodAdapter.OnMethodAdapterListener onMethodAdapterListener;

    public void bindData(PaymentMethodInfo info) {
        l.d(info, "info");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
    }

    public final CJPayConfirmAdapter.OnConfirmAdapterListener getOnConfirmAdapterListener() {
        return this.onConfirmAdapterListener;
    }

    public final void setOnConfirmAdapterListener(CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener) {
        this.onConfirmAdapterListener = (CJPayConfirmAdapter.OnConfirmAdapterListener) ZeusTransformUtils.wrapperContextForParams(onConfirmAdapterListener, CJPayConfirmAdapter.OnConfirmAdapterListener.class, "com.byted.broadcast.lite");
    }

    public final CJPayConfirmAdapter.OnDyPayConfirmAdapterListener getOnDyPayConfirmAdapterListener() {
        return this.onDyPayConfirmAdapterListener;
    }

    public final void setOnDyPayConfirmAdapterListener(CJPayConfirmAdapter.OnDyPayConfirmAdapterListener onDyPayConfirmAdapterListener) {
        this.onDyPayConfirmAdapterListener = (CJPayConfirmAdapter.OnDyPayConfirmAdapterListener) ZeusTransformUtils.wrapperContextForParams(onDyPayConfirmAdapterListener, CJPayConfirmAdapter.OnDyPayConfirmAdapterListener.class, "com.byted.broadcast.lite");
    }

    public final CJPayMethodAdapter.OnMethodAdapterListener getOnMethodAdapterListener() {
        return this.onMethodAdapterListener;
    }

    public final void setOnMethodAdapterListener(CJPayMethodAdapter.OnMethodAdapterListener onMethodAdapterListener) {
        this.onMethodAdapterListener = (CJPayMethodAdapter.OnMethodAdapterListener) ZeusTransformUtils.wrapperContextForParams(onMethodAdapterListener, CJPayMethodAdapter.OnMethodAdapterListener.class, "com.byted.broadcast.lite");
    }

    public final CJPayConfirmAdapter.OnConfirmBannerAdapterListener getOnConfirmBannerAdapterListener() {
        return this.onConfirmBannerAdapterListener;
    }

    public final void setOnConfirmBannerAdapterListener(CJPayConfirmAdapter.OnConfirmBannerAdapterListener onConfirmBannerAdapterListener) {
        this.onConfirmBannerAdapterListener = (CJPayConfirmAdapter.OnConfirmBannerAdapterListener) ZeusTransformUtils.wrapperContextForParams(onConfirmBannerAdapterListener, CJPayConfirmAdapter.OnConfirmBannerAdapterListener.class, "com.byted.broadcast.lite");
    }
}
