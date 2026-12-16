package com.bytedance.android.annie.card.base;

import android.graphics.Bitmap;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: IBaseLifecycleCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J6\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J&\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\u001e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0!H\u0016J\b\u0010\"\u001a\u00020\u0003H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H&J\b\u0010%\u001a\u00020\u0003H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u0003H\u0016J&\u0010(\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u000bH&J\b\u0010*\u001a\u00020\u0003H\u0016J\u001c\u0010+\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J.\u0010,\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u0014H&J\b\u00100\u001a\u00020\u0003H&J4\u00101\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020403H\u0016J\u001a\u00105\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020\u0014H\u0017J\"\u00105\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u000bH\u0016¨\u00067"}, d2 = {"Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "", "onBeforeCreateRenderData", "", "hybridView", "Landroid/view/View;", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeTemplateLoad", "view", "path", "onBridgeCallback", "data", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", "onCardLoadStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFirstScreen", "onGlobalPropsInitialized", "onInitialPropsInitialized", "onJsbRegistered", "onLoadFailed", "reason", "onLynxEnvInitialized", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "onRelease", "onRequestFinish", "performInfo", "", "", "onTemplateLoaded", "resFrom", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBaseLifecycleCallback {

    /* compiled from: IBaseLifecycleCallback.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, View view) {
            l.d(view, "hybridView");
        }

        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, View view, Set<String> set) {
            Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            l.d(view, "hybridView");
            l.d(set2, "stateKeys");
        }

        @Deprecated(message = "使用 onTemplateLoaded(view: View?, isOffline: Boolean, resFrom: String) 替代")
        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, View view, boolean z) {
        }

        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, View view, boolean z, String str) {
            l.d(str, "resFrom");
        }

        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
        }

        public static void a(IBaseLifecycleCallback iBaseLifecycleCallback, boolean z) {
        }

        public static void b(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void b(IBaseLifecycleCallback iBaseLifecycleCallback, String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            l.d(map2, "performInfo");
        }

        public static void c(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void d(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void e(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void f(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void g(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void h(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void i(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }

        public static void j(IBaseLifecycleCallback iBaseLifecycleCallback) {
        }
    }

    void a();

    void a(View view);

    void a(View view, String str);

    void a(View view, String str, Bitmap bitmap, boolean z);

    void a(View view, String str, String str2);

    void a(View view, Set<String> set);

    @Deprecated(message = "使用 onTemplateLoaded(view: View?, isOffline: Boolean, resFrom: String) 替代")
    void a(View view, boolean z);

    void a(View view, boolean z, String str);

    void a(x xVar);

    void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map);

    void a(JSONObject jSONObject, x xVar);

    void a(boolean z);

    void b();

    void b(View view);

    void b(View view, String str, String str2);

    void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map);

    void c();

    void d();

    void e();

    void f();

    void g();

    void h();

    void i();

    void j();

    void k();
}
