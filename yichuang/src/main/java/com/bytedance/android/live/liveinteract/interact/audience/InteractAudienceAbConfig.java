package com.bytedance.android.live.liveinteract.interact.audience;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorABMap;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceAbConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAbConfig;", "", "()V", "ANCHOR_ALL", "", "ANCHOR_APPLY_OPT", "ANCHOR_INVITE_OPT", "AUDIENCE_ALL", "AUDIENCE_APPLY_DIALOG", "AUDIENCE_APPLY_REASON", "anchorConfig", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "audienceConfig", "disableApplyDialog", "", "enableApplyOpt", "enableApplyReason", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enableInviteOpt", "getLinkMode", "currentMode", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceAbConfig {

    /* renamed from: a, reason: collision with root package name */
    public static final InteractAudienceAbConfig f5377a = new InteractAudienceAbConfig();

    /* renamed from: b, reason: collision with root package name */
    private static final Integer f5378b;

    /* renamed from: c, reason: collision with root package name */
    private static final Integer f5379c;

    static {
        SettingKey settingKey = LiveSettingKeys.INTERACT_AUDIENCE_OPT_GROUP;
        l.b(settingKey, "LiveSettingKeys.INTERACT_AUDIENCE_OPT_GROUP");
        f5378b = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey settingKey2 = LiveSettingKeys.INTERACT_ANCHOR_OPT_GROUP;
        l.b(settingKey2, "LiveSettingKeys.INTERACT_ANCHOR_OPT_GROUP");
        f5379c = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
    }

    private InteractAudienceAbConfig() {
    }

    public final boolean a() {
        Integer num = f5378b;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return num != null && num.intValue() == 3;
    }

    public final boolean a(Room room) {
        l.d(room, "room");
        if (room.isThirdParty) {
            return false;
        }
        AnchorABMap anchorABMap = room.anchorAbMap;
        Integer valueOf = anchorABMap != null ? Integer.valueOf(anchorABMap.audienceOpt) : null;
        return (valueOf != null && valueOf.intValue() == 1) || (valueOf != null && valueOf.intValue() == 3);
    }

    public final boolean b() {
        Integer num = f5379c;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return num != null && num.intValue() == 3;
    }

    public final boolean c() {
        Integer num = f5379c;
        return (num != null && num.intValue() == 2) || (num != null && num.intValue() == 3);
    }
}
