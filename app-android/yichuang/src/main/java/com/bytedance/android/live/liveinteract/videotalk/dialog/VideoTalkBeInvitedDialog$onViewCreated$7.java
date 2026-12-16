package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: VideoTalkBeInvitedDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class VideoTalkBeInvitedDialog$onViewCreated$7 extends m implements Function1<View, ab> {
    final /* synthetic */ VideoTalkBeInvitedDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkBeInvitedDialog$onViewCreated$7(VideoTalkBeInvitedDialog videoTalkBeInvitedDialog) {
        super(1);
        this.this$0 = videoTalkBeInvitedDialog;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(View view) {
        ca mLinkMicMsg;
        l.d(view, "it");
        if (!a.f()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
            this.this$0.dismiss();
            return;
        }
        Room mRoom = this.this$0.getMRoom();
        if (mRoom == null || (mLinkMicMsg = this.this$0.getMLinkMicMsg()) == null) {
            return;
        }
        IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
        if (a != null) {
            long id = mRoom.getId();
            String str = mLinkMicMsg.d;
            l.b(str, "msg.openId");
            a.reply(id, str, dq.Agree.ordinal(), 2);
        }
        this.this$0.dismiss();
    }
}
