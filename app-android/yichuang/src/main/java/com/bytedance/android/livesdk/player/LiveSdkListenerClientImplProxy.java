package com.bytedance.android.livesdk.player;

import android.view.Surface;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: LiveSdkListenerClientImplProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001c\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\u001a\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010$\u001a\u00020\u0007H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J\u0012\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveSdkListenerClientImplProxy;", "Lcom/ss/videoarch/liveplayer/ILiveListener;", "playerClient", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Ljava/lang/ref/WeakReference;)V", "onAbrSwitch", "", "new_resoultion", "", "onAudioRenderStall", "stallTime", "", "onBinarySeiUpdate", "buffer", "Ljava/nio/ByteBuffer;", "onCacheFileCompletion", "onCompletion", LynxVideoManagerLite.EVENT_ON_ERROR, PlayerMonitorEvent.LEVEL_ERROR, "Lcom/ss/videoarch/liveplayer/log/LiveError;", LynxVideoManagerLite.EVENT_ON_FIRST_FRAME, "isFirstFrame", "", "onMonitorLog", Api.KEY_V1, "Lorg/json/JSONObject;", "tag", "onPrepared", "onReportALog", "logLevel", PlayerMonitorEvent.LEVEL_INFO, "onResolutionDegrade", "resolution", "onSeiUpdate", "message", "onStallEnd", "onStallStart", "onTextureRenderDrawFrame", "renderSurface", "Landroid/view/Surface;", "onVideoRenderStall", "onVideoSizeChanged", "width", "height", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.v, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveSdkListenerClientImplProxy implements com.ss.videoarch.a.b {
    private final WeakReference<LivePlayerClient> a;

    public LiveSdkListenerClientImplProxy(WeakReference<LivePlayerClient> weakReference) {
        kotlin.jvm.internal.l.e(weakReference, "playerClient");
        this.a = weakReference;
    }

    public void onPrepared() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onPrepared();
        }
    }

    public void onMonitorLog(JSONObject event, String tag) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onMonitorLog(event, tag);
        }
    }

    public void onVideoRenderStall(int stallTime) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onVideoRenderStall(stallTime);
        }
    }

    public void onAbrSwitch(String new_resoultion) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onAbrSwitch(new_resoultion);
        }
    }

    public void onCompletion() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onCompletion();
        }
    }

    public void onReportALog(int logLevel, String info) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onReportALog(logLevel, info);
        }
    }

    public void onSeiUpdate(String message) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onSeiUpdate(message);
        }
    }

    public void onFirstFrame(boolean isFirstFrame) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onFirstFrame(isFirstFrame);
        }
    }

    public void onStallStart() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onStallStart();
        }
    }

    public void onStallEnd() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onStallEnd();
        }
    }

    public void onCacheFileCompletion() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onCacheFileCompletion();
        }
    }

    public void onVideoSizeChanged(int width, int height) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onVideoSizeChanged(width, height);
        }
    }

    public void onResolutionDegrade(String resolution) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onResolutionDegrade(resolution);
        }
    }

    public void onError(com.ss.videoarch.a.a_.a aVar) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onError(aVar);
        }
    }

    public void onAudioRenderStall(int stallTime) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onAudioRenderStall(stallTime);
        }
    }

    public void onTextureRenderDrawFrame(Surface renderSurface) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onTextureRenderDrawFrame(renderSurface);
        }
    }

    public void onBinarySeiUpdate(ByteBuffer buffer) {
        kotlin.jvm.internal.l.e(buffer, "buffer");
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null) {
            livePlayerClient.onBinarySeiUpdate(buffer);
        }
    }
}
