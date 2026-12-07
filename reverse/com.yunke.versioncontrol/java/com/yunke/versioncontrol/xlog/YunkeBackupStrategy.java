package com.yunke.versioncontrol.xlog;
public class YunkeBackupStrategy implements com.elvishew.xlog.printer.file.backup.BackupStrategy {
    private long maxSize;

    public YunkeBackupStrategy(long p1)
    {
        this.maxSize = p1;
        return;
    }

    public boolean shouldBackup(java.io.File p5)
    {
        if (p5.length() <= this.maxSize) {
            return 0;
        } else {
            return 1;
        }
    }
}
