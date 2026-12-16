package com.bytedance.android.annie.api.container;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HybridDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J*\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J0\u0010\u0015\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0019\"\u0004\b\u0001\u0010\u001a2\u0006\u0010\u0016\u001a\u00020\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0019\u0012\u0004\u0012\u0002H\u001a0\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J'\u0010\u001d\u001a\u00020\u0005\"\b\b\u0000\u0010\u001e*\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u0002H\u001eH\u0016¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020#H&J\u0016\u0010&\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050(H&J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020#H&J\u001e\u0010+\u001a\u00020\u00052\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0016¨\u0006-"}, d2 = {"Lcom/bytedance/android/annie/api/container/HybridDialog;", "Landroidx/fragment/app/DialogFragment;", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "()V", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "containerId", "", "getHybridComponent", "getHybridView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "load", "url", "renderData", "", "", "registerActionListener", "listener", "Lcom/bytedance/android/annie/api/container/HybridDialog$IDialogActionListener;", "registerMethod", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setEnableToFull", "enableToFull", "", "setEnableToHalf", "enableToHalf", "setOnDestroyCallback", "onDestroy", "Lkotlin/Function0;", "setShowTopClose", "showTopClose", "updateData", "IDialogActionListener", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class HybridDialog extends DialogFragment implements IHybridComponent {

    /* compiled from: HybridDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/api/container/HybridDialog$IDialogActionListener;", "", "onDismiss", "", "onShow", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();

        void b();
    }

    public abstract void a(a aVar);

    public abstract void a(boolean z);

    public abstract void b(boolean z);

    public abstract void c(boolean z);

    public abstract IHybridComponent g();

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

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "method");
        IHybridComponent g = g();
        if (g != null) {
            g.a(str, bVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void a(String str, f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        IHybridComponent g = g();
        if (g != null) {
            g.a(str, (f) fVar);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void a(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        IHybridComponent g = g();
        if (g != null) {
            g.a(str, (String) t);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        IHybridComponent g = g();
        if (g != null) {
            g.b_();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        IHybridComponent.b b2;
        IHybridComponent g = g();
        return (g == null || (b2 = g.b()) == null) ? IHybridComponent.b.H5 : b2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String c() {
        String c2;
        IHybridComponent g = g();
        return (g == null || (c2 = g.c()) == null) ? "" : c2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void d() {
        dismiss();
        IHybridComponent g = g();
        if (g != null) {
            g.d();
        }
        b_();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IHybridComponent g = g();
        if (g != null) {
            g.a(str, map2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent g = g();
        if (g != null) {
            return g.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        IHybridComponent g = g();
        if (g != null) {
            g.a(map2);
        }
    }
}
