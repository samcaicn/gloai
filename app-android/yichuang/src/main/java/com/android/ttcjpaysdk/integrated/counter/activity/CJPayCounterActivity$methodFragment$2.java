package com.android.ttcjpaysdk.integrated.counter.activity;

import android.view.View;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.service.ICJPayCombineService;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayCounterActivity$methodFragment$2 extends m implements Function0<CJPayMethodFragment> {
    final /* synthetic */ CJPayCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayCounterActivity$methodFragment$2(CJPayCounterActivity cJPayCounterActivity) {
        super(0);
        this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final CJPayMethodFragment m25invoke() {
        final CJPayMethodFragment cJPayMethodFragment = new CJPayMethodFragment();
        cJPayMethodFragment.setShareData(CJPayCounterActivity.access$getShareData$p(this.this$0));
        cJPayMethodFragment.setActionListener((CJPayMethodFragment.ActionListener) ZeusTransformUtils.preCheckCast(new CJPayMethodFragment.ActionListener() { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$methodFragment$2$$special$$inlined$apply$lambda$1
            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void gotoConfirm() {
                CJPayConfirmFragment confirmFragment;
                CJPayConfirmFragment confirmFragment2;
                ShareData shareData = CJPayMethodFragment.this.getShareData();
                if (shareData != null) {
                    shareData.isShowInsufficient = false;
                }
                this.this$0.setShowIncomePayFailTips(false);
                this.this$0.setCreditPayActivateFailDesc("");
                confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                confirmFragment.hideLayer();
                confirmFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                confirmFragment2.updateDataAndView();
                this.this$0.toConfirm();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void gotoBindCard() {
                CJPayCounterActivity.toFrontBindCard$default(this.this$0, false, 1, null);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void gotoCombinePayFragment(String paymentType) {
                l.d(paymentType, "paymentType");
                if (l.a("balance", paymentType)) {
                    this.this$0.toCombinePay(ICJPayCombineService.CombinePaySource.FromMethodFragment, ICJPayCombineService.CombinePayErrorType.Init, ICJPayCombineService.CombineType.BalanceAndBankCard);
                } else if (l.a("income", paymentType)) {
                    this.this$0.toCombinePay(ICJPayCombineService.CombinePaySource.FromMethodFragment, ICJPayCombineService.CombinePayErrorType.Init, ICJPayCombineService.CombineType.IncomeAndBankCard);
                }
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void setCheckoutResponseBean(JSONObject jSONObject) {
                ICJPayCounterService iCJPayCounterService;
                CJPayHostInfo createBDHostInfo = CJPayCommonParamsBuildUtils.INSTANCE.createBDHostInfo();
                iCJPayCounterService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
                if (iCJPayCounterService != null) {
                    iCJPayCounterService.setCheckoutResponseBean(jSONObject, CJPayHostInfo.INSTANCE.toJson(createBDHostInfo));
                }
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void closeAll() {
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public boolean showOuterPayRiskInfoDialog(String str, View.OnClickListener onClickListener) {
                View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
                l.d(str, "activityInfo");
                l.d(onClickListener2, "clickListener");
                return this.this$0.showOuterPayRiskInfoDialog(str, onClickListener2);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public boolean isIncomePayFail() {
                boolean z;
                z = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isIncomePayFailStatus;
                return z;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public String getIncomeNotAvailableMsg() {
                String str;
                str = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayNotAvailableTips;
                return str;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public boolean isBalanceLimit() {
                boolean z;
                z = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isBalanceLimitStatus;
                return z;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public boolean isShowIncomePayFailTips() {
                return this.this$0.getIsShowIncomePayFailTips();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public String getIncomePayFailTipsMsg() {
                return this.this$0.getIncomePayFailTipsInMethod();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public IconTips getIncomePayFailDilogData() {
                IconTips iconTips;
                iconTips = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                return iconTips;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public void onClickIconTips(IconTips iconTips) {
                this.this$0.showTipsDailog(iconTips);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.ActionListener
            public String getCreditPayFailDesc() {
                return this.this$0.getCreditPayActivateFailDesc();
            }
        }, CJPayMethodFragment.ActionListener.class, "com.byted.broadcast.lite"));
        return cJPayMethodFragment;
    }
}
