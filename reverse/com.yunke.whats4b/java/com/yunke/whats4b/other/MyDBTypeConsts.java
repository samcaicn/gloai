package com.yunke.whats4b.other;
public class MyDBTypeConsts {
    public static final int ENDPOINT_TYPE_OSS_STS_AUTHENTICATION = 1;
    public static final int FILE_MAX_REUPLOAD_TIMES = 3;
    public static final int FILE_NAME_REUPLOAD_ELE_NUM = 3;
    public static final int FILE_RESUMEUPLOAD_ELE_NUM = 2;
    public static final int FILE_RESUMEUPLOAD_TIME_INDEX = 1;
    public static final int FILE_REUPLOAD_TIMES_INDEX = 1;
    public static final int FILE_REUPLOAD_TIME_INDEX = 2;
    public static final String HTTP_GET = "GET";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_RESPONSE_CODE_SUCCESS = "10000";
    public static final String HTTP_RESPONSE_KEY_CODE = "code";
    public static final String HTTP_RESPONSE_KEY_DATA = "data";
    public static final int HTTP_RESPONSE_OK = 200;
    public static final String HTTP_URL_CONNECTION_CHARSET_UTF8 = "UTF-8";
    public static final String HTTP_URL_CONNECTION_PARA_CHARSET = "Charset";
    public static final String HTTP_URL_CONNECTION_PARA_CONNECTION = "Connection";
    public static final String HTTP_URL_CONNECTION_PARA_CONTENT_TYPE = "Content-Type";
    public static final String HTTP_URL_CONNECTION_PARA_FILE_NAME = "fileName";
    public static final String HTTP_URL_CONNECTION_PARA_MD5 = "md5";
    public static final String HTTP_URL_CONNECTION_PARA_OBJ_NAME = "objName";
    public static final String HTTP_URL_CONNECTION_PARA_TOKEN = "token";
    public static final String HTTP_URL_CONNECTION_PARA_USERID = "userId";
    public static final String HTTP_URL_CONNECTION_VALUE_KEEP_ALIVE = "Keep-Alive";
    public static final int LOCATION_POSITION_ID_INDEX = 6;
    public static final int LOCATION_UPLOAD_POSITION_STATUS_STARTED = 2;
    public static final int LOCATION_UPLOAD_POSITION_STATUS_STOPPED = 1;
    public static String OBJECT_NAME_CONFIG_FILE = "OBJECT_NAME_CONFIG_FILE";
    public static String OBJECT_NAME_CONFIG_MYDB_CALL = "OBJECT_NAME_CONFIG_MYDBCALL";
    public static String OBJECT_NAME_CONFIG_PICTURE = "OBJECT_NAME_CONFIG_PICTURE";
    public static String OBJECT_NAME_CONFIG_VIDEO = "OBJECT_NAME_CONFIG_VIDEO";
    public static final String OSS_AUTHEN_CONTENT_TYPE = "application/x-www-form-urlencoded";
    public static final String OSS_AUTH_RESPONSE_ACCESS_KEY_ID = "accessKeyId";
    public static final String OSS_AUTH_RESPONSE_ACCESS_KEY_SECRET = "accessKeySecret";
    public static final String OSS_AUTH_RESPONSE_TOKEN = "token";
    public static final int OSS_HANDLE_SERVICE_EXCEPTION_RES_HANDLED_NOT_RENAME = 1;
    public static final int OSS_HANDLE_SERVICE_EXCEPTION_RES_NOT_HANDLED_RENAME = 2;
    public static final String OSS_PARA_KEY_AUTH = "auth";
    public static final String OSS_PARA_KEY_BUCKETNAME = "bucketname";
    public static final String OSS_PARA_VALUE_BUCKETNAME = "yunke-pcfile";
    public static final String OSS_RESUME_UPLOAD_FILE_MIN_SIZE = "OSS_RESUME_UPLOAD_FILE_MIN_SIZE";
    public static final int OSS_RESUME_UPLOAD_GET_LAST_INFO_NUM = 2;
    public static final int OSS_RESUME_UPLOAD_GET_LAST_INFO_OBJECT_NAME_INDEX = 1;
    public static final int OSS_RESUME_UPLOAD_GET_LAST_INFO_RECORD_PATH_INDEX = 0;
    public static final int OSS_RESUME_UPLOAD_RES_RESULT_INDEX = 1;
    public static final int OSS_RESUME_UPLOAD_RES_SHOULD_WAIT_INDEX = 0;
    public static final int OSS_RESUME_UPLOAD_STATUS_END = 1;
    public static final int OSS_RESUME_UPLOAD_STATUS_STARTED = 2;
    public static final int OSS_UPLOAD_ASYNC_STATUS_END = 1;
    public static final int OSS_UPLOAD_ASYNC_STATUS_STARTED = 2;
    public static String OSS_UPLOAD_FILE_CLASSIFY_FILE = "weChatFile";
    public static String OSS_UPLOAD_FILE_CLASSIFY_MYDB_CALL = "weChatVoiceLong";
    public static String OSS_UPLOAD_FILE_CLASSIFY_PICTURE = "weChatPicture";
    public static String OSS_UPLOAD_FILE_CLASSIFY_VIDEO = "weChatVideo";
    public static final String OSS_UPLOAD_MYDBCALL_RESPONSE_EXITS = "70001";
    public static final String OSS_UPLOAD_MYDBCALL_RESPONSE_NOT_EXITS = "70002";
    public static final String OSS_UPLOAD_MYDB_CALL_CALL_BACK_FAIL_END = "-2";
    public static final String OSS_UPLOAD_MYDB_CALL_CALL_BACK_FAIL_REDO = "-1";
    public static final String OSS_UPLOAD_MYDB_FILE_CALL_BACK_FAIL_END = "-2";
    public static final String OSS_UPLOAD_MYDB_FILE_CALL_BACK_FAIL_REDO = "-1";
    public static final String OSS_UPLOAD_RETRY_INTERVAL_TIME = "OSS_UPLOAD_RETRY_INTERVAL_TIME";
    public static final long OSS_UPLOAD_RETRY_INTERVAL_TIME_VALUE = 3600000;
    public static final int OSS_UPLOAD_THREAD_DO_NEXT_CONTINUE = 0;
    public static final int OSS_UPLOAD_THREAD_DO_NEXT_RESULT = 1;
    public static final String REUPLOAD_TYPE_OSS_UPLOAD_FILE_CB = "oss_upload_file_cb";
    public static final String REUPLOAD_TYPE_OSS_UPLOAD_MYDB_CALL_CB = "oss_upload_mydbcall_cb";
    public static final String REUPLOAD_TYPE_OSS_UPLOAD_PICTURE_CB = "oss_upload_picture_cb";
    public static final String REUPLOAD_TYPE_OSS_UPLOAD_VIDEO_CB = "oss_upload_video_cb";
    public static final String REUPLOAD_TYPE_OSS_UPLOAD_VOICE_CB = "oss_upload_voice_cb";
    public static final String SP_OSS_ACCESS_INFO = "oss_access_info";
    public static final String SP_OSS_ACCESS_INFO_ACCESS_KEY = "oss_access_info_access_key";
    public static final String SP_OSS_ACCESS_INFO_SECRET_KEY = "oss_access_info_secret_key";
    public static final String SP_OSS_ACCESS_INFO_SECURITY_TOKEN = "oss_access_info_security_token";
    public static final String SP_OSS_ACCESS_INFO_STATUS = "oss_access_info_status";
    public static final String SP_OSS_ACCESS_INFO_STATUS_PREPARED = "SP_OSS_ACCESS_INFO_STATUS_PREPARED";
    public static final String SP_OSS_ACCESS_INFO_STATUS_PREPARING = "SP_OSS_ACCESS_INFO_STATUS_PREPARING";
    public static final String SP_OSS_ACCESS_INFO_STATUS_UNPREPARED = "SP_OSS_ACCESS_INFO_STATUS_UNPREPARED";
    public static final int UPLOAD_FILE_EXIST_CHECK_EXIST = 1;
    public static final int UPLOAD_FILE_EXIST_CHECK_NOT_EXIST = 0;
    public static final int UPLOAD_FILE_EXIST_CHECK_UNKNOWN = 2;
    public static final int YNKE_LOG_CALLER_TYPE_MYDB_CALL = 1;
    public static final int YNKE_LOG_CALLER_TYPE_WEIXIN = 2;
    public static final String YUNKE_BACKEND_FILE_CALL_BACK_CONTENT_TYPE = "application/json;charset=utf-8";

