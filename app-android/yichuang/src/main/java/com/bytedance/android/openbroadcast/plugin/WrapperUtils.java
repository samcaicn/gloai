package com.bytedance.android.openbroadcast.plugin;

import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.plugin.Reflector;
import com.bytedance.android.openbroadcast.wrapper.AccountAuthCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IAccountInfoCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastInterceptWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastRoomCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastViewCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.InitBroadcastListenerWrapper;
import com.bytedance.android.openbroadcast.wrapper.OnBroadcastCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BaseResponseWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastInitConfigWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.RoomStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.SendStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.TokenWrapper;
import com.bytedance.geckox.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: WrapperUtils.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00012\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0007J\u001a\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00012\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0007J\u001a\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00012\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0007J'\u0010\u001f\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010 \u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0007¢\u0006\u0002\u0010!J'\u0010\"\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010 \u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0007¢\u0006\u0002\u0010!J'\u0010#\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010 \u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0007¢\u0006\u0002\u0010!J\"\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010&\u001a\u00020\nH\u0002J=\u0010'\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010 \u001a\u00020\u00012\n\u0010(\u001a\u0006\u0012\u0002\b\u00030\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00072\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0002\u0010*J\"\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010&\u001a\u00020\nH\u0002J=\u0010,\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010 \u001a\u00020\u00012\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00072\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0002\u0010*J\"\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010&\u001a\u00020\nH\u0002JA\u0010/\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u00012\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00072\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0002\u0010*J#\u00100\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u0004¢\u0006\u0002\u00103J \u00104\u001a\u00020\n2\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u00106\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J3\u00107\u001a\u000208*\u0006\u0012\u0002\b\u00030\u00072!\u00109\u001a\u001d\u0012\u0013\u0012\u00110;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0004\u0012\u0002080:H\u0002J\f\u0010?\u001a\u000208*\u00020@H\u0002J4\u0010A\u001a\u000208*\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070B2\u0006\u0010C\u001a\u00020\u00042\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\t\u001a\u00020\n8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\"\u0010\f\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u00020\u0004*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R<\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u00170\u0006\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0016*\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00160\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006E"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/WrapperUtils;", "", "()V", "TAG", "", "baseToWrapperClassMap", "", "Ljava/lang/Class;", "baseToWrapperInterfaceMap", "isDebug", "", "()Z", "wrapperToBaseClassMap", "wrapperToBaseInterfaceMap", "defaultValue", "getDefaultValue", "(Ljava/lang/Class;)Ljava/lang/Object;", "describe", "Ljava/lang/reflect/Method;", "getDescribe", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "reverse", "T", "S", "getReverse", "(Ljava/util/Map;)Ljava/util/Map;", "convert2Base", "wrapper", "wrapperClass", "convert2BaseInterface", "convert2BaseModel", "convert2Wrapper", "base", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "convert2WrapperInterface", "convert2WrapperModel", "convertClass", "baseClass", "base2Wrapper", "convertInterface", "baseInterface", "destInterface", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/Object;", "convertInterfaceClass", "convertModel", "destClass", "convertModelClass", "convertObject", "getField", "obj", "fieldName", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "isEnumMatch", "baseEnumType", "destEnumType", "forEachField", "", "action", "Lkotlin/Function1;", "Ljava/lang/reflect/Field;", "Lkotlin/ParameterName;", "name", "field", "throwIfDebug", "", "tryPut", "", "className", "clazz", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WrapperUtils {
    public static final WrapperUtils INSTANCE;
    private static final String TAG = "WrapperUtils";
    private static final Map<Class<?>, Class<?>> baseToWrapperClassMap;
    private static final Map<Class<?>, Class<?>> baseToWrapperInterfaceMap;
    private static final Map<Class<?>, Class<?>> wrapperToBaseClassMap;
    private static final Map<Class<?>, Class<?>> wrapperToBaseInterfaceMap;

    private final boolean isDebug() {
        return false;
    }

    private WrapperUtils() {
    }

    static {
        WrapperUtils wrapperUtils = new WrapperUtils();
        INSTANCE = wrapperUtils;
        HashMap hashMap = new HashMap();
        wrapperUtils.tryPut(hashMap, AccountInfoRespWrapper.BASE_CLASS_NAME, AccountInfoRespWrapper.class);
        wrapperUtils.tryPut(hashMap, BaseResponseWrapper.BASE_CLASS_NAME, BaseResponseWrapper.class);
        wrapperUtils.tryPut(hashMap, BroadcastInitConfigWrapper.BASE_CLASS_NAME, BroadcastInitConfigWrapper.class);
        wrapperUtils.tryPut(hashMap, BroadcastPrivacyConfigWrapper.BASE_CLASS_NAME, BroadcastPrivacyConfigWrapper.class);
        wrapperUtils.tryPut(hashMap, CamTypeWrapper.BASE_CLASS_NAME, CamTypeWrapper.class);
        wrapperUtils.tryPut(hashMap, EndLiveRespWrapper.BASE_CLASS_NAME, EndLiveRespWrapper.class);
        wrapperUtils.tryPut(hashMap, LiveAngleWrapper.BASE_CLASS_NAME, LiveAngleWrapper.class);
        wrapperUtils.tryPut(hashMap, ResumeLiveRespWrapper.BASE_CLASS_NAME, ResumeLiveRespWrapper.class);
        wrapperUtils.tryPut(hashMap, RoomStatusRespWrapper.BASE_CLASS_NAME, RoomStatusRespWrapper.class);
        wrapperUtils.tryPut(hashMap, SendStatusRespWrapper.BASE_CLASS_NAME, SendStatusRespWrapper.class);
        wrapperUtils.tryPut(hashMap, StartLiveRespWrapper.BASE_CLASS_NAME, StartLiveRespWrapper.class);
        wrapperUtils.tryPut(hashMap, TokenWrapper.BASE_CLASS_NAME, TokenWrapper.class);
        baseToWrapperClassMap = hashMap;
        wrapperToBaseClassMap = wrapperUtils.getReverse(hashMap);
        HashMap hashMap2 = new HashMap();
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.AccountAuthCallback", AccountAuthCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IAccountInfoCallback", IAccountInfoCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IAuthInfoDelegate", IAuthInfoDelegateWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IAuthInfoDelegate$IAuthCallback", IAuthInfoDelegateWrapper.IAuthCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastDialogCallback", IBroadcastDialogCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastIntercept", IBroadcastInterceptWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastIntercept$IInterceptResult", IBroadcastInterceptWrapper.IInterceptResultWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastLocationView", IBroadcastLocationViewWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastRoomCallback", IBroadcastRoomCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastViewCallback", IBroadcastViewCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.ILiveOuterBroadcastView", ILiveOuterBroadcastViewWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.InitBroadcastListener", InitBroadcastListenerWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.OnBroadcastCallback", OnBroadcastCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastCallback", IBroadcastCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastPageCallback", IBroadcastPageCallbackWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IOuterBroadcastService", IOuterBroadcastServiceWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastApi", IBroadcastApiWrapper.class);
        wrapperUtils.tryPut(hashMap2, "com.bytedance.android.openlive.broadcast.api.IBroadcastAuth", IBroadcastAuthWrapper.class);
        baseToWrapperInterfaceMap = hashMap2;
        wrapperToBaseInterfaceMap = wrapperUtils.getReverse(hashMap2);
    }

    public final <T> T convert2Wrapper(Object base, Class<T> wrapperClass) {
        l.e(base, "base");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertClass = convertClass(wrapperClass, false);
        l.a(convertClass);
        T t = (T) convertObject(base, convertClass, wrapperClass, true);
        l.a(t);
        return t;
    }

    public final Object convert2Base(Object wrapper, Class<?> wrapperClass) {
        l.e(wrapper, "wrapper");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertClass = convertClass(wrapperClass, false);
        l.a(convertClass);
        Object convertObject = convertObject(wrapper, wrapperClass, convertClass, false);
        l.a(convertObject);
        return convertObject;
    }

    public final <T> T convert2WrapperModel(Object base, Class<T> wrapperClass) {
        l.e(base, "base");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertModelClass = convertModelClass(wrapperClass, false);
        l.a(convertModelClass);
        T t = (T) convertModel(base, convertModelClass, wrapperClass, true);
        l.a(t);
        return t;
    }

    public final Object convert2BaseModel(Object wrapper, Class<?> wrapperClass) {
        l.e(wrapper, "wrapper");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertModelClass = convertModelClass(wrapperClass, false);
        l.a(convertModelClass);
        Object convertModel = convertModel(wrapper, wrapperClass, convertModelClass, false);
        l.a(convertModel);
        return convertModel;
    }

    public final <T> T convert2WrapperInterface(Object base, Class<T> wrapperClass) {
        l.e(base, "base");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertInterfaceClass = convertInterfaceClass(wrapperClass, false);
        l.a(convertInterfaceClass);
        T t = (T) convertInterface(base, convertInterfaceClass, wrapperClass, true);
        l.a(t);
        return t;
    }

    public final Object convert2BaseInterface(Object wrapper, Class<?> wrapperClass) {
        l.e(wrapper, "wrapper");
        l.e(wrapperClass, "wrapperClass");
        Class<?> convertInterfaceClass = convertInterfaceClass(wrapperClass, false);
        l.a(convertInterfaceClass);
        Object convertInterface = convertInterface(wrapper, wrapperClass, convertInterfaceClass, false);
        l.a(convertInterface);
        return convertInterface;
    }

    private final Class<?> convertClass(Class<?> baseClass, boolean base2Wrapper) {
        return baseClass.isInterface() ? convertInterfaceClass(baseClass, base2Wrapper) : convertModelClass(baseClass, base2Wrapper);
    }

    private final Class<?> convertModelClass(Class<?> baseClass, boolean base2Wrapper) {
        return (base2Wrapper ? baseToWrapperClassMap : wrapperToBaseClassMap).get(baseClass);
    }

    private final Class<?> convertInterfaceClass(Class<?> baseClass, boolean base2Wrapper) {
        return (base2Wrapper ? baseToWrapperInterfaceMap : wrapperToBaseInterfaceMap).get(baseClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T convertObject(Object base, Class<?> baseClass, Class<T> destClass, boolean base2Wrapper) {
        if (base == 0 || baseClass == destClass) {
            return base;
        }
        if (!baseClass.isInstance(base)) {
            throw new IllegalStateException(("base object [" + base.getClass() + "] is not instance of base class [" + baseClass + ']').toString());
        }
        if (!(baseClass.isInterface() == destClass.isInterface())) {
            throw new IllegalStateException(("base class [" + baseClass + "] and dest class [" + destClass + "] must be interface or model").toString());
        }
        if (destClass.isInterface()) {
            if (!(destClass == convertInterfaceClass(baseClass, base2Wrapper))) {
                throw new IllegalStateException(("base interface [" + baseClass + "] not match dest interface [" + destClass + ']').toString());
            }
            return (T) convertInterface(base, baseClass, destClass, base2Wrapper);
        }
        if (!(destClass == convertModelClass(baseClass, base2Wrapper))) {
            throw new IllegalStateException(("base model [" + baseClass + "] not match dest model [" + destClass + ']').toString());
        }
        return (T) convertModel(base, baseClass, destClass, base2Wrapper);
    }

    private final <T> T convertModel(Object base, Class<?> baseClass, Class<T> destClass, boolean base2Wrapper) {
        if (base2Wrapper && destClass.isEnum() && !baseClass.isEnum()) {
            if (destClass == CamTypeWrapper.class) {
                return (T) CamTypeWrapper.INSTANCE.getCamType(base);
            }
            if (destClass == LiveAngleWrapper.class) {
                return (T) LiveAngleWrapper.INSTANCE.getLiveAngle(base);
            }
        }
        if (!(baseClass.isEnum() == destClass.isEnum())) {
            throw new IllegalStateException(("base class [" + baseClass + "] and dest class [" + destClass + "] must be enum or model").toString());
        }
        if (baseClass.isEnum()) {
            T[] enumConstants = destClass.getEnumConstants();
            l.a(enumConstants);
            l.a(base, "null cannot be cast to non-null type kotlin.Enum<*>");
            return enumConstants[((Enum) base).ordinal()];
        }
        HashMap hashMap = new HashMap();
        forEachField(baseClass, new WrapperUtils$convertModel$3(hashMap, base));
        T newInstance = destClass.newInstance();
        forEachField(destClass, new WrapperUtils$convertModel$4(hashMap, base2Wrapper, newInstance));
        return newInstance;
    }

    private final <T> T convertInterface(final Object base, final Class<?> baseInterface, Class<T> destInterface, final boolean base2Wrapper) {
        return (T) Proxy.newProxyInstance(destInterface.getClassLoader(), new Class[]{destInterface}, new InvocationHandler() { // from class: com.bytedance.android.openbroadcast.plugin.-$$Lambda$WrapperUtils$_CR9dYkMx5symLr_KiWZAI7rJ1k
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                Object convertInterface$lambda$9;
                convertInterface$lambda$9 = WrapperUtils.convertInterface$lambda$9(baseInterface, base, base2Wrapper, obj, method, objArr);
                return convertInterface$lambda$9;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public static final Object convertInterface$lambda$9(Class cls, Object obj, boolean z, Object obj2, Method method, Object[] objArr) {
        Class[] clsArr;
        int i;
        Object[] objArr2;
        Throwable th;
        Object[] objArr3 = objArr;
        l.e(cls, "$baseInterface");
        l.e(obj, "$base");
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (!(parameterTypes.length == (objArr3 != null ? objArr3.length : 0))) {
            throw new IllegalStateException((method + " paramTypes.size not match parameter count").toString());
        }
        l.c(parameterTypes, "destParamTypes");
        if (parameterTypes.length == 0) {
            clsArr = new Class[0];
        } else {
            ArrayList arrayList = new ArrayList(parameterTypes.length);
            for (Class<?> cls2 : parameterTypes) {
                WrapperUtils wrapperUtils = INSTANCE;
                l.c(cls2, "it");
                Class<?> convertClass = wrapperUtils.convertClass(cls2, !z);
                if (convertClass != null) {
                    cls2 = convertClass;
                }
                arrayList.add(cls2);
            }
            clsArr = (Class[]) arrayList.toArray(new Class[0]);
        }
        try {
            Method method2 = cls.getMethod(method.getName(), (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (objArr3 != null) {
                ArrayList arrayList2 = new ArrayList(objArr3.length);
                int length = objArr3.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    Object obj3 = objArr3[i2];
                    int i4 = i3 + 1;
                    Class cls3 = clsArr[i3];
                    Class<?> cls4 = parameterTypes[i3];
                    Class<?>[] clsArr2 = parameterTypes;
                    WrapperUtils wrapperUtils2 = INSTANCE;
                    l.c(cls4, "destClass");
                    arrayList2.add(wrapperUtils2.convertObject(obj3, cls4, cls3, !z));
                    i2++;
                    objArr3 = objArr;
                    i3 = i4;
                    parameterTypes = clsArr2;
                    clsArr = clsArr;
                }
                i = 0;
                objArr2 = arrayList2.toArray(new Object[0]);
            } else {
                i = 0;
                objArr2 = null;
            }
            if (objArr2 == null) {
                objArr2 = new Object[i];
            }
            try {
                Object invoke = method2.invoke(obj, Arrays.copyOf(objArr2, objArr2.length));
                WrapperUtils wrapperUtils3 = INSTANCE;
                Method method3 = z ? method2 : method;
                l.c(method3, "if (base2Wrapper) baseMethod else destMethod");
                String describe = wrapperUtils3.getDescribe(method3);
                EventReport.a.a(describe, (Throwable) null);
                a.c(TAG, "call method: " + describe);
                Class<?> returnType = method2.getReturnType();
                l.c(returnType, "baseMethod.returnType");
                Class<?> returnType2 = method.getReturnType();
                l.c(returnType2, "destMethod.returnType");
                return wrapperUtils3.convertObject(invoke, returnType, returnType2, z);
            } catch (Throwable th2) {
                try {
                    Throwable cause = th2.getCause();
                    th = cause == null ? th2 : cause;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        WrapperUtils wrapperUtils4 = INSTANCE;
                        if (!z) {
                            method2 = method;
                        }
                        l.c(method2, "if (base2Wrapper) baseMethod else destMethod");
                        String describe2 = wrapperUtils4.getDescribe(method2);
                        EventReport.a.a(describe2, th);
                        a.c(TAG, "call method: " + describe2);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = null;
                }
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
            EventReport eventReport = EventReport.a;
            WrapperUtils wrapperUtils5 = INSTANCE;
            l.c(method, "destMethod");
            eventReport.a(wrapperUtils5.getDescribe(method), th5);
            Class<?> returnType3 = method.getReturnType();
            l.c(returnType3, "destMethod.returnType");
            return wrapperUtils5.getDefaultValue(returnType3);
        }
    }

    private final void forEachField(Class<?> cls, Function1<? super Field, ab> function1) {
        while (cls != Object.class) {
            Field[] declaredFields = cls.getDeclaredFields();
            l.c(declaredFields, "clazz.declaredFields");
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    l.c(field, "field");
                    function1.invoke(field);
                }
            }
            cls = cls.getSuperclass();
            l.a(cls);
        }
    }

    private final void tryPut(Map<Class<?>, Class<?>> map, String str, Class<?> cls) {
        try {
            Class<?> cls2 = Class.forName(str);
            l.c(cls2, "forName(className)");
            map.put(cls2, cls);
        } catch (ClassNotFoundException e) {
            throwIfDebug(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void throwIfDebug(Throwable th) {
        th.printStackTrace();
    }

    private final Object getDefaultValue(Class<?> cls) {
        if (l.a(cls, Boolean.TYPE)) {
            return false;
        }
        if (l.a(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (l.a(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (l.a(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (l.a(cls, Integer.TYPE)) {
            return 0;
        }
        if (l.a(cls, Long.TYPE)) {
            return 0L;
        }
        if (l.a(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (l.a(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        return null;
    }

    private final String getDescribe(Method method) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(method.getDeclaringClass().getSimpleName());
            sb.append('.');
            sb.append(method.getName());
            sb.append('(');
            Class<?>[] parameterTypes = method.getParameterTypes();
            int length = parameterTypes.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(parameterTypes[i].getSimpleName());
            }
            sb.append(')');
            String sb2 = sb.toString();
            l.c(sb2, "{\n            val string…lder.toString()\n        }");
            return sb2;
        } catch (Throwable unused) {
            String method2 = method.toString();
            l.c(method2, "{\n            toString()\n        }");
            return method2;
        }
    }

    private final <S, T> Map<T, S> getReverse(Map<S, ? extends T> map) {
        HashMap hashMap = new HashMap(map.size());
        for (Map.Entry<S, ? extends T> entry : map.entrySet()) {
            HashMap hashMap2 = hashMap;
            hashMap2.put(entry.getValue(), entry.getKey());
        }
        return hashMap;
    }

    private final boolean isEnumMatch(Class<?> baseEnumType, Class<?> destEnumType) {
        Object[] enumConstants = baseEnumType.getEnumConstants();
        l.a(enumConstants, "null cannot be cast to non-null type kotlin.Array<kotlin.Enum<*>>");
        Enum[] enumArr = (Enum[]) enumConstants;
        Object[] enumConstants2 = destEnumType.getEnumConstants();
        l.a(enumConstants2, "null cannot be cast to non-null type kotlin.Array<kotlin.Enum<*>>");
        Enum[] enumArr2 = (Enum[]) enumConstants2;
        if (enumArr.length != enumArr2.length) {
            return false;
        }
        int length = enumArr2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            if (!l.a(enumArr[i2].name(), enumArr2[i].name())) {
                return false;
            }
            i++;
            i2 = i3;
        }
        return true;
    }

    public final <T> T getField(Object obj, String fieldName) {
        l.e(obj, "obj");
        l.e(fieldName, "fieldName");
        try {
            return (T) Reflector.on(obj.getClass()).field(fieldName).get(obj);
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
