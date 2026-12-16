package com.android.ttcjpaysdk.integrated.counter.utils;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeData;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeSumInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayDyPaymentMethodUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayDyPaymentMethodUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayDyPaymentMethodUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayDyPaymentMethodUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\bJ\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010\u001c\u001a\u00020\bJ\u0006\u0010\u001d\u001a\u00020\b¨\u0006\u001e"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayDyPaymentMethodUtils$Companion;", "", "()V", "createPaymentMethodForBalance", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "typeInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/SubPayTypeInfo;", "isSelect", "", "createPaymentMethodForBankCard", "createPaymentMethodForCreditPay", "createPaymentMethodForIncome", "createPaymentMethodForNewCard", "findCombineBalanceLimit", "", "bankCardId", "", "getCardListSize", "", "checkoutResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "getPayTypeData", "Lcom/android/ttcjpaysdk/integrated/counter/data/PayTypeData;", "subPayType", "getSecondMethod", "hasCombine", "hasCombineIncome", "isAvailableBalance", "isAvailableIncome", "isShowBalance", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        public final void findCombineBalanceLimit(String bankCardId) {
            l.d(bankCardId, "bankCardId");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final PaymentMethodInfo createPaymentMethodForBalance(SubPayTypeInfo typeInfo, boolean isSelect) {
            l.d(typeInfo, "typeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.index = typeInfo.index;
            paymentMethodInfo.icon_url = typeInfo.icon_url;
            paymentMethodInfo.status = typeInfo.status;
            paymentMethodInfo.title = typeInfo.title;
            paymentMethodInfo.sub_title = typeInfo.sub_title;
            paymentMethodInfo.sub_title_icon = "";
            paymentMethodInfo.mark = typeInfo.mark;
            paymentMethodInfo.card_no = "balance";
            paymentMethodInfo.isChecked = isSelect;
            paymentMethodInfo.paymentType = "balance";
            paymentMethodInfo.mobile_mask = typeInfo.pay_type_data.mobile_mask;
            paymentMethodInfo.voucher_info = typeInfo.pay_type_data.voucher_info;
            paymentMethodInfo.identity_verify_way = typeInfo.identity_verify_way;
            paymentMethodInfo.show_combine_pay = typeInfo.pay_type_data.show_combine_pay;
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForIncome(SubPayTypeInfo typeInfo, boolean isSelect) {
            l.d(typeInfo, "typeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.index = typeInfo.index;
            paymentMethodInfo.icon_url = typeInfo.icon_url;
            paymentMethodInfo.status = typeInfo.status;
            paymentMethodInfo.title = typeInfo.title;
            paymentMethodInfo.sub_title = typeInfo.sub_title;
            paymentMethodInfo.sub_title_icon = "";
            paymentMethodInfo.mark = typeInfo.mark;
            paymentMethodInfo.card_no = "income";
            paymentMethodInfo.isChecked = isSelect;
            paymentMethodInfo.paymentType = "income";
            paymentMethodInfo.mobile_mask = typeInfo.pay_type_data.mobile_mask;
            paymentMethodInfo.voucher_info = typeInfo.pay_type_data.voucher_info;
            paymentMethodInfo.identity_verify_way = typeInfo.identity_verify_way;
            paymentMethodInfo.show_combine_pay = typeInfo.pay_type_data.show_combine_pay;
            paymentMethodInfo.icon_tips = typeInfo.pay_type_data.icon_tips;
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForCreditPay(SubPayTypeInfo typeInfo, boolean isSelect) {
            l.d(typeInfo, "typeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.index = typeInfo.index;
            paymentMethodInfo.icon_url = typeInfo.icon_url;
            paymentMethodInfo.status = typeInfo.status;
            paymentMethodInfo.title = typeInfo.title;
            paymentMethodInfo.sub_title = typeInfo.sub_title;
            paymentMethodInfo.sub_title_icon = "";
            paymentMethodInfo.mark = typeInfo.mark;
            paymentMethodInfo.card_no = "creditpay";
            paymentMethodInfo.isChecked = isSelect;
            paymentMethodInfo.paymentType = "creditpay";
            paymentMethodInfo.identity_verify_way = typeInfo.identity_verify_way;
            paymentMethodInfo.pay_type_data = (PayTypeData) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(typeInfo.pay_type_data, CJPayObject.class, "com.byted.broadcast.lite")), PayTypeData.class), PayTypeData.class, "com.byted.broadcast.lite");
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForBankCard(SubPayTypeInfo typeInfo, boolean isSelect) {
            l.d(typeInfo, "typeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.index = typeInfo.index;
            paymentMethodInfo.icon_url = typeInfo.icon_url;
            paymentMethodInfo.bank_card_id = typeInfo.pay_type_data.bank_card_id;
            paymentMethodInfo.card_level = typeInfo.pay_type_data.card_level;
            paymentMethodInfo.status = typeInfo.status;
            paymentMethodInfo.title = typeInfo.title;
            paymentMethodInfo.sub_title = typeInfo.msg;
            paymentMethodInfo.card_no = typeInfo.pay_type_data.card_no;
            paymentMethodInfo.isChecked = isSelect;
            paymentMethodInfo.paymentType = "quickpay";
            paymentMethodInfo.mobile_mask = typeInfo.pay_type_data.mobile_mask;
            paymentMethodInfo.sub_title_icon = "";
            if (2 == typeInfo.pay_type_data.card_level) {
                paymentMethodInfo.mark = typeInfo.mark;
            } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(typeInfo.mark, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.mark = typeInfo.mark;
            }
            paymentMethodInfo.front_bank_code_name = typeInfo.pay_type_data.bank_name;
            paymentMethodInfo.front_bank_code = typeInfo.pay_type_data.bank_code;
            paymentMethodInfo.card_no_mask = typeInfo.pay_type_data.card_no_mask;
            paymentMethodInfo.voucher_info = typeInfo.pay_type_data.voucher_info;
            paymentMethodInfo.identity_verify_way = typeInfo.identity_verify_way;
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForNewCard(SubPayTypeInfo typeInfo, boolean isSelect) {
            l.d(typeInfo, "typeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.index = typeInfo.index;
            paymentMethodInfo.icon_url = typeInfo.icon_url;
            paymentMethodInfo.status = typeInfo.status;
            paymentMethodInfo.title = typeInfo.title;
            paymentMethodInfo.sub_title = typeInfo.sub_title;
            paymentMethodInfo.mark = typeInfo.mark;
            paymentMethodInfo.card_no = "addcard";
            paymentMethodInfo.isChecked = isSelect;
            paymentMethodInfo.paymentType = "addcard";
            paymentMethodInfo.front_bank_code = typeInfo.pay_type_data.bank_code;
            paymentMethodInfo.voucher_info = typeInfo.pay_type_data.voucher_info;
            paymentMethodInfo.identity_verify_way = typeInfo.identity_verify_way;
            paymentMethodInfo.card_add_ext = typeInfo.pay_type_data.card_add_ext;
            paymentMethodInfo.card_type_name = typeInfo.pay_type_data.card_type;
            paymentMethodInfo.voucher_msg_list = typeInfo.pay_type_data.voucher_msg_list;
            return paymentMethodInfo;
        }

        public final int getCardListSize(CounterResponseBean checkoutResponseBean) {
            PayTypeItemInfo cJPayPayTypeItemInfo;
            if (checkoutResponseBean == null || (cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo()) == null) {
                return 0;
            }
            ArrayList<SubPayTypeInfo> arrayList = cJPayPayTypeItemInfo.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList, "payTypeItem.paytype_info…fo.sub_pay_type_info_list");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "bank_card")) {
                    collection.add(obj);
                }
            }
            return ((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).size();
        }

        public final boolean isAvailableBalance() {
            Object obj;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo == null) {
                return false;
            }
            ArrayList<SubPayTypeInfo> arrayList = cJPayPayTypeItemInfo.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList, "payTypeItem.paytype_info…fo.sub_pay_type_info_list");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "balance")) {
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            return l.a(subPayTypeInfo != null ? subPayTypeInfo.status : null, "1");
        }

        public final boolean isShowBalance() {
            Object obj;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null) {
                ArrayList<SubPayTypeInfo> arrayList = cJPayPayTypeItemInfo.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
                l.b(arrayList, "payTypeItem.paytype_info…fo.sub_pay_type_info_list");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
                    if (l.a(subPayTypeInfo.sub_pay_type, "balance") && subPayTypeInfo.home_page_show) {
                        break;
                    }
                }
                if (((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")) != null) {
                    return true;
                }
            }
            return false;
        }

        public final String getSecondMethod() {
            String str;
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            ArrayList<SubPayTypeInfo> arrayList;
            String str2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null && (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (arrayList = subPayTypeSumInfo.sub_pay_type_info_list) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                str = "";
                while (it.hasNext()) {
                    SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(it.next(), SubPayTypeInfo.class, "com.byted.broadcast.lite");
                    if (subPayTypeInfo.home_page_show && (str2 = subPayTypeInfo.sub_pay_type) != null) {
                        switch (str2.hashCode()) {
                            case -1787710669:
                                if (!str2.equals("bank_card")) {
                                    break;
                                } else {
                                    str = str + "quickpay,";
                                    break;
                                }
                            case -1184259671:
                                if (!str2.equals("income")) {
                                    break;
                                } else {
                                    str = str + "income,";
                                    break;
                                }
                            case -563976606:
                                if (!str2.equals("credit_pay")) {
                                    break;
                                } else {
                                    str = str + "creditpay,";
                                    break;
                                }
                            case -339185956:
                                if (!str2.equals("balance")) {
                                    break;
                                } else {
                                    str = str + "balance,";
                                    break;
                                }
                            case -127611052:
                                if (!str2.equals("new_bank_card")) {
                                    break;
                                } else {
                                    str = str + "addcard,";
                                    break;
                                }
                        }
                    }
                }
            } else {
                str = "";
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return "";
            }
            int length = str.length() - 1;
            if (str == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String substring = str.substring(0, length);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final boolean hasCombine() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            ArrayList<SubPayTypeInfo> arrayList;
            Object obj;
            PayTypeData payTypeData;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null && (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (arrayList = subPayTypeSumInfo.sub_pay_type_info_list) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "balance")) {
                        break;
                    }
                }
                SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
                if (subPayTypeInfo != null && (payTypeData = subPayTypeInfo.pay_type_data) != null) {
                    return payTypeData.show_combine_pay;
                }
            }
            return false;
        }

        public final boolean hasCombineIncome() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            ArrayList<SubPayTypeInfo> arrayList;
            Object obj;
            PayTypeData payTypeData;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null && (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (arrayList = subPayTypeSumInfo.sub_pay_type_info_list) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "income")) {
                        break;
                    }
                }
                SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
                if (subPayTypeInfo != null && (payTypeData = subPayTypeInfo.pay_type_data) != null) {
                    return payTypeData.show_combine_pay;
                }
            }
            return false;
        }

        public final PayTypeData getPayTypeData(String subPayType) {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            ArrayList<SubPayTypeInfo> arrayList;
            Object obj;
            PayTypeData payTypeData;
            l.d(subPayType, "subPayType");
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo == null || (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (arrayList = subPayTypeSumInfo.sub_pay_type_info_list) == null) {
                return null;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, subPayType)) {
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo == null || (payTypeData = subPayTypeInfo.pay_type_data) == null) {
                return null;
            }
            return payTypeData;
        }

        public final boolean isAvailableIncome() {
            Object obj;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo == null) {
                return false;
            }
            ArrayList<SubPayTypeInfo> arrayList = cJPayPayTypeItemInfo.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList, "payTypeItem.paytype_info…fo.sub_pay_type_info_list");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "income")) {
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            return l.a(subPayTypeInfo != null ? subPayTypeInfo.status : null, "1");
        }
    }
}
