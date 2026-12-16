package com.bytedance.ies.web.jsbridge2;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PermissionGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum ah {
    PUBLIC,
    PROTECTED,
    PRIVATE,
    SECURE;

    public static ah valueOf(String str) {
        return (ah) ZeusTransformUtils.preCheckCast(Enum.valueOf(ah.class, str), ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static ah a(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        if (TextUtils.equals(BridgePrivilege.PROTECTED, lowerCase)) {
            return PROTECTED;
        }
        if (TextUtils.equals(BridgePrivilege.PRIVATE, lowerCase)) {
            return PRIVATE;
        }
        if (TextUtils.equals("secure", lowerCase)) {
            return SECURE;
        }
        return PUBLIC;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this == PRIVATE ? BridgePrivilege.PRIVATE : this == PROTECTED ? BridgePrivilege.PROTECTED : this == SECURE ? "secure" : BridgePrivilege.PUBLIC;
    }
}
