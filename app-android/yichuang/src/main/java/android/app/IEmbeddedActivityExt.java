package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IEmbeddedActivityExt {
    default boolean blockEmbeddingIfNeeded() {
        return false;
    }

    default boolean hasFeatureEmbedding() {
        return false;
    }

    default boolean hasFeatureLayout() {
        return false;
    }
}
