package com.bytedance.android.livesdkapi.ws;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface LiveWsBridge {
    int getWsChannelId();

    boolean isConnected();

    void sendMessage(LiveWsMessage liveWsMessage, OnLiveWsMessageSendListener onLiveWsMessageSendListener);

    void unregisterChannel();
}
