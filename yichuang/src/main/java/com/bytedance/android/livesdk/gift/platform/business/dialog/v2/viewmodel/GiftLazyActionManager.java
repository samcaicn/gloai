package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IEventMember;
import com.bytedance.live.datacontext.IInterceptorSet;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: GiftLazyActionManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0002R(\u0010\u0006\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftLazyActionManager;", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "", "Lcom/bytedance/live/datacontext/SyncInterceptor;", "()V", "lazyEventMap", "", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent;", "invoke", "event", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;)Ljava/lang/Boolean;", "onClear", "", "onState", "state", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftLazyActionManager implements Function1<GiftStateMachineConfig.b, Boolean> {
    private final Map<Class<? extends GiftStateMachineConfig.g>, Set<GiftStateMachineConfig.b.e>> a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    public GiftLazyActionManager() {
        t<GiftStateMachineConfig.b> b;
        u b2;
        GiftContext a = a.a();
        if (a != null && (b = a.b()) != null && (b2 = b.b()) != null) {
            b2.a((Function1) ZeusTransformUtils.preCheckCast(this, Function1.class, "com.byted.broadcast.lite"));
        }
        a.a("GiftListViewModel", null, (Observer) ZeusTransformUtils.preCheckCast(new Observer<GiftStateMachineConfig.g>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.j.1
            public /* synthetic */ void onChanged(Object obj) {
                a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }

            public final void a(GiftStateMachineConfig.g gVar) {
                GiftLazyActionManager.a(GiftLazyActionManager.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite"), false, 8, null);
        a.a("GiftTabViewModel", null, (Observer) ZeusTransformUtils.preCheckCast(new Observer<GiftStateMachineConfig.g>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.j.2
            public /* synthetic */ void onChanged(Object obj) {
                a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }

            public final void a(GiftStateMachineConfig.g gVar) {
                GiftLazyActionManager.a(GiftLazyActionManager.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite"), false, 8, null);
        a.a("GifDialogViewModel", null, (Observer) ZeusTransformUtils.preCheckCast(new Observer<GiftStateMachineConfig.g>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.j.3
            public /* synthetic */ void onChanged(Object obj) {
                a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }

            public final void a(GiftStateMachineConfig.g gVar) {
                GiftLazyActionManager.a(GiftLazyActionManager.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite"), false, 8, null);
        a.a("GiftComboViewModel", null, (Observer) ZeusTransformUtils.preCheckCast(new Observer<GiftStateMachineConfig.g>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.j.4
            public /* synthetic */ void onChanged(Object obj) {
                a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }

            public final void a(GiftStateMachineConfig.g gVar) {
                GiftLazyActionManager.a(GiftLazyActionManager.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite"), false, 8, null);
    }

    public static final /* synthetic */ void a(GiftLazyActionManager giftLazyActionManager, GiftStateMachineConfig.g gVar) {
        giftLazyActionManager.a((GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ Object invoke(Object obj) {
        return a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    private final void a(GiftStateMachineConfig.g gVar) {
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (gVar2 != null) {
            Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(gVar2.getClass()), Set.class, "com.byted.broadcast.lite");
            this.a.remove(gVar2.getClass());
            if (set != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    GiftStateMachineConfig.b.e eVar = (GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(it.next(), GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite");
                    if (eVar.getA() != GiftStateMachineConfig.b.e.a.FINISH) {
                        eVar.a(GiftStateMachineConfig.b.e.a.FINISH);
                        a.a(eVar.getB());
                    }
                }
            }
        }
    }

    public Boolean a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.e.class) && ((GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite")).getA() == GiftStateMachineConfig.b.e.a.INITIALIZE) {
            if (this.a.get(((GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite")).c()) == null) {
                this.a.put(((GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite")).c(), SetsKt.mutableSetOf(new GiftStateMachineConfig.b.e[]{(GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite")}));
            } else {
                Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(((GiftStateMachineConfig.b.e) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.e.class, "com.byted.broadcast.lite")).c()), Set.class, "com.byted.broadcast.lite");
                if (set != null) {
                    set.add(bVar);
                }
            }
            return true;
        }
        return false;
    }

    public final void a() {
        t<GiftStateMachineConfig.b> b;
        u b2;
        GiftContext a = a.a();
        if (a == null || (b = a.b()) == null || (b2 = b.b()) == null) {
            return;
        }
        b2.b((Function1) ZeusTransformUtils.preCheckCast(this, Function1.class, "com.byted.broadcast.lite"));
    }
}
