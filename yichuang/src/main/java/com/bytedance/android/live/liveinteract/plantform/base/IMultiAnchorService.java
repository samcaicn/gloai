package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IMultiAnchorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService;", "", "finishMultiAnchor", "", "runnable", "Ljava/lang/Runnable;", "dismissDialog", "", "reqSrc", "", "getLinkOutManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$Callback;", "switchToPK", "unregistLinkUserCallback", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IMultiAnchorService {
    public static final a f = a.a;

    void a(Runnable runnable, boolean z, String str);

    void c();

    LinkOutManager e();

    b f();

    /* compiled from: IMultiAnchorService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.a.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final IMultiAnchorService a() {
            r a2;
            g a3 = j.a("IMultiAnchorService");
            if (!ZeusTransformUtils.instanceOf(a3, c.class)) {
                a3 = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((c) ZeusTransformUtils.preCheckCast(a3, c.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), c.class, "com.byted.broadcast.lite");
            if (cVar == null || (a2 = cVar.a()) == null) {
                return null;
            }
            return (IMultiAnchorService) ZeusTransformUtils.preCheckCast(a2.c(), IMultiAnchorService.class, "com.byted.broadcast.lite");
        }
    }
}
