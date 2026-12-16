package com.android.i18n.timezone;

import com.android.i18n.timezone.TzDataSetVersion;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TimeZoneDataFiles {
    private static final String ANDROID_ROOT_ENV = "ANDROID_ROOT";
    private static final String ANDROID_TZDATA_ROOT_ENV = "ANDROID_TZDATA_ROOT";

    private TimeZoneDataFiles() {
    }

    public static String[] getTimeZoneFilePaths(String fileName) {
        return new String[]{getTimeZoneModuleTzFile(fileName)};
    }

    public static String getTimeZoneModuleTzFile(String fileName) {
        return getTimeZoneModuleFile("tz/versioned/" + TzDataSetVersion.currentFormatMajorVersion() + "/" + fileName);
    }

    public static String getTimeZoneModuleTzVersionFile() {
        return getTimeZoneModuleTzFile(TzDataSetVersion.DEFAULT_FILE_NAME);
    }

    public static TzDataSetVersion readTimeZoneModuleVersion() throws IOException, TzDataSetVersion.TzDataSetException {
        String tzVersionFileName = getTimeZoneModuleTzFile(TzDataSetVersion.DEFAULT_FILE_NAME);
        return TzDataSetVersion.readFromFile(new File(tzVersionFileName));
    }

    public static String getTimeZoneModuleFile(String fileName) {
        return System.getenv("ANDROID_TZDATA_ROOT") + "/etc/" + fileName;
    }

    public static String getSystemTzFile(String fileName) {
        return getEnvironmentPath("ANDROID_ROOT", "/usr/share/zoneinfo/" + fileName);
    }

    public static String getSystemIcuFile(String fileName) {
        return getEnvironmentPath("ANDROID_ROOT", "/usr/icu/" + fileName);
    }

    private static String getEnvironmentPath(String environmentVariable, String path) {
        String variable = System.getenv(environmentVariable);
        if (variable == null) {
            return null;
        }
        return variable + path;
    }
}
