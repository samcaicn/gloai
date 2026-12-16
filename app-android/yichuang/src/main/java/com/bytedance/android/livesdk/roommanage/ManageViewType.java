package com.bytedance.android.livesdk.roommanage;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RoomManageDiFactories.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/roommanage/ManageViewType;", "", "(Ljava/lang/String;I)V", "PERMISSION_SETTING_VIEW", "ADMIN_LIST_VIEW", "MANAGE_LIST_VIEW", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.roommanage.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum ManageViewType {
    PERMISSION_SETTING_VIEW,
    ADMIN_LIST_VIEW,
    MANAGE_LIST_VIEW;

    public static ManageViewType valueOf(String str) {
        return (ManageViewType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ManageViewType.class, str), ManageViewType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
