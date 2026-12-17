package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IInteractAnchorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\b\u0010\r\u001a\u00020\tH&J(\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\u0015H&J$\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAnchorService;", "", "finishInteract", "", "reqFrom", "", "getAnchorLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "getAudienceOnLineCount", "", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getReadWaitingListNum", "invite", "roomId", "", "uid", "secUid", "layout", "isEngineOn", "", "kickOut", "permit", "user", "Lcom/bytedance/android/live/base/model/user/User;", "setEndSuccessCallback", "callback", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "stopEngineNotFinish", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IInteractAnchorService {
    public static final a a = a.a;

    AnchorLinkManager a();

    void a(long j, String str, String str2, int i);

    void a(com.bytedance.android.live.liveinteract.api.b bVar);

    void a(String str, String str2, String str3);

    boolean b();

    int c();

    void d();

    void d(String str);

    h<d> getLinkUserCenter();

    void permit(User user);

    /* compiled from: IInteractAnchorService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAnchorService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAnchorService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IInteractAnchorService a() {
            r a2;
            g a3 = j.a("interact_anchor_service");
            if (!ZeusTransformUtils.instanceOf(a3, com.bytedance.android.live.liveinteract.interact.audience.a.b.class)) {
                a3 = null;
            }
            com.bytedance.android.live.liveinteract.interact.audience.a.b bVar = (com.bytedance.android.live.liveinteract.interact.audience.a.b) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((com.bytedance.android.live.liveinteract.interact.audience.a.b) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.liveinteract.interact.audience.a.b.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), com.bytedance.android.live.liveinteract.interact.audience.a.b.class, "com.byted.broadcast.lite");
            if (bVar == null || (a2 = bVar.a()) == null) {
                return null;
            }
            return (IInteractAnchorService) ZeusTransformUtils.preCheckCast(a2.c(), IInteractAnchorService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: IInteractAnchorService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(IInteractAnchorService iInteractAnchorService, String str, String str2, String str3, int i, Object obj) {
            IInteractAnchorService iInteractAnchorService2 = (IInteractAnchorService) ZeusTransformUtils.wrapperContextForParams(iInteractAnchorService, IInteractAnchorService.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: kickOut");
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            iInteractAnchorService2.a(str, str2, str3);
        }
    }
}
