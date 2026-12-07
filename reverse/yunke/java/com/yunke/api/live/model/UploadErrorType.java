package com.yunke.api.live.model;
public final class UploadErrorType {
    public static final com.yunke.api.live.model.UploadErrorType INSTANCE = None;
    public static final String TYPE_COMMON = "platform_unknown_page";
    public static final String TYPE_OPEN_LIVE_ERROR = "open_live";
    public static final String TYPE_OTHER = "others";
    public static final String TYPE_PLATFORM_ERROR = "platform_error";
    public static final String TYPE_PLATFORM_INFO = "platform_info";
    public static final String TYPE_PLATFORM_ROOM_BANNED = "platform_room_banned";
    public static final String TYPE_PLATFORM_WARNING = "platform_warning";
    public static final String TYPE_SCRIPT_ERROR = "script_error";

    static UploadErrorType()
    {
        com.yunke.api.live.model.UploadErrorType.INSTANCE = new com.yunke.api.live.model.UploadErrorType();
        return;
    }

    private UploadErrorType()
    {
        return;
    }
}
