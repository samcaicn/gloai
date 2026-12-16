package com.android.ttcjpaysdk.integrated.counter.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyService;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayCounterActivity$quickPayCompleteFragment$2 extends m implements Function0<Fragment> {
    final /* synthetic */ CJPayCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayCounterActivity$quickPayCompleteFragment$2(CJPayCounterActivity cJPayCounterActivity) {
        super(0);
        this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Fragment m27invoke() {
        ICJPayCounterService iCJPayCounterService;
        Fragment fragment;
        ICJPayCounterService iCJPayCounterService2;
        ICJPayCounterService iCJPayCounterService3;
        HashMap hashMap;
        MultiPayTypeItems multiPayTypeItems;
        MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
        MultiPayTypeItems multiPayTypeItems2;
        TradeInfo tradeInfo;
        ICJPayCounterService iCJPayCounterService4;
        iCJPayCounterService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
        String str = null;
        if (iCJPayCounterService != null) {
            CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
            iCJPayCounterService4 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
            fragment = iCJPayCounterService.getCompleteFragment(companion.getCommonLogParams(iCJPayCounterService4 != null ? iCJPayCounterService4.getSource() : null));
        } else {
            fragment = null;
        }
        Bundle bundle = new Bundle();
        CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
        if (counterResponseBean != null && (multiPayTypeItems2 = counterResponseBean.data) != null && (tradeInfo = multiPayTypeItems2.trade_info) != null) {
            str = tradeInfo.trade_no;
        }
        bundle.putString("trade_no", str);
        CounterResponseBean counterResponseBean2 = ShareData.checkoutResponseBean;
        bundle.putInt("cash_desk_show_style", (counterResponseBean2 == null || (multiPayTypeItems = counterResponseBean2.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null) ? 0 : cashDeskShowConf.show_style);
        bundle.putBoolean("is_from_outer_pay", ShareData.isFromOuterPay);
        if (fragment != null) {
            fragment.setArguments(bundle);
        }
        iCJPayCounterService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
        if (iCJPayCounterService2 != null) {
            hashMap = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).shareParams;
            iCJPayCounterService2.setSharedParams((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        iCJPayCounterService3 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
        if (iCJPayCounterService3 != null) {
            iCJPayCounterService3.setCompleteCallBack((ICJPayCounterService.ICJPayCompleteCallBack) ZeusTransformUtils.preCheckCast(new ICJPayCounterService.ICJPayCompleteCallBack() { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$quickPayCompleteFragment$2$$special$$inlined$apply$lambda$1
                @Override // com.android.ttcjpaysdk.base.service.ICJPayCounterService.ICJPayCompleteCallBack
                public void showFingerprintGuide() {
                    ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(CJPayCounterActivity$quickPayCompleteFragment$2.this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toFingerprintGuide();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayCounterService.ICJPayCompleteCallBack
                public void showPasswordFreeGuide() {
                    ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(CJPayCounterActivity$quickPayCompleteFragment$2.this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toPasswordFreeGuide();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayCounterService.ICJPayCompleteCallBack
                public void showAmountUpgradeGuide() {
                    ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(CJPayCounterActivity$quickPayCompleteFragment$2.this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toAmountUpgradeGuide();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayCounterService.ICJPayCompleteCallBack
                public void showFastPayMoreFragment(Serializable serializable) {
                    Serializable serializable2 = (Serializable) ZeusTransformUtils.wrapperContextForParams(serializable, Serializable.class, "com.byted.broadcast.lite");
                    l.d(serializable2, "data");
                    ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(CJPayCounterActivity$quickPayCompleteFragment$2.this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toFastPayGuideMore((Serializable) ZeusTransformUtils.wrapperContextForParams(serializable2, Serializable.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayCounterService.ICJPayCompleteCallBack
                public String getCheckList() {
                    ICJPayVerifyService iCJPayVerifyService;
                    String checkList;
                    iCJPayVerifyService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(CJPayCounterActivity$quickPayCompleteFragment$2.this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).verifyService;
                    return (iCJPayVerifyService == null || (checkList = iCJPayVerifyService.getCheckList()) == null) ? "" : checkList;
                }
            }, ICJPayCounterService.ICJPayCompleteCallBack.class, "com.byted.broadcast.lite"));
        }
        return fragment;
    }
}
