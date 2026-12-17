package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkAdminContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IVideoTalkAdminService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H&J\"\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0005H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAdminService;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkGuestService;", "getAdminLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "getReadWaitingListNum", "", "invite", "", "roomId", "", "uid", "", "secUid", "layout", "kickOut", "userId", "permit", "user", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "showInviteAndPermitDialog", "currentItem", "requestPage", "position", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IVideoTalkAdminService extends IVideoTalkGuestService {
    public static final a a = a.a;

    AdminLinkManager getAdminLinkManager();

    void invite(long roomId, String uid, String secUid, int layout);

    void kickOut(String userId, String secUid);

    void permit(d dVar);

    void showInviteAndPermitDialog(int currentItem, String requestPage, int position);

    /* compiled from: IVideoTalkAdminService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAdminService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAdminService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IVideoTalkAdminService a() {
            r<IVideoTalkAdminService> service;
            g a2 = j.a("admin_video_talk");
            if (!ZeusTransformUtils.instanceOf(a2, VideoTalkAdminContext.class)) {
                a2 = null;
            }
            VideoTalkAdminContext videoTalkAdminContext = (VideoTalkAdminContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((VideoTalkAdminContext) ZeusTransformUtils.preCheckCast(a2, VideoTalkAdminContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), VideoTalkAdminContext.class, "com.byted.broadcast.lite");
            if (videoTalkAdminContext == null || (service = videoTalkAdminContext.getService()) == null) {
                return null;
            }
            return (IVideoTalkAdminService) ZeusTransformUtils.preCheckCast(service.c(), IVideoTalkAdminService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: IVideoTalkAdminService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(IVideoTalkAdminService iVideoTalkAdminService, int i, String str, int i2, int i3, Object obj) {
            IVideoTalkAdminService iVideoTalkAdminService2 = (IVideoTalkAdminService) ZeusTransformUtils.wrapperContextForParams(iVideoTalkAdminService, IVideoTalkAdminService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInviteAndPermitDialog");
            }
            if ((i3 & 4) != 0) {
                i2 = -1;
            }
            iVideoTalkAdminService2.showInviteAndPermitDialog(i, str, i2);
        }
    }
}
