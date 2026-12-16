package com.baidu.tiny.yu.UD.ab;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b extends a implements Closeable {
    private final ZipFile b;

    public b(File file) throws IOException {
        this.b = new ZipFile(file);
    }

    @Override // com.baidu.tiny.yu.UD.ab.a
    public byte[] a(String str) throws IOException {
        ZipEntry entry = this.b.getEntry(str);
        if (entry == null) {
            return null;
        }
        return a(this.b.getInputStream(entry));
    }

    @Override // com.baidu.tiny.yu.UD.ab.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.b.close();
    }

    public b(String str) throws IOException {
        this(new File(str));
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        try {
            byte[] bArr = new byte[8192];
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                byteArrayOutputStream2.close();
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
            }
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }
}
