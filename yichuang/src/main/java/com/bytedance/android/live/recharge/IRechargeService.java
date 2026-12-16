package com.bytedance.android.live.recharge;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.recharge.api.ICashExchangeDelegate;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.api.c;
import com.bytedance.android.live.recharge.model.ExchangeType;
import java.util.List;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IRechargeService extends IService {
    public static final String KEY_BUNDLE_BANNER_URL = "key_bundle_banner_url";
    public static final String KEY_BUNDLE_CHARGE_STYLE = "key_bundle_charge_style";
    public static final String KEY_BUNDLE_CHARGE_TYPE = "key_bundle_charge_type";
    public static final String KEY_BUNDLE_FIRST_CHARGE_INFO = "key_bundle_first_charge_info";
    public static final String KEY_BUNDLE_IS_ANCHOR = "key_bundle_is_anchor";
    public static final String KEY_BUNDLE_ORIENTATION = "key_bundle_orientation";
    public static final String KEY_BUNDLE_REQUEST_PAGE = "KEY_REQUEST_PAGE";
    public static final String KEY_BUNDLE_ROOM_ID = "key_bundle_room_id";

    ICashExchangeDelegate getCashExchangeDelegate(View view, List<View> list, TextView textView, Function1<Integer, ab> function1);

    DialogFragment getCashExchangeFragment(Context context, Bundle bundle);

    ICashExchangeWidget getCashExchangeWidget();

    IDiamondExchangeWidget getDiamondExchangeWidget();

    DialogFragment getFirstChargeDealFragment(Context context, Bundle bundle);

    DialogFragment getPeriodPackageFragment(Context context, Bundle bundle);

    c rechargeCenter();

    void showExchangeDialogWithCallBack(Context context, ExchangeType exchangeType, ImageModel imageModel, long j, IExchangeResultListener iExchangeResultListener);
}
