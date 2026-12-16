package com.bytedance.sdk.bridge.annotation;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.f;
import com.bytedance.sdk.bridge.g;
import com.bytedance.sdk.bridge.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BridgeAnnotationHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static Map<Class<?>, m> a = new ConcurrentHashMap();

    public static void a(Map<Class<?>, m> map) {
        Map<? extends Class<?>, ? extends m> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null) {
            Logger.a.a("BridgeAnnotationHelper", "setSubscriberInfoIndex " + map2.size());
            a.putAll(map2);
        }
    }

    public static Map<Class<?>, m> a() {
        return a;
    }

    public static m a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return b(cls);
    }

    private static m b(Class<?> cls) {
        if (cls != null) {
            Logger.a.a("BridgeAnnotationHelper", "getInfoByReflect - " + cls.getSimpleName());
        }
        m mVar = new m();
        LinkedList linkedList = new LinkedList();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls2 = (Class) ZeusTransformUtils.preCheckCast(linkedList.remove(), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?>[] interfaces = cls2.getInterfaces();
            for (int i = 0; interfaces != null && i < interfaces.length; i++) {
                if (b.class.isAssignableFrom(interfaces[i]) && interfaces[i] != b.class) {
                    linkedList.add(interfaces[i]);
                }
            }
            Class superclass = cls2.getSuperclass();
            if (superclass != null && !a(superclass.getName())) {
                linkedList.add(superclass);
            }
            a(cls2, mVar);
        }
        return mVar;
    }

    private static void a(Class cls, m mVar) {
        Method[] methodArr;
        int i;
        int i2;
        Object obj;
        Object defaultString;
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(a.get(cls), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar2 != null) {
            Iterator<f> it = mVar2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!mVar.a(fVar.b())) {
                    mVar.a(fVar.b(), fVar);
                }
            }
            return;
        }
        m mVar3 = new m();
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (i3 < length) {
            Method method = declaredMethods[i3];
            BridgeMethod bridgeMethod = (BridgeMethod) ZeusTransformUtils.preCheckCast(method.getAnnotation(BridgeMethod.class), BridgeMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bridgeMethod != null) {
                String value = bridgeMethod.value();
                if (!TextUtils.isEmpty(value) && !mVar.a(value)) {
                    method.setAccessible(true);
                    String privilege = bridgeMethod.privilege();
                    String sync = bridgeMethod.sync();
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    g[] gVarArr = new g[parameterAnnotations.length];
                    int i4 = 0;
                    while (i4 < parameterAnnotations.length) {
                        Method[] methodArr2 = declaredMethods;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= parameterAnnotations[i4].length) {
                                i2 = length;
                                break;
                            }
                            i2 = length;
                            if (ZeusTransformUtils.instanceOf(parameterAnnotations[i4][i5], BridgeParam.class)) {
                                BridgeParam bridgeParam = (BridgeParam) ZeusTransformUtils.preCheckCast(parameterAnnotations[i4][i5], BridgeParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                Class<?> cls2 = parameterTypes[i4];
                                String value2 = bridgeParam.value();
                                if (cls2 == Integer.TYPE) {
                                    defaultString = Integer.valueOf(bridgeParam.defaultInt());
                                } else if (cls2 == Long.TYPE) {
                                    defaultString = Long.valueOf(bridgeParam.defaultLong());
                                } else if (cls2 == Boolean.TYPE) {
                                    defaultString = Boolean.valueOf(bridgeParam.defaultBoolean());
                                } else if (cls2 == Double.TYPE) {
                                    defaultString = Double.valueOf(bridgeParam.defaultDouble());
                                } else if (cls2 == Float.TYPE) {
                                    defaultString = Float.valueOf(bridgeParam.defaultFloat());
                                } else if (cls2 == String.class) {
                                    defaultString = bridgeParam.defaultString();
                                } else {
                                    obj = null;
                                    gVarArr[i4] = new g(0, cls2, value2, obj, bridgeParam.required());
                                }
                                obj = defaultString;
                                gVarArr[i4] = new g(0, cls2, value2, obj, bridgeParam.required());
                            } else if (ZeusTransformUtils.instanceOf(parameterAnnotations[i4][i5], BridgeContext.class)) {
                                gVarArr[i4] = new g(1);
                                break;
                            } else {
                                i5++;
                                length = i2;
                            }
                        }
                        if (gVarArr[i4] == null) {
                            throw new IllegalArgumentException("Bridge param must be Annotated! Please check the bridge method [" + value + "]");
                        }
                        i4++;
                        declaredMethods = methodArr2;
                        length = i2;
                    }
                    methodArr = declaredMethods;
                    i = length;
                    f fVar2 = new f(method, value, privilege, sync, gVarArr);
                    mVar.a(value, fVar2);
                    mVar3.a(value, fVar2);
                    i3++;
                    declaredMethods = methodArr;
                    length = i;
                }
            }
            methodArr = declaredMethods;
            i = length;
            i3++;
            declaredMethods = methodArr;
            length = i;
        }
        if (mVar3.a().isEmpty()) {
            return;
        }
        a.put(cls, mVar3);
    }

    private static boolean a(String str) {
        return str.startsWith("java.") || str.startsWith("javax.") || str.startsWith("android.");
    }
}
