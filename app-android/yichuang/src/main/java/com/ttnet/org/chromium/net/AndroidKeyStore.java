package com.ttnet.org.chromium.net;

import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

@JNINamespace("net::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AndroidKeyStore {
    private static final String TAG = "AndroidKeyStore";

    private static byte[] encryptWithPrivateKey(PrivateKey privateKey, String str, byte[] bArr) {
        PrivateKey privateKey2 = (PrivateKey) ZeusTransformUtils.wrapperContextForParams(privateKey, PrivateKey.class, "com.byted.broadcast.lite");
        try {
            Cipher cipher = Cipher.getInstance(str);
            try {
                cipher.init(1, privateKey2);
                return cipher.doFinal(bArr);
            } catch (Exception e2) {
                Log.e(TAG, "Exception while encrypting input with " + str + " and " + privateKey2.getAlgorithm() + " private key (" + privateKey2.getClass().getName() + "): " + e2, new Object[0]);
                return null;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            Log.e(TAG, "Cipher " + str + " not supported: " + e3, new Object[0]);
            return null;
        }
    }

    private static String getPrivateKeyClassName(PrivateKey privateKey) {
        return ((PrivateKey) ZeusTransformUtils.wrapperContextForParams(privateKey, PrivateKey.class, "com.byted.broadcast.lite")).getClass().getName();
    }

    private static boolean privateKeySupportsCipher(PrivateKey privateKey, String str) {
        try {
            Cipher.getInstance(str).init(1, (PrivateKey) ZeusTransformUtils.wrapperContextForParams(privateKey, PrivateKey.class, "com.byted.broadcast.lite"));
            return true;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        } catch (Exception e2) {
            Log.e(TAG, "Exception while checking support for " + str + ": " + e2, new Object[0]);
            return false;
        }
    }

    private static boolean privateKeySupportsSignature(PrivateKey privateKey, String str) {
        try {
            Signature.getInstance(str).initSign((PrivateKey) ZeusTransformUtils.wrapperContextForParams(privateKey, PrivateKey.class, "com.byted.broadcast.lite"));
            return true;
        } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
            return false;
        } catch (Exception e2) {
            Log.e(TAG, "Exception while checking support for " + str + ": " + e2, new Object[0]);
            return false;
        }
    }

    private static byte[] signWithPrivateKey(PrivateKey privateKey, String str, byte[] bArr) {
        PrivateKey privateKey2 = (PrivateKey) ZeusTransformUtils.wrapperContextForParams(privateKey, PrivateKey.class, "com.byted.broadcast.lite");
        try {
            Signature signature = Signature.getInstance(str);
            try {
                signature.initSign(privateKey2);
                signature.update(bArr);
                return signature.sign();
            } catch (Exception e2) {
                Log.e(TAG, "Exception while signing message with " + str + " and " + privateKey2.getAlgorithm() + " private key (" + privateKey2.getClass().getName() + "): " + e2, new Object[0]);
                return null;
            }
        } catch (NoSuchAlgorithmException e3) {
            Log.e(TAG, "Signature algorithm " + str + " not supported: " + e3, new Object[0]);
            return null;
        }
    }
}
