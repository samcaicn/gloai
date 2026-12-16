package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;

/* compiled from: PanelTopViewController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BU\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012@\u0010\u0005\u001a<\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006j\b\u0012\u0004\u0012\u00028\u0000`\r¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nRH\u0010\u0005\u001a<\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006j\b\u0012\u0004\u0012\u00028\u0000`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "S", "", "state", "Lio/reactivex/Observable;", "emitter", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "currentState", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;", "topViewService", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewEmitter;", "(Lio/reactivex/Observable;Lkotlin/jvm/functions/Function2;)V", "init", "Lio/reactivex/disposables/Disposable;", "service", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PanelTopViewController<S> {
    private final Observable<S> a;
    private final Function2<S, IPanelTopViewService, ab> b;

    public PanelTopViewController(Observable<S> observable, Function2<? super S, ? super IPanelTopViewService, ab> function2) {
        Function2<S, IPanelTopViewService, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(observable, "state");
        l.d(function22, "emitter");
        this.a = observable;
        this.b = function22;
    }

    /* compiled from: PanelTopViewController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "S", "it", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<S> {
        final /* synthetic */ PanelTopViewController a;
        final /* synthetic */ IPanelTopViewService b;

        a(PanelTopViewController panelTopViewController, IPanelTopViewService iPanelTopViewService) {
            IPanelTopViewService iPanelTopViewService2 = (IPanelTopViewService) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewService, IPanelTopViewService.class, "com.byted.broadcast.lite");
            this.a = panelTopViewController;
            this.b = iPanelTopViewService2;
        }

        public final void accept(S s) {
            this.a.b.invoke(s, this.b);
        }
    }

    public final Disposable a(IPanelTopViewService iPanelTopViewService) {
        IPanelTopViewService iPanelTopViewService2 = (IPanelTopViewService) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewService, IPanelTopViewService.class, "com.byted.broadcast.lite");
        l.d(iPanelTopViewService2, "service");
        Disposable subscribe = this.a.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(this, iPanelTopViewService2), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "state.subscribe {\n      …er(it, service)\n        }");
        return subscribe;
    }
}
