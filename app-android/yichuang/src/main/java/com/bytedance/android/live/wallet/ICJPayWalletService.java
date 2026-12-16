package com.bytedance.android.live.wallet;

import android.app.Activity;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ICJPayWalletService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
    }

    void authAlipay(Activity activity, String str, boolean z, a aVar);

    void openCJWithdrawCacheDesk(Context context, String str, String str2, String str3, String str4);

    void openH5CashDesk(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, int i, boolean z, String str2, b bVar);

    void openH5ModalView(Context context, String str, int i, boolean z, String str2, int i2);

    void preLoadCheckoutCounterDataForH5(Context context, String str, String str2, String str3, String str4);

    void setCJStatisticCallback();

    void startCJBackgroundTask(Context context);
}
