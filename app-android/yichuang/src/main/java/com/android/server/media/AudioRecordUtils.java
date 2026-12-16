package com.android.server.media;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioRecordUtils {
    private static final String AWEME_LITE_PACKAGE_NAME = "com.ss.android.ugc.aweme.lite";
    private static final String AWEME_PACKAGE_NAME = "com.ss.android.ugc.aweme";
    private static final String AWEME_SIGNATURE = "D7:81:1E:C4:16:6F:EA:6C:C7:20:BA:66:69:9D:C8:4B:58:4A:C9:E6:98:66:13:A7:6D:4E:43:D8:CB:E3:2B:27";
    private static final Map<String, String> SIGNATURE_FOR_PACKAGE_NAME = new HashMap<String, String>() { // from class: com.android.server.media.AudioRecordUtils.1
        {
            put(AudioRecordUtils.AWEME_PACKAGE_NAME, AudioRecordUtils.AWEME_SIGNATURE);
            put(AudioRecordUtils.AWEME_LITE_PACKAGE_NAME, AudioRecordUtils.AWEME_SIGNATURE);
        }
    };
    private static final String TAG = "android.media.AudioRecordUtils";

    private AudioRecordUtils() {
    }

    public static boolean checkAppSignature(Context context, String packageName) {
        if (packageName == null) {
            Log.d(TAG, "packageName is null");
            return false;
        }
        Signature[] signatures = getSignaturesByPkgName(context, packageName);
        if (signatures == null) {
            Log.d(TAG, "callerApp has no certs: " + packageName);
            return false;
        }
        SIGNATURE_FOR_PACKAGE_NAME.get(packageName);
        for (Signature signature : signatures) {
            String callerSignature = signatureToSha(signature, "SHA256");
            if (!TextUtils.isEmpty(callerSignature)) {
                Log.d(TAG, "checkAppSignature callerSignature = " + callerSignature);
                if (callerSignature.equals(SIGNATURE_FOR_PACKAGE_NAME.get(packageName))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Signature[] getSignaturesByPkgName(Context context, String packageName) {
        if (context == null || TextUtils.isEmpty(packageName)) {
            Log.d(TAG, "getSignaturesByPkgName: param is invalid");
            return null;
        }
        PackageInfo packageInfo = null;
        PackageManager pm = context.getPackageManager();
        if (pm != null) {
            try {
                packageInfo = pm.getPackageInfoAsUser(packageName, 134217728, ActivityManager.getCurrentUser());
            } catch (Exception e) {
                Log.e(TAG, "getSignaturesByPkgName: " + e);
                return null;
            }
        }
        if (packageInfo == null || packageInfo.signingInfo == null) {
            Log.e(TAG, "getSignaturesByPkgName: signing info not found");
            return null;
        }
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo.hasPastSigningCertificates()) {
            return signingInfo.getSigningCertificateHistory();
        }
        return signingInfo.getApkContentsSigners();
    }

    private static String signatureToSha(Signature signature, String typeStr) {
        if (signature == null) {
            Log.d(TAG, "signature is null!");
            return null;
        }
        CertificateFactory cf = null;
        try {
            cf = CertificateFactory.getInstance("X509");
        } catch (CertificateException e) {
            Log.e(TAG, "CertificateException : " + e.getMessage());
        }
        if (cf == null) {
            Log.d(TAG, "CertificateFactory is null!");
            return null;
        }
        byte[] cert = signature.toByteArray();
        X509Certificate certX509 = null;
        try {
            certX509 = (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(cert));
        } catch (CertificateException e2) {
            Log.e(TAG, "signatureToSha X509Certificate CertificateException : " + e2.getMessage());
        }
        try {
            MessageDigest md = MessageDigest.getInstance(typeStr);
            if (certX509 == null || md == null) {
                return "";
            }
            byte[] publicKey = md.digest(certX509.getEncoded());
            String hexStr = byte2HexFormatted(publicKey);
            return hexStr;
        } catch (NoSuchAlgorithmException e1) {
            Log.e(TAG, "signatureToSha NoSuchAlgorithmException : " + e1.getMessage());
            return "";
        } catch (CertificateEncodingException e22) {
            Log.e(TAG, "signatureToSha CertificateEncodingException : " + e22.getMessage());
            return "";
        }
    }

    private static String byte2HexFormatted(byte[] arr) {
        if (arr == null || arr.length < 1) {
            return "";
        }
        int len = arr.length;
        StringBuilder str = new StringBuilder(len * 2);
        for (int i = 0; i < len; i++) {
            String hexStr = Integer.toHexString(arr[i]);
            StringBuilder sb = new StringBuilder(hexStr);
            if (!TextUtils.isEmpty(hexStr)) {
                int hexStrLen = hexStr.length();
                if (hexStrLen == 1) {
                    hexStr = sb.insert(0, "0").toString();
                }
                if (hexStrLen > 2) {
                    hexStr = hexStr.substring(hexStrLen - 2, hexStrLen);
                }
                str.append(hexStr.toUpperCase(Locale.US));
                if (i < len - 1) {
                    str.append(':');
                }
            }
        }
        return str.toString();
    }
}
