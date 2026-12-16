package com.bytedance.android.livesdkapi.depend.constant;

import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MessageConstants extends CommonConstants {
    public static final String BUNDLE_ALLOW_NETWORK = "allow_network";
    public static final String BUNDLE_ALLOW_PUSH_SERVICE = "allow_push_service";
    public static final String BUNDLE_FROM_DETAIL = "from_detail";
    public static final String BUNDLE_FROM_NOTIFICATION = "from_notification";
    public static final String BUNDLE_FROM_PROFILE = "from_profile";
    public static final String BUNDLE_HTTP_MONITOR_PORT = "http_monitor_port";
    public static final String BUNDLE_LOC = "loc";
    public static final String BUNDLE_NOTIFICATION_SOURCE = "notification_source";
    public static final String BUNDLE_NOTIFY_ENABLE = "notify_enable";
    public static final String BUNDLE_SHUT_PUSH_ON_STOP_SERVICE = "shut_push_on_stop_service";
    public static final String BUNDLE_UNINSTALL_QUESTION_URL = "uninstall_question_url";
    public static final boolean CHECK_FOREGROUND = false;
    public static final boolean DEBUG_NOTIFY = false;
    public static final String KEY_MESSAGE_EXTRA = "message_extra";
    public static final String KEY_MESSAGE_FROM = "message_from";
    public static final String KEY_MESSAGE_OBJ = "message_obj";
    public static final String KEY_MESSAGE_TYPE = "message_type";
    public static final String MESSAGE_ACTION = "com.ss.android.message";
    public static final String MESSAGE_KEY_DATA = "message_data";
    public static String MI_PUSH_APP_ID = null;
    public static String MI_PUSH_APP_KEY = null;
    public static final String MSG_FROM = "msg_from";
    public static final int MSG_FROM_COMMAND = 0;
    public static final int MSG_FROM_MESSAGE = 1;
    public static final String MSG_ID = "msg_id";
    public static final String NOTIFY_ACTION = "com.ss.android.message.action.PUSH_SERVICE";
    public static final String NOTIFY_URI_PREFIX = "ssnotify://";
    public static final int PAGE_ADD_FRIEND = 3;
    public static final int PAGE_FRIEND = 1;
    public static final int PAGE_MYSELF_MESSAGE = 5;
    public static final int PAGE_PROFILE = 4;
    public static final int PAGE_UPDAE = 2;
    public static final String PUSH_SDK_REGISTER_ACTION = "com.ss.android.pushsdk.register";
    public static final String SP_PUSH_SETTING = "push_setting";
    public static final int TYPE_MSG_FROM_NOTIFY = 1;
    public static final int TYPE_MSG_FROM_WINDOW = 2;
    public static final int TYPE_PUSH_STYLE_11 = 11;
    public static final int TYPE_PUSH_STYLE_21 = 21;
    public static final int TYPE_REGISTER_FROM_HEART_BEAT = 4;
    public static final int TYPE_REGISTER_FROM_INIT = 2;
    public static final int TYPE_REGISTER_FROM_RECEIVER = 1;
    public static final int TYPE_REGISTER_FROM_SCHEDULED = 3;
    public static final Set<Integer> TYPE_REGISTER_SET;
    public static final String UMENG_MESSAGE_ACTION = "com.ss.android.umeng.message";
    public static final String UNINSTALL_QUESTION_URL_MD5_SALT = "device_info_url_salt_650fa7";
    public static final String XIAOMI_MESSAGE_ACTION = "com.ss.android.xiaomi.message";
    public static final String NOTIFY_URL = srv("/service/2/app_notify/");
    public static final String PUSH_SERVER_URL = i("/push/get_service_addrs/");
    public static final String CHECK_PARTNERS_URL = i("/promotion/app/lt/");

    static {
        HashSet hashSet = new HashSet();
        TYPE_REGISTER_SET = hashSet;
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(4);
        MI_PUSH_APP_ID = "2882303761517452741";
        MI_PUSH_APP_KEY = "5151745290741";
    }

    public static void setMiPushAppId(String str) {
        MI_PUSH_APP_ID = str;
    }

    public static void setMiPushAppKey(String str) {
        MI_PUSH_APP_KEY = str;
    }
}
