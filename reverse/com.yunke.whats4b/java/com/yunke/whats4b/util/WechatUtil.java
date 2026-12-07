package com.yunke.whats4b.util;
public class WechatUtil {
    public static final java.io.File SCAN_FILE_DIRECTORY;

    static WechatUtil()
    {
        com.yunke.whats4b.util.WechatUtil.SCAN_FILE_DIRECTORY = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "scan_wechat_yunke");
        return;
    }

    public WechatUtil()
    {
        return;
    }

    public static void startWechatScan(android.content.Context p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
        v0_1.putExtra("LauncherUI.From.Scaner.Shortcut", 1);
        v0_1.setFlags(335544320);
        v0_1.setAction("android.intent.action.VIEW");
        p4.startActivity(v0_1);
        return;
    }
}
