package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.sodecompress.constant.Constant;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b.\b\u0007\u0018\u00002\u00020\u0001Bá\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0002\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001e\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010#R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010#R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001cR\u001e\u0010\u0018\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010#¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerConfig;", "", "enableRePullStream", "", "audioFocusRefactor", "printCallStack", "foldScreenAdapt", "enableMixedAudioCheck", "mixedAudioCheckInterval", "", "removeClientWhenStop", "repeatPullStreamFix", "checkStreamDataValid", "fixObserverMemLeak", "fixBackgroundMute", "fixExBlackScreen", "fixResolutionInit", "audioRoomOptimize", "extraSurface", "extraSurfaceRoundedCorner", "preCreateSurface", "bpeaEnable", "fixSearchExtraView", "fgNotResponseAudioFocus", "vrEnable", "enableNetworkUtilsOpt", "(ZZZZZJZZZZZZZZZZZZZZZZ)V", "getAudioFocusRefactor", "()Z", "getAudioRoomOptimize", "getBpeaEnable", "getCheckStreamDataValid", "getEnableMixedAudioCheck", "getEnableNetworkUtilsOpt", "setEnableNetworkUtilsOpt", "(Z)V", "getEnableRePullStream", "getExtraSurface", "getExtraSurfaceRoundedCorner", "getFgNotResponseAudioFocus", "getFixBackgroundMute", "getFixExBlackScreen", "getFixObserverMemLeak", "getFixResolutionInit", "getFixSearchExtraView", "getFoldScreenAdapt", "getMixedAudioCheckInterval", "()J", "getPreCreateSurface", "getPrintCallStack", "setPrintCallStack", "getRemoveClientWhenStop", "getRepeatPullStreamFix", "getVrEnable", "setVrEnable", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerConfig {

    @SerializedName("audio_focus_refactor")
    private final boolean audioFocusRefactor;

    @SerializedName("audio_room_optimize")
    private final boolean audioRoomOptimize;

    @SerializedName("bpea_enable")
    private final boolean bpeaEnable;

    @SerializedName("check_stream_data_valid")
    private final boolean checkStreamDataValid;

    @SerializedName("enable_mixed_audio_check")
    private final boolean enableMixedAudioCheck;

    @SerializedName("enable_network_utils_opt")
    private boolean enableNetworkUtilsOpt;

    @SerializedName("enadble_re_pullstream")
    private final boolean enableRePullStream;

    @SerializedName("extra_surface")
    private final boolean extraSurface;

    @SerializedName("extra_surface_rounded_corner")
    private final boolean extraSurfaceRoundedCorner;

    @SerializedName("fg_not_response_audio_focus")
    private final boolean fgNotResponseAudioFocus;

    @SerializedName("fix_background_mute")
    private final boolean fixBackgroundMute;

    @SerializedName("fix_ex_black_screen")
    private final boolean fixExBlackScreen;

    @SerializedName("fix_observer_mem_leak")
    private final boolean fixObserverMemLeak;

    @SerializedName("fix_resolution_init")
    private final boolean fixResolutionInit;

    @SerializedName("fix_search_extra_view")
    private final boolean fixSearchExtraView;

    @SerializedName("fold_screen_adapter")
    private final boolean foldScreenAdapt;

    @SerializedName("mixed_audio_check_interval")
    private final long mixedAudioCheckInterval;

    @SerializedName("pre_create_surface")
    private final boolean preCreateSurface;

    @SerializedName("print_call_stack")
    private boolean printCallStack;

    @SerializedName("remove_client_when_stop")
    private final boolean removeClientWhenStop;

    @SerializedName("repeat_pull_stream_fix")
    private final boolean repeatPullStreamFix;

    @SerializedName("vr_enable")
    private boolean vrEnable;

    public PlayerConfig() {
        this(false, false, false, false, false, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 4194303, null);
    }

    public PlayerConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
        this.enableRePullStream = z;
        this.audioFocusRefactor = z2;
        this.printCallStack = z3;
        this.foldScreenAdapt = z4;
        this.enableMixedAudioCheck = z5;
        this.mixedAudioCheckInterval = j;
        this.removeClientWhenStop = z6;
        this.repeatPullStreamFix = z7;
        this.checkStreamDataValid = z8;
        this.fixObserverMemLeak = z9;
        this.fixBackgroundMute = z10;
        this.fixExBlackScreen = z11;
        this.fixResolutionInit = z12;
        this.audioRoomOptimize = z13;
        this.extraSurface = z14;
        this.extraSurfaceRoundedCorner = z15;
        this.preCreateSurface = z16;
        this.bpeaEnable = z17;
        this.fixSearchExtraView = z18;
        this.fgNotResponseAudioFocus = z19;
        this.vrEnable = z20;
        this.enableNetworkUtilsOpt = z21;
    }

    public final boolean getEnableRePullStream() {
        return this.enableRePullStream;
    }

    public final boolean getAudioFocusRefactor() {
        return this.audioFocusRefactor;
    }

    public final boolean getPrintCallStack() {
        return this.printCallStack;
    }

    public final void setPrintCallStack(boolean z) {
        this.printCallStack = z;
    }

    public final boolean getFoldScreenAdapt() {
        return this.foldScreenAdapt;
    }

    public final boolean getEnableMixedAudioCheck() {
        return this.enableMixedAudioCheck;
    }

    public final long getMixedAudioCheckInterval() {
        return this.mixedAudioCheckInterval;
    }

    public final boolean getRemoveClientWhenStop() {
        return this.removeClientWhenStop;
    }

    public final boolean getRepeatPullStreamFix() {
        return this.repeatPullStreamFix;
    }

    public final boolean getCheckStreamDataValid() {
        return this.checkStreamDataValid;
    }

    public final boolean getFixObserverMemLeak() {
        return this.fixObserverMemLeak;
    }

    public final boolean getFixBackgroundMute() {
        return this.fixBackgroundMute;
    }

    public final boolean getFixExBlackScreen() {
        return this.fixExBlackScreen;
    }

    public final boolean getFixResolutionInit() {
        return this.fixResolutionInit;
    }

    public final boolean getAudioRoomOptimize() {
        return this.audioRoomOptimize;
    }

    public final boolean getExtraSurface() {
        return this.extraSurface;
    }

    public final boolean getExtraSurfaceRoundedCorner() {
        return this.extraSurfaceRoundedCorner;
    }

    public final boolean getPreCreateSurface() {
        return this.preCreateSurface;
    }

    public final boolean getBpeaEnable() {
        return this.bpeaEnable;
    }

    public final boolean getFixSearchExtraView() {
        return this.fixSearchExtraView;
    }

    public final boolean getFgNotResponseAudioFocus() {
        return this.fgNotResponseAudioFocus;
    }

    public final boolean getVrEnable() {
        return this.vrEnable;
    }

    public final void setVrEnable(boolean z) {
        this.vrEnable = z;
    }

    public /* synthetic */ PlayerConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, int i, g gVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? true : z5, (i & 32) != 0 ? 3L : j, (i & 64) != 0 ? true : z6, (i & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? true : z7, (i & 256) != 0 ? true : z8, (i & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) != 0 ? true : z9, (i & BytePatchException.ErrorCode.modifySameFile) != 0 ? true : z10, (i & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O) != 0 ? true : z11, (i & 4096) != 0 ? true : z12, (i & 8192) != 0 ? true : z13, (i & 16384) != 0 ? false : z14, (i & Constant.BUFFER_SIZE) != 0 ? true : z15, (i & 65536) != 0 ? false : z16, (i & 131072) != 0 ? true : z17, (i & 262144) != 0 ? true : z18, (i & 524288) != 0 ? true : z19, (i & 1048576) != 0 ? true : z20, (i & 2097152) != 0 ? true : z21);
    }

    public final boolean getEnableNetworkUtilsOpt() {
        return this.enableNetworkUtilsOpt;
    }

    public final void setEnableNetworkUtilsOpt(boolean z) {
        this.enableNetworkUtilsOpt = z;
    }
}
