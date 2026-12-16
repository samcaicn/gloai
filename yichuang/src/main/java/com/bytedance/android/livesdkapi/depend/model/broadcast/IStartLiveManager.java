package com.bytedance.android.livesdkapi.depend.model.broadcast;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IStartLiveManager {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IOnStartClickListener {
        void onStartClicked();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IStartLiveListener {
        void onStartLive();
    }

    void onStartClick();

    void onStarted();

    void registerPreStartLiveListener(IOnStartClickListener iOnStartClickListener);

    void registerStartLiveListener(IStartLiveListener iStartLiveListener);

    void removePreStartLiveListener(IOnStartClickListener iOnStartClickListener);

    void removeStartLiveListener(IStartLiveListener iStartLiveListener);
}
