package com.bytedance.sdk.open.aweme.base.openentity.permission;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum DownloadType {
    AllowDownload(1),
    DenyDownload(2);

    public final int type;

    DownloadType(int i) {
        this.type = i;
    }

    public static DownloadType getDownloadType(int i) {
        for (DownloadType downloadType : values()) {
            if (downloadType.type == i) {
                return downloadType;
            }
        }
        return null;
    }

    public static DownloadType valueOf(String str) {
        return (DownloadType) ZeusTransformUtils.preCheckCast(Enum.valueOf(DownloadType.class, str), DownloadType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
