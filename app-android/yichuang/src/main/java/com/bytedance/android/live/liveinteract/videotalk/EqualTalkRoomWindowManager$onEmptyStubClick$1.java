package com.bytedance.android.live.liveinteract.videotalk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: EqualTalkRoomWindowManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "p", "", "invoke", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class EqualTalkRoomWindowManager$onEmptyStubClick$1 extends m implements Function1<Integer, ab> {
    final /* synthetic */ int $position;
    final /* synthetic */ EqualTalkRoomWindowManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EqualTalkRoomWindowManager$onEmptyStubClick$1(EqualTalkRoomWindowManager equalTalkRoomWindowManager, int i) {
        super(1);
        this.this$0 = equalTalkRoomWindowManager;
        this.$position = i;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(Integer num) {
        if (num != null) {
            num.intValue();
            this.this$0.updateLinkerPosition(this.$position);
        }
    }
}
