package android.nfc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface INfcAdapterExt {
    default boolean hookEnable() {
        return false;
    }

    default boolean hookDisable() {
        return false;
    }
}
