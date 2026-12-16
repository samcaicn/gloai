package android.content;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IClipDataWrapper {
    default IClipDataExt getExtImpl() {
        return new IClipDataExt() { // from class: android.content.IClipDataWrapper.1
        };
    }
}
