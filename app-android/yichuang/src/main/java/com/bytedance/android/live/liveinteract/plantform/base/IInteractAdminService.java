package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.c.a.g;
import com.bytedance.c.a.j;
import com.bytedance.c.a.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IInteractAdminService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H&J\"\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bH&J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0007H&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractGuestService;", "getAdminLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "getReadWaitingListNum", "", "invite", "", "roomId", "", "uid", "", "secUid", "layout", "kickOut", "userId", "reqFrom", "permit", "user", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "resetReadWaitingList", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IInteractAdminService extends IInteractGuestService {
    public static final a a = a.a;

    void a(d dVar);

    AdminLinkManager c();

    void invite(long roomId, String uid, String secUid, int layout);

    void kickOut(String userId, String secUid, String reqFrom);

    /* compiled from: IInteractAdminService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IInteractAdminService a() {
            r a2;
            g a3 = j.a("interact_admin_service");
            if (!ZeusTransformUtils.instanceOf(a3, com.bytedance.android.live.liveinteract.interact.audience.a.a.class)) {
                a3 = null;
            }
            com.bytedance.android.live.liveinteract.interact.audience.a.a aVar = (com.bytedance.android.live.liveinteract.interact.audience.a.a) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((com.bytedance.android.live.liveinteract.interact.audience.a.a) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.liveinteract.interact.audience.a.a.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), com.bytedance.android.live.liveinteract.interact.audience.a.a.class, "com.byted.broadcast.lite");
            if (aVar == null || (a2 = aVar.a()) == null) {
                return null;
            }
            return (IInteractAdminService) ZeusTransformUtils.preCheckCast(a2.c(), IInteractAdminService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: IInteractAdminService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(IInteractAdminService iInteractAdminService, String str, String str2, String str3, int i, Object obj) {
            IInteractAdminService iInteractAdminService2 = (IInteractAdminService) ZeusTransformUtils.wrapperContextForParams(iInteractAdminService, IInteractAdminService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: kickOut");
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            iInteractAdminService2.kickOut(str, str2, str3);
        }
    }
}
