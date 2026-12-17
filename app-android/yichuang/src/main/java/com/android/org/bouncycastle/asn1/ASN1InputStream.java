package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.io.Streams;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1InputStream extends FilterInputStream {
    public final boolean lazyEvaluate;
    public final int limit;
    public final byte[][] tmpBuffers;

    public ASN1InputStream(InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream), false);
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [com.android.org.bouncycastle.asn1.DERT61String, java.lang.Object, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Object, com.android.org.bouncycastle.asn1.ASN1UTCTime, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    public static ASN1Primitive createPrimitiveDERObject(int i, DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) {
        byte b;
        byte b2;
        char c = 0;
        if (i != 10) {
            if (i != 12) {
                if (i != 30) {
                    switch (i) {
                        case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                            return ASN1Boolean.fromOctetString(getBuffer(definiteLengthInputStream, bArr));
                        case ECCurve.COORD_JACOBIAN /* 2 */:
                            return new ASN1Integer(false, definiteLengthInputStream.toByteArray());
                        case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                            int i2 = definiteLengthInputStream._remaining;
                            if (i2 >= 1) {
                                int read = definiteLengthInputStream.read();
                                int i3 = i2 - 1;
                                byte[] bArr2 = new byte[i3];
                                if (i3 != 0) {
                                    if (Streams.readFully(definiteLengthInputStream, bArr2, i3) == i3) {
                                        if (read > 0 && read < 8) {
                                            byte b3 = bArr2[i2 - 2];
                                            if (b3 != ((byte) ((255 << read) & b3))) {
                                                return new ASN1BitString(bArr2, read);
                                            }
                                        }
                                    } else {
                                        throw new EOFException("EOF encountered in middle of BIT STRING");
                                    }
                                }
                                return new ASN1BitString(bArr2, read);
                            }
                            throw new IllegalArgumentException("truncated BIT STRING detected");
                        case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                            return new ASN1OctetString(definiteLengthInputStream.toByteArray());
                        case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                            return DERNull.INSTANCE;
                        case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                            byte[] buffer = getBuffer(definiteLengthInputStream, bArr);
                            ConcurrentMap concurrentMap = ASN1ObjectIdentifier.pool;
                            ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) ((ConcurrentHashMap) ASN1ObjectIdentifier.pool).get(new ASN1ObjectIdentifier.OidHandle(buffer));
                            if (aSN1ObjectIdentifier == null) {
                                return new ASN1ObjectIdentifier(buffer);
                            }
                            return aSN1ObjectIdentifier;
                        default:
                            switch (i) {
                                case 18:
                                    return new DERNumericString(definiteLengthInputStream.toByteArray());
                                case 19:
                                    return new DERPrintableString(definiteLengthInputStream.toByteArray());
                                case 20:
                                    byte[] byteArray = definiteLengthInputStream.toByteArray();
                                    var obj = new Object();
                                    obj.string = Arrays.clone(byteArray);
                                    return obj;
                                case 21:
                                    return new DERVideotexString(definiteLengthInputStream.toByteArray());
                                case 22:
                                    return new DERIA5String(definiteLengthInputStream.toByteArray());
                                case 23:
                                    byte[] byteArray2 = definiteLengthInputStream.toByteArray();
                                    var obj2 = new Object();
                                    if (byteArray2.length >= 2) {
                                        obj2.time = byteArray2;
                                        if (byteArray2.length > 0 && (b = byteArray2[0]) >= 48 && b <= 57 && byteArray2.length > 1 && (b2 = byteArray2[1]) >= 48 && b2 <= 57) {
                                            return obj2;
                                        }
                                        throw new IllegalArgumentException("illegal characters in UTCTime string");
                                    }
                                    throw new IllegalArgumentException("UTCTime string too short");
                                case 24:
                                    return new ASN1GeneralizedTime(definiteLengthInputStream.toByteArray());
                                case 25:
                                    return new DERGraphicString(definiteLengthInputStream.toByteArray());
                                case 26:
                                    return new DERVisibleString(definiteLengthInputStream.toByteArray());
                                case 27:
                                    return new DERGeneralString(definiteLengthInputStream.toByteArray());
                                case 28:
                                    return new DERUniversalString(definiteLengthInputStream.toByteArray());
                                default:
                                    throw new IOException("unknown tag " + i + " encountered");
                            }
                    }
                }
                int i4 = definiteLengthInputStream._remaining;
                if ((i4 & 1) == 0) {
                    int i5 = i4 / 2;
                    char[] cArr = new char[i5];
                    byte[] bArr3 = new byte[8];
                    int i6 = 0;
                    while (i4 >= 8) {
                        if (Streams.readFully(definiteLengthInputStream, bArr3, 8) == 8) {
                            cArr[i6] = (char) ((bArr3[c] << 8) | (bArr3[1] & 255));
                            cArr[i6 + 1] = (char) ((bArr3[3] & 255) | (bArr3[2] << 8));
                            cArr[i6 + 2] = (char) ((bArr3[4] << 8) | (bArr3[5] & 255));
                            cArr[i6 + 3] = (char) ((bArr3[6] << 8) | (bArr3[7] & 255));
                            i6 += 4;
                            i4 -= 8;
                            c = 0;
                        } else {
                            throw new EOFException("EOF encountered in middle of BMPString");
                        }
                    }
                    if (i4 > 0) {
                        if (Streams.readFully(definiteLengthInputStream, bArr3, i4) == i4) {
                            int i7 = 0;
                            do {
                                int i8 = i7 + 1;
                                int i9 = bArr3[i7] << 8;
                                i7 += 2;
                                cArr[i6] = (char) ((bArr3[i8] & 255) | i9);
                                i6++;
                            } while (i7 < i4);
                        } else {
                            throw new EOFException("EOF encountered in middle of BMPString");
                        }
                    }
                    if (definiteLengthInputStream._remaining == 0 && i5 == i6) {
                        return new DERBMPString(cArr);
                    }
                    throw new IllegalStateException();
                }
                throw new IOException("malformed BMPString encoding encountered");
            }
            return new DERUTF8String(definiteLengthInputStream.toByteArray());
        }
        byte[] buffer2 = getBuffer(definiteLengthInputStream, bArr);
        if (buffer2.length > 1) {
            return new ASN1Enumerated(buffer2);
        }
        if (buffer2.length != 0) {
            int i10 = buffer2[0] & 255;
            if (i10 >= 12) {
                return new ASN1Enumerated(buffer2);
            }
            ASN1Enumerated[] aSN1EnumeratedArr = ASN1Enumerated.cache;
            ASN1Enumerated aSN1Enumerated = aSN1EnumeratedArr[i10];
            if (aSN1Enumerated == null) {
                aSN1Enumerated = new ASN1Enumerated(buffer2);
                aSN1EnumeratedArr[i10] = aSN1Enumerated;
            }
            return aSN1Enumerated;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }

    public static byte[] getBuffer(DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) {
        int i = definiteLengthInputStream._remaining;
        if (i >= bArr.length) {
            return definiteLengthInputStream.toByteArray();
        }
        byte[] bArr2 = bArr[i];
        if (bArr2 == null) {
            bArr2 = new byte[i];
            bArr[i] = bArr2;
        }
        if (i == bArr2.length) {
            if (i != 0) {
                int i2 = definiteLengthInputStream._limit;
                if (i < i2) {
                    int readFully = i - Streams.readFully(definiteLengthInputStream._in, bArr2, bArr2.length);
                    definiteLengthInputStream._remaining = readFully;
                    if (readFully == 0) {
                        definiteLengthInputStream.setParentEofDetect();
                    } else {
                        throw new EOFException("DEF length " + definiteLengthInputStream._originalLength + " object truncated by " + definiteLengthInputStream._remaining);
                    }
                } else {
                    throw new IOException("corrupted stream - out of bounds length found: " + definiteLengthInputStream._remaining + " >= " + i2);
                }
            }
            return bArr2;
        }
        throw new IllegalArgumentException("buffer length not right for data");
    }

    public static int readLength(InputStream inputStream, int i, boolean z) {
        int read = inputStream.read();
        if (read >= 0) {
            if (read == 128) {
                return -1;
            }
            if (read > 127) {
                int i2 = read & 127;
                if (i2 <= 4) {
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        int read2 = inputStream.read();
                        if (read2 >= 0) {
                            i3 = (i3 << 8) + read2;
                        } else {
                            throw new EOFException("EOF found reading length");
                        }
                    }
                    if (i3 >= 0) {
                        if (i3 >= i && !z) {
                            throw new IOException("corrupted stream - out of bounds length found: " + i3 + " >= " + i);
                        }
                        return i3;
                    }
                    throw new IOException("corrupted stream - negative length found");
                }
                throw new IOException("DER length more than 4 bytes: " + i2);
            }
            return read;
        }
        throw new EOFException("EOF found when length expected");
    }

    public static int readTagNumber(InputStream inputStream, int i) {
        int i2 = i & 31;
        if (i2 == 31) {
            int read = inputStream.read();
            if ((read & 127) != 0) {
                int i3 = 0;
                while (read >= 0 && (read & 128) != 0) {
                    i3 = ((read & 127) | i3) << 7;
                    read = inputStream.read();
                }
                if (read >= 0) {
                    return i3 | (read & 127);
                }
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        return i2;
    }

    public static ASN1EncodableVector readVector(DefiniteLengthInputStream definiteLengthInputStream) {
        if (definiteLengthInputStream._remaining < 1) {
            return new ASN1EncodableVector(0);
        }
        ASN1InputStream aSN1InputStream = new ASN1InputStream(definiteLengthInputStream);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        while (true) {
            ASN1Primitive readObject = aSN1InputStream.readObject();
            if (readObject != null) {
                aSN1EncodableVector.add(readObject);
            } else {
                return aSN1EncodableVector;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.LazyEncodedSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.DLSequence] */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.DLSet, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    public final ASN1Primitive buildObject(int i, int i2, int i3) {
        boolean z;
        if ((i & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this, i3, this.limit);
        if ((i & 64) != 0) {
            return new ASN1ApplicationSpecific(z, i2, definiteLengthInputStream.toByteArray());
        }
        if ((i & 128) != 0) {
            return new ASN1StreamParser(definiteLengthInputStream).readTaggedObject(z, i2);
        }
        if (z) {
            if (i2 != 4) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 == 17) {
                            ASN1EncodableVector readVector = readVector(definiteLengthInputStream);
                            DLSequence dLSequence = DLFactory.EMPTY_SEQUENCE;
                            if (readVector.elementCount < 1) {
                                return DLFactory.EMPTY_SET;
                            }
                            var aSN1Set = new ASN1Set(readVector, false);
                            aSN1Set.bodyLength = -1;
                            return aSN1Set;
                        }
                        throw new IOException("unknown tag " + i2 + " encountered");
                    }
                    if (this.lazyEvaluate) {
                        byte[] byteArray = definiteLengthInputStream.toByteArray();
                        var aSN1Sequence = new ASN1Sequence();
                        aSN1Sequence.encoded = byteArray;
                        return aSN1Sequence;
                    }
                    ASN1EncodableVector readVector2 = readVector(definiteLengthInputStream);
                    DLSequence dLSequence2 = DLFactory.EMPTY_SEQUENCE;
                    if (readVector2.elementCount < 1) {
                        return DLFactory.EMPTY_SEQUENCE;
                    }
                    var aSN1Sequence2 = new ASN1Sequence(readVector2);
                    aSN1Sequence2.bodyLength = -1;
                    return aSN1Sequence2;
                }
                return new DLExternal(readVector(definiteLengthInputStream));
            }
            ASN1EncodableVector readVector3 = readVector(definiteLengthInputStream);
            int i4 = readVector3.elementCount;
            ASN1OctetString[] aSN1OctetStringArr = new ASN1OctetString[i4];
            for (int i5 = 0; i5 != i4; i5++) {
                ASN1Encodable aSN1Encodable = readVector3.get(i5);
                if (aSN1Encodable instanceof ASN1OctetString) {
                    aSN1OctetStringArr[i5] = (ASN1OctetString) aSN1Encodable;
                } else {
                    throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + aSN1Encodable.getClass());
                }
            }
            return new BEROctetString(aSN1OctetStringArr);
        }
        return createPrimitiveDERObject(i2, definiteLengthInputStream, this.tmpBuffers);
    }

    public final ASN1Primitive readObject() {
        boolean z;
        int read = read();
        if (read <= 0) {
            if (read != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int readTagNumber = readTagNumber(this, read);
        if ((read & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        int readLength = readLength(this, this.limit, false);
        if (readLength < 0) {
            if (z) {
                ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this, this.limit), this.limit);
                if ((read & 64) != 0) {
                    return new BERApplicationSpecificParser(readTagNumber, aSN1StreamParser).getLoadedObject();
                }
                if ((read & 128) != 0) {
                    return aSN1StreamParser.readTaggedObject(true, readTagNumber);
                }
                if (readTagNumber != 4) {
                    if (readTagNumber != 8) {
                        if (readTagNumber != 16) {
                            if (readTagNumber == 17) {
                                return new ASN1Set(aSN1StreamParser.readVector(), false);
                            }
                            throw new IOException("unknown BER object encountered");
                        }
                        return new ASN1Sequence(aSN1StreamParser.readVector());
                    }
                    try {
                        return new DLExternal(aSN1StreamParser.readVector());
                    } catch (IllegalArgumentException e) {
                        throw new ASN1Exception(e.getMessage(), e);
                    }
                }
                return new BEROctetString(Streams.readAll(new ConstructedOctetStream(aSN1StreamParser)), null);
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        try {
            return buildObject(read, readTagNumber, readLength);
        } catch (IllegalArgumentException e2) {
            throw new ASN1Exception("corrupted stream detected", e2);
        }
    }

    public ASN1InputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }

    public ASN1InputStream(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.limit = i;
        this.lazyEvaluate = z;
        this.tmpBuffers = new byte[11];
    }
}
