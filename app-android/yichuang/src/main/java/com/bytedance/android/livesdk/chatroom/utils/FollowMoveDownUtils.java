package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FollowMoveDownUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/FollowMoveDownUtils;", "", "()V", "isFollowButtonStyleV1", "", "isFollowButtonStyleV2", "isFollowMoveDownStyle", "isPortraitNewStyleV1", "isPortraitNewStyleV2", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FollowMoveDownUtils {
    public static final FollowMoveDownUtils a = new FollowMoveDownUtils();

    public final boolean a() {
        return false;
    }

    private FollowMoveDownUtils() {
    }

    public final boolean b() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            return true;
        }
        SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey2, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num2 != null && num2.intValue() == 2;
    }

    public final boolean c() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 3) {
            SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
            l.b(settingKey2, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 == null || num2.intValue() != 4) {
                return false;
            }
        }
        return true;
    }

    public final boolean d() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            return true;
        }
        SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey2, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num2 != null && num2.intValue() == 3;
    }

    public final boolean e() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        l.b(settingKey, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 2) {
            SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
            l.b(settingKey2, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 == null || num2.intValue() != 4) {
                return false;
            }
        }
        return true;
    }
}
