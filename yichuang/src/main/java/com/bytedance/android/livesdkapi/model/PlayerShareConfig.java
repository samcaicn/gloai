package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PlayerShareConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001a¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerShareConfig;", "", "enable", "", "shareOptimizerStrategy", "", "enableShareOptimizeStrategyScenes", "", "", "delayStopOrReleaseInterval", "", "resumeWithLastFrameBitmap", "disableShareToOtherScenes", "disableShareFromOtherScenes", "smoothLeaveRoom", "disableDelayStopOrReleaseScenes", "enableDirectStopWhenStream", "lynxSharePlayerAdapter", "(ZILjava/util/List;JZLjava/util/List;Ljava/util/List;ZLjava/util/List;ZZ)V", "getDelayStopOrReleaseInterval", "()J", "getDisableDelayStopOrReleaseScenes", "()Ljava/util/List;", "getDisableShareFromOtherScenes", "getDisableShareToOtherScenes", "getEnable", "()Z", "getEnableDirectStopWhenStream", "getEnableShareOptimizeStrategyScenes", "getLynxSharePlayerAdapter", "getResumeWithLastFrameBitmap", "getShareOptimizerStrategy", "()I", "getSmoothLeaveRoom", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerShareConfig {
    public static final int SHARE_FIRST_FRAME = 1;
    public static final int SHARE_NO_LIMIT = 2;
    public static final int SHARE_PLAYING = 0;

    @SerializedName("delay_stop_or_release_interval")
    private final long delayStopOrReleaseInterval;

    @SerializedName("disable_delay_stop_or_release_scenes")
    private final List<String> disableDelayStopOrReleaseScenes;

    @SerializedName("disable_share_from_other_scenes")
    private final List<String> disableShareFromOtherScenes;

    @SerializedName("disable_share_to_other_scenes")
    private final List<String> disableShareToOtherScenes;

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("enable_direct_stop_when_stream")
    private final boolean enableDirectStopWhenStream;

    @SerializedName("enable_share_optimize_strategy_scene")
    private final List<String> enableShareOptimizeStrategyScenes;

    @SerializedName("lynx_share_player_adapter")
    private final boolean lynxSharePlayerAdapter;

    @SerializedName("resume_with_last_frame_bitmap")
    private final boolean resumeWithLastFrameBitmap;

    @SerializedName("share_optimize_strategy")
    private final int shareOptimizerStrategy;

    @SerializedName("smooth_leave_room")
    private final boolean smoothLeaveRoom;

    public PlayerShareConfig() {
        this(false, 0, null, 0L, false, null, null, false, null, false, false, 2047, null);
    }

    public PlayerShareConfig(boolean z, int i, List<String> list, long j, boolean z2, List<String> list2, List<String> list3, boolean z3, List<String> list4, boolean z4, boolean z5) {
        List<String> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> list7 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> list8 = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(list5, "enableShareOptimizeStrategyScenes");
        this.enable = z;
        this.shareOptimizerStrategy = i;
        this.enableShareOptimizeStrategyScenes = list5;
        this.delayStopOrReleaseInterval = j;
        this.resumeWithLastFrameBitmap = z2;
        this.disableShareToOtherScenes = list6;
        this.disableShareFromOtherScenes = list7;
        this.smoothLeaveRoom = z3;
        this.disableDelayStopOrReleaseScenes = list8;
        this.enableDirectStopWhenStream = z4;
        this.lynxSharePlayerAdapter = z5;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getShareOptimizerStrategy() {
        return this.shareOptimizerStrategy;
    }

    public /* synthetic */ PlayerShareConfig(boolean z, int i, List list, long j, boolean z2, List list2, List list3, boolean z3, List list4, boolean z4, boolean z5, int i2, g gVar) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 8) != 0 ? 100L : j, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 64) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? false : z3, (i2 & 256) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) == 0 ? z4 : true, (i2 & BytePatchException.ErrorCode.modifySameFile) == 0 ? z5 : false);
    }

    public final List<String> getEnableShareOptimizeStrategyScenes() {
        return this.enableShareOptimizeStrategyScenes;
    }

    public final long getDelayStopOrReleaseInterval() {
        return this.delayStopOrReleaseInterval;
    }

    public final boolean getResumeWithLastFrameBitmap() {
        return this.resumeWithLastFrameBitmap;
    }

    public final List<String> getDisableShareToOtherScenes() {
        return this.disableShareToOtherScenes;
    }

    public final List<String> getDisableShareFromOtherScenes() {
        return this.disableShareFromOtherScenes;
    }

    public final boolean getSmoothLeaveRoom() {
        return this.smoothLeaveRoom;
    }

    public final List<String> getDisableDelayStopOrReleaseScenes() {
        return this.disableDelayStopOrReleaseScenes;
    }

    public final boolean getEnableDirectStopWhenStream() {
        return this.enableDirectStopWhenStream;
    }

    public final boolean getLynxSharePlayerAdapter() {
        return this.lynxSharePlayerAdapter;
    }
}
