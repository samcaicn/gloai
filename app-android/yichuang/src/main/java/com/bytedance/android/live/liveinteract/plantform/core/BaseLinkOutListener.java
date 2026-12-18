package com.bytedance.android.live.liveinteract.plantform.core;

import com.bytedance.android.live.liveinteract.plantform.model.b;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.model.interact.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkOutManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J0\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J(\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\u0012\u0010\u001a\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001a\u0010$\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "Lcom/bytedance/android/live/liveinteract/plantform/core/ILinkOutListener;", "()V", "onApplyFailed", "", "throwable", "", "onApplySuccess", "targetRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onCancelInviteFailed", "startTime", "", "onCancelInviteSuccess", "channelId", "toRoomId", "secToUserId", "", "cancelType", "", "onInviteFailed", "onInviteSuccess", "inviteResult", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "inviteType", "onKickOut", "onPermitFailed", "onPermitSuccess", "permitData", "Lcom/bytedance/android/live/liveinteract/plantform/model/AnchorPermitData;", "onReceiveApply", "linkerMessage", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onReceiveCancel", "onReceiveInvite", "onReceiveReply", "onReplyFailed", "onReplySuccess", "replyResult", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkReplyResult;", "replyStats", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BaseLinkOutListener implements ILinkOutListener {
    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(long j, long j2, String str, int i, long j3) {
        l.d(str, "secToUserId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(b bVar) {
        l.d(bVar, "permitData");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(g gVar, int i, long j) {
        l.d(gVar, "replyResult");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(ch chVar) {
        l.d(chVar, "linkerMessage");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(Room room) {
        l.d(room, "targetRoom");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(Room room, o oVar, int i, long j) {
        l.d(room, "targetRoom");
        l.d(oVar, "inviteResult");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void a(Throwable th, long j) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void b(ch chVar) {
        l.d(chVar, "linkerMessage");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void b(Throwable th) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void b(Throwable th, long j) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void c(ch chVar) {
        l.d(chVar, "linkerMessage");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void c(Throwable th, long j) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void c_(Throwable th) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void d() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
    public void d(ch chVar) {
        l.d(chVar, "linkerMessage");
    }
}
