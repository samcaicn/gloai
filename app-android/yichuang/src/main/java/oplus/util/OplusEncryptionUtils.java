package oplus.util;

import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusEncryptionUtils {
    private static final int SMAXSIZE = 200;
    private static final String TAG = "OplusEncryptionUtils";
    private static final char[] HEX_ARRAY = "0123456789abcdef".toCharArray();
    private static LruCache<String, String> sPackageNameEncryptionMap = new LruCache<>(200);

    public static String getPackageNameHash(String packageName) {
        byte[] hashVersion;
        if (packageName == null || "".equals(packageName)) {
            return packageName;
        }
        String androidVersion = SystemProperties.get("ro.build.version.release", "null");
        String targetHash = sPackageNameEncryptionMap.get(packageName);
        if (!TextUtils.isEmpty(targetHash)) {
            return targetHash;
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            if (digest != null && (hashVersion = digest.digest(androidVersion.getBytes(StandardCharsets.UTF_8))) != null && hashVersion.length > 0) {
                String versionStrHash = bytesToHex(hashVersion);
                String packageNameToDigest = packageName + versionStrHash;
                byte[] hash = digest.digest(packageNameToDigest.getBytes(StandardCharsets.UTF_8));
                if (hash != null && hash.length > 0) {
                    String targetHash2 = bytesToHex(hash);
                    sPackageNameEncryptionMap.put(packageName, targetHash2);
                    return targetHash2;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "CatchException getHashPackageName():" + e.toString());
        }
        return "";
    }

    private static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 255;
            hexChars[j * 2] = HEX_ARRAY[v >>> 4];
            hexChars[(j * 2) + 1] = HEX_ARRAY[v & 15];
        }
        return new String(hexChars);
    }
}
