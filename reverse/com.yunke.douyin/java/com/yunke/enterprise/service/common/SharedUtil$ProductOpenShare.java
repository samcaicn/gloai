package com.yunke.enterprise.service.common;
public interface SharedUtil$ProductOpenShare {
    public static final String keyConfig = "key_config";
    public static final String keyNotification = "key_notification";
    public static final android.content.SharedPreferences pre = None;
    public static final String shareName = "name_product_open_config";

    static SharedUtil$ProductOpenShare()
    {
        com.yunke.enterprise.service.common.SharedUtil$ProductOpenShare.pre = ((android.content.SharedPreferences) com.yunke.enterprise.service.common.SharedUtil.-$$Nest$sfgetsProductOpenPreferences().get());
        return;
    }
}
