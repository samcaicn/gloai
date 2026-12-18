package com.bytedance.android.live.wallet;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livesdkapi.LiveActivityProxy;
import com.bytedance.android.livesdkapi.depend.live.ILiveWalletService;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IWalletService extends ICJPayWalletService, IHostWallet, ILiveWalletService {
    public static final int CJ_PAY_DIALOG = 2;
    public static final int CJ_TYPE = 1;
    public static final int CODE_VERIFY_CANCEL = 0;
    public static final int CODE_VERIFY_FAIL = 1;
    public static final int CODE_VERIFY_MINOR = 2;
    public static final int CODE_VERIFY_SUCCESS = 3;
    public static final int HOTSOON_TYPE = 0;
    public static final int JSB_PAY_DIALOG = 0;
    public static final String KEY_BUNDLE_4_MOC = "key_bundle_for_moc";
    public static final String KEY_BUNDLE_BANNER_URL = "key_bundle_banner_url";
    public static final String KEY_BUNDLE_CHARGE_REASON = "KEY_CHARGE_REASON";
    public static final String KEY_BUNDLE_CHARGE_STYLE = "key_bundle_charge_style";
    public static final String KEY_BUNDLE_CHARGE_TYPE = "key_bundle_charge_type";
    public static final String KEY_BUNDLE_CLICK_TYPE = "key_bundle_click_type";
    public static final String KEY_BUNDLE_FIRST_CHARGE_INFO = "key_bundle_first_charge_info";
    public static final String KEY_BUNDLE_FLAME_FROM = "flame_from";
    public static final String KEY_BUNDLE_IS_ANCHOR = "key_bundle_is_anchor";
    public static final String KEY_BUNDLE_ORIENTATION = "key_bundle_orientation";
    public static final String KEY_BUNDLE_REQUEST_PAGE = "KEY_REQUEST_PAGE";
    public static final String KEY_BUNDLE_ROOM_ID = "key_bundle_room_id";
    public static final String KEY_VERIFY_RESULT = "key_verify_result";
    public static final String SERVICE_RECHARGE_WEBVIEW_LOAD = "ttlive_charge_open_fe";
    public static final String SERVICE_RECHARGE_WEBVIEW_LOAD_DETAIL = "ttlive_charge_open_fe_detail";
    public static final String SETTING_VCD_COIN_MARK = "vcd_coin_mark";
    public static final String SETTING_VCD_POINT_MARK = "vcd_point_mark";
    public static final String SETTING_VCD_SHORT_COIN_MARK = "vcd_short_coin_mark";
    public static final String SHOW_FROM_RED_PACKET = "red_packet";
    public static final int VERIFY_FACE_DETECT = 2;
    public static final int VERIFY_REAL_NAME = 1;
    public static final int WEBCAST_H5_TYPE = 3;
    public static final int WEBCAST_PAY_DIALOG = 1;
    public static final int WEBCAST_TYPE = 2;
    public static final String WITHDRAW_ANTISPAM = "faceRecognize";
    public static final String WITHDRAW_CERTIFICATION = "verify";
    public static final String WITHDRAW_MOBILE = "bindPhone";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface PayDialogType {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
    }

    void createOrderAndPay(Activity activity, com.bytedance.android.live.wallet.a aVar, c cVar);

    com.bytedance.android.live.wallet.b_.a.a getBasePayPresenter(Activity activity, com.bytedance.android.live.wallet.a_.a aVar, String str, String str2, int i, com.bytedance.android.live.wallet.b_.b.a aVar2);

    Dialog getConsumeDialog(Activity activity, Bundle bundle, JSONObject jSONObject, a aVar, String str);

    Dialog getConsumeDialog(Activity activity, Bundle bundle, JSONObject jSONObject, a aVar, String str, long j);

    DialogFragment getFirstChargeDealFragment(Context context, Bundle bundle);

    LiveActivityProxy getLiveBillingActivityProxy(FragmentActivity fragmentActivity);

    Dialog getPayDialog(Context context, int i, Bundle bundle, ChargeDeal chargeDeal);

    int getRechargeType();

    Observable<d<FirstChargeCheck>> isFirstCharge();

    Observable<d<FirstChargeCheck>> isFirstCharge(String str);

    @Deprecated
    int isFirstConsume(h hVar);

    void minorIntercept(Activity activity, int i, String str, RequestError requestError, b bVar);

    void openWallet(Activity activity);

    DialogFragment showRechargeDialog(FragmentActivity fragmentActivity, Bundle bundle, com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.live.wallet.c cVar);

    com.bytedance.android.live.wallet.b walletCenter();
}