    static MyDBTypeConsts()
    {
        return;
    }

    public MyDBTypeConsts()
    {
        return;
    }

    public static void initObjectName(android.content.Context p2)
    {
        com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_MYDB_CALL = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(com.yunke.whats4b.other.MyDBTypeConsts.OBJECT_NAME_CONFIG_MYDB_CALL, p2, com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_MYDB_CALL);
        com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_PICTURE = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(com.yunke.whats4b.other.MyDBTypeConsts.OBJECT_NAME_CONFIG_PICTURE, p2, com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_PICTURE);
        com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_VIDEO = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(com.yunke.whats4b.other.MyDBTypeConsts.OBJECT_NAME_CONFIG_VIDEO, p2, com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_VIDEO);
        com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_FILE = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(com.yunke.whats4b.other.MyDBTypeConsts.OBJECT_NAME_CONFIG_FILE, p2, com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_FILE);
        return;
    }

    public static boolean isValidSPOSSAccessKeyInfoStatus(String p2)
    {
        int v1 = 0;
        if (!android.text.TextUtils.isEmpty(p2)) {
            if ((p2.equals("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED")) || ((p2.equals("SP_OSS_ACCESS_INFO_STATUS_PREPARING")) || (p2.equals("SP_OSS_ACCESS_INFO_STATUS_PREPARED")))) {
                v1 = 1;
            }
            return v1;
        } else {
            return 0;
        }
    }
}
