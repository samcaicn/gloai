package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Strings;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ASN1GeneralizedTime extends ASN1Primitive {
    public final byte[] time;

    public ASN1GeneralizedTime(byte[] bArr) {
        if (bArr.length >= 4) {
            this.time = bArr;
            if (isDigit(0) && isDigit(1) && isDigit(2) && isDigit(3)) {
                return;
            } else {
                throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
            }
        }
        throw new IllegalArgumentException("GeneralizedTime string too short");
    }

    public static String convert(int i) {
        if (i < 10) {
            return "0" + i;
        }
        return Integer.toString(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ASN1GeneralizedTime getInstance(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive != 0 && !(aSN1Primitive instanceof ASN1GeneralizedTime)) {
            if (aSN1Primitive instanceof byte[]) {
                try {
                    return (ASN1GeneralizedTime) ASN1Primitive.fromByteArray((byte[]) aSN1Primitive);
                } catch (Exception e) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(aSN1Primitive.getClass().getName()));
        }
        return (ASN1GeneralizedTime) aSN1Primitive;
    }

    public static String pruneFractionalSeconds(String str) {
        char charAt;
        String substring = str.substring(14);
        int i = 1;
        while (i < substring.length() && '0' <= (charAt = substring.charAt(i)) && charAt <= '9') {
            i++;
        }
        int i2 = i - 1;
        if (i2 > 3) {
            return str.substring(0, 14) + (substring.substring(0, 4) + substring.substring(i));
        }
        if (i2 == 1) {
            return str.substring(0, 14) + (substring.substring(0, i) + "00" + substring.substring(i));
        }
        if (i2 == 2) {
            return str.substring(0, 14) + (substring.substring(0, i) + "0" + substring.substring(i));
        }
        return str;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1GeneralizedTime)) {
            return false;
        }
        return Arrays.areEqual(this.time, ((ASN1GeneralizedTime) aSN1Primitive).time);
    }

    public final SimpleDateFormat calculateGMTDateFormat() {
        SimpleDateFormat simpleDateFormat;
        if (hasFractionalSeconds()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSSz");
        } else if (hasSeconds()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        } else if (hasMinutes()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmz");
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHz");
        }
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        aSN1OutputStream.writeEncoded(z, 24, this.time);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public int encodedLength() {
        int length = this.time.length;
        return StreamUtil.calculateBodyLength(length) + 1 + length;
    }

    public final Date getDate() {
        SimpleDateFormat calculateGMTDateFormat;
        SimpleDateFormat simpleDateFormat;
        String fromByteArray = Strings.fromByteArray(this.time);
        if (fromByteArray.endsWith("Z")) {
            if (hasFractionalSeconds()) {
                calculateGMTDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'", Locale.US);
            } else if (hasSeconds()) {
                calculateGMTDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.US);
            } else if (hasMinutes()) {
                calculateGMTDateFormat = new SimpleDateFormat("yyyyMMddHHmm'Z'", Locale.US);
            } else {
                calculateGMTDateFormat = new SimpleDateFormat("yyyyMMddHH'Z'", Locale.US);
            }
            calculateGMTDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (fromByteArray.indexOf(45) <= 0 && fromByteArray.indexOf(43) <= 0) {
            if (hasFractionalSeconds()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.US);
            } else if (hasSeconds()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
            } else if (hasMinutes()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmm", Locale.US);
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHH", Locale.US);
            }
            calculateGMTDateFormat = simpleDateFormat;
            calculateGMTDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        } else {
            fromByteArray = getTime();
            calculateGMTDateFormat = calculateGMTDateFormat();
        }
        if (hasFractionalSeconds()) {
            fromByteArray = pruneFractionalSeconds(fromByteArray);
        }
        return DateUtil.epochAdjust(calculateGMTDateFormat.parse(fromByteArray));
    }

    public final String getTime() {
        String str;
        String fromByteArray = Strings.fromByteArray(this.time);
        int i = 1;
        if (fromByteArray.charAt(fromByteArray.length() - 1) == 'Z') {
            return fromByteArray.substring(0, fromByteArray.length() - 1) + "GMT+00:00";
        }
        int length = fromByteArray.length();
        char charAt = fromByteArray.charAt(length - 6);
        if ((charAt == '-' || charAt == '+') && fromByteArray.indexOf("GMT") == length - 9) {
            return fromByteArray;
        }
        int length2 = fromByteArray.length();
        int i2 = length2 - 5;
        char charAt2 = fromByteArray.charAt(i2);
        if (charAt2 != '-' && charAt2 != '+') {
            int length3 = fromByteArray.length() - 3;
            char charAt3 = fromByteArray.charAt(length3);
            if (charAt3 != '-' && charAt3 != '+') {
                StringBuilder sb = new StringBuilder();
                sb.append(fromByteArray);
                TimeZone timeZone = TimeZone.getDefault();
                int rawOffset = timeZone.getRawOffset();
                if (rawOffset >= 0) {
                    str = "+";
                } else {
                    rawOffset = -rawOffset;
                    str = "-";
                }
                int i3 = rawOffset / 3600000;
                int i4 = (rawOffset - (3600000 * i3)) / 60000;
                try {
                    if (timeZone.useDaylightTime()) {
                        if (hasFractionalSeconds()) {
                            fromByteArray = pruneFractionalSeconds(fromByteArray);
                        }
                        if (timeZone.inDaylightTime(calculateGMTDateFormat().parse(fromByteArray + "GMT" + str + convert(i3) + ":" + convert(i4)))) {
                            if (!str.equals("+")) {
                                i = -1;
                            }
                            i3 += i;
                        }
                    }
                } catch (ParseException unused) {
                }
                sb.append("GMT" + str + convert(i3) + ":" + convert(i4));
                return sb.toString();
            }
            return fromByteArray.substring(0, length3) + "GMT" + fromByteArray.substring(length3) + ":00";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fromByteArray.substring(0, i2));
        sb2.append("GMT");
        int i5 = length2 - 2;
        sb2.append(fromByteArray.substring(i2, i5));
        sb2.append(":");
        sb2.append(fromByteArray.substring(i5));
        return sb2.toString();
    }

    public final boolean hasFractionalSeconds() {
        int i = 0;
        while (true) {
            byte[] bArr = this.time;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    public final boolean hasMinutes() {
        if (isDigit(10) && isDigit(11)) {
            return true;
        }
        return false;
    }

    public final boolean hasSeconds() {
        if (isDigit(12) && isDigit(13)) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        return Arrays.hashCode(this.time);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return false;
    }

    public final boolean isDigit(int i) {
        byte b;
        byte[] bArr = this.time;
        if (bArr.length > i && (b = bArr[i]) >= 48 && b <= 57) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        return new ASN1GeneralizedTime(this.time);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        return new ASN1GeneralizedTime(this.time);
    }
}
