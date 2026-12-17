package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.videotalk.RtcLinkerContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IRtcLinkerService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IRtcLinkerService;", "", "getRtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IRtcLinkerService {
    public static final a a = a.a;

    AnchorRtcManager a();

    /* compiled from: IRtcLinkerService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IRtcLinkerService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IRtcLinkerService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IRtcLinkerService a() {
            r<IRtcLinkerService> service;
            g a2 = j.a("rtc_linker_service");
            if (!ZeusTransformUtils.instanceOf(a2, RtcLinkerContext.class)) {
                a2 = null;
            }
            RtcLinkerContext rtcLinkerContext = (RtcLinkerContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((RtcLinkerContext) ZeusTransformUtils.preCheckCast(a2, RtcLinkerContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), RtcLinkerContext.class, "com.byted.broadcast.lite");
            if (rtcLinkerContext == null || (service = rtcLinkerContext.getService()) == null) {
                return null;
            }
            return (IRtcLinkerService) ZeusTransformUtils.preCheckCast(service.c(), IRtcLinkerService.class, "com.byted.broadcast.lite");
        }
    }
}
