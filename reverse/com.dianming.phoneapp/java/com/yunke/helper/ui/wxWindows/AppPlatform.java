package com.yunke.helper.ui.wxWindows;
public final class AppPlatform {
    public static final com.yunke.helper.ui.wxWindows.AppPlatform a = None;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final String f = "wechat";
    public static final String g = "douyin";
    public static final String h = "xhs";
    public static final String i = "qiwei";
    public static final int j;

    static AppPlatform()
    {
        com.yunke.helper.ui.wxWindows.AppPlatform.a = new com.yunke.helper.ui.wxWindows.AppPlatform();
        return;
    }

    private AppPlatform()
    {
        return;
    }

    public final String a(int p2)
    {
        if (p2 == null) {
            return "wechat";
        } else {
            if (p2 == 1) {
                return "douyin";
            } else {
                if (p2 == 2) {
                    return "xhs";
                } else {
                    if (p2 == 3) {
                        return "qiwei";
                    } else {
                        return "";
                    }
                }
            }
        }
    }
}
