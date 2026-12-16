package com.bytedance.android.livesdkapi.depend.drawsomething;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveGuessDrawParser {
    void parseSeiData(String str);

    void start(Context context, int i, int i2, ILiveGuessDrawPanelController iLiveGuessDrawPanelController);

    void stop();
}
