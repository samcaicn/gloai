package android.gesture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class Prediction {
    public final String name;
    public double score;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Prediction(String label, double predictionScore) {
        this.name = label;
        this.score = predictionScore;
    }

    public String toString() {
        return this.name;
    }
}
