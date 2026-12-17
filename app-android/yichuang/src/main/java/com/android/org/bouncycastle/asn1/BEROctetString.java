package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.math.ec.ECCurve;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BEROctetString extends ASN1OctetString {
    public final int chunkSize;
    public final ASN1OctetString[] octs;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BEROctetString(com.android.org.bouncycastle.asn1.ASN1OctetString[] r4) {
        /*
            r3 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r4.length
            if (r1 == r2) goto L2c
            r2 = r4[r1]     // Catch: java.io.IOException -> L13
            byte[] r2 = r2.string     // Catch: java.io.IOException -> L13
            r0.write(r2)     // Catch: java.io.IOException -> L13
            int r1 = r1 + 1
            goto L6
        L13:
            r3 = move-exception
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "exception converting octets "
            r0.<init>(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L2c:
            byte[] r0 = r0.toByteArray()
            r3.<init>(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.asn1.BEROctetString.<init>(com.android.org.bouncycastle.asn1.ASN1OctetString[]):void");
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        Enumeration objects = getObjects();
        if (z) {
            aSN1OutputStream.write(36);
        }
        aSN1OutputStream.write(128);
        aSN1OutputStream.writeElements(objects);
        aSN1OutputStream.write(0);
        aSN1OutputStream.write(0);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        Enumeration objects = getObjects();
        int i = 0;
        while (objects.hasMoreElements()) {
            i += ((ASN1Encodable) objects.nextElement()).toASN1Primitive().encodedLength();
        }
        return i + 4;
    }

    public final Enumeration getObjects() {
        if (this.octs == null) {
            final int i = 0;
            return new Enumeration(this) { // from class: com.android.org.bouncycastle.asn1.BEROctetString.1
                public int pos = 0;
                public final /* synthetic */ BEROctetString this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.util.Enumeration
                public final boolean hasMoreElements() {
                    switch (i) {
                        case ECCurve.COORD_AFFINE /* 0 */:
                            if (this.pos < this.this$0.string.length) {
                                return true;
                            }
                            return false;
                        default:
                            if (this.pos < this.this$0.octs.length) {
                                return true;
                            }
                            return false;
                    }
                }

                @Override // java.util.Enumeration
                public final Object nextElement() {
                    switch (i) {
                        case ECCurve.COORD_AFFINE /* 0 */:
                            int i2 = this.pos;
                            BEROctetString bEROctetString = this.this$0;
                            byte[] bArr = bEROctetString.string;
                            if (i2 < bArr.length) {
                                int min = Math.min(bArr.length - i2, bEROctetString.chunkSize);
                                byte[] bArr2 = new byte[min];
                                System.arraycopy(this.this$0.string, this.pos, bArr2, 0, min);
                                this.pos += min;
                                return new ASN1OctetString(bArr2);
                            }
                            throw new NoSuchElementException();
                        default:
                            int i3 = this.pos;
                            ASN1OctetString[] aSN1OctetStringArr = this.this$0.octs;
                            if (i3 < aSN1OctetStringArr.length) {
                                this.pos = i3 + 1;
                                return aSN1OctetStringArr[i3];
                            }
                            throw new NoSuchElementException();
                    }
                }
            };
        }
        final int i2 = 1;
        return new Enumeration(this) { // from class: com.android.org.bouncycastle.asn1.BEROctetString.1
            public int pos = 0;
            public final /* synthetic */ BEROctetString this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                switch (i2) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        if (this.pos < this.this$0.string.length) {
                            return true;
                        }
                        return false;
                    default:
                        if (this.pos < this.this$0.octs.length) {
                            return true;
                        }
                        return false;
                }
            }

            @Override // java.util.Enumeration
            public final Object nextElement() {
                switch (i2) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        int i22 = this.pos;
                        BEROctetString bEROctetString = this.this$0;
                        byte[] bArr = bEROctetString.string;
                        if (i22 < bArr.length) {
                            int min = Math.min(bArr.length - i22, bEROctetString.chunkSize);
                            byte[] bArr2 = new byte[min];
                            System.arraycopy(this.this$0.string, this.pos, bArr2, 0, min);
                            this.pos += min;
                            return new ASN1OctetString(bArr2);
                        }
                        throw new NoSuchElementException();
                    default:
                        int i3 = this.pos;
                        ASN1OctetString[] aSN1OctetStringArr = this.this$0.octs;
                        if (i3 < aSN1OctetStringArr.length) {
                            this.pos = i3 + 1;
                            return aSN1OctetStringArr[i3];
                        }
                        throw new NoSuchElementException();
                }
            }
        };
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return true;
    }

    public BEROctetString(byte[] bArr, ASN1OctetString[] aSN1OctetStringArr) {
        super(bArr);
        this.octs = aSN1OctetStringArr;
        this.chunkSize = 1000;
    }
}
