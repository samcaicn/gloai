package com.motion.core.utils;

import android.hardware.fingerprint.FingerprintManagerExtImpl;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FormatUtils {
    public static final int IMAGE_TYPE_HEIF = 2;
    public static final int IMAGE_TYPE_JPEG = 1;
    public static final int IMAGE_TYPE_UNKNOWN = 0;
    private static final int SIGNATURE_CHECK_SIZE = 100;
    private static final String TAG = "FormatUtils";
    private static final byte[] JPEG_SIGNATURE = {-1, -40, -1};
    private static final byte[] HEIF_TYPE_FTYP = {102, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_REDUNDANT_AIDL, 121, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_SLOW_AIDL};
    private static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    private static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};
    private static final byte[] HEIF_BRAND_AVIF = {97, 118, 105, 102};
    private static final byte[] HEIF_BRAND_AVIS = {97, 118, 105, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_PARTIAL_AIDL};

    private static boolean isJpegFormat(byte[] signatureCheckBytes) throws IOException {
        for (int i = 0; i < JPEG_SIGNATURE.length; i++) {
            if (signatureCheckBytes[i] != JPEG_SIGNATURE[i]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isHeifFormat(byte[] signatureCheckBytes) throws IOException {
        try {
            ByteOrderedDataInputStream signatureInputStream = new ByteOrderedDataInputStream(signatureCheckBytes);
            try {
                long chunkSize = signatureInputStream.readInt();
                byte[] chunkType = new byte[4];
                int len = signatureInputStream.read(chunkType);
                if (len == -1) {
                    signatureInputStream.close();
                    return false;
                }
                if (!Arrays.equals(chunkType, HEIF_TYPE_FTYP)) {
                    signatureInputStream.close();
                    return false;
                }
                long chunkDataOffset = 8;
                if (chunkSize == 1) {
                    chunkSize = signatureInputStream.readLong();
                    if (chunkSize < 16) {
                        signatureInputStream.close();
                        return false;
                    }
                    chunkDataOffset = 8 + 8;
                }
                if (chunkSize > signatureCheckBytes.length) {
                    chunkSize = signatureCheckBytes.length;
                }
                long chunkDataSize = chunkSize - chunkDataOffset;
                if (chunkDataSize < 8) {
                    signatureInputStream.close();
                    return false;
                }
                byte[] brand = new byte[4];
                boolean isMif1 = false;
                boolean isHeic = false;
                boolean isAvif = false;
                for (long i = 0; i < chunkDataSize / 4; i++) {
                    if (signatureInputStream.read(brand) != brand.length) {
                        signatureInputStream.close();
                        return false;
                    }
                    if (i != 1) {
                        if (Arrays.equals(brand, HEIF_BRAND_MIF1)) {
                            isMif1 = true;
                        } else if (Arrays.equals(brand, HEIF_BRAND_HEIC)) {
                            isHeic = true;
                        } else if (Arrays.equals(brand, HEIF_BRAND_AVIF) || Arrays.equals(brand, HEIF_BRAND_AVIS)) {
                            isAvif = true;
                        }
                        if (isMif1 && (isHeic || isAvif)) {
                            signatureInputStream.close();
                            return true;
                        }
                    }
                }
                signatureInputStream.close();
                return false;
            } finally {
            }
        } catch (Exception e) {
            Log.d(TAG, "Exception parsing HEIF file type box." + e.getMessage());
            return false;
        }
    }

    public static int getMimeType(String path) {
        BufferedInputStream in;
        byte[] signatureCheckBytes;
        int len;
        try {
            in = new BufferedInputStream(Files.newInputStream(Paths.get(path, new String[0]), new OpenOption[0]), 100);
            try {
                in.mark(100);
                signatureCheckBytes = new byte[100];
                len = in.read(signatureCheckBytes);
            } finally {
            }
        } catch (Exception e) {
            Log.e(TAG, "getMimeType: fail " + e.getMessage());
        }
        if (len == -1) {
            in.close();
            return 0;
        }
        in.reset();
        if (isJpegFormat(signatureCheckBytes)) {
            in.close();
            return 1;
        }
        if (isHeifFormat(signatureCheckBytes)) {
            in.close();
            return 2;
        }
        in.close();
        return 0;
    }
}
