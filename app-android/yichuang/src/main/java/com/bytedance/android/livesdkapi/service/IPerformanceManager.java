package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.performance.IStallCallback;
import java.util.Map;
import java.util.Set;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPerformanceManager extends IService {
    public static final String MODULE_ANCHOR_AUDIENCE_GAME = "anchor_audience_interaction";
    public static final String MODULE_AUDIO_ANIMATED_BG = "audio_animated_bg";
    public static final String MODULE_BARRAGE = "barrage";
    public static final String MODULE_BLINK = "blink";
    public static final String MODULE_DRAWING_BOARD = "drawing_board";
    public static final String MODULE_EFFECT_GAME = "effect_game";
    public static final String MODULE_FRIEND_ROOM_ANCHOR = "friend_room_anchor";
    public static final String MODULE_FRIEND_ROOM_GUEST = "friend_room_guest";
    public static final String MODULE_FRIEND_ROOM_KTV = "friend_room_ktv";
    public static final String MODULE_FRIEND_ROOM_WATCH = "friend_room_watch";
    public static final String MODULE_GIFT_EFFECT = "gift_effect";
    public static final String MODULE_GIFT_MP4 = "gift_mp4";
    public static final String MODULE_KTV = "ktv";
    public static final String MODULE_LINK_MIC = "link_mic";
    public static final String MODULE_LIVE_GAME_PLATFORM = "game_platform";
    public static final String MODULE_MULTI_AUDIO_KTV = "multi_audio_ktv";
    public static final String MODULE_STICKER = "sticker";
    public static final String MODULE_STREAM = "stream";
    public static final String SCENE_CLICK_BEAUTY = "beauty";
    public static final String SCENE_CLICK_CAMERA = "camera";
    public static final String SCENE_CLICK_CATEGORY_TAG = "tag";
    public static final String SCENE_CLICK_DOU_PLUS = "dou_plus";
    public static final String SCENE_CLICK_HASH_TAG = "challenge";
    public static final String SCENE_CLICK_STICKER = "sticker";
    public static final String SCENE_CREATE_FRIEND_ROOM = "create_friend_room";
    public static final String SCENE_CREATE_LIVE = "create_live";
    public static final String SCENE_CREATE_LIVE_PREVIEW = "create_live_preview";
    public static final String SCENE_ENTER_FRIEND_ROOM = "enter_friend_room";
    public static final String SCENE_FEED_DRAWER_SLIDE = "feed_drawer_slide";
    public static final String SCENE_FRIEND_ROOM_DIGG = "friend_room_digg";
    public static final String SCENE_FRIEND_ROOM_EMOJI = "friend_room_emoji";
    public static final String SCENE_FRIEND_ROOM_SWITCH_VIDEO = "friend_room_switch_video";
    public static final String SCENE_LIVE_GAME_PLATFORM = "live_gameplatform";
    public static final String SCENE_LIVE_PK = "live_pk";
    public static final String SCENE_RANK_SLIDE = "rank_slide";
    public static final String SCENE_RESIDENT = "resident";
    public static final String SCENE_SHOW_BARRAGE = "show_barrage";
    public static final String SCENE_SHOW_DIGG = "show_digg";
    public static final String SCENE_SHOW_EFFECT_GIFT = "show_effect_gift";
    public static final String SCENE_SHOW_VIDEO_GIFT = "show_video_gift";
    public static final String SCENE_UPLOAD_COVER_TAG = "upload_cover";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Battery {
        public static final String battery_current = "battery_current";
        public static final String battery_health = "battery_health";
        public static final String battery_level = "battery_level";
        public static final String battery_scale = "battery_scale";
        public static final String battery_state_android = "battery_state_android";
        public static final String battery_voltage = "battery_voltage";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CPU {
        public static final String cpu_rate = "cpu_rate";
        public static final String cpu_speed = "cpu_speed";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface GPU {
        public static final String gpu_usage = "gpu_usage";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Game {
        public static final String game_render_fps = "game_render_fps";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface MEM {
        public static final String mem_java_free = "mem_java_free";
        public static final String mem_java_lave = "mem_java_lave";
        public static final String mem_java_total = "mem_java_total";
        public static final String mem_java_used = "mem_java_used";
        public static final String mem_native_lave = "mem_native_lave";
        public static final String mem_pss_dalvik = "mem_pss_dalvik";
        public static final String mem_pss_native = "mem_pss_native";
        public static final String mem_pss_total = "mem_pss_total";
        public static final String mem_sum_code = "mem_sum_code";
        public static final String mem_sum_graphics = "mem_sum_graphics";
        public static final String mem_sum_java = "mem_sum_java";
        public static final String mem_sum_native = "mem_sum_native";
        public static final String mem_sum_other = "mem_sum_other";
        public static final String mem_sum_stack = "mem_sum_stack";
        public static final String mem_sum_system = "mem_sum_system";
        public static final String mem_vmsize = "mem_vmsize";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Module {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Net {
        public static final String net_quality = "net_quality";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Params {
        public static final String action_type = "action_type";
        public static final String anchor_id = "anchor_id";
        public static final String draw_room_count = "draw_room_count";
        public static final String enter_from_merge = "enter_from_merge";
        public static final String enter_method = "enter_method";
        public static final String is_anchor = "is_anchor";
        public static final String is_degraded = "is_degraded";
        public static final String is_live = "is_live";
        public static final String is_portrait = "is_portrait";
        public static final String live_os_version = "live_os_version";
        public static final String live_sdk_version = "live_sdk_version";
        public static final String modules = "modules";
        public static final String monitor_trigger = "monitor_trigger";
        public static final String room_audience_count = "room_audience_count";
        public static final String room_id = "room_id";
        public static final String room_stay_duration = "room_stay_duration";
        public static final String room_type = "room_type";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Scene {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Stall {
        public static final String fps = "fps";
        public static final String has_stall = "has_stall";
        public static final String stall_drop_frame = "stall_drop_frame";
        public static final String stall_monitor_duration = "stall_monitor_duration";
        public static final String stall_ui_moderate_rate = "stall_ui_moderate_rate";
        public static final String stall_ui_rate = "stall_ui_rate";
        public static final String stall_ui_serious_rate = "stall_ui_serious_rate";
        public static final String stall_ui_slight_rate = "stall_ui_slight_rate";
        public static final String stall_video_rate = "stall_video_rate";
        public static final String stall_video_ui_rate = "stall_video_ui_rate";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Stream {
        public static final String stream_host = "stream_host";
        public static final String stream_in_cap_fps = "stream_in_cap_fps";
        public static final String stream_preview_fps = "stream_preview_fps";
        public static final String stream_real_fps = "stream_real_fps";
        public static final String stream_surface_render = "stream_surface_render";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Temperature {
        public static final String temperature_android = "temperature_android";
    }

    void forceStopLoadStallMonitor(long j);

    double getBatteryCurrent();

    double getCpuRate();

    double getCpuSpeed();

    float getFps();

    double getGpuUsed();

    long getGraphics();

    long getJavaHeapSum();

    Set<String> getModulesInfo();

    long getNativeHeapSum();

    long getPssDalvik();

    long getPssTotal();

    double getStreamRealFps();

    double getStreamRenderFps();

    float getTemperature();

    float getUIStallDuration();

    float getUIStallRate();

    double getVideoCaptureFps();

    void monitorPerformance(String str);

    void onAudioStall(Long l);

    void onEnterPlay();

    void onEnterRoom();

    void onExitPlay();

    void onExitRoom();

    void onModuleStart(String str, Map<String, String> map);

    void onModuleStop(String str);

    void onP1WidgetLoaded(long j, String str);

    void onP2WidgetLoaded(long j, String str);

    void onStreamNetStall(Long l);

    void onVideoRenderStall(Long l);

    void onWidgetLoaded(long j, String str);

    void release(int i);

    void releaseFpsMonitor(String str);

    void setIsAnchor(boolean z);

    void setIsLive(boolean z);

    void setPushStreamInfo(double d, double d2, double d3);

    void setStreamType(int i);

    void setStreamType(LiveMode liveMode);

    void startLoadStallMonitor(long j);

    void startMkStallMonitor(long j);

    void startMonitorFps(String str);

    void startTimerMonitor(int i);

    void stopMkStallMonitor(long j, String str, String str2, boolean z, Function0<ab> function0);

    void stopMonitorFps(String str, IStallCallback iStallCallback);

    void stopTimerMonitor(int i);
}
