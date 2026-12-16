package android.icu.impl.breakiter;

/* compiled from: MlBreakEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
enum ModelIndex {
    kUWStart(0),
    kBWStart(6),
    kTWStart(9);

    private final int value;

    ModelIndex(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}
