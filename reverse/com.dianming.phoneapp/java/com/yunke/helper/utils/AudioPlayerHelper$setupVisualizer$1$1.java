package com.yunke.helper.utils;
public final class AudioPlayerHelper$setupVisualizer$1$1 implements android.media.audiofx.Visualizer$OnDataCaptureListener {
    final synthetic com.yunke.helper.utils.AudioPlayerHelper a;

    AudioPlayerHelper$setupVisualizer$1$1(com.yunke.helper.utils.AudioPlayerHelper p1)
    {
        this.a = p1;
        return;
    }

    public void onFftDataCapture(android.media.audiofx.Visualizer p1, byte[] p2, int p3)
    {
        return;
    }

    public void onWaveFormDataCapture(android.media.audiofx.Visualizer p1, byte[] p2, int p3)
    {
        if (p2 != null) {
            kotlin.jvm.functions.Function1 v1_0 = this.a;
            Float v2_1 = com.yunke.helper.utils.AudioPlayerHelper.e(v1_0, p2);
            kotlin.jvm.functions.Function1 v1_1 = com.yunke.helper.utils.AudioPlayerHelper.f(v1_0);
            if (v1_1 != null) {
                v1_1.invoke(Float.valueOf(v2_1));
            }
        }
        return;
    }
}
