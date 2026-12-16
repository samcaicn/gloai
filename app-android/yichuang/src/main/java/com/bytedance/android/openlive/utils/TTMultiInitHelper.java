package com.bytedance.android.openlive.utils;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.android.livesdk.open.utils.LiveProcessUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTMultiInitHelper {
    private static final String TAG = "TTMultiInitHelper";

    static /* synthetic */ void access$000(Context context) {
        checkWebViewDataLock((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                if (LiveProcessUtils.isMainProcess(context2)) {
                    new Thread(new Runnable(context2) { // from class: com.bytedance.android.openlive.utils.TTMultiInitHelper.1
                        final /* synthetic */ Context val$context;

                        {
                            this.val$context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Log.e(TTMultiInitHelper.TAG, "checkWebViewDataLock");
                            TTMultiInitHelper.access$000(this.val$context);
                        }
                    }).start();
                    return;
                }
                String currentProcessName = LiveProcessUtils.getCurrentProcessName(context2);
                Log.e(TAG, "processName = " + currentProcessName);
                try {
                    if (TextUtils.isEmpty(currentProcessName)) {
                        currentProcessName = context2.getPackageName() + Process.myPid();
                    }
                    Log.e(TAG, "setDataDirectorySuffix");
                    WebView.setDataDirectorySuffix(currentProcessName);
                } catch (IllegalStateException unused) {
                    Log.e(TAG, "设置失败了， 尝试反射去设置suffix");
                    trySetDataDirectorySuffix(currentProcessName);
                } catch (Exception e) {
                    Log.e(TAG, "setDataDirectorySuffix Exception = " + e.toString());
                }
            }
        } catch (Throwable th) {
            Log.e(TAG, th.getMessage());
        }
    }

    private static void trySetDataDirectorySuffix(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(null, "android.webkit.WebViewFactory"), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Field field = (Field) ZeusTransformUtils.preCheckCast(declaredMethod2.invoke(cls, "sDataDirectorySuffix"), Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(field.get(cls), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                field.set(cls, str);
            }
        } catch (Throwable th) {
            Log.e(TAG, "反射去设置suffix也失败了 Throwable = " + th);
        }
    }

    private static void checkWebViewDataLock(Context context) {
        String str;
        RandomAccessFile randomAccessFile;
        Throwable th;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String tryGetMainDirSuffix = tryGetMainDirSuffix();
        if (TextUtils.isEmpty(tryGetMainDirSuffix)) {
            str = AppConstants.HOST_WEBVIEW;
        } else {
            str = "webview_" + tryGetMainDirSuffix;
        }
        File file = new File(context2.getDir(str, 0).getPath(), "webview_data.lock");
        Log.i(TAG, file.getAbsolutePath());
        if (!file.exists()) {
            return;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (Throwable th2) {
                    randomAccessFile = null;
                    th = th2;
                }
            } catch (Exception unused) {
            }
            try {
                FileLock tryLock = randomAccessFile.getChannel().tryLock();
                if (tryLock != null) {
                    if (Build.VERSION.SDK_INT >= 19) {
                        tryLock.close();
                    }
                } else {
                    tryCreateLockFile(file, file.delete());
                }
                try {
                    randomAccessFile.close();
                } catch (RuntimeException e) {
                    throw e;
                }
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                tryCreateLockFile(file, file.exists() ? file.delete() : false);
                try {
                    randomAccessFile2.close();
                } catch (RuntimeException e2) {
                    throw e2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    randomAccessFile.close();
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception unused3) {
                }
                throw th;
            }
        } catch (Exception unused4) {
        }
    }

    private static void tryCreateLockFile(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String tryGetMainDirSuffix() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(null, "android.webkit.WebViewFactory"), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return (String) ZeusTransformUtils.preCheckCast(((Field) ZeusTransformUtils.preCheckCast(declaredMethod2.invoke(cls, "sDataDirectorySuffix"), Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(cls), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable unused) {
            return null;
        }
    }
}
