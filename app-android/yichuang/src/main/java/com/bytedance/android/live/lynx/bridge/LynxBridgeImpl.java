package com.bytedance.android.live.lynx.bridge;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.l;
import com.bytedance.ies.web.jsbridge2.x;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import org.json.JSONObject;

/* compiled from: LynxBridgeImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J-\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u0012\u0010$\u001a\u00020#2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0014J\u001a\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u001a\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020&2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\f\u0010)\u001a\u00020#*\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/lynx/bridge/LynxBridgeImpl;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "androidContext", "Landroid/content/Context;", IHostAction.BUNDLE_URL, "Lkotlin/Function0;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "<set-?>", "Lcom/bytedance/android/live/lynx/bridge/LiveLynxBridgeModule;", "lynxBridgeModule", "getLynxBridgeModule", "()Lcom/bytedance/android/live/lynx/bridge/LiveLynxBridgeModule;", "setLynxBridgeModule$livehybrid_impl_release", "(Lcom/bytedance/android/live/lynx/bridge/LiveLynxBridgeModule;)V", "Lcom/lynx/tasm/LynxView;", "lynxView", "getLynxView", "()Lcom/lynx/tasm/LynxView;", "setLynxView$livehybrid_impl_release", "(Lcom/lynx/tasm/LynxView;)V", "call", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "methodName", "params", "namespace", "callbackId", "call$livehybrid_impl_release", "getContext", "environment", "Lcom/bytedance/ies/web/jsbridge2/Environment;", "getHybridView", "Landroid/view/View;", "getUrl", "init", "", "invokeJs", "jsonObject", "Lorg/json/JSONObject;", "invokeJsCallback", "data", "modifyJsEventParams", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.bridge.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxBridgeImpl extends com.bytedance.ies.web.jsbridge2.b {
    public static final a c = new a(null);
    public LiveLynxBridgeModule a;
    public LynxView b;
    private final Context m;
    private final Function0<String> n;

    public void a(l lVar) {
        kotlin.jvm.internal.l.d(lVar, "environment");
    }

    public LynxBridgeImpl(Context context, Function0<String> function0) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function0<String> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "androidContext");
        kotlin.jvm.internal.l.d(function02, IHostAction.BUNDLE_URL);
        this.m = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.n = function02;
    }

    /* compiled from: LynxBridgeImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/lynx/bridge/LynxBridgeImpl$Companion;", "", "()V", "BRIDGE_NAME", "", "TAG", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.bridge.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(LiveLynxBridgeModule liveLynxBridgeModule) {
        kotlin.jvm.internal.l.d(liveLynxBridgeModule, "<set-?>");
        this.a = liveLynxBridgeModule;
    }

    public final void a(LynxView lynxView) {
        kotlin.jvm.internal.l.d(lynxView, "<set-?>");
        this.b = lynxView;
    }

    public View a() {
        LynxView lynxView = this.b;
        if (lynxView == null) {
            kotlin.jvm.internal.l.c("lynxView");
        }
        return (View) ZeusTransformUtils.preCheckCast(lynxView, View.class, "com.byted.broadcast.lite");
    }

    public String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.n.invoke(), String.class, "com.byted.broadcast.lite");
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
        WritableMap a2 = com.bytedance.android.live.lynx.bridge.a.a(jSONObject2);
        if (a2 != null) {
            LynxView lynxView = this.b;
            if (lynxView == null) {
                kotlin.jvm.internal.l.c("lynxView");
            }
            lynxView.sendGlobalEvent(str, JavaOnlyArray.a(new Object[]{a2}));
        }
    }

    public void a(String str, x xVar) {
        kotlin.jvm.internal.l.d(str, "data");
        if (xVar != null) {
            LiveLynxBridgeModule liveLynxBridgeModule = this.a;
            if (liveLynxBridgeModule == null) {
                kotlin.jvm.internal.l.c("lynxBridgeModule");
            }
            liveLynxBridgeModule.invokeCallback$livehybrid_impl_release(new JSONObject(str), xVar);
        }
    }

    public void a(JSONObject jSONObject, x xVar) {
        kotlin.jvm.internal.l.d(jSONObject, "data");
        if (xVar != null) {
            LiveLynxBridgeModule liveLynxBridgeModule = this.a;
            if (liveLynxBridgeModule == null) {
                kotlin.jvm.internal.l.c("lynxBridgeModule");
            }
            liveLynxBridgeModule.invokeCallback$livehybrid_impl_release(jSONObject, xVar);
        }
    }

    public final x a(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.l.d(str, "methodName");
        kotlin.jvm.internal.l.d(str2, "params");
        kotlin.jvm.internal.l.d(str3, "namespace");
        kotlin.jvm.internal.l.d(str4, "callbackId");
        x a2 = x.a().c(str).d(str2).e(str4).f(str3).a();
        a(a2);
        kotlin.jvm.internal.l.b(a2, "it");
        com.bytedance.android.live.browser.b.c.a(a2);
        kotlin.jvm.internal.l.b(a2, "Js2JavaCall.builder()\n  …questJsCall(it)\n        }");
        return a2;
    }
}
