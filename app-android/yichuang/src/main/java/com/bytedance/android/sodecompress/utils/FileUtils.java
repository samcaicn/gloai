package com.bytedance.android.sodecompress.utils;

import com.bytedance.android.sodecompress.constant.Constant;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FileUtils {
    public static void ensureFile(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        file.createNewFile();
    }

    public static long compareFileBytes(File file, File file2) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            compareFileBytes(fileInputStream, file2);
            StreamUtils.safelyCloseStream(fileInputStream);
            return -1L;
        } catch (IOException e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            StreamUtils.safelyCloseStream(fileInputStream2);
            return -1L;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            StreamUtils.safelyCloseStream(fileInputStream2);
            throw th;
        }
    }

    public static long compareFileBytes(InputStream inputStream, File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[Constant.BUFFER_SIZE];
            byte[] bArr2 = new byte[Constant.BUFFER_SIZE];
            long j = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    StreamUtils.safelyCloseStream(fileInputStream);
                    return -1L;
                }
                fileInputStream.read(bArr2, 0, read);
                for (int i = 0; i < read; i++) {
                    j++;
                    if (bArr2[i] != bArr[i]) {
                        StreamUtils.safelyCloseStream(fileInputStream);
                        return j;
                    }
                }
            }
        } catch (IOException e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            StreamUtils.safelyCloseStream(fileInputStream2);
            return -1L;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            StreamUtils.safelyCloseStream(fileInputStream2);
            throw th;
        }
    }

    public static void cleanUpDirAsync(File[] fileArr) {
        if (fileArr == null) {
            return;
        }
        new Thread(new CleanDirRunnable(fileArr)).start();
    }

    public static File[] fileFilter(File[] fileArr, File file) {
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArr) {
            if (file2 == null) {
                arrayList.add(null);
            } else if (!file2.getAbsolutePath().equals(file.getAbsolutePath())) {
                arrayList.add(file2);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }
}
