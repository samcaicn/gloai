package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class CurrentParsingState {
    public int a = 0;
    public State b = State.NUMERIC;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public int a() {
        return this.a;
    }

    public void b(int i) {
        this.a += i;
    }

    public boolean c() {
        return this.b == State.ALPHA;
    }

    public boolean d() {
        return this.b == State.ISO_IEC_646;
    }

    public void e() {
        this.b = State.ALPHA;
    }

    public void f() {
        this.b = State.ISO_IEC_646;
    }

    public void g() {
        this.b = State.NUMERIC;
    }

    public void h(int i) {
        this.a = i;
    }
}
