package com.ss.android.videoshop.b;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoInfoReadyEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class r extends d {
    private VideoRef a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(VideoRef videoRef) {
        super(MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_PROTOCOL_HANDLE);
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        this.a = videoRef2;
    }
}
