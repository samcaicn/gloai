package com.ss.android.videoshop.command;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IVideoLayerCommand {
    public static final int INIT_VIDEO_HOST_CMD_CONFIG_SR_STRATEGY = 402;
    public static final int UPDATE_VIDEO_HOST_CMD_CONFIG_SR_STRATEGY = 403;
    public static final int VIDEO_HOST_CMD_ADJUST_VIDEO_VIEW_LAYOUT = 400;

    @Deprecated
    public static final int VIDEO_HOST_CMD_CLICK_PLAY = 215;
    public static final int VIDEO_HOST_CMD_CONFIG_RESOLUTION = 211;
    public static final int VIDEO_HOST_CMD_CONFIG_RESOLUTION_BY_QUALITY = 222;
    public static final int VIDEO_HOST_CMD_ENGINE_OPTION = 219;
    public static final int VIDEO_HOST_CMD_ENTER_FULLSCREEN = 103;
    public static final int VIDEO_HOST_CMD_EXIT_FULLSCREEN = 104;
    public static final int VIDEO_HOST_CMD_FULLSCREEN = 102;

    @Deprecated
    public static final int VIDEO_HOST_CMD_GOBACK = 101;
    public static final int VIDEO_HOST_CMD_KEEP_SCREEN = 221;

    @Deprecated
    public static final int VIDEO_HOST_CMD_LONG_VIDEO_RECOMMEND_CANCEL = 303;

    @Deprecated
    public static final int VIDEO_HOST_CMD_LONG_VIDEO_RECOMMEND_CLICK = 302;

    @Deprecated
    public static final int VIDEO_HOST_CMD_LONG_VIDEO_RECOMMEND_SHOW = 301;
    public static final int VIDEO_HOST_CMD_LOOP_CHANGE = 220;
    public static final int VIDEO_HOST_CMD_LUT_ADJUST = 401;
    public static final int VIDEO_HOST_CMD_MUTE = 218;

    @Deprecated
    public static final int VIDEO_HOST_CMD_NOFITY_FULLSCREEN = 105;
    public static final int VIDEO_HOST_CMD_PAUSE = 208;
    public static final int VIDEO_HOST_CMD_PLAY = 207;
    public static final int VIDEO_HOST_CMD_PLAY_SPEED_CHANGE = 217;
    public static final int VIDEO_HOST_CMD_REPLAY = 214;

    @Deprecated
    public static final int VIDEO_HOST_CMD_RETRY = 212;
    public static final int VIDEO_HOST_CMD_SEEK = 209;

    @Deprecated
    public static final int VIDEO_HOST_CMD_SEEK_START = 210;
    public static final int VIDEO_HOST_CMD_SET_PLAYBACK_PARAMS = 216;
    public static final int VIDEO_HOST_CMD_SET_VOLUME = 213;

    @Deprecated
    public static final int VIDEO_HOST_CMD_SHOW_CLARITY_LIST = 300;
    public static final int VIDEO_HOST_CMD_VIDEO_SR_CHANGE = 223;

    int getCommand();

    Object getParams();
}
