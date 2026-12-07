package com.yunke.module_api.bean;
public final class XiaoouVoiceConst {
    public static final com.yunke.module_api.bean.XiaoouVoiceConst INSTANCE = None;
    public static final String PROVIDER_QWEN = "qwen";
    public static final String PROVIDER_QWEN_AUDIO = "qwen-audio";

    static XiaoouVoiceConst()
    {
        com.yunke.module_api.bean.XiaoouVoiceConst.INSTANCE = new com.yunke.module_api.bean.XiaoouVoiceConst();
        return;
    }

    private XiaoouVoiceConst()
    {
        return;
    }
}
