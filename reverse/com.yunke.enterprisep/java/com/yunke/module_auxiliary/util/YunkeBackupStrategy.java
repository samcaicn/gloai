package com.yunke.module_auxiliary.util;
public class YunkeBackupStrategy implements com.elvishew.xlog.printer.file.backup.BackupStrategy {
    private final long maxSize;

    public YunkeBackupStrategy(long p1)
    {
        this.maxSize = p1;
        return;
    }

    public boolean shouldBackup(java.io.File p5)
    {
        int v5_2;
        if (p5.length() <= this.maxSize) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        return v5_2;
    }
}
