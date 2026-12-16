package com.bytedance.android.livesdk.config.setting;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarDynamicConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/config/setting/ToolbarDynamicConfig;", "", "()V", "isV1Open", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarDynamicConfig {
    public static final ToolbarDynamicConfig a = new ToolbarDynamicConfig();

    private ToolbarDynamicConfig() {
    }

    @JvmStatic
    public static final boolean a() {
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_DYNAMIC_TOOLBAR_MODIFY_V1;
        l.b(settingKey, "LiveConfigSettingKeys.LI…DYNAMIC_TOOLBAR_MODIFY_V1");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…C_TOOLBAR_MODIFY_V1.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
