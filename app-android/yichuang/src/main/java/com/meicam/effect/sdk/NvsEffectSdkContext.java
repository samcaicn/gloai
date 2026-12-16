package com.meicam.effect.sdk;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsFontInfo;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsUtils;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsEffectSdkContext {
    public static final int DEBUG_LEVEL_DEBUG = 3;
    public static final int DEBUG_LEVEL_ERROR = 1;
    public static final int DEBUG_LEVEL_NONE = 0;
    public static final int DEBUG_LEVEL_WARNING = 2;
    public static final int DEVICE_CPU_POWER_LEVEL_HIGH = 2;
    public static final int DEVICE_CPU_POWER_LEVEL_LOW = 0;
    public static final int DEVICE_CPU_POWER_LEVEL_MEDIUM = 1;
    public static final int DEVICE_CPU_POWER_LEVEL_UNKNOWN = -1;
    public static final int HUMAN_DETECTION_DATA_TYPE_ADVANCED_BEAUTY = 8;
    public static final int HUMAN_DETECTION_DATA_TYPE_CUSTOM_AVATAR = 5;
    public static final int HUMAN_DETECTION_DATA_TYPE_FACE_COMMON = 7;
    public static final int HUMAN_DETECTION_DATA_TYPE_FAKE_FACE = 0;
    public static final int HUMAN_DETECTION_DATA_TYPE_MAKEUP = 1;
    public static final int HUMAN_DETECTION_DATA_TYPE_MAKEUP2 = 6;
    public static final int HUMAN_DETECTION_DATA_TYPE_PE106 = 3;
    public static final int HUMAN_DETECTION_DATA_TYPE_PE240 = 4;
    public static final int HUMAN_DETECTION_DATA_TYPE_SKIN_COLOR = 2;
    public static final int HUMAN_DETECTION_FEATURE_AVATAR_EXPRESSION = 4;
    public static final int HUMAN_DETECTION_FEATURE_EXTRA = 128;
    public static final int HUMAN_DETECTION_FEATURE_EYEBALL_LANDMARK = 4096;
    public static final int HUMAN_DETECTION_FEATURE_FACE_ACTION = 2;
    public static final int HUMAN_DETECTION_FEATURE_FACE_ATTR = 131072;
    public static final int HUMAN_DETECTION_FEATURE_FACE_ATTR_SHAPE = 262144;
    public static final int HUMAN_DETECTION_FEATURE_FACE_LANDMARK = 1;
    public static final int HUMAN_DETECTION_FEATURE_HAND_ACTION = 1024;
    public static final int HUMAN_DETECTION_FEATURE_HAND_BONE = 2048;
    public static final int HUMAN_DETECTION_FEATURE_HAND_LANDMARK = 512;
    public static final int HUMAN_DETECTION_FEATURE_IMAGE_MODE = 16;
    public static final int HUMAN_DETECTION_FEATURE_MULTI_DETECT = 8192;
    public static final int HUMAN_DETECTION_FEATURE_MULTI_THREAD = 32;
    public static final int HUMAN_DETECTION_FEATURE_SEGMENTATION_BACKGROUND = 256;
    public static final int HUMAN_DETECTION_FEATURE_SEGMENTATION_HALF_BODY = 65536;
    public static final int HUMAN_DETECTION_FEATURE_SEGMENTATION_SKY = 16384;
    public static final int HUMAN_DETECTION_FEATURE_SEMI_IMAGE_MODE = 32768;
    public static final int HUMAN_DETECTION_FEATURE_SINGLE_THREAD = 64;
    public static final int HUMAN_DETECTION_FEATURE_VIDEO_MODE = 8;
    public static final String HUMAN_DETECTION_OPTIONS_FACE_DETECT_THREAD_NUM = "Face Detect Thread Num";
    public static final String HUMAN_DETECTION_OPTIONS_FACE_LANDMARK_THREAD_NUM = "Face Landmark Thread Num";
    public static final String HUMAN_DETECTION_OPTIONS_FACE_TRACK_THREAD_NUM = "Face Track Thread Num";
    public static final String HUMAN_DETECTION_OPTIONS_SKY_SEGMENTATION_THREAD_NUM = "Sky Segmentation Thread Num";
    private static final String TAG = "Meicam";
    private static AssetManager m_assetManager = null;
    private static Thread m_checkExpirationThread = null;
    private static ClassLoader m_classLoader = null;
    private static Context m_context = null;
    private static boolean m_customNativeLibraryDirPath = false;
    private static int m_debugLevel = 3;
    private static DebugLogCallback m_debugLogCallback;
    private static boolean m_faceDetectionLibLoaded;
    private static boolean m_initializedOnce;
    private static NvsEffectSdkContext m_instance;
    public static String m_logFilePath;
    private static String m_nativeLibraryDirPath;
    private static boolean m_saveDebugMessagesToFile;
    private NvsAssetPackageManager m_assetPackageManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface DebugLogCallback {
        void onDebugLogArrived(int i2, String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class SdkVersion {
        public int majorVersion;
        public int minorVersion;
        public int revisionNumber;
    }

    private NvsEffectSdkContext(Context context) {
        this.m_assetPackageManager = null;
        NvsAssetPackageManager nvsAssetPackageManager = new NvsAssetPackageManager(true);
        this.m_assetPackageManager = nvsAssetPackageManager;
        nvsAssetPackageManager.setInternalObject(nativeGetAssetPackageManager());
    }

    private boolean checkCameraPermission() {
        int i2 = Build.VERSION.SDK_INT;
        return true;
    }

    private boolean checkInternetPermission() {
        if (Build.VERSION.SDK_INT < 23 || m_context.checkSelfPermission(Manifest.permission.INTERNET) == 0) {
            return true;
        }
        Log.e(TAG, "INTERNET permission has not been granted!");
        return false;
    }

    public static void close() {
        NvsUtils.checkFunctionInMainThread();
        NvsEffectSdkContext nvsEffectSdkContext = m_instance;
        if (nvsEffectSdkContext == null) {
            return;
        }
        NvsAssetPackageManager assetPackageManager = nvsEffectSdkContext.getAssetPackageManager();
        if (assetPackageManager != null) {
            assetPackageManager.setCallbackInterface(null);
            assetPackageManager.setInternalObject(0L);
        }
        m_instance = null;
        m_context = null;
        nativeSetAssetManager(null);
        m_assetManager = null;
        m_classLoader = null;
        nativeClose();
    }

    public static void closeHumanDetection() {
        NvsUtils.checkFunctionInMainThread();
        nativeCloseHumanDetection();
    }

    private static void createNewNativeDirAboveEqualApiLevel14(Context context, String str) {
        Object pathList = getPathList((PathClassLoader) context.getClassLoader());
        Field declaredField = pathList.getClass().getDeclaredField("nativeLibraryDirectories");
        declaredField.setAccessible(true);
        File[] fileArr = (File[]) declaredField.get(pathList);
        Object newInstance = Array.newInstance((Class<?>) File.class, fileArr.length + 1);
        Array.set(newInstance, 0, new File(str));
        for (int i2 = 1; i2 < fileArr.length + 1; i2++) {
            Array.set(newInstance, i2, fileArr[i2 - 1]);
        }
        declaredField.set(pathList, newInstance);
    }

    private static void createNewNativeDirAboveEqualApiLevel21(Context context, String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        Object pathList = getPathList((PathClassLoader) context.getClassLoader());
        Field declaredField = pathList.getClass().getDeclaredField("systemNativeLibraryDirectories");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(pathList);
        list.add(new File(str));
        declaredField.set(pathList, list);
        Field declaredField2 = pathList.getClass().getDeclaredField("nativeLibraryDirectories");
        declaredField2.setAccessible(true);
        ArrayList arrayList = (ArrayList) declaredField2.get(pathList);
        arrayList.add(new File(str));
        declaredField2.set(pathList, arrayList);
        Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
        Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
        Field declaredField3 = pathList.getClass().getDeclaredField("nativeLibraryPathElements");
        declaredField3.setAccessible(true);
        Object[] objArr = (Object[]) declaredField3.get(pathList);
        Object newInstance = Array.newInstance(cls, objArr.length + 1);
        if (constructor != null) {
            try {
                Array.set(newInstance, 0, constructor.newInstance(new File(str), Boolean.TRUE, null, null));
                for (int i2 = 1; i2 < objArr.length + 1; i2++) {
                    Array.set(newInstance, i2, objArr[i2 - 1]);
                }
                declaredField3.set(pathList, newInstance);
            } catch (IllegalArgumentException unused) {
                Method declaredMethod = pathList.getClass().getDeclaredMethod("makePathElements", List.class);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, arrayList);
                Field declaredField4 = pathList.getClass().getDeclaredField("nativeLibraryPathElements");
                declaredField4.setAccessible(true);
                declaredField4.set(pathList, invoke);
            } catch (InstantiationException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }

    private static void createNewNativeDirBelowApiLevel14(Context context, String str) {
        PathClassLoader pathClassLoader = (PathClassLoader) context.getClassLoader();
        Field declaredField = pathClassLoader.getClass().getDeclaredField("mLibPaths");
        declaredField.setAccessible(true);
        String[] strArr = (String[]) declaredField.get(pathClassLoader);
        Object newInstance = Array.newInstance((Class<?>) String.class, strArr.length + 1);
        Array.set(newInstance, 0, str);
        for (int i2 = 1; i2 < strArr.length + 1; i2++) {
            Array.set(newInstance, i2, strArr[i2 - 1]);
        }
        declaredField.set(pathClassLoader, newInstance);
    }

    public static boolean functionalityAuthorised(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeFunctionalityAuthorised(str);
    }

    public static ClassLoader getClassLoader() {
        NvsUtils.checkFunctionInMainThread();
        return m_classLoader;
    }

    public static Context getContext() {
        NvsUtils.checkFunctionInMainThread();
        return m_context;
    }

    private static Object getField(Object obj, Class cls, String str) {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static NvsEffectSdkContext getInstance() {
        NvsUtils.checkFunctionInMainThread();
        return m_instance;
    }

    private static Object getPathList(Object obj) {
        return getField(obj, Class.forName("dalvik.system.BaseDexClassLoader"), "pathList");
    }

    public static int hasARModule() {
        NvsUtils.checkFunctionInMainThread();
        return nativeHasARModule();
    }

    private static boolean hasDexClassLoader() {
        try {
            Class.forName("dalvik.system.BaseDexClassLoader");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static NvsEffectSdkContext init(Activity activity, String str) {
        NvsUtils.checkFunctionInMainThread();
        return init(activity, str, 0);
    }

    public static NvsEffectSdkContext init(Activity activity, String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return init((Context) activity, str, i2);
    }

    public static NvsEffectSdkContext init(Context context, String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        NvsEffectSdkContext nvsEffectSdkContext = m_instance;
        if (nvsEffectSdkContext != null) {
            return nvsEffectSdkContext;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (m_nativeLibraryDirPath == null) {
            m_nativeLibraryDirPath = applicationInfo.nativeLibraryDir + "/";
        }
        String str2 = ("HOME=" + context.getFilesDir().getAbsolutePath()) + "\tTMPDIR=" + context.getFilesDir().getAbsolutePath();
        try {
            m_assetManager = context.getAssets();
            Context applicationContext = context.getApplicationContext();
            m_context = applicationContext;
            m_classLoader = applicationContext.getClassLoader();
            boolean z = false;
            if (!m_initializedOnce) {
                if (m_customNativeLibraryDirPath) {
                    initNativeLibraryDirPath(context, m_nativeLibraryDirPath);
                }
                tryLoadFaceDetectionLibrary();
                try {
                    Class.forName("com.meicam.sdk.NvsStreamingContext");
                } catch (Exception unused) {
                    z = true;
                }
                loadNativeLibrary(z ? "NvEffectSdkCore" : "NvStreamingSdkCore");
            }
            if (!nativeInitJNI(m_context)) {
                throw new Exception("nativeInitJNI() failed!");
            }
            nativeSetAssetManager(m_assetManager);
            nativeSetDebugLevel(m_debugLevel);
            nativeSetSaveDebugMessagesToFile(m_saveDebugMessagesToFile);
            String str3 = m_logFilePath;
            if (str3 != null) {
                nativeSetLogFilePath(str3);
            }
            DebugLogCallback debugLogCallback = m_debugLogCallback;
            if (debugLogCallback != null) {
                nativeSetDebugLogCallback(debugLogCallback);
            }
            if (!m_initializedOnce) {
                nativeVerifySdkLicenseFile(str);
            }
            if (!nativeInit(str2, i2)) {
                return null;
            }
            NvsEffectSdkContext nvsEffectSdkContext2 = new NvsEffectSdkContext(context);
            m_instance = nvsEffectSdkContext2;
            m_initializedOnce = true;
            return nvsEffectSdkContext2;
        } catch (Exception e2) {
            Log.e(TAG, "" + e2.getF12118b());
            e2.printStackTrace();
            m_context = null;
            m_classLoader = null;
            m_assetManager = null;
            return null;
        }
    }

    public static boolean initHumanDetection(Context context, String str, String str2, int i2) {
        NvsUtils.checkFunctionInMainThread();
        tryLoadFaceDetectionLibrary();
        if (m_faceDetectionLibLoaded) {
            return nativeInitHumanDetection(context, str, str2, i2, new Hashtable());
        }
        return false;
    }

    public static boolean initHumanDetection(Context context, String str, String str2, int i2, Hashtable<String, Object> hashtable) {
        NvsUtils.checkFunctionInMainThread();
        tryLoadFaceDetectionLibrary();
        if (m_faceDetectionLibLoaded) {
            return nativeInitHumanDetection(context, str, str2, i2, hashtable);
        }
        return false;
    }

    public static boolean initHumanDetectionExt(Context context, String str, String str2, int i2) {
        return nativeInitHumanDetectionExt(context, str, str2, i2, new Hashtable());
    }

    public static boolean initHumanDetectionExt(Context context, String str, String str2, int i2, Hashtable<String, Object> hashtable) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInitHumanDetectionExt(context, str, str2, i2, hashtable);
    }

    private static void initNativeLibraryDirPath(Context context, String str) {
        try {
            if (hasDexClassLoader()) {
                try {
                    createNewNativeDirAboveEqualApiLevel14(context, str);
                } catch (Exception unused) {
                    createNewNativeDirAboveEqualApiLevel21(context, str);
                }
            } else {
                createNewNativeDirBelowApiLevel14(context, str);
            }
        } catch (Exception unused2) {
        }
    }

    private static void loadNativeLibrary(String str) {
        System.loadLibrary(str);
    }

    private static native void nativeClose();

    private static native void nativeCloseHumanDetection();

    private native NvsVideoEffectAnimatedSticker nativeCreateAnimatedSticker(long j2, long j3, boolean z, String str, NvsRational nvsRational);

    private native NvsVideoEffectCaption nativeCreateCaption(String str, long j2, long j3, String str2, boolean z, NvsRational nvsRational);

    private native NvsVideoEffectCompoundCaption nativeCreateCompoundCaption(long j2, long j3, boolean z, String str, NvsRational nvsRational);

    private native NvsVideoEffectAnimatedSticker nativeCreateCustomAnimatedSticker(long j2, long j3, boolean z, String str, String str2, NvsRational nvsRational);

    private native NvsEffectRenderCore nativeCreateEffectRenderCore();

    private native NvsVideoEffectCaption nativeCreateModularCaption(String str, long j2, long j3, boolean z, NvsRational nvsRational);

    private native NvsVideoEffect nativeCreateVideoEffect(String str, NvsRational nvsRational, boolean z);

    private native NvsVideoEffectTransition nativeCreateVideoTransition(String str, NvsRational nvsRational);

    private static native boolean nativeFunctionalityAuthorised(String str);

    private native List<String> nativeGetAllBuiltinVideoFxNames();

    private native long nativeGetAssetPackageManager();

    private native int nativeGetDeviceCpuLevel();

    private native List<NvsFontInfo> nativeGetFontInfoByFilePath(String str);

    private native SdkVersion nativeGetSdkVersion();

    private static native int nativeHasARModule();

    private static native boolean nativeInit(String str, int i2);

    private static native boolean nativeInitHumanDetection(Context context, String str, String str2, int i2, Hashtable hashtable);

    private static native boolean nativeInitHumanDetectionExt(Context context, String str, String str2, int i2, Hashtable hashtable);

    private static native boolean nativeInitJNI(Context context);

    private native boolean nativeIsEffectSdkAuthorised();

    private native String nativeRegisterFontByFilePath(String str);

    private static native void nativeSetAssetManager(AssetManager assetManager);

    private static native void nativeSetDebugLevel(int i2);

    private static native void nativeSetDebugLogCallback(DebugLogCallback debugLogCallback);

    private static native void nativeSetLogFilePath(String str);

    private static native void nativeSetSaveDebugMessagesToFile(boolean z);

    private static native boolean nativeSetupHumanDetectionData(int i2, String str);

    private native void nativeUnRegisterFontByFilePath(String str);

    private static native boolean nativeVerifySdkLicenseFile(String str);

    public static void setDebugLevel(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 == m_debugLevel) {
            return;
        }
        m_debugLevel = i2;
        if (m_instance != null) {
            nativeSetDebugLevel(i2);
        }
    }

    public static void setDebugLogCallback(DebugLogCallback debugLogCallback) {
        NvsUtils.checkFunctionInMainThread();
        m_debugLogCallback = debugLogCallback;
        if (m_instance != null) {
            nativeSetDebugLogCallback(debugLogCallback);
        }
    }

    public static void setLogFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        if (str == null) {
            return;
        }
        if (str.endsWith("/")) {
            if (str.length() - 2 <= 0) {
                return;
            } else {
                str = str.substring(0, str.length() - 2);
            }
        }
        if (str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            m_logFilePath = str;
            if (m_instance != null) {
                nativeSetLogFilePath(str);
            }
        }
    }

    public static void setNativeLibraryDirPath(String str) {
        NvsUtils.checkFunctionInMainThread();
        m_nativeLibraryDirPath = str;
        if (str != null) {
            m_customNativeLibraryDirPath = true;
        }
    }

    public static void setSaveDebugMessagesToFile(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        if (z == m_saveDebugMessagesToFile) {
            return;
        }
        m_saveDebugMessagesToFile = z;
        if (m_instance != null) {
            nativeSetSaveDebugMessagesToFile(z);
        }
    }

    public static boolean setupHumanDetectionData(int i2, String str) {
        return nativeSetupHumanDetectionData(i2, str);
    }

    private static void tryLoadFaceDetectionLibrary() {
        boolean z;
        boolean z2;
        if (m_faceDetectionLibLoaded) {
            return;
        }
        boolean z3 = false;
        try {
            try {
                Class.forName("com.meicam.effect.sdk.NvsBEFFaceEffectDetector");
            } catch (Exception unused) {
                Class.forName("com.meicam.sdk.NvsBEFFaceEffectDetector");
            }
            z = true;
        } catch (Exception unused2) {
            z = false;
        }
        if (!z || tryLoadNativeLibrary("effect")) {
            try {
                try {
                    Class.forName("com.meicam.effect.sdk.NvsSTFaceEffectDetector");
                } catch (Exception unused3) {
                    z2 = false;
                }
            } catch (Exception unused4) {
                Class.forName("com.meicam.sdk.NvsSTFaceEffectDetector");
            }
            z2 = true;
            if (!z2 || tryLoadNativeLibrary("st_mobile")) {
                try {
                    try {
                        Class.forName("com.meicam.effect.sdk.NvsFUFaceEffectDetector");
                    } catch (Exception unused5) {
                        Class.forName("com.meicam.sdk.NvsFUFaceEffectDetector");
                    }
                    z3 = true;
                } catch (Exception unused6) {
                }
                if (!z3 || (tryLoadNativeLibrary("fuai") && tryLoadNativeLibrary("nama"))) {
                    m_faceDetectionLibLoaded = true;
                }
            }
        }
    }

    private static boolean tryLoadNativeLibrary(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public NvsVideoEffectCaption CreatePanoramicCaption(String str, long j2, long j3, String str2, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateCaption(str, j2, j3, str2, true, nvsRational);
    }

    public NvsVideoEffectAnimatedSticker createAnimatedSticker(long j2, long j3, boolean z, String str, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateAnimatedSticker(j2, j3, z, str, nvsRational);
    }

    public NvsVideoEffectCaption createCaption(String str, long j2, long j3, String str2, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateCaption(str, j2, j3, str2, false, nvsRational);
    }

    public NvsVideoEffectCompoundCaption createCompoundCaption(long j2, long j3, String str, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateCompoundCaption(j2, j3, false, str, nvsRational);
    }

    public NvsVideoEffectAnimatedSticker createCustomAnimatedSticker(long j2, long j3, boolean z, String str, String str2, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateCustomAnimatedSticker(j2, j3, z, str, str2, nvsRational);
    }

    public NvsEffectRenderCore createEffectRenderCore() {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateEffectRenderCore();
    }

    public NvsVideoEffectCaption createModularCaption(String str, long j2, long j3, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateModularCaption(str, j2, j3, false, nvsRational);
    }

    public NvsVideoEffectCompoundCaption createPanoramicCompoundCaption(long j2, long j3, String str, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateCompoundCaption(j2, j3, true, str, nvsRational);
    }

    public NvsVideoEffectCaption createPanoramicModularCaption(String str, long j2, long j3, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateModularCaption(str, j2, j3, true, nvsRational);
    }

    public NvsVideoEffect createVideoEffect(String str, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateVideoEffect(str, nvsRational, true);
    }

    public NvsVideoEffect createVideoEffect(String str, NvsRational nvsRational, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateVideoEffect(str, nvsRational, z);
    }

    public NvsVideoEffectTransition createVideoTransition(String str, NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCreateVideoTransition(str, nvsRational);
    }

    public List<String> getAllBuiltinVideoFxNames() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAllBuiltinVideoFxNames();
    }

    public NvsAssetPackageManager getAssetPackageManager() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_assetPackageManager;
    }

    public int getDeviceCpuLevel() {
        return nativeGetDeviceCpuLevel();
    }

    public List<NvsFontInfo> getFontInfoByFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontInfoByFilePath(str);
    }

    public SdkVersion getSdkVersion() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSdkVersion();
    }

    public boolean isSdkAuthorised() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsEffectSdkAuthorised();
    }

    public String registerFontByFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRegisterFontByFilePath(str);
    }

    public void unRegisterFontByFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeUnRegisterFontByFilePath(str);
    }
}
