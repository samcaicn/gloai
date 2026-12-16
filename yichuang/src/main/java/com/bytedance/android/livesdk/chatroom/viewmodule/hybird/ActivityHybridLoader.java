package com.bytedance.android.livesdk.chatroom.viewmodule.hybird;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: ActivityHybridLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/ActivityHybridLoader;", "", "()V", "getHybridHybridView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ActivityHybridLoader {
    public static final ActivityHybridLoader a = new ActivityHybridLoader();

    private ActivityHybridLoader() {
    }

    @JvmStatic
    public static final IActivityHybridComponent a() {
        return (IActivityHybridComponent) ZeusTransformUtils.preCheckCast(new ActivityAnnieHybrid(), IActivityHybridComponent.class, "com.byted.broadcast.lite");
    }
}
