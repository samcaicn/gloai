package com.bytedance.sdk.open.aweme.base.openentity.permission;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum PrivateStatus {
    Public(0),
    Private(1),
    Friends(2);

    public final int type;

    PrivateStatus(int i) {
        this.type = i;
    }

    public static PrivateStatus getPrivateStatus(int i) {
        for (PrivateStatus privateStatus : values()) {
            if (privateStatus.type == i) {
                return privateStatus;
            }
        }
        return null;
    }

    public static PrivateStatus valueOf(String str) {
        return (PrivateStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(PrivateStatus.class, str), PrivateStatus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
