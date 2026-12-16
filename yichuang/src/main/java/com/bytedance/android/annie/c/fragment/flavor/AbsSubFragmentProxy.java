package com.bytedance.android.annie.c.fragment.flavor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsSubFragmentProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/flavor/AbsSubFragmentProxy;", "", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "getContext", "()Landroid/content/Context;", "getParent", "()Landroid/view/ViewGroup;", "createAndInsertView", "Landroid/view/View;", "createView", "hiddenView", "", "showView", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class AbsSubFragmentProxy {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1278a;

    /* renamed from: b, reason: collision with root package name */
    private final ViewGroup f1279b;

    public abstract View b();

    public AbsSubFragmentProxy(Context context, ViewGroup viewGroup) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(viewGroup, "parent");
        this.f1278a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f1279b = viewGroup;
    }

    /* renamed from: e, reason: from getter */
    public final ViewGroup getF1279b() {
        return this.f1279b;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getF1278a() {
        return this.f1278a;
    }

    public View a() {
        View b2 = b();
        this.f1279b.addView(b2);
        return b2;
    }

    public void c() {
        if (this.f1279b.getVisibility() != 8) {
            this.f1279b.setVisibility(8);
        }
    }

    public void d() {
        if (this.f1279b.getVisibility() != 0) {
            this.f1279b.setVisibility(0);
        }
    }
}
