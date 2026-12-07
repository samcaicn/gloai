package com.yunke.lib_common.manage;
public final class FileManage {
    public static final com.yunke.lib_common.manage.FileManage INSTANCE;

    static FileManage()
    {
        com.yunke.lib_common.manage.FileManage.INSTANCE = new com.yunke.lib_common.manage.FileManage();
        return;
    }

    private FileManage()
    {
        return;
    }

    public final boolean checkPermission(android.app.Activity p3)
    {
        p3.getClass();
        if ((af2.m(p3, "android.permission.READ_EXTERNAL_STORAGE") == 0) && (af2.m(p3, "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
            return 1;
        } else {
            af2.e0(p3, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}), 100066);
            return 0;
        }
    }

    public final android.content.Intent openAudio()
    {
        this = new android.content.Intent;
        this("android.intent.action.OPEN_DOCUMENT");
        this.addCategory("android.intent.category.OPENABLE");
        this.setType("audio/*");
        return this;
    }

    public final android.content.Intent openFile()
    {
        this = new android.content.Intent;
        this("android.intent.action.OPEN_DOCUMENT");
        this.addCategory("android.intent.category.OPENABLE");
        this.setType("*/*");
        String v3 = "text/plain";
        this.putExtra("android.intent.extra.MIME_TYPES", new String[] {"application/msword", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}));
        return this;
    }

    public final android.content.Intent openPicture()
    {
        this = new android.content.Intent;
        this("android.intent.action.OPEN_DOCUMENT");
        this.addCategory("android.intent.category.OPENABLE");
        this.setType("image/*");
        return this;
    }
}
