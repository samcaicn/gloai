package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: DialogAndTipManagerMutexStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0014\u0010\u000e\u001a\u00020\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/DialogAndTipManagerMutexStrategy;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleStrategy;", "()V", "disposables", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "Lio/reactivex/disposables/Disposable;", "canShowNextBubble", "", "info", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "onBubbleDismiss", "", "onBubbleShow", "onLoad", "manager", "onUnload", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DialogAndTipManagerMutexStrategy implements IToolbarBubbleStrategy {
    public static final DialogAndTipManagerMutexStrategy a = new DialogAndTipManagerMutexStrategy();
    private static Map<IToolbarBubbleManager<?>, Disposable> b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* compiled from: DialogAndTipManagerMutexStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "test", "(Ljava/lang/Boolean;)Z"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Predicate<Boolean> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(Boolean bool) {
            kotlin.jvm.internal.l.d(bool, "it");
            return !bool.booleanValue();
        }
    }

    /* compiled from: DialogAndTipManagerMutexStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Boolean> {
        final /* synthetic */ IToolbarBubbleManager a;

        b(IToolbarBubbleManager iToolbarBubbleManager) {
            this.a = (IToolbarBubbleManager) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleManager, IToolbarBubbleManager.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            this.a.a();
        }
    }

    private DialogAndTipManagerMutexStrategy() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void a(IToolbarBubbleManager<?> iToolbarBubbleManager) {
        IToolbarBubbleManager<?> iToolbarBubbleManager2 = (IToolbarBubbleManager) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleManager, IToolbarBubbleManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iToolbarBubbleManager2, "manager");
        if (b.containsKey(iToolbarBubbleManager2)) {
            return;
        }
        Map<IToolbarBubbleManager<?>, Disposable> map = b;
        Disposable subscribe = com.bytedance.android.livesdk.b_.a().b.filter((Predicate) ZeusTransformUtils.preCheckCast(a.a, Predicate.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(iToolbarBubbleManager2), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "DialogAndTipManager.getI…er.tryStartNextBubble() }");
        map.put(iToolbarBubbleManager2, subscribe);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void b(IToolbarBubbleManager<?> iToolbarBubbleManager) {
        IToolbarBubbleManager iToolbarBubbleManager2 = (IToolbarBubbleManager) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleManager, IToolbarBubbleManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iToolbarBubbleManager2, "manager");
        Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(b.remove(iToolbarBubbleManager2), Disposable.class, "com.byted.broadcast.lite");
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public boolean a(IToolbarBubbleManager.a aVar) {
        kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        kotlin.jvm.internal.l.b(com.bytedance.android.livesdk.b_.a(), "DialogAndTipManager.getInstance()");
        return !r3.d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void b(IToolbarBubbleManager.a aVar) {
        kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        com.bytedance.android.livesdk.b_.a().b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void c(IToolbarBubbleManager.a aVar) {
        kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        com.bytedance.android.livesdk.b_.a().c();
    }
}
