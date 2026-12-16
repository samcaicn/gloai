package com.bytedance.android.live.liveinteract.plantform.base;

import android.view.SurfaceView;
import com.bytedance.android.live.liveinteract.interact.audience.a.c;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.c.a.g;
import com.bytedance.c.a.j;
import com.bytedance.c.a.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IInteractGuestService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u0000 !2\u00020\u0001:\u0001!J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0005H&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\b\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\bH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0014H&J(\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\fH&J\b\u0010 \u001a\u00020\u0003H&¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractGuestService;", "", "apply", "", "linkType", "", "applySource", "fromSource", "", "cancelApply", "disconnect", "getAnchorSurfaceView", "Landroid/view/SurfaceView;", "getAudienceOnLineCount", "getGuestLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "isEngineOn", "", "leaveChannel", "reqFrom", "onSplitAreaShowChanged", "isShow", "reply", "roomId", "", "secToUserId", "replyType", "resetAnchorSurfaceView", "view", "showApplyDialog", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IInteractGuestService {
    public static final a b = a.a;

    void a(int i, int i2, String str);

    void a(long j, String str, int i, int i2);

    void a(SurfaceView surfaceView);

    SurfaceView b();

    void b(boolean z);

    void d();

    void e();

    boolean f();

    int g();

    h<d> getLinkUserCenter();

    void leaveChannel(String reqFrom);

    /* compiled from: IInteractGuestService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractGuestService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractGuestService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IInteractGuestService a() {
            r a2;
            g a3 = j.a("interact_guest_service");
            if (!ZeusTransformUtils.instanceOf(a3, c.class)) {
                a3 = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((c) ZeusTransformUtils.preCheckCast(a3, c.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), c.class, "com.byted.broadcast.lite");
            if (cVar == null || (a2 = cVar.a()) == null) {
                return null;
            }
            return (IInteractGuestService) ZeusTransformUtils.preCheckCast(a2.c(), IInteractGuestService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: IInteractGuestService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(IInteractGuestService iInteractGuestService, String str, int i, Object obj) {
            IInteractGuestService iInteractGuestService2 = (IInteractGuestService) ZeusTransformUtils.wrapperContextForParams(iInteractGuestService, IInteractGuestService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: leaveChannel");
            }
            if ((i & 1) != 0) {
                str = "";
            }
            iInteractGuestService2.leaveChannel(str);
        }
    }
}
