package android.content.om;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface CriticalOverlayInfo {
    OverlayIdentifier getOverlayIdentifier();

    String getOverlayName();

    String getPackageName();

    String getTargetOverlayableName();

    String getTargetPackageName();

    boolean isFabricated();
}
