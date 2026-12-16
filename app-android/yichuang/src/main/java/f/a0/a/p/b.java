package f.a0.a.p;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.volcengine.zeus.g.p;
import io.netty.handler.codec.compression.Bzip2Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

@RequiresApi(api = 21)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final X509Certificate[][] a;

        public a(X509Certificate[][] x509CertificateArr, byte[] bArr) {
            this.a = x509CertificateArr;
        }
    }

    public static a a(RandomAccessFile randomAccessFile, l lVar) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer c = e.c(lVar.a);
                int i2 = 0;
                while (c.hasRemaining()) {
                    i2++;
                    try {
                        arrayList.add(c(e.c(c), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i2 + " block", e);
                    }
                }
                if (i2 > 0) {
                    if (!arrayMap.isEmpty()) {
                        e.h(arrayMap, randomAccessFile, lVar);
                        return new a((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()]), arrayMap.containsKey(3) ? e.i((byte[]) arrayMap.get(3), randomAccessFile.length(), lVar) : null);
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    public static void b(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining()) {
            ByteBuffer c = e.c(byteBuffer);
            if (c.remaining() >= 4) {
                if (c.getInt() == -1091571699) {
                    if (c.remaining() >= 4) {
                        if (c.getInt() == 3) {
                            throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                        }
                    } else {
                        throw new IOException("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found " + c.remaining());
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + c.remaining());
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x004f. Please report as an issue. */
    public static X509Certificate[] c(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) {
        ByteBuffer c = e.c(byteBuffer);
        ByteBuffer c2 = e.c(byteBuffer);
        byte[] m2 = e.m(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (!c2.hasRemaining()) {
                if (i2 == -1) {
                    if (i3 == 0) {
                        throw new SecurityException("No signatures found");
                    }
                    throw new SecurityException("No supported signatures found");
                }
                String n2 = e.n(i2);
                Pair<String, ? extends AlgorithmParameterSpec> o2 = e.o(i2);
                String str = (String) o2.first;
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) o2.second;
                try {
                    PublicKey generatePublic = KeyFactory.getInstance(n2).generatePublic(new X509EncodedKeySpec(m2));
                    Signature signature = Signature.getInstance(str);
                    signature.initVerify(generatePublic);
                    if (algorithmParameterSpec != null) {
                        signature.setParameter(algorithmParameterSpec);
                    }
                    signature.update(c);
                    if (signature.verify(bArr2)) {
                        c.clear();
                        ByteBuffer c3 = e.c(c);
                        ArrayList arrayList2 = new ArrayList();
                        int i4 = 0;
                        while (c3.hasRemaining()) {
                            i4++;
                            try {
                                ByteBuffer c4 = e.c(c3);
                                if (c4.remaining() >= 8) {
                                    int i5 = c4.getInt();
                                    arrayList2.add(Integer.valueOf(i5));
                                    if (i5 == i2) {
                                        bArr = e.m(c4);
                                    }
                                } else {
                                    throw new IOException("Record too short");
                                }
                            } catch (IOException | BufferUnderflowException e) {
                                throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e);
                            }
                        }
                        if (arrayList.equals(arrayList2)) {
                            int a2 = e.a(i2);
                            byte[] put = map.put(Integer.valueOf(a2), bArr);
                            if (put != null && !MessageDigest.isEqual(put, bArr)) {
                                throw new SecurityException(e.k(a2) + " contents digest does not match the digest specified by a preceding signer");
                            }
                            ByteBuffer c5 = e.c(c);
                            ArrayList arrayList3 = new ArrayList();
                            int i6 = 0;
                            while (c5.hasRemaining()) {
                                i6++;
                                byte[] m3 = e.m(c5);
                                try {
                                    arrayList3.add(new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(m3)), m3));
                                } catch (CertificateException e2) {
                                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i6)), e2);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                if (Arrays.equals(m2, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                    b(e.c(c));
                                    return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                                }
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                            throw new SecurityException("No certificates listed");
                        }
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                    throw new SecurityException(str + " signature did not verify");
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e3) {
                    throw new SecurityException("Failed to verify " + str + " signature", e3);
                }
            }
            i3++;
            try {
                ByteBuffer c6 = e.c(c2);
                if (c6.remaining() >= 8) {
                    int i7 = c6.getInt();
                    arrayList.add(Integer.valueOf(i7));
                    if (i7 != 513 && i7 != 514 && i7 != 769 && i7 != 1057 && i7 != 1059 && i7 != 1061) {
                        switch (i7) {
                            case 257:
                            case Bzip2Constants.HUFFMAN_MAX_ALPHABET_SIZE /* 258 */:
                            case 259:
                            case 260:
                                break;
                            default:
                                z = false;
                                break;
                        }
                    }
                    if (z && (i2 == -1 || e.b(i7, i2) > 0)) {
                        bArr2 = e.m(c6);
                        i2 = i7;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e4) {
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i3)), e4);
            }
        }
    }
}
