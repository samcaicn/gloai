package com.android.ttcjpaysdk.base.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.bdcaijing.tfccsmsdk.Tfcc;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayEncryptUtil {
    private static Tfcc tfcc;

    public static String md5Encrypt(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getEncStringWithTfcc(int[] iArr, String str) {
        Tfcc tfcc2 = new Tfcc();
        tfcc = tfcc2;
        String a2 = tfcc2.a(new String(CJPayBasicUtils.getTfccKey()), str, iArr);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        return a2.replace('+', '-').replace('/', '_').replaceAll("=", "");
    }

    public static String getEncryptData(String str, String str2) {
        String encStringWithTfcc;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int[] iArr = {-1};
        String md5Encrypt = md5Encrypt(md5Encrypt(str));
        if (TextUtils.isEmpty(md5Encrypt) || TextUtils.isEmpty(str2)) {
            return null;
        }
        String encodeToString = Base64.encodeToString((md5Encrypt + str2).getBytes(), 2);
        if (TextUtils.isEmpty(encodeToString) || (encStringWithTfcc = getEncStringWithTfcc(iArr, encodeToString)) == null) {
            return null;
        }
        return encStringWithTfcc;
    }

    public static String getEncryptDataSM(String str) {
        String encStringWithTfcc;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int[] iArr = {-1};
        String encodeToString = Base64.encodeToString(str.getBytes(), 2);
        if (TextUtils.isEmpty(encodeToString) || (encStringWithTfcc = getEncStringWithTfcc(iArr, encodeToString)) == null) {
            return null;
        }
        return encStringWithTfcc;
    }

    public static String getDecryptDataSM(String str) {
        int[] iArr = new int[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String replace = str.replace('-', '+').replace('_', '/');
        Tfcc tfcc2 = tfcc;
        if (tfcc2 != null) {
            return tfcc2.b(new String(CJPayBasicUtils.getTfccKey()), replace, iArr);
        }
        return new Tfcc().b(new String(CJPayBasicUtils.getTfccKey()), replace, iArr);
    }

    public static String getEncryptDataWithoutMd5(String str, String str2) {
        String encStringWithTfcc;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int[] iArr = {-1};
        String encodeToString = Base64.encodeToString((str + str2).getBytes(), 2);
        if (TextUtils.isEmpty(encodeToString) || (encStringWithTfcc = getEncStringWithTfcc(iArr, encodeToString)) == null) {
            return null;
        }
        return encStringWithTfcc;
    }
}
