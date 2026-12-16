package com.bytedance.android.live.liveinteract.videotalk.widget;

import com.bytedance.android.live.liveinteract.videotalk.VideoTalkAdminContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.c.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.x;

/* compiled from: VideoTalkRoomGuestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/videotalk/VideoTalkAdminContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final /* synthetic */ class VideoTalkRoomGuestWidget$onCreate$pair2$1 extends j implements Function0<VideoTalkAdminContext> {
    public static final VideoTalkRoomGuestWidget$onCreate$pair2$1 INSTANCE = new VideoTalkRoomGuestWidget$onCreate$pair2$1();

    VideoTalkRoomGuestWidget$onCreate$pair2$1() {
        super(0);
    }

    public final String getName() {
        return "<init>";
    }

    public final d getOwner() {
        return x.b(VideoTalkAdminContext.class);
    }

    public final String getSignature() {
        return "<init>()V";
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final VideoTalkAdminContext m21invoke() {
        return new VideoTalkAdminContext();
    }
}
