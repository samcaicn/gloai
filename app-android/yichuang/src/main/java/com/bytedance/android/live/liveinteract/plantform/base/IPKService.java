package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b;
import com.bytedance.android.live.liveinteract.pk.PKServiceContext;
import com.bytedance.android.live.liveinteract.pk.PkControlWidget;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IPKService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0014\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IPKService;", "", "getLinkOutManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "getPkStreamMixer", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/PkStreamMixer;", "getRtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "invitePkbyJsb", "", "toRoomId", "", "secToUid", "", "toUserId", "jsbInvitePkCallback", "Lcom/bytedance/android/live/liveinteract/api/JsbInvitePkCallback;", "replyPersonally", "replyStatus", "", "turnOffEngine", "turnOffEngineCallback", "Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget$TurnOffEngineCallback;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPKService {
    public static final a e = a.a;

    void a(int i);

    void a(PkControlWidget.a aVar);

    LinkOutManager h();

    AnchorRtcManager i();

    b j();

    /* compiled from: IPKService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IPKService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IPKService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IPKService a() {
            r<IPKService> a2;
            g a3 = j.a("IPKService");
            if (!ZeusTransformUtils.instanceOf(a3, PKServiceContext.class)) {
                a3 = null;
            }
            PKServiceContext pKServiceContext = (PKServiceContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((PKServiceContext) ZeusTransformUtils.preCheckCast(a3, PKServiceContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), PKServiceContext.class, "com.byted.broadcast.lite");
            if (pKServiceContext == null || (a2 = pKServiceContext.a()) == null) {
                return null;
            }
            return (IPKService) ZeusTransformUtils.preCheckCast(a2.c(), IPKService.class, "com.byted.broadcast.lite");
        }
    }
}
