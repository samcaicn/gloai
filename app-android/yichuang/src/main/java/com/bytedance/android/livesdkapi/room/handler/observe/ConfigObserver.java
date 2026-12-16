package com.bytedance.android.livesdkapi.room.handler.observe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ConfigObserver<Config, Result> {
    Config getConfig();

    void onChanged(Result result);
}
