package com.yunke.phonebridge.hotupdate;
public class PluginManager {
    private static final String TAG = "PluginManager";
    private static volatile com.yunke.phonebridge.hotupdate.PluginManager sInstance;
    private android.content.Context mContext;
    private int mHostVersion;
    private String mHostVersionName;
    private boolean mInitialized;
    private String mLoadMessage;
    private boolean mPluginLoaded;
    private int mPluginVersion;
    private String mPluginVersionName;
    private android.content.SharedPreferences mPrefs;

    private PluginManager()
    {
        this.mInitialized = 0;
        this.mHostVersion = 0;
        this.mHostVersionName = "";
        this.mPluginVersion = 0;
        this.mPluginVersionName = "";
        this.mPluginLoaded = 0;
        this.mLoadMessage = "未初始化";
        return;
    }

    private void cleanDexOptDir()
    {
        java.io.File[] v0_3 = com.yunke.phonebridge.hotupdate.PluginConfig.getDexOptDir(this.mContext.getFilesDir()).listFiles();
        if (v0_3 != null) {
            int v1 = v0_3.length;
            int v2 = 0;
            while (v2 < v1) {
                v0_3[v2].delete();
                v2++;
            }
        }
        return;
    }

    private static void copyFile(java.io.File p3, java.io.File p4)
    {
        java.io.FileInputStream v0_1 = new java.io.FileInputStream(p3);
        try {
            Throwable v3_4 = new java.io.FileOutputStream(p4);
            try {
                Throwable v4_3 = new byte[8192];
            } catch (Throwable v4_4) {
                try {
                    v3_4.close();
                } catch (Throwable v3_1) {
                    v4_4.addSuppressed(v3_1);
                }
                throw v4_4;
            }
            while(true) {
                int v1 = v0_1.read(v4_3);
                if (v1 <= 0) {
                    break;
                }
                v3_4.write(v4_3, 0, v1);
            }
            v3_4.close();
            v0_1.close();
            return;
        } catch (Throwable v3_2) {
            try {
                v0_1.close();
            } catch (Throwable v4_1) {
                v3_2.addSuppressed(v4_1);
            }
            throw v3_2;
        }
    }

    private int getHostVersion()
    {
        try {
            int v0_1 = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionCode;
            return v0_1;
        } catch (Exception v1_1) {
            android.util.Log.e("PluginManager", "读取 Host 版本失败", v1_1);
            return v0_1;
        }
    }

    private String getHostVersionName()
    {
        try {
            return this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionName;
        } catch (Exception) {
            return "";
        }
    }

    public static com.yunke.phonebridge.hotupdate.PluginManager getInstance()
    {
        if (com.yunke.phonebridge.hotupdate.PluginManager.sInstance == null) {
            if (com.yunke.phonebridge.hotupdate.PluginManager.sInstance == null) {
                com.yunke.phonebridge.hotupdate.PluginManager.sInstance = new com.yunke.phonebridge.hotupdate.PluginManager();
            }
        }
        return com.yunke.phonebridge.hotupdate.PluginManager.sInstance;
    }

    private int getPluginVersion(java.io.File p4)
    {
        try {
            int v4_3 = this.mContext.getPackageManager().getPackageArchiveInfo(p4.getAbsolutePath(), 0);
        } catch (int v4_4) {
            android.util.Log.e("PluginManager", "读取 Plugin 版本失败", v4_4);
            return 0;
        }
        if (v4_3 == 0) {
            return 0;
        } else {
            return v4_3.versionCode;
        }
    }

    private String getPluginVersionName(java.io.File p3)
    {
        try {
            String v3_3 = this.mContext.getPackageManager().getPackageArchiveInfo(p3.getAbsolutePath(), 0);
        } catch (Exception) {
            return "";
        }
        if (v3_3 == null) {
            return "";
        } else {
            return v3_3.versionName;
        }
    }

    private java.io.File installPlugin(java.io.File p6)
    {
        java.io.File v2_2 = com.yunke.phonebridge.hotupdate.PluginConfig.getInternalPluginFile(this.mContext.getFilesDir());
        if (!p6.getAbsolutePath().equals(v2_2.getAbsolutePath())) {
            try {
                com.yunke.phonebridge.hotupdate.PluginManager.copyFile(p6, v2_2);
                int v6_2 = new StringBuilder("Plugin 已安装到: ");
                v6_2.append(v2_2.getAbsolutePath());
                android.util.Log.i("PluginManager", v6_2.toString());
                this.cleanDexOptDir();
                return v2_2;
            } catch (int v6_4) {
                android.util.Log.e("PluginManager", "Plugin 安装失败", v6_4);
                return 0;
            }
        } else {
            return v2_2;
        }
    }

    private java.io.File scanPlugin()
    {
        int v0_0 = com.yunke.phonebridge.hotupdate.PluginConfig.getExternalPluginFile();
        if ((!v0_0.exists()) || (v0_0.length() <= 0)) {
            int v0_3 = com.yunke.phonebridge.hotupdate.PluginConfig.getInternalPluginFile(this.mContext.getFilesDir());
            if ((!v0_3.exists()) || (v0_3.length() <= 0)) {
                return 0;
            } else {
                String v1_3 = new StringBuilder("在内部存储发现已安装的 Plugin: ");
                v1_3.append(v0_3.getAbsolutePath());
                android.util.Log.i("PluginManager", v1_3.toString());
                return v0_3;
            }
        } else {
            String v1_7 = new StringBuilder("在外部存储发现 Plugin: ");
            v1_7.append(v0_0.getAbsolutePath());
            android.util.Log.i("PluginManager", v1_7.toString());
            return v0_0;
        }
    }

