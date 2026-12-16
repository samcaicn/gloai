package com.bytedance.android.live.base.api;

import android.app.Dialog;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOuterBroadcastDialog {
    void beginBroadcast(JSONObject jSONObject);

    void destroy();

    void showContinueBroadcastDialog(Callback<Boolean, Object> callback);

    void showJumpDouyinDialog(int i, Callback<Boolean, Object> callback);

    void showPrePrivacyDialog(Callback<Boolean, Object> callback);

    Dialog showPreSettingsDialog(JSONObject jSONObject);
}
