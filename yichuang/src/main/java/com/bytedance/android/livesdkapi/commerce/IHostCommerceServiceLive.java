package com.bytedance.android.livesdkapi.commerce;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.commerce.base.IBaseHostCommerceService;
import com.bytedance.android.livesdkapi.commerce.param.ICommerceBehaviorLoadHandler;
import com.bytedance.android.livesdkapi.commerce.param.ICommerceLiveRoomProvider;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IHostCommerceServiceLive extends IService, IBaseHostCommerceService {
    void callInjection();

    void chooseCategory(String str, String str2);

    void onEnterCommerceLiveRoomSuccess(Fragment fragment, String str, String str2, ICommerceLiveRoomProvider iCommerceLiveRoomProvider);

    void onToolbarCommerceBehaviorLoad(ICommerceBehaviorLoadHandler iCommerceBehaviorLoadHandler, ViewModel viewModel);

    void onWebViewDismiss();

    void sendMessage(JSONObject jSONObject, Function1<JSONObject, ab> function1);

    boolean shouldBlockEndSession(Activity activity, boolean z);

    boolean showEnterRoomTicketExpandDialog(boolean z);

    boolean showExitRoomTicketExpandDialog(boolean z, Runnable runnable);

    DialogFragment showLiveFlashFragment(Context context, Bundle bundle);

    Fragment showLivePromotionListFragment(Context context, JSONObject jSONObject);

    void switchFlashConfig(boolean z);

    void updatePromotionList();
}
