package com.bytedance.android.annie.service.ability;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.ICalendarProvider;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.ability.IAbilityProvider;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.o;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbilityService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e0\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J,\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00130\u00120\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020 H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u001c\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0014\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0018\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0005H\u0016J\u0010\u00100\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020 H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002020\"2\u0006\u00103\u001a\u000204H\u0016¨\u00065"}, d2 = {"Lcom/bytedance/android/annie/service/ability/AbilityService;", "Lcom/bytedance/android/annie/service/ability/IAbilityProvider;", "()V", "provideDefaultLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "provideDefaultStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideDefaultStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "provideHostMethods", "", "provideStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "fragment", "Landroidx/fragment/app/Fragment;", "providerCalendarMethod", "Lcom/bytedance/android/annie/bridge/ICalendarProvider;", "context", "Landroid/content/Context;", "providerClipScreenMethod", "view", "Landroid/view/View;", "providerJSBridgeDataConverter", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "providerLoginActionListener", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "providerLynxJSBridgeListeners", "", "Lcom/bytedance/android/annie/monitor/ILynxMethodInvocationListener;", "providerScreenShot", "Lcom/bytedance/android/annie/service/ability/IScreenShotProvider;", "activity", "Landroid/app/Activity;", "providerShareRoom", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "providerStatusData", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "url", "providerUserActionListener", "providerWebViewJSBridgeListeners", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "webView", "Landroid/webkit/WebView;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AbilityService implements IAbilityProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final AbilityService f1692a = new AbilityService();

    private AbilityService() {
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public Map<String, e.b> a(y yVar, RegisterPolicy registerPolicy) {
        l.d(registerPolicy, "registerPolicy");
        return IAbilityProvider.a.a((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite"), yVar, null, 2, null);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public Map<String, f<?, ?>> b(y yVar, RegisterPolicy registerPolicy) {
        l.d(registerPolicy, "registerPolicy");
        return IAbilityProvider.a.b((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite"), yVar, null, 2, null);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public Map<String, d> c(y yVar, RegisterPolicy registerPolicy) {
        l.d(registerPolicy, "registerPolicy");
        return IAbilityProvider.a.c((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite"), yVar, null, 2, null);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public void a(y yVar) {
        l.d(yVar, "jsBridge2");
        ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(yVar);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public StatusDataProvider a(IJSBridgeManager iJSBridgeManager, String str) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJSBridgeManager2, "jsBridgeManager");
        l.d(str, "url");
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(iJSBridgeManager2, str);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public Map<String, FragmentStateFulProvider<? extends e<?, ?>>> a(Fragment fragment) {
        l.d(fragment, "fragment");
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(fragment);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public o a() {
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public e.b a(View view) {
        l.d(view, "view");
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(view);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public ICalendarProvider a(Context context, Fragment fragment) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(fragment, "fragment");
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(context2, fragment);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public void a(HybridFragment hybridFragment) {
        l.d(hybridFragment, "fragment");
        ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(hybridFragment);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public void b(HybridFragment hybridFragment) {
        l.d(hybridFragment, "fragment");
        ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).b(hybridFragment);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public IScreenShotProvider a(HybridFragment hybridFragment, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(hybridFragment, "fragment");
        return ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(hybridFragment, activity2);
    }

    @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
    public void a(ShareInfo shareInfo, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(shareInfo, "shareInfo");
        l.d(activity2, "activity");
        ((IAbilityProvider) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAbilityProvider.class), IAbilityProvider.class, "com.byted.broadcast.lite")).a(shareInfo, activity2);
    }
}
