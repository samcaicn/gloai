package com.android.ttcjpaysdk.integrated.counter.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.Card;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeData;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeSumInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.data.VoucherInfo;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayPaymentMethodUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayPaymentMethodUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayPaymentMethodUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayPaymentMethodUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0006J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0016\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0006J\u0016\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0006J\u001e\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006J\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\"2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0$2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010%\u001a\u00020&2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006JX\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\t0(j\b\u0012\u0004\u0012\u00020\t`)2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00140(j\b\u0012\u0004\u0012\u00020\u0014`)2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00060(j\b\u0012\u0004\u0012\u00020\u0006`)2\u0006\u0010,\u001a\u00020\u0006J\u0010\u0010-\u001a\u00020&2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006Jb\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\t0(j\b\u0012\u0004\u0012\u00020\t`)2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00140(j\b\u0012\u0004\u0012\u00020\u0014`)2\b\u0010/\u001a\u0004\u0018\u0001002\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00060(j\b\u0012\u0004\u0012\u00020\u0006`)2\u0006\u0010,\u001a\u00020\u0006J\u0010\u00101\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 J$\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`)2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u00103\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u00104\u001a\u0002052\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u00106\u001a\u00020&2\b\u00107\u001a\u0004\u0018\u00010 J\u0010\u00108\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u00109\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020\tJ\u000e\u0010<\u001a\u00020&2\u0006\u0010;\u001a\u00020\tJ\u0010\u0010=\u001a\u00020&2\b\u0010>\u001a\u0004\u0018\u000100J\u0006\u0010?\u001a\u00020&J\u0010\u0010@\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010 ¨\u0006A"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayPaymentMethodUtils$Companion;", "", "()V", "addCardInsufficientList", "", "cardNo", "", "addCombineCardInsufficientList", "createCardMethodForAddNormalCard", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "payTypeInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/PayTypeInfo;", "createCardMethodForQuickPay", "card", "Lcom/android/ttcjpaysdk/integrated/counter/data/Card;", "selectCardInfo", "createPaymentMethodForAddCard", "selectMethod", "createPaymentMethodForAddSpecificCard", "createPaymentMethodForAli", "Lcom/android/ttcjpaysdk/integrated/counter/data/TypeItems;", "createPaymentMethodForBalance", "createPaymentMethodForByteDance", "createPaymentMethodForCMB", "createPaymentMethodForMoreMethod", "context", "Landroid/content/Context;", "createPaymentMethodForQrCode", "createPaymentMethodForQuickPay", "createPaymentMethodForWx", "getAliInfo", "checkoutResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "getCardListSize", "", "getCards", "", "getCombineIsInsufficient", "", "getConfirmInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "items", "sortArray", "defaultPay", "getIsInsufficient", "getMethodInfoList", "shareData", "Lcom/android/ttcjpaysdk/integrated/counter/beans/ShareData;", "getMethods", "getMethodsList", "getPromotionProcessInfo", "getUserInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/UserInfo;", "hasVoucher", "inCheckoutResponseBean", "isAvailableBalance", "isAvailableBindCard", "isCombineEnable", "info", "isEnable", "isInsufficiency", "data", "isNeedCollapseCashDesk", "isShowBalance", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getCardListSize(CounterResponseBean checkoutResponseBean) {
            Object obj;
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                return CJPayDyPaymentMethodUtils.INSTANCE.getCardListSize(checkoutResponseBean);
            }
            if (checkoutResponseBean == null) {
                return 0;
            }
            ArrayList<TypeItems> arrayList = checkoutResponseBean.data.paytype_items;
            l.b(arrayList, "checkoutResponseBean.data.paytype_items");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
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
            TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite");
            if (typeItems == null) {
                return 0;
            }
            ArrayList<Card> arrayList2 = typeItems.paytype_item.paytype_info.quick_pay.cards;
            l.b(arrayList2, "item.paytype_item.paytype_info.quick_pay.cards");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj2 : iterable) {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((Card) ZeusTransformUtils.preCheckCast(obj2, Card.class, "com.byted.broadcast.lite")).bank_card_id, CharSequence.class, "com.byted.broadcast.lite"))) {
                    collection.add(obj2);
                }
            }
            return ((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).size();
        }

        public final List<Card> getCards(CounterResponseBean checkoutResponseBean) {
            Object obj;
            if (checkoutResponseBean == null) {
                return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            ArrayList<TypeItems> arrayList = checkoutResponseBean.data.paytype_items;
            l.b(arrayList, "checkoutResponseBean.data.paytype_items");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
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
            TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite");
            if (typeItems != null) {
                ArrayList<Card> arrayList2 = typeItems.paytype_item.paytype_info.quick_pay.cards;
                l.b(arrayList2, "item.paytype_item.paytype_info.quick_pay.cards");
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (Object obj2 : iterable) {
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((Card) ZeusTransformUtils.preCheckCast(obj2, Card.class, "com.byted.broadcast.lite")).bank_card_id, CharSequence.class, "com.byted.broadcast.lite"))) {
                        collection.add(obj2);
                    }
                }
                return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            }
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }

        public final boolean isAvailableBalance(CounterResponseBean checkoutResponseBean) {
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                return CJPayDyPaymentMethodUtils.INSTANCE.isAvailableBalance();
            }
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            ArrayList<String> arrayList = cJPayPayTypeItemInfo.paytype_info.pay_channels;
            l.b(arrayList, "payTypeItem.paytype_info.pay_channels");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str != null && str.hashCode() == -339185956 && str.equals("balance")) {
                    return l.a(cJPayPayTypeItemInfo.paytype_info.balance.status, "1");
                }
            }
            return false;
        }

        public final UserInfo getUserInfo(CounterResponseBean checkoutResponseBean) {
            UserInfo userInfo = ShareData.getCJPayPayTypeItemInfo().user_info;
            l.b(userInfo, "ShareData.getCJPayPayTypeItemInfo().user_info");
            return userInfo;
        }

        public final String getPromotionProcessInfo(CounterResponseBean checkoutResponseBean) {
            PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
            return cJPayPayTypeItemInfo.promotion_process != null ? String.valueOf(CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(cJPayPayTypeItemInfo.promotion_process, CJPayObject.class, "com.byted.broadcast.lite"))) : "";
        }

        public final boolean isShowBalance(CounterResponseBean checkoutResponseBean) {
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                return CJPayDyPaymentMethodUtils.INSTANCE.isShowBalance();
            }
            ArrayList<String> arrayList = ShareData.getCJPayPayTypeItemInfo().paytype_info.pay_channels;
            l.b(arrayList, "payType.paytype_info.pay_channels");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str != null && str.hashCode() == -339185956 && str.equals("balance")) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isAvailableBindCard(CounterResponseBean checkoutResponseBean) {
            if (checkoutResponseBean == null) {
                return false;
            }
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
                            return l.a(typeItems.paytype_item.paytype_info.quick_pay.enable_bind_card, "1");
                        }
                    }
                }
            }
            return false;
        }

        public final TypeItems getAliInfo(CounterResponseBean checkoutResponseBean) {
            if (checkoutResponseBean != null) {
                ArrayList<TypeItems> arrayList = checkoutResponseBean.data.paytype_items;
                l.b(arrayList, "it.data.paytype_items");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                    String str = typeItems.ptcode;
                    if (str != null && str.hashCode() == -1414960566 && str.equals("alipay")) {
                        l.b(typeItems, "item");
                        return typeItems;
                    }
                }
            }
            return new TypeItems();
        }

        public final String getMethods(CounterResponseBean checkoutResponseBean) {
            MultiPayTypeItems multiPayTypeItems;
            String valueOf = String.valueOf((checkoutResponseBean == null || (multiPayTypeItems = checkoutResponseBean.data) == null) ? null : multiPayTypeItems.sorted_ptcodes);
            if (valueOf != null) {
                int length = valueOf.length() - 1;
                if (valueOf == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                String substring = valueOf.substring(1, length);
                l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (substring != null) {
                    return substring;
                }
            }
            return "";
        }

        public final ArrayList<String> getMethodsList(CounterResponseBean checkoutResponseBean) {
            MultiPayTypeItems multiPayTypeItems;
            if (checkoutResponseBean == null || (multiPayTypeItems = checkoutResponseBean.data) == null) {
                return null;
            }
            return multiPayTypeItems.sorted_ptcodes;
        }

        public final boolean isInsufficiency(ShareData data) {
            if (data != null) {
                return data.isShowInsufficient;
            }
            return false;
        }

        public final ArrayList<PaymentMethodInfo> getConfirmInfoList(Context context, ArrayList<TypeItems> items, ArrayList<String> sortArray, String defaultPay) {
            Object obj;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(items, "items");
            l.d(sortArray, "sortArray");
            l.d(defaultPay, "defaultPay");
            ArrayList<PaymentMethodInfo> arrayList = new ArrayList<>();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(items, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                String str = typeItems.ptcode;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1414960566:
                            if (!str.equals("alipay")) {
                                break;
                            } else {
                                arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForAli(typeItems, defaultPay));
                                break;
                            }
                        case -951532658:
                            if (!str.equals("qrcode")) {
                                break;
                            } else {
                                arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForQrCode(typeItems, defaultPay));
                                break;
                            }
                        case 3809:
                            if (!str.equals("wx")) {
                                break;
                            } else {
                                arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForWx(typeItems, defaultPay));
                                break;
                            }
                        case 355422880:
                            if (str.equals(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY) && !CJPayCommonParamsBuildUtils.INSTANCE.isExcludeBalanceAndQuickPay(context2)) {
                                typeItems.paytype_item = ShareData.getCJPayPayTypeItemInfo();
                                ArrayList<String> arrayList2 = typeItems.paytype_item.paytype_info.pay_channels;
                                l.b(arrayList2, "it.paytype_item.paytype_info.pay_channels");
                                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                                while (it2.hasNext()) {
                                    String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                                    if (str2 != null) {
                                        int hashCode = str2.hashCode();
                                        if (hashCode != -1066391653) {
                                            if (hashCode == -339185956 && str2.equals("balance")) {
                                                Companion companion = CJPayPaymentMethodUtils.INSTANCE;
                                                PayTypeInfo payTypeInfo = typeItems.paytype_item.paytype_info;
                                                l.b(payTypeInfo, "it.paytype_item.paytype_info");
                                                arrayList.add(companion.createPaymentMethodForBalance(payTypeInfo, defaultPay));
                                            }
                                        } else if (str2.equals("quickpay")) {
                                            List<Card> cards = CJPayPaymentMethodUtils.INSTANCE.getCards(ShareData.checkoutResponseBean);
                                            if (!((Collection) ZeusTransformUtils.preCheckCast(cards, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                                                Card card = (Card) ZeusTransformUtils.preCheckCast(cards.get(0), Card.class, "com.byted.broadcast.lite");
                                                Companion companion2 = CJPayPaymentMethodUtils.INSTANCE;
                                                PayTypeInfo payTypeInfo2 = typeItems.paytype_item.paytype_info;
                                                l.b(payTypeInfo2, "it.paytype_item.paytype_info");
                                                arrayList.add(companion2.createPaymentMethodForQuickPay(payTypeInfo2, card, defaultPay));
                                            } else {
                                                Companion companion3 = CJPayPaymentMethodUtils.INSTANCE;
                                                PayTypeInfo payTypeInfo3 = typeItems.paytype_item.paytype_info;
                                                l.b(payTypeInfo3, "it.paytype_item.paytype_info");
                                                arrayList.add(companion3.createPaymentMethodForAddCard(payTypeInfo3, defaultPay));
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        case 882572822:
                            if (!str.equals("cmb_net")) {
                                break;
                            } else {
                                arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForCMB(typeItems, defaultPay));
                                break;
                            }
                    }
                }
            }
            if (sortArray.size() > 0) {
                ArrayList<PaymentMethodInfo> arrayList3 = new ArrayList<>();
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(sortArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite");
                    Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it4.hasNext()) {
                        PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it4.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                        if (l.a(str3, paymentMethodInfo.paymentType)) {
                            arrayList3.add(paymentMethodInfo);
                        }
                        if (l.a(str3, "quickpay") && l.a("addcard", paymentMethodInfo.paymentType)) {
                            arrayList3.add(paymentMethodInfo);
                        }
                    }
                }
                arrayList = arrayList3;
            }
            if (arrayList.size() > 0) {
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (it5.hasNext()) {
                        obj = it5.next();
                        if (((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")).isChecked) {
                        }
                    } else {
                        obj = null;
                    }
                }
                if (((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")) == null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(defaultPay, CharSequence.class, "com.byted.broadcast.lite"))) {
                    ((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(arrayList.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite")).isChecked = true;
                }
            }
            return arrayList;
        }

        public final ArrayList<PaymentMethodInfo> getMethodInfoList(Context context, ArrayList<TypeItems> items, ShareData shareData, ArrayList<String> sortArray, String defaultPay) {
            Object obj;
            PaymentMethodInfo paymentMethodInfo;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(items, "items");
            l.d(sortArray, "sortArray");
            l.d(defaultPay, "defaultPay");
            ArrayList<PaymentMethodInfo> arrayList = new ArrayList<>();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(items, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                String str = typeItems.ptcode;
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1414960566) {
                        if (hashCode != 3809) {
                            if (hashCode != 355422880) {
                                if (hashCode == 882572822 && str.equals("cmb_net")) {
                                    arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForCMB(typeItems, defaultPay));
                                }
                            } else if (str.equals(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY) && !CJPayCommonParamsBuildUtils.INSTANCE.isExcludeBalanceAndQuickPay(context2)) {
                                typeItems.paytype_item = ShareData.getCJPayPayTypeItemInfo();
                                ArrayList<String> arrayList2 = typeItems.paytype_item.paytype_info.pay_channels;
                                l.b(arrayList2, "it.paytype_item.paytype_info.pay_channels");
                                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                                while (it2.hasNext()) {
                                    String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                                    if (str2 != null) {
                                        int hashCode2 = str2.hashCode();
                                        if (hashCode2 != -1066391653) {
                                            if (hashCode2 == -339185956 && str2.equals("balance")) {
                                                Companion companion = CJPayPaymentMethodUtils.INSTANCE;
                                                PayTypeInfo payTypeInfo = typeItems.paytype_item.paytype_info;
                                                l.b(payTypeInfo, "it.paytype_item.paytype_info");
                                                arrayList.add(companion.createPaymentMethodForBalance(payTypeInfo, defaultPay));
                                            }
                                        } else if (str2.equals("quickpay")) {
                                            if (typeItems.paytype_item.paytype_info.quick_pay.cards.size() > 0) {
                                                ArrayList<Card> arrayList3 = typeItems.paytype_item.paytype_info.quick_pay.cards;
                                                l.b(arrayList3, "it.paytype_item.paytype_info.quick_pay.cards");
                                                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                                                while (it3.hasNext()) {
                                                    Card card = (Card) ZeusTransformUtils.preCheckCast(it3.next(), Card.class, "com.byted.broadcast.lite");
                                                    if (l.a(card.card_no, (shareData == null || (paymentMethodInfo = shareData.selectDetailMethodInfo) == null) ? null : paymentMethodInfo.card_no) == z) {
                                                        Companion companion2 = CJPayPaymentMethodUtils.INSTANCE;
                                                        PayTypeInfo payTypeInfo2 = typeItems.paytype_item.paytype_info;
                                                        l.b(payTypeInfo2, "it.paytype_item.paytype_info");
                                                        l.b(card, "card");
                                                        arrayList.add(companion2.createPaymentMethodForQuickPay(payTypeInfo2, card, defaultPay));
                                                    }
                                                    z = true;
                                                }
                                            } else {
                                                Companion companion3 = CJPayPaymentMethodUtils.INSTANCE;
                                                PayTypeInfo payTypeInfo3 = typeItems.paytype_item.paytype_info;
                                                l.b(payTypeInfo3, "it.paytype_item.paytype_info");
                                                arrayList.add(companion3.createPaymentMethodForAddCard(payTypeInfo3, defaultPay));
                                            }
                                        }
                                    }
                                    z = true;
                                }
                            }
                        } else if (str.equals("wx")) {
                            arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForWx(typeItems, defaultPay));
                        }
                    } else if (str.equals("alipay")) {
                        arrayList.add(CJPayPaymentMethodUtils.INSTANCE.createPaymentMethodForAli(typeItems, defaultPay));
                    }
                }
            }
            if (sortArray.size() > 0) {
                ArrayList<PaymentMethodInfo> arrayList4 = new ArrayList<>();
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(sortArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it4.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, "com.byted.broadcast.lite");
                    Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it5.hasNext()) {
                        PaymentMethodInfo paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it5.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
                        if (l.a(str3, paymentMethodInfo2.paymentType)) {
                            arrayList4.add(paymentMethodInfo2);
                        }
                        if (l.a(str3, "quickpay") && l.a("addcard", paymentMethodInfo2.paymentType)) {
                            arrayList4.add(paymentMethodInfo2);
                        }
                    }
                }
                arrayList = arrayList4;
            }
            if (arrayList.size() > 0) {
                Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it6.next();
                    if (((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(next, PaymentMethodInfo.class, "com.byted.broadcast.lite")).isChecked) {
                        obj = next;
                        break;
                    }
                }
                if (((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")) == null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(defaultPay, CharSequence.class, "com.byted.broadcast.lite"))) {
                    ((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(arrayList.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite")).isChecked = true;
                }
            }
            return arrayList;
        }

        public final PaymentMethodInfo createPaymentMethodForByteDance(TypeItems payTypeInfo, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.icon_url;
            if (payTypeInfo.status == 1) {
                paymentMethodInfo.status = "1";
            } else {
                paymentMethodInfo.status = "0";
            }
            paymentMethodInfo.title = payTypeInfo.title;
            paymentMethodInfo.sub_title = payTypeInfo.sub_title;
            paymentMethodInfo.sub_title_color = payTypeInfo.sub_title_color;
            paymentMethodInfo.mark = payTypeInfo.mark;
            paymentMethodInfo.mark_array = payTypeInfo.mark_array;
            PayTypeItemInfo payTypeItemInfo = payTypeInfo.paytype_item;
            paymentMethodInfo.retainInfo = payTypeItemInfo != null ? payTypeItemInfo.retain_info : null;
            paymentMethodInfo.card_no = CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY;
            paymentMethodInfo.isChecked = l.a(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY, selectMethod);
            paymentMethodInfo.paymentType = CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY;
            paymentMethodInfo.need_pwd = payTypeInfo.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForAli(TypeItems payTypeInfo, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.icon_url;
            if (payTypeInfo.status == 1) {
                paymentMethodInfo.status = "1";
            } else {
                paymentMethodInfo.status = "0";
            }
            paymentMethodInfo.title = payTypeInfo.title;
            paymentMethodInfo.sub_title = payTypeInfo.sub_title;
            paymentMethodInfo.sub_title_color = payTypeInfo.sub_title_color;
            paymentMethodInfo.mark = payTypeInfo.mark;
            paymentMethodInfo.card_no = "alipay";
            paymentMethodInfo.isChecked = l.a("alipay", selectMethod);
            paymentMethodInfo.paymentType = "alipay";
            paymentMethodInfo.need_pwd = payTypeInfo.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForWx(TypeItems payTypeInfo, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.icon_url;
            if (payTypeInfo.status == 1) {
                paymentMethodInfo.status = "1";
            } else {
                paymentMethodInfo.status = "0";
            }
            paymentMethodInfo.title = payTypeInfo.title;
            paymentMethodInfo.sub_title = payTypeInfo.sub_title;
            paymentMethodInfo.sub_title_color = payTypeInfo.sub_title_color;
            paymentMethodInfo.mark = payTypeInfo.mark;
            paymentMethodInfo.card_no = "wx";
            paymentMethodInfo.isChecked = l.a("wx", selectMethod);
            paymentMethodInfo.paymentType = "wx";
            paymentMethodInfo.need_pwd = payTypeInfo.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForMoreMethod(Context context) {
            Resources resources;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.status = "1";
            paymentMethodInfo.title = (context2 == null || (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null) ? null : resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_more_pay_method, "string", "cj_pay_more_pay_method"));
            paymentMethodInfo.card_no = CJPayConstant.TT_CJ_PAY_KEY_FOR_MORE_PAY_METHOD;
            paymentMethodInfo.isChecked = false;
            paymentMethodInfo.paymentType = CJPayConstant.TT_CJ_PAY_KEY_FOR_MORE_PAY_METHOD;
            paymentMethodInfo.need_pwd = "0";
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForQrCode(TypeItems payTypeInfo, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.icon_url;
            if (payTypeInfo.status == 1) {
                paymentMethodInfo.status = "1";
            } else {
                paymentMethodInfo.status = "0";
            }
            paymentMethodInfo.title = payTypeInfo.title;
            paymentMethodInfo.sub_title = payTypeInfo.sub_title;
            paymentMethodInfo.sub_title_color = payTypeInfo.sub_title_color;
            paymentMethodInfo.mark = payTypeInfo.mark;
            paymentMethodInfo.card_no = "qrcode";
            paymentMethodInfo.isChecked = l.a("qrcode", selectMethod);
            paymentMethodInfo.paymentType = "qrcode";
            paymentMethodInfo.need_pwd = payTypeInfo.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForCMB(TypeItems payTypeInfo, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.icon_url;
            if (payTypeInfo.status == 1) {
                paymentMethodInfo.status = "1";
            } else {
                paymentMethodInfo.status = "0";
            }
            paymentMethodInfo.title = payTypeInfo.title;
            paymentMethodInfo.sub_title = payTypeInfo.sub_title;
            paymentMethodInfo.sub_title_color = payTypeInfo.sub_title_color;
            paymentMethodInfo.mark = payTypeInfo.mark;
            paymentMethodInfo.card_no = "cmb_net";
            paymentMethodInfo.isChecked = l.a("cmb_net", selectMethod);
            paymentMethodInfo.paymentType = "cmb_net";
            paymentMethodInfo.need_pwd = payTypeInfo.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.tt_mark = "";
            paymentMethodInfo.tt_title = "";
            paymentMethodInfo.tt_sub_title = "";
            paymentMethodInfo.tt_icon_url = "";
            return paymentMethodInfo;
        }

        private final PaymentMethodInfo createPaymentMethodForBalance(PayTypeInfo payTypeInfo, String selectMethod) {
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = payTypeInfo.balance.icon_url;
            paymentMethodInfo.status = payTypeInfo.balance.status;
            paymentMethodInfo.title = payTypeInfo.balance.title;
            paymentMethodInfo.sub_title = payTypeInfo.balance.sub_title;
            paymentMethodInfo.sub_title_icon = "";
            paymentMethodInfo.mark = payTypeInfo.balance.mark;
            paymentMethodInfo.card_no = "balance";
            paymentMethodInfo.isChecked = l.a("balance", selectMethod);
            paymentMethodInfo.paymentType = "balance";
            paymentMethodInfo.need_pwd = payTypeInfo.balance.need_pwd;
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = payTypeInfo.balance.mobile_mask;
            paymentMethodInfo.tt_mark = payTypeInfo.balance.tt_mark;
            paymentMethodInfo.tt_title = payTypeInfo.balance.tt_title;
            paymentMethodInfo.tt_sub_title = payTypeInfo.balance.tt_sub_title;
            paymentMethodInfo.tt_icon_url = payTypeInfo.balance.tt_icon_url;
            paymentMethodInfo.identity_verify_way = payTypeInfo.balance.identity_verify_way;
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForQuickPay(PayTypeInfo payTypeInfo, Card card, String selectMethod) {
            l.d(payTypeInfo, "payTypeInfo");
            l.d(card, "card");
            l.d(selectMethod, "selectMethod");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = card.icon_url;
            paymentMethodInfo.bank_card_id = card.bank_card_id;
            paymentMethodInfo.card_level = card.card_level;
            paymentMethodInfo.status = card.status;
            paymentMethodInfo.title = "";
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.front_bank_code_name, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.title = paymentMethodInfo.title + card.front_bank_code_name;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.card_type_name, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.title = paymentMethodInfo.title + card.card_type_name;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.card_no_mask, CharSequence.class, "com.byted.broadcast.lite")) && card.card_no_mask.length() > 3) {
                String str = paymentMethodInfo.title;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("(");
                String str2 = card.card_no_mask;
                l.b(str2, "card.card_no_mask");
                int length = card.card_no_mask.length() - 4;
                int length2 = card.card_no_mask.length();
                if (str2 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                String substring = str2.substring(length, length2);
                l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb.append(substring);
                sb.append(")");
                paymentMethodInfo.title = sb.toString();
            }
            paymentMethodInfo.sub_title = card.msg;
            paymentMethodInfo.card_no = card.card_no;
            paymentMethodInfo.isChecked = l.a("quickpay", selectMethod);
            paymentMethodInfo.paymentType = "quickpay";
            paymentMethodInfo.need_pwd = card.need_pwd;
            paymentMethodInfo.need_send_sms = card.need_send_sms;
            paymentMethodInfo.mobile_mask = card.mobile_mask;
            paymentMethodInfo.tt_title = payTypeInfo.quick_pay.title;
            paymentMethodInfo.tt_mark = payTypeInfo.quick_pay.mark;
            paymentMethodInfo.tt_sub_title = payTypeInfo.quick_pay.sub_title;
            paymentMethodInfo.tt_icon_url = payTypeInfo.quick_pay.icon_url;
            paymentMethodInfo.is_hide_cards = payTypeInfo.quick_pay.is_hide_cards;
            paymentMethodInfo.sub_title_icon = "";
            if (2 == card.card_level) {
                paymentMethodInfo.mark = card.mark;
            } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.mark, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.mark = card.mark;
            }
            paymentMethodInfo.card = card;
            paymentMethodInfo.user_agreement.clear();
            paymentMethodInfo.user_agreement.addAll((Collection) ZeusTransformUtils.preCheckCast(card.user_agreement, Collection.class, "com.byted.broadcast.lite"));
            paymentMethodInfo.front_bank_code_name = card.front_bank_code_name;
            paymentMethodInfo.card_no_mask = card.card_no_mask;
            paymentMethodInfo.voucher_info = card.voucher_info;
            paymentMethodInfo.identity_verify_way = card.identity_verify_way;
            return paymentMethodInfo;
        }

        private final PaymentMethodInfo createPaymentMethodForAddCard(PayTypeInfo payTypeInfo, String selectMethod) {
            Resources resources;
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = "";
            paymentMethodInfo.status = "1";
            Context context = CJPayHostInfo.applicationContext;
            paymentMethodInfo.title = (context == null || (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null) ? null : resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_add_bank_card, "string", "cj_pay_add_bank_card"));
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(payTypeInfo.quick_pay.discount_bind_card_msg, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.sub_title = payTypeInfo.quick_pay.discount_bind_card_msg;
            }
            paymentMethodInfo.mark = "";
            paymentMethodInfo.card_no = "addcard";
            paymentMethodInfo.isChecked = l.a("addcard", selectMethod) || l.a("quickpay", selectMethod);
            paymentMethodInfo.paymentType = "addcard";
            paymentMethodInfo.need_pwd = "";
            paymentMethodInfo.need_send_sms = "";
            paymentMethodInfo.mobile_mask = "";
            paymentMethodInfo.is_hide_merge_guide_section = false;
            paymentMethodInfo.tt_mark = payTypeInfo.quick_pay.mark;
            paymentMethodInfo.tt_title = payTypeInfo.quick_pay.title;
            paymentMethodInfo.tt_sub_title = payTypeInfo.quick_pay.sub_title;
            paymentMethodInfo.tt_icon_url = payTypeInfo.quick_pay.icon_url;
            paymentMethodInfo.is_hide_cards = payTypeInfo.quick_pay.is_hide_cards;
            paymentMethodInfo.voucher_info = payTypeInfo.quick_pay.promotion_info.voucher_info;
            paymentMethodInfo.voucher_info.vouchers_label = payTypeInfo.quick_pay.promotion_info.card_label;
            return paymentMethodInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x012a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo createCardMethodForQuickPay(com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo r8, com.android.ttcjpaysdk.integrated.counter.data.Card r9, com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r10) {
            /*
                Method dump skipped, instructions count: 357
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils.Companion.createCardMethodForQuickPay(com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo, com.android.ttcjpaysdk.integrated.counter.data.Card, com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo):com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo");
        }

        public final PaymentMethodInfo createCardMethodForAddNormalCard(PayTypeInfo payTypeInfo) {
            Resources resources;
            l.d(payTypeInfo, "payTypeInfo");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = "";
            paymentMethodInfo.status = "1";
            Context context = CJPayHostInfo.applicationContext;
            paymentMethodInfo.title = (context == null || (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null) ? null : resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_add_bank_card, "string", "cj_pay_add_bank_card"));
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(payTypeInfo.quick_pay.discount_bind_card_msg, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.sub_title = payTypeInfo.quick_pay.discount_bind_card_msg;
            }
            paymentMethodInfo.isChecked = false;
            paymentMethodInfo.paymentType = CJPayConstant.TT_CJ_PAY_KEY_FOR_ADD_NORMAL_BANK_CARD;
            paymentMethodInfo.voucher_info = payTypeInfo.quick_pay.promotion_info.plat_voucher_info;
            return paymentMethodInfo;
        }

        public final PaymentMethodInfo createPaymentMethodForAddSpecificCard(Card card) {
            l.d(card, "card");
            PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
            paymentMethodInfo.icon_url = card.icon_url;
            paymentMethodInfo.status = card.status;
            paymentMethodInfo.title = "";
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.front_bank_code_name, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.title = paymentMethodInfo.title + card.front_bank_code_name;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(card.card_type_name, CharSequence.class, "com.byted.broadcast.lite"))) {
                paymentMethodInfo.title = paymentMethodInfo.title + card.card_type_name;
            }
            paymentMethodInfo.sub_title = card.msg;
            paymentMethodInfo.isChecked = false;
            paymentMethodInfo.paymentType = CJPayConstant.TT_CJ_PAY_KEY_FOR_ADD_SPECIFIC_BANK_CARD;
            paymentMethodInfo.card = card;
            paymentMethodInfo.voucher_info = card.voucher_info;
            return paymentMethodInfo;
        }

        public final boolean getIsInsufficient(String cardNo) {
            ArrayList<String> arrayList = ShareData.insufficientCardIds;
            return arrayList != null && arrayList.contains(cardNo);
        }

        public final boolean getCombineIsInsufficient(String cardNo) {
            ArrayList<String> arrayList = ShareData.combineInsufficientCardIds;
            return arrayList != null && arrayList.contains(cardNo);
        }

        public final void addCardInsufficientList(String cardNo) {
            ArrayList<String> arrayList;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cardNo, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            if (ShareData.insufficientCardIds == null) {
                ShareData.insufficientCardIds = new ArrayList<>();
            }
            if (ShareData.insufficientCardIds.contains(cardNo) || (arrayList = ShareData.insufficientCardIds) == null) {
                return;
            }
            arrayList.add(0, cardNo);
        }

        public final void addCombineCardInsufficientList(String cardNo) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cardNo, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            if (ShareData.combineInsufficientCardIds == null) {
                ShareData.combineInsufficientCardIds = new ArrayList<>();
            }
            ArrayList<String> arrayList = ShareData.combineInsufficientCardIds;
            if (arrayList != null) {
                arrayList.add(0, cardNo);
            }
        }

        public final boolean isNeedCollapseCashDesk() {
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            l.b(counterResponseBean, "ShareData.checkoutResponseBean");
            return counterResponseBean.getPayItemsShowNum() > 0;
        }

        public final boolean isEnable(PaymentMethodInfo info) {
            l.d(info, "info");
            return info.isCardAvailable() && !CJPayPaymentMethodUtils.INSTANCE.getIsInsufficient(info.card_no);
        }

        public final boolean isCombineEnable(PaymentMethodInfo info) {
            l.d(info, "info");
            return info.isCardAvailable() && !CJPayPaymentMethodUtils.INSTANCE.getCombineIsInsufficient(info.card_no);
        }

        public final boolean hasVoucher(CounterResponseBean inCheckoutResponseBean) {
            Object obj;
            ArrayList<Card> arrayList;
            PayTypeInfo payTypeInfo;
            SubPayTypeSumInfo subPayTypeSumInfo;
            ArrayList<SubPayTypeInfo> arrayList2;
            PayTypeData payTypeData;
            VoucherInfo voucherInfo;
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo != null && (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) != null && (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) != null && (arrayList2 = subPayTypeSumInfo.sub_pay_type_info_list) != null) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(it.next(), SubPayTypeInfo.class, "com.byted.broadcast.lite");
                        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((subPayTypeInfo == null || (payTypeData = subPayTypeInfo.pay_type_data) == null || (voucherInfo = payTypeData.voucher_info) == null) ? null : voucherInfo.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                            return true;
                        }
                    }
                }
                return false;
            }
            if (inCheckoutResponseBean == null) {
                return false;
            }
            ArrayList<TypeItems> arrayList3 = inCheckoutResponseBean.data.paytype_items;
            l.b(arrayList3, "inCheckoutResponseBean.data.paytype_items");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (l.a(((TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite")).ptcode, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
            TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(obj, TypeItems.class, "com.byted.broadcast.lite");
            if (typeItems != null && (arrayList = typeItems.paytype_item.paytype_info.quick_pay.cards) != null) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    VoucherInfo voucherInfo2 = ((Card) ZeusTransformUtils.preCheckCast(it3.next(), Card.class, "com.byted.broadcast.lite")).voucher_info;
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(voucherInfo2 != null ? voucherInfo2.vouchers_label : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
