package com.bytedance.android.livesdkapi.depend.drawsomething;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveGuessDrawPanelController {
    void hideDrawingPanel();

    void onParseFail(Throwable th);

    void showDrawingPanel(View view);
}
