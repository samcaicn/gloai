package com.android.ttcjpaysdk.integrated.counter.utils;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.Card;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CreditPayMethods;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.QuickPay;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeSumInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.VoucherInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CJPayDiscountUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayDiscountUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayDiscountUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayDiscountUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001e\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eJ(\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\fj\b\u0012\u0004\u0012\u00020\u0004`\u000e2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ \u0010\u0014\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002J\u001e\u0010\u0015\u001a\u00020\u00122\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eJ\u001e\u0010\u0016\u001a\u00020\u00122\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eJ\u001e\u0010\u0017\u001a\u00020\u00122\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eJ\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\b\u0010\u001c\u001a\u0004\u0018\u00010\bJ0\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00040\fj\b\u0012\u0004\u0012\u00020\u0004`\u000e2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\bJ\b\u0010 \u001a\u0004\u0018\u00010\bJ\u0006\u0010!\u001a\u00020\u0012J\u0010\u0010\"\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\rJ\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u0012J\u0006\u0010%\u001a\u00020\u0012¨\u0006&"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayDiscountUtils$Companion;", "", "()V", "createReportDiscountInfo", "Lorg/json/JSONObject;", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/VoucherInfo$Voucher;", "frontBankCode", "", "getAllDiscountForConfirm", "Lorg/json/JSONArray;", "paymentMethods", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "getCreditPayVoucherInfo", "method", "isCreditPayVoucherAll", "", "getDiscountReportInfo", "getDyPayAllDiscountForConfirm", "getDyPayIsShowCut", "getIsShowCut", "getNewDyPayIsShowCut", "getPromotionInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/QuickPay$PromotionInfo;", "checkoutResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "getRecommendBanner", "getSingleMethodDiscountReportInfo", "getWxBannerBankCard", "getWxBannerBankType", "getWxCardBanner", "hasCombineBanner", "hasDiscountForMethodInfo", "hasNewCardDiscount", "hasNewCardDiscountForDyPay", "isShowDiscountAmount", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final JSONArray getAllDiscountForConfirm(ArrayList<PaymentMethodInfo> paymentMethods) {
            l.d(paymentMethods, "paymentMethods");
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getDyPayAllDiscountForConfirm(paymentMethods);
            }
            JSONArray jSONArray = new JSONArray();
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if ((l.a(paymentMethodInfo.paymentType, "quickpay") || l.a(paymentMethodInfo.paymentType, "addcard")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                    collection.add(obj);
                }
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                PaymentMethodInfo paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                ArrayList<VoucherInfo.Voucher> arrayList = paymentMethodInfo2.voucher_info.vouchers;
                l.b(arrayList, "it.voucher_info.vouchers");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    VoucherInfo.Voucher voucher = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it2.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                    try {
                        Companion companion = CJPayDiscountUtils.INSTANCE;
                        l.b(voucher, "voucher");
                        jSONArray.put(companion.createReportDiscountInfo(voucher, paymentMethodInfo2.card.front_bank_code));
                    } catch (Exception unused) {
                    }
                }
            }
            return jSONArray;
        }

        private final JSONArray getDyPayAllDiscountForConfirm(ArrayList<PaymentMethodInfo> paymentMethods) {
            Object obj;
            List list;
            Object obj2;
            PaymentMethodInfo paymentMethodInfo;
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            VoucherInfo voucherInfo;
            ArrayList<VoucherInfo.Voucher> arrayList;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            ArrayList<String> arrayList2;
            ArrayList<JSONObject> creditPayVoucherInfo;
            ArrayList<PaymentMethodInfo> arrayList3;
            Object obj3;
            ArrayList<PaymentMethodInfo> arrayList4;
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
            PaymentMethodInfo paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo2 == null || (arrayList4 = paymentMethodInfo2.subMethodInfo) == null) {
                list = null;
            } else {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList4, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (Object obj4 : iterable) {
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj4, PaymentMethodInfo.class, "com.byted.broadcast.lite")).voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                        collection.add(obj4);
                    }
                }
                list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            }
            if (list != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    PaymentMethodInfo paymentMethodInfo3 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it2.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                    ArrayList<VoucherInfo.Voucher> arrayList5 = paymentMethodInfo3.voucher_info.vouchers;
                    l.b(arrayList5, "it.voucher_info.vouchers");
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList5, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        VoucherInfo.Voucher voucher = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it3.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                        try {
                            Companion companion = CJPayDiscountUtils.INSTANCE;
                            l.b(voucher, "voucher");
                            jSONArray.put(companion.createReportDiscountInfo(voucher, paymentMethodInfo3.front_bank_code));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it4.next();
                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
            PaymentMethodInfo paymentMethodInfo4 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo4 == null || (arrayList3 = paymentMethodInfo4.subMethodInfo) == null) {
                paymentMethodInfo = null;
            } else {
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it5.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, "creditpay")) {
                        break;
                    }
                }
                paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            }
            int i = 0;
            if (paymentMethodInfo != null && (creditPayVoucherInfo = CJPayDiscountUtils.INSTANCE.getCreditPayVoucherInfo(paymentMethodInfo, true)) != null) {
                ArrayList<JSONObject> arrayList6 = creditPayVoucherInfo.size() > 0 ? creditPayVoucherInfo : null;
                if (arrayList6 != null) {
                    Iterator<JSONObject> it6 = arrayList6.iterator();
                    while (it6.hasNext()) {
                        jSONArray.put((JSONObject) ZeusTransformUtils.preCheckCast(it6.next(), JSONObject.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            if (jSONArray.length() == 0 && list != null && list.size() == 1) {
                PaymentMethodInfo paymentMethodInfo5 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(list.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if (paymentMethodInfo5.voucher_info.vouchers.size() == 0 && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo5.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("label", paymentMethodInfo5.voucher_info.vouchers_label);
                        jSONArray.put(jSONObject);
                    } catch (Exception unused2) {
                    }
                }
            }
            if (list != null && list.isEmpty()) {
                PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo != null && (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) != null && (arrayList2 = subPayTypeSumInfo2.voucher_msg_list) != null) {
                    i = arrayList2.size();
                }
                if (i > 0 && cJPayPayTypeItemInfo != null && (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (voucherInfo = subPayTypeSumInfo.voucher_info) != null && (arrayList = voucherInfo.vouchers) != null) {
                    Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it7.hasNext()) {
                        VoucherInfo.Voucher voucher2 = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it7.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                        try {
                            Companion companion2 = CJPayDiscountUtils.INSTANCE;
                            l.b(voucher2, "voucher");
                            jSONArray.put(companion2.createReportDiscountInfo(voucher2, ""));
                        } catch (Exception unused3) {
                        }
                    }
                }
            }
            return jSONArray;
        }

        public final boolean getIsShowCut(ArrayList<PaymentMethodInfo> paymentMethods) {
            Object obj;
            l.d(paymentMethods, "paymentMethods");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if ((l.a(paymentMethodInfo.paymentType, "quickpay") || l.a(paymentMethodInfo.paymentType, "addcard")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                    break;
                }
            }
            PaymentMethodInfo paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            QuickPay.PromotionInfo promotionInfo = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getPromotionInfo(ShareData.checkoutResponseBean);
            VoucherInfo voucherInfo = paymentMethodInfo2 != null ? paymentMethodInfo2.voucher_info : null;
            return (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(voucherInfo != null ? voucherInfo.vouchers_label : null, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner_button_label, CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
        }

        public final boolean getDyPayIsShowCut(ArrayList<PaymentMethodInfo> paymentMethods) {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            l.d(paymentMethods, "paymentMethods");
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            ArrayList<String> arrayList = (cJPayPayTypeItemInfo == null || (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null) ? null : subPayTypeSumInfo.voucher_msg_list;
            return (arrayList == null || arrayList.isEmpty()) ? false : true;
        }

        public final boolean getNewDyPayIsShowCut(ArrayList<PaymentMethodInfo> paymentMethods) {
            l.d(paymentMethods, "paymentMethods");
            return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.home_page_guide_text, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public final QuickPay.PromotionInfo getPromotionInfo(CounterResponseBean checkoutResponseBean) {
            if (checkoutResponseBean != null) {
                ArrayList<TypeItems> arrayList = checkoutResponseBean.data.paytype_items;
                l.b(arrayList, "it.data.paytype_items");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                    String str = typeItems.ptcode;
                    if (str != null && str.hashCode() == 355422880 && str.equals(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                        ArrayList<String> arrayList2 = typeItems.paytype_item.paytype_info.pay_channels;
                        l.b(arrayList2, "item.paytype_item.paytype_info.pay_channels");
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                            if (str2 != null && str2.hashCode() == -1066391653 && str2.equals("quickpay")) {
                                QuickPay.PromotionInfo promotionInfo = typeItems.paytype_item.paytype_info.quick_pay.promotion_info;
                                l.b(promotionInfo, "item.paytype_item.paytyp….quick_pay.promotion_info");
                                return promotionInfo;
                            }
                        }
                    }
                }
            }
            return new QuickPay.PromotionInfo();
        }

        public final boolean hasDiscountForMethodInfo(PaymentMethodInfo method) {
            VoucherInfo voucherInfo;
            return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((method == null || (voucherInfo = method.voucher_info) == null) ? null : voucherInfo.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public final JSONArray getDiscountReportInfo(PaymentMethodInfo info, String frontBankCode) {
            l.d(info, "info");
            JSONArray jSONArray = new JSONArray();
            ArrayList<JSONObject> singleMethodDiscountReportInfo = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getSingleMethodDiscountReportInfo(info, frontBankCode, false);
            if (singleMethodDiscountReportInfo != null) {
                if (!(singleMethodDiscountReportInfo.size() > 0)) {
                    singleMethodDiscountReportInfo = null;
                }
                if (singleMethodDiscountReportInfo != null) {
                    Iterator<JSONObject> it = singleMethodDiscountReportInfo.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            return jSONArray;
        }

        public final ArrayList<JSONObject> getSingleMethodDiscountReportInfo(PaymentMethodInfo info, String frontBankCode, boolean isCreditPayVoucherAll) {
            l.d(info, "info");
            ArrayList<JSONObject> arrayList = new ArrayList<>();
            if (l.a(info.paymentType, "creditpay")) {
                ArrayList<JSONObject> creditPayVoucherInfo = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getCreditPayVoucherInfo(info, isCreditPayVoucherAll);
                if (creditPayVoucherInfo != null) {
                    if (!(creditPayVoucherInfo.size() > 0)) {
                        creditPayVoucherInfo = null;
                    }
                    if (creditPayVoucherInfo != null) {
                        Iterator<JSONObject> it = creditPayVoucherInfo.iterator();
                        while (it.hasNext()) {
                            arrayList.add((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            } else {
                ArrayList<VoucherInfo.Voucher> arrayList2 = info.voucher_info.vouchers;
                l.b(arrayList2, "info.voucher_info.vouchers");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    VoucherInfo.Voucher voucher = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it2.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                    try {
                        Companion companion = CJPayDiscountUtils.INSTANCE;
                        l.b(voucher, "it");
                        arrayList.add(companion.createReportDiscountInfo(voucher, frontBankCode));
                    } catch (Exception unused) {
                    }
                }
            }
            return arrayList;
        }

        private final ArrayList<JSONObject> getCreditPayVoucherInfo(PaymentMethodInfo method, boolean isCreditPayVoucherAll) {
            ArrayList<JSONObject> arrayList = new ArrayList<>();
            l.b(method.pay_type_data.credit_pay_methods, "method.pay_type_data.credit_pay_methods");
            if (!((Collection) ZeusTransformUtils.preCheckCast(r1, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                ArrayList<CreditPayMethods> arrayList2 = method.pay_type_data.credit_pay_methods;
                l.b(arrayList2, "method.pay_type_data.credit_pay_methods");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    CreditPayMethods creditPayMethods = (CreditPayMethods) ZeusTransformUtils.preCheckCast(it.next(), CreditPayMethods.class, "com.byted.broadcast.lite");
                    if (isCreditPayVoucherAll || (!isCreditPayVoucherAll && creditPayMethods.choose)) {
                        ArrayList<VoucherInfo.Voucher> arrayList3 = creditPayMethods.voucher_info.vouchers;
                        l.b(arrayList3, "creditMethod.voucher_info.vouchers");
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            VoucherInfo.Voucher voucher = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it2.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                            try {
                                Companion companion = CJPayDiscountUtils.INSTANCE;
                                l.b(voucher, "voucher");
                                arrayList.add(companion.createReportDiscountInfo(voucher, creditPayMethods.installment));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            } else {
                ArrayList<VoucherInfo.Voucher> arrayList4 = method.pay_type_data.voucher_info.vouchers;
                l.b(arrayList4, "method.pay_type_data.voucher_info.vouchers");
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList4, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    VoucherInfo.Voucher voucher2 = (VoucherInfo.Voucher) ZeusTransformUtils.preCheckCast(it3.next(), VoucherInfo.Voucher.class, "com.byted.broadcast.lite");
                    try {
                        Companion companion2 = CJPayDiscountUtils.INSTANCE;
                        l.b(voucher2, "voucher");
                        arrayList.add(companion2.createReportDiscountInfo(voucher2, "1"));
                    } catch (Exception unused2) {
                    }
                }
            }
            return arrayList;
        }

        public final JSONObject createReportDiscountInfo(VoucherInfo.Voucher info, String frontBankCode) {
            l.d(info, "info");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", info.voucher_no);
                jSONObject.put("type", l.a(info.voucher_type, "discount_voucher") ? 0 : 1);
                jSONObject.put("reduce", info.reduce_amount);
                jSONObject.put("label", info.label);
                jSONObject.put("front_bank_code", frontBankCode);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public final boolean hasNewCardDiscount() {
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null) {
                ArrayList<Card> arrayList = cJPayPayTypeItemInfo.paytype_info.quick_pay.cards;
                l.b(arrayList, "payTypeItemInfo.paytype_info.quick_pay.cards");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    Card card = (Card) ZeusTransformUtils.preCheckCast(it.next(), Card.class, "com.byted.broadcast.lite");
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.bank_card_id, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return true;
                    }
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cJPayPayTypeItemInfo.paytype_info.quick_pay.promotion_info.plat_voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
                if (cJPayPayTypeItemInfo.paytype_info.quick_pay.cards.size() == 0 && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cJPayPayTypeItemInfo.paytype_info.quick_pay.promotion_info.card_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
            return false;
        }

        public final boolean hasNewCardDiscountForDyPay() {
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo != null) {
                ArrayList<SubPayTypeInfo> arrayList = cJPayPayTypeItemInfo.paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
                l.b(arrayList, "payTypeItemInfo.paytype_…fo.sub_pay_type_info_list");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(it.next(), SubPayTypeInfo.class, "com.byted.broadcast.lite");
                    if (l.a(subPayTypeInfo.sub_pay_type, "new_bank_card") && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(subPayTypeInfo.pay_type_data.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean isShowDiscountAmount() {
            return (ShareData.tradeConfirmResponseBean == null || ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.voucher_type, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.real_trade_amount, CharSequence.class, "com.byted.broadcast.lite")) || ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.has_random_discount || !(l.a("0", ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.voucher_type) ^ true) || !(l.a("10", ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.voucher_type) ^ true)) ? false : true;
        }

        public final boolean hasCombineBanner() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            SubPayTypeSumInfo.HomePageBanner homePageBanner;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            SubPayTypeSumInfo.HomePageBanner homePageBanner2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            String str = null;
            if (l.a((cJPayPayTypeItemInfo == null || (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) == null || (homePageBanner2 = subPayTypeSumInfo2.home_page_banner) == null) ? null : homePageBanner2.btn_action, "combine_pay")) {
                PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo2 != null && (payTypeInfo = cJPayPayTypeItemInfo2.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (homePageBanner = subPayTypeSumInfo.home_page_banner) != null) {
                    str = homePageBanner.banner_text;
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
            return false;
        }

        public final String getWxCardBanner() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            SubPayTypeSumInfo.HomePageBanner homePageBanner;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            SubPayTypeSumInfo.HomePageBanner homePageBanner2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (!l.a((cJPayPayTypeItemInfo == null || (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) == null || (homePageBanner2 = subPayTypeSumInfo2.home_page_banner) == null) ? null : homePageBanner2.btn_action, "bindcard")) {
                return "";
            }
            PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo2 == null || (payTypeInfo = cJPayPayTypeItemInfo2.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (homePageBanner = subPayTypeSumInfo.home_page_banner) == null) {
                return null;
            }
            return homePageBanner.banner_text;
        }

        public final String getRecommendBanner() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            SubPayTypeSumInfo.HomePageBanner homePageBanner;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            SubPayTypeSumInfo.HomePageBanner homePageBanner2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (!l.a((cJPayPayTypeItemInfo == null || (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) == null || (homePageBanner2 = subPayTypeSumInfo2.home_page_banner) == null) ? null : homePageBanner2.btn_action, "sub_pay_type_list")) {
                return "";
            }
            PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo2 == null || (payTypeInfo = cJPayPayTypeItemInfo2.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (homePageBanner = subPayTypeSumInfo.home_page_banner) == null) {
                return null;
            }
            return homePageBanner.banner_text;
        }

        public final String getWxBannerBankCard() {
            String str;
            int i;
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            SubPayTypeSumInfo.HomePageBanner homePageBanner;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            SubPayTypeSumInfo.HomePageBanner homePageBanner2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (!l.a((cJPayPayTypeItemInfo == null || (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) == null || (homePageBanner2 = subPayTypeSumInfo2.home_page_banner) == null) ? null : homePageBanner2.btn_action, "bindcard")) {
                return "";
            }
            PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
            if (cJPayPayTypeItemInfo2 == null || (payTypeInfo = cJPayPayTypeItemInfo2.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (homePageBanner = subPayTypeSumInfo.home_page_banner) == null || (str = homePageBanner.banner_text) == null) {
                str = "";
            }
            int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "添加", 0, false);
            int a3 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "银行", 0, false);
            if (a2 < 0 || a3 < a2 || (i = a3 + 2) > str.length()) {
                return "";
            }
            int i2 = a2 + 2;
            if (str == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String substring = str.substring(i2, i);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final String getWxBannerBankType() {
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            SubPayTypeSumInfo.HomePageBanner homePageBanner;
            String str;
            PayTypeInfo payTypeInfo2;
            SubPayTypeSumInfo subPayTypeSumInfo2;
            SubPayTypeSumInfo.HomePageBanner homePageBanner2;
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            if (!l.a((cJPayPayTypeItemInfo == null || (payTypeInfo2 = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo2 = payTypeInfo2.sub_pay_type_sum_info) == null || (homePageBanner2 = subPayTypeSumInfo2.home_page_banner) == null) ? null : homePageBanner2.btn_action, "bindcard")) {
                return "";
            }
            PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
            return (cJPayPayTypeItemInfo2 == null || (payTypeInfo = cJPayPayTypeItemInfo2.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (homePageBanner = subPayTypeSumInfo.home_page_banner) == null || (str = homePageBanner.banner_text) == null || !n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("储蓄卡", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) ? "信用卡" : "储蓄卡";
        }
    }
}
