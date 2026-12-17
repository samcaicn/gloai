package com.android.org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.util.encoders.Base64;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class PEMUtil {
    public final Boundaries[] _supportedBoundaries;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class Boundaries {
        public final String _footer;
        public final String _header;

        public Boundaries(String str) {
            this._header = "-----BEGIN " + str + "-----";
            this._footer = "-----END " + str + "-----";
        }
    }

    public PEMUtil(String str) {
        this._supportedBoundaries = new Boundaries[]{new Boundaries(str), new Boundaries("X509 ".concat(str)), new Boundaries("PKCS7")};
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r0.length() == 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readLine(java.io.InputStream r5) {
        /*
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
        L5:
            int r1 = r5.read()
            r2 = 10
            r3 = 13
            if (r1 == r3) goto L18
            if (r1 == r2) goto L18
            if (r1 < 0) goto L18
            char r1 = (char) r1
            r0.append(r1)
            goto L5
        L18:
            if (r1 < 0) goto L20
            int r4 = r0.length()
            if (r4 == 0) goto L5
        L20:
            if (r1 >= 0) goto L2f
            int r5 = r0.length()
            if (r5 != 0) goto L2a
            r5 = 0
            return r5
        L2a:
            java.lang.String r5 = r0.toString()
            return r5
        L2f:
            if (r1 != r3) goto L43
            r1 = 1
            r5.mark(r1)
            int r3 = r5.read()
            if (r3 != r2) goto L3e
            r5.mark(r1)
        L3e:
            if (r3 <= 0) goto L43
            r5.reset()
        L43:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.PEMUtil.readLine(java.io.InputStream):java.lang.String");
    }

    public final Boundaries getBoundaries(String str) {
        Boundaries boundaries;
        int i = 0;
        while (true) {
            Boundaries[] boundariesArr = this._supportedBoundaries;
            if (i != boundariesArr.length) {
                boundaries = boundariesArr[i];
                if (str.startsWith(boundaries._header) || str.startsWith(boundaries._footer)) {
                    break;
                }
                i++;
            } else {
                return null;
            }
        }
        return boundaries;
    }

    public final ASN1Sequence readPEMObject(InputStream inputStream) {
        StringBuffer stringBuffer = new StringBuffer();
        Boundaries boundaries = null;
        while (boundaries == null) {
            String readLine = readLine(inputStream);
            if (readLine == null) {
                break;
            }
            boundaries = getBoundaries(readLine);
            if (boundaries != null && !readLine.startsWith(boundaries._header)) {
                throw new IOException("malformed PEM data: found footer where header was expected");
            }
        }
        if (boundaries != null) {
            Boundaries boundaries2 = null;
            while (boundaries2 == null) {
                String readLine2 = readLine(inputStream);
                if (readLine2 == null) {
                    break;
                }
                boundaries2 = getBoundaries(readLine2);
                if (boundaries2 != null) {
                    if (!readLine2.startsWith(boundaries._footer)) {
                        throw new IOException("malformed PEM data: header/footer mismatch");
                    }
                } else {
                    stringBuffer.append(readLine2);
                }
            }
            if (boundaries2 != null) {
                if (stringBuffer.length() == 0) {
                    return null;
                }
                try {
                    return ASN1Sequence.getInstance(Base64.decode(stringBuffer.toString()));
                } catch (Exception unused) {
                    throw new IOException("malformed PEM data encountered");
                }
            }
            throw new IOException("malformed PEM data: no footer found");
        }
        throw new IOException("malformed PEM data: no header found");
    }
}
