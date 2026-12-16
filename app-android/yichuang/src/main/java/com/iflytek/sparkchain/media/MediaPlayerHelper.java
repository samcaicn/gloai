package com.iflytek.sparkchain.media;

import android.content.Context;
import com.iflytek.sparkchain.media.player.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface MediaPlayerHelper {
    void init(Context context, c cVar);

    boolean isPlaying();

    void pause();

    void play();

    void release();

    void resume();

    void stop();
}
