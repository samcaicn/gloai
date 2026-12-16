package com.android.internal.telephony;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PackageBasedTokenUtil {
    private static final Charset CHARSET_UTF_8 = Charset.forName("UTF-8");

    public static String generateToken(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        String generatePackageBasedToken = generatePackageBasedToken(packageManager, str);
        Iterator<PackageInfo> it = packageManager.getInstalledPackages(128).iterator();
        while (it.hasNext()) {
            String str2 = it.next().packageName;
            if (!str.equals(str2) && generatePackageBasedToken.equals(generatePackageBasedToken(packageManager, str2))) {
                Log.e("PackageBasedTokenUtil", "token collides with other installed app.");
                generatePackageBasedToken = null;
            }
        }
        return generatePackageBasedToken;
    }

    private static String generatePackageBasedToken(PackageManager packageManager, String str) {
        try {
            Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
            if (signatureArr == null) {
                Log.e("PackageBasedTokenUtil", "The certificates is missing.");
                return null;
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Charset charset = CHARSET_UTF_8;
                messageDigest.update(str.getBytes(charset));
                messageDigest.update(" ".getBytes(charset));
                for (Signature signature : signatureArr) {
                    messageDigest.update(signature.toCharsString().getBytes(CHARSET_UTF_8));
                }
                return Base64.encodeToString(Arrays.copyOf(messageDigest.digest(), 9), 3).substring(0, 11);
            } catch (NoSuchAlgorithmException e) {
                Log.e("PackageBasedTokenUtil", "NoSuchAlgorithmException" + e);
                return null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("PackageBasedTokenUtil", "Failed to find package with package name: " + str);
            return null;
        }
    }
}
