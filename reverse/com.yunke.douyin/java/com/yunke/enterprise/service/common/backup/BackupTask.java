package com.yunke.enterprise.service.common.backup;
public class BackupTask {
    public final com.yunke.enterprise.service.common.backup.BackupTask$BackUpCallback backCallback;
    public final Runnable backTask;
    public final int mode;
    public final String out;
    public final String pkgName;
    public final int requestId;
    public final String src;

    public BackupTask(String p1, String p2, String p3, int p4, int p5, com.yunke.enterprise.service.common.backup.BackupTask$BackUpCallback p6)
    {
        this.src = p1;
        this.out = p2;
        this.pkgName = p3;
        this.requestId = p4;
        this.mode = p5;
        this.backTask = 0;
        this.backCallback = p6;
        return;
    }

    public BackupTask(String p1, String p2, String p3, int p4, int p5, Runnable p6)
    {
        this.src = p1;
        this.out = p2;
        this.pkgName = p3;
        this.requestId = p4;
        this.mode = p5;
        this.backTask = p6;
        this.backCallback = 0;
        return;
    }

    public void backUp(android.content.Context p7)
    {
        p7 = this.backTask;
        if (p7 == null) {
            com.yunke.enterprise.service.common.backup.BackupTask$BackUpCallback v0 = this.backCallback;
            if (v0 != null) {
                v0.backUp(this.src, this.out, this.pkgName, this.requestId, this.mode);
            }
        } else {
            p7.run();
        }
        return;
    }

    public long getDelayTime()
    {
        long v0_2;
        if (!this.src.endsWith(".db")) {
            v0_2 = 200;
        } else {
            v0_2 = java.util.concurrent.TimeUnit.MINUTES.toMillis(1);
        }
        return v0_2;
    }

    public String md5()
    {
        return com.yunke.enterprise.service.common.YKMd5.MD5(new StringBuilder().append(this.src).append(this.out).append(this.requestId).toString());
    }

    public String toString()
    {
        return new StringBuilder("BackupTask{src=\'").append(this.src).append("\', out=\'").append(this.out).append("\', pkgName=\'").append(this.pkgName).append("\', requestId=").append(this.requestId).append(", mode=").append(this.mode).append(", delayTime=").append(this.getDelayTime()).append(125).toString();
    }
}
