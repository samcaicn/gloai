package com.bytedance.android.livesdkapi.ws;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OnLiveWsMessageReceiveListener {
    void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject);

    void onReceiveMsg(LiveWsMessage liveWsMessage);
}
