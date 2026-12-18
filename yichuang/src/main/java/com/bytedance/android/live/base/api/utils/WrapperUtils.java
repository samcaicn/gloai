package com.bytedance.android.live.base.api.utils;

import android.util.Log;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListViewWrapper;
import com.bytedance.android.live.base.api.IEventListenerWrapper;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.api.ILiveHostActionParamWrapper;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterPreviewCoverViewWrapper;
import com.bytedance.android.live.base.api.IOuterLiveRoomServiceWrapper;
import com.bytedance.android.live.base.api.IOuterLiveServiceWrapper;
import com.bytedance.android.live.base.api.LocationProviderWrapper;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.base.api.callback_.CommonCallbackWrapper;
import com.bytedance.android.live.base.api.callback_.EmptyCallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILivePreviewLayoutWrapper;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.outer.ILiveStatusListenerWrapper;
import com.bytedance.android.live.base.api.outer.ILiveViewWrapper;
import com.bytedance.android.live.base.api.outer.IStandalonePreviewViewWrapper;
import com.bytedance.android.live.base.api.outer.data.AnchorInfoWrapper;
import com.bytedance.android.live.base.api.outer.data.CityWrapper;
import com.bytedance.android.live.base.api.outer.data.OpenUserInfoWrapper;
import com.bytedance.android.live.base.api.outer.data.RoomInfoWrapper;
import com.bytedance.android.live.base.api.param.IUserIdGetterWrapper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.api.push.PushCallbackWrapper;
import com.bytedance.android.live.base.api.push.PushInterceptorWrapper;
import com.bytedance.android.live.base.api.push.model.PushDataWrapper;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class WrapperUtils {
    private static final String TAG = "WrapperUtils";
    public static HashMap<Class<?>, Class<?>> sBaseToWrapperClassMap = new HashMap<>();
    public static HashMap<Class<?>, Class<?>> sBaseToWrapperInterfaceMap = new HashMap<>();
    public static HashMap<Class<?>, Class<?>> sWrapperToBaseClassMap;
    public static HashMap<Class<?>, Class<?>> sWrapperToBaseInterfaceMap;

    static {
        sWrapperToBaseClassMap = new HashMap<>();
        sWrapperToBaseInterfaceMap = new HashMap<>();
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(AnchorInfoWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), AnchorInfoWrapper.class);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(CityWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), CityWrapper.class);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(OpenUserInfoWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), OpenUserInfoWrapper.class);
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(RoomInfoWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), RoomInfoWrapper.class);
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(ILivePreviewLayoutWrapper.BuilderWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePreviewLayoutWrapper.BuilderWrapper.class);
        } catch (ClassNotFoundException e5) {
            e5.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(PushDataWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), PushDataWrapper.class);
        } catch (ClassNotFoundException e6) {
            e6.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(PushUIConfigWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), PushUIConfigWrapper.class);
        } catch (ClassNotFoundException e7) {
            e7.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(ILivePushWrapper.PushTypeWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePushWrapper.PushTypeWrapper.class);
        } catch (ClassNotFoundException e8) {
            e8.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(ILivePushWrapper.ClickTypeWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePushWrapper.ClickTypeWrapper.class);
        } catch (ClassNotFoundException e9) {
            e9.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(PushInterceptorWrapper.InterceptResultWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), PushInterceptorWrapper.InterceptResultWrapper.class);
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(IEventListenerWrapper.EventWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IEventListenerWrapper.EventWrapper.class);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName(ILiveHostContextParamWrapper.BuilderWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveHostContextParamWrapper.BuilderWrapper.class);
        } catch (ClassNotFoundException e12) {
            e12.printStackTrace();
        }
        try {
            sBaseToWrapperClassMap.put(ZeusTransformUtils.forName("com.bytedance.android.livehostapi.platform.TokenInfo", "com.byted.broadcast.lite"), TokenInfoWrapper.class);
        } catch (ClassNotFoundException e13) {
            e13.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(CallbackWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), CallbackWrapper.class);
        } catch (ClassNotFoundException e14) {
            e14.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(CommonCallbackWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), CommonCallbackWrapper.class);
        } catch (ClassNotFoundException e15) {
            e15.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(EmptyCallbackWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), EmptyCallbackWrapper.class);
        } catch (ClassNotFoundException e16) {
            e16.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILivePreviewLayoutWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePreviewLayoutWrapper.class);
        } catch (ClassNotFoundException e17) {
            e17.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILivePreviewLayoutWrapper.OnRefreshListenerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePreviewLayoutWrapper.OnRefreshListenerWrapper.class);
        } catch (ClassNotFoundException e18) {
            e18.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveProviderWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveProviderWrapper.class);
        } catch (ClassNotFoundException e19) {
            e19.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveStatusListenerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveStatusListenerWrapper.class);
        } catch (ClassNotFoundException e20) {
            e20.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveViewWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveViewWrapper.class);
        } catch (ClassNotFoundException e21) {
            e21.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IStandalonePreviewViewWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IStandalonePreviewViewWrapper.class);
        } catch (ClassNotFoundException e22) {
            e22.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILivePushWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILivePushWrapper.class);
        } catch (ClassNotFoundException e23) {
            e23.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(PushCallbackWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), PushCallbackWrapper.class);
        } catch (ClassNotFoundException e24) {
            e24.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(PushInterceptorWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), PushInterceptorWrapper.class);
        } catch (ClassNotFoundException e25) {
            e25.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IBaseHorizontalLiveListViewWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IBaseHorizontalLiveListViewWrapper.class);
        } catch (ClassNotFoundException e26) {
            e26.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IEventListenerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IEventListenerWrapper.class);
        } catch (ClassNotFoundException e27) {
            e27.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IHostPermissionWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IHostPermissionWrapper.class);
        } catch (ClassNotFoundException e28) {
            e28.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveBorderAnimControllerWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveBorderAnimControllerWrapper.class);
        } catch (ClassNotFoundException e29) {
            e29.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveHostActionParamWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveHostActionParamWrapper.class);
        } catch (ClassNotFoundException e30) {
            e30.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveHostContextParamWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveHostContextParamWrapper.class);
        } catch (ClassNotFoundException e31) {
            e31.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IUserIdGetterWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IUserIdGetterWrapper.class);
        } catch (ClassNotFoundException e32) {
            e32.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveInitCallbackWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveInitCallbackWrapper.class);
        } catch (ClassNotFoundException e33) {
            e33.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(ILiveOuterPreviewCoverViewWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), ILiveOuterPreviewCoverViewWrapper.class);
        } catch (ClassNotFoundException e34) {
            e34.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IOuterLiveRoomServiceWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IOuterLiveRoomServiceWrapper.class);
        } catch (ClassNotFoundException e35) {
            e35.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(IOuterLiveServiceWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), IOuterLiveServiceWrapper.class);
        } catch (ClassNotFoundException e36) {
            e36.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(LocationProviderWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), LocationProviderWrapper.class);
        } catch (ClassNotFoundException e37) {
            e37.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName(MethodChannelServiceWrapper.BASE_CLASS_NAME, "com.byted.broadcast.lite"), MethodChannelServiceWrapper.class);
        } catch (ClassNotFoundException e38) {
            e38.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName("com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuth", "com.byted.broadcast.lite"), IHostTokenInjectionAuthWrapper.class);
        } catch (ClassNotFoundException e39) {
            e39.printStackTrace();
        }
        try {
            sBaseToWrapperInterfaceMap.put(ZeusTransformUtils.forName("com.bytedance.android.livehostapi.platform.TokenRefreshCallback", "com.byted.broadcast.lite"), TokenRefreshCallbackWrapper.class);
        } catch (ClassNotFoundException e40) {
            e40.printStackTrace();
        }
        sWrapperToBaseClassMap = getInverseMap(sBaseToWrapperClassMap);
        sWrapperToBaseInterfaceMap = getInverseMap(sBaseToWrapperInterfaceMap);
    }

    public static <T> void setField(Object obj, String str, T t) {
        try {
            Reflector.with(obj).field(str).set(t);
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
        }
    }

    public static <T> T getField(Object obj, String str, T t) {
        T t2 = (T) getField(obj, str);
        return t2 == null ? t : t2;
    }

    public static <T> T getField(Object obj, String str) {
        try {
            return (T) Reflector.on(obj.getClass()).field(str).get(obj);
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T> T invokeMethod(Object obj, String str) {
        try {
            return (T) Reflector.on(obj.getClass()).method(str, new Class[0]).callByCaller(obj, new Object[0]);
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T> T invokeMethod(Object obj, String str, Object... objArr) {
        try {
            return (T) Reflector.on(obj.getClass()).method(str, new Class[0]).callByCaller(obj, objArr);
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T> T createWrapperInterface(Object obj, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cls);
        return (T) createWrapperInterface(obj, arrayList);
    }

    public static <T> T createWrapperInterface(final Object obj, List<Class<?>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            Log.e(TAG, "classList can not be null");
            return null;
        }
        final Class[] clsArr = (Class[]) list2.toArray(new Class[list2.size()]);
        return (T) Proxy.newProxyInstance(clsArr[0].getClassLoader(), clsArr, new InvocationHandler() { // from class: com.bytedance.android.live.base.api.utils.WrapperUtils.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Class<?>[] parameterTypes = method.getParameterTypes();
                ArrayList arrayList = new ArrayList();
                for (Class<?> cls : parameterTypes) {
                    if (WrapperUtils.sWrapperToBaseClassMap.containsKey(cls)) {
                        arrayList.add(WrapperUtils.sWrapperToBaseClassMap.get(cls));
                    } else if (WrapperUtils.sWrapperToBaseInterfaceMap.containsKey(cls)) {
                        arrayList.add(WrapperUtils.sWrapperToBaseInterfaceMap.get(cls));
                    } else {
                        arrayList.add(cls);
                    }
                }
                Class<?>[] clsArr2 = (Class[]) arrayList.toArray(new Class[arrayList.size()]);
                Class<?> returnType = method.getReturnType();
                boolean z = WrapperUtils.sWrapperToBaseClassMap.containsKey(returnType) || WrapperUtils.sWrapperToBaseInterfaceMap.containsKey(returnType);
                Object[] convertToBaseArgs = WrapperUtils.convertToBaseArgs(objArr);
                for (Class cls2 : clsArr) {
                    try {
                        Object callByCaller = Reflector.on((Class<?>) ZeusTransformUtils.preCheckCast(WrapperUtils.sWrapperToBaseInterfaceMap.get(cls2), Class.class, "com.byted.broadcast.lite")).method(method.getName(), clsArr2).callByCaller(obj, convertToBaseArgs);
                        if (z) {
                            callByCaller = WrapperUtils.convertToWrapperArg(callByCaller);
                        }
                        return callByCaller;
                    } catch (Reflector.ReflectedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    return method.invoke(obj, convertToBaseArgs);
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }

    public static <T> T createBaseInterface(Object obj, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cls);
        return (T) createBaseInterface(obj, arrayList);
    }

    public static <T> T createBaseInterface(final Object obj, List<Class<?>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            Log.e(TAG, "classList was null");
            return null;
        }
        final Class[] clsArr = (Class[]) list2.toArray(new Class[list2.size()]);
        return (T) Proxy.newProxyInstance(clsArr[0].getClassLoader(), clsArr, new InvocationHandler() { // from class: com.bytedance.android.live.base.api.utils.WrapperUtils.2
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Class<?>[] parameterTypes = method.getParameterTypes();
                ArrayList arrayList = new ArrayList();
                for (Class<?> cls : parameterTypes) {
                    if (WrapperUtils.sBaseToWrapperClassMap.containsKey(cls)) {
                        arrayList.add(WrapperUtils.sBaseToWrapperClassMap.get(cls));
                    } else if (WrapperUtils.sBaseToWrapperInterfaceMap.containsKey(cls)) {
                        arrayList.add(WrapperUtils.sBaseToWrapperInterfaceMap.get(cls));
                    } else {
                        arrayList.add(cls);
                    }
                }
                Class<?>[] clsArr2 = (Class[]) arrayList.toArray(new Class[arrayList.size()]);
                Class<?> returnType = method.getReturnType();
                boolean z = WrapperUtils.sBaseToWrapperInterfaceMap.containsKey(returnType) || WrapperUtils.sBaseToWrapperClassMap.containsKey(returnType);
                boolean equals = returnType.equals(List.class);
                Object[] convertToWrapperArgs = WrapperUtils.convertToWrapperArgs(objArr);
                for (Class cls2 : clsArr) {
                    try {
                        Object callByCaller = Reflector.on((Class<?>) ZeusTransformUtils.preCheckCast(WrapperUtils.sBaseToWrapperInterfaceMap.get(cls2), Class.class, "com.byted.broadcast.lite")).method(method.getName(), clsArr2).callByCaller(obj, convertToWrapperArgs);
                        if (z) {
                            return WrapperUtils.convertToBaseArg(callByCaller);
                        }
                        if (!equals) {
                            return callByCaller;
                        }
                        Object[] convertToBaseArgs = WrapperUtils.convertToBaseArgs(new Object[]{callByCaller});
                        return convertToBaseArgs.length > 0 ? convertToBaseArgs[0] : convertToBaseArgs;
                    } catch (Reflector.ReflectedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    return method.invoke(obj, convertToWrapperArgs);
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }

    public static Object[] convertToWrapperArgs(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj == null) {
                arrayList.add(null);
            } else if (ZeusTransformUtils.instanceOf(obj, List.class)) {
                List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(convertToWrapperArg(it.next()));
                }
                arrayList.add(arrayList2);
            } else if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite");
                HashMap hashMap = new HashMap();
                for (Object obj2 : map.keySet()) {
                    hashMap.put(convertToWrapperArg(obj2), convertToWrapperArg(map.get(obj2)));
                }
                arrayList.add(hashMap);
            } else if (obj.getClass().isArray()) {
                arrayList.add(convertToWrapperArgs((Object[]) obj));
            } else {
                arrayList.add(convertToWrapperArg(obj));
            }
        }
        return arrayList.toArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
    
        switch(r2) {
            case 0: goto L118;
            case 1: goto L117;
            case 2: goto L116;
            case 3: goto L115;
            case 4: goto L114;
            case 5: goto L113;
            case 6: goto L112;
            case 7: goto L111;
            case 8: goto L110;
            case 9: goto L109;
            case 10: goto L108;
            case 11: goto L107;
            case 12: goto L106;
            default: goto L121;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        return new com.bytedance.android.live.base.api.outer.data.AnchorInfoWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e6, code lost:
    
        return new com.bytedance.android.live.base.api.push.PushInterceptorWrapper.InterceptResultWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ec, code lost:
    
        return new com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f2, code lost:
    
        return new com.bytedance.android.live.base.api.ILiveHostContextParamWrapper.BuilderWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f8, code lost:
    
        return new com.bytedance.android.livehostapi.platform.TokenInfoWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fe, code lost:
    
        return new com.bytedance.android.live.base.api.outer.ILivePreviewLayoutWrapper.BuilderWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0104, code lost:
    
        return new com.bytedance.android.live.base.api.outer.data.RoomInfoWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010a, code lost:
    
        return new com.bytedance.android.live.base.api.outer.data.CityWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0110, code lost:
    
        return new com.bytedance.android.live.base.api.outer.data.OpenUserInfoWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0116, code lost:
    
        return new com.bytedance.android.live.base.api.push.ILivePushWrapper.PushTypeWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x011c, code lost:
    
        return new com.bytedance.android.live.base.api.IEventListenerWrapper.EventWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0122, code lost:
    
        return new com.bytedance.android.live.base.api.push.ILivePushWrapper.ClickTypeWrapper(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0128, code lost:
    
        return new com.bytedance.android.live.base.api.push.model.PushDataWrapper(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object convertToWrapperArg(java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.base.api.utils.WrapperUtils.convertToWrapperArg(java.lang.Object):java.lang.Object");
    }

    public static Object[] convertToBaseArgs(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj == null) {
                arrayList.add(null);
            } else if (ZeusTransformUtils.instanceOf(obj, List.class)) {
                List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(convertToBaseArg(it.next()));
                }
                arrayList.add(arrayList2);
            } else if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite");
                HashMap hashMap = new HashMap();
                for (Object obj2 : map.keySet()) {
                    hashMap.put(convertToBaseArg(obj2), convertToBaseArg(map.get(obj2)));
                }
                arrayList.add(hashMap);
            } else if (obj.getClass().isArray()) {
                arrayList.add(convertToBaseArgs((Object[]) obj));
            } else {
                arrayList.add(convertToBaseArg(obj));
            }
        }
        return arrayList.toArray();
    }

    public static Object convertToBaseArg(Object obj) {
        if (obj == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(obj, AnchorInfoWrapper.class)) {
            return ((AnchorInfoWrapper) ZeusTransformUtils.preCheckCast(obj, AnchorInfoWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, CityWrapper.class)) {
            return ((CityWrapper) ZeusTransformUtils.preCheckCast(obj, CityWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, OpenUserInfoWrapper.class)) {
            return ((OpenUserInfoWrapper) ZeusTransformUtils.preCheckCast(obj, OpenUserInfoWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, RoomInfoWrapper.class)) {
            return ((RoomInfoWrapper) ZeusTransformUtils.preCheckCast(obj, RoomInfoWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, ILivePreviewLayoutWrapper.BuilderWrapper.class)) {
            return ((ILivePreviewLayoutWrapper.BuilderWrapper) ZeusTransformUtils.preCheckCast(obj, ILivePreviewLayoutWrapper.BuilderWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, PushDataWrapper.class)) {
            return ((PushDataWrapper) ZeusTransformUtils.preCheckCast(obj, PushDataWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, PushUIConfigWrapper.class)) {
            return ((PushUIConfigWrapper) ZeusTransformUtils.preCheckCast(obj, PushUIConfigWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, ILivePushWrapper.PushTypeWrapper.class)) {
            return ((ILivePushWrapper.PushTypeWrapper) ZeusTransformUtils.preCheckCast(obj, ILivePushWrapper.PushTypeWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, ILivePushWrapper.ClickTypeWrapper.class)) {
            return ((ILivePushWrapper.ClickTypeWrapper) ZeusTransformUtils.preCheckCast(obj, ILivePushWrapper.ClickTypeWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, PushInterceptorWrapper.InterceptResultWrapper.class)) {
            return ((PushInterceptorWrapper.InterceptResultWrapper) ZeusTransformUtils.preCheckCast(obj, PushInterceptorWrapper.InterceptResultWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, IEventListenerWrapper.EventWrapper.class)) {
            return ((IEventListenerWrapper.EventWrapper) ZeusTransformUtils.preCheckCast(obj, IEventListenerWrapper.EventWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, ILiveHostContextParamWrapper.BuilderWrapper.class)) {
            return ((ILiveHostContextParamWrapper.BuilderWrapper) ZeusTransformUtils.preCheckCast(obj, ILiveHostContextParamWrapper.BuilderWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        if (ZeusTransformUtils.instanceOf(obj, TokenInfoWrapper.class)) {
            return ((TokenInfoWrapper) ZeusTransformUtils.preCheckCast(obj, TokenInfoWrapper.class, "com.byted.broadcast.lite")).convertToBase();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Class<?>> it = sWrapperToBaseInterfaceMap.keySet().iterator();
        while (it.hasNext()) {
            Class cls = (Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(cls, obj)) {
                arrayList.add(sWrapperToBaseInterfaceMap.get(cls));
            }
        }
        return arrayList.isEmpty() ? obj : createBaseInterface(obj, arrayList);
    }

    public static <S, T> HashMap<T, S> getInverseMap(Map<S, T> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        LinkedHashMap linkedHashMap = (HashMap<T, S>) new HashMap();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            linkedHashMap.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap;
    }
}
