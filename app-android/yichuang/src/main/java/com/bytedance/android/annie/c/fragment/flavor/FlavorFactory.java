package com.bytedance.android.annie.c.fragment.flavor;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.annie.c.fragment.flavor.fail.WebDouyinFail;
import com.bytedance.android.annie.c.fragment.flavor.fail.WebFail;
import com.bytedance.android.annie.c.fragment.flavor.loading.Loading;
import com.bytedance.android.annie.c.fragment.flavor.nav.BaseNavBar;
import com.bytedance.android.annie.c.fragment.flavor.nav.DouyinNavBar;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: FlavorFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/flavor/FlavorFactory;", "", "()V", "createFailView", "Lcom/bytedance/android/annie/container/fragment/flavor/AbsSubFragmentProxy;", "configModel", "Lcom/bytedance/android/annie/container/fragment/flavor/FlavorModel;", "parent", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "createLoadingView", "createNavBar", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FlavorFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final FlavorFactory f1291a = new FlavorFactory();

    private FlavorFactory() {
    }

    @JvmStatic
    public static final AbsSubFragmentProxy a(FlavorModel flavorModel, ViewGroup viewGroup, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(flavorModel, "configModel");
        l.d(viewGroup, "parent");
        l.d(context2, "context");
        if (flavorModel.getIsDouyin()) {
            return (AbsSubFragmentProxy) ZeusTransformUtils.preCheckCast(new DouyinNavBar(context2, viewGroup), AbsSubFragmentProxy.class, "com.byted.broadcast.lite");
        }
        return (AbsSubFragmentProxy) ZeusTransformUtils.preCheckCast(new BaseNavBar(context2, viewGroup), AbsSubFragmentProxy.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final AbsSubFragmentProxy b(FlavorModel flavorModel, ViewGroup viewGroup, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(flavorModel, "configModel");
        l.d(viewGroup, "parent");
        l.d(context2, "context");
        return (AbsSubFragmentProxy) ZeusTransformUtils.preCheckCast(new Loading(context2, viewGroup), AbsSubFragmentProxy.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final AbsSubFragmentProxy c(FlavorModel flavorModel, ViewGroup viewGroup, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(flavorModel, "configModel");
        l.d(viewGroup, "parent");
        l.d(context2, "context");
        if (flavorModel.getIsDouyin()) {
            return (AbsSubFragmentProxy) ZeusTransformUtils.preCheckCast(new WebDouyinFail(context2, viewGroup), AbsSubFragmentProxy.class, "com.byted.broadcast.lite");
        }
        return (AbsSubFragmentProxy) ZeusTransformUtils.preCheckCast(new WebFail(context2, viewGroup), AbsSubFragmentProxy.class, "com.byted.broadcast.lite");
    }
}
