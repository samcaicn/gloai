package com.bytedance.android.sodecompress.utils;

import com.bytedance.common.utility.StringEncryptUtils;
import com.bytedance.geckox.exception.BytePatchException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Md5Utils {
    public static String getMd5(File file) {
        if (!file.isFile()) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            return getMd5(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("timed: file " + file.getName() + " md5 time is " + (System.currentTimeMillis() - currentTimeMillis));
            return null;
        }
    }

    public static String getMd5Shorty(File file) {
        String md5 = getMd5(file);
        if (md5 != null) {
            return md5.substring(8, 24);
        }
        return null;
    }

    public static String getMd5(InputStream inputStream) {
        byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(StringEncryptUtils.MD5);
                while (true) {
                    int read = inputStream.read(bArr, 0, BytePatchException.ErrorCode.modifySameFile);
                    if (read != -1) {
                        messageDigest.update(bArr, 0, read);
                    } else {
                        try {
                            inputStream.close();
                            return new BigInteger(1, messageDigest.digest()).toString(16);
                        } catch (IOException e) {
                            e.printStackTrace();
                            return null;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            try {
                inputStream.close();
                return null;
            } catch (IOException e4) {
                e4.printStackTrace();
                return null;
            }
        }
    }
}
