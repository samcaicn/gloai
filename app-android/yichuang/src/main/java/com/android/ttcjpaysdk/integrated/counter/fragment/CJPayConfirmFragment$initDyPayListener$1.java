package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.text.TextUtils;
import android.view.View;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayConfirmFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$initDyPayListener$1", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "onClickBindCard", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickCreditPayVoucherItem", "onClickIconTips", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "onSelectDetail", "onSelectPaymentMethodInfo", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmFragment$initDyPayListener$1 implements CJPayConfirmAdapter.OnDyPayConfirmAdapterListener {
    final /* synthetic */ CJPayConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CJPayConfirmFragment$initDyPayListener$1(CJPayConfirmFragment cJPayConfirmFragment) {
        this.this$0 = cJPayConfirmFragment;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnDyPayConfirmAdapterListener
    public void onSelectPaymentMethodInfo(PaymentMethodInfo info) {
        BaseConfirmWrapper baseConfirmWrapper;
        BaseConfirmWrapper baseConfirmWrapper2;
        BaseConfirmWrapper baseConfirmWrapper3;
        BaseConfirmWrapper baseConfirmWrapper4;
        BaseConfirmWrapper baseConfirmWrapper5;
        BaseConfirmWrapper baseConfirmWrapper6;
        BaseConfirmWrapper baseConfirmWrapper7;
        ArrayList arrayList;
        ArrayList<PaymentMethodInfo> arrayList2;
        CJPayConfirmAdapter cJPayConfirmAdapter;
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            baseConfirmWrapper = this.this$0.wrapper;
            if (baseConfirmWrapper != null) {
                baseConfirmWrapper.refreshFloatingBanner(info.paymentType);
            }
            baseConfirmWrapper2 = this.this$0.wrapper;
            if (baseConfirmWrapper2 != null) {
                arrayList2 = this.this$0.paymentMethods;
                cJPayConfirmAdapter = this.this$0.adapter;
                baseConfirmWrapper2.refreshSelect(arrayList2, info, cJPayConfirmAdapter);
            }
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.selectPaymentMethodInfo = info;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.selectDetailMethodInfo = info;
            }
            ShareData shareData4 = this.this$0.getShareData();
            boolean z = false;
            if (shareData4 != null) {
                shareData4.isAddBankCard = false;
            }
            baseConfirmWrapper3 = this.this$0.wrapper;
            if (baseConfirmWrapper3 != null) {
                ShareData shareData5 = this.this$0.getShareData();
                baseConfirmWrapper3.setPaymentMethodInfo(shareData5 != null ? shareData5.selectPaymentMethodInfo : null);
            }
            ShareData.setCJPayPaymentMethodInfo(info);
            baseConfirmWrapper4 = this.this$0.wrapper;
            if (baseConfirmWrapper4 != null) {
                baseConfirmWrapper4.updatePayConfirmContent(false);
            }
            baseConfirmWrapper5 = this.this$0.wrapper;
            if (baseConfirmWrapper5 != null) {
                baseConfirmWrapper7 = this.this$0.wrapper;
                if (baseConfirmWrapper7 != null) {
                    arrayList = this.this$0.paymentMethods;
                    z = baseConfirmWrapper7.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
                }
                baseConfirmWrapper5.setPayConfirmViewEnabled(z);
            }
            baseConfirmWrapper6 = this.this$0.wrapper;
            if (baseConfirmWrapper6 != null) {
                baseConfirmWrapper6.scrollToPos(info);
            }
            this.this$0.clearCreditPayVoucherChoose(info);
            this.this$0.walletCashierChooseMethodClick();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnDyPayConfirmAdapterListener
    public void onSelectDetail(PaymentMethodInfo info) {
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
            this.this$0.walletCashierMoreMethodClick();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnDyPayConfirmAdapterListener
    public void onClickIconTips(IconTips info) {
        CJPayConfirmFragment.ActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            actionListener.onClickIconTips(info);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnDyPayConfirmAdapterListener
    public void onClickBindCard(PaymentMethodInfo info) {
        CJPayConfirmAdapter cJPayConfirmAdapter;
        CJPayConfirmAdapter cJPayConfirmAdapter2;
        String businessScene;
        String businessPayType;
        String str;
        CJPayConfirmPresenter access$getPresenter;
        BaseConfirmWrapper baseConfirmWrapper;
        PaymentMethodInfo paymentMethodInfo;
        CJPayConfirmAdapter.OnDyPayConfirmAdapterListener onDyPayConfirmAdapterListener;
        l.d(info, "info");
        cJPayConfirmAdapter = this.this$0.adapter;
        if (cJPayConfirmAdapter != null && (onDyPayConfirmAdapterListener = cJPayConfirmAdapter.getOnDyPayConfirmAdapterListener()) != null) {
            onDyPayConfirmAdapterListener.onSelectPaymentMethodInfo(info);
        }
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            cJPayConfirmAdapter2 = this.this$0.adapter;
            if (cJPayConfirmAdapter2 != null) {
                cJPayConfirmAdapter2.showDyPayAddNewCardLoading();
            }
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.isAddBankCard = false;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.isItemOnclickEnable = false;
            }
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
            if ((actionListener == null || !actionListener.showOuterPayRiskInfoDialog(str2, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$initDyPayListener$1$onClickBindCard$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJPayConfirmPresenter access$getPresenter2 = CJPayConfirmFragment.access$getPresenter(CJPayConfirmFragment$initDyPayListener$1.this.this$0);
                    if (access$getPresenter2 != null) {
                        access$getPresenter2.tradeConfirm(hashMap);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"))) && (access$getPresenter = CJPayConfirmFragment.access$getPresenter(this.this$0)) != null) {
                access$getPresenter.tradeConfirm(hashMap);
            }
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter.OnDyPayConfirmAdapterListener
    public void onClickCreditPayVoucherItem(PaymentMethodInfo info) {
        BaseConfirmWrapper baseConfirmWrapper;
        BaseConfirmWrapper baseConfirmWrapper2;
        BaseConfirmWrapper baseConfirmWrapper3;
        BaseConfirmWrapper baseConfirmWrapper4;
        BaseConfirmWrapper baseConfirmWrapper5;
        BaseConfirmWrapper baseConfirmWrapper6;
        BaseConfirmWrapper baseConfirmWrapper7;
        ArrayList arrayList;
        ArrayList<PaymentMethodInfo> arrayList2;
        CJPayConfirmAdapter cJPayConfirmAdapter;
        l.d(info, "info");
        ShareData shareData = this.this$0.getShareData();
        if (shareData == null || shareData.isItemOnclickEnable) {
            baseConfirmWrapper = this.this$0.wrapper;
            if (baseConfirmWrapper != null) {
                baseConfirmWrapper.refreshFloatingBanner(info.paymentType);
            }
            baseConfirmWrapper2 = this.this$0.wrapper;
            if (baseConfirmWrapper2 != null) {
                arrayList2 = this.this$0.paymentMethods;
                cJPayConfirmAdapter = this.this$0.adapter;
                baseConfirmWrapper2.refreshSelect(arrayList2, info, cJPayConfirmAdapter);
            }
            ShareData shareData2 = this.this$0.getShareData();
            if (shareData2 != null) {
                shareData2.selectPaymentMethodInfo = info;
            }
            ShareData shareData3 = this.this$0.getShareData();
            if (shareData3 != null) {
                shareData3.selectDetailMethodInfo = info;
            }
            ShareData shareData4 = this.this$0.getShareData();
            boolean z = false;
            if (shareData4 != null) {
                shareData4.isAddBankCard = false;
            }
            baseConfirmWrapper3 = this.this$0.wrapper;
            if (baseConfirmWrapper3 != null) {
                ShareData shareData5 = this.this$0.getShareData();
                baseConfirmWrapper3.setPaymentMethodInfo(shareData5 != null ? shareData5.selectPaymentMethodInfo : null);
            }
            ShareData.setCJPayPaymentMethodInfo(info);
            baseConfirmWrapper4 = this.this$0.wrapper;
            if (baseConfirmWrapper4 != null) {
                baseConfirmWrapper4.updatePayConfirmContent(false);
            }
            baseConfirmWrapper5 = this.this$0.wrapper;
            if (baseConfirmWrapper5 != null) {
                baseConfirmWrapper7 = this.this$0.wrapper;
                if (baseConfirmWrapper7 != null) {
                    arrayList = this.this$0.paymentMethods;
                    z = baseConfirmWrapper7.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
                }
                baseConfirmWrapper5.setPayConfirmViewEnabled(z);
            }
            baseConfirmWrapper6 = this.this$0.wrapper;
            if (baseConfirmWrapper6 != null) {
                baseConfirmWrapper6.scrollToPos(info);
            }
            this.this$0.walletCashierChooseMethodClick();
        }
    }
}
