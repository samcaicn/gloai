package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.IOException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ASN1ApplicationSpecific extends ASN1Primitive {
    public final boolean isConstructed;
    public final byte[] octets;
    public final int tag;

    public ASN1ApplicationSpecific(boolean z, int i, byte[] bArr) {
        this.isConstructed = z;
        this.tag = i;
        this.octets = Arrays.clone(bArr);
    }

    public static ASN1ApplicationSpecific getInstance(Object obj) {
        if (obj != null && !(obj instanceof ASN1ApplicationSpecific)) {
            if (obj instanceof byte[]) {
                try {
                    return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                } catch (IOException e) {
                    throw new IllegalArgumentException("Failed to construct object from byte[]: " + e.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (ASN1ApplicationSpecific) obj;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1ApplicationSpecific)) {
            return false;
        }
        ASN1ApplicationSpecific aSN1ApplicationSpecific = (ASN1ApplicationSpecific) aSN1Primitive;
        if (this.isConstructed != aSN1ApplicationSpecific.isConstructed || this.tag != aSN1ApplicationSpecific.tag || !Arrays.areEqual(this.octets, aSN1ApplicationSpecific.octets)) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        int calculateTagLength = StreamUtil.calculateTagLength(this.tag);
        byte[] bArr = this.octets;
        return StreamUtil.calculateBodyLength(bArr.length) + calculateTagLength + bArr.length;
    }

    public final ASN1Primitive getObject() {
        int i;
        byte[] encoded = getEncoded();
        if ((encoded[0] & 31) == 31) {
            byte b = encoded[1];
            int i2 = b & 255;
            if ((b & Byte.MAX_VALUE) != 0) {
                i = 2;
                while ((i2 & 128) != 0) {
                    i2 = encoded[i] & 255;
                    i++;
                }
            } else {
                throw new IOException("corrupted stream - invalid high tag number found");
            }
        } else {
            i = 1;
        }
        int length = encoded.length - i;
        byte[] bArr = new byte[length + 1];
        System.arraycopy(encoded, i, bArr, 1, length);
        byte b2 = (byte) 16;
        bArr[0] = b2;
        if ((encoded[0] & 32) != 0) {
            bArr[0] = (byte) (b2 | 32);
        }
        return ASN1Primitive.fromByteArray(bArr);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        return Arrays.hashCode(this.octets) ^ (this.tag ^ (this.isConstructed ? 1 : 0));
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return this.isConstructed;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[");
        if (this.isConstructed) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.tag));
        stringBuffer.append("]");
        byte[] bArr = this.octets;
        if (bArr != null) {
            stringBuffer.append(" #");
            stringBuffer.append(Hex.toHexString(bArr));
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