    private boolean triggerInjection(java.io.File p3)
    {
        return com.yunke.phonebridge.hotupdate.DexInjector.inject(this.mContext.getClassLoader(), p3.getAbsolutePath(), com.yunke.phonebridge.hotupdate.PluginConfig.getDexOptDir(this.mContext.getFilesDir()));
    }

    private boolean verifySignature(java.io.File p8)
    {
        String v3_5 = this.mContext.getPackageManager();
        android.content.pm.PackageInfo v4_0 = v3_5.getPackageInfo(this.mContext.getPackageName(), 64);
        int v6_0 = v4_0.signatures;
        if (v6_0 != 0) {
            if (v6_0.length != 0) {
                boolean v8_2 = v3_5.getPackageArchiveInfo(p8.getAbsolutePath(), 64);
                if (v8_2) {
                    boolean v8_3 = v8_2.signatures;
                    if (v8_3) {
                        if (v8_3.length != 0) {
                            String v3_4;
                            boolean v8_5 = v4_0.signatures[0].equals(v8_3[0]);
                            if (!v8_5) {
                                v3_4 = "不匹配";
                            } else {
                                v3_4 = "通过";
                            }
                            android.util.Log.i("PluginManager", "签名验证: ".concat(v3_4));
                            return v8_5;
                        } else {
                        }
                    }
                }
                android.util.Log.e("PluginManager", "无法获取 Plugin 签名");
                return 0;
            } else {
            }
        }
        android.util.Log.e("PluginManager", "无法获取 Host 签名");
        return 0;
    }

    public int getHostVersionCode()
    {
        return this.mHostVersion;
    }

    public String getHostVersionStr()
    {
        return this.mHostVersionName;
    }

    public String getLoadMessage()
    {
        return this.mLoadMessage;
    }

    public int getPluginVersionCode()
    {
        return this.mPluginVersion;
    }

    public String getPluginVersionStr()
    {
        return this.mPluginVersionName;
    }

    public void init(android.content.Context p10)
    {
        if (!this.mInitialized) {
            this.mInitialized = 1;
            if (p10.getApplicationContext() != null) {
                p10 = p10.getApplicationContext();
            }
            this.mContext = p10;
            this.mPrefs = p10.getSharedPreferences("plugin_prefs", 0);
            this.mHostVersion = this.getHostVersion();
            this.mHostVersionName = this.getHostVersionName();
            String v10_11 = this.scanPlugin();
            if (v10_11 != null) {
                int v6_2 = this.getPluginVersion(v10_11);
                this.mPluginVersion = v6_2;
                this.mPluginVersionName = this.getPluginVersionName(v10_11);
                int v7_1 = this.mPrefs.getInt("loaded_plugin_version", 0);
                StringBuilder v8_3 = new StringBuilder("版本信息 - Plugin: ");
                v8_3.append(v6_2);
                v8_3.append(", 已加载: ");
                v8_3.append(v7_1);
                v8_3.append(", Host: ");
                v8_3.append(this.mHostVersion);
                android.util.Log.i("PluginManager", v8_3.toString());
                if ((v6_2 > this.mHostVersion) || (v6_2 > v7_1)) {
                    String v10_12 = this.installPlugin(v10_11);
                    if (v10_12 != null) {
                        if (!this.triggerInjection(v10_12)) {
                            this.mLoadMessage = "插件Dex注入失败";
                            return;
                        } else {
                            this.mPrefs.edit().putInt("loaded_plugin_version", v6_2).apply();
                            String v10_19 = new StringBuilder("Plugin v");
                            v10_19.append(v6_2);
                            v10_19.append(" 加载成功");
                            android.util.Log.i("PluginManager", v10_19.toString());
                            this.mPluginLoaded = 1;
                            this.mLoadMessage = "插件加载成功";
                            return;
                        }
                    } else {
                        android.util.Log.e("PluginManager", "Plugin 安装失败");
                        this.mLoadMessage = "插件安装到内部存储失败";
                        return;
                    }
                } else {
                    android.util.Log.i("PluginManager", "Plugin 版本不高于当前版本，跳过加载");
                    String v10_27 = com.yunke.phonebridge.hotupdate.PluginConfig.getInternalPluginFile(this.mContext.getFilesDir());
                    if ((!v10_27.exists()) || (v7_1 <= this.mHostVersion)) {
                        this.mLoadMessage = "插件版本不高于当前版本，跳过";
                        return;
                    } else {
                        String v10_2;
                        String v0_2 = new StringBuilder("内部存储有已安装的高版本 Plugin(v");
                        v0_2.append(v7_1);
                        v0_2.append(")，继续加载");
                        android.util.Log.i("PluginManager", v0_2.toString());
                        String v10_1 = this.triggerInjection(v10_27);
                        this.mPluginLoaded = v10_1;
                        if (v10_1 == null) {
                            v10_2 = "内部缓存插件注入失败";
                        } else {
                            v10_2 = "已加载内部缓存插件";
                        }
                        this.mLoadMessage = v10_2;
                        return;
                    }
                }
            } else {
                android.util.Log.i("PluginManager", "未找到 Plugin APK，使用内置代码");
                this.mLoadMessage = "未发现插件，使用内置代码";
                return;
            }
        }
        return;
    }

    public boolean isPluginLoaded()
    {
        return this.mPluginLoaded;
    }
}
