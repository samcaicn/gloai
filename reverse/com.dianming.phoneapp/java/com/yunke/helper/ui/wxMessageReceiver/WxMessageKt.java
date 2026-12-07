package com.yunke.helper.ui.wxMessageReceiver;
public final class WxMessageKt {
    public static final String WX_MSG_TYPE_IMAGE_REFER = "3";
    public static final String WX_MSG_TYPE_REFER = "822083633";

    public static final String toWxMessageTypeLabel(int p2)
    {
        if (p2 == 1) {
            return "文本";
        } else {
            if (p2 == 3) {
                return "图片";
            } else {
                if (p2 != 34) {
                    if (p2 == 43) {
                        return "视频";
                    } else {
                        if (p2 == 47) {
                            return "表情";
                        } else {
                            if (p2 == 57) {
                                return "引用消息";
                            } else {
                                if (p2 != 64) {
                                    if (p2 == 1090519089) {
                                        return "文件";
                                    } else {
                                        if (p2 == 49) {
                                            return "链接/卡片";
                                        } else {
                                            if (p2 != 50) {
                                                StringBuilder v0_9 = new StringBuilder();
                                                v0_9.append("未知(");
                                                v0_9.append(p2);
                                                v0_9.append(")");
                                                return v0_9.toString();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return "语音";
            }
        }
    }
}
