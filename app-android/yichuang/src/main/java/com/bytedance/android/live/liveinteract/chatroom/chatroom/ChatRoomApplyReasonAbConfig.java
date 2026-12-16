package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: ChatRoomApplyReasonAbConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\b\u0010\r\u001a\u00020\nH\u0007J\u0006\u0010\u000e\u001a\u00020\u0004R\u0018\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0018\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0018\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ChatRoomApplyReasonAbConfig;", "", "()V", "VIDEO_ANCHOR_APPLY_REASON_ENABLE", "", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "VIDEO_AUDIENCE_APPLY_REASON_ENABLE", "VIDEO_FAST_MATCH_ENTRY_STYLE", "enableApplyReason", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enableFastMatch", "getFastMatchEntryStyle", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ChatRoomApplyReasonAbConfig {

    /* renamed from: a, reason: collision with root package name */
    public static final ChatRoomApplyReasonAbConfig f4519a = new ChatRoomApplyReasonAbConfig();

    /* renamed from: b, reason: collision with root package name */
    private static final Integer f4520b;

    /* renamed from: c, reason: collision with root package name */
    private static final Integer f4521c;
    private static final Integer d;

    @JvmStatic
    public static final boolean a(Room room) {
        return false;
    }

    static {
        SettingKey settingKey = LiveSettingKeys.VIDEO_FAST_MATCH_ENTRY_STYLE;
        l.b(settingKey, "LiveSettingKeys.VIDEO_FAST_MATCH_ENTRY_STYLE");
        f4520b = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey settingKey2 = LiveSettingKeys.VIDEO_AUDIENCE_APPLY_REASON_ENABLE;
        l.b(settingKey2, "LiveSettingKeys.VIDEO_AUDIENCE_APPLY_REASON_ENABLE");
        f4521c = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey settingKey3 = LiveSettingKeys.VIDEO_ANCHOR_APPLY_REASON_ENABLE;
        l.b(settingKey3, "LiveSettingKeys.VIDEO_ANCHOR_APPLY_REASON_ENABLE");
        d = (Integer) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Integer.class, "com.byted.broadcast.lite");
    }

    private ChatRoomApplyReasonAbConfig() {
    }

    @JvmStatic
    public static final boolean a() {
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        if (currentScene != 8 && currentScene != 12) {
            return false;
        }
        SettingKey settingKey = LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_BIG…Y_ENABLE_FAST_MATCH.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
