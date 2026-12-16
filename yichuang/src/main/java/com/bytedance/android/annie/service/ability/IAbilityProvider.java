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
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.o;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IAbilityProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J(\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J0\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H&J,\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u00110\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001fH&J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H&J\u001c\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0013\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H&J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\u0006\u0010%\u001a\u00020&H&J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0004H&J\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001fH&J\u0016\u00100\u001a\b\u0012\u0004\u0012\u0002010!2\u0006\u00102\u001a\u000203H&¨\u00064"}, d2 = {"Lcom/bytedance/android/annie/service/ability/IAbilityProvider;", "Lcom/bytedance/android/annie/service/IAnnieService;", "provideDefaultLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "provideDefaultStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideDefaultStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "provideHostMethods", "", "provideStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "fragment", "Landroidx/fragment/app/Fragment;", "providerCalendarMethod", "Lcom/bytedance/android/annie/bridge/ICalendarProvider;", "context", "Landroid/content/Context;", "providerClipScreenMethod", "view", "Landroid/view/View;", "providerJSBridgeDataConverter", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "providerLoginActionListener", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "providerLynxJSBridgeListeners", "", "Lcom/bytedance/android/annie/monitor/ILynxMethodInvocationListener;", "providerScreenShot", "Lcom/bytedance/android/annie/service/ability/IScreenShotProvider;", "activity", "Landroid/app/Activity;", "providerShareRoom", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "providerStatusData", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "url", "providerUserActionListener", "providerWebViewJSBridgeListeners", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "webView", "Landroid/webkit/WebView;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IAbilityProvider extends IAnnieService {
    ICalendarProvider a(Context context, Fragment fragment);

    IScreenShotProvider a(HybridFragment hybridFragment, Activity activity);

    StatusDataProvider a(IJSBridgeManager iJSBridgeManager, String str);

    e.b a(View view);

    o a();

    Map<String, FragmentStateFulProvider<? extends e<?, ?>>> a(Fragment fragment);

    Map<String, e.b> a(y yVar, RegisterPolicy registerPolicy);

    void a(ShareInfo shareInfo, Activity activity);

    void a(HybridFragment hybridFragment);

    void a(y yVar);

    Map<String, f<?, ?>> b(y yVar, RegisterPolicy registerPolicy);

    void b(HybridFragment hybridFragment);

    Map<String, d> c(y yVar, RegisterPolicy registerPolicy);

    /* compiled from: IAbilityProvider.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static /* synthetic */ Map a(IAbilityProvider iAbilityProvider, y yVar, RegisterPolicy registerPolicy, int i, Object obj) {
            IAbilityProvider iAbilityProvider2 = (IAbilityProvider) ZeusTransformUtils.wrapperContextForParams(iAbilityProvider, IAbilityProvider.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideDefaultStatefulMethods");
            }
            if ((i & 2) != 0) {
                registerPolicy = RegisterPolicy.DEFAULT;
            }
            return iAbilityProvider2.a(yVar, registerPolicy);
        }

        public static /* synthetic */ Map b(IAbilityProvider iAbilityProvider, y yVar, RegisterPolicy registerPolicy, int i, Object obj) {
            IAbilityProvider iAbilityProvider2 = (IAbilityProvider) ZeusTransformUtils.wrapperContextForParams(iAbilityProvider, IAbilityProvider.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideDefaultStatelessMethods");
            }
            if ((i & 2) != 0) {
                registerPolicy = RegisterPolicy.DEFAULT;
            }
            return iAbilityProvider2.b(yVar, registerPolicy);
        }

        public static /* synthetic */ Map c(IAbilityProvider iAbilityProvider, y yVar, RegisterPolicy registerPolicy, int i, Object obj) {
            IAbilityProvider iAbilityProvider2 = (IAbilityProvider) ZeusTransformUtils.wrapperContextForParams(iAbilityProvider, IAbilityProvider.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideDefaultLegacyMethods");
            }
            if ((i & 2) != 0) {
                registerPolicy = RegisterPolicy.DEFAULT;
            }
            return iAbilityProvider2.c(yVar, registerPolicy);
        }
    }
}
