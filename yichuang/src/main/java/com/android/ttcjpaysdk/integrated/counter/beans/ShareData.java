package com.android.ttcjpaysdk.integrated.counter.beans;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CreditPayMethods;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ShareData {
    private static PayTypeItemInfo cJPayPayTypeItemInfo;
    public static CounterResponseBean checkoutResponseBean;
    private static String combineType;
    public static CJPayHostInfo hostInfo;
    private static PaymentMethodInfo mSelectMethodInfo;
    private static PaymentMethodInfo mSelectMethodInfoWithoutCheckbox;
    public static List<Activity> counterActivities = new ArrayList();
    public static CounterTradeConfirmResponseBean tradeConfirmResponseBean = null;
    public static boolean isUnionPayAvailable = true;
    public static ArrayList<String> insufficientCardIds = null;
    public static ArrayList<String> combineInsufficientCardIds = null;
    public static String insufficientTipStr = "";
    public static String creditPayActivateCode = "";
    private static int creditPayVoucherScrollPos = -1;
    public static boolean isFromOuterPay = false;
    public static CJOuterPayManager.OuterType dyOuterType = null;
    public static String outAppId = "";
    public static String fromAppName = "";
    private static boolean isCombinePay = false;
    public PaymentMethodInfo unionPayMethodInfo = new PaymentMethodInfo();
    public PaymentMethodInfo selectPaymentMethodInfo = new PaymentMethodInfo();
    public PaymentMethodInfo selectDetailMethodInfo = new PaymentMethodInfo();
    public boolean isAddBankCard = false;
    public boolean isItemOnclickEnable = true;
    public boolean isMethodItemOnclickEnable = true;
    public boolean isShowInsufficient = false;
    public boolean updateDataAndView = false;
    public JSONObject bindCardVoucher = null;

    public static void setCJPayPayTypeItemInfo(PayTypeItemInfo payTypeItemInfo) {
        cJPayPayTypeItemInfo = payTypeItemInfo;
    }

    public static PayTypeItemInfo getCJPayPayTypeItemInfo() {
        PayTypeItemInfo payTypeItemInfo = cJPayPayTypeItemInfo;
        if (payTypeItemInfo != null) {
            return payTypeItemInfo;
        }
        CounterResponseBean counterResponseBean = checkoutResponseBean;
        if (counterResponseBean != null) {
            Iterator<TypeItems> it = counterResponseBean.data.paytype_items.iterator();
            while (it.hasNext()) {
                TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                if (CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY.equals(typeItems.ptcode)) {
                    PayTypeItemInfo payTypeItemInfo2 = (PayTypeItemInfo) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(typeItems.paytype_item_info, PayTypeItemInfo.class), PayTypeItemInfo.class, "com.byted.broadcast.lite");
                    cJPayPayTypeItemInfo = payTypeItemInfo2;
                    return payTypeItemInfo2;
                }
            }
        }
        return new PayTypeItemInfo();
    }

    public static void setCreditPayVoucherScrollPos(int i) {
        creditPayVoucherScrollPos = i;
    }

    public static int getCreditPayVoucherScrollPos(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int i = creditPayVoucherScrollPos;
        if (i != -1 || context2 == null) {
            return i;
        }
        PayTypeItemInfo cJPayPayTypeItemInfo2 = getCJPayPayTypeItemInfo();
        int i2 = 0;
        while (true) {
            if (i2 >= cJPayPayTypeItemInfo2.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list.size()) {
                break;
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(cJPayPayTypeItemInfo2.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list.get(i2), SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if ("credit_pay".equals(subPayTypeInfo.sub_pay_type)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= subPayTypeInfo.pay_type_data.credit_pay_methods.size()) {
                        break;
                    }
                    if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(subPayTypeInfo.pay_type_data.credit_pay_methods.get(i3), CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                        creditPayVoucherScrollPos = getChooseCreditPayVoucherScrollPos(context2, i3, subPayTypeInfo.pay_type_data.credit_pay_methods.size());
                        break;
                    }
                    i3++;
                }
                if (i3 == subPayTypeInfo.pay_type_data.credit_pay_methods.size() || subPayTypeInfo.pay_type_data.credit_pay_methods.size() == 0) {
                    creditPayVoucherScrollPos = 0;
                }
            } else {
                i2++;
            }
        }
        if (i2 == cJPayPayTypeItemInfo2.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list.size() || cJPayPayTypeItemInfo2.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list.size() == 0) {
            creditPayVoucherScrollPos = 0;
        }
        return creditPayVoucherScrollPos;
    }

    public static int getChooseCreditPayVoucherScrollPos(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int screenWidth = CJPayBasicUtils.getScreenWidth(context2) - CJPayBasicUtils.dipToPX(context2, 52.0f);
        if (i == 0) {
            return 0;
        }
        if (i == i2 - 1) {
            int dipToPX = ((i + 1) * CJPayBasicUtils.dipToPX(context2, 120.0f)) + (i * CJPayBasicUtils.dipToPX(context2, 8.0f)) + CJPayBasicUtils.dipToPX(context2, 16.0f);
            if (dipToPX > screenWidth) {
                return dipToPX - screenWidth;
            }
            return 0;
        }
        int dipToPX2 = (i * (CJPayBasicUtils.dipToPX(context2, 120.0f) + CJPayBasicUtils.dipToPX(context2, 8.0f))) + (CJPayBasicUtils.dipToPX(context2, 120.0f) / 2);
        int i3 = screenWidth / 2;
        if (dipToPX2 <= i3) {
            return 0;
        }
        return dipToPX2 - i3;
    }

    public void setBindCardVoucher(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            this.bindCardVoucher = jSONObject;
            jSONObject.put("card_add_ext", str);
            this.bindCardVoucher.put("bank_code", str2);
            this.bindCardVoucher.put("card_type", str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getBindCardVoucher() {
        JSONObject jSONObject = this.bindCardVoucher;
        return jSONObject != null ? jSONObject.toString() : "";
    }

    public static boolean isIsCombinePay() {
        return isCombinePay;
    }

    public static void setIsCombinePay(boolean z) {
        isCombinePay = z;
    }

    public static void setCombineType(String str) {
        combineType = str;
    }

    public static String getCombineType() {
        return combineType;
    }

    public static void setCJPayPaymentMethodInfo(PaymentMethodInfo paymentMethodInfo) {
        mSelectMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(CJPayJsonParser.toJsonObject(paymentMethodInfo), PaymentMethodInfo.class), PaymentMethodInfo.class, "com.byted.broadcast.lite");
    }

    public static void setSelectMethodInfoWithoutCheckbox(PaymentMethodInfo paymentMethodInfo) {
        mSelectMethodInfoWithoutCheckbox = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(CJPayJsonParser.toJsonObject(paymentMethodInfo), PaymentMethodInfo.class), PaymentMethodInfo.class, "com.byted.broadcast.lite");
    }

    public static String getSelectMethod() {
        PaymentMethodInfo paymentMethodInfo = mSelectMethodInfoWithoutCheckbox;
        if (paymentMethodInfo != null && paymentMethodInfo.paymentType != null) {
            return mSelectMethodInfoWithoutCheckbox.paymentType;
        }
        PaymentMethodInfo paymentMethodInfo2 = mSelectMethodInfo;
        if (paymentMethodInfo2 == null || paymentMethodInfo2.paymentType == null) {
            return null;
        }
        return mSelectMethodInfo.paymentType;
    }

    public static String getSelectCardType() {
        PaymentMethodInfo paymentMethodInfo = mSelectMethodInfoWithoutCheckbox;
        if (paymentMethodInfo != null) {
            return paymentMethodInfo.card.card_type;
        }
        PaymentMethodInfo paymentMethodInfo2 = mSelectMethodInfo;
        if (paymentMethodInfo2 != null) {
            return paymentMethodInfo2.card.card_type;
        }
        return null;
    }

    public static String getSelectTitle() {
        PaymentMethodInfo paymentMethodInfo = mSelectMethodInfoWithoutCheckbox;
        if (paymentMethodInfo != null) {
            return paymentMethodInfo.title;
        }
        PaymentMethodInfo paymentMethodInfo2 = mSelectMethodInfo;
        if (paymentMethodInfo2 != null) {
            return paymentMethodInfo2.title;
        }
        return null;
    }

    public static String getSelectCardName() {
        PaymentMethodInfo paymentMethodInfo = mSelectMethodInfo;
        if (paymentMethodInfo != null) {
            return paymentMethodInfo.card.bank_name;
        }
        return null;
    }

    public static void releaseSelectMethodInfoWithoutCheckbox() {
        mSelectMethodInfoWithoutCheckbox = null;
    }

    public static PaymentMethodInfo getSelectPaymentMethodInfo() {
        return mSelectMethodInfo;
    }
}
