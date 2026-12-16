package com.mediatek.common.regionalphone;

import android.net.Uri;
import android.provider.BaseColumns;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public class RegionalPhone {
    public static final String AUTHORITY = "com.mediatek.provider.regionalphone";
    public static final String DATABASE_NAME = "regionalphone.db";
    public static final String TABLE_APN = "apn";
    public static final String TABLE_BROWSER = "browser";
    public static final String TABLE_MMS_SMS = "mms_sms";
    public static final String TABLE_SETTINGS = "settings";
    public static final String TABLE_WALLPAPER = "wallpaper";
    public static final Uri MMS_SMS_URI = Uri.parse("content://com.mediatek.provider.regionalphone/mms_sms");
    public static final Uri APN_URI = Uri.parse("content://com.mediatek.provider.regionalphone/apn");
    public static final Uri SETTINGS_URI = Uri.parse("content://com.mediatek.provider.regionalphone/settings");
    public static final Uri BROWSER_URI = Uri.parse("content://com.mediatek.provider.regionalphone/browser");
    public static final Uri WALLPAPER_URI = Uri.parse("content://com.mediatek.provider.regionalphone/wallpaper");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static final class APN implements BaseColumns {
        public static final String MCC_MNC_TIMESTAMP = "mcc_mnc_timestamp";
        public static final String MMS_GPRS_APN = "mms_GPRS_APN";
        public static final String MMS_NAME = "mms_name";
        public static final String MMS_PORT = "mms_port";
        public static final String MMS_PROXY = "mms_proxy";
        public static final String MMS_SERVER = "mms_server";
        public static final String SMS_PREFERRED_BEARER = "sms_preferredBearer";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static final class BROWSER implements BaseColumns {
        public static final String BOOKMARK_TITLE = "bookmarkTitle";
        public static final String BOOKMARK_URL = "bookmarkURL";
        public static final String IS_FOLDER = "folder";
        public static final String MCC_MNC_TIMESTAMP = "mcc_mnc_timestamp";
        public static final String PARENT = "parent";
        public static final String THUMBNAIL = "thumbnail";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static final class MMS_SMS implements BaseColumns {
        public static final String MCC_MNC_TIMESTAMP = "mcc_mnc_timestamp";
        public static final String MMS_CREATION_MODE = "creationMode";
        public static final String SMS_C_NUMBER = "CNumber";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static final class SETTINGS implements BaseColumns {
        public static final String MCC_MNC_TIMESTAMP = "mcc_mnc_timestamp";
        public static final String NITZ_AUTOUPDATE = "NITZAutoUpdate";
        public static final String WIFI_DEFAULT = "wifi";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static final class WALLPAPER implements BaseColumns {
        public static final String IMAGE_FILE_NAME = "fileName";
        public static final String MCC_MNC_TIMESTAMP = "mcc_mnc_timestamp";
    }
}
