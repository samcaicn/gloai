package com.bytedance.android.latch.internal.jsb.module;

import androidx.appcompat.widget.ActivityChooserView;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.jsb.AttachComponentMethodBase;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LynxLatchModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0002J\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/LynxLatchModule;", "Lcom/lynx/jsbridge/LynxModule;", "context", "Landroid/content/Context;", "p", "", "(Landroid/content/Context;Ljava/lang/Object;)V", "attachComponentMethodBase", "Lcom/bytedance/android/latch/internal/jsb/AttachComponentMethodBase;", "params", "Lcom/bytedance/android/latch/internal/jsb/module/LynxLatchModule$Params;", "attachComponent", "", "callback", "Lcom/lynx/react/bridge/Callback;", "getSDKVersion", "", "toWritableArray", "Lcom/lynx/react/bridge/WritableArray;", "Lorg/json/JSONArray;", "toWritableMap", "Lcom/lynx/react/bridge/WritableMap;", "Lorg/json/JSONObject;", "Params", "lib_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxLatchModule extends LynxModule {
    private AttachComponentMethodBase attachComponentMethodBase;
    private final a params;

    /* compiled from: LynxLatchModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.module.LynxLatchModule$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class AnonymousClass1 extends m implements Function0<ab> {
        AnonymousClass1() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            AttachComponentMethodBase attachComponentMethodBase = LynxLatchModule.this.attachComponentMethodBase;
            if (attachComponentMethodBase != null) {
                attachComponentMethodBase.b();
            }
        }
    }

    /* compiled from: LynxLatchModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function1<JSONObject, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LynxLatchModule f2134a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f2135b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LynxLatchModule lynxLatchModule, Callback callback) {
            super(1);
            Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
            this.f2134a = lynxLatchModule;
            this.f2135b = callback2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(JSONObject jSONObject) {
            l.d(jSONObject, "it");
            this.f2135b.invoke(new Object[]{this.f2134a.toWritableMap(jSONObject)});
        }
    }

    /* compiled from: LynxLatchModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/LynxLatchModule$Params;", "", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "onCall", "Lkotlin/Function0;", "", "(Lcom/bytedance/android/latch/internal/LatchStateHolder;Lkotlin/jvm/functions/Function0;)V", "getOnCall", "()Lkotlin/jvm/functions/Function0;", "onRelease", "getOnRelease", "setOnRelease", "(Lkotlin/jvm/functions/Function0;)V", "getStateHolder", "()Lcom/bytedance/android/latch/internal/LatchStateHolder;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Function0<ab> f2131a;

        /* renamed from: b, reason: collision with root package name */
        private final LatchStateHolder f2132b;

        /* renamed from: c, reason: collision with root package name */
        private final Function0<ab> f2133c;

        public a(LatchStateHolder latchStateHolder, Function0<ab> function0) {
            Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(latchStateHolder, "stateHolder");
            l.d(function02, "onCall");
            this.f2132b = latchStateHolder;
            this.f2133c = function02;
        }

        /* renamed from: a, reason: from getter */
        public final LatchStateHolder getF2132b() {
            return this.f2132b;
        }

        public final Function0<ab> b() {
            return this.f2133c;
        }

        public final void a(Function0<ab> function0) {
            this.f2131a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxLatchModule(android.content.Context r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "p"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            java.lang.Class<com.bytedance.android.latch.internal.jsb.module.LynxLatchModule$a> r3 = com.bytedance.android.latch.internal.jsb.module.LynxLatchModule.a.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            com.bytedance.android.latch.internal.jsb.module.LynxLatchModule$a r3 = (com.bytedance.android.latch.internal.jsb.module.LynxLatchModule.a) r3
            r2.params = r3
            com.bytedance.android.latch.internal.jsb.module.LynxLatchModule$1 r4 = new com.bytedance.android.latch.internal.jsb.module.LynxLatchModule$1
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.jsb.module.LynxLatchModule.<init>(android.content.Context, java.lang.Object):void");
    }

    @LynxMethod
    public final void attachComponent(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "callback");
        AttachComponentMethodBase attachComponentMethodBase = new AttachComponentMethodBase(this.params.getF2132b(), this.params.b(), (Function1) ZeusTransformUtils.preCheckCast(new b(this, callback2), Function1.class, "com.byted.broadcast.lite"));
        attachComponentMethodBase.a();
        this.attachComponentMethodBase = attachComponentMethodBase;
    }

    @LynxMethod
    public final int getSDKVersion() {
        return Latch.f2046a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WritableMap toWritableMap(JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        while (keys.hasNext()) {
            String next = keys.next();
            if (next == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            String str = (String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite");
            Object opt = jSONObject.opt(str);
            if (ZeusTransformUtils.instanceOf(opt, Float.class) || ZeusTransformUtils.instanceOf(opt, Double.class)) {
                javaOnlyMap.putDouble(str, jSONObject.getDouble(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONObject.getLong(str);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    javaOnlyMap.putInt(str, (int) j);
                } else {
                    javaOnlyMap.putString(str, String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                javaOnlyMap.putInt(str, jSONObject.getInt(str));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                javaOnlyMap.putString(str, jSONObject.getString(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                javaOnlyMap.putBoolean(str, jSONObject.getBoolean(str));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                l.b(jSONObject2, "getJSONObject(key)");
                javaOnlyMap.putMap(str, toWritableMap(jSONObject2));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                l.b(jSONArray, "getJSONArray(key)");
                javaOnlyMap.putArray(str, toWritableArray(jSONArray));
            } else {
                if (!l.a(opt, JSONObject.NULL)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert value " + opt + " of type " + opt.getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                javaOnlyMap.putNull(str);
            }
        }
        return (WritableMap) ZeusTransformUtils.preCheckCast(javaOnlyMap, WritableMap.class, "com.byted.broadcast.lite");
    }

    private final WritableArray toWritableArray(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (ZeusTransformUtils.instanceOf(opt, Float.class) || ZeusTransformUtils.instanceOf(opt, Double.class)) {
                javaOnlyArray.pushDouble(jSONArray.getDouble(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONArray.getLong(i);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    javaOnlyArray.pushInt((int) j);
                } else {
                    javaOnlyArray.pushString(String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                javaOnlyArray.pushInt(jSONArray.getInt(i));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                javaOnlyArray.pushString(jSONArray.getString(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                javaOnlyArray.pushBoolean(jSONArray.getBoolean(i));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                l.b(jSONObject, "getJSONObject(i)");
                javaOnlyArray.pushMap(toWritableMap(jSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                l.b(jSONArray2, "getJSONArray(i)");
                javaOnlyArray.pushArray(toWritableArray(jSONArray2));
            } else {
                if (!l.a(opt, JSONObject.NULL)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert value " + opt + " of type " + opt.getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                javaOnlyArray.pushNull();
            }
        }
        return (WritableArray) ZeusTransformUtils.preCheckCast(javaOnlyArray, WritableArray.class, "com.byted.broadcast.lite");
    }
}
