package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.framework.BaseWrapper;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.widget.ExtendRecyclerView;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.Card;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.VoucherInfo;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: BaseMethodWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u00019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H&J*\u0010$\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010(\u001a\u00020&H\u0016J\b\u0010)\u001a\u00020\u0006H\u0002J \u0010*\u001a\u00020+2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'H\u0002J\u0012\u0010-\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010&H\u0016J\b\u0010/\u001a\u000200H&J\b\u00101\u001a\u00020\u001bH&J\b\u00102\u001a\u00020!H&J*\u00103\u001a\u00020!2\u0016\u00104\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0010\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\fH&R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006:"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper;", "Lcom/android/ttcjpaysdk/base/framework/BaseWrapper;", "contentView", "Landroid/view/View;", "(Landroid/view/View;)V", "incomePayNotAvailableTips", "", "getIncomePayNotAvailableTips", "()Ljava/lang/String;", "setIncomePayNotAvailableTips", "(Ljava/lang/String;)V", "isBanlanceLimit", "", "()Z", "setBanlanceLimit", "(Z)V", "isIncomePayFailStatus", "setIncomePayFailStatus", "isShowInsufficient", "setShowInsufficient", "onMethodWrapperListener", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper$OnMethodWrapperListener;", "getOnMethodWrapperListener", "()Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper$OnMethodWrapperListener;", "setOnMethodWrapperListener", "(Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper$OnMethodWrapperListener;)V", "outAnim", "", "getOutAnim", "()I", "setOutAnim", "(I)V", "bindData", "", "checkoutResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "getCardInfoList", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "selectCardInfo", "getCardListInfo", "getDiscountReportInfo", "Lorg/json/JSONArray;", "methods", "getFrontBankCode", "methodInfo", "getRecyclerView", "Lcom/android/ttcjpaysdk/base/ui/widget/ExtendRecyclerView;", "getResId", "initActions", "logPageShow", "cardMethods", "tipsInfo", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "showLoading", "show", "OnMethodWrapperListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseMethodWrapper extends BaseWrapper {
    private String incomePayNotAvailableTips;
    private boolean isBanlanceLimit;
    private boolean isIncomePayFailStatus;
    private boolean isShowInsufficient;
    private OnMethodWrapperListener onMethodWrapperListener;
    private int outAnim;

    /* compiled from: BaseMethodWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper$OnMethodWrapperListener;", "", "onExitClick", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnMethodWrapperListener {
        void onExitClick();
    }

    public abstract void bindData(CounterResponseBean checkoutResponseBean);

    public abstract ExtendRecyclerView getRecyclerView();

    public abstract int getResId();

    public abstract void initActions();

    public abstract void showLoading(boolean show);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMethodWrapper(View view) {
        super(view);
        l.d(view, "contentView");
        this.outAnim = -1;
        this.incomePayNotAvailableTips = "";
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), getResId(), (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final OnMethodWrapperListener getOnMethodWrapperListener() {
        return this.onMethodWrapperListener;
    }

    public final void setOnMethodWrapperListener(OnMethodWrapperListener onMethodWrapperListener) {
        this.onMethodWrapperListener = (OnMethodWrapperListener) ZeusTransformUtils.wrapperContextForParams(onMethodWrapperListener, OnMethodWrapperListener.class, "com.byted.broadcast.lite");
    }

    /* renamed from: isShowInsufficient, reason: from getter */
    public final boolean getIsShowInsufficient() {
        return this.isShowInsufficient;
    }

    public final void setShowInsufficient(boolean z) {
        this.isShowInsufficient = z;
    }

    public final int getOutAnim() {
        return this.outAnim;
    }

    public final void setOutAnim(int i) {
        this.outAnim = i;
    }

    /* renamed from: isBanlanceLimit, reason: from getter */
    public final boolean getIsBanlanceLimit() {
        return this.isBanlanceLimit;
    }

    public final void setBanlanceLimit(boolean z) {
        this.isBanlanceLimit = z;
    }

    /* renamed from: isIncomePayFailStatus, reason: from getter */
    public final boolean getIsIncomePayFailStatus() {
        return this.isIncomePayFailStatus;
    }

    public final void setIncomePayFailStatus(boolean z) {
        this.isIncomePayFailStatus = z;
    }

    public final String getIncomePayNotAvailableTips() {
        return this.incomePayNotAvailableTips;
    }

    public final void setIncomePayNotAvailableTips(String str) {
        l.d(str, "<set-?>");
        this.incomePayNotAvailableTips = str;
    }

    public ArrayList<PaymentMethodInfo> getCardInfoList(CounterResponseBean checkoutResponseBean, PaymentMethodInfo selectCardInfo) {
        PaymentMethodInfo createPaymentMethodForAddSpecificCard;
        l.d(selectCardInfo, "selectCardInfo");
        ArrayList<PaymentMethodInfo> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        if (checkoutResponseBean != null && checkoutResponseBean.data.paytype_items.size() != 0) {
            ArrayList<TypeItems> arrayList3 = checkoutResponseBean.data.paytype_items;
            l.b(arrayList3, "checkoutResponseBean.data.paytype_items");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                if (l.a(typeItems.ptcode, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    Iterator<Card> it2 = typeItems.paytype_item.paytype_info.quick_pay.cards.iterator();
                    while (it2.hasNext()) {
                        Card card = (Card) ZeusTransformUtils.preCheckCast(it2.next(), Card.class, "com.byted.broadcast.lite");
                        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.bank_card_id, CharSequence.class, "com.byted.broadcast.lite"))) {
                            CJPayPaymentMethodUtils.Companion companion = CJPayPaymentMethodUtils.INSTANCE;
                            PayTypeInfo payTypeInfo = typeItems.paytype_item.paytype_info;
                            l.b(payTypeInfo, "it.paytype_item.paytype_info");
                            l.b(card, "card");
                            createPaymentMethodForAddSpecificCard = companion.createCardMethodForQuickPay(payTypeInfo, card, selectCardInfo);
                        } else {
                            CJPayPaymentMethodUtils.Companion companion2 = CJPayPaymentMethodUtils.INSTANCE;
                            l.b(card, "card");
                            createPaymentMethodForAddSpecificCard = companion2.createPaymentMethodForAddSpecificCard(card);
                        }
                        if (!CJPayPaymentMethodUtils.INSTANCE.getIsInsufficient(card.card_no)) {
                            arrayList.add(createPaymentMethodForAddSpecificCard);
                        } else {
                            arrayList2.add(createPaymentMethodForAddSpecificCard);
                        }
                    }
                    CJPayPaymentMethodUtils.Companion companion3 = CJPayPaymentMethodUtils.INSTANCE;
                    PayTypeInfo payTypeInfo2 = typeItems.paytype_item.paytype_info;
                    l.b(payTypeInfo2, "it.paytype_item.paytype_info");
                    arrayList.add(companion3.createCardMethodForAddNormalCard(payTypeInfo2));
                }
            }
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList2, Collection.class, "com.byted.broadcast.lite"));
        }
        return arrayList;
    }

    public void logPageShow(ArrayList<PaymentMethodInfo> cardMethods, IconTips tipsInfo) {
        l.d(cardMethods, "cardMethods");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bank_list", getCardListInfo());
            jSONObject.put("campaign_info", getDiscountReportInfo(cardMethods));
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_method_page_imp", jSONObject);
    }

    private final JSONArray getDiscountReportInfo(ArrayList<PaymentMethodInfo> methods) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(methods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            ArrayList<VoucherInfo.Voucher> arrayList = paymentMethodInfo.voucher_info.vouchers;
            l.b(arrayList, "method.voucher_info.vouchers");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                VoucherInfo.Voucher voucher = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it2.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                try {
                    CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                    l.b(voucher, "it");
                    jSONArray.put(companion.createReportDiscountInfo(voucher, paymentMethodInfo.card.front_bank_code));
                } catch (Exception unused) {
                }
            }
        }
        return jSONArray;
    }

    private final String getCardListInfo() {
        StringBuilder sb = new StringBuilder();
        CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
        if (counterResponseBean != null) {
            ArrayList<TypeItems> arrayList = counterResponseBean.data.paytype_items;
            l.b(arrayList, "it.data.paytype_items");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                String str = typeItems.ptcode;
                if (str != null && str.hashCode() == 355422880 && str.equals(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    ArrayList<Card> arrayList2 = typeItems.paytype_item.paytype_info.quick_pay.cards;
                    l.b(arrayList2, "item.paytype_item.paytype_info.quick_pay.cards");
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        Card card = (Card) ZeusTransformUtils.preCheckCast(it2.next(), Card.class, "com.byted.broadcast.lite");
                        sb.append(card.bank_name);
                        sb.append(card.card_type_name);
                        sb.append(",");
                    }
                }
            }
        }
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            return "";
        }
        String substring = sb.substring(0, sb.length() - 1);
        l.b(substring, "array.substring(0, array.length - 1)");
        return substring;
    }

    public String getFrontBankCode(PaymentMethodInfo methodInfo) {
        Card card;
        String str;
        return (methodInfo == null || (card = methodInfo.card) == null || (str = card.front_bank_code) == null) ? "" : str;
    }
}
