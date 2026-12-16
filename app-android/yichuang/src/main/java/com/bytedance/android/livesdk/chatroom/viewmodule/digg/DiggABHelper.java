package com.bytedance.android.livesdk.chatroom.viewmodule.digg;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.LowScoreDegradeConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DiggABHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bR\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggABHelper;", "", "()V", "AB_VALUE", "", "getAB_VALUE", "()I", "diggEnabled", "", "getDiggEnabled", "()Z", "diggStyleCountEnable", "getDiggStyleCountEnable", "diggStyleVibeDisable", "getDiggStyleVibeDisable", "diggStyleWeakenEnable", "getDiggStyleWeakenEnable", "hideOthersDiggAnimation", "isAnchor", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggABHelper {
    public static final DiggABHelper a = new DiggABHelper();

    private DiggABHelper() {
    }

    private final int e() {
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_LIKE_AUDIENCE_DIGG_AB_TEST;
        l.b(settingKey, "LiveConfigSettingKeys.LI…IKE_AUDIENCE_DIGG_AB_TEST");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…DIENCE_DIGG_AB_TEST.value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
    }

    public final boolean a() {
        return e() > 0;
    }

    public final boolean b() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE");
        return 1 == (((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() & 1);
    }

    public final boolean c() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE");
        return 4 == (((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() & 4);
    }

    public final boolean d() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE");
        return 8 == (((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() & 8);
    }

    public final boolean a(boolean z) {
        float a2 = q.a(z);
        if (!z) {
            double d = a2;
            SettingKey<LowScoreDegradeConfig> settingKey = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
            if (d >= ((LowScoreDegradeConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LowScoreDegradeConfig.class, "com.byted.broadcast.lite")).getB()) {
                SettingKey<LowScoreDegradeConfig> settingKey2 = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
                l.b(settingKey2, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
                if (d <= ((LowScoreDegradeConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LowScoreDegradeConfig.class, "com.byted.broadcast.lite")).getA()) {
                    SettingKey<LowScoreDegradeConfig> settingKey3 = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
                    l.b(settingKey3, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
                    if (((LowScoreDegradeConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LowScoreDegradeConfig.class, "com.byted.broadcast.lite")).getC()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
