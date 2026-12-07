package com.yunke.common.net.entity;
public final class TaskChineseNameModel {
    public static final String AI_TIKTOK_CITY_EXTENSION_GUEST_STR_CHINESE = "同城运营";
    public static final String AI_TIKTOK_EXTENSION_GUEST_STR_CHINESE = "抖音运营";
    public static final String AI_TIKTOK_VIDEO_COMMENT_STR_CHINESE = "抖音评论互动";
    public static final String AI_TIKTOK_XF_EXTENSION_GUEST_STR_CHINESE = "AI账号运营";
    public static final String AI_WECHAT_VIDEO_COMMENT_STR_CHINESE = "视频号互动";
    public static final String AI_XHS_EXTENSION_GUEST_STR_CHINESE = "小红书运营";
    public static final String AI_XHS_VIDEO_COMMENT_STR_CHINESE = "小红书评论互动";
    public static final com.yunke.common.net.entity.TaskChineseNameModel INSTANCE = None;
    public static final String NEW_XHS_EXTENSION_GUEST_STR_CHINESE = "(新)小红书运营";

    static TaskChineseNameModel()
    {
        com.yunke.common.net.entity.TaskChineseNameModel.INSTANCE = new com.yunke.common.net.entity.TaskChineseNameModel();
        return;
    }

    private TaskChineseNameModel()
    {
        return;
    }
}
