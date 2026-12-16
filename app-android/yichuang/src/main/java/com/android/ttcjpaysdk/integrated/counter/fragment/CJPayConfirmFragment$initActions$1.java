package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.text.TextUtils;
import android.view.View;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKConstant;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKManager;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$initActions$1", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnConfirmWrapperListener;", "isLocalEnableFingerprint", "", "onPayConfirmClick", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "setUseIncomePayMethod", "startVerifyForPwd", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmFragment$initActions$1 implements BaseConfirmWrapper.OnConfirmWrapperListener {
    final /* synthetic */ CJPayConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CJPayConfirmFragment$initActions$1(CJPayConfirmFragment cJPayConfirmFragment) {
        this.this$0 = cJPayConfirmFragment;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.OnConfirmWrapperListener
    public void setUseIncomePayMethod() {
        PaymentMethodInfo paymentMethodInfo;
        ShareData shareData = this.this$0.getShareData();
        if (shareData != null) {
            shareData.selectPaymentMethodInfo = new PaymentMethodInfo();
        }
        ShareData shareData2 = this.this$0.getShareData();
        if (shareData2 == null || (paymentMethodInfo = shareData2.selectPaymentMethodInfo) == null) {
            return;
        }
        paymentMethodInfo.paymentType = "income";
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.OnConfirmWrapperListener
    public void onPayConfirmClick() {
        String businessScene;
        String businessPayType;
        String str;
        CJPayConfirmPresenter access$getPresenter;
        BaseConfirmWrapper baseConfirmWrapper;
        PaymentMethodInfo paymentMethodInfo;
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_PAY_REQUEST_EVENT);
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.isAddBankCard = false;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.isItemOnclickEnable = false;
            }
            this.this$0.showLoading(1);
            final HashMap<String, String> hashMap = new HashMap<>();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            businessScene = this.this$0.getBusinessScene();
            map.put("scene", businessScene);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            businessPayType = this.this$0.getBusinessPayType();
            map2.put("pay_type", businessPayType);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ShareData shareData4 = this.this$0.getShareData();
            String str2 = "";
            if (shareData4 == null || (paymentMethodInfo = shareData4.selectPaymentMethodInfo) == null || (str = paymentMethodInfo.bank_card_id) == null) {
                str = "";
            }
            map3.put("card_no", str);
            String promotionProcessInfo = CJPayPaymentMethodUtils.INSTANCE.getPromotionProcessInfo(ShareData.checkoutResponseBean);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionProcessInfo, CharSequence.class, "com.byted.broadcast.lite"))) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("promotion_process", promotionProcessInfo);
            }
            ShareData shareData5 = this.this$0.getShareData();
            PaymentMethodInfo paymentMethodInfo2 = shareData5 != null ? shareData5.selectPaymentMethodInfo : null;
            if (paymentMethodInfo2 != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                baseConfirmWrapper = this.this$0.wrapper;
                str2 = companion.getDiscountReportInfo(paymentMethodInfo2, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo2) : null).toString();
                l.b(str2, "CJPayDiscountUtils.getDi…e(selectInfo)).toString()");
            }
            CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
            if ((actionListener == null || !actionListener.showOuterPayRiskInfoDialog(str2, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$initActions$1$onPayConfirmClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJPayConfirmPresenter access$getPresenter2 = CJPayConfirmFragment.access$getPresenter(CJPayConfirmFragment$initActions$1.this.this$0);
                    if (access$getPresenter2 != null) {
                        access$getPresenter2.tradeConfirm(hashMap);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"))) && (access$getPresenter = CJPayConfirmFragment.access$getPresenter(this.this$0)) != null) {
                access$getPresenter.tradeConfirm(hashMap);
            }
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.OnConfirmWrapperListener
    public void onPayConfirmClick(PaymentMethodInfo info) {
        BaseConfirmWrapper baseConfirmWrapper;
        String businessScene;
        String businessPayType;
        String str;
        PaymentMethodInfo paymentMethodInfo;
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData != null) {
            shareData.selectPaymentMethodInfo = info;
        }
        ShareData shareData2 = this.this$0.getShareData();
        if (shareData2 != null) {
            shareData2.selectDetailMethodInfo = info;
        }
        ShareData shareData3 = this.this$0.getShareData();
        if (shareData3 != null) {
            shareData3.isAddBankCard = false;
        }
        baseConfirmWrapper = this.this$0.wrapper;
        if (baseConfirmWrapper != null) {
            ShareData shareData4 = this.this$0.getShareData();
            baseConfirmWrapper.setPaymentMethodInfo(shareData4 != null ? shareData4.selectPaymentMethodInfo : null);
        }
        this.this$0.showLoading(3);
        ShareData.setCJPayPaymentMethodInfo(info);
        HashMap<String, String> hashMap = new HashMap<>();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        businessScene = this.this$0.getBusinessScene();
        map.put("scene", businessScene);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        businessPayType = this.this$0.getBusinessPayType();
        map2.put("pay_type", businessPayType);
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        ShareData shareData5 = this.this$0.getShareData();
        if (shareData5 == null || (paymentMethodInfo = shareData5.selectPaymentMethodInfo) == null || (str = paymentMethodInfo.bank_card_id) == null) {
            str = "";
        }
        map3.put("card_no", str);
        String promotionProcessInfo = CJPayPaymentMethodUtils.INSTANCE.getPromotionProcessInfo(ShareData.checkoutResponseBean);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionProcessInfo, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("promotion_process", promotionProcessInfo);
        }
        CJPayConfirmPresenter access$getPresenter = CJPayConfirmFragment.access$getPresenter(this.this$0);
        if (access$getPresenter != null) {
            access$getPresenter.tradeConfirm(hashMap);
        }
        this.this$0.walletCashierChooseMethodClick();
        CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_PAY_REQUEST_EVENT);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.OnConfirmWrapperListener
    public void startVerifyForPwd() {
        CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            actionListener.startVerifyForPwd();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.OnConfirmWrapperListener
    public boolean isLocalEnableFingerprint() {
        CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
        return l.a(actionListener != null ? actionListener.isLocalEnableFingerprint() : null, true);
    }
}
