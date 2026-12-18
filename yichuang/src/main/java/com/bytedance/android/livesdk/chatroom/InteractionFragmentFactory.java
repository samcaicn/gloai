package com.bytedance.android.livesdk.chatroom;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: InteractionFragmentFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/InteractionFragmentFactory;", "", "()V", "createFragment", "Lcom/bytedance/android/live/room/IInteractionFragment;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isPortrait", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractionFragmentFactory {
    public static final InteractionFragmentFactory a = new InteractionFragmentFactory();

    private InteractionFragmentFactory() {
    }

    @JvmStatic
    public static final com.bytedance.android.live.room.e a(Room room, boolean z) {
        l.d(room, "room");
        if (z) {
            return (com.bytedance.android.live.room.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.g_.c(), com.bytedance.android.live.room.e.class, "com.byted.broadcast.lite");
        }
        return (com.bytedance.android.live.room.e) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.g_.b(), com.bytedance.android.live.room.e.class, "com.byted.broadcast.lite");
    }
}
