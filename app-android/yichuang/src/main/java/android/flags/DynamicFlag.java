package android.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface DynamicFlag<T> extends Flag<T> {
    @Override // android.flags.Flag
    default boolean isDynamic() {
        return true;
    }
}
