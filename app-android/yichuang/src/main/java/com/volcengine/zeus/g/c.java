package com.volcengine.zeus.g;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import f.a0.a.p.e;
import f.a0.a.p.l;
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
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

@RequiresApi(api = 21)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a extends Exception {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b {
        public final List<X509Certificate> a;
        public final List<Integer> b;

        public b(List<X509Certificate> list, List<Integer> list2) {
            this.a = list;
            this.b = list2;
        }
    }

    /* renamed from: com.volcengine.zeus.g.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class C0000c {
        public final X509Certificate[] a;
        public final b b;
        public byte[] c;

        public C0000c(X509Certificate[] x509CertificateArr, b bVar) {
            this.a = x509CertificateArr;
            this.b = bVar;
        }
    }

    public static b a(ByteBuffer byteBuffer, CertificateFactory certificateFactory) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        try {
            byteBuffer.getInt();
            HashSet hashSet = new HashSet();
            int i3 = -1;
            p pVar = null;
            while (byteBuffer.hasRemaining()) {
                i2++;
                ByteBuffer c = e.c(byteBuffer);
                ByteBuffer c2 = e.c(c);
                int i4 = c.getInt();
                int i5 = c.getInt();
                byte[] m2 = e.m(c);
                if (pVar != null) {
                    Pair<String, ? extends AlgorithmParameterSpec> o2 = e.o(i3);
                    PublicKey publicKey = pVar.getPublicKey();
                    Signature signature = Signature.getInstance((String) o2.first);
                    signature.initVerify(publicKey);
                    Object obj = o2.second;
                    if (obj != null) {
                        signature.setParameter((AlgorithmParameterSpec) obj);
                    }
                    signature.update(c2);
                    if (!signature.verify(m2)) {
                        throw new SecurityException("Unable to verify signature of certificate #" + i2 + " using " + ((String) o2.first) + " when verifying Proof-of-rotation record");
                    }
                }
                c2.rewind();
                byte[] m3 = e.m(c2);
                int i6 = c2.getInt();
                if (pVar != null && i3 != i6) {
                    throw new SecurityException("Signing algorithm ID mismatch for certificate #" + i2 + " when verifying Proof-of-rotation record");
                }
                pVar = new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(m3)), m3);
                if (!hashSet.contains(pVar)) {
                    hashSet.add(pVar);
                    arrayList.add(pVar);
                    arrayList2.add(Integer.valueOf(i4));
                    i3 = i5;
                } else {
                    throw new SecurityException("Encountered duplicate entries in Proof-of-rotation record at certificate #" + i2 + ".  All signing certificates should be unique");
                }
            }
            return new b(arrayList, arrayList2);
        } catch (IOException e) {
            e = e;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (BufferUnderflowException e2) {
            e = e2;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (InvalidKeyException e4) {
            e = e4;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (SignatureException e6) {
            e = e6;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (CertificateException e7) {
            throw new SecurityException("Failed to decode certificate #0 when verifying Proof-of-rotation record", e7);
        }
    }

    public static C0000c b(RandomAccessFile randomAccessFile, l lVar) {
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer c = e.c(lVar.a);
                int i2 = 0;
                C0000c c0000c = null;
                while (c.hasRemaining()) {
                    try {
                        c0000c = d(e.c(c), arrayMap, certificateFactory);
                        i2++;
                    } catch (a unused) {
                    } catch (IOException e) {
                        e = e;
                        throw new SecurityException("Failed to parse/verify signer #" + i2 + " block", e);
                    } catch (SecurityException e2) {
                        e = e2;
                        throw new SecurityException("Failed to parse/verify signer #" + i2 + " block", e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        throw new SecurityException("Failed to parse/verify signer #" + i2 + " block", e);
                    }
                }
                if (i2 <= 0 || c0000c == null) {
                    throw new SecurityException("No signers found");
                }
                if (i2 == 1) {
                    if (!arrayMap.isEmpty()) {
                        e.h(arrayMap, randomAccessFile, lVar);
                        if (arrayMap.containsKey(3)) {
                            c0000c.c = e.i((byte[]) arrayMap.get(3), randomAccessFile.length(), lVar);
                        }
                        return c0000c;
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    public static C0000c c(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) {
        X509Certificate[] x509CertificateArr = (X509Certificate[]) list.toArray(new X509Certificate[list.size()]);
        b bVar = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer c = e.c(byteBuffer);
            if (c.remaining() >= 4) {
                if (c.getInt() == 1000370060) {
                    if (bVar == null) {
                        bVar = a(c, certificateFactory);
                        try {
                            if (bVar.a.size() > 0) {
                                if (!Arrays.equals(bVar.a.get(r1.size() - 1).getEncoded(), x509CertificateArr[0].getEncoded())) {
                                    throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                                }
                            } else {
                                continue;
                            }
                        } catch (CertificateEncodingException e) {
                            throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                        }
                    } else {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + c.remaining());
            }
        }
        return new C0000c(x509CertificateArr, bVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0058. Please report as an issue. */
    public static C0000c d(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) {
        ByteBuffer c = e.c(byteBuffer);
        int i2 = byteBuffer.getInt();
        int i3 = byteBuffer.getInt();
        ByteBuffer c2 = e.c(byteBuffer);
        byte[] m2 = e.m(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i4 = -1;
        int i5 = 0;
        byte[] bArr = null;
        while (true) {
            int i6 = 8;
            boolean z = true;
            if (!c2.hasRemaining()) {
                if (i4 == -1) {
                    if (i5 == 0) {
                        throw new SecurityException("No signatures found");
                    }
                    throw new SecurityException("No supported signatures found");
                }
                String n2 = e.n(i4);
                Pair<String, ? extends AlgorithmParameterSpec> o2 = e.o(i4);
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
                    if (signature.verify(bArr)) {
                        c.clear();
                        ByteBuffer c3 = e.c(c);
                        ArrayList arrayList2 = new ArrayList();
                        byte[] bArr2 = null;
                        int i7 = 0;
                        while (c3.hasRemaining()) {
                            i7++;
                            try {
                                ByteBuffer c4 = e.c(c3);
                                if (c4.remaining() >= i6) {
                                    int i8 = c4.getInt();
                                    arrayList2.add(Integer.valueOf(i8));
                                    if (i8 == i4) {
                                        bArr2 = e.m(c4);
                                    }
                                    i6 = 8;
                                } else {
                                    throw new IOException("Record too short");
                                }
                            } catch (IOException | BufferUnderflowException e) {
                                throw new IOException("Failed to parse digest record #".concat(String.valueOf(i7)), e);
                            }
                        }
                        if (arrayList.equals(arrayList2)) {
                            int a2 = e.a(i4);
                            byte[] put = map.put(Integer.valueOf(a2), bArr2);
                            if (put != null && !MessageDigest.isEqual(put, bArr2)) {
                                throw new SecurityException(e.k(a2) + " contents digest does not match the digest specified by a preceding signer");
                            }
                            ByteBuffer c5 = e.c(c);
                            ArrayList arrayList3 = new ArrayList();
                            int i9 = 0;
                            while (c5.hasRemaining()) {
                                i9++;
                                byte[] m3 = e.m(c5);
                                try {
                                    arrayList3.add(new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(m3)), m3));
                                } catch (CertificateException e2) {
                                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i9)), e2);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                if (Arrays.equals(m2, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                    if (c.getInt() == i2) {
                                        if (c.getInt() == i3) {
                                            return c(e.c(c), arrayList3, certificateFactory);
                                        }
                                        throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
                                    }
                                    throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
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
            i5++;
            try {
                ByteBuffer c6 = e.c(c2);
                if (c6.remaining() >= 8) {
                    int i10 = c6.getInt();
                    arrayList.add(Integer.valueOf(i10));
                    if (i10 != 513 && i10 != 514 && i10 != 769 && i10 != 1057 && i10 != 1059 && i10 != 1061) {
                        switch (i10) {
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
                    if (z && (i4 == -1 || e.b(i10, i4) > 0)) {
                        bArr = e.m(c6);
                        i4 = i10;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e4) {
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i5)), e4);
            }
        }
    }
}
