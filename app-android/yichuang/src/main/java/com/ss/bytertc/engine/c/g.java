package com.ss.bytertc.engine.c;

import android.util.Pair;
import com.ss.bytertc.engine.video.d;
import com.ss.ttm.player.MediaPlayer;

/* compiled from: RTCData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private com.ss.bytertc.engine.h[] a = new com.ss.bytertc.engine.h[1];
    private d.a b;

    /* compiled from: RTCData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a {
        private static final g a = new g();
    }

    public static g a() {
        return a.a;
    }

    public g() {
        com.ss.bytertc.engine.h hVar = new com.ss.bytertc.engine.h();
        hVar.a = new Pair<>(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK), Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL));
        hVar.b = 20;
        hVar.c = MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE;
        this.a[0] = hVar;
        this.b = d.a.ORIENTATION_MODE_ADAPTIVE;
    }

    public void a(d.a aVar) {
        this.b = aVar;
    }
}
