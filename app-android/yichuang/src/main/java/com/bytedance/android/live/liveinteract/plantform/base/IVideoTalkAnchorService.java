package com.bytedance.android.live.liveinteract.plantform.base;

import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkAnchorContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IVideoTalkAnchorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u0000 22\u00020\u0001:\u00012J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H&J\b\u0010\u0016\u001a\u00020\u0007H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000fH&J\u0016\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0!H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\fH&J\b\u0010$\u001a\u00020\u0003H&J\"\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u0013H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0007H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0007H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0013H&J\u0016\u0010.\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0!H&J\u0018\u0010/\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0007H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u000201H&¨\u00063"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "", "addAnchorPreView", "", "preview", "Landroid/view/View;", "enableTalk", "", "finishVideoTalk", "getAnchorLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "getLastKickOutUserId", "", "getLinkUserInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMixStreamType", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$MixStreamType;", "getReadWaitingListNum", "", "getVideoTalkRoomAnchorWidget", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAnchorLinkWidget;", "isEngineOn", "kickout", "toUserId", "secToUid", "lockPosition", "position", "lockStatus", "permit", "user", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$Callback;", "setLastKickOutUserId", "userId", "showBeautyDialog", "showInviteAndPermitDialog", "currentItem", "requestPage", "silence", "isSelf", "switchAudioByClient", "isSilence", "switchScene", "toScene", "unregistLinkUserCallback", "unsilence", "updatePosition", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IVideoTalkAnchorService {
    public static final a a = a.a;

    void addAnchorPreView(View preview);

    void finishVideoTalk();

    AnchorLinkManager getAnchorLinkManager();

    String getLastKickOutUserId();

    h<d> getLinkUserInfoCenter();

    a.g getMixStreamType();

    boolean isEngineOn();

    void kickout(String toUserId, String secToUid);

    void lockPosition(int position, int lockStatus);

    void permit(d dVar);

    void setLastKickOutUserId(String userId);

    void showBeautyDialog();

    void showInviteAndPermitDialog(int currentItem, String requestPage, int position);

    void silence(String toUserId, boolean isSelf);

    void switchAudioByClient(boolean isSilence);

    void switchScene(int toScene);

    void unsilence(String toUserId, boolean isSelf);

    void updatePosition(long position);

    /* compiled from: IVideoTalkAnchorService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IVideoTalkAnchorService a() {
            r<IVideoTalkAnchorService> service;
            g a2 = j.a("anchor_video_talk");
            if (!ZeusTransformUtils.instanceOf(a2, VideoTalkAnchorContext.class)) {
                a2 = null;
            }
            VideoTalkAnchorContext videoTalkAnchorContext = (VideoTalkAnchorContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((VideoTalkAnchorContext) ZeusTransformUtils.preCheckCast(a2, VideoTalkAnchorContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), VideoTalkAnchorContext.class, "com.byted.broadcast.lite");
            if (videoTalkAnchorContext == null || (service = videoTalkAnchorContext.getService()) == null) {
                return null;
            }
            return (IVideoTalkAnchorService) ZeusTransformUtils.preCheckCast(service.c(), IVideoTalkAnchorService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: IVideoTalkAnchorService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(IVideoTalkAnchorService iVideoTalkAnchorService, int i, String str, int i2, int i3, Object obj) {
            IVideoTalkAnchorService iVideoTalkAnchorService2 = (IVideoTalkAnchorService) ZeusTransformUtils.wrapperContextForParams(iVideoTalkAnchorService, IVideoTalkAnchorService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInviteAndPermitDialog");
            }
            if ((i3 & 4) != 0) {
                i2 = -1;
            }
            iVideoTalkAnchorService2.showInviteAndPermitDialog(i, str, i2);
        }
    }
}
