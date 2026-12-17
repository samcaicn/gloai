package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class DLFactory {
    public static final DLSequence EMPTY_SEQUENCE;
    public static final DLSet EMPTY_SET;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DLSequence] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.DLSet] */
    static {
        var aSN1Sequence = new ASN1Sequence();
        aSN1Sequence.bodyLength = -1;
        EMPTY_SEQUENCE = aSN1Sequence;
        var aSN1Set = new ASN1Set();
        aSN1Set.bodyLength = -1;
        EMPTY_SET = aSN1Set;
    }
}
