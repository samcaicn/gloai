package com.bytedance.android.livesdk.utils.landscape;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LandscapePublicScreenUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u000bH\u0007J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0007R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/utils/landscape/LandscapePublicScreenUtils;", "", "()V", "landscapePublicScreenMode", "", "kotlin.jvm.PlatformType", "getLandscapePublicScreenMode", "()Ljava/lang/Integer;", "splitModeMarginRight", "", "isBubbleMode", "", "isAnchor", "isDanmakuMode", "isEnableLandscapeChat", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isOldMode", "isSpiltMode", "isMediaRoom", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LandscapePublicScreenUtils {
    public static final LandscapePublicScreenUtils a = new LandscapePublicScreenUtils();

    @JvmStatic
    public static final boolean a(boolean z) {
        return false;
    }

    @JvmStatic
    public static final boolean a(boolean z, boolean z2) {
        return z2;
    }

    @JvmStatic
    public static final boolean b(boolean z) {
        return true;
    }

    private LandscapePublicScreenUtils() {
    }

    private final Integer b() {
        SettingKey settingKey = LiveSettingKeys.LIVE_LANDSCAPE_PUBLIC_SCREEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_LANDSCAPE_PUBLIC_SCREEN_STYLE");
        return (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @JvmStatic
    public static final boolean a() {
        l.b(a.b(), "landscapePublicScreenMode");
        return !j.a(new int[]{1, 2, 3}, r1.intValue());
    }

    @JvmStatic
    public static final boolean a(Room room) {
        if ((room != null ? room.mRoomAuthStatus : null) != null) {
            RoomAuthStatus roomAuthStatus = room.mRoomAuthStatus;
            l.b(roomAuthStatus, "room.mRoomAuthStatus");
            if (roomAuthStatus.isEnableLandscapeChat()) {
                RoomAuthStatus roomAuthStatus2 = room.mRoomAuthStatus;
                l.b(roomAuthStatus2, "room.mRoomAuthStatus");
                if (roomAuthStatus2.isEnableChat()) {
                    return true;
                }
            }
        }
        return false;
    }
}
