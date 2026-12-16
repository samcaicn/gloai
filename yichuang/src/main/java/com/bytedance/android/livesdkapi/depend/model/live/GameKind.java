package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum GameKind {
    UNKNOWN(0),
    EFFECT(1),
    WMINI(2),
    WGAMEX(3),
    CLOUD(4);

    public int type;

    public static GameKind valueOf(String str) {
        return (GameKind) ZeusTransformUtils.preCheckCast(Enum.valueOf(GameKind.class, str), GameKind.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    GameKind(int i) {
        this.type = i;
    }
}
