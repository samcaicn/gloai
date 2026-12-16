package com.android.org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ASN1OutputStream {
    public final OutputStream os;

    public ASN1OutputStream(OutputStream outputStream) {
        this.os = outputStream;
    }

    public static ASN1OutputStream create(OutputStream outputStream, String str) {
        if (str.equals("DER")) {
            return new ASN1OutputStream(outputStream);
        }
        if (str.equals("DL")) {
            return new ASN1OutputStream(outputStream);
        }
        return new ASN1OutputStream(outputStream);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.asn1.ASN1OutputStream, com.android.org.bouncycastle.asn1.DEROutputStream] */
    public DEROutputStream getDERSubStream() {
        return new ASN1OutputStream(this.os);
    }

    public ASN1OutputStream getDLSubStream() {
        return new ASN1OutputStream(this.os);
    }

    public final void write(int i) {
        this.os.write(i);
    }

    public final void writeElements(Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            writePrimitive(((ASN1Encodable) enumeration.nextElement()).toASN1Primitive(), true);
        }
    }

    public final void writeEncoded(boolean z, int i, byte[] bArr) {
        if (z) {
            write(i);
        }
        writeLength(bArr.length);
        write(bArr, 0, bArr.length);
    }

    public final void writeEncodedIndef(boolean z, int i, ASN1Encodable[] aSN1EncodableArr) {
        if (z) {
            write(i);
        }
        write(128);
        for (ASN1Encodable aSN1Encodable : aSN1EncodableArr) {
            writePrimitive(aSN1Encodable.toASN1Primitive(), true);
        }
        write(0);
        write(0);
    }

    public final void writeLength(int i) {
        if (i > 127) {
            int i2 = i;
            int i3 = 1;
            while (true) {
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                } else {
                    i3++;
                }
            }
            write((byte) (i3 | 128));
            for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
                write((byte) (i >> i4));
            }
            return;
        }
        write((byte) i);
    }

    public final void writeObject(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            writePrimitive(aSN1Encodable.toASN1Primitive(), true);
            return;
        }
        throw new IOException("null object detected");
    }

    public void writePrimitive(ASN1Primitive aSN1Primitive, boolean z) {
        aSN1Primitive.encode(this, z);
    }

    public final void writeTag(boolean z, int i, int i2) {
        if (!z) {
            return;
        }
        if (i2 < 31) {
            write(i | i2);
            return;
        }
        write(31 | i);
        if (i2 < 128) {
            write(i2);
            return;
        }
        byte[] bArr = new byte[5];
        int i3 = 4;
        bArr[4] = (byte) (i2 & 127);
        do {
            i2 >>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        } while (i2 > 127);
        write(bArr, i3, 5 - i3);
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.os.write(bArr, i, i2);
    }
}
