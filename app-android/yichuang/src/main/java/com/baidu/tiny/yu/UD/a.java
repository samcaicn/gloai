package com.baidu.tiny.yu.UD;

import android.content.Context;
import com.baidu.tiny.Tiny;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private final Context a;
    private FileOutputStream b;
    private FileChannel c;
    private FileLock d;
    private File e;

    public a(Context context, String str) {
        this.a = context;
        try {
            this.e = new File(str);
            this.b = this.a.openFileOutput(str, 0);
            if (this.b != null) {
                this.c = this.b.getChannel();
            }
            if (this.c == null) {
                ab.yu.yu.ab.a.b(Tiny.TAG, "channel is null");
            }
        } catch (Throwable th) {
            ab.yu.yu.ab.a.b(Tiny.TAG, th.getMessage(), th);
        }
    }

    public final synchronized boolean a(int i, int i2) {
        if (this.c == null) {
            return false;
        }
        if (i <= 0) {
            i = 1;
        }
        if (i2 <= 0) {
            i2 = 1;
        }
        for (int i3 = 0; i3 < i; i3 += i2) {
            try {
                try {
                    this.d = this.c.tryLock();
                } catch (Throwable th) {
                    ab.yu.yu.ab.a.b(Tiny.TAG, th.getMessage(), th);
                }
            } catch (IOException e) {
            }
            if (this.d != null) {
                return true;
            }
            Thread.sleep(i2, 0);
        }
        return false;
    }

    public final synchronized void a() {
        FileLock fileLock = this.d;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                ab.yu.yu.ab.a.b(Tiny.TAG, th.getMessage(), th);
            }
        }
        FileChannel fileChannel = this.c;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                ab.yu.yu.ab.a.b(Tiny.TAG, th2.getMessage(), th2);
            }
        }
        FileOutputStream fileOutputStream = this.b;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                ab.yu.yu.ab.a.b(Tiny.TAG, th3.getMessage(), th3);
            }
        }
        File file = this.e;
        if (file != null && file.exists()) {
            this.e.delete();
        }
    }
}
