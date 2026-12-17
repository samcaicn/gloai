package com.bytedance.android.livesdk.chatroom.paidlive;

import android.os.Bundle;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: PaidLiveUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/paidlive/PaidLiveUtils;", "", "()V", "isPaidLive", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "bundle", "Landroid/os/Bundle;", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.RoomContext.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PaidLiveUtils {
    public static final PaidLiveUtils a = new PaidLiveUtils();

    private PaidLiveUtils() {
    }

    public static /* synthetic */ boolean a(Room room, Bundle bundle, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        return a(room, bundle);
    }

    @JvmStatic
    public static final boolean a(Room room, Bundle bundle) {
        if (room == null) {
            return (bundle != null ? bundle.getBoolean("paid_room", false) : false) || (bundle != null ? bundle.getBoolean("paid_live_temp_watch_end", false) : false);
        }
        return room.isPaidLive();
    }
}
