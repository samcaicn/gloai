package com.android.org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1StreamParser {
    public final InputStream _in;
    public final int _limit;
    public final byte[][] tmpBuffers;

    public ASN1StreamParser(DefiniteLengthInputStream definiteLengthInputStream) {
        this(definiteLengthInputStream, StreamUtil.findLimit(definiteLengthInputStream));
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [com.android.org.bouncycastle.asn1.DEROctetStringParser, java.lang.Object, com.android.org.bouncycastle.asn1.ASN1Encodable] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object, com.android.org.bouncycastle.asn1.DLSequenceParser, com.android.org.bouncycastle.asn1.ASN1Encodable] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, com.android.org.bouncycastle.asn1.DLSetParser, com.android.org.bouncycastle.asn1.ASN1Encodable] */
    public final ASN1Encodable readObject() {
        boolean z;
        int read = this._in.read();
        if (read == -1) {
            return null;
        }
        InputStream inputStream = this._in;
        boolean z2 = false;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            IndefiniteLengthInputStream indefiniteLengthInputStream = (IndefiniteLengthInputStream) inputStream;
            indefiniteLengthInputStream._eofOn00 = false;
            indefiniteLengthInputStream.checkForEof();
        }
        int readTagNumber = ASN1InputStream.readTagNumber(this._in, read);
        if ((read & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        InputStream inputStream2 = this._in;
        if (readTagNumber == 4 || readTagNumber == 16 || readTagNumber == 17 || readTagNumber == 8) {
            z2 = true;
        }
        int i = this._limit;
        int readLength = ASN1InputStream.readLength(inputStream2, i, z2);
        if (readLength < 0) {
            if (z) {
                ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this._in, i), i);
                if ((read & 64) != 0) {
                    return new BERApplicationSpecificParser(readTagNumber, aSN1StreamParser);
                }
                if ((read & 128) != 0) {
                    return new BERTaggedObjectParser(true, readTagNumber, aSN1StreamParser);
                }
                if (readTagNumber != 4) {
                    if (readTagNumber != 8) {
                        if (readTagNumber != 16) {
                            if (readTagNumber == 17) {
                                return new BERSetParser(aSN1StreamParser);
                            }
                            throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(readTagNumber));
                        }
                        return new BERSequenceParser(aSN1StreamParser);
                    }
                    return new DERExternalParser(aSN1StreamParser);
                }
                return new BEROctetStringParser(aSN1StreamParser);
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this._in, readLength, i);
        if ((read & 64) != 0) {
            return new ASN1ApplicationSpecific(z, readTagNumber, definiteLengthInputStream.toByteArray());
        }
        if ((read & 128) != 0) {
            return new BERTaggedObjectParser(z, readTagNumber, new ASN1StreamParser(definiteLengthInputStream));
        }
        if (z) {
            if (readTagNumber != 4) {
                if (readTagNumber != 8) {
                    if (readTagNumber != 16) {
                        if (readTagNumber == 17) {
                            ASN1StreamParser aSN1StreamParser2 = new ASN1StreamParser(definiteLengthInputStream);
                            var obj = new Object();
                            obj._parser = aSN1StreamParser2;
                            return obj;
                        }
                        throw new IOException("unknown tag " + readTagNumber + " encountered");
                    }
                    ASN1StreamParser aSN1StreamParser3 = new ASN1StreamParser(definiteLengthInputStream);
                    var obj2 = new Object();
                    obj2._parser = aSN1StreamParser3;
                    return obj2;
                }
                return new DERExternalParser(new ASN1StreamParser(definiteLengthInputStream));
            }
            return new BEROctetStringParser(new ASN1StreamParser(definiteLengthInputStream));
        }
        if (readTagNumber != 4) {
            try {
                return ASN1InputStream.createPrimitiveDERObject(readTagNumber, definiteLengthInputStream, this.tmpBuffers);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception("corrupted stream detected", e);
            }
        }
        var obj3 = new Object();
        obj3.stream = definiteLengthInputStream;
        return obj3;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DLSequence] */
    public final ASN1TaggedObject readTaggedObject(boolean z, int i) {
        DLSequence dLSequence;
        ASN1Encodable aSN1Sequence;
        if (!z) {
            return new ASN1TaggedObject(false, i, new ASN1OctetString(((DefiniteLengthInputStream) this._in).toByteArray()));
        }
        ASN1EncodableVector readVector = readVector();
        if (this._in instanceof IndefiniteLengthInputStream) {
            int i2 = readVector.elementCount;
            if (i2 == 1) {
                return new ASN1TaggedObject(true, i, readVector.get(0));
            }
            BERSequence bERSequence = BERFactory.EMPTY_SEQUENCE;
            if (i2 < 1) {
                aSN1Sequence = BERFactory.EMPTY_SEQUENCE;
            } else {
                aSN1Sequence = new ASN1Sequence(readVector);
            }
            return new ASN1TaggedObject(false, i, aSN1Sequence);
        }
        int i3 = readVector.elementCount;
        if (i3 == 1) {
            return new ASN1TaggedObject(true, i, readVector.get(0));
        }
        DLSequence dLSequence2 = DLFactory.EMPTY_SEQUENCE;
        if (i3 < 1) {
            dLSequence = DLFactory.EMPTY_SEQUENCE;
        } else {
            var aSN1Sequence2 = new ASN1Sequence(readVector);
            aSN1Sequence2.bodyLength = -1;
            dLSequence = aSN1Sequence2;
        }
        return new ASN1TaggedObject(false, i, dLSequence);
    }

    public final ASN1EncodableVector readVector() {
        ASN1Encodable readObject = readObject();
        if (readObject == null) {
            return new ASN1EncodableVector(0);
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        do {
            if (readObject instanceof InMemoryRepresentable) {
                aSN1EncodableVector.add(((InMemoryRepresentable) readObject).getLoadedObject());
            } else {
                aSN1EncodableVector.add(readObject.toASN1Primitive());
            }
            readObject = readObject();
        } while (readObject != null);
        return aSN1EncodableVector;
    }

    public ASN1StreamParser(LimitedInputStream limitedInputStream, int i) {
        this._in = limitedInputStream;
        this._limit = i;
        this.tmpBuffers = new byte[11];
    }
}
