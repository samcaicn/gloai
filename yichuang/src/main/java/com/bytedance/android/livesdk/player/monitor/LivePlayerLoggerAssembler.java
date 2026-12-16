package com.bytedance.android.livesdk.player.monitor;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler;
import com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.KeepSurfaceTextureRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LivePlayerLoggerAssembler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0016J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fH\u0002J$\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fH\u0016J$\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\t*\u0004\u0018\u00010\u0018H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLoggerAssembler;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerLoggerAssembler;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "assembleBaseParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "assembleExtraParams", "", "assembleFullParams", "assembleFullParamsJson", "Lorg/json/JSONObject;", "assembleSurfaceContextParams", "createHashMap", "fillBusinessParamsForStreamTrace", "", Api.KEY_V1, "getRenderViewType", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "simpleIdentifier", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerLoggerAssembler implements ILivePlayerLoggerAssembler {
    private final LivePlayerClient a;

    public LivePlayerLoggerAssembler(LivePlayerClient livePlayerClient) {
        l.e(livePlayerClient, "client");
        this.a = livePlayerClient;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler
    public HashMap<String, String> assembleBaseParams() {
        String str;
        String str2;
        ILivePlayerExceptionLogger exceptionLogger;
        HashMap<String, String> b = b();
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("ttlive_player_sdk_version", String.valueOf(2540));
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("create_scene", this.a.getOuterPlayerContext().getCreateScene().getScene());
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("use_scene", this.a.getOuterPlayerContext().getUseScene().getScene());
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("cold_first_player", String.valueOf(this.a.getOuterPlayerContext().getColdFirstPlayer()));
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("identifier", this.a.identifier());
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("client_code", String.valueOf(this.a.hashCode()));
        Map map = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        String d = com.bytedance.android.livesdk.player.utils.g.d(hostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        if (d == null || (str = d.toString()) == null) {
            str = "";
        }
        map.put("network_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("render_view_type", a((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("state", this.a.getCurrentState().getName());
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("is_share_player", String.valueOf(this.a.getOuterPlayerContext().isSharedClient()));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerLogger livePlayerLogger = this.a.getLivePlayerLogger();
        IPlayerTrafficMonitor a = (livePlayerLogger == null || (exceptionLogger = livePlayerLogger.exceptionLogger()) == null) ? null : exceptionLogger.getA();
        PlayerTrafficMonitor playerTrafficMonitor = (PlayerTrafficMonitor) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a, PlayerTrafficMonitor.class) ? a : null, PlayerTrafficMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerTrafficMonitor == null || (str2 = String.valueOf(playerTrafficMonitor.getH())) == null) {
            str2 = "";
        }
        map2.put("app_is_background", str2);
        Map<String, String> liveStreamBaseInfo = this.a.getLiveStreamBaseInfo();
        if (liveStreamBaseInfo != null) {
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str3 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("codec"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str3 == null) {
                str3 = "";
            }
            map3.put("codec", str3);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str4 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("decode_type"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str4 == null) {
                str4 = "";
            }
            map4.put("decode_type", str4);
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str5 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("enable_off_screen_render"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str5 == null) {
                str5 = "";
            }
            map5.put("enable_off_screen_render", str5);
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str6 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("enable_sr"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str6 == null) {
                str6 = "";
            }
            map6.put("enable_sr", str6);
            Map map7 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str7 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("video_size"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str7 == null) {
                str7 = "";
            }
            map7.put("video_size", str7);
            Map map8 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str8 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("play_url"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map8.put("stream_play_url", str8 != null ? str8 : "");
            Map map9 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str9 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("video_size"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str9 == null) {
                str9 = this.a.getVideoSize().toString();
            }
            map9.put("video_size", str9);
            Map map10 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str10 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("resolution"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str10 == null) {
                str10 = this.a.getCurrentResolution();
            }
            map10.put("resolution", str10);
            Map map11 = (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str11 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("stream_format"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str11 == null) {
                str11 = this.a.getStreamFormat();
            }
            map11.put("stream_format", str11);
        }
        return b;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler
    public Map<String, String> assembleSurfaceContextParams() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Surface surface;
        String valueOf;
        Surface surface2;
        String str9;
        String valueOf2;
        ViewParent parent;
        String str10;
        String str11;
        String str12;
        String valueOf3;
        HashMap<String, String> b = b();
        IRenderView renderView = this.a.getRenderView();
        if (renderView == null) {
            return (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        LivePlayerContext playerContext = this.a.getPlayerContext();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(renderView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str13 = "";
        if (context == null || (str = a(context)) == null) {
            str = "";
        }
        b.put("render_view_context", str);
        Surface playerSurface = this.a.getPlayerSurface();
        if (playerSurface == null || (str2 = String.valueOf(playerSurface.hashCode())) == null) {
            str2 = "";
        }
        b.put("live_player_surface", str2);
        ViewGroup.LayoutParams layoutParams = renderView.getLayoutParams();
        if (layoutParams == null || (str3 = String.valueOf(layoutParams.width)) == null) {
            str3 = "";
        }
        b.put("render_view_width", str3);
        ViewGroup.LayoutParams layoutParams2 = renderView.getLayoutParams();
        if (layoutParams2 == null || (str4 = String.valueOf(layoutParams2.height)) == null) {
            str4 = "";
        }
        b.put("render_view_height", str4);
        View selfView = renderView.getSelfView();
        if (selfView == null || (str5 = String.valueOf(selfView.getVisibility())) == null) {
            str5 = "";
        }
        b.put("render_view_visibility", str5);
        View selfView2 = renderView.getSelfView();
        String str14 = "false";
        if (selfView2 == null || (str6 = String.valueOf(selfView2.isShown())) == null) {
            str6 = "false";
        }
        b.put("render_view_is_show", str6);
        String valueOf4 = String.valueOf(renderView.getScaleType());
        if (valueOf4 == null) {
            valueOf4 = "";
        }
        b.put("render_view_scale_type", valueOf4);
        if (ZeusTransformUtils.instanceOf(this.a.getRenderView(), TextureRenderView.class)) {
            SurfaceTexture viewSurfaceTexture = this.a.getViewSurfaceTexture();
            if (viewSurfaceTexture == null || (str10 = String.valueOf(viewSurfaceTexture.hashCode())) == null) {
                str10 = "";
            }
            b.put("live_player_texture_view_surface_texture", str10);
            SurfaceTexture surfaceTexture = renderView.getSurfaceTexture();
            if (surfaceTexture == null || (str11 = String.valueOf(surfaceTexture.hashCode())) == null) {
                str11 = "";
            }
            b.put("texture_view_surface_texture", str11);
            Surface z = playerContext.getZ();
            if (z == null || (str12 = String.valueOf(z.hashCode())) == null) {
                str12 = "";
            }
            b.put("texture_view_surface", str12);
            Surface z2 = playerContext.getZ();
            if (z2 != null && (valueOf3 = String.valueOf(z2.isValid())) != null) {
                str14 = valueOf3;
            }
            b.put("texture_view_surface_is_valid", str14);
        } else {
            SurfaceHolder r = playerContext.getR();
            if (r == null || (str7 = String.valueOf(r.hashCode())) == null) {
                str7 = "";
            }
            b.put("surface_holder", str7);
            SurfaceHolder r2 = playerContext.getR();
            if (r2 == null || (surface2 = r2.getSurface()) == null || (str8 = String.valueOf(surface2.hashCode())) == null) {
                str8 = "";
            }
            b.put("surface_view_surface", str8);
            SurfaceHolder r3 = playerContext.getR();
            if (r3 != null && (surface = r3.getSurface()) != null && (valueOf = String.valueOf(surface.isValid())) != null) {
                str14 = valueOf;
            }
            b.put("surface_view_surface_is_valid", str14);
        }
        ViewGroup.LayoutParams layoutParams3 = renderView.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams3, ViewGroup.MarginLayoutParams.class)) {
            layoutParams3 = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (marginLayoutParams != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(marginLayoutParams.topMargin);
            sb.append(',');
            sb.append(marginLayoutParams.bottomMargin);
            sb.append(',');
            sb.append(marginLayoutParams.leftMargin);
            sb.append(',');
            sb.append(marginLayoutParams.rightMargin);
            sb.append(')');
        }
        View selfView3 = renderView.getSelfView();
        if (selfView3 == null || (parent = selfView3.getParent()) == null || (str9 = String.valueOf(parent.hashCode())) == null) {
            str9 = "";
        }
        b.put("render_view_parent_code", str9);
        View selfView4 = renderView.getSelfView();
        ViewParent parent2 = selfView4 != null ? selfView4.getParent() : null;
        LivePlayerView livePlayerView = (LivePlayerView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent2, LivePlayerView.class) ? parent2 : null, LivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerView != null && (valueOf2 = String.valueOf(livePlayerView.getVisibility())) != null) {
            str13 = valueOf2;
        }
        b.put("render_view_parent_visibility", str13);
        return (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Map<String, String> a() {
        String str;
        String str2;
        String valueOf;
        LiveMode streamType;
        HashMap<String, String> b = b();
        LivePlayerContext playerContext = this.a.getPlayerContext();
        LiveRequest a = playerContext.getA();
        String str3 = "";
        if (a == null || (str = a.getEnterLiveSource()) == null) {
            str = "";
        }
        b.put("enter_live_source", str);
        LiveRequest a2 = playerContext.getA();
        if (a2 == null || (streamType = a2.getStreamType()) == null || (str2 = streamType.toString()) == null) {
            str2 = "";
        }
        b.put("stream_type", str2);
        StringBuilder sb = new StringBuilder();
        Thread currentThread = Thread.currentThread();
        l.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(':');
        Thread currentThread2 = Thread.currentThread();
        l.c(currentThread2, "Thread.currentThread()");
        sb.append(currentThread2.getId());
        b.put("thread", sb.toString());
        ITTLivePlayer j = playerContext.getJ();
        if (j != null && (valueOf = String.valueOf(j.hashCode())) != null) {
            str3 = valueOf;
        }
        b.put("live_player_code", str3);
        b.put("client_is_mute", String.valueOf(this.a.isMute()));
        b.put("is_blur", String.valueOf(playerContext.getP()));
        return (Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler
    public HashMap<String, String> assembleFullParams() {
        HashMap<String, String> b = b();
        b.putAll((Map) ZeusTransformUtils.preCheckCast(assembleBaseParams(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b.putAll(assembleSurfaceContextParams());
        b.putAll(a());
        return b;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler
    public JSONObject assembleFullParamsJson() {
        JSONObject jSONObject = new JSONObject();
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(assembleFullParams(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler
    public void fillBusinessParamsForStreamTrace(JSONObject event) {
        String str;
        Surface surface;
        String valueOf;
        String valueOf2;
        ViewParent parent;
        LivePlayerClient livePlayerClient = this.a;
        if (event == null) {
            return;
        }
        event.put("create_scene", livePlayerClient.getConfig().getScene().getScene());
        event.put("use_scene", livePlayerClient.getOuterPlayerContext().getUseScene().getScene());
        event.put("client_identifier", livePlayerClient.getIdentifier());
        event.put("client_code", String.valueOf(event.hashCode()));
        event.put("is_share_player", String.valueOf(this.a.getOuterPlayerContext().isSharedClient()));
        if (livePlayerClient.getOuterPlayerContext().getColdFirstPlayer()) {
            event.put("cold_first_player", true);
        }
        IRenderView renderView = livePlayerClient.getRenderView();
        if (renderView != null) {
            event.put("render_view_type", a((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            View selfView = renderView.getSelfView();
            event.put("render_view_width", selfView != null ? selfView.getWidth() : 0);
            View selfView2 = renderView.getSelfView();
            event.put("render_view_height", selfView2 != null ? selfView2.getHeight() : 0);
            event.put("render_view_scale_type", renderView.getScaleType());
            View selfView3 = renderView.getSelfView();
            String str2 = "false";
            event.put("render_view_is_show", selfView3 != null ? Boolean.valueOf(selfView3.isShown()) : "false");
            View selfView4 = renderView.getSelfView();
            if (selfView4 == null || (parent = selfView4.getParent()) == null || (str = String.valueOf(parent.hashCode())) == null) {
                str = "";
            }
            event.put("render_view_parent_code", str);
            if (ZeusTransformUtils.instanceOf(renderView, TextureRenderView.class)) {
                Surface z = livePlayerClient.getPlayerContext().getZ();
                if (z != null && (valueOf2 = String.valueOf(z.isValid())) != null) {
                    str2 = valueOf2;
                }
                event.put("texture_view_surface_is_valid", str2);
            } else {
                SurfaceHolder r = livePlayerClient.getPlayerContext().getR();
                if (r != null && (surface = r.getSurface()) != null && (valueOf = String.valueOf(surface.isValid())) != null) {
                    str2 = valueOf;
                }
                event.put("surface_view_surface_is_valid", str2);
            }
        }
        IRenderView renderView2 = livePlayerClient.getRenderView();
        ViewGroup.LayoutParams layoutParams = renderView2 != null ? renderView2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (marginLayoutParams != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(marginLayoutParams.topMargin);
            sb.append(',');
            sb.append(marginLayoutParams.bottomMargin);
            sb.append(',');
            sb.append(marginLayoutParams.leftMargin);
            sb.append(',');
            sb.append(marginLayoutParams.rightMargin);
            sb.append(')');
            event.put("render_view_margin", sb.toString());
        }
    }

    private final String a(Object obj) {
        String str;
        Class<?> cls;
        StringBuilder sb = new StringBuilder();
        if (obj == null || (cls = obj.getClass()) == null || (str = cls.getSimpleName()) == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(obj != null ? Integer.valueOf(obj.hashCode()) : Room.USER_FROM_TIMELINE);
        return sb.toString();
    }

    private final String a(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLivePlayerClient2.getRenderView() == null) {
            return "undefine";
        }
        IRenderView renderView = iLivePlayerClient2.getRenderView();
        return ZeusTransformUtils.instanceOf(renderView, SurfaceRenderView.class) ? "surface_view" : ZeusTransformUtils.instanceOf(renderView, KeepSurfaceTextureRenderView.class) ? "keep_surface_texture_view" : "texture_view";
    }

    private final HashMap<String, String> b() {
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        return (hostService == null || !hostService.isLocalTest()) ? new HashMap<>(36) : (HashMap) ZeusTransformUtils.preCheckCast(new LinkedHashMap(36), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
