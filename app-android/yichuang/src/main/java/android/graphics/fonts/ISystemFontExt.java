package android.graphics.fonts;

import android.text.FontConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ISystemFontExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface IStaticExt {
        default FontConfig.NamedFamilyList getIndividualFontFamily() {
            return null;
        }

        default FontConfig apendIndividualFontFamily(FontConfig fontconfig) {
            return fontconfig;
        }

        default String getSystemFontConfig(String fonConfig) {
            return fonConfig;
        }

        default String getOemCustomizationConfigXml(String oemXml) {
            return oemXml;
        }

        default String getOemCustomizationFilePath(String oemPath) {
            return oemPath;
        }

        default boolean isFlipfontUsed() {
            return false;
        }
    }
}
