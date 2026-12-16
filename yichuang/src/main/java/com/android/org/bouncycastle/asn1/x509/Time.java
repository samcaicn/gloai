package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Choice;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1GeneralizedTime;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1UTCTime;
import com.android.org.bouncycastle.asn1.DateUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class Time extends ASN1Object implements ASN1Choice {
    public final ASN1Primitive time;

    public Time(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1UTCTime) && !(aSN1Primitive instanceof ASN1GeneralizedTime)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.time = aSN1Primitive;
    }

    public static Time getInstance(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null && !(aSN1Encodable instanceof Time)) {
            if (aSN1Encodable instanceof ASN1UTCTime) {
                return new Time((ASN1UTCTime) aSN1Encodable);
            }
            if (aSN1Encodable instanceof ASN1GeneralizedTime) {
                return new Time((ASN1GeneralizedTime) aSN1Encodable);
            }
            throw new IllegalArgumentException("unknown object in factory: ".concat(aSN1Encodable.getClass().getName()));
        }
        return (Time) aSN1Encodable;
    }

    public final Date getDate() {
        String concat;
        try {
            ASN1Primitive aSN1Primitive = this.time;
            if (aSN1Primitive instanceof ASN1UTCTime) {
                ASN1UTCTime aSN1UTCTime = (ASN1UTCTime) aSN1Primitive;
                aSN1UTCTime.getClass();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz", Locale.US);
                simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
                String time = aSN1UTCTime.getTime();
                if (time.charAt(0) < '5') {
                    concat = "20".concat(time);
                } else {
                    concat = "19".concat(time);
                }
                return DateUtil.epochAdjust(simpleDateFormat.parse(concat));
            }
            return ((ASN1GeneralizedTime) aSN1Primitive).getDate();
        } catch (ParseException e) {
            throw new IllegalStateException("invalid date string: " + e.getMessage());
        }
    }

    public final String getTime() {
        ASN1Primitive aSN1Primitive = this.time;
        if (aSN1Primitive instanceof ASN1UTCTime) {
            String time = ((ASN1UTCTime) aSN1Primitive).getTime();
            if (time.charAt(0) < '5') {
                return "20".concat(time);
            }
            return "19".concat(time);
        }
        return ((ASN1GeneralizedTime) aSN1Primitive).getTime();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.time;
    }

    public final String toString() {
        return getTime();
    }
}
