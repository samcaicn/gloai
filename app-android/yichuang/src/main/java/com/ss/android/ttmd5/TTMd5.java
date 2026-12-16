package com.ss.android.ttmd5;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTMd5 {
    private static final int DEFAULT_SAMPLE_COUNT = 9;
    private static final int DEFAULT_SAMPLE_SIZE = 8192;
    private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String PROTOCOL = "ttmd5";
    private static final String TAG = "TTMd5";
    private static final int VERSION_MAIN = 1;
    private static final int VERSION_SUB = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public @interface CHECK_MD5_STATUS {
        public static final int FILE_NOT_EXIST = 5;
        public static final int GET_FILE_MD5_ERROR = 6;
        public static final int MD5_EMPTY = 2;
        public static final int MD5_MATCH = 0;
        public static final int MD5_NOT_MATCH = 1;
        public static final int TTMD5_TAG_PARSER_ERROR = 4;
        public static final int TTMD5_VERSION_NOT_SUPPORT = 3;
        public static final int UNKNOWN_ERROR = 99;
    }

    public static String ttmd5(File file) {
        return ttmd5(file, 9, 8192L);
    }

    public static String ttmd5(File file, int i) {
        return ttmd5(file, i, 8192L);
    }

    public static String ttmd5(File file, int i, long j) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return _ttmd5(file, i, j);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return "";
    }

    public static String md5(File file) {
        return ttmd5(file, -1, -1L);
    }

    public static String ttmd5(IRandomAccess iRandomAccess) {
        return ttmd5((IRandomAccess) ZeusTransformUtils.wrapperContextForParams(iRandomAccess, IRandomAccess.class, "com.byted.broadcast.lite"), 9, 8192L);
    }

    public static String ttmd5(IRandomAccess iRandomAccess, int i) {
        return ttmd5((IRandomAccess) ZeusTransformUtils.wrapperContextForParams(iRandomAccess, IRandomAccess.class, "com.byted.broadcast.lite"), i, 8192L);
    }

    public static String ttmd5(IRandomAccess iRandomAccess, int i, long j) {
        IRandomAccess iRandomAccess2 = (IRandomAccess) ZeusTransformUtils.wrapperContextForParams(iRandomAccess, IRandomAccess.class, "com.byted.broadcast.lite");
        if (iRandomAccess2 == null) {
            return "";
        }
        try {
            return _ttmd5(iRandomAccess2, i, j);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static int checkMd5(String str, File file) {
        return checkMd5(str, file, null);
    }

    public static int checkMd5(String str, File file, IRandomAccess iRandomAccess) {
        String str2;
        IRandomAccess iRandomAccess2 = (IRandomAccess) ZeusTransformUtils.wrapperContextForParams(iRandomAccess, IRandomAccess.class, "com.byted.broadcast.lite");
        if (str == null || str.length() == 0) {
            return 2;
        }
        try {
            if (iRandomAccess2 != null) {
                if (iRandomAccess2.length() <= 0) {
                    try {
                        iRandomAccess2.close();
                    } catch (Throwable unused) {
                    }
                    return 5;
                }
            } else if (file == null || !file.exists()) {
                return 5;
            }
            int i = -1;
            long j = -1;
            try {
                TTMd5Args parserTTMd5Args = parserTTMd5Args(str);
                if (parserTTMd5Args != null) {
                    if (parserTTMd5Args.versionMain > 1) {
                        return 3;
                    }
                    i = parserTTMd5Args.sampleCount;
                    j = parserTTMd5Args.sampleSize;
                }
                TTMd5Args tTMd5Args = null;
                try {
                    if (iRandomAccess2 != null) {
                        str2 = _ttmd5(iRandomAccess2, i, j);
                    } else {
                        str2 = _ttmd5(file, i, j);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    str2 = null;
                }
                if (str2 != null && str2.length() != 0) {
                    if (parserTTMd5Args != null && (parserTTMd5Args.versionMain != 1 || parserTTMd5Args.versionSub != 1)) {
                        if (parserTTMd5Args.realMd5 != null) {
                            try {
                                tTMd5Args = parserTTMd5Args(str2);
                            } catch (Throwable unused2) {
                            }
                            if (tTMd5Args != null && parserTTMd5Args.sampleCount == tTMd5Args.sampleCount && parserTTMd5Args.sampleSize == tTMd5Args.sampleSize && parserTTMd5Args.realMd5.equals(tTMd5Args.realMd5)) {
                                return 0;
                            }
                        }
                    }
                    return str2.equals(str) ? 0 : 1;
                }
                return 6;
            } catch (Throwable unused3) {
                return 4;
            }
        } catch (Throwable unused4) {
            return 99;
        }
    }

    public static int checkMd5(File file, File file2) {
        if (file == null || file2 == null) {
            return 5;
        }
        try {
            if (file.exists() && file2.exists()) {
                if (file == file2) {
                    return 0;
                }
                return _ttmd5(file, 9, 8192L).equals(_ttmd5(file2, 9, 8192L)) ? 0 : 1;
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 99;
        }
    }

    private static String _ttmd5(File file, int i, long j) throws Exception {
        return _ttmd5(new FileRandomAccess(file), i, j);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:5|6|(6:13|14|(3:16|(1:18)|19)|(1:21)|22|(4:31|32|33|34)(3:26|27|28))|38|14|(0)|(0)|22|(1:24)|31|32|33|34) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:6:0x0019, B:10:0x0026, B:14:0x003a, B:16:0x004c, B:18:0x0059, B:21:0x0071, B:22:0x007a, B:31:0x008c), top: B:5:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:6:0x0019, B:10:0x0026, B:14:0x003a, B:16:0x004c, B:18:0x0059, B:21:0x0071, B:22:0x007a, B:31:0x008c), top: B:5:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String _ttmd5(com.ss.android.ttmd5.IRandomAccess r22, int r23, long r24) throws java.lang.Exception {
        /*
            r0 = r23
            java.lang.Class<com.ss.android.ttmd5.IRandomAccess> r1 = com.ss.android.ttmd5.IRandomAccess.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = r22
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            com.ss.android.ttmd5.IRandomAccess r1 = (com.ss.android.ttmd5.IRandomAccess) r1
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r9 = java.security.MessageDigest.getInstance(r2)
            if (r9 != 0) goto L19
            java.lang.String r0 = ""
            return r0
        L19:
            long r10 = r1.length()     // Catch: java.lang.Throwable -> La8
            r12 = 1
            if (r0 <= 0) goto L38
            r2 = 0
            int r4 = (r24 > r2 ? 1 : (r24 == r2 ? 0 : -1))
            if (r4 <= 0) goto L38
            long r2 = (long) r0     // Catch: java.lang.Throwable -> La8
            long r2 = r2 * r24
            r4 = 8
            long r4 = r4 * r10
            r6 = 10
            long r4 = r4 / r6
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L35
            goto L38
        L35:
            r13 = r24
            goto L3a
        L38:
            r13 = r10
            r0 = 1
        L3a:
            r2 = 8192(0x2000, float:1.14794E-41)
            byte[] r15 = new byte[r2]     // Catch: java.lang.Throwable -> La8
            r16 = 0
            r2 = r1
            r3 = r9
            r4 = r15
            r5 = r16
            r7 = r13
            updateSample(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> La8
            r2 = 2
            if (r0 <= r2) goto L6f
            long r2 = (long) r0     // Catch: java.lang.Throwable -> La8
            long r2 = r2 * r13
            long r2 = r10 - r2
            int r7 = r0 + (-1)
            long r4 = (long) r7     // Catch: java.lang.Throwable -> La8
            long r18 = r2 / r4
            r8 = 1
        L57:
            if (r8 >= r7) goto L6f
            long r2 = r13 + r18
            long r16 = r16 + r2
            r2 = r1
            r3 = r9
            r4 = r15
            r5 = r16
            r20 = r7
            r21 = r8
            r7 = r13
            updateSample(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> La8
            int r8 = r21 + 1
            r7 = r20
            goto L57
        L6f:
            if (r0 <= r12) goto L7a
            long r5 = r10 - r13
            r2 = r1
            r3 = r9
            r4 = r15
            r7 = r13
            updateSample(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> La8
        L7a:
            byte[] r2 = r9.digest()     // Catch: java.lang.Throwable -> La8
            java.lang.String r2 = toHexString(r2)     // Catch: java.lang.Throwable -> La8
            if (r0 != r12) goto L8c
            int r3 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r3 != 0) goto L8c
            r1.close()     // Catch: java.lang.Throwable -> L8b
        L8b:
            return r2
        L8c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r3.<init>()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = generateTTMd5Tag(r0, r13)     // Catch: java.lang.Throwable -> La8
            r3.append(r0)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = ";"
            r3.append(r0)     // Catch: java.lang.Throwable -> La8
            r3.append(r2)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> La8
            r1.close()     // Catch: java.lang.Throwable -> La7
        La7:
            return r0
        La8:
            r0 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> Lac
        Lac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttmd5.TTMd5._ttmd5(com.ss.android.ttmd5.IRandomAccess, int, long):java.lang.String");
    }

    private static void updateSample(IRandomAccess iRandomAccess, MessageDigest messageDigest, byte[] bArr, long j, long j2) throws IOException {
        IRandomAccess iRandomAccess2 = (IRandomAccess) ZeusTransformUtils.wrapperContextForParams(iRandomAccess, IRandomAccess.class, "com.byted.broadcast.lite");
        iRandomAccess2.seek(j, j2);
        long j3 = 0;
        while (j3 < j2) {
            int read = iRandomAccess2.read(bArr, 0, (int) Math.min(j2 - j3, bArr.length));
            if (read <= 0) {
                throw new IOException("updateSample unexpected readCount <= 0, readCount = " + read + ", readTotalCount = " + j3 + ", sampleSize = " + j2);
            }
            messageDigest.update(bArr, 0, read);
            j3 += read;
        }
    }

    private static String toHexString(byte[] bArr) {
        Objects.requireNonNull(bArr, "bytes is null");
        int length = bArr.length;
        int i = length * 2;
        char[] cArr = new char[i];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = bArr[i3 + 0] & 255;
            int i5 = i2 + 1;
            char[] cArr2 = HEX_CHARS;
            cArr[i2] = cArr2[i4 >> 4];
            i2 = i5 + 1;
            cArr[i5] = cArr2[i4 & 15];
        }
        return new String(cArr, 0, i);
    }

    private static String generateTTMd5Tag(int i, long j) {
        return "ttmd5:1:1:" + encryptionNum(i) + "g" + encryptionNum(j);
    }

    private static TTMd5Args parserTTMd5Args(String str) throws Exception {
        if (!str.startsWith("ttmd5:")) {
            return null;
        }
        String[] split = str.split(";");
        String[] split2 = split[0].split(":");
        TTMd5Args tTMd5Args = new TTMd5Args();
        tTMd5Args.versionMain = Integer.parseInt(split2[1]);
        if (tTMd5Args.versionMain > 1) {
            return tTMd5Args;
        }
        tTMd5Args.versionSub = Integer.parseInt(split2[2]);
        String[] split3 = split2[3].split("g");
        tTMd5Args.sampleCount = (int) decryptNum(split3[0]);
        tTMd5Args.sampleSize = decryptNum(split3[1]);
        tTMd5Args.realMd5 = split[1];
        return tTMd5Args;
    }

    private static String encryptionNum(long j) {
        return Long.toHexString((j << 4) + 31);
    }

    private static long decryptNum(String str) throws RuntimeException {
        return (Long.parseLong(str, 16) - 31) >> 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class TTMd5Args {
        private String realMd5;
        private int sampleCount;
        private long sampleSize;
        private int versionMain;
        private int versionSub;

        private TTMd5Args() {
        }
    }
}
