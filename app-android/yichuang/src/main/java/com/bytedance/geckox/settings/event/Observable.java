package com.bytedance.geckox.settings.event;

import com.bytedance.geckox.settings.model.GlobalConfigSettings;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface Observable {
    void notifyFinish();

    void notifyUpdate(GlobalConfigSettings globalConfigSettings);

    void onRequestError(int i, String str);

    void subscribe(Observer observer);

    void unSubscribe(Observer observer);
}
