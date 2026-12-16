package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: GiftPluginActionManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftPluginActionManager;", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "", "Lcom/bytedance/live/datacontext/SyncInterceptor;", "giftContext", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;", "(Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;)V", "getGiftContext", "()Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;", "giftPluginList", "", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftDialogInterceptor;", "actionToInterface", "interceptor", "event", "changeToAction", "clear", "", "invoke", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;)Ljava/lang/Boolean;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftPluginActionManager implements Function1<GiftStateMachineConfig.b, Boolean> {
    private final List<IGiftDialogInterceptor> a;
    private final GiftContext b;

    public GiftPluginActionManager(GiftContext giftContext) {
        l.d(giftContext, "giftContext");
        this.b = giftContext;
        giftContext.b().b().a((Function1) ZeusTransformUtils.preCheckCast(this, Function1.class, "com.byted.broadcast.lite"));
        IGiftInternalService b = a.b();
        this.a = b != null ? b.g() : null;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    private final boolean b(GiftStateMachineConfig.b bVar) {
        List<IGiftDialogInterceptor> list = this.a;
        if (list == null) {
            return false;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            IGiftDialogInterceptor iGiftDialogInterceptor = (IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
            if (iGiftDialogInterceptor != null && a(iGiftDialogInterceptor, bVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean a(IGiftDialogInterceptor iGiftDialogInterceptor, GiftStateMachineConfig.b bVar) {
        IGiftDialogInterceptor iGiftDialogInterceptor2 = (IGiftDialogInterceptor) ZeusTransformUtils.wrapperContextForParams(iGiftDialogInterceptor, IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.l.class)) {
            return iGiftDialogInterceptor2.a(((GiftStateMachineConfig.b.l) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.l.class, "com.byted.broadcast.lite")).a());
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.a.class)) {
            return iGiftDialogInterceptor2.a(((GiftStateMachineConfig.b.a) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.a.class, "com.byted.broadcast.lite")).getA());
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.m.class)) {
            return iGiftDialogInterceptor2.b(((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).a());
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.c.class)) {
            return iGiftDialogInterceptor2.c(((GiftStateMachineConfig.b.c) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.c.class, "com.byted.broadcast.lite")).a());
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.d.class)) {
            return iGiftDialogInterceptor2.a();
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.h.class)) {
            iGiftDialogInterceptor2.h();
            return false;
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.u.class)) {
            return iGiftDialogInterceptor2.d(((GiftStateMachineConfig.b.u) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.u.class, "com.byted.broadcast.lite")).a());
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.k.class)) {
            return iGiftDialogInterceptor2.a((b<?>) null);
        }
        return false;
    }

    public final void a() {
        this.b.b().b().b((Function1) ZeusTransformUtils.preCheckCast(this, Function1.class, "com.byted.broadcast.lite"));
    }

    public Boolean a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        return Boolean.valueOf(b(bVar));
    }
}
