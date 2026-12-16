package com.android.ttcjpaysdk.integrated.counter.activity;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.service.ICJPayCombineService;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyService;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayCounterActivity$confirmFragment$2 extends m implements Function0<CJPayConfirmFragment> {
    final /* synthetic */ CJPayCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayCounterActivity$confirmFragment$2(CJPayCounterActivity cJPayCounterActivity) {
        super(0);
        this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final CJPayConfirmFragment m23invoke() {
        final CJPayConfirmFragment cJPayConfirmFragment = new CJPayConfirmFragment();
        cJPayConfirmFragment.setShareData(CJPayCounterActivity.access$getShareData$p(this.this$0));
        cJPayConfirmFragment.setActionListener((CJPayConfirmFragment.ActionListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment.ActionListener() { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$confirmFragment$2$$special$$inlined$apply$lambda$1
            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void startVerifyForPwd() {
                this.this$0.startVerifyForPwd();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void gotoMethodFragment() {
                this.this$0.toMethod();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void gotoCombinePayFragment() {
                this.this$0.toCombinePay(ICJPayCombineService.CombinePaySource.FromConfirmFragment, ICJPayCombineService.CombinePayErrorType.Init, ICJPayCombineService.CombineType.BalanceAndBankCard);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void gotoCompleteFragment() {
                PaymentMethodInfo paymentMethodInfo;
                ShareData shareData = CJPayConfirmFragment.this.getShareData();
                String str = (shareData == null || (paymentMethodInfo = shareData.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo.paymentType;
                if (str == null) {
                    return;
                }
                int hashCode = str.hashCode();
                if (hashCode != -1414960566) {
                    if (hashCode != -1184259671) {
                        if (hashCode != 3809 || !str.equals("wx")) {
                            return;
                        }
                    } else if (!str.equals("income")) {
                        return;
                    }
                } else if (!str.equals("alipay")) {
                    return;
                }
                this.this$0.toComplete();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void gotoBindCard() {
                CJPayCounterActivity.toFrontBindCard$default(this.this$0, false, 1, null);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void gotoQrCodeFragment() {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toQrCode();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void startVerifyForCardSign() {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyForCardSign();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void startVerifyFingerprint() {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyFingerprint();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public Boolean isLocalEnableFingerprint() {
                ICJPayVerifyService iCJPayVerifyService;
                iCJPayVerifyService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).verifyService;
                if (iCJPayVerifyService != null) {
                    return Boolean.valueOf(iCJPayVerifyService.isLocalEnableFingerprint((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), CJPayPaymentMethodUtils.INSTANCE.getUserInfo(ShareData.checkoutResponseBean).uid, true));
                }
                return null;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void setCheckoutResponseBean(JSONObject jSONObject) {
                ICJPayCounterService iCJPayCounterService;
                CJPayHostInfo createBDHostInfo = CJPayCommonParamsBuildUtils.INSTANCE.createBDHostInfo();
                iCJPayCounterService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
                if (iCJPayCounterService != null) {
                    iCJPayCounterService.setCheckoutResponseBean(jSONObject, CJPayHostInfo.INSTANCE.toJson(createBDHostInfo));
                }
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void closeAll() {
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public boolean showOuterPayRiskInfoDialog(String str, View.OnClickListener onClickListener) {
                View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
                l.d(str, "activityInfo");
                l.d(onClickListener2, "clickListener");
                return this.this$0.showOuterPayRiskInfoDialog(str, onClickListener2);
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void startPayWithoutPwd() {
                CJPayConfirmFragment.this.hideLoadingNotDelayed();
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyForOnestepPayment();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void onCombinePayLimitDialogClick(int i) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combinePayLimitedParams = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public boolean isBackButtonPressed() {
                boolean isBackButtonPressed;
                isBackButtonPressed = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getIsBackButtonPressed();
                return isBackButtonPressed;
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.ActionListener
            public void onClickIconTips(IconTips iconTips) {
                this.this$0.showTipsDailog(iconTips);
            }
        }, CJPayConfirmFragment.ActionListener.class, "com.byted.broadcast.lite"));
        return cJPayConfirmFragment;
    }
}
