package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep3$e implements com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 a;

    public LiveGreenStep3$e(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p1)
    {
        com.yunke.api.live.model.AudioSourceType v1_1;
        com.yunke.home.ui.liveStream.QuickLiveViewModel vtmp2 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.a).T();
        if (p1 != null) {
            v1_1 = com.yunke.api.live.model.AudioSourceType.BACK;
        } else {
            v1_1 = com.yunke.api.live.model.AudioSourceType.FRONT;
        }
        vtmp2.R0(v1_1);
        return;
    }
}
