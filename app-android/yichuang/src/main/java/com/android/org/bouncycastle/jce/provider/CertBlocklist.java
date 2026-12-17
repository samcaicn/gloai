package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.crypto.ExtendedDigest;
import com.android.org.bouncycastle.crypto.digests.AndroidDigestFactory;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.ByteArrayOutputStream;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.logging.Logger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class CertBlocklist {
    public static final Logger logger = Logger.getLogger(CertBlocklist.class.getName());
    public final Set pubkeyBlocklist;
    public final Set serialBlocklist;

    public CertBlocklist() {
        String str = System.getenv("ANDROID_DATA") + "/misc/keychain/";
        String str2 = str + "pubkey_blacklist.txt";
        this.pubkeyBlocklist = readPublicKeyBlockList(str2);
        this.serialBlocklist = readSerialBlockList(str + "serial_blacklist.txt");
    }

    public static String readFileAsString(String str) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) randomAccessFile.length());
            byte[] bArr = new byte[8192];
            while (true) {
                int read = randomAccessFile.read(bArr);
                if (read == -1) {
                    try {
                        break;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                } else {
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            }
            randomAccessFile.close();
            return byteArrayOutputStream.toString("UTF-8");
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set readPublicKeyBlockList(java.lang.String r12) {
        /*
            java.lang.String r0 = ""
            java.util.HashSet r1 = new java.util.HashSet
            java.lang.String r2 = "410f36363258f30b347d12ce4863e433437806a8"
            byte[] r3 = r2.getBytes()
            java.lang.String r2 = "ba3e7bd38cd7e1e6b9cd4c219962e59d7a2f4e37"
            byte[] r4 = r2.getBytes()
            java.lang.String r2 = "e23b8d105f87710a68d9248050ebefc627be4ca6"
            byte[] r5 = r2.getBytes()
            java.lang.String r2 = "7b2e16bc39bcd72b456e9f055d1de615b74945db"
            byte[] r6 = r2.getBytes()
            java.lang.String r2 = "e8f91200c65cee16e039b9f883841661635f81c5"
            byte[] r7 = r2.getBytes()
            java.lang.String r2 = "0129bcd5b448ae8d2496d1c3e19723919088e152"
            byte[] r8 = r2.getBytes()
            java.lang.String r2 = "5f3ab33d55007054bc5e3e5553cd8d8465d77c61"
            byte[] r9 = r2.getBytes()
            java.lang.String r2 = "783333c9687df63377efceddd82efa9101913e8e"
            byte[] r10 = r2.getBytes()
            java.lang.String r2 = "3ecf4bbbe46096d514bb539bb913d77aa4ef31bf"
            byte[] r11 = r2.getBytes()
            byte[][] r2 = new byte[][]{r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            java.lang.String r12 = readFileAsString(r12)     // Catch: java.io.IOException -> L4a java.io.FileNotFoundException -> L54
            goto L55
        L4a:
            r12 = move-exception
            java.util.logging.Logger r2 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r4 = "Could not read blocklist"
            r2.log(r3, r4, r12)
        L54:
            r12 = r0
        L55:
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = ","
            java.lang.String[] r12 = r12.split(r0)
            int r0 = r12.length
            r2 = 0
        L63:
            if (r2 >= r0) goto Lba
            r3 = r12[r2]
            java.lang.String r3 = r3.trim()
            int r4 = r3.length()
            r5 = 40
            if (r4 == r5) goto L8d
            java.util.logging.Logger r4 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r5 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid pubkey hash length: "
            r6.<init>(r7)
            int r7 = r3.length()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r4.log(r5, r6)
            goto Laa
        L8d:
            java.math.BigInteger r4 = new java.math.BigInteger     // Catch: java.lang.NumberFormatException -> L9c
            r5 = 16
            r4.<init>(r3, r5)     // Catch: java.lang.NumberFormatException -> L9c
            byte[] r3 = r3.getBytes()
            r1.add(r3)
            goto Lb7
        L9c:
            r4 = move-exception
            java.util.logging.Logger r5 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r6 = java.util.logging.Level.WARNING
            java.lang.String r7 = "Could not parse hex value "
            java.lang.String r7 = r7.concat(r3)
            r5.log(r6, r7, r4)
        Laa:
            java.util.logging.Logger r4 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r5 = java.util.logging.Level.WARNING
            java.lang.String r6 = "Tried to blocklist invalid pubkey "
            java.lang.String r3 = r6.concat(r3)
            r4.log(r5, r3)
        Lb7:
            int r2 = r2 + 1
            goto L63
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.CertBlocklist.readPublicKeyBlockList(java.lang.String):java.util.Set");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set readSerialBlockList(java.lang.String r10) {
        /*
            java.lang.String r0 = ""
            java.util.HashSet r1 = new java.util.HashSet
            r2 = 10
            java.math.BigInteger[] r2 = new java.math.BigInteger[r2]
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r4 = "077a59bcd53459601ca6907267a6dd1c"
            r5 = 16
            r3.<init>(r4, r5)
            r4 = 0
            r2[r4] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "047ecbe9fca55f7bd09eae36e10cae1e"
            r3.<init>(r6, r5)
            r6 = 1
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "d8f35f4eb7872b2dab0692e315382fb0"
            r3.<init>(r6, r5)
            r6 = 2
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "b0b7133ed096f9b56fae91c874bd3ac0"
            r3.<init>(r6, r5)
            r6 = 3
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "9239d5348f40d1695a745470e1f23f43"
            r3.<init>(r6, r5)
            r6 = 4
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "e9028b9578e415dc1a710a2b88154447"
            r3.<init>(r6, r5)
            r6 = 5
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "d7558fdaf5f1105bb213282b707729a3"
            r3.<init>(r6, r5)
            r6 = 6
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "f5c86af36162f13a64f54f6dc9587c06"
            r3.<init>(r6, r5)
            r6 = 7
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "392a434f0e07df1f8aa305de34e0c229"
            r3.<init>(r6, r5)
            r6 = 8
            r2[r6] = r3
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String r6 = "3e75ced46b693021218830ae86a82a71"
            r3.<init>(r6, r5)
            r6 = 9
            r2[r6] = r3
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            java.lang.String r10 = readFileAsString(r10)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L86
            goto L87
        L7c:
            r10 = move-exception
            java.util.logging.Logger r2 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r6 = "Could not read blocklist"
            r2.log(r3, r6, r10)
        L86:
            r10 = r0
        L87:
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = ","
            java.lang.String[] r10 = r10.split(r0)
            int r0 = r10.length
        L94:
            if (r4 >= r0) goto Lba
            r2 = r10[r4]
            java.math.BigInteger r3 = new java.math.BigInteger     // Catch: java.lang.NumberFormatException -> La1
            r3.<init>(r2, r5)     // Catch: java.lang.NumberFormatException -> La1
            r1.add(r3)     // Catch: java.lang.NumberFormatException -> La1
            goto Lb7
        La1:
            r3 = move-exception
            java.util.logging.Logger r6 = com.android.org.bouncycastle.jce.provider.CertBlocklist.logger
            java.util.logging.Level r7 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Tried to blocklist invalid serial number "
            r8.<init>(r9)
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            r6.log(r7, r2, r3)
        Lb7:
            int r4 = r4 + 1
            goto L94
        Lba:
            java.util.Set r10 = java.util.Collections.unmodifiableSet(r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.CertBlocklist.readSerialBlockList(java.lang.String):java.util.Set");
    }

    public boolean isPublicKeyBlockListed(PublicKey publicKey) {
        byte[] encoded = publicKey.getEncoded();
        ExtendedDigest sha1 = AndroidDigestFactory.getSHA1();
        sha1.update(encoded, 0, encoded.length);
        byte[] bArr = new byte[sha1.getDigestSize()];
        sha1.doFinal(bArr, 0);
        Iterator it = this.pubkeyBlocklist.iterator();
        while (it.hasNext()) {
            if (Arrays.equals((byte[]) it.next(), Hex.encode(bArr))) {
                return true;
            }
        }
        return false;
    }

    public boolean isSerialNumberBlockListed(BigInteger bigInteger) {
        return this.serialBlocklist.contains(bigInteger);
    }

    public CertBlocklist(String str, String str2) {
        this.pubkeyBlocklist = readPublicKeyBlockList(str);
        this.serialBlocklist = readSerialBlockList(str2);
    }
}
