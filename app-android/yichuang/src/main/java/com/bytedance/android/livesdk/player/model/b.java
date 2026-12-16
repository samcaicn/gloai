package com.bytedance.android.livesdk.player.model;

import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: DataSourceOld.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public String a;
    public Map<String, String> b;
    public LiveStreamType c;

    public b(String str, Map<String, String> map, LiveStreamType liveStreamType) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = str;
        this.b = map2;
        this.c = liveStreamType;
    }
}
