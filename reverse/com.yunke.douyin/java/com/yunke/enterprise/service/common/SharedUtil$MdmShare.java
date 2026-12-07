package com.yunke.enterprise.service.common;
public interface SharedUtil$MdmShare {
    public static final String keyDefaultInputMethod = "key_defaultInputMethod";
    public static final android.content.SharedPreferences pre = None;
    public static final String shareName = "name_mdm_share_config";

    static SharedUtil$MdmShare()
    {
        com.yunke.enterprise.service.common.SharedUtil$MdmShare.pre = ((android.content.SharedPreferences) com.yunke.enterprise.service.common.SharedUtil.-$$Nest$sfgetsMdmPreferences().get());
        return;
    }
}
