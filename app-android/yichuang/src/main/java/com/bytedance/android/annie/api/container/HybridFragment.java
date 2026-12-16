package com.bytedance.android.annie.api.container;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HybridFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002,-B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH&J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J*\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J0\u0010\u001b\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u001f\"\u0004\b\u0001\u0010 2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u0002H 0!H\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J'\u0010#\u001a\u00020\u000b\"\b\b\u0000\u0010$*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010%\u001a\u0002H$H\u0016¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\rH&J\u0010\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0010H&J\u001e\u0010+\u001a\u00020\u000b2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006."}, d2 = {"Lcom/bytedance/android/annie/api/container/HybridFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "Lcom/bytedance/android/annie/api/bridge/IShareInfoProvider;", "()V", "mAnnieCard", "getMAnnieCard", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "setMAnnieCard", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "back", "", "canBack", "", "cancelLoading", "containerId", "", "disableDragDown", "getHybridView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "load", "url", "renderData", "", "", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setCloseByGesture", "b", "setHybridTitle", "title", "updateData", "IActionListener", "ILifeCycleListener", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class HybridFragment extends Fragment implements IShareInfoProvider, IHybridComponent {

    /* renamed from: a, reason: collision with root package name */
    private IHybridComponent f955a;

    /* compiled from: HybridFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/api/container/HybridFragment$IActionListener;", "", "onBack", "", "onClose", "onShare", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();

        void a(ShareInfo shareInfo);
    }

    /* compiled from: HybridFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/api/container/HybridFragment$ILifeCycleListener;", "", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(int i, int i2, Intent intent);
    }

    public abstract void a(String str);

    public abstract void a(boolean z);

    public abstract void i();

    public abstract void j();

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f, float f2, float f3, float f4) {
        IHybridComponent.a.a(this, f, f2, f3, f4);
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

    @Override // com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float f) {
        IHybridComponent.a.a(this, f);
    }

    public final void a(IHybridComponent iHybridComponent) {
        this.f955a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    /* renamed from: g, reason: from getter */
    public final IHybridComponent getF955a() {
        return this.f955a;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "method");
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, bVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void a(String str, f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, (f) fVar);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void a(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, (String) t);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.b_();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        IHybridComponent.b b2;
        IHybridComponent iHybridComponent = this.f955a;
        return (iHybridComponent == null || (b2 = iHybridComponent.b()) == null) ? IHybridComponent.b.H5 : b2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String c() {
        String c2;
        IHybridComponent iHybridComponent = this.f955a;
        return (iHybridComponent == null || (c2 = iHybridComponent.c()) == null) ? "" : c2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.a(str, map2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            return iHybridComponent.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            iHybridComponent.a(map2);
        }
    }

    public final boolean h() {
        IHybridComponent iHybridComponent = this.f955a;
        if (iHybridComponent != null) {
            return iHybridComponent.e();
        }
        return false;
    }
}
