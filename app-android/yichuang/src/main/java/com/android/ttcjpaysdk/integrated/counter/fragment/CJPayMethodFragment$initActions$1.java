package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.text.TextUtils;
import android.view.View;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayMethodFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment$initActions$1", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter$OnMethodAdapterListener;", "onClickCreditPayVoucherItem", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickIconTips", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "onCombinePayClick", "paymentMethodInfo", "onSelectBindCard", "onSelectPaymentMethodInfo", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayMethodFragment$initActions$1 implements CJPayMethodAdapter.OnMethodAdapterListener {
    final /* synthetic */ CJPayMethodFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CJPayMethodFragment$initActions$1(CJPayMethodFragment cJPayMethodFragment) {
        this.this$0 = cJPayMethodFragment;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter.OnMethodAdapterListener
    public void onSelectPaymentMethodInfo(PaymentMethodInfo info) {
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isMethodItemOnclickEnable) {
            this.this$0.refreshSelect(info);
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.selectDetailMethodInfo = info;
            }
            this.this$0.clearCreditPayVoucherChoose(info);
            CJPayMethodFragment.ActionListener actionListener = this.this$0.getActionListener();
            if (actionListener != null) {
                actionListener.gotoConfirm();
            }
            this.this$0.logCardClicked(info);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter.OnMethodAdapterListener
    public void onSelectBindCard(PaymentMethodInfo info) {
        BaseMethodWrapper baseMethodWrapper;
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isMethodItemOnclickEnable) {
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.isMethodItemOnclickEnable = false;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.setBindCardVoucher(info.card_add_ext, info.front_bank_code, info.card_type_name);
            }
            ShareData shareData4 = this.this$0.getShareData();
            if (shareData4 != null) {
                shareData4.unionPayMethodInfo = l.a(info.card_type_name, "UPYSFBANK") ? info : null;
            }
            this.this$0.showLoading(info);
            final HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_NEWCARD);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pay_type", CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_no", "");
            String promotionProcessInfo = CJPayPaymentMethodUtils.INSTANCE.getPromotionProcessInfo(ShareData.checkoutResponseBean);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionProcessInfo, CharSequence.class, "com.byted.broadcast.lite"))) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("promotion_process", promotionProcessInfo);
            }
            CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
            baseMethodWrapper = this.this$0.wrapper;
            String jSONArray = companion.getDiscountReportInfo(info, baseMethodWrapper != null ? baseMethodWrapper.getFrontBankCode(info) : null).toString();
            l.b(jSONArray, "CJPayDiscountUtils.getDi…ankCode(info)).toString()");
            CJPayMethodFragment.ActionListener actionListener = this.this$0.getActionListener();
            if (actionListener != null && actionListener.showOuterPayRiskInfoDialog(jSONArray, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$initActions$1$onSelectBindCard$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJPayConfirmPresenter access$getPresenter = CJPayMethodFragment.access$getPresenter(CJPayMethodFragment$initActions$1.this.this$0);
                    if (access$getPresenter != null) {
                        access$getPresenter.tradeConfirm(hashMap);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"))) {
                this.this$0.logCardClicked(info);
                this.this$0.walletCashierAddNewCardClick("收银台二级页底部", info);
                return;
            }
            CJPayConfirmPresenter access$getPresenter = CJPayMethodFragment.access$getPresenter(this.this$0);
            if (access$getPresenter != null) {
                access$getPresenter.tradeConfirm(hashMap);
            }
            this.this$0.logCardClicked(info);
            this.this$0.walletCashierAddNewCardClick("收银台二级页底部", info);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter.OnMethodAdapterListener
    public void onCombinePayClick(PaymentMethodInfo paymentMethodInfo) {
        l.d(paymentMethodInfo, "paymentMethodInfo");
        this.this$0.logCardClicked(paymentMethodInfo);
        CJPayMethodFragment.ActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            String str = paymentMethodInfo.paymentType;
            l.b(str, "paymentMethodInfo.paymentType");
            actionListener.gotoCombinePayFragment(str);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter.OnMethodAdapterListener
    public void onClickIconTips(IconTips info) {
        CJPayMethodFragment.ActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            actionListener.onClickIconTips(info);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter.OnMethodAdapterListener
    public void onClickCreditPayVoucherItem(PaymentMethodInfo info) {
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isMethodItemOnclickEnable) {
            this.this$0.refreshSelect(info);
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.selectDetailMethodInfo = info;
            }
            CJPayMethodFragment.ActionListener actionListener = this.this$0.getActionListener();
            if (actionListener != null) {
                actionListener.gotoConfirm();
            }
        }
    }
}
