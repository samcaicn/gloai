package com.bytedance.android.annie.lynx.bridge;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.lynx.LynxLifecycleCallback;
import com.bytedance.ies.web.jsbridge2.l;
import com.bytedance.ies.web.jsbridge2.x;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import org.json.JSONObject;

/* compiled from: LynxBridgeImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJD\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0014\b\u0004\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020 0\u001fH\u0080\b¢\u0006\u0002\b!J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020&H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010(\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0014J\u0012\u0010)\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0014J\u001a\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u001a\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020+2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\f\u0010.\u001a\u00020 *\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/annie/lynx/bridge/LynxBridgeImpl;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "androidContext", "Landroid/content/Context;", "lifecycleCallbacks", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/bytedance/android/annie/lynx/LynxLifecycleCallback;", "url", "Lkotlin/Function0;", "", "(Landroid/content/Context;Ljava/util/concurrent/ConcurrentLinkedQueue;Lkotlin/jvm/functions/Function0;)V", "<set-?>", "Lcom/bytedance/android/annie/lynx/bridge/AnnieLynxBridgeModule;", "lynxBridgeModule", "getLynxBridgeModule", "()Lcom/bytedance/android/annie/lynx/bridge/AnnieLynxBridgeModule;", "setLynxBridgeModule$annie_lynx_release", "(Lcom/bytedance/android/annie/lynx/bridge/AnnieLynxBridgeModule;)V", "Lcom/lynx/tasm/LynxView;", "lynxView", "getLynxView", "()Lcom/lynx/tasm/LynxView;", "setLynxView$annie_lynx_release", "(Lcom/lynx/tasm/LynxView;)V", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "methodName", "params", "namespace", "callbackId", "beforeInvoke", "Lkotlin/Function1;", "", "call$annie_lynx_release", "getContext", "environment", "Lcom/bytedance/ies/web/jsbridge2/Environment;", "getHybridView", "Landroid/view/View;", "getUrl", "init", "invokeJs", "jsonObject", "Lorg/json/JSONObject;", "invokeJsCallback", "data", "modifyJsEventParams", "Companion", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.bridge.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxBridgeImpl extends com.bytedance.ies.web.jsbridge2.b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f1683c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public AnnieLynxBridgeModule f1684a;

    /* renamed from: b, reason: collision with root package name */
    public LynxView f1685b;
    private final Context m;
    private final ConcurrentLinkedQueue<LynxLifecycleCallback> n;
    private final Function0<String> o;

    public void a(l lVar) {
        kotlin.jvm.internal.l.d(lVar, "environment");
    }

    public LynxBridgeImpl(Context context, ConcurrentLinkedQueue<LynxLifecycleCallback> concurrentLinkedQueue, Function0<String> function0) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0<String> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "androidContext");
        kotlin.jvm.internal.l.d(concurrentLinkedQueue, "lifecycleCallbacks");
        kotlin.jvm.internal.l.d(function02, "url");
        this.m = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.n = concurrentLinkedQueue;
        this.o = function02;
    }

    /* compiled from: LynxBridgeImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/lynx/bridge/LynxBridgeImpl$Companion;", "", "()V", "BRIDGE_NAME", "", "CODE_SUCCESS", "", "TAG", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.bridge.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(AnnieLynxBridgeModule annieLynxBridgeModule) {
        kotlin.jvm.internal.l.d(annieLynxBridgeModule, "<set-?>");
        this.f1684a = annieLynxBridgeModule;
    }

    public final void a(LynxView lynxView) {
        kotlin.jvm.internal.l.d(lynxView, "<set-?>");
        this.f1685b = lynxView;
    }

    public View a() {
        LynxView lynxView = this.f1685b;
        if (lynxView == null) {
            kotlin.jvm.internal.l.c("lynxView");
        }
        return (View) ZeusTransformUtils.preCheckCast(lynxView, View.class, "com.byted.broadcast.lite");
    }

    public String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.o.invoke(), String.class, "com.byted.broadcast.lite");
    }

    public Context getContext(l lVar) {
        kotlin.jvm.internal.l.d(lVar, "environment");
        return this.m;
    }

    public void a(String str) {
        b(new JSONObject(str));
    }

    public void a(JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(jSONObject, "jsonObject");
        b(jSONObject);
    }

    private final void b(JSONObject jSONObject) {
        Object remove;
        Object remove2 = jSONObject.remove("__event_id");
        if (!ZeusTransformUtils.instanceOf(remove2, String.class)) {
            remove2 = null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(remove2, String.class, "com.byted.broadcast.lite");
        if (str == null || (remove = jSONObject.remove("__params")) == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("data", remove);
        WritableMap a2 = com.bytedance.android.annie.lynx.bridge.a.a(jSONObject2);
        if (a2 != null) {
            LynxView lynxView = this.f1685b;
            if (lynxView == null) {
                kotlin.jvm.internal.l.c("lynxView");
            }
            lynxView.sendGlobalEvent(str, JavaOnlyArray.a(new Object[]{a2}));
        }
    }

    public void a(String str, x xVar) {
        kotlin.jvm.internal.l.d(str, "data");
        if (xVar != null) {
            JSONObject jSONObject = new JSONObject(str);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.n, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(jSONObject, xVar);
            }
            AnnieLynxBridgeModule annieLynxBridgeModule = this.f1684a;
            if (annieLynxBridgeModule == null) {
                kotlin.jvm.internal.l.c("lynxBridgeModule");
            }
            annieLynxBridgeModule.invokeCallback$annie_lynx_release(jSONObject, xVar);
        }
    }

    public void a(JSONObject jSONObject, x xVar) {
        kotlin.jvm.internal.l.d(jSONObject, "data");
        if (xVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.n, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(jSONObject, xVar);
            }
            AnnieLynxBridgeModule annieLynxBridgeModule = this.f1684a;
            if (annieLynxBridgeModule == null) {
                kotlin.jvm.internal.l.c("lynxBridgeModule");
            }
            annieLynxBridgeModule.invokeCallback$annie_lynx_release(jSONObject, xVar);
        }
    }
}
