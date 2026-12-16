package com.mediatek.internal.os;

import android.content.Context;
import android.net.Uri;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import android.util.Slog;
import com.mediatek.internal.os.CustomPolicy;
import com.oplus.dynamicframerate.OplusDynamicFrameRateConfig;
import com.oplus.romupdate.RomUpdateObserver;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class CustomPolicy implements AppDispatchPolicy {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "app32_boost.rus";

    @Override // com.mediatek.internal.os.AppDispatchPolicy
    public boolean checkPackageName(String packageName) {
        return ConfigLoader.find(packageName);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class ConfigLoader {
        private static final String COLUMN_NAME_VERSION = "version";
        private static final String COLUMN_NAME_XML = "xml";
        private static final String CONFIG_FILE_NAME = "sys_hbt_config";
        private static final Uri CONTENT_URI = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");
        private static final String DEFAULT_CONFIG_FILE_PATH = "/vendor/etc/sys_hbt_config.json";
        private static final String KEY_CONFIG = "config";
        private static final String KEY_HBT_SUPPORT = "hbt_support";
        private static final String KEY_VERSION = "version";
        private static final String RUS_CONFIG_FILE_PATH = "/data/oplus/os/config/sys_hbt_config.json";
        private static final String RUS_FILTER_NAME = "sys_hbt_config";
        private static long sCurrVersion;
        private static HashSet<String> sPackageList;

        static {
            Slog.d(CustomPolicy.TAG, "init packageList.");
            updateConfigFromFile();
            if (CustomPolicy.DEBUG) {
                Log.i(CustomPolicy.TAG, "version = " + sCurrVersion);
                if (sPackageList != null) {
                    Log.i(CustomPolicy.TAG, "packageList.size = " + sPackageList.size());
                }
                Log.i(CustomPolicy.TAG, "packageList = " + sPackageList);
            }
        }

        public static void registerRusListener() {
            Slog.d(CustomPolicy.TAG, "registerRusObserver");
            RomUpdateObserver.getInstance().register("sys_hbt_config", new RomUpdateObserver.OnReceiveListener() { // from class: com.mediatek.internal.os.CustomPolicy$ConfigLoader$$ExternalSyntheticLambda0
                @Override // com.oplus.romupdate.RomUpdateObserver.OnReceiveListener
                public final void onReceive(Context context) {
                    CustomPolicy.ConfigLoader.lambda$registerRusListener$0(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$registerRusListener$0(Context context) {
            try {
                updateConfigFromRemote(context);
            } catch (Exception e) {
                Slog.e(CustomPolicy.TAG, "OnReceiveListener failed, " + e.getMessage());
            }
        }

        public static boolean find(String packageName) {
            return sPackageList != null && sPackageList.contains(packageName);
        }

        private static void updateConfigFromFile() {
            String configPath = DEFAULT_CONFIG_FILE_PATH;
            long configVersion = getVersionFromFile(DEFAULT_CONFIG_FILE_PATH);
            if (new File(RUS_CONFIG_FILE_PATH).exists()) {
                long rusVersion = getVersionFromFile(RUS_CONFIG_FILE_PATH);
                if (rusVersion > configVersion) {
                    Log.d(CustomPolicy.TAG, "Use Rus Config File.");
                    configPath = RUS_CONFIG_FILE_PATH;
                    configVersion = rusVersion;
                } else {
                    Log.d(CustomPolicy.TAG, "Use Default Config File.");
                }
            } else {
                Log.d(CustomPolicy.TAG, "Rus Config File not exists.");
            }
            if (configVersion > sCurrVersion) {
                updateConfigFromFile(configPath);
            }
        }

        private static void updateConfigFromRusFile() {
            updateConfigFromFile(RUS_CONFIG_FILE_PATH);
        }

        private static void updateConfigFromFile(String configPath) {
            Log.d(CustomPolicy.TAG, "updateConfigFromFile configPath:" + configPath);
            if (TextUtils.isEmpty(configPath)) {
                Log.e(CustomPolicy.TAG, "Rus Config File(" + configPath + ") not exists.");
                return;
            }
            HashSet<String> packageList = new HashSet<>();
            long version = getVersionFromFile(configPath, packageList);
            if (CustomPolicy.DEBUG) {
                Log.i(CustomPolicy.TAG, "updateConfigFromFile version:" + version);
                Log.i(CustomPolicy.TAG, "updateConfigFromFile packageList:" + packageList);
            }
            if (version > sCurrVersion) {
                sCurrVersion = version;
                sPackageList = packageList;
            }
        }

        private static long getVersionFromFile(String configPath) {
            return getVersionFromFile(configPath, null);
        }

        private static long getVersionFromFile(String configPath, Set<String> packageList) {
            if (TextUtils.isEmpty(configPath) || !new File(configPath).exists()) {
                return 0L;
            }
            try {
                FileReader fileReader = new FileReader(configPath);
                try {
                    long versionFromReader = getVersionFromReader(fileReader, packageList);
                    fileReader.close();
                    return versionFromReader;
                } finally {
                }
            } catch (Exception e) {
                Log.e(CustomPolicy.TAG, "getVersionFromFile: parse " + configPath + " failed, " + e.getMessage());
                return 0L;
            }
        }

        private static long getVersionFromJson(String json) {
            return getVersionFromJson(json, null);
        }

        private static long getVersionFromJson(String json, Set<String> packageList) {
            if (TextUtils.isEmpty(json)) {
                return 0L;
            }
            try {
                StringReader stringReader = new StringReader(json);
                try {
                    long versionFromReader = getVersionFromReader(stringReader, packageList);
                    stringReader.close();
                    return versionFromReader;
                } finally {
                }
            } catch (Exception e) {
                Log.e(CustomPolicy.TAG, "getVersionFromJson: parse " + json + " failed, " + e.getMessage());
                return 0L;
            }
        }

        private static long getVersionFromReader(Reader reader, Set<String> packageList) throws Exception {
            long version = 0;
            JsonReader jsonReader = new JsonReader(reader);
            try {
                jsonReader.setLenient(true);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String name = jsonReader.nextName();
                    if (name.equals(OplusDynamicFrameRateConfig.ATTR_VERSION)) {
                        version = jsonReader.nextLong();
                    } else if (packageList != null && name.equals(KEY_CONFIG)) {
                        packageList.clear();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            String packageName = jsonReader.nextString();
                            packageList.add(packageName);
                        }
                        jsonReader.endArray();
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.close();
                return version;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[Catch: all -> 0x00a2, Exception -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x00a4, blocks: (B:24:0x0032, B:28:0x0093, B:39:0x00a1, B:44:0x009e), top: B:23:0x0032, outer: #0 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void updateConfigFromRemote(android.content.Context r13) {
            /*
                Method dump skipped, instructions count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mediatek.internal.os.CustomPolicy.ConfigLoader.updateConfigFromRemote(android.content.Context):void");
        }

        private static void updateConfigToRusFile(String json) {
            try {
                FileWriter fileWriter = new FileWriter(RUS_CONFIG_FILE_PATH, StandardCharsets.UTF_8, false);
                try {
                    fileWriter.write(json);
                    fileWriter.flush();
                    fileWriter.close();
                } finally {
                }
            } catch (IOException e) {
                Log.e(CustomPolicy.TAG, "updateConfigToRusFile failed, because of " + e.getMessage());
            }
        }

        private static void updateHbtSupport(String json) {
            Boolean hbtSupport = null;
            try {
                StringReader stringReader = new StringReader(json);
                try {
                    JsonReader jsonReader = new JsonReader(stringReader);
                    try {
                        jsonReader.setLenient(true);
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String name = jsonReader.nextName();
                            if (name.equals(KEY_HBT_SUPPORT)) {
                                hbtSupport = Boolean.valueOf(jsonReader.nextBoolean());
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        jsonReader.close();
                        stringReader.close();
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                Log.e(CustomPolicy.TAG, "updateHbtSupport: hbtSupport failed, " + e.getMessage());
            }
            if (hbtSupport != null) {
                Log.d(CustomPolicy.TAG, "updateHbtSupport: hbtSupport: " + hbtSupport);
                SystemProperties.set(PolicySelector.PROP_HBT_SUPPORT, hbtSupport.booleanValue() ? "1" : "0");
            }
        }
    }
}
