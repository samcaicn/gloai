package com.bytedance.android.livesdk.gift.effect.entry.e;

/* compiled from: EcomUserMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends a {
    private long a;
    private String b;

    @Override // com.bytedance.android.livesdk.gift.effect.entry.e.a
    public boolean o() {
        return true;
    }

    public b(String str, long j, String str2, String str3) {
        this("", str, (String) null, str3);
        this.b = str2;
        this.a = j;
    }

    private b(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    public long p() {
        return this.a;
    }

    public void b(long j) {
        this.a = j;
    }

    public String q() {
        return this.b;
    }
}
