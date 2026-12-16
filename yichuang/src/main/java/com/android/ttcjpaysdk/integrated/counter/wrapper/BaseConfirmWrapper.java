package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.framework.BaseWrapper;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.Card;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: BaseConfirmWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001:\u0003YZ[B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\"\u001a\u00020#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010&H&JR\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u001d0(j\b\u0012\u0004\u0012\u00020\u001d`)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010-2\u001a\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`)H\u0016J\u0012\u0010/\u001a\u0004\u0018\u00010\u001d2\u0006\u00100\u001a\u000201H\u0016J\"\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u001d0(j\b\u0012\u0004\u0012\u00020\u001d`)2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u00103\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u00105\u001a\u000206H\u0016J\n\u00107\u001a\u0004\u0018\u000108H&J\b\u00109\u001a\u000206H&J\b\u0010:\u001a\u00020\fH\u0016J\b\u0010;\u001a\u00020#H\u0016J\b\u0010<\u001a\u00020#H&J\b\u0010=\u001a\u00020#H&J.\u0010>\u001a\u00020#2\u001a\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`)2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010@\u001a\u00020\fH\u0016J\u0016\u0010A\u001a\u00020\f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0BH\u0016J\u0010\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u000201H&J\u0012\u0010E\u001a\u00020#2\b\u0010?\u001a\u0004\u0018\u000101H\u0016J2\u0010F\u001a\u00020#2\u0016\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u001d0(j\b\u0012\u0004\u0012\u00020\u001d`)2\u0006\u0010G\u001a\u00020\u001d2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010J\u001a\u00020#2\b\u0010G\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010K\u001a\u00020#2\u0006\u0010L\u001a\u00020\fH&J\u0010\u0010M\u001a\u00020#2\u0006\u0010L\u001a\u00020\fH&J\u0010\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u000201H\u0016J\b\u0010P\u001a\u00020#H&J\u0010\u0010Q\u001a\u00020#2\u0006\u0010L\u001a\u00020\fH&J\b\u0010R\u001a\u00020#H\u0016J\u0010\u0010S\u001a\u00020#2\u0006\u0010T\u001a\u00020\fH&J\b\u0010U\u001a\u00020#H\u0016J\u0010\u0010V\u001a\u00020#2\u0006\u0010L\u001a\u00020\fH&J\b\u0010W\u001a\u00020#H\u0004J\b\u0010X\u001a\u00020#H\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\\"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper;", "Lcom/android/ttcjpaysdk/base/framework/BaseWrapper;", "contentView", "Landroid/view/View;", "(Landroid/view/View;)V", "checkoutResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "getCheckoutResponseBean", "()Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "setCheckoutResponseBean", "(Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;)V", "isLeftCloseClicked", "", "()Z", "setLeftCloseClicked", "(Z)V", "onConfirmWrapperListener", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnConfirmWrapperListener;", "getOnConfirmWrapperListener", "()Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnConfirmWrapperListener;", "setOnConfirmWrapperListener", "(Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnConfirmWrapperListener;)V", "onDyPayConfirmWrapperListener", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnDyPayConfirmWrapperListener;", "getOnDyPayConfirmWrapperListener", "()Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnDyPayConfirmWrapperListener;", "setOnDyPayConfirmWrapperListener", "(Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnDyPayConfirmWrapperListener;)V", "paymentMethodInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "getPaymentMethodInfo", "()Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "setPaymentMethodInfo", "(Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;)V", "bindData", "", "executeAdjustOnScreenChanged", "newConfig", "Landroid/content/res/Configuration;", "getBindSelectMethodInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "context", "Landroid/content/Context;", "shareData", "Lcom/android/ttcjpaysdk/integrated/counter/beans/ShareData;", "subPayList", "getBytePayCardInfo", "bankCardId", "", "getConfirmPayList", "getFrontBankCode", "methodInfo", "getMethodShowType", "", "getRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getResId", "handleBackPressed", "hideLayer", "hideLoading", "initActions", "initDefaultSelectMethodInfo", "paymentMethods", "isDyPaySelected", "isPayConfirmEnable", "", "onTimeChange", "time", "refreshFloatingBanner", "refreshSelect", "info", "adapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter;", "scrollToPos", "setBackVisible", "enable", "setPayConfirmViewEnabled", "setTitle", "text", "setTitleData", "showConfirmLoading", "showLayer", "showLoading", "show", "updateData", "updatePayConfirmContent", "walletCashierCloseClick", "walletCashierCustomerServiceClick", "OnConfirmWrapperListener", "OnDyPayConfirmWrapperListener", "SelectPayTypeEnum", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseConfirmWrapper extends BaseWrapper {
    private CounterResponseBean checkoutResponseBean;
    private boolean isLeftCloseClicked;
    private OnConfirmWrapperListener onConfirmWrapperListener;
    private OnDyPayConfirmWrapperListener onDyPayConfirmWrapperListener;
    private PaymentMethodInfo paymentMethodInfo;

    /* compiled from: BaseConfirmWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnConfirmWrapperListener;", "", "isLocalEnableFingerprint", "", "onPayConfirmClick", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "setUseIncomePayMethod", "startVerifyForPwd", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnConfirmWrapperListener {
        boolean isLocalEnableFingerprint();

        void onPayConfirmClick();

        void onPayConfirmClick(PaymentMethodInfo info);

        void setUseIncomePayMethod();

        void startVerifyForPwd();
    }

    /* compiled from: BaseConfirmWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$OnDyPayConfirmWrapperListener;", "", "isLocalEnableFingerprint", "", "onPayConfirmClick", "", "setUseIncomePayMethod", "startVerifyForPwd", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDyPayConfirmWrapperListener {
        boolean isLocalEnableFingerprint();

        void onPayConfirmClick();

        void setUseIncomePayMethod();

        void startVerifyForPwd();
    }

    public abstract void bindData(CounterResponseBean checkoutResponseBean);

    public abstract void executeAdjustOnScreenChanged(Configuration newConfig);

    public PaymentMethodInfo getBytePayCardInfo(String bankCardId) {
        l.d(bankCardId, "bankCardId");
        return null;
    }

    public abstract RecyclerView getRecyclerView();

    public abstract int getResId();

    public boolean handleBackPressed() {
        return false;
    }

    public void hideLayer() {
    }

    public abstract void hideLoading();

    public abstract void initActions();

    public boolean isDyPaySelected() {
        return false;
    }

    public abstract void onTimeChange(String time);

    public void refreshFloatingBanner(String paymentMethods) {
    }

    public void scrollToPos(PaymentMethodInfo info) {
    }

    public abstract void setBackVisible(boolean enable);

    public abstract void setPayConfirmViewEnabled(boolean enable);

    public void setTitle(String text) {
        l.d(text, "text");
    }

    public abstract void setTitleData();

    public abstract void showConfirmLoading(boolean enable);

    public void showLayer() {
    }

    public abstract void showLoading(boolean show);

    public void updateData() {
    }

    public abstract void updatePayConfirmContent(boolean enable);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseConfirmWrapper(View view) {
        super(view);
        l.d(view, "contentView");
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), getResId(), (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final OnConfirmWrapperListener getOnConfirmWrapperListener() {
        return this.onConfirmWrapperListener;
    }

    public final void setOnConfirmWrapperListener(OnConfirmWrapperListener onConfirmWrapperListener) {
        this.onConfirmWrapperListener = (OnConfirmWrapperListener) ZeusTransformUtils.wrapperContextForParams(onConfirmWrapperListener, OnConfirmWrapperListener.class, "com.byted.broadcast.lite");
    }

    public final OnDyPayConfirmWrapperListener getOnDyPayConfirmWrapperListener() {
        return this.onDyPayConfirmWrapperListener;
    }

    public final void setOnDyPayConfirmWrapperListener(OnDyPayConfirmWrapperListener onDyPayConfirmWrapperListener) {
        this.onDyPayConfirmWrapperListener = (OnDyPayConfirmWrapperListener) ZeusTransformUtils.wrapperContextForParams(onDyPayConfirmWrapperListener, OnDyPayConfirmWrapperListener.class, "com.byted.broadcast.lite");
    }

    public final CounterResponseBean getCheckoutResponseBean() {
        return this.checkoutResponseBean;
    }

    public final void setCheckoutResponseBean(CounterResponseBean counterResponseBean) {
        this.checkoutResponseBean = counterResponseBean;
    }

    public final PaymentMethodInfo getPaymentMethodInfo() {
        return this.paymentMethodInfo;
    }

    public final void setPaymentMethodInfo(PaymentMethodInfo paymentMethodInfo) {
        this.paymentMethodInfo = paymentMethodInfo;
    }

    /* renamed from: isLeftCloseClicked, reason: from getter */
    public final boolean getIsLeftCloseClicked() {
        return this.isLeftCloseClicked;
    }

    public final void setLeftCloseClicked(boolean z) {
        this.isLeftCloseClicked = z;
    }

    public int getMethodShowType() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || ShareData.checkoutResponseBean == null) {
            return SelectPayTypeEnum.AddNewBankcardAndPay.getValue();
        }
        PaymentMethodInfo paymentMethodInfo = this.paymentMethodInfo;
        if (paymentMethodInfo == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.paymentType, CharSequence.class, "com.byted.broadcast.lite"))) {
            return SelectPayTypeEnum.AddNewBankcardAndPay.getValue();
        }
        String str = paymentMethodInfo.paymentType;
        if (str != null) {
            switch (str.hashCode()) {
                case -1414960566:
                    if (str.equals("alipay")) {
                        return SelectPayTypeEnum.Alipay.getValue();
                    }
                    break;
                case -1184259671:
                    if (str.equals("income")) {
                        return SelectPayTypeEnum.INCOMEPay.getValue();
                    }
                    break;
                case -1148142799:
                    if (str.equals("addcard")) {
                        return SelectPayTypeEnum.AddNewBankcardAndPay.getValue();
                    }
                    break;
                case -1066391653:
                    if (str.equals("quickpay")) {
                        return paymentMethodInfo.isCardInactive() ? SelectPayTypeEnum.NeedSign.getValue() : (paymentMethodInfo.isCardAvailable() && (l.a(UserInfo.PWD_NOT_CHECK_PWD, paymentMethodInfo.identity_verify_way) ^ true)) ? SelectPayTypeEnum.BankcardPay.getValue() : (paymentMethodInfo.isCardAvailable() && l.a(UserInfo.PWD_NOT_CHECK_PWD, paymentMethodInfo.identity_verify_way)) ? SelectPayTypeEnum.BankcardOnestepPay.getValue() : (CJPayPaymentMethodUtils.INSTANCE.getCardListSize(this.checkoutResponseBean) == 0 || !(paymentMethodInfo.isCardAvailable() || paymentMethodInfo.isCardInactive())) ? SelectPayTypeEnum.AddNewBankcardAndPay.getValue() : SelectPayTypeEnum.BalanceOrBankcardNotAvailable.getValue();
                    }
                    break;
                case -951532658:
                    if (str.equals("qrcode")) {
                        return SelectPayTypeEnum.QrCodePay.getValue();
                    }
                    break;
                case -339185956:
                    if (str.equals("balance")) {
                        return (paymentMethodInfo.isCardAvailable() && (l.a(UserInfo.PWD_NOT_CHECK_PWD, paymentMethodInfo.identity_verify_way) ^ true)) ? SelectPayTypeEnum.BalancePay.getValue() : (paymentMethodInfo.isCardAvailable() && l.a(UserInfo.PWD_NOT_CHECK_PWD, paymentMethodInfo.identity_verify_way)) ? SelectPayTypeEnum.BalanceOnestepPay.getValue() : SelectPayTypeEnum.BalanceOrBankcardNotAvailable.getValue();
                    }
                    break;
                case 3809:
                    if (str.equals("wx")) {
                        return SelectPayTypeEnum.Weixin.getValue();
                    }
                    break;
                case 674559759:
                    if (str.equals("creditpay")) {
                        return SelectPayTypeEnum.CREDITPay.getValue();
                    }
                    break;
            }
        }
        return SelectPayTypeEnum.AddNewBankcardAndPay.getValue();
    }

    public final void walletCashierCloseClick() {
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_close_click", new JSONObject());
    }

    public final void walletCashierCustomerServiceClick() {
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_service_click", new JSONObject());
    }

    /* compiled from: BaseConfirmWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper$SelectPayTypeEnum;", "", "value", "", "desc", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getValue", "()I", "setValue", "(I)V", "BankcardPay", "NeedSign", "AddNewBankcardAndPay", "BalanceOrBankcardNotAvailable", "Weixin", "Alipay", "BalancePay", "SelectNone", "QrCodePay", "BankcardOnestepPay", "BalanceOnestepPay", "INCOMEPay", "CREDITPay", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum SelectPayTypeEnum {
        BankcardPay(1, "普通银行正常支付"),
        NeedSign(2, "补签约"),
        AddNewBankcardAndPay(3, "添加新卡支付"),
        BalanceOrBankcardNotAvailable(4, "余额或者普通银行卡不可用"),
        Weixin(5, "微信"),
        Alipay(6, "支付宝"),
        BalancePay(7, "余额支付"),
        SelectNone(9, "什么都没选"),
        QrCodePay(10, "扫码支付"),
        BankcardOnestepPay(11, "银行卡免密支付"),
        BalanceOnestepPay(12, "余额免密支付"),
        INCOMEPay(13, "钱包收入支付"),
        CREDITPay(14, "信用支付");

        private String desc;
        private int value;

        public static SelectPayTypeEnum valueOf(String str) {
            return (SelectPayTypeEnum) ZeusTransformUtils.preCheckCast(Enum.valueOf(SelectPayTypeEnum.class, str), SelectPayTypeEnum.class, "com.byted.broadcast.lite");
        }

        SelectPayTypeEnum(int i, String str) {
            this.value = i;
            this.desc = str;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setDesc(String str) {
            l.d(str, "<set-?>");
            this.desc = str;
        }

        public final void setValue(int i) {
            this.value = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        r8 = r7.paymentMethodInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r8 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r8.isCardAvailable() != true) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        if (com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE.getCardListSize(com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean) <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        if (kotlin.e.n.c((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE.getMethods(com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean), java.lang.CharSequence.class, "com.byted.broadcast.lite"), (java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast("quickpay", java.lang.CharSequence.class, "com.byted.broadcast.lite"), false, 2, (java.lang.Object) null) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c7, code lost:
    
        if (com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE.isAvailableBindCard(com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isPayConfirmEnable(java.util.List<? extends com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo> r8) {
        /*
            r7 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            java.util.List r8 = (java.util.List) r8
            java.lang.String r0 = "paymentMethods"
            kotlin.jvm.internal.l.d(r8, r0)
            android.content.Context r0 = r7.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 0
            if (r0 != 0) goto L23
            return r2
        L23:
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r1)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L2f:
            boolean r0 = r8.hasNext()
            r3 = 0
            if (r0 == 0) goto L47
            java.lang.Object r0 = r8.next()
            java.lang.Class<com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo> r4 = com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r4 = (com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo) r4
            boolean r4 = r4.isChecked
            if (r4 == 0) goto L2f
            goto L48
        L47:
            r0 = r3
        L48:
            java.lang.Class<com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo> r8 = com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r8, r1)
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r8 = (com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo) r8
            if (r8 == 0) goto Ldf
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r8 = r7.paymentMethodInfo
            if (r8 != 0) goto L57
            return r2
        L57:
            if (r8 == 0) goto L5c
            java.lang.String r8 = r8.paymentType
            goto L5d
        L5c:
            r8 = r3
        L5d:
            r0 = 1
            if (r8 != 0) goto L62
            goto Ld4
        L62:
            int r4 = r8.hashCode()
            r5 = -1148142799(0xffffffffbb90bb31, float:-0.004416846)
            if (r4 == r5) goto Lcb
            r5 = -1066391653(0xffffffffc070279b, float:-3.7524173)
            java.lang.String r6 = "quickpay"
            if (r4 == r5) goto L81
            r5 = -339185956(0xffffffffebc86edc, float:-4.8461737E26)
            if (r4 == r5) goto L78
            goto Ld4
        L78:
            java.lang.String r4 = "balance"
            boolean r8 = r8.equals(r4)
            if (r8 == 0) goto Ld4
            goto L87
        L81:
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto Ld4
        L87:
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r8 = r7.paymentMethodInfo
            if (r8 == 0) goto L92
            boolean r8 = r8.isCardAvailable()
            if (r8 != r0) goto L92
            return r0
        L92:
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r8 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            if (r8 == 0) goto Lca
            com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils$Companion r8 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r4 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            int r8 = r8.getCardListSize(r4)
            if (r8 <= 0) goto Lca
            com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils$Companion r8 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r4 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            java.lang.String r8 = r8.getMethods(r4)
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r4, r1)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r4, r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r4 = 2
            boolean r8 = kotlin.e.n.c(r8, r1, r2, r4, r3)
            if (r8 == 0) goto Lca
            com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils$Companion r8 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.INSTANCE
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            boolean r8 = r8.isAvailableBindCard(r1)
            if (r8 == 0) goto Lca
            r2 = 1
        Lca:
            return r2
        Lcb:
            java.lang.String r1 = "addcard"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto Ld4
            return r0
        Ld4:
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r8 = r7.paymentMethodInfo
            if (r8 == 0) goto Ldf
            boolean r8 = r8.isCardAvailable()
            if (r8 != r0) goto Ldf
            r2 = 1
        Ldf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper.isPayConfirmEnable(java.util.List):boolean");
    }

    public void initDefaultSelectMethodInfo(ArrayList<PaymentMethodInfo> paymentMethods, ShareData shareData) {
        if (paymentMethods != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if (paymentMethodInfo.isChecked) {
                    if (shareData != null) {
                        shareData.selectPaymentMethodInfo = paymentMethodInfo;
                    }
                    if (shareData != null) {
                        shareData.selectDetailMethodInfo = paymentMethodInfo;
                    }
                    ShareData.setCJPayPaymentMethodInfo(paymentMethodInfo);
                }
            }
        }
    }

    public ArrayList<PaymentMethodInfo> getConfirmPayList(CounterResponseBean checkoutResponseBean) {
        String str;
        Object obj;
        PayTypeItemInfo cJPayPayTypeItemInfo;
        ArrayList<PaymentMethodInfo> arrayList = new ArrayList<>();
        if (checkoutResponseBean == null || checkoutResponseBean.data.paytype_items.size() == 0) {
            return arrayList;
        }
        Object obj2 = null;
        String str2 = "";
        if (l.a(checkoutResponseBean.data.default_ptcode, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
            ArrayList<TypeItems> arrayList2 = checkoutResponseBean.data.paytype_items;
            l.b(arrayList2, "checkoutResponseBean.data.paytype_items");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a(((TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite")).ptcode, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
            if (((TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite")) == null || (cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo()) == null) {
                str = "";
            } else {
                str = cJPayPayTypeItemInfo.paytype_info.default_pay_channel;
                l.b(str, "itemInfo.paytype_info.default_pay_channel");
            }
        } else {
            str = checkoutResponseBean.data.default_ptcode;
            l.b(str, "checkoutResponseBean.data.default_ptcode");
        }
        if (l.a(str, "")) {
            ArrayList<TypeItems> arrayList3 = checkoutResponseBean.data.paytype_items;
            l.b(arrayList3, "checkoutResponseBean.data.paytype_items");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                boolean z = true;
                if (((TypeItems) ZeusTransformUtils.preCheckCast(next, TypeItems.class, "com.byted.broadcast.lite")).status != 1) {
                    z = false;
                }
                if (z) {
                    obj2 = next;
                    break;
                }
            }
            TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(obj2, TypeItems.class, "com.byted.broadcast.lite");
            if (typeItems != null) {
                str2 = typeItems.ptcode;
                l.b(str2, "item.ptcode");
            }
            str = str2;
        }
        CJPayPaymentMethodUtils.Companion companion = CJPayPaymentMethodUtils.INSTANCE;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        ArrayList<TypeItems> arrayList4 = checkoutResponseBean.data.paytype_items;
        l.b(arrayList4, "checkoutResponseBean.data.paytype_items");
        ArrayList<String> arrayList5 = checkoutResponseBean.data.sorted_ptcodes;
        l.b(arrayList5, "checkoutResponseBean.data.sorted_ptcodes");
        ArrayList<PaymentMethodInfo> confirmInfoList = companion.getConfirmInfoList(context, arrayList4, arrayList5, str);
        if (CJPayPaymentMethodUtils.INSTANCE.isNeedCollapseCashDesk()) {
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            l.b(counterResponseBean, "ShareData.checkoutResponseBean");
            if (counterResponseBean.getPayItemsShowNum() < confirmInfoList.size()) {
                PaymentMethodInfo createPaymentMethodForMoreMethod = CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForMoreMethod((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                CounterResponseBean counterResponseBean2 = ShareData.checkoutResponseBean;
                l.b(counterResponseBean2, "ShareData.checkoutResponseBean");
                confirmInfoList.add(counterResponseBean2.getPayItemsShowNum(), createPaymentMethodForMoreMethod);
            }
        }
        return confirmInfoList;
    }

    public ArrayList<PaymentMethodInfo> getBindSelectMethodInfoList(Context context, CounterResponseBean checkoutResponseBean, ShareData shareData, ArrayList<PaymentMethodInfo> subPayList) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ArrayList<PaymentMethodInfo> arrayList = new ArrayList<>();
        if (shareData == null || checkoutResponseBean == null || checkoutResponseBean.data.paytype_items.size() == 0) {
            return arrayList;
        }
        String str = shareData.selectDetailMethodInfo.paymentType;
        CJPayPaymentMethodUtils.Companion companion = CJPayPaymentMethodUtils.INSTANCE;
        ArrayList<TypeItems> arrayList2 = checkoutResponseBean.data.paytype_items;
        l.b(arrayList2, "checkoutResponseBean.data.paytype_items");
        ArrayList<String> arrayList3 = checkoutResponseBean.data.sorted_ptcodes;
        l.b(arrayList3, "checkoutResponseBean.data.sorted_ptcodes");
        l.b(str, "default");
        return companion.getMethodInfoList(context2, arrayList2, shareData, arrayList3, str);
    }

    public void refreshSelect(ArrayList<PaymentMethodInfo> paymentMethods, PaymentMethodInfo info, CJPayConfirmAdapter adapter) {
        l.d(paymentMethods, "paymentMethods");
        l.d(info, "info");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            paymentMethodInfo.isChecked = false;
            if (l.a(paymentMethodInfo, info)) {
                paymentMethodInfo.isChecked = true;
            }
        }
        if (adapter != null) {
            adapter.dataChangedNotify(paymentMethods);
        }
    }

    public String getFrontBankCode(PaymentMethodInfo methodInfo) {
        Card card;
        String str;
        return (methodInfo == null || (card = methodInfo.card) == null || (str = card.front_bank_code) == null) ? "" : str;
    }
}
