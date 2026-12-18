package com.bytedance.android.dy.sdk.platform;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.dy.sdk.api.log.DYLogger;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.ZeusPluginStateListener;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import glide.h_.a.a.a.b;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ZeusPlatformUtils {
    public static final int EVENT_DOWNLOAD_FAILED = 4;
    public static final int EVENT_DOWNLOAD_PROGRESS = 2;
    public static final int EVENT_DOWNLOAD_START = 1;
    public static final int EVENT_DOWNLOAD_SUCCESS = 3;
    public static final int EVENT_INSTALL_FAILED = 7;
    public static final int EVENT_INSTALL_START = 5;
    public static final int EVENT_INSTALL_SUCCESS = 6;
    public static final int EVENT_LOAD_FAILED = 10;
    public static final int EVENT_LOAD_START = 8;
    public static final int EVENT_LOAD_SUCCESS = 9;
    public static final int EVENT_REQUEST_FINISH = 0;
    private static final HashMap<Integer, String> PLUGIN_LOAD_EVENT_DESC = new HashMap<Integer, String>() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.1
        {
            put(0, "REQUEST_FINISH");
            put(1, "DOWNLOAD_START");
            put(2, "DOWNLOAD_PROGRESS");
            put(3, "DOWNLOAD_SUCCESS");
            put(4, "DOWNLOAD_FAILED");
            put(5, "INSTALL_START");
            put(6, "INSTALL_SUCCESS");
            put(7, "INSTALL_FAILED");
            put(8, "LOAD_START");
            put(9, "LOAD_SUCCESS");
            put(10, "LOAD_FAILED");
        }
    };
    public static boolean hasInitZeus = false;
    public static final ScheduledExecutorService sExecutor = Executors.newSingleThreadScheduledExecutor();
    private static boolean apmEnable = true;
    private static HashMap<String, String> customTagMap = null;

    public static void addCustomTag(String str, String str2) {
        if (customTagMap == null) {
            customTagMap = new HashMap<>();
        }
        customTagMap.put(str, str2);
    }

    public static void checkLocalPluginState(final String str, final String str2, final PluginInitCallback pluginInitCallback) {
        if (!b.b(str2)) {
            Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.8
                @Override // com.volcengine.zeus.ZeusPluginStateListener
                public void onPluginStateChange(String str3, int i2, Object... objArr) {
                    if (b.a(String.this, str3)) {
                        if (i2 != 7 && i2 != 10) {
                            if (i2 == 9) {
                                Zeus.unregisterPluginStateListener(this);
                                pluginInitCallback.onPluginInitSuccess();
                                return;
                            }
                            return;
                        }
                        Zeus.unregisterPluginStateListener(this);
                        StringBuilder sb = new StringBuilder((String) ZeusPlatformUtils.PLUGIN_LOAD_EVENT_DESC.get(Integer.valueOf(i2)));
                        for (Object obj : objArr) {
                            sb.append(' ');
                            sb.append(obj);
                        }
                        pluginInitCallback.onPluginInitFailed(sb.toString());
                    }
                }
            });
            sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.9
                @Override // java.lang.Runnable
                public void run() {
                    if (Zeus.syncInstallPlugin(String.this, str2)) {
                        Zeus.loadPlugin(String.this);
                    }
                }
            });
        } else if (!Zeus.isPluginInstalled(str)) {
            pluginInitCallback.onPluginInitFailed("no broadcast plugin");
        } else if (Zeus.isPluginLoaded(str)) {
            pluginInitCallback.onPluginInitSuccess();
        } else {
            sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.7
                @Override // java.lang.Runnable
                public void run() {
                    final boolean loadPlugin = Zeus.loadPlugin(String.this);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (loadPlugin) {
                                pluginInitCallback.onPluginInitSuccess();
                            } else {
                                pluginInitCallback.onPluginInitFailed((String) ZeusPlatformUtils.PLUGIN_LOAD_EVENT_DESC.get(10));
                            }
                        }
                    });
                }
            });
        }
    }

    public static void checkPluginInit(final String str, final PluginInitCallback pluginInitCallback) {
        sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.2
            @Override // java.lang.Runnable
            public void run() {
                if (ZeusPlatformUtils.checkPluginState(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PluginInitCallback.this.onPluginInitSuccess();
                    }
                }, str)) {
                    PluginInitCallback.this.onPluginInitSuccess();
                }
            }
        });
    }

    public static void checkPluginState(final String str, final PluginInitCallback pluginInitCallback) {
        if (!Zeus.isPluginInstalled(str)) {
            Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.5
                @Override // com.volcengine.zeus.ZeusPluginStateListener
                public void onPluginStateChange(String str2, int i2, Object... objArr) {
                    if (b.a(String.this, str2)) {
                        if (i2 == 6) {
                            ZeusPlatformUtils.sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Zeus.loadPlugin(String.this);
                                }
                            });
                            return;
                        }
                        if (i2 != 4 && i2 != 7 && i2 != 10) {
                            if (i2 == 9) {
                                Zeus.unregisterPluginStateListener(this);
                                pluginInitCallback.onPluginInitSuccess();
                                return;
                            }
                            return;
                        }
                        Zeus.unregisterPluginStateListener(this);
                        StringBuilder sb = new StringBuilder((String) ZeusPlatformUtils.PLUGIN_LOAD_EVENT_DESC.get(Integer.valueOf(i2)));
                        for (Object obj : objArr) {
                            sb.append(' ');
                            sb.append(obj);
                        }
                        pluginInitCallback.onPluginInitFailed(sb.toString());
                    }
                }
            });
        } else if (Zeus.isPluginLoaded(str)) {
            pluginInitCallback.onPluginInitSuccess();
        } else {
            sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.4
                @Override // java.lang.Runnable
                public void run() {
                    final boolean loadPlugin = Zeus.loadPlugin(String.this);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (loadPlugin) {
                                pluginInitCallback.onPluginInitSuccess();
                            } else {
                                pluginInitCallback.onPluginInitFailed((String) ZeusPlatformUtils.PLUGIN_LOAD_EVENT_DESC.get(10));
                            }
                        }
                    });
                }
            });
        }
    }

    public static boolean checkPluginState(final Runnable runnable, final String str) {
        if (Zeus.isPluginInstalled(str)) {
            return !Zeus.isPluginLoaded(str) ? Zeus.loadPlugin(str) : Zeus.isPluginLoaded(str);
        }
        Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.3
            @Override // com.volcengine.zeus.ZeusPluginStateListener
            public void onPluginStateChange(String str2, int i2, Object... objArr) {
                if (Runnable.this != null && str.equals(str2) && i2 == 6) {
                    ZeusPlatformUtils.sExecutor.execute(new Runnable() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Zeus.isPluginLoaded(str) || Zeus.loadPlugin(str)) {
                                Runnable.this.run();
                            }
                        }
                    });
                }
            }
        });
        return false;
    }

    public static boolean checkPluginState(final String str) {
        if (Zeus.isPluginInstalled(str)) {
            return !Zeus.isPluginLoaded(str) ? Zeus.loadPlugin(str) : Zeus.isPluginLoaded(str);
        }
        Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.6
            @Override // com.volcengine.zeus.ZeusPluginStateListener
            public void onPluginStateChange(String str2, int i2, Object... objArr) {
                if (String.this.equals(str2) && i2 == 6 && !Zeus.isPluginLoaded(String.this)) {
                    Zeus.loadPlugin(String.this);
                }
            }
        });
        return false;
    }

    public static void fetchPlugin(String str) {
        DYLogger.d("fetch zeus Plugin, plugin name = " + str);
        Zeus.onPrivacyAgreed();
        Zeus.fetchPlugin(str);
    }

    public static boolean getApmEnable() {
        return apmEnable;
    }

    public static Plugin getPlugin(String str, boolean z) {
        return Zeus.getPlugin(str, z);
    }

    public static ClassLoader getPluginClassloader(String str) {
        return PluginManager.getInstance().getPlugin(str).mClassLoader;
    }

    public static String getZeusActivityString() {
        return "com.volcengine.zeus.activity";
    }

    public static String getZeusWrapperString() {
        return "com.volcengine.zeus.wrapper";
    }

    public static void initZeus(Application application) {
        if (application == null || hasInitZeus) {
            return;
        }
        DYLogger.d("initZeus");
        GlobalParam.getInstance().init();
        Zeus.init(application, false);
        Zeus.installFromDownloadDir();
        hasInitZeus = true;
    }

    public static void initZeus(Application application, boolean z, String str) {
        if (application == null || hasInitZeus) {
            return;
        }
        hasInitZeus = true;
        if (customTagMap != null) {
            GlobalParam.getInstance().setCustomTag(str, customTagMap);
            customTagMap = null;
        }
        if (!apmEnable) {
            GlobalParam.getInstance().setApmFlag(false, false, false, false);
            GlobalParam.getInstance().closeCrashMonitor(true);
        }
        GlobalParam.getInstance().init();
        Zeus.init(application, true);
        Zeus.installFromDownloadDir();
        if (z) {
            Zeus.fetchPlugin(str);
        }
    }

    public static boolean isPluginInstalled(String str) {
        return Zeus.isPluginInstalled(str);
    }

    public static boolean isPluginLoaded(String str) {
        return Zeus.isPluginLoaded(str);
    }

    public static void registerZeusPluginLoadStateListener(final String str, final PluginStateListener pluginStateListener) {
        Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils.10
            @Override // com.volcengine.zeus.ZeusPluginStateListener
            public void onPluginStateChange(String str2, int i2, Object... objArr) {
                if (String.this.equals(str2)) {
                    pluginStateListener.onPluginStateChanged(i2, (String) ZeusPlatformUtils.PLUGIN_LOAD_EVENT_DESC.get(Integer.valueOf(i2)));
                }
            }
        });
    }

    public static void setApmEnable(boolean z) {
        apmEnable = z;
    }

    public static void setGlobalParams() {
        GlobalParam.getInstance().setApmFlag(false, false, false, false);
        GlobalParam.getInstance().closeCrashMonitor(true);
    }

    public static void setHostVersionCodeTag(long j2) {
        addCustomTag("internal_host_version_code", j2 + "");
    }

    public static void uninstallPlugin(String str) {
        Zeus.unInstallPlugin(str);
    }
}
