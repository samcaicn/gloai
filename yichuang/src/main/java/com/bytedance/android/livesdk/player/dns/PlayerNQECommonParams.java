package com.bytedance.android.livesdk.player.dns;

import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.NetworkQuality;
import com.bytedance.ttnet.TTNetInit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* compiled from: PlayerNQECommonParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/dns/PlayerNQECommonParams;", "", "()V", "build", "Lorg/json/JSONObject;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerNQECommonParams {
    public static final PlayerNQECommonParams a = new PlayerNQECommonParams();

    private PlayerNQECommonParams() {
    }

    @JvmStatic
    public static final JSONObject a() {
        Map<String, String> nqeParams;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            NetworkQuality networkQuality = TTNetInit.getNetworkQuality();
            map.put("http_rtt", Integer.valueOf(networkQuality.httpRttMs));
            map.put("tcp_rtt", Integer.valueOf(networkQuality.transportRttMs));
            map.put("quic_rtt", Integer.valueOf(networkQuality.transportRttMs));
            map.put("downstream_throughput_kbps", Integer.valueOf(networkQuality.downstreamThroughputKbps));
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            Map map2 = null;
            if (hostService != null && (nqeParams = hostService.nqeParams()) != null) {
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(ak.a(nqeParams.size())), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(nqeParams.entrySet(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                    Object key = ((Map.Entry) ZeusTransformUtils.preCheckCast(obj, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getKey();
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(obj, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Object c = n.c((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    if (c == null) {
                        String str = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        c = str != null ? n.b(str) : null;
                    }
                    if (c == null) {
                        c = entry.getValue();
                    }
                    map3.put(key, c);
                }
                map2 = map3;
            }
            if (map2 == null) {
                map2 = ak.a();
            }
            map.putAll(map2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JSONObject(map);
    }
}
