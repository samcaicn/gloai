package com.bytedance.android.livesdk.broadcast.lottery;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LotteryDataSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0015\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"clearRoomLotteryId", "", "getRoomLotteryId", "", "roomId", "", "getSp", "Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "saveRoomLotteryId", "lotteryId", "(Ljava/lang/Long;)V", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class b {
    private static final Property<Long> b(String str) {
        return new Property<>("tob_broadcast_lottery", str, 0L);
    }

    public static final void a(Long l) {
        IService a = e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String idStr = currentRoom != null ? currentRoom.getIdStr() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(idStr, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        b(idStr).setValue(l);
    }

    public static final void a() {
        a((Long) null);
    }

    public static final long a(String str) {
        l.d(str, "roomId");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return 0L;
        }
        Object value = b(str).getValue();
        l.b(value, "getSp(roomId).value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue();
    }
}
