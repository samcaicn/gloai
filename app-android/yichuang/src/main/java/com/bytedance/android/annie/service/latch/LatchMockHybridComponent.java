package com.bytedance.android.annie.service.latch;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LatchMockHybridComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J*\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J0\u0010\u0016\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u0002H\u001c0\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J'\u0010\u001f\u001a\u00020\n\"\b\b\u0000\u0010 *\u00020\u00152\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010!\u001a\u0002H H\u0016¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\nH\u0002J\u001e\u0010'\u001a\u00020\n2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006("}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchMockHybridComponent;", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "()V", "jsBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "getJsBridgeManager", "()Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "setJsBridgeManager", "(Lcom/bytedance/android/annie/bridge/JSBridgeManager;)V", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "containerId", "", "getHybridView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "load", "url", "renderData", "", "", "registerMethod", "", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Void;", "setJSBridgeListener", "listener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "unsupported", "updateData", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchMockHybridComponent implements IHybridComponent {

    /* renamed from: a, reason: collision with root package name */
    public JSBridgeManager f1818a;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String c() {
        return "LatchMockHybridComponent";
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f, float f2, float f3, float f4) {
        IHybridComponent.a.a(this, f, f2, f3, f4);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void a(String str, Object obj) {
        b(str, (String) obj);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void a(String str, Map map) {
        b(str, (Map<String, ? extends Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void a(Map map) {
        b((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public boolean e() {
        return IHybridComponent.a.a(this);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void f() {
        IHybridComponent.a.b(this);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void setJSBridgeListener(IHybridComponent.c cVar) {
        a((IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "l");
        IHybridComponent.a.a(this, dVar2);
    }

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float f) {
        IHybridComponent.a.a(this, f);
    }

    public final void a(JSBridgeManager jSBridgeManager) {
        l.d(jSBridgeManager, "<set-?>");
        this.f1818a = jSBridgeManager;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        return IHybridComponent.b.LYNX;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "method");
        JSBridgeManager jSBridgeManager = this.f1818a;
        if (jSBridgeManager == null) {
            l.c("jsBridgeManager");
        }
        jSBridgeManager.a(str, bVar2);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        JSBridgeManager jSBridgeManager = this.f1818a;
        if (jSBridgeManager == null) {
            l.c("jsBridgeManager");
        }
        jSBridgeManager.a(str, (com.bytedance.ies.web.jsbridge2.f) fVar);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        JSBridgeManager jSBridgeManager = this.f1818a;
        if (jSBridgeManager == null) {
            l.c("jsBridgeManager");
        }
        jSBridgeManager.a();
    }

    public <T> Void b(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        h();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Void d() {
        h();
        throw null;
    }

    public Void b(String str, Map<String, ? extends Object> map) {
        h();
        throw null;
    }

    public Void a(IHybridComponent.c cVar) {
        l.d((IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite"), "listener");
        h();
        throw null;
    }

    public Void b(Map<String, ? extends Object> map) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "data");
        h();
        throw null;
    }

    private final Void h() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }
}
