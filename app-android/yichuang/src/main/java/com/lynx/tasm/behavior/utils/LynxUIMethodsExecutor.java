package com.lynx.tasm.behavior.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxUIMethodsExecutor {
    private static final Map<Class<?>, a<?>> a = new HashMap();

    public static void a(LynxBaseUI lynxBaseUI, String str, ReadableMap readableMap, Callback callback) {
        try {
            a(lynxBaseUI.getClass()).invoke(lynxBaseUI, str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Exception e) {
            RuntimeException runtimeException = new RuntimeException("Invoke method '" + str + "' error: " + e.getMessage(), e);
            runtimeException.setStackTrace(e.getStackTrace());
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBaseUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(runtimeException, Constants.CheckUpdateRequestError.REQUEST_FAIL_INTERCEPT, lynxBaseUI.getPlatformCustomInfo());
        }
    }

    static <T extends LynxBaseUI> a<T> a(Class<? extends LynxBaseUI> cls) {
        Map<Class<?>, a<?>> map = a;
        a<T> aVar = (a) ZeusTransformUtils.preCheckCast(map.get(cls), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = (a) ZeusTransformUtils.preCheckCast(b(cls), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null) {
                String str = "MethodInvoker not generated for class: " + cls.getName() + ". You should add module lynxProcessor";
                LLog.e("MethodsExecutor", str);
                if (LynxEnv.e().B() && LynxEnv.e().l()) {
                    throw new IllegalStateException(str);
                }
                aVar = new FallbackLynxUIMethodInvoker<>(cls);
            }
            map.put(cls, aVar);
        }
        return aVar;
    }

    private static <T> T b(Class<?> cls) {
        String str = cls.getName() + "$$MethodInvoker";
        try {
            return (T) ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            throw new RuntimeException("Unable to instantiate methods invoker for " + str, e);
        } catch (InstantiationException e2) {
            e = e2;
            throw new RuntimeException("Unable to instantiate methods invoker for " + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FallbackLynxUIMethodInvoker<T extends LynxBaseUI> implements a<T> {
        private Map<String, Method> a;

        public FallbackLynxUIMethodInvoker(Class<? extends LynxBaseUI> cls) {
            this.a = b.a(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.a
        public void invoke(T t, String str, ReadableMap readableMap, Callback callback) {
            ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Method method = (Method) ZeusTransformUtils.preCheckCast(this.a.get(str), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (method == null) {
                callback2.invoke(3);
                return;
            }
            try {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 0) {
                    method.invoke(t, new Object[0]);
                } else if (parameterTypes.length == 1) {
                    if (parameterTypes[0] == ReadableMap.class) {
                        method.invoke(t, readableMap2);
                    } else if (parameterTypes[0] == Callback.class) {
                        method.invoke(t, callback2);
                    }
                } else if (parameterTypes[0] == ReadableMap.class && parameterTypes[1] == Callback.class) {
                    method.invoke(t, readableMap2, callback2);
                } else {
                    callback2.invoke(4);
                    LLog.b("FallbackMethodInvoker", "invoke target method: params invalid");
                }
            } catch (Exception e) {
                callback2.invoke(1);
                LLog.b("FallbackMethodInvoker", "invoke target method exception," + e.getMessage());
            }
        }
    }
}
