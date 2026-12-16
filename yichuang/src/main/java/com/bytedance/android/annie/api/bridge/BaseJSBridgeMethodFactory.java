package com.bytedance.android.annie.api.bridge;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;

/* compiled from: BaseJSBridgeMethodFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J,\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J4\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00170\u00160\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u0004H\u0016J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u0004H\u0016J$\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006#"}, d2 = {"Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "", "()V", "provideDialogFragmentLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "activity", "Landroid/app/Activity;", "dialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "provideDialogFragmentStatusLessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "provideFragmentLegacyMethods", "fragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "provideLegacyCacheableMethods", "provideLegacyMethods", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "provideLegacySpecifiedMethods", "provideProxyStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "context", "Landroid/content/Context;", "provideStateFulFragmentMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideStateLessFragmentMethods", "provideStatefulCacheableMethods", "provideStatefulMethods", "provideStatefulSpecifiedMethods", "provideStatelessCacheableMethods", "provideStatelessMethods", "provideStatelessSpecifiedMethods", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BaseJSBridgeMethodFactory {
    public Map<String, f<?, ?>> a(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJSBridgeManager2, "manager");
        return ak.a(b(), e(iJSBridgeManager2));
    }

    public Map<String, e.b> b(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJSBridgeManager2, "manager");
        return ak.a(c(), f(iJSBridgeManager2));
    }

    public Map<String, d> c(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJSBridgeManager2, "manager");
        return ak.a(a(), d(iJSBridgeManager2));
    }

    public Map<String, f<?, ?>> a(Activity activity, HybridDialog hybridDialog) {
        l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        l.d(hybridDialog, "dialogFragment");
        return ak.a();
    }

    public Map<String, d> b(Activity activity, HybridDialog hybridDialog) {
        l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        l.d(hybridDialog, "dialogFragment");
        return ak.a();
    }

    public Map<String, d> a(Activity activity, HybridFragment hybridFragment) {
        l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        l.d(hybridFragment, "fragment");
        return ak.a();
    }

    public Map<String, FragmentStateFulProvider<? extends e<?, ?>>> a(Context context, HybridFragment hybridFragment) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(hybridFragment, "fragment");
        return ak.a();
    }

    public Map<String, e.b> a(HybridFragment hybridFragment) {
        l.d(hybridFragment, "fragment");
        return ak.a();
    }

    public Map<String, f<?, ?>> b(HybridFragment hybridFragment) {
        l.d(hybridFragment, "fragment");
        return ak.a();
    }

    public Map<String, d> d(IJSBridgeManager iJSBridgeManager) {
        l.d((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"), "manager");
        return ak.a();
    }

    public Map<String, f<?, ?>> e(IJSBridgeManager iJSBridgeManager) {
        l.d((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"), "manager");
        return ak.a();
    }

    public Map<String, e.b> f(IJSBridgeManager iJSBridgeManager) {
        l.d((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"), "manager");
        return ak.a();
    }

    public Map<String, d> a() {
        return ak.a();
    }

    public Map<String, f<?, ?>> b() {
        return ak.a();
    }

    public Map<String, e.b> c() {
        return ak.a();
    }
}
