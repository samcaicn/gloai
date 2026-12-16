package com.bytedance.android.sodecompress.utils;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.log.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DeviceInfo {
    private static final String ABI_ARM_V7A = "armeabi-v7a";
    private static final String ABI_ARM_V8A = "arm64-v8a";
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.bytedance.android.sodecompress.utils.DeviceInfo.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };
    public static final int DEVICEINFO_UNKNOWN = -1;
    private static final String TAG = "DeviceInfo";

    public static int getNumberOfCPUCores() {
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            int coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/possible");
            if (coresFromFileInfo == -1) {
                coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/present");
            }
            return coresFromFileInfo == -1 ? getCoresFromCPUFileList() : coresFromFileInfo;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    private static int getCoresFromCPUFileList() {
        return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
    }

    private static int getCoresFromFileInfo(String str) {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                int coresFromFileString = getCoresFromFileString(new BufferedReader(new InputStreamReader(fileInputStream2)).readLine());
                try {
                    fileInputStream2.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return coresFromFileString;
            } catch (IOException unused) {
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return -1;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static int getCoresFromFileString(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    public static String getSupportAbi(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return getSupportAbi(context2.getApplicationInfo(), context2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        if (r7.equals("arm") == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getSupportAbi(android.content.pm.ApplicationInfo r6, android.content.Context r7) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.content.Context r7 = (android.content.Context) r7
            java.lang.ClassLoader r0 = r7.getClassLoader()
            java.lang.Class<dalvik.system.PathClassLoader> r2 = dalvik.system.PathClassLoader.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            dalvik.system.PathClassLoader r0 = (dalvik.system.PathClassLoader) r0
            java.lang.String r2 = "xz"
            java.lang.String r0 = r0.findLibrary(r2)
            boolean r2 = com.bytedance.android.sodecompress.utils.StringUtils.isEmpty(r0)
            if (r2 == 0) goto L34
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.Class<dalvik.system.PathClassLoader> r0 = dalvik.system.PathClassLoader.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            dalvik.system.PathClassLoader r7 = (dalvik.system.PathClassLoader) r7
            java.lang.String r0 = "zstd-jni"
            java.lang.String r0 = r7.findLibrary(r0)
        L34:
            boolean r7 = com.bytedance.android.sodecompress.utils.StringUtils.isEmpty(r0)
            if (r7 == 0) goto L3f
            java.lang.String r6 = getSupportAbi(r6)
            return r6
        L3f:
            java.lang.String r7 = "/"
            java.lang.String[] r7 = r0.split(r7)
            int r0 = r7.length
            java.lang.String r1 = "arm64-v8a"
            r2 = 1
            java.lang.String r3 = "armeabi-v7a"
            if (r0 <= r2) goto La0
            int r0 = r7.length
            r4 = 2
            int r0 = r0 - r4
            r7 = r7[r0]
            r7.hashCode()
            r0 = -1
            int r5 = r7.hashCode()
            switch(r5) {
                case -1221096139: goto L90;
                case 96860: goto L87;
                case 92583991: goto L7c;
                case 93084186: goto L71;
                case 145444210: goto L68;
                case 1431565292: goto L5f;
                default: goto L5d;
            }
        L5d:
            r2 = -1
            goto L9a
        L5f:
            boolean r7 = r7.equals(r1)
            if (r7 != 0) goto L66
            goto L5d
        L66:
            r2 = 5
            goto L9a
        L68:
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L6f
            goto L5d
        L6f:
            r2 = 4
            goto L9a
        L71:
            java.lang.String r2 = "arm64"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L7a
            goto L5d
        L7a:
            r2 = 3
            goto L9a
        L7c:
            java.lang.String r2 = "aarch"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L85
            goto L5d
        L85:
            r2 = 2
            goto L9a
        L87:
            java.lang.String r4 = "arm"
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L9a
            goto L5d
        L90:
            java.lang.String r2 = "aarch64"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L99
            goto L5d
        L99:
            r2 = 0
        L9a:
            switch(r2) {
                case 0: goto La2;
                case 1: goto L9e;
                case 2: goto L9e;
                case 3: goto La2;
                case 4: goto L9e;
                case 5: goto La2;
                default: goto L9d;
            }
        L9d:
            goto La0
        L9e:
            r1 = r3
            goto La2
        La0:
            java.lang.String r1 = ""
        La2:
            boolean r7 = com.bytedance.android.sodecompress.utils.StringUtils.isEmpty(r1)
            if (r7 == 0) goto Lac
            java.lang.String r1 = getSupportAbi(r6)
        Lac:
            java.lang.String r6 = "armeabi"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto Lb5
            goto Lb6
        Lb5:
            r3 = r1
        Lb6:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "final use abi: "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r7 = ", but if use backup is "
            r6.append(r7)
            java.lang.String r7 = getBackupAbi()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "DeviceInfo"
            com.bytedance.android.sodecompress.log.Log.d(r7, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sodecompress.utils.DeviceInfo.getSupportAbi(android.content.pm.ApplicationInfo, android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getSupportAbi(android.content.pm.ApplicationInfo r5) {
        /*
            java.lang.String r0 = ""
            java.lang.Class<android.content.pm.ApplicationInfo> r1 = android.content.pm.ApplicationInfo.class
            java.lang.String r2 = "primaryCpuAbi"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.IllegalAccessException -> L2b java.lang.NoSuchFieldException -> L31
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.IllegalAccessException -> L2b java.lang.NoSuchFieldException -> L31
            java.lang.Object r5 = r1.get(r5)     // Catch: java.lang.IllegalAccessException -> L2b java.lang.NoSuchFieldException -> L31
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r1, r2)     // Catch: java.lang.IllegalAccessException -> L2b java.lang.NoSuchFieldException -> L31
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.IllegalAccessException -> L2b java.lang.NoSuchFieldException -> L31
            boolean r1 = com.bytedance.android.sodecompress.utils.StringUtils.isEmpty(r5)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.NoSuchFieldException -> L29
            if (r1 == 0) goto L36
            java.lang.String r5 = getSpareAbi()     // Catch: java.lang.IllegalAccessException -> L27 java.lang.NoSuchFieldException -> L29
            goto L36
        L27:
            r1 = move-exception
            goto L2d
        L29:
            r1 = move-exception
            goto L33
        L2b:
            r1 = move-exception
            r5 = r0
        L2d:
            r1.printStackTrace()
            goto L36
        L31:
            r1 = move-exception
            r5 = r0
        L33:
            r1.printStackTrace()
        L36:
            boolean r1 = com.bytedance.android.sodecompress.utils.StringUtils.isEmpty(r5)
            if (r1 == 0) goto L40
            java.lang.String r5 = getSpareAbi()
        L40:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "get abi "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = " before backup."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DeviceInfo"
            com.bytedance.android.sodecompress.log.Log.d(r2, r1)
            java.lang.String r1 = "armeabi"
            boolean r1 = r1.equals(r5)
            java.lang.String r3 = "armeabi-v7a"
            if (r1 != 0) goto L6d
            java.lang.String r1 = "aarch"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L6e
        L6d:
            r5 = r3
        L6e:
            java.lang.String r1 = "arm64"
            boolean r1 = r1.equals(r5)
            java.lang.String r4 = "arm64-v8a"
            if (r1 != 0) goto L80
            java.lang.String r1 = "aarch64"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L81
        L80:
            r5 = r4
        L81:
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L93
            boolean r0 = r3.equals(r5)
            if (r0 != 0) goto Lab
            boolean r0 = r4.equals(r5)
            if (r0 != 0) goto Lab
        L93:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unknown abi: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.bytedance.android.sodecompress.log.Log.w(r2, r5)
            java.lang.String r5 = getBackupAbi()
        Lab:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sodecompress.utils.DeviceInfo.getSupportAbi(android.content.pm.ApplicationInfo):java.lang.String");
    }

    public static String getBackupAbi() {
        String property;
        if (Build.VERSION.SDK_INT >= 23) {
            if (Process.is64Bit()) {
                return ABI_ARM_V8A;
            }
        } else if (Build.VERSION.SDK_INT >= 21 && (property = System.getProperty("os.arch")) != null && property.contains("64")) {
            return ABI_ARM_V8A;
        }
        return ABI_ARM_V7A;
    }

    private static String getSpareAbi() {
        String str;
        if (Build.VERSION.SDK_INT < 21) {
            str = StringUtils.isEmpty(Build.CPU_ABI) ? Build.CPU_ABI2 : Build.CPU_ABI;
        } else {
            str = Build.SUPPORTED_ABIS[0];
        }
        Log.i(TAG, "Get abi " + str + " from spare.");
        return str;
    }
}
