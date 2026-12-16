package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.text.TextUtils;
import android.view.View;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayConfirmFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"com/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$initDyPayListener$3", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "onClickBanner", "", "onClickBannerSubPayList", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickBannerWxBankCard", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmFragment$initDyPayListener$3 implements CJPayConfirmAdapter.OnConfirmBannerAdapterListener {
    final /* synthetic */ CJPayConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CJPayConfirmFragment$initDyPayListener$3(CJPayConfirmFragment cJPayConfirmFragment) {
        this.this$0 = cJPayConfirmFragment;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnConfirmBannerAdapterListener
    public void onClickBanner() {
        CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            actionListener.gotoCombinePayFragment();
        }
        this.this$0.walletCashierCombineClick();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnConfirmBannerAdapterListener
    public void onClickBannerSubPayList(PaymentMethodInfo info) {
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.selectDetailMethodInfo = info;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.isAddBankCard = false;
            }
            CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
            if (actionListener != null) {
                actionListener.gotoMethodFragment();
            }
            this.this$0.wallerCashierLookCouponClick();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnConfirmBannerAdapterListener
    public void onClickBannerWxBankCard(PaymentMethodInfo info) {
        CJPayConfirmAdapter cJPayConfirmAdapter;
        CJPayConfirmPresenter access$getPresenter;
        BaseConfirmWrapper baseConfirmWrapper;
        l.d(info, "info");
        this.this$0.isWxBankCardBanner = true;
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.isItemOnclickEnable = false;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.isAddBankCard = true;
            }
            ShareData shareData4 = this.this$0.getShareData();
            if (shareData4 != null) {
                shareData4.setBindCardVoucher(info.card_add_ext, info.front_bank_code, info.card_type_name);
            }
            cJPayConfirmAdapter = this.this$0.adapter;
            if (cJPayConfirmAdapter != null) {
                cJPayConfirmAdapter.showWxBankCardLoading();
            }
            final HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_NEWCARD);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pay_type", CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY);
            String str = "";
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_no", "");
            String promotionProcessInfo = CJPayPaymentMethodUtils.INSTANCE.getPromotionProcessInfo(ShareData.checkoutResponseBean);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionProcessInfo, CharSequence.class, "com.byted.broadcast.lite"))) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("promotion_process", promotionProcessInfo);
            }
            ShareData shareData5 = this.this$0.getShareData();
            PaymentMethodInfo paymentMethodInfo = shareData5 != null ? shareData5.selectPaymentMethodInfo : null;
            if (paymentMethodInfo != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                baseConfirmWrapper = this.this$0.wrapper;
                str = companion.getDiscountReportInfo(paymentMethodInfo, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo) : null).toString();
                l.b(str, "CJPayDiscountUtils.getDi…e(selectInfo)).toString()");
            }
            this.this$0.walletCashierWxCardClick();
            CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
            if ((actionListener == null || !actionListener.showOuterPayRiskInfoDialog(str, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$initDyPayListener$3$onClickBannerWxBankCard$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJPayConfirmPresenter access$getPresenter2 = CJPayConfirmFragment.access$getPresenter(CJPayConfirmFragment$initDyPayListener$3.this.this$0);
                    if (access$getPresenter2 != null) {
                        access$getPresenter2.tradeConfirm(hashMap);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"))) && (access$getPresenter = CJPayConfirmFragment.access$getPresenter(this.this$0)) != null) {
                access$getPresenter.tradeConfirm(hashMap);
            }
        }
    }
}
