package com.bytedance.applog.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.server.Api;
import com.bytedance.d.a_;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EncryptUtils {
    public static final String KEY_EVENT_FILTER = "event_filter";
    private static final String KEY_TT_INFO = "tt_info";
    private final AppLogInstance appLogInstance;
    private static final List<String> logTags = Collections.singletonList("EncryptUtils");
    private static final String KEY_TT_DATA = "tt_data";
    private static final String[] KEYS_PLAINTEXT = {Api.KEY_AID, Api.KEY_APP_VERSION, KEY_TT_DATA, Api.KEY_DEVICE_ID};
    public static final String KEY_AB_VERSION = "ab_version";
    static final String KEY_IID = "iid";
    static final String KEY_DEVICE_PLATFORM = "device_platform";
    public static final String[] KEYS_REPORT_QUERY = {Api.KEY_AID, Api.KEY_VERSION_CODE, KEY_AB_VERSION, KEY_IID, KEY_DEVICE_PLATFORM, Api.KEY_DEVICE_ID};
    public static final String[] KEYS_CONFIG_QUERY = {KEY_TT_DATA, KEY_DEVICE_PLATFORM};

    public EncryptUtils(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    public String encryptUrl(String str) {
        if (TextUtils.isEmpty(str) || !this.appLogInstance.getEncryptAndCompress()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList arrayList = new ArrayList();
        for (String str2 : KEYS_PLAINTEXT) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        buildUpon.appendQueryParameter(KEY_TT_INFO, new String(Base64.encode(transformStrToByte(query), 8)));
        return buildUpon.build().toString();
    }

    public byte[] transformStrToByte(String str) {
        byte[] bArr;
        try {
            bArr = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            this.appLogInstance.getLogger().error(logTags, "get bytes failed", e, new Object[0]);
            bArr = null;
        }
        if (this.appLogInstance.getEncryptAndCompress()) {
            bArr = gzip(bArr);
        }
        return encrypt(bArr);
    }

    public static byte[] gzip(byte[] bArr) {
        if (bArr == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    try {
                        LoggerImpl.global().error(logTags, "gzip write failed", th, new Object[0]);
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        return byteArrayOutputStream.toByteArray();
                    } catch (Throwable th2) {
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] encrypt(byte[] bArr) {
        if (bArr == null) {
            return new byte[0];
        }
        if (this.appLogInstance.getEncryptAndCompress()) {
            a encryptor = this.appLogInstance.getInitConfig() != null ? this.appLogInstance.getInitConfig().getEncryptor() : null;
            if (encryptor != null) {
                bArr = encryptor.a(bArr, bArr.length);
            } else {
                bArr = TTEncryptUtils.encrypt(bArr, bArr.length);
            }
            if (bArr == null) {
                this.appLogInstance.getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes_encrypt);
            }
        }
        return bArr;
    }

    private static String byte2String(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; bArr != null && i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String[] genRandomKeyAndIv() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            SecureRandom secureRandom = new SecureRandom();
            keyGenerator.init(RoomErrorKt.ERROR_CODE_TEEN_MODE, secureRandom);
            byte[] bArr = new byte[8];
            secureRandom.nextBytes(bArr);
            String[] strArr = {byte2String(keyGenerator.generateKey().getEncoded()), byte2String(bArr)};
            if (isValidKeyIv(strArr)) {
                return strArr;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean isValidKeyIv(String[] strArr) {
        return strArr != null && strArr.length == 2 && !TextUtils.isEmpty(strArr[0]) && strArr[0].length() == 32 && !TextUtils.isEmpty(strArr[1]) && strArr[1].length() == 16;
    }

    private static byte[] transStrCharToByte(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) str.charAt(i);
        }
        return bArr;
    }

    public static byte[] decryptAesCbc(byte[] bArr, String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            cipher.init(2, new SecretKeySpec(transStrCharToByte(str), "AES"), new IvParameterSpec(transStrCharToByte(str2)));
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            LoggerImpl.global().error(logTags, "Cannot decrypt aes cbc", th, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r2 == null) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] gzipUncompress(byte[] r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L58
            int r1 = r6.length
            if (r1 > 0) goto L7
            goto L58
        L7:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L48
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L48
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L35
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L35
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
        L1a:
            int r3 = r6.read(r0)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            if (r3 < 0) goto L25
            r4 = 0
            r1.write(r0, r4, r3)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            goto L1a
        L25:
            r6.close()     // Catch: java.io.IOException -> L28
        L28:
            r2.close()     // Catch: java.io.IOException -> L53
            goto L53
        L2c:
            r0 = move-exception
            goto L3b
        L2e:
            r0 = r6
            goto L49
        L30:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L3b
        L35:
            goto L49
        L37:
            r6 = move-exception
            r2 = r0
            r0 = r6
            r6 = r2
        L3b:
            if (r6 == 0) goto L42
            r6.close()     // Catch: java.io.IOException -> L41
            goto L42
        L41:
        L42:
            if (r2 == 0) goto L47
            r2.close()     // Catch: java.io.IOException -> L47
        L47:
            throw r0
        L48:
            r2 = r0
        L49:
            if (r0 == 0) goto L50
            r0.close()     // Catch: java.io.IOException -> L4f
            goto L50
        L4f:
        L50:
            if (r2 == 0) goto L53
            goto L28
        L53:
            byte[] r6 = r1.toByteArray()
            return r6
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.util.EncryptUtils.gzipUncompress(byte[]):byte[]");
    }
}
