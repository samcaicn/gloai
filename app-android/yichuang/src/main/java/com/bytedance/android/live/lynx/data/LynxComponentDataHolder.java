package com.bytedance.android.live.lynx.data;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.aa;
import com.bytedance.android.live.browser.g.b;
import com.bytedance.android.live.browser.jsbridge.d;
import com.bytedance.android.live.browser.jsbridge.h;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxComponentDataHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0018j\u0002`\u0019J\u0006\u0010\u001a\u001a\u00020\u0013J\u0010\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\nR\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/lynx/data/LynxComponentDataHolder;", "", "()V", "_initialData", "", "", "initialData", "getInitialData", "()Ljava/util/Map;", "mGlobalParams", "Lcom/bytedance/android/live/browser/utils/GlobalPropsParams;", "<set-?>", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "stateObserver", "getStateObserver", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "setStateObserver", "(Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;)V", "loadWith", "", IHostAction.BUNDLE_URL, "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "subscriber", "Lkotlin/Function1;", "Lcom/bytedance/android/live/browser/jsbridge/StateSubscriber;", "release", "updateGlobalProps", "globalParams", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxComponentDataHolder {
    public static final a b = new a(null);
    public h.c a;
    private com.bytedance.android.live.browser.g.a c;
    private Map<String, Object> d;

    public LynxComponentDataHolder() {
        BrowserServiceImpl.Companion.a().b().a(this);
        this.d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    }

    @Inject
    public final void a(h.c cVar) {
        h.c cVar2 = (h.c) ZeusTransformUtils.wrapperContextForParams(cVar, h.c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "<set-?>");
        this.a = cVar2;
    }

    public final Map<String, Object> a() {
        return this.d;
    }

    public final void a(String str, d dVar, Function1<? super String, ab> function1) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(dVar2, "jsBridgeManager");
        l.d(function12, "subscriber");
        h.c cVar = this.a;
        if (cVar == null) {
            l.c("stateObserver");
        }
        cVar.a(str, dVar2, function12);
        com.bytedance.android.live.browser.g.a aVar = this.c;
        if (aVar != null) {
            aVar.h(str);
        }
        this.d.put("__globalProps", b.a(this.c));
        Map<String, Object> map = this.d;
        h.c cVar2 = this.a;
        if (cVar2 == null) {
            l.c("stateObserver");
        }
        map.put("initialProps", aa.a(cVar2.a()));
    }

    public final void b() {
        h.c cVar = this.a;
        if (cVar == null) {
            l.c("stateObserver");
        }
        cVar.b();
    }

    public final void a(com.bytedance.android.live.browser.g.a aVar) {
        this.c = aVar;
    }

    /* compiled from: LynxComponentDataHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/lynx/data/LynxComponentDataHolder$Companion;", "", "()V", "KEY_GLOBAL_PROPS", "", "KEY_INITIAL_PROPS", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
