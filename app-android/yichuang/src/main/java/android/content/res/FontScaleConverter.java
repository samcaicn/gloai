package android.content.res;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface FontScaleConverter {
    float convertDpToSp(float f);

    float convertSpToDp(float f);

    static boolean isNonLinearFontScalingActive(float fontScale) {
        return FontScaleConverterFactory.isNonLinearFontScalingActive(fontScale);
    }

    static FontScaleConverter forScale(float fontScale) {
        return FontScaleConverterFactory.forScale(fontScale);
    }
}
