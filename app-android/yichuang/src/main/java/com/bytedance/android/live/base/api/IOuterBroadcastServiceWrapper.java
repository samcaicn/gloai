package com.bytedance.android.live.base.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOuterBroadcastServiceWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IOuterBroadcastService";

    Object callExpandMethod(String str, Object... objArr);

    ILiveOuterBroadcastViewWrapper createBroadcastView(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper);

    void exitView();

    IOuterBroadcastDialog getBroadcastDialog(Activity activity, boolean z, IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback);

    IBroadcastLocationViewWrapper getBroadcastLocationView();

    void initBroadcastLocationView(Activity activity, Bundle bundle);

    void onAnotherDeviceStartBroadcast();

    void onCreateConfig(JSONObject jSONObject);

    void onCreateViewConfig(JSONObject jSONObject);

    void showBroadcastView();

    void showBroadcastViewBg(Boolean bool);

    void startBroadcast(Context context, IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper);
}
