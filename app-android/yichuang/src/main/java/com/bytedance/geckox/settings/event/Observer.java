package com.bytedance.geckox.settings.event;

import com.bytedance.geckox.settings.model.GlobalConfigSettings;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class Observer {
    public abstract void didFinish();

    public abstract void didUpdate(GlobalConfigSettings globalConfigSettings);

    public void onRequestError(int i, String str) {
    }
}
