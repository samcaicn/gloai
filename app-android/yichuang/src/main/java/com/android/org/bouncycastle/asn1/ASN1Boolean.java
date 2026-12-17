package com.android.org.bouncycastle.asn1;

import java.io.IOException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1Boolean extends ASN1Primitive {
    public static final ASN1Boolean FALSE = new ASN1Boolean((byte) 0);
    public static final ASN1Boolean TRUE = new ASN1Boolean((byte) -1);
    public final byte value;

    public ASN1Boolean(byte b) {
        this.value = b;
    }

    public static ASN1Boolean fromOctetString(byte[] bArr) {
        if (bArr.length == 1) {
            byte b = bArr[0];
            if (b != -1) {
                if (b != 0) {
                    return new ASN1Boolean(b);
                }
                return FALSE;
            }
            return TRUE;
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ASN1Boolean getInstance(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != 0 && !(aSN1Encodable instanceof ASN1Boolean)) {
            if (aSN1Encodable instanceof byte[]) {
                try {
                    return (ASN1Boolean) ASN1Primitive.fromByteArray((byte[]) aSN1Encodable);
                } catch (IOException e) {
                    throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(aSN1Encodable.getClass().getName()));
        }
        return (ASN1Boolean) aSN1Encodable;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Boolean) || isTrue() != ((ASN1Boolean) aSN1Primitive).isTrue()) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        if (z) {
            aSN1OutputStream.write(1);
        }
        aSN1OutputStream.writeLength(1);
        aSN1OutputStream.write(this.value);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        return 3;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        return isTrue() ? 1 : 0;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return false;
    }

    public final boolean isTrue() {
        if (this.value != 0) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDERObject() {
        if (isTrue()) {
            return TRUE;
        }
        return FALSE;
    }

    public final String toString() {
        if (isTrue()) {
            return "TRUE";
        }
        return "FALSE";
    }

    public static ASN1Boolean getInstance(ASN1TaggedObject aSN1TaggedObject) {
        ASN1Primitive aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
        if (aSN1Primitive instanceof ASN1Boolean) {
            return getInstance(aSN1Primitive);
        }
        return fromOctetString(ASN1OctetString.getInstance(aSN1Primitive).string);
    }
}
