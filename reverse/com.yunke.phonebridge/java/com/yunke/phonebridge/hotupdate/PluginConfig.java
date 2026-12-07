package com.yunke.phonebridge.hotupdate;
public class PluginConfig {
    public static final String DEX_OPT_DIR = "plugin_dex";
    public static final String EXTERNAL_PLUGIN_DIR = "";
    public static final String INTERNAL_PLUGIN_DIR = "plugin";
    public static final String PLUGIN_FILE_NAME = "PhoneBridge_plugin.apk";
    public static final String SP_KEY_LOADED_VERSION = "loaded_plugin_version";
    public static final String SP_NAME = "plugin_prefs";

    static PluginConfig()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        v0_1.append("/.yunke_log/update");
        com.yunke.phonebridge.hotupdate.PluginConfig.EXTERNAL_PLUGIN_DIR = v0_1.toString();
        return;
    }

    public PluginConfig()
    {
        return;
    }

    public static java.io.File getDexOptDir(java.io.File p2)
    {
        java.io.File v0_1 = new java.io.File(p2, "plugin_dex");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return v0_1;
    }

    public static java.io.File getExternalPluginFile()
    {
        return new java.io.File(com.yunke.phonebridge.hotupdate.PluginConfig.EXTERNAL_PLUGIN_DIR, "PhoneBridge_plugin.apk");
    }

    public static java.io.File getInternalPluginFile(java.io.File p2)
    {
        java.io.File v0_1 = new java.io.File(p2, "plugin");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return new java.io.File(v0_1, "PhoneBridge_plugin.apk");
    }
}
