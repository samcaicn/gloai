package com.android.ttcjpaysdk.base.service.api;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayPerformanceService;
import com.android.ttcjpaysdk.base.service.ICJPayService;
import com.android.ttcjpaysdk.base.service.annotation.CJPayModuleEntryReport;
import com.android.ttcjpaysdk.base.service.annotation.constants.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayServiceAPI {
    public static void init(Object obj) {
        try {
            Class forName = ZeusTransformUtils.forName("com.android.ttcjpaysdk.base.service.CJPayService$$Index", "com.byted.broadcast.lite");
            forName.getDeclaredMethod("initService", Map.class).invoke(forName, obj);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static Object getCJPayService(Map map, Class cls) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Object obj = map2.get(cls);
        if (obj != null) {
            return obj;
        }
        try {
            Class forName = ZeusTransformUtils.forName("com.android.ttcjpaysdk.base.service." + cls.getSimpleName() + Constants.CJPAY_SERVICE_SUFFIX, "com.byted.broadcast.lite");
            forName.getDeclaredMethod("initService", Map.class).invoke(forName, map2);
            Object obj2 = map2.get(cls);
            if (((ICJPayPerformanceService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayPerformanceService.class), ICJPayPerformanceService.class, "com.byted.broadcast.lite")) == null || ZeusTransformUtils.instanceOf(obj2, ICJPayPerformanceService.class)) {
                return obj2;
            }
            ICJPayService iCJPayService = (ICJPayService) ZeusTransformUtils.preCheckCast(Proxy.newProxyInstance(obj2.getClass().getClassLoader(), obj2.getClass().getInterfaces(), new ProxyService(obj2)), ICJPayService.class, "com.byted.broadcast.lite");
            map2.put(cls, iCJPayService);
            return iCJPayService;
        } catch (Exception unused) {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class ProxyService implements ICJPayService, InvocationHandler {
        protected Object service;

        @Override // com.android.ttcjpaysdk.base.service.ICJPayService
        public String getPackageName() {
            return null;
        }

        public ProxyService(Object obj) {
            this.service = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            ICJPayPerformanceService iCJPayPerformanceService = (ICJPayPerformanceService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayPerformanceService.class), ICJPayPerformanceService.class, "com.byted.broadcast.lite");
            if (iCJPayPerformanceService != null && (obj2 = this.service) != null && ZeusTransformUtils.instanceOf(obj2, ICJPayService.class)) {
                String packageName = ((ICJPayService) ZeusTransformUtils.preCheckCast(this.service, ICJPayService.class, "com.byted.broadcast.lite")).getPackageName();
                if (!TextUtils.isEmpty(packageName) && isNeedReportMethod(this.service, method)) {
                    iCJPayPerformanceService.initModule(packageName);
                }
            }
            return method.invoke(this.service, objArr);
        }

        private boolean isNeedReportMethod(Object obj, Method method) {
            if (obj != null && method != null) {
                try {
                    Method declaredMethod = obj.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes());
                    declaredMethod.setAccessible(true);
                    if (((CJPayModuleEntryReport) ZeusTransformUtils.preCheckCast(declaredMethod.getAnnotation(CJPayModuleEntryReport.class), CJPayModuleEntryReport.class, "com.byted.broadcast.lite")) != null) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }
}
