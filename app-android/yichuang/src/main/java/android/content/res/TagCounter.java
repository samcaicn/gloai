package android.content.res;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class TagCounter {
    private static final int DEFAULT_MAX_COUNT = 512;
    private int mMaxValue = 512;
    private int mCount = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reset(int maxValue) {
        this.mMaxValue = maxValue;
        this.mCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void increment() {
        this.mCount++;
    }

    public boolean isValid() {
        return this.mCount <= this.mMaxValue;
    }
}
