package com.bytedance.android.livesdkapi.roomplayer;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.player.utils.StringUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.model.StreamSrConfig;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001:\u0001RBo\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0012\u0010O\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R \u0010&\u001a\b\u0012\u0004\u0012\u00020\n0'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001cR \u0010.\u001a\b\u0012\u0004\u0012\u00020\n0'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001c\u00100\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010$\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010$\"\u0004\b6\u00103R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001a\u0010?\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010$R\u001a\u0010F\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010$R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010\u001c¨\u0006S"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "", "streamData", "", "resolution", "streamType", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "enterLiveSource", "enterType", "preview", "", "openSei", "inBackground", "mute", "blur", "blurStrength", "", "disableTextureRender", "audioAddr", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;Ljava/lang/String;Ljava/lang/String;ZZZZZFZJ)V", "getAudioAddr", "()J", "setAudioAddr", "(J)V", "getBlur", "()Z", "setBlur", "(Z)V", "getBlurStrength", "()F", "setBlurStrength", "(F)V", "getDisableTextureRender", "setDisableTextureRender", "getEnterLiveSource", "()Ljava/lang/String;", "getEnterType", "inAnchorInteractMode", "Landroidx/lifecycle/MutableLiveData;", "getInAnchorInteractMode", "()Landroid/arch/lifecycle/MutableLiveData;", "setInAnchorInteractMode", "(Landroid/arch/lifecycle/MutableLiveData;)V", "getInBackground", "setInBackground", "isPortrait", "setPortrait", "legacyPullUrl", "getLegacyPullUrl", "setLegacyPullUrl", "(Ljava/lang/String;)V", "legacySdkParams", "getLegacySdkParams", "setLegacySdkParams", "legacySrConfig", "Lcom/bytedance/android/livesdkapi/model/StreamSrConfig;", "getLegacySrConfig", "()Lcom/bytedance/android/livesdkapi/model/StreamSrConfig;", "setLegacySrConfig", "(Lcom/bytedance/android/livesdkapi/model/StreamSrConfig;)V", "getMute", "setMute", "needRePullStream", "getNeedRePullStream", "setNeedRePullStream", "getOpenSei", "getPreview", "setPreview", "getResolution", "sharePlayer", "getSharePlayer", "setSharePlayer", "getStreamData", "getStreamType", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "vrLive", "getVrLive", "setVrLive", "getDataFromStream", "isSameStream", "liveRequest", "Builder", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRequest {
    private long audioAddr;
    private boolean blur;
    private float blurStrength;
    private boolean disableTextureRender;
    private final String enterLiveSource;
    private final String enterType;
    private MutableLiveData<Boolean> inAnchorInteractMode;
    private boolean inBackground;
    private MutableLiveData<Boolean> isPortrait;
    private String legacyPullUrl;
    private String legacySdkParams;
    private StreamSrConfig legacySrConfig;
    private boolean mute;
    private boolean needRePullStream;
    private final boolean openSei;
    private boolean preview;
    private final String resolution;
    private boolean sharePlayer;
    private final String streamData;
    private final LiveMode streamType;
    private boolean vrLive;

    private LiveRequest(String str, String str2, LiveMode liveMode, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, boolean z6, long j) {
        this.streamData = str;
        this.resolution = str2;
        this.streamType = liveMode;
        this.enterLiveSource = str3;
        this.enterType = str4;
        this.preview = z;
        this.openSei = z2;
        this.inBackground = z3;
        this.mute = z4;
        this.blur = z5;
        this.blurStrength = f;
        this.disableTextureRender = z6;
        this.audioAddr = j;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(true);
        ab abVar = ab.a;
        this.isPortrait = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(false);
        ab abVar2 = ab.a;
        this.inAnchorInteractMode = mutableLiveData2;
    }

    public /* synthetic */ LiveRequest(String str, String str2, LiveMode liveMode, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, boolean z6, long j, g gVar) {
        this(str, str2, liveMode, str3, str4, z, z2, z3, z4, z5, f, z6, j);
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final LiveMode getStreamType() {
        return this.streamType;
    }

    public final String getEnterLiveSource() {
        return this.enterLiveSource;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final boolean getPreview() {
        return this.preview;
    }

    public final void setPreview(boolean z) {
        this.preview = z;
    }

    public final boolean getOpenSei() {
        return this.openSei;
    }

    public final boolean getInBackground() {
        return this.inBackground;
    }

    public final void setInBackground(boolean z) {
        this.inBackground = z;
    }

    public final boolean getMute() {
        return this.mute;
    }

    public final void setMute(boolean z) {
        this.mute = z;
    }

    public final boolean getBlur() {
        return this.blur;
    }

    public final void setBlur(boolean z) {
        this.blur = z;
    }

    public final float getBlurStrength() {
        return this.blurStrength;
    }

    public final void setBlurStrength(float f) {
        this.blurStrength = f;
    }

    public final boolean getDisableTextureRender() {
        return this.disableTextureRender;
    }

    public final void setDisableTextureRender(boolean z) {
        this.disableTextureRender = z;
    }

    public final long getAudioAddr() {
        return this.audioAddr;
    }

    public final void setAudioAddr(long j) {
        this.audioAddr = j;
    }

    public final MutableLiveData<Boolean> isPortrait() {
        return this.isPortrait;
    }

    public final void setPortrait(MutableLiveData<Boolean> mutableLiveData) {
        l.e(mutableLiveData, "<set-?>");
        this.isPortrait = mutableLiveData;
    }

    public final MutableLiveData<Boolean> getInAnchorInteractMode() {
        return this.inAnchorInteractMode;
    }

    public final void setInAnchorInteractMode(MutableLiveData<Boolean> mutableLiveData) {
        l.e(mutableLiveData, "<set-?>");
        this.inAnchorInteractMode = mutableLiveData;
    }

    public final boolean getSharePlayer() {
        return this.sharePlayer;
    }

    public final void setSharePlayer(boolean z) {
        this.sharePlayer = z;
    }

    public final String getLegacyPullUrl() {
        return this.legacyPullUrl;
    }

    public final void setLegacyPullUrl(String str) {
        this.legacyPullUrl = str;
    }

    public final String getLegacySdkParams() {
        return this.legacySdkParams;
    }

    public final void setLegacySdkParams(String str) {
        this.legacySdkParams = str;
    }

    public final StreamSrConfig getLegacySrConfig() {
        return this.legacySrConfig;
    }

    public final void setLegacySrConfig(StreamSrConfig streamSrConfig) {
        this.legacySrConfig = streamSrConfig;
    }

    public final boolean getVrLive() {
        return this.vrLive;
    }

    public final void setVrLive(boolean z) {
        this.vrLive = z;
    }

    public final boolean getNeedRePullStream() {
        return this.needRePullStream;
    }

    public final void setNeedRePullStream(boolean z) {
        this.needRePullStream = z;
    }

    public final boolean isSameStream(LiveRequest liveRequest) {
        l.e(liveRequest, "liveRequest");
        if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.streamData, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return l.a(this.streamData, liveRequest.streamData) || l.a(getDataFromStream(this.streamData), getDataFromStream(liveRequest.streamData));
        }
        try {
            Uri parse = Uri.parse(this.legacyPullUrl);
            Uri parse2 = Uri.parse(liveRequest.legacyPullUrl);
            return a.a.a(l.a(parse != null ? parse.getHost() : null, parse != null ? parse.getPath() : null), l.a(parse2 != null ? parse2.getHost() : null, parse2 != null ? parse2.getPath() : null));
        } catch (Exception unused) {
            return true;
        }
    }

    private final String getDataFromStream(String streamData) {
        try {
            JSONObject optJSONObject = new JSONObject(streamData).optJSONObject("data");
            if (optJSONObject != null) {
                return optJSONObject.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* compiled from: LiveRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest$Builder;", "", "()V", "audioAddr", "", "blur", "", "blurStrength", "", "disableTextureRender", "enterLiveSource", "", "enterType", "inBackground", "mute", "openSei", "preview", "resolution", "streamData", "streamType", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "strength", "build", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "disable", "setProcessAudioAddr", "data", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private boolean blur;
        private boolean disableTextureRender;
        private boolean inBackground;
        private boolean mute;
        private boolean preview;
        private String streamData = "";
        private String resolution = "";
        private LiveMode streamType = LiveMode.VIDEO;
        private String enterLiveSource = "";
        private String enterType = "";
        private boolean openSei = true;
        private float blurStrength = 16.0f;
        private long audioAddr = -1;

        public final Builder streamData(String data) {
            l.e(data, "data");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).streamData = data;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder resolution(String resolution) {
            l.e(resolution, "resolution");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).resolution = resolution;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder streamType(LiveMode streamType) {
            l.e(streamType, "streamType");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).streamType = streamType;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder enterLiveSource(String enterLiveSource) {
            l.e(enterLiveSource, "enterLiveSource");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).enterLiveSource = enterLiveSource;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder enterType(String enterType) {
            l.e(enterType, "enterType");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).enterType = enterType;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder preview(boolean preview) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).preview = preview;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder openSei(boolean openSei) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openSei = openSei;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder inBackground(boolean inBackground) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).inBackground = inBackground;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder mute(boolean mute) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mute = mute;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder blur(boolean blur) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).blur = blur;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder blurStrength(float strength) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).blurStrength = strength;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setProcessAudioAddr(long audioAddr) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).audioAddr = audioAddr;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder disableTextureRender(boolean disable) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).disableTextureRender = disable;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final LiveRequest build() {
            return new LiveRequest(this.streamData, this.resolution, this.streamType, this.enterLiveSource, this.enterType, this.preview, this.openSei, this.inBackground, this.mute, this.blur, this.blurStrength, this.disableTextureRender, this.audioAddr, null);
        }
    }
}
