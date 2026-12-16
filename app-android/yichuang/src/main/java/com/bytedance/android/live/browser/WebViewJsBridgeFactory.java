package com.bytedance.android.live.browser;

import android.app.Activity;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;

/* compiled from: WebViewJsBridgeFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/WebViewJsBridgeFactory;", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "()V", "provideLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebViewJsBridgeFactory extends BaseJsBridgeMethodFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final WebViewJsBridgeFactory f2431a = new WebViewJsBridgeFactory();

    private WebViewJsBridgeFactory() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
    public Map<String, com.bytedance.ies.web.a.d> a(IJsBridgeManager iJsBridgeManager) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJsBridgeManager2, "manager");
        return ak.a(kotlin.t.a("openLive", new com.bytedance.android.live.browser.jsbridge.d.b(new WeakReference((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iJsBridgeManager2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")))));
    }
}
