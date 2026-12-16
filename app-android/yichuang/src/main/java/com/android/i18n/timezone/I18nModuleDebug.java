package com.android.i18n.timezone;

import android.icu.util.TimeZone;
import com.android.i18n.timezone.TzDataSetVersion;
import com.android.i18n.util.Log;
import com.android.icu.util.Icu4cMetadata;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class I18nModuleDebug {
    private static final String CORE_LIBRARY_TIMEZONE_DEBUG_PREFIX = "core_library.timezone.";

    private I18nModuleDebug() {
    }

    public static DebugInfo getDebugInfo() {
        DebugInfo debugInfo = new DebugInfo();
        populateTimeZoneFilesInfo(debugInfo);
        populateTimeZoneLibraryReportedVersion(debugInfo);
        return debugInfo;
    }

    private static void populateTimeZoneFilesInfo(DebugInfo debugInfo) {
        String tzDataModulePrefix = "core_library.timezone.source.tzdata_module_";
        String versionFile = TimeZoneDataFiles.getTimeZoneModuleTzFile(TzDataSetVersion.DEFAULT_FILE_NAME);
        addTzDataSetVersionDebugInfo(versionFile, tzDataModulePrefix, debugInfo);
        String systemDirPrefix = "core_library.timezone.source.system_";
        String versionFile2 = TimeZoneDataFiles.getSystemTzFile(TzDataSetVersion.DEFAULT_FILE_NAME);
        addTzDataSetVersionDebugInfo(versionFile2, systemDirPrefix, debugInfo);
    }

    private static void addTzDataSetVersionDebugInfo(String tzDataSetVersionFile, String debugKeyPrefix, DebugInfo debugInfo) {
        File file = new File(tzDataSetVersionFile);
        String statusKey = debugKeyPrefix + "status";
        if (file.exists()) {
            try {
                TzDataSetVersion tzDataSetVersion = TzDataSetVersion.readFromFile(file);
                String formatVersionString = tzDataSetVersion.getFormatMajorVersion() + "." + tzDataSetVersion.getFormatMinorVersion();
                debugInfo.addStringEntry(statusKey, "OK").addStringEntry(debugKeyPrefix + "formatVersion", formatVersionString).addStringEntry(debugKeyPrefix + "rulesVersion", tzDataSetVersion.getRulesVersion()).addStringEntry(debugKeyPrefix + "revision", tzDataSetVersion.getRevision());
                return;
            } catch (TzDataSetVersion.TzDataSetException | IOException e) {
                debugInfo.addStringEntry(statusKey, "ERROR");
                debugInfo.addStringEntry(debugKeyPrefix + "exception_class", e.getClass().getName());
                debugInfo.addStringEntry(debugKeyPrefix + "exception_msg", e.getMessage());
                Log.e("Error reading " + file, e);
                return;
            }
        }
        debugInfo.addStringEntry(statusKey, "NOT_FOUND");
    }

    private static void populateTimeZoneLibraryReportedVersion(DebugInfo debugInfo) {
        debugInfo.addStringEntry("core_library.timezone.lib.icu4j.tzdb_version", TimeZone.getTZDataVersion());
        debugInfo.addStringEntry("core_library.timezone.lib.libcore.tzdb_version", ZoneInfoDb.getInstance().getVersion());
        debugInfo.addStringEntry("core_library.timezone.lib.icu4c.tzdb_version", Icu4cMetadata.getTzdbVersion());
    }
}
