package com.bytedance.android.annie.api.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.view.RadiusLayout;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: HybridCard.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J*\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0010H&J\b\u0010 \u001a\u00020\u0010H&J\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0016J0\u0010!\u001a\u00020\u0010\"\u0004\b\u0000\u0010%\"\u0004\b\u0001\u0010&2\u0006\u0010\"\u001a\u00020\u00122\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u0002H&0'H\u0016J\b\u0010(\u001a\u00020\u0010H\u0016J'\u0010)\u001a\u00020\u0010\"\b\b\u0000\u0010**\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010+\u001a\u0002H*H\u0016¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u000202H\u0016J(\u00100\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016J\u001e\u00107\u001a\u00020\u00102\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0016J\u0018\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\bH\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006;"}, d2 = {"Lcom/bytedance/android/annie/api/card/HybridCard;", "Lcom/bytedance/android/annie/api/view/RadiusLayout;", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mCurrentHybridComponent", "getMCurrentHybridComponent", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "setMCurrentHybridComponent", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "containerId", "", "getHybridView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "load", "url", "renderData", "", "", "loadSchema", "schema", "Landroid/net/Uri;", "onPause", "onResume", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setJSBridgeListener", "listener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "setRadius", "radius", "", "topLeft", "topRight", "bottomRight", "bottomLeft", "updateData", "updateScreenMetrics", "width", "height", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class HybridCard extends RadiusLayout implements IHybridComponent {

    /* renamed from: a, reason: collision with root package name */
    private IHybridComponent f951a;

    public void a(int i, int i2) {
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
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "l");
        IHybridComponent.a.a(this, dVar2);
    }

    public /* synthetic */ HybridCard(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HybridCard(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.api.card.HybridCard.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMCurrentHybridComponent, reason: from getter */
    public final IHybridComponent getF951a() {
        return this.f951a;
    }

    public final void setMCurrentHybridComponent(IHybridComponent iHybridComponent) {
        this.f951a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "method");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, bVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void a(String str, f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, (f) fVar);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void a(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, (String) t);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.b_();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        IHybridComponent.b b2;
        IHybridComponent iHybridComponent = this.f951a;
        return (iHybridComponent == null || (b2 = iHybridComponent.b()) == null) ? IHybridComponent.b.H5 : b2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String c() {
        String c2;
        IHybridComponent iHybridComponent = this.f951a;
        return (iHybridComponent == null || (c2 = iHybridComponent.c()) == null) ? "" : c2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void d() {
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.d();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, map2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            return iHybridComponent.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(map2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(IHybridComponent.c cVar) {
        IHybridComponent.c cVar2 = (IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "listener");
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.setJSBridgeListener(cVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.view.RadiusLayout, com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float radius) {
        if (b() == IHybridComponent.b.LYNX) {
            super.setRadius(radius);
            return;
        }
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.setRadius(radius);
        }
    }

    @Override // com.bytedance.android.annie.api.view.RadiusLayout, com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f, float f2, float f3, float f4) {
        if (b() == IHybridComponent.b.LYNX) {
            super.a(f, f2, f3, f4);
            return;
        }
        IHybridComponent iHybridComponent = this.f951a;
        if (iHybridComponent != null) {
            iHybridComponent.a(f, f2, f3, f4);
        }
    }
}
