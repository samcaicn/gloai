package com.android.internal.telephony.configupdate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public abstract class ConfigParser<T> {
    public static final int VERSION_UNKNOWN = -1;
    protected T mConfig;
    protected int mVersion = -1;

    @Nullable
    public byte[] getData(String str) {
        return null;
    }

    protected abstract void parseData(@Nullable byte[] bArr);

    public ConfigParser(@Nullable byte[] bArr) {
        parseData(bArr);
    }

    public ConfigParser(@NonNull InputStream inputStream) throws IOException {
        parseData(inputStream.readAllBytes());
    }

    public ConfigParser(@NonNull File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            parseData(fileInputStream.readAllBytes());
            fileInputStream.close();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public int getVersion() {
        return this.mVersion;
    }

    @Nullable
    public T getConfig() {
        return this.mConfig;
    }
}
