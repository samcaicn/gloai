package com.ss.android.videoshop.controller;

import android.util.SparseArray;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AsyncVideoMsg.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum a {
    PLAY(101),
    PAUSE(102),
    RELEASE(103),
    SEEK(104),
    UPDATE_PROGRESS(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SHORT_SEEK),
    VIDEO_SIZE_CHANGED(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CHECK_INFO),
    INIT_PLAY(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHECK_INFO),
    PLAY_START(MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_CODE),
    FETCH_VIDEO_MODEL(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID),
    PREPARE(MediaPlayer.MEDIA_PLAYER_OPTION_DRM_TYPE),
    PREPARED(207),
    RENDER_START(208),
    VIDEO_PLAY(209),
    VIDEO_PAUSE(210),
    PLAYBACK_STATE_CHANGED(211),
    LOAD_STATE_CHANGED(212),
    BUFFER_START(213),
    BUFFER_COUNT(IVideoLayerCommand.VIDEO_HOST_CMD_REPLAY),
    BUFFERING_UPDATE(215),
    BUFFER_END(216),
    STREAM_CHANGED(IVideoLayerCommand.VIDEO_HOST_CMD_PLAY_SPEED_CHANGE),
    VIDEO_PRE_COMPLETED(IVideoLayerCommand.VIDEO_HOST_CMD_MUTE),
    VIDEO_COMPLETED(IVideoLayerCommand.VIDEO_HOST_CMD_ENGINE_OPTION),
    VIDEO_PRE_RELEASE(220),
    VIDEO_RELEASED(221),
    ERROR(222),
    RESOLUTION_CHANGED(223),
    PRE_FULLSCREEN(MediaPlayer.MEDIA_PLAYER_OPTION_CLOCK_RESUME_RESET_EOF),
    FULLSCREEN(225),
    INTERCEPT_FULLSCREEN(226),
    EXEC_COMMAND(227),
    VIDEO_STATUS_EXCEPTION(228),
    PRE_VIDEO_SEEK(229),
    SEEK_START(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT),
    SEEK_COMPLETE(MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR),
    RENDER_SEEK_COMPLETE(232),
    REPLAY(233),
    RETRY(234),
    STREAM_BITRATE_CHANGED(235),
    UPDATE_VIDEO_SIZE(301),
    VIDEO_THREAD_QUIT(302);

    private static SparseArray<a> Q = new SparseArray<>();
    private int P;

    public static a valueOf(String str) {
        return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
    }

    a(int i) {
        this.P = i;
    }

    public int a() {
        b();
        return this.P;
    }

    private static void b() {
        if (Q.size() <= 0) {
            for (a aVar : values()) {
                Q.put(aVar.P, aVar);
            }
        }
    }

    public static a a(int i) {
        b();
        return (a) ZeusTransformUtils.preCheckCast(Q.get(i), a.class, "com.byted.broadcast.lite");
    }
}
