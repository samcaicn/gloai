package com.bytedance.android.live.liveinteract.videotalk.ui;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: VideoCameraRoomWindowManagerV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "p", "", "invoke", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class VideoCameraRoomWindowManagerV2$onEmptyStubClick$1 extends m implements Function1<Integer, ab> {
    final /* synthetic */ VideoCameraRoomWindowManagerV2 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCameraRoomWindowManagerV2$onEmptyStubClick$1(VideoCameraRoomWindowManagerV2 videoCameraRoomWindowManagerV2) {
        super(1);
        this.this$0 = videoCameraRoomWindowManagerV2;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(Integer num) {
        if (num != null) {
            this.this$0.updateLinkerPosition(num.intValue());
        }
    }
}
