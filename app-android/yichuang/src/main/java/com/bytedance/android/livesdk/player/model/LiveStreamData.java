package com.bytedance.android.livesdk.player.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.videoarch.a.c_.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveStreamData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001d\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/player/model/LiveStreamData;", "", "streamData", "", "resolution", "(Ljava/lang/String;Ljava/lang/String;)V", "defaultLevel", "getResolution", "()Ljava/lang/String;", "setResolution", "(Ljava/lang/String;)V", "sdkParams", "Lcom/bytedance/android/livesdk/player/model/LiveStreamSdkParams;", "getSdkParams", "()Lcom/bytedance/android/livesdk/player/model/LiveStreamSdkParams;", "setSdkParams", "(Lcom/bytedance/android/livesdk/player/model/LiveStreamSdkParams;)V", "streamInfo", "Lcom/ss/videoarch/liveplayer/model/LiveStreamInfo;", "getStreamInfo", "()Lcom/ss/videoarch/liveplayer/model/LiveStreamInfo;", "setStreamInfo", "(Lcom/ss/videoarch/liveplayer/model/LiveStreamInfo;)V", "vrLive", "", "getVrLive", "()Z", "setVrLive", "(Z)V", "isVRLive", "parseFromStreamDataStr", "", "updateStreamData", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveStreamData {
    private c a;
    private final String b;
    private LiveStreamSdkParams c;
    private boolean d;
    private String e;

    public LiveStreamData(String str, String str2) {
        l.e(str, "streamData");
        l.e(str2, "resolution");
        this.e = str2;
        this.b = "main";
        a(str);
    }

    public /* synthetic */ LiveStreamData(String str, String str2, int i, g gVar) {
        this(str, (i & 2) != 0 ? "origin" : str2);
    }

    /* renamed from: a, reason: from getter */
    public final LiveStreamSdkParams getC() {
        return this.c;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    private final void a(String str) {
        try {
            this.a = new c(new JSONObject(str));
            if (((CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
                this.e = "origin";
            }
            c cVar = this.a;
            String m = cVar != null ? cVar.m(this.e, this.b) : null;
            if (m == null || !n.c((CharSequence) ZeusTransformUtils.preCheckCast(m, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("VR", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                return;
            }
            this.c = (LiveStreamSdkParams) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(m, LiveStreamSdkParams.class), LiveStreamSdkParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (JSONException e) {
            PlayerALogger.d(e.toString());
        }
    }

    public final boolean b() {
        if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getVrEnable()) {
            return false;
        }
        LiveStreamSdkParams liveStreamSdkParams = this.c;
        if ((liveStreamSdkParams != null ? liveStreamSdkParams.getA() : null) != null) {
            return true;
        }
        return this.d;
    }
}
