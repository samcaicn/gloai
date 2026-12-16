package com.android.ttcjpaysdk.base.settings.utils;

import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.settings.bean.CJPayDegradeBean;
import com.android.ttcjpaysdk.base.settings.bean.DegradeResultBean;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CJPayDegradeUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/android/ttcjpaysdk/base/settings/utils/CJPayDegradeUtil;", "", "()V", "IS_BALANCE_RECHARGE_USE_H5", "", "getIS_BALANCE_RECHARGE_USE_H5", "()Ljava/lang/String;", "IS_BDPAY_USE_H5", "getIS_BDPAY_USE_H5", "IS_CARDLIST_USE_H5", "getIS_CARDLIST_USE_H5", "IS_PAY_USE_H5", "getIS_PAY_USE_H5", "IS_WITHDRAW_USE_H5", "getIS_WITHDRAW_USE_H5", "cjPayDegradeBean", "Lcom/android/ttcjpaysdk/base/settings/bean/CJPayDegradeBean;", "getCjPayDegradeBean", "()Lcom/android/ttcjpaysdk/base/settings/bean/CJPayDegradeBean;", "setCjPayDegradeBean", "(Lcom/android/ttcjpaysdk/base/settings/bean/CJPayDegradeBean;)V", "isNeedDegradeToH5", "Lcom/android/ttcjpaysdk/base/settings/bean/DegradeResultBean;", "merchantId", CJOuterPayManager.KEY_APP_ID, "biz", "base-settings_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayDegradeUtil {
    private static CJPayDegradeBean cjPayDegradeBean;
    public static final CJPayDegradeUtil INSTANCE = new CJPayDegradeUtil();
    private static final String IS_PAY_USE_H5 = IS_PAY_USE_H5;
    private static final String IS_PAY_USE_H5 = IS_PAY_USE_H5;
    private static final String IS_BDPAY_USE_H5 = IS_BDPAY_USE_H5;
    private static final String IS_BDPAY_USE_H5 = IS_BDPAY_USE_H5;
    private static final String IS_WITHDRAW_USE_H5 = IS_WITHDRAW_USE_H5;
    private static final String IS_WITHDRAW_USE_H5 = IS_WITHDRAW_USE_H5;
    private static final String IS_CARDLIST_USE_H5 = IS_CARDLIST_USE_H5;
    private static final String IS_CARDLIST_USE_H5 = IS_CARDLIST_USE_H5;
    private static final String IS_BALANCE_RECHARGE_USE_H5 = IS_BALANCE_RECHARGE_USE_H5;
    private static final String IS_BALANCE_RECHARGE_USE_H5 = IS_BALANCE_RECHARGE_USE_H5;

    private CJPayDegradeUtil() {
    }

    public final String getIS_PAY_USE_H5() {
        return IS_PAY_USE_H5;
    }

    public final String getIS_BDPAY_USE_H5() {
        return IS_BDPAY_USE_H5;
    }

    public final String getIS_WITHDRAW_USE_H5() {
        return IS_WITHDRAW_USE_H5;
    }

    public final String getIS_CARDLIST_USE_H5() {
        return IS_CARDLIST_USE_H5;
    }

    public final String getIS_BALANCE_RECHARGE_USE_H5() {
        return IS_BALANCE_RECHARGE_USE_H5;
    }

    public final CJPayDegradeBean getCjPayDegradeBean() {
        return cjPayDegradeBean;
    }

    public final void setCjPayDegradeBean(CJPayDegradeBean cJPayDegradeBean) {
        cjPayDegradeBean = cJPayDegradeBean;
    }

    public final DegradeResultBean isNeedDegradeToH5(String merchantId, String appId, String biz) {
        DegradeResultBean degradeResultBean = new DegradeResultBean();
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("cjpay_degrade");
        if (settingsInfo != null) {
            try {
                JSONArray jSONArray = new JSONArray(settingsInfo);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("degrade_infos", jSONArray);
                CJPayDegradeBean cJPayDegradeBean = (CJPayDegradeBean) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(jSONObject, CJPayDegradeBean.class), CJPayDegradeBean.class, "com.byted.broadcast.lite");
                cjPayDegradeBean = cJPayDegradeBean;
                if (cJPayDegradeBean != null) {
                    if (l.a(biz, IS_PAY_USE_H5)) {
                        Iterator<CJPayDegradeBean.MerchantMapping> it = cJPayDegradeBean.degrade_infos.iterator();
                        while (it.hasNext()) {
                            CJPayDegradeBean.MerchantMapping merchantMapping = (CJPayDegradeBean.MerchantMapping) ZeusTransformUtils.preCheckCast(it.next(), CJPayDegradeBean.MerchantMapping.class, "com.byted.broadcast.lite");
                            if (l.a(merchantId, merchantMapping.cjpay_merchant_id)) {
                                degradeResultBean.merchantId = merchantMapping.cjpay_merchant_id;
                                degradeResultBean.appId = merchantMapping.cjpay_app_id;
                                degradeResultBean.isNeedDegrade = merchantMapping.is_pay_use_h5;
                            }
                        }
                    } else if (l.a(biz, IS_CARDLIST_USE_H5)) {
                        Iterator<CJPayDegradeBean.MerchantMapping> it2 = cJPayDegradeBean.degrade_infos.iterator();
                        while (it2.hasNext()) {
                            CJPayDegradeBean.MerchantMapping merchantMapping2 = (CJPayDegradeBean.MerchantMapping) ZeusTransformUtils.preCheckCast(it2.next(), CJPayDegradeBean.MerchantMapping.class, "com.byted.broadcast.lite");
                            if (l.a(merchantId, merchantMapping2.bdpay_merchant_id)) {
                                degradeResultBean.merchantId = merchantId;
                                degradeResultBean.appId = appId;
                                degradeResultBean.isNeedDegrade = merchantMapping2.is_card_list_use_h5;
                            }
                        }
                    } else if (l.a(biz, IS_WITHDRAW_USE_H5)) {
                        Iterator<CJPayDegradeBean.MerchantMapping> it3 = cJPayDegradeBean.degrade_infos.iterator();
                        while (it3.hasNext()) {
                            CJPayDegradeBean.MerchantMapping merchantMapping3 = (CJPayDegradeBean.MerchantMapping) ZeusTransformUtils.preCheckCast(it3.next(), CJPayDegradeBean.MerchantMapping.class, "com.byted.broadcast.lite");
                            if (l.a(merchantId, merchantMapping3.bdpay_merchant_id) && merchantMapping3.is_balance_withdraw_use_h5) {
                                degradeResultBean.merchantId = merchantMapping3.cjpay_merchant_id;
                                degradeResultBean.appId = merchantMapping3.cjpay_app_id;
                                degradeResultBean.isNeedDegrade = merchantMapping3.is_balance_withdraw_use_h5;
                            }
                        }
                    } else if (l.a(biz, IS_BALANCE_RECHARGE_USE_H5)) {
                        Iterator<CJPayDegradeBean.MerchantMapping> it4 = cJPayDegradeBean.degrade_infos.iterator();
                        while (it4.hasNext()) {
                            CJPayDegradeBean.MerchantMapping merchantMapping4 = (CJPayDegradeBean.MerchantMapping) ZeusTransformUtils.preCheckCast(it4.next(), CJPayDegradeBean.MerchantMapping.class, "com.byted.broadcast.lite");
                            if (l.a(merchantId, merchantMapping4.bdpay_merchant_id) && merchantMapping4.is_balance_recharge_use_h5) {
                                degradeResultBean.merchantId = merchantMapping4.cjpay_merchant_id;
                                degradeResultBean.appId = merchantMapping4.cjpay_app_id;
                                degradeResultBean.isNeedDegrade = merchantMapping4.is_balance_recharge_use_h5;
                            }
                        }
                    } else if (l.a(biz, IS_BDPAY_USE_H5)) {
                        Iterator<CJPayDegradeBean.MerchantMapping> it5 = cJPayDegradeBean.degrade_infos.iterator();
                        while (it5.hasNext()) {
                            CJPayDegradeBean.MerchantMapping merchantMapping5 = (CJPayDegradeBean.MerchantMapping) ZeusTransformUtils.preCheckCast(it5.next(), CJPayDegradeBean.MerchantMapping.class, "com.byted.broadcast.lite");
                            if (l.a(merchantId, merchantMapping5.bdpay_merchant_id)) {
                                degradeResultBean.merchantId = merchantMapping5.bdpay_merchant_id;
                                degradeResultBean.appId = merchantMapping5.bdpay_app_id;
                                degradeResultBean.isNeedDegrade = merchantMapping5.is_bdpay_use_h5;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return degradeResultBean;
    }
}
