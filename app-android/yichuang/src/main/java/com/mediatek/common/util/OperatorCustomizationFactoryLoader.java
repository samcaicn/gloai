package com.mediatek.common.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public class OperatorCustomizationFactoryLoader {
    private static final String CUSTOM_APK_PATH = "/custom/app/";
    private static final String CUSTOM_JAR_PATH = "/custom/operator/libs/";
    private static final boolean LOG_ENABLE;
    private static final String PRODUCT_APK_PATH = "/product/app/";
    private static final String PRODUCT_JAR_PATH = "/product/operator/libs/";
    private static final String PROPERTY_OPERATOR_OPTR = "persist.vendor.operator.optr";
    private static final String PROPERTY_OPERATOR_SEG = "persist.vendor.operator.seg";
    private static final String PROPERTY_OPERATOR_SPEC = "persist.vendor.operator.spec";
    private static final String SYSTEM_APK_PATH = "/system/app/";
    private static final String SYSTEM_EXT_APK_PATH = "/system_ext/app/";
    private static final String SYSTEM_EXT_JAR_PATH = "/system_ext/operator/libs/";
    private static final String SYSTEM_JAR_PATH = "/system/operator/libs/";
    private static final String TAG = "OperatorCustomizationFactoryLoader";
    private static final Map<OperatorFactoryInfo, Object> sFactoryMap;
    private static final String USP_PACKAGE = getSysProperty("ro.vendor.mtk_carrierexpress_pack", "no");
    private static final String RSC_SYSTEM_APK_PATH = getSysProperty("ro.sys.current_rsc_path", "");
    private static final String RSC_SYSTEM_EXT_APK_PATH = getSysProperty("ro.sys_ext.current_rsc_path", "");
    private static final String RSC_PRODUCT_APK_PATH = getSysProperty("ro.product.current_rsc_path", "");

    static {
        LOG_ENABLE = ("eng".equals(getSysProperty("ro.build.type", "eng")) || Log.isLoggable(TAG, 3)) ? true : LOG_ENABLE;
        sFactoryMap = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class OperatorInfo {
        private String mOperator;
        private String mSegment;
        private String mSpecification;

        public OperatorInfo(String optr, String spec, String seg) {
            this.mOperator = optr;
            this.mSpecification = spec;
            this.mSegment = seg;
        }

        public String toString() {
            return this.mOperator + "_" + this.mSpecification + "_" + this.mSegment;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class OperatorFactoryInfo {
        String mFactoryName;
        String mLibName;
        String mOperator;
        String mPackageName;
        String mSegment;
        String mSpecification;

        public OperatorFactoryInfo(String libName, String factoryName, String packageName, String operator) {
            this(libName, factoryName, packageName, operator, null, null);
        }

        public OperatorFactoryInfo(String libName, String factoryName, String packageName, String operator, String segment) {
            this(libName, factoryName, packageName, operator, segment, null);
        }

        public OperatorFactoryInfo(String libName, String factoryName, String packageName, String operator, String segment, String specification) {
            this.mLibName = libName;
            this.mFactoryName = factoryName;
            this.mPackageName = packageName;
            this.mOperator = operator;
            this.mSegment = segment;
            this.mSpecification = specification;
        }

        public String toString() {
            return "OperatorFactoryInfo(" + this.mOperator + "_" + this.mSpecification + "_" + this.mSegment + ":" + this.mLibName + ":" + this.mFactoryName + ":" + this.mPackageName + ")";
        }
    }

    private static OperatorInfo getActiveOperatorInfo() {
        OperatorInfo info = new OperatorInfo(getSysProperty(PROPERTY_OPERATOR_OPTR, ""), getSysProperty(PROPERTY_OPERATOR_SPEC, ""), getSysProperty(PROPERTY_OPERATOR_SEG, ""));
        return info;
    }

    private static OperatorInfo getActiveOperatorInfo(int slot) {
        String[] items;
        OperatorInfo info = null;
        if (slot != -1 && !"no".equals(USP_PACKAGE)) {
            String optrProperty = getSysProperty("persist.vendor.mtk_usp_optr_slot_" + slot, "");
            logD("usp optr property is " + optrProperty);
            if (!TextUtils.isEmpty(optrProperty) && (items = optrProperty.split("_")) != null) {
                if (items.length == 1) {
                    info = new OperatorInfo(items[0], "", "");
                } else if (items.length == 3) {
                    info = new OperatorInfo(items[0], items[1], items[2]);
                } else {
                    logE("usp optr property no content or wrong");
                }
            }
        } else {
            info = getActiveOperatorInfo();
        }
        logD("Slot " + slot + "'s OperatorInfo is" + info);
        return info;
    }

    public static Object loadFactory(ClassLoader clazzLoader, List<OperatorFactoryInfo> list) {
        return loadFactory(clazzLoader, list, -1);
    }

    public static Object loadFactory(ClassLoader clazzLoader, List<OperatorFactoryInfo> list, int slot) {
        return loadFactory(clazzLoader, null, list, slot);
    }

    public static Object loadFactory(Context context, List<OperatorFactoryInfo> list) {
        return loadFactory(context, list, -1);
    }

    public static synchronized Object loadFactory(Context context, List<OperatorFactoryInfo> list, int slot) {
        Object loadFactory;
        synchronized (OperatorCustomizationFactoryLoader.class) {
            loadFactory = loadFactory(null, context, list, slot);
        }
        return loadFactory;
    }

    private static synchronized Object loadFactory(ClassLoader clazzLoader, Context context, List<OperatorFactoryInfo> list, int slot) {
        synchronized (OperatorCustomizationFactoryLoader.class) {
            if (list == null) {
                logE("loadFactory failed, because param list is null");
                return null;
            }
            OperatorFactoryInfo factoryInfo = findOpertorFactoryInfo(list, slot);
            if (factoryInfo == null) {
                StringBuilder sb = new StringBuilder();
                for (int index = 0; index < list.size(); index++) {
                    sb.append(index + ": ").append(list.get(index)).append("\n");
                }
                logD("can not find operatorFactoryInfo by slot id " + slot + " from \n" + sb.toString());
                return null;
            }
            Object factory = sFactoryMap.get(factoryInfo);
            if (factory != null) {
                logD("return " + factory + " from cache by " + factoryInfo);
                return factory;
            }
            String path = searchTargetPath(factoryInfo.mLibName);
            if (TextUtils.isEmpty(path)) {
                return null;
            }
            Object factory2 = loadFactoryInternal(clazzLoader, context, path, factoryInfo.mFactoryName, factoryInfo.mPackageName);
            if (factory2 != null) {
                sFactoryMap.put(factoryInfo, factory2);
            }
            return factory2;
        }
    }

    private static Object loadFactoryInternal(ClassLoader clazzLoader, Context context, String target, String factoryClassName, String packageName) {
        ClassLoader classLoader;
        logD("load factory " + factoryClassName + " from " + target + " whose packageName is " + packageName + ", context is " + context);
        try {
            if (clazzLoader != null) {
                classLoader = new PathClassLoader(target, clazzLoader);
            } else if (context != null) {
                classLoader = new PathClassLoader(target, context.getClassLoader());
            } else {
                classLoader = new PathClassLoader(target, ClassLoader.getSystemClassLoader().getParent());
            }
            Class<?> clazz = classLoader.loadClass(factoryClassName);
            logD("Load class : " + factoryClassName + " successfully with classLoader:" + classLoader);
            if (!TextUtils.isEmpty(packageName) && context != null) {
                try {
                    try {
                        Constructor<?> constructor = clazz.getConstructor(Context.class);
                        Context opContext = context.createPackageContext(packageName, 3);
                        return constructor.newInstance(opContext);
                    } catch (InvocationTargetException e) {
                        Log.e(TAG, "Exception occurs when execute constructor with Context", e);
                    }
                } catch (NoSuchMethodException e2) {
                    logD("Exception occurs when using constructor with Context");
                }
            }
            return clazz.newInstance();
        } catch (Exception ex) {
            Log.e(TAG, "Exception when initial instance", ex);
            return null;
        }
    }

    private static String getSysProperty(String prop, String def) {
        try {
            Class<?> systemPropertiesClass = Class.forName("android.os.SystemProperties");
            Method getPropMethod = systemPropertiesClass.getMethod("get", String.class, String.class);
            String propValue = (String) getPropMethod.invoke(null, prop, def);
            return propValue;
        } catch (ClassNotFoundException e) {
            logE("Get system properties failed! " + e);
            return "";
        } catch (IllegalAccessException e2) {
            logE("Get system properties failed! " + e2);
            return "";
        } catch (NoSuchMethodException e3) {
            logE("Get system properties failed! " + e3);
            return "";
        } catch (InvocationTargetException e4) {
            logE("Get system properties failed! " + e4);
            return "";
        }
    }

    private static String searchTargetPath(String target) {
        String[] searchFolders;
        if (TextUtils.isEmpty(target)) {
            logE("target is null");
            return null;
        }
        String search = target;
        if (target.endsWith(".apk")) {
            search = target.substring(0, target.length() - 4) + '/' + target;
            if (!TextUtils.isEmpty(RSC_SYSTEM_APK_PATH)) {
                searchFolders = new String[]{RSC_SYSTEM_APK_PATH + "/app/", RSC_PRODUCT_APK_PATH + "/app/", RSC_SYSTEM_EXT_APK_PATH + "/app/", SYSTEM_APK_PATH, SYSTEM_EXT_APK_PATH, PRODUCT_APK_PATH, CUSTOM_APK_PATH};
            } else {
                searchFolders = new String[]{SYSTEM_APK_PATH, SYSTEM_EXT_APK_PATH, PRODUCT_APK_PATH, CUSTOM_APK_PATH};
            }
        } else {
            searchFolders = new String[]{SYSTEM_JAR_PATH, SYSTEM_EXT_JAR_PATH, PRODUCT_JAR_PATH, CUSTOM_JAR_PATH};
        }
        for (String folder : searchFolders) {
            File file = new File(folder + search);
            if (file.exists()) {
                return folder + search;
            }
        }
        logD("can not find target " + target + " in " + Arrays.toString(searchFolders));
        return null;
    }

    private static OperatorFactoryInfo findOpertorFactoryInfo(List<OperatorFactoryInfo> list, int slot) {
        OperatorFactoryInfo ret = null;
        OperatorInfo optrInfo = getActiveOperatorInfo(slot);
        if (optrInfo == null || TextUtils.isEmpty(optrInfo.mOperator)) {
            logD("It's OM load or parse failed, because operator is null");
            return null;
        }
        List<OperatorFactoryInfo> unSignedOperatorIdFactoryInfos = new ArrayList<>();
        for (OperatorFactoryInfo factoryInfo : list) {
            if (optrInfo.mOperator.equals(factoryInfo.mOperator)) {
                if (factoryInfo.mSegment != null) {
                    if (factoryInfo.mSegment.equals(optrInfo.mSegment) && (factoryInfo.mSpecification == null || factoryInfo.mSpecification.equals(optrInfo.mSpecification))) {
                        ret = factoryInfo;
                        break;
                    }
                } else if (factoryInfo.mSpecification == null || factoryInfo.mSpecification.equals(optrInfo.mSpecification)) {
                    ret = factoryInfo;
                    break;
                }
            } else if (TextUtils.isEmpty(factoryInfo.mOperator)) {
                unSignedOperatorIdFactoryInfos.add(factoryInfo);
            }
        }
        if (ret == null) {
            for (OperatorFactoryInfo factoryInfo2 : unSignedOperatorIdFactoryInfos) {
                String target = searchTargetPath(factoryInfo2.mLibName);
                if (!TextUtils.isEmpty(target)) {
                    return factoryInfo2;
                }
            }
            return ret;
        }
        return ret;
    }

    private static void logD(String log) {
        if (LOG_ENABLE) {
            Log.d(TAG, log);
        }
    }

    private static void logE(String log) {
        if (LOG_ENABLE) {
            Log.e(TAG, log);
        }
    }
}
