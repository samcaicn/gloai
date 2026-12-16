package com.bytedance.android.sodecompress.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbiHelper {
    private static final String ARM64_V8A = "arm64-v8a";
    private static final String ARMEABI = "armeabi";
    private static final String ARMEABI_V7A = "armeabi-v7a";
    private static final String CPU_ARM_V8 = "arm64-v8a";
    private static final String KEY_AUTO_ERROR = "autoError";
    private static final String KEY_DEFAULT_ABI = "defaultABI";
    private static final String KEY_DEFAULT_ABI0 = "defaultABI0";
    private static final String KEY_MANUAL_ERROR = "manualError";
    private static final String KEY_MATCH_CPU_ABI = "matchCpuAbi";
    private static final String KEY_PRIMARY_CPU_ABI = "primaryCpuAbi";
    private static final String KEY_PROCESS_MODE = "processMode";
    private static final String KEY_SUPPORTED_ABI0 = "supportedABI0";
    private static final String MIPS = "mips";
    private static final String MIPS64 = "mips64";
    private static final String SERVICE_NAME = "mira_infer_host_abi";
    private static final String TAG = "AbiHelper";
    private static final String UNKNOWN = "unknown";
    private static final String VALUE_DEFAULT = "0";
    private static final String X86 = "x86";
    private static final String X86_64 = "x86_64";
    private static volatile String s64CpuSupport;
    private static Map<String, Integer> sCpuTypes = new HashMap();
    private static Map<String, Field> sFieldCache = new HashMap();
    private static volatile String sHostAbi;

    static {
        sCpuTypes.put(ARMEABI, 32);
        sCpuTypes.put(ARMEABI_V7A, 32);
        sCpuTypes.put("arm64-v8a", 64);
        sCpuTypes.put(X86, 32);
        sCpuTypes.put(X86_64, 64);
        sCpuTypes.put(MIPS, 32);
        sCpuTypes.put(MIPS64, 64);
        s64CpuSupport = null;
    }

    public static String getHostAbi(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (sHostAbi == null) {
            synchronized (AbiHelper.class) {
                if (sHostAbi == null) {
                    sHostAbi = inferHostAbi(context2);
                }
            }
        }
        return sHostAbi;
    }

    public static String getSupport64Cpu() {
        if (s64CpuSupport == null) {
            synchronized (AbiHelper.class) {
                if (s64CpuSupport == null) {
                    s64CpuSupport = String.valueOf(getCpuAbi().contains("arm64-v8a"));
                }
            }
        }
        return s64CpuSupport;
    }

    private static String getCpuAbi() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
                for (int i = 0; i < Build.SUPPORTED_ABIS.length; i++) {
                    sb.append(Build.SUPPORTED_ABIS[i]);
                    if (i != Build.SUPPORTED_ABIS.length - 1) {
                        sb.append(", ");
                    }
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            TextUtils.isEmpty(sb.toString());
            return sb.toString();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    private static String inferHostAbi(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject initCategory = initCategory();
        String inferHostAbiAuto = inferHostAbiAuto(context2, initCategory);
        return inferHostAbiAuto != null ? inferHostAbiAuto : inferHostAbiManual(context2, initCategory);
    }

    private static String inferHostAbiAuto(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!isAndroidLHigher()) {
            return null;
        }
        try {
            String str = (String) ZeusTransformUtils.preCheckCast(readField(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationInfo(), KEY_PRIMARY_CPU_ABI), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Log.w(TAG, "AbiHelper inferHostAbiAuto, primaryCpuAbi=" + str);
            addCategory(jSONObject, KEY_PRIMARY_CPU_ABI, str);
            if (str == null) {
                return null;
            }
            int i = 0;
            if (isAndroidMOrHigher()) {
                i = getCompatAbi();
            } else {
                Log.w(TAG, "AbiHelper inferHostAbiAuto, processMode default=0");
            }
            addCategory(jSONObject, KEY_PROCESS_MODE, "" + i);
            if (i != 0) {
                if (((Integer) ZeusTransformUtils.preCheckCast(sCpuTypes.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != i) {
                    return null;
                }
                Log.w(TAG, "AbiHelper inferHostAbiAuto2, sHostAbi=" + str);
                return str;
            }
            Log.w(TAG, "AbiHelper inferHostAbiAuto1, sHostAbi=" + str);
            return str;
        } catch (Throwable th) {
            Log.e(TAG, "AbiHelper inferHostAbiAuto failed!", th);
            addCategory(jSONObject, KEY_AUTO_ERROR, "1");
            return null;
        }
    }

    private static int getCompatAbi() {
        int i = 0;
        try {
            i = Process.is64Bit() ? 64 : 32;
            Log.w(TAG, "AbiHelper inferHostAbiAuto, processMode=" + i);
        } catch (Exception unused) {
            Log.w(TAG, "AbiHelper inferHostAbiAuto, processMode exception default=" + i);
        } catch (NoSuchMethodError unused2) {
        }
        return i;
    }

    private static String inferHostAbiManual(Context context, JSONObject jSONObject) {
        String str;
        HashSet hashSet;
        String[] strArr;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            try {
                str = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getPackageInfo(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName(), 0).applicationInfo.sourceDir;
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(TAG, "AbiHelper inferHostAbiManual, get host sourceDir PackageInfo failed!", e);
                str = null;
            }
            ZipFile zipFile = new ZipFile(new File(str));
            hashSet = new HashSet(getAllSoZipEntries(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                Log.w(TAG, "AbiHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            strArr = isAndroidLHigher() ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        } catch (Throwable th) {
            Log.e(TAG, "AbiHelper inferHostAbiManual failed!", th);
            addCategory(jSONObject, KEY_MANUAL_ERROR, "1");
        }
        if (hashSet.isEmpty()) {
            Log.w(TAG, "AbiHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
            addCategory(jSONObject, KEY_SUPPORTED_ABI0, strArr[0]);
            return strArr[0];
        }
        for (String str2 : strArr) {
            if (hashSet.contains(str2)) {
                Log.w(TAG, "AbiHelper inferHostAbiManual, match cpuAbi=" + str2);
                addCategory(jSONObject, KEY_MATCH_CPU_ABI, str2);
                return str2;
            }
        }
        if (isAndroidLHigher()) {
            addCategory(jSONObject, KEY_DEFAULT_ABI0, Build.SUPPORTED_ABIS[0]);
            return Build.SUPPORTED_ABIS[0];
        }
        addCategory(jSONObject, KEY_DEFAULT_ABI, Build.CPU_ABI);
        return Build.CPU_ABI;
    }

    private static Map<String, List<ZipEntry>> getAllSoZipEntries(ZipFile zipFile) {
        String[] split;
        HashMap hashMap = new HashMap();
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        Pattern compile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
        while (entries.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) ZeusTransformUtils.preCheckCast(entries.nextElement(), ZipEntry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!zipEntry.isDirectory() && compile.matcher(zipEntry.getName()).matches() && (split = zipEntry.getName().split(File.separator)) != null && split.length >= 2) {
                String str = split[split.length - 2];
                if (sCpuTypes.containsKey(str)) {
                    if (hashMap.get(str) == null) {
                        hashMap.put(str, new LinkedList());
                    }
                    ((List) ZeusTransformUtils.preCheckCast(hashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(zipEntry);
                }
            }
        }
        Log.i(TAG, "AbiHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + hashMap.toString());
        return hashMap;
    }

    private static void addCategory(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static JSONObject initCategory() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(KEY_PRIMARY_CPU_ABI, "0");
            jSONObject.put(KEY_PROCESS_MODE, "0");
            jSONObject.put(KEY_SUPPORTED_ABI0, "0");
            jSONObject.put(KEY_MATCH_CPU_ABI, "0");
            jSONObject.put(KEY_DEFAULT_ABI0, "0");
            jSONObject.put(KEY_DEFAULT_ABI, "0");
            jSONObject.put(KEY_AUTO_ERROR, "0");
            jSONObject.put(KEY_MANUAL_ERROR, "0");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static boolean isAndroidMOrHigher() {
        return Build.VERSION.SDK_INT >= 23;
    }

    private static boolean isAndroidLHigher() {
        return Build.VERSION.SDK_INT >= 21;
    }

    private static Object readField(Object obj, String str) throws IllegalAccessException {
        Object checkNotNull = checkNotNull(obj, "target object must not be null");
        Field field = getField(checkNotNull.getClass(), str);
        if (field != null) {
            return readField(field, checkNotNull);
        }
        return null;
    }

    private static Object readField(Field field, Object obj) throws IllegalAccessException {
        checkArgument(field != null, "The field must not be null");
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    private static String getKey(Class<?> cls, String str) {
        return cls.toString() + "#" + str;
    }

    private static Field getField(Class<?> cls, String str) {
        Field field;
        Class cls2 = (Class) ZeusTransformUtils.preCheckCast(checkNotNull(cls, "The class must not be null"), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        checkTrue(!TextUtils.isEmpty(str), "The field name must not be blank");
        String key = getKey(cls2, str);
        synchronized (sFieldCache) {
            field = (Field) ZeusTransformUtils.preCheckCast(sFieldCache.get(key), Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls2 != null) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                synchronized (sFieldCache) {
                    continue;
                    sFieldCache.put(key, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls2 = cls2.getSuperclass();
            }
        }
        return null;
    }

    private static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(str);
    }

    private static void checkArgument(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    private static void checkTrue(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
