package com.bytedance.android.livesdkapi.depend.websocket;

import com.bytedance.android.livesdkapi.depend.websocket.IWSMessage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IWSMessageListener<T extends IWSMessage> {
    void onMessage(T t);
}
