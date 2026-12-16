package com.bytedance.android.annie.c.fragment.flavor.loading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Loading.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/flavor/loading/Loading;", "Lcom/bytedance/android/annie/container/fragment/flavor/AbsSubFragmentProxy;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "animationView", "Landroid/view/View;", "getAnimationView", "()Landroid/view/View;", "setAnimationView", "(Landroid/view/View;)V", "createView", "hiddenView", "", "showView", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Loading extends AbsSubFragmentProxy {

    /* renamed from: a, reason: collision with root package name */
    private View f1293a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Loading(android.content.Context r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.fragment.flavor.loading.Loading.<init>(android.content.Context, android.view.ViewGroup):void");
    }

    @Override // com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy
    public View b() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getF1278a(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.annie_lynx_loading, "layout", "annie_lynx_loading"), getF1279b(), false, "com.byted.broadcast.lite");
        this.f1293a = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.double_loading_view, "id", "double_loading_view"));
        l.b(inflate, "view");
        return inflate;
    }

    @Override // com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy
    public void c() {
        super.c();
        View view = this.f1293a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy
    public void d() {
        super.d();
        View view = this.f1293a;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
