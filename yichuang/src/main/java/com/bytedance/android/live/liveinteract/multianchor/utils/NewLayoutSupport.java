package com.bytedance.android.live.liveinteract.multianchor.utils;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SupportUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/utils/NewLayoutSupport;", "", "()V", "support", "", ILivePushWrapper.ClickTypeWrapper.LIVE, "Lcom/bytedance/android/live/liveinteract/multianchor/utils/LiveType;", "device", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;", "isPortrait", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NewLayoutSupport {

    /* renamed from: a, reason: collision with root package name */
    public static final NewLayoutSupport f5716a = new NewLayoutSupport();

    private NewLayoutSupport() {
    }

    public final boolean a(LiveType liveType, DeviceType deviceType, boolean z) {
        l.d(liveType, ILivePushWrapper.ClickTypeWrapper.LIVE);
        l.d(deviceType, "device");
        if (deviceType == DeviceType.PAD && !a.a()) {
            return false;
        }
        if (liveType == LiveType.PC_LIVE) {
            return true;
        }
        if (liveType == LiveType.VIDEO) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_MOBILE_ROOM_MULTI_ANCHOR_REFACT;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_ROOM_MULTI_ANCHOR_REFACT");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…MULTI_ANCHOR_REFACT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
