package com.bytedance.android.sodecompress.utils;

import com.bytedance.android.sodecompress.constant.MagicNumber;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MagicNumberUtils {
    private static final byte[] MAGIC_NUMBER_XZ = {-3, 55, 122, 88, 90, 0};
    private static final byte[] MAGIC_NUMBER_ZSTD = {40, -75, 47, -3};
    private static final byte[] MAGIC_NUMBER_ELF = {Byte.MAX_VALUE, 69, 76, 70};

    public static String readMagicNumber(File file) throws IOException {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readMagicNumber = readMagicNumber(fileInputStream);
            fileInputStream.close();
            return readMagicNumber;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    public static String readMagicNumber(InputStream inputStream) {
        byte[] bArr = new byte[6];
        try {
            inputStream.read(bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (arrayEquals(MAGIC_NUMBER_XZ, bArr, 0, 0, 6)) {
            return MagicNumber.XZ;
        }
        if (arrayEquals(MAGIC_NUMBER_ZSTD, bArr, 0, 0, 4)) {
            return MagicNumber.ZSTD;
        }
        if (arrayEquals(MAGIC_NUMBER_ELF, bArr, 0, 0, 4)) {
            return MagicNumber.ELF;
        }
        return String.valueOf(bArr);
    }

    public static boolean arrayEquals(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        if (bArr == null) {
            return bArr2 == null;
        }
        if (bArr2 == null) {
            return bArr == null;
        }
        if (i + i3 > bArr.length || i2 + i3 > bArr2.length) {
            throw new IndexOutOfBoundsException("it seems compare will reach bounds of the array!");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
