package com.android.org.bouncycastle.math.ec;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class WNafPreCompInfo implements PreCompInfo {
    public volatile int promotionCountdown = 4;
    public int confWidth = -1;
    public ECPoint[] preComp = null;
    public ECPoint[] preCompNeg = null;
    public ECPoint twice = null;
    public int width = -1;
}
