package com.yunke.aiassistance;
public final class AiAssistanceApp$YunkeBackupStrategy implements com.elvishew.xlog.printer.file.backup.BackupStrategy {
    public static final int $stable;
    private final long maxSize;

    static AiAssistanceApp$YunkeBackupStrategy()
    {
        return;
    }

    public AiAssistanceApp$YunkeBackupStrategy(long p1)
    {
        this.maxSize = p1;
        return;
    }

    public boolean shouldBackup(java.io.File p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "file");
        if (p5.length() < this.maxSize) {
            return 0;
        } else {
            return 1;
        }
    }
}
