package com.bytedance.android.live.liveinteract.videotalk.widget;

import com.bytedance.android.live.liveinteract.api.b.c.b;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: VideoTalkRoomGuestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomGuestWidget$checkAndApply$1", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "onFailure", "", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "result", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkRoomGuestWidget$checkAndApply$1 implements Consumer<LinkCheckResult> {
    final /* synthetic */ b $applyType;
    final /* synthetic */ String $fromSource;
    final /* synthetic */ int $layout;
    final /* synthetic */ int $linkType;
    final /* synthetic */ int $position;
    final /* synthetic */ w.b $type;
    final /* synthetic */ VideoTalkRoomGuestWidget this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoTalkRoomGuestWidget$checkAndApply$1(VideoTalkRoomGuestWidget videoTalkRoomGuestWidget, int i, w.b bVar, int i2, int i3, b bVar2, String str) {
        this.this$0 = videoTalkRoomGuestWidget;
        this.$linkType = i;
        this.$type = bVar;
        this.$position = i2;
        this.$layout = i3;
        this.$applyType = bVar2;
        this.$fromSource = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        onResult2(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0049, code lost:
    
        r8 = r7.this$0.mInviteAndPermitDialog;
     */
    /* renamed from: onResult, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResult2(com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams r8, com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult r9) {
        /*
            r7 = this;
            java.lang.String r9 = "params"
            kotlin.jvm.internal.l.d(r8, r9)
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r8 = com.bytedance.android.livesdk.ao.b.eu
            java.lang.String r9 = "LivePluginProperties.VIDEO_TALK_ONLY_ACCEPT_FOLLOW"
            kotlin.jvm.internal.l.b(r8, r9)
            java.lang.Object r8 = r8.getValue()
            java.lang.String r9 = "LivePluginProperties.VID…_ONLY_ACCEPT_FOLLOW.value"
            kotlin.jvm.internal.l.b(r8, r9)
            java.lang.Class<java.lang.Boolean> r9 = java.lang.Boolean.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r0)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r9 = 1
            if (r8 == 0) goto L5f
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.livesdkapi.depend.model.live.Room r8 = r8.getRoom()
            com.bytedance.android.live.base.model.user.User r8 = r8.getOwner()
            java.lang.String r1 = "room.owner"
            kotlin.jvm.internal.l.b(r8, r1)
            boolean r8 = r8.isFollowing()
            if (r8 != 0) goto L5f
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a r8 = com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$getMInviteAndPermitDialog$p(r8)
            if (r8 == 0) goto L54
            boolean r8 = r8.isShowing()
            if (r8 != r9) goto L54
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a r8 = com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$getMInviteAndPermitDialog$p(r8)
            if (r8 == 0) goto L54
            r8.dismiss()
        L54:
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$setFollowApply$p(r8, r9)
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$showFollowGuideDialog(r8)
            goto Lbb
        L5f:
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            r1 = 0
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$setFollowApply$p(r8, r1)
            com.bytedance.android.live.linkpk.d r8 = com.bytedance.android.live.linkpk.d.h()
            java.lang.String r1 = "LinkInRoomDataHolder.inst()"
            kotlin.jvm.internal.l.b(r8, r1)
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r2 = r7.this$0
            com.bytedance.android.live.liveinteract.api.b.c.b r2 = com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$getMApplyType$p(r2)
            r8.a(r2)
            com.bytedance.android.live.linkpk.d r8 = com.bytedance.android.live.linkpk.d.h()
            kotlin.jvm.internal.l.b(r8, r1)
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r1 = r7.this$0
            com.bytedance.android.live.liveinteract.api.b.c.c r1 = com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$getMMatchType$p(r1)
            r8.a(r1)
            int r8 = r7.$linkType
            if (r8 != r9) goto L9e
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r9 = r7.this$0
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$checkAndApply$1$onResult$1 r1 = new com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$checkAndApply$1$onResult$1
            r1.<init>()
            java.lang.Class<com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog$Callback> r2 = com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r0)
            com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog$Callback r0 = (com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback) r0
            r9.showBeautyDialog(r8, r0)
            goto Lbb
        L9e:
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            com.bytedance.android.live.liveinteract.plantform.d.h r0 = r8.getLinkManager()
            if (r0 == 0) goto Lbb
            kotlin.jvm.internal.w$b r8 = r7.$type
            int r1 = r8.a
            int r2 = r7.$position
            int r3 = r7.$layout
            com.bytedance.android.live.liveinteract.api.b.c.b r4 = r7.$applyType
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget r8 = r7.this$0
            boolean r5 = com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.access$isFollowApply$p(r8)
            java.lang.String r6 = r7.$fromSource
            r0.a(r1, r2, r3, r4, r5, r6)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$checkAndApply$1.onResult2(com.bytedance.android.live.liveinteract.plantform.f.b.b, com.bytedance.android.live.liveinteract.plantform.f.b.c):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onFailure(BaseCheckException baseCheckException) {
        l.d(baseCheckException, "exception");
        if (baseCheckException.getC() == BaseCheckException.a.ServerPermission) {
            c<Integer> cVar = com.bytedance.android.livesdk.ao.b.gc;
            l.b(cVar, "LivePluginProperties.VIDEO_TALK_OPENED_CAMERA");
            cVar.setValue(2);
        }
    }
}
