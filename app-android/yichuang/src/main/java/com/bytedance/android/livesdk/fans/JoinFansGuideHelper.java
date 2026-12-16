package com.bytedance.android.livesdk.fans;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: JoinFansGuideHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/fans/JoinFansGuideHelper;", "", "()V", "enableJoinFansGuideNew", "", "enableJoinFansGuideV2", "getJoinFansText", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.fans.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class JoinFansGuideHelper {
    public static final JoinFansGuideHelper a = new JoinFansGuideHelper();

    public final boolean a() {
        return false;
    }

    public final boolean b() {
        return false;
    }

    private JoinFansGuideHelper() {
    }

    public final String c() {
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_FANS_GROUP_JOIN_GUIDE_TEXT;
        l.b(settingKey, "LiveSettingKeys.LIVE_FANS_GROUP_JOIN_GUIDE_TEXT");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_FAN…OUP_JOIN_GUIDE_TEXT.value");
        return (String) ZeusTransformUtils.preCheckCast(value, String.class, "com.byted.broadcast.lite");
    }
}
