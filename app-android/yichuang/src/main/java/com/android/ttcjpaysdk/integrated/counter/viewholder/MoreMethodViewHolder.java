package com.android.ttcjpaysdk.integrated.counter.viewholder;

import android.view.View;
import android.widget.ImageView;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MoreMethodViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J,\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/viewholder/MoreMethodViewHolder;", "Lcom/android/ttcjpaysdk/integrated/counter/viewholder/MethodViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bindData", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "getClickListener", "Landroid/view/View$OnClickListener;", "paymentMethodInfo", "loadImage", "loadLocalImage", "type", "", "view", "Landroid/widget/ImageView;", "maskView", "isEnable", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MoreMethodViewHolder extends MethodViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreMethodViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.viewholder.MethodViewHolder, com.android.ttcjpaysdk.integrated.counter.viewholder.BaseViewHolder
    public void bindData(PaymentMethodInfo info) {
        l.d(info, "info");
        super.bindData(info);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.viewholder.MethodViewHolder
    public void loadImage(PaymentMethodInfo info) {
        l.d(info, "info");
        loadLocalImage(0, getIconView(), getIconMaskView(), getIsEnable(info));
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.viewholder.MethodViewHolder
    public View.OnClickListener getClickListener(final PaymentMethodInfo paymentMethodInfo) {
        l.d(paymentMethodInfo, "paymentMethodInfo");
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.viewholder.MoreMethodViewHolder$getClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayMethodAdapter.OnMethodAdapterListener onMethodAdapterListener = MoreMethodViewHolder.this.getOnMethodAdapterListener();
                if (onMethodAdapterListener != null) {
                    onMethodAdapterListener.onSelectBindCard(paymentMethodInfo);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final void loadLocalImage(int type, ImageView view, ImageView maskView, boolean isEnable) {
        if (view == null || maskView == null) {
            return;
        }
        if (type == 0) {
            view.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_add_new_style, "drawable", "cj_pay_icon_add_new_style"));
        } else {
            view.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_add_new_style, "drawable", "cj_pay_icon_add_new_style"));
        }
        if (isEnable) {
            maskView.setVisibility(8);
        } else {
            maskView.setVisibility(0);
        }
    }
}
