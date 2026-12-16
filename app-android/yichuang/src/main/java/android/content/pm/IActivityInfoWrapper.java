package android.content.pm;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityInfoWrapper {
    default IActivityInfoExt getExtImpl() {
        return new IActivityInfoExt() { // from class: android.content.pm.IActivityInfoWrapper.1
        };
    }
}
