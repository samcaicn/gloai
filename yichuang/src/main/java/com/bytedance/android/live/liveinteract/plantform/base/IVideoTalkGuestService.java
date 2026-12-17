package com.bytedance.android.live.liveinteract.plantform.base;

import android.view.SurfaceView;
import com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkGuestContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IVideoTalkGuestService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 <2\u00020\u0001:\u0001<J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H&J\b\u0010\u0015\u001a\u00020\u0005H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u0018\u001a\u00020\rH&J\b\u0010\u0019\u001a\u00020\rH&J\b\u0010\u001a\u001a\u00020\rH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H&J0\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\bH&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H&J(\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u000fH&J\u001a\u0010/\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u000100H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\bH&J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\rH&J\u0010\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u000209H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H&J\u0010\u0010;\u001a\u00020\u00032\u0006\u00104\u001a\u00020\bH&¨\u0006="}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkGuestService;", "", "apply", "", "position", "", "source", "from", "", "cancelApply", "disconnect", "disconnectSource", "needToastWhenSuccess", "", "getAnchorSurfaceView", "Landroid/view/SurfaceView;", "getGuestLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "getLinkUserInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getSelfSilenceType", "guestLinkView", "Lcom/bytedance/android/live/broadcast/api/widget/IVideoTalkLinkView;", "isCameraFront", "isCameraOn", "isEngineOn", "lockPosition", "lockStatus", "matchApply", "applySource", "applyType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkApplyType;", "matchType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "fromSource", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$PlayerCallback;", "reply", "roomId", "", "secToUserId", "replyType", "linkType", "resetAnchorSurfaceView", "view", "showBeautyDialog", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "showInviteDialog", "requestPage", "silence", "toUserId", "switchAudioByClient", "isSilence", "switchScene", "linkMicMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "unregistLinkUserCallback", "unsilence", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IVideoTalkGuestService {
    public static final a b = a.a;

    void apply(int position, int source, String from);

    void cancelApply();

    void disconnect(int disconnectSource, boolean needToastWhenSuccess);

    SurfaceView getAnchorSurfaceView();

    GuestLinkManager getGuestLinkManager();

    h<d> getLinkUserInfoCenter();

    int getSelfSilenceType();

    boolean isCameraFront();

    boolean isEngineOn();

    void lockPosition(int position, int lockStatus);

    void matchApply(int i, int i2, b bVar, c cVar, String str);

    void reply(long roomId, String secToUserId, int replyType, int linkType);

    void resetAnchorSurfaceView(SurfaceView view);

    void showInviteDialog(String requestPage);

    void silence(String toUserId);

    void switchAudioByClient(boolean isSilence);

    void switchScene(ca caVar);

    void unsilence(String toUserId);

    /* compiled from: IVideoTalkGuestService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkGuestService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkGuestService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IVideoTalkGuestService a() {
            r<IVideoTalkGuestService> service;
            g a2 = j.a("guest_video_talk");
            if (!ZeusTransformUtils.instanceOf(a2, VideoTalkGuestContext.class)) {
                a2 = null;
            }
            VideoTalkGuestContext videoTalkGuestContext = (VideoTalkGuestContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((VideoTalkGuestContext) ZeusTransformUtils.preCheckCast(a2, VideoTalkGuestContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), VideoTalkGuestContext.class, "com.byted.broadcast.lite");
            if (videoTalkGuestContext == null || (service = videoTalkGuestContext.getService()) == null) {
                return null;
            }
            return (IVideoTalkGuestService) ZeusTransformUtils.preCheckCast(service.c(), IVideoTalkGuestService.class, "com.byted.broadcast.lite");
        }
    }
}
