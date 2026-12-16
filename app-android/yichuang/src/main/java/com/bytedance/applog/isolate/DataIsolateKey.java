package com.bytedance.applog.isolate;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum DataIsolateKey {
    USER_ID(Api.KEY_USER_ID);

    private final String key;

    public static DataIsolateKey valueOf(String str) {
        return (DataIsolateKey) ZeusTransformUtils.preCheckCast(Enum.valueOf(DataIsolateKey.class, str), DataIsolateKey.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    DataIsolateKey(String str) {
        this.key = str;
    }

    public String getKey() {
        return this.key;
    }

    public static DataIsolateKey fromKey(String str) {
        for (DataIsolateKey dataIsolateKey : values()) {
            if (dataIsolateKey.getKey().equals(str)) {
                return dataIsolateKey;
            }
        }
        return null;
    }
}
