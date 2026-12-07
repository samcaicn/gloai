package com.yunke.util;
 class YunkeUtilNameConst {
    static final android.net.Uri PHONE_MODEL = None;
    static final String SERVER_URL_CONFIG = "SERVER_URL_CONFIG";
    static final String YUNKE_LOG_PATH = "YUNKE_LOG_PATH";
    static final String YUNKE_LOG_PATH_DEF = "yunke_log_encrypt/";

    static YunkeUtilNameConst()
    {
        com.yunke.util.YunkeUtilNameConst.PHONE_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config");
        return;
    }

    YunkeUtilNameConst()
    {
        return;
    }
}
