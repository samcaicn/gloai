package com.bytedance.android.live.liveinteract.videotalk.adapter;

import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.e.s;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VideoTalkGuestViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "invoke", "com/bytedance/android/live/liveinteract/videotalk/adapter/VideoTalkGuestViewHolder$bindView$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkGuestViewHolder$bindView$$inlined$let$lambda$1 extends m implements Function1<View, ab> {
    final /* synthetic */ d $linkPlayerInfo$inlined;
    final /* synthetic */ VideoTalkGuestViewHolder this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkGuestViewHolder$bindView$$inlined$let$lambda$1(VideoTalkGuestViewHolder videoTalkGuestViewHolder, d dVar) {
        super(1);
        this.this$0 = videoTalkGuestViewHolder;
        this.$linkPlayerInfo$inlined = dVar;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(View view) {
        l.d(view, "view");
        if (this.this$0.getType() == 0) {
            if (this.$linkPlayerInfo$inlined.D) {
                return;
            }
            this.$linkPlayerInfo$inlined.D = true;
            s callback = this.this$0.getCallback();
            if (callback != null) {
                callback.accept(this.$linkPlayerInfo$inlined);
                return;
            }
            return;
        }
        if (this.$linkPlayerInfo$inlined.C) {
            return;
        }
        this.$linkPlayerInfo$inlined.C = true;
        s callback2 = this.this$0.getCallback();
        if (callback2 != null) {
            callback2.invite(this.$linkPlayerInfo$inlined);
        }
    }
}
