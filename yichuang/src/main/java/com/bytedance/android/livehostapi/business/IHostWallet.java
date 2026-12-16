package com.bytedance.android.livehostapi.business;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.base.IBaseHostWallet;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.OrderInfo;
import com.bytedance.android.livesdkapi.host.PayChannel;
import com.bytedance.android.livesdkapi.model.Purchase;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostWallet extends IBaseHostWallet {
    public static final String KEY_BUNDLE_CHARGE_REASON = "KEY_CHARGE_REASON";
    public static final String KEY_BUNDLE_IS_ANCHOR = "key_bundle_is_anchor";
    public static final String KEY_BUNDLE_REQUEST_PAGE = "KEY_REQUEST_PAGE";
    public static final String KEY_BUNDLE_SOURCE = "key_bundle_source";
    public static final String SETTING_VCD_COIN_MARK = "vcd_coin_mark";
    public static final String SETTING_VCD_POINT_MARK = "vcd_point_mark";
    public static final String SETTING_VCD_SHORT_COIN_MARK = "vcd_short_coin_mark";
    public static final String SHOW_EXCHANGE_SCORE = "show_exchange_score";
    public static final String VIGO_FIRST_CHARGE_BOTTOM_RIGHT_ENTRANCE = "vigo_first_charge_bottom_right_entrance";
    public static final String VIGO_FIRST_CHARGE_DEAL_CLICK = "vigo_first_charge_deal_click";
    public static final String VIGO_FIRST_CHARGE_NOTICE_DIALOG_ENTRANCE = "vigo_first_charge_notice_dialog_entrance";
    public static final String WALLET_TAB_KEY = "wallet_tab_key";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface BillingClientProxy {
        void consumeAsync(String str, ConsumeResponseListener consumeResponseListener);

        void endConnection();

        int launchBillingFlow(Activity activity, String str);

        PurchasesResult queryPurchases();

        void querySkuDetailsAsync(List<String> list, SkuDetailsResponseListener skuDetailsResponseListener);

        void startConnection(BillingClientStateListener billingClientStateListener);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface BillingClientStateListener {
        void onBillingServiceDisconnected();

        void onBillingSetupFinished(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface BillingResponse {
        public static final int BILLING_UNAVAILABLE = 3;
        public static final int DEVELOPER_ERROR = 5;
        public static final int ERROR = 6;
        public static final int FEATURE_NOT_SUPPORTED = -2;
        public static final int ITEM_ALREADY_OWNED = 7;
        public static final int ITEM_NOT_OWNED = 8;
        public static final int ITEM_UNAVAILABLE = 4;
        public static final int OK = 0;
        public static final int SERVICE_DISCONNECTED = -1;
        public static final int SERVICE_UNAVAILABLE = 2;
        public static final int USER_CANCELED = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface ConsumeResponseListener {
        void onConsumeResponse(int i, String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IVerifyResult {
        void onVerifyError(Throwable th);

        void onVerifyResult(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IWalletPayResult {
        void onPayError(PayChannel payChannel, Throwable th);

        void onPayResult(PayChannel payChannel, String str, String str2, String str3);

        void onPayStart(PayChannel payChannel, OrderInfo orderInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface PurchasesResult {
        List<Purchase> getPurchasesList();

        int getResponseCode();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface PurchasesUpdatedListener {
        void onPurchasesUpdated(int i, List<Purchase> list);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface SkuDetailsResponseListener {
        void onSkuDetailsResponse(int i, List<ChargeDeal.HsSkuDetail> list);
    }

    BillingClientProxy getBillingClient(PurchasesUpdatedListener purchasesUpdatedListener);

    String getCJAppId();

    String getCJMerchantId();

    Map<String, String> getHostWalletSetting();

    void openBillingProxyActivity(Context context, Bundle bundle);

    void payWithAli(Activity activity, OrderInfo orderInfo, IWalletPayResult iWalletPayResult);

    void payWithWX(Context context, OrderInfo orderInfo, IWalletPayResult iWalletPayResult);

    void verifyWithAli(Activity activity, String str, IVerifyResult iVerifyResult);
}
