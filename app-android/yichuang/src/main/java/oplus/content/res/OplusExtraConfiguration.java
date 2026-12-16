package oplus.content.res;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class OplusExtraConfiguration implements Comparable {
    public static final int ACESSIBLE_OPLUS_MODE_CHANGED = 67108864;
    public static final int CONFIG_FLIPFONT = 33554432;
    public static final int FLAG_CONTAINS_CAR_MODE_DOCK_BAR = 16;
    public static final int FLAG_DEVICE_FOLDING = 8;
    public static final int FLAG_FLEXIBLE_ACTIVITY = 4;
    public static final int FLAG_OPLUS_COMPAT_WINDOW = 2;
    public static final int FONT_VARIATION_SETTINGS_CHANGED = 16777216;
    private static final int MATERIAL_COLOR_CHANGED = Integer.MIN_VALUE;
    public static final long MAX_MATERIAL_HIGH = 1879048191;
    public static final int OPLUS_CONFIG_CHANGED = 268435456;
    public static final int OPLUS_CONFIG_FOLER_ANGLE = 65536;
    public static final int OPLUS_DARKMODE_RANK_CHANGED = 1;
    public static final int THEME_NEW_SKIN_CHANGED = 150994944;
    public static final int THEME_OLD_SKIN_CHANGED = 134217728;
    public static final int UX_ICON_CONFIG_CHANGED = 8388608;
    public static final int WINDOW_CONFIG_SCENARIO = 524288;
    public int mAccessibleChanged;
    public int mBurmeseFontFlag;
    private int mFlag;
    public int mFlipFont;
    public long mOplusChangedConfigs;
    public long mOplusConfigType;
    private int mScenario;
    public int mThemeChanged;
    public long mThemeChangedFlags;
    public long mUxIconConfig;
    public int mUserId = -1;
    public int mFontUserId = -1;
    public long mMaterialColor = -1;
    public int mFontVariationSettings = -1;
    public String mIconPackName = "";
    public float mDarkModeDialogBgMaxL = -1.0f;
    public float mDarkModeBackgroundMaxL = -1.0f;
    public float mDarkModeForegroundMinL = -1.0f;
    public int mFontOpSansSettings = -1;
    public float mFoldingAngle = -1.0f;
    public String mThemePrefix = "";
    private int mFlexibleActivitySuitable = -1;
    private int mPuttDisplayFlag = -1;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return compareTo((OplusExtraConfiguration) obj);
    }

    public int compareTo(OplusExtraConfiguration extraconfiguration) {
        int i = this.mThemeChanged - extraconfiguration.mThemeChanged;
        if (i != 0) {
            return i;
        }
        int i2 = this.mFlipFont - extraconfiguration.mFlipFont;
        if (i2 != 0) {
            return i2;
        }
        boolean same = this.mIconPackName.equals(extraconfiguration.mIconPackName);
        if (!same) {
            return -1;
        }
        int i3 = this.mUserId - extraconfiguration.mUserId;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.mFontUserId - extraconfiguration.mFontUserId;
        if (i4 != 0) {
            return i4;
        }
        int i5 = this.mAccessibleChanged - extraconfiguration.mAccessibleChanged;
        if (i5 != 0) {
            return i5;
        }
        int i6 = Long.compare(this.mMaterialColor, extraconfiguration.mMaterialColor);
        if (i6 != 0) {
            return i6;
        }
        int i7 = Long.compare(this.mUxIconConfig, extraconfiguration.mUxIconConfig);
        if (i7 != 0) {
            return i7;
        }
        int i8 = Float.compare(this.mDarkModeBackgroundMaxL, extraconfiguration.mDarkModeBackgroundMaxL);
        if (i8 != 0) {
            return i8;
        }
        int i9 = Float.compare(this.mDarkModeDialogBgMaxL, extraconfiguration.mDarkModeDialogBgMaxL);
        if (i9 != 0) {
            return i9;
        }
        int i10 = Float.compare(this.mDarkModeForegroundMinL, extraconfiguration.mDarkModeForegroundMinL);
        if (i10 != 0) {
            return i10;
        }
        int i11 = Float.compare(this.mFoldingAngle, extraconfiguration.mFoldingAngle);
        if (i11 != 0) {
            return i11;
        }
        int i12 = this.mFontVariationSettings - extraconfiguration.mFontVariationSettings;
        if (i12 != 0) {
            return i12;
        }
        int i13 = this.mFontOpSansSettings - extraconfiguration.mFontOpSansSettings;
        if (i13 != 0) {
            return i13;
        }
        if (this.mThemePrefix != null && !this.mThemePrefix.equals(extraconfiguration.mThemePrefix)) {
            return -1;
        }
        int i14 = this.mBurmeseFontFlag - extraconfiguration.mBurmeseFontFlag;
        if (i14 != 0) {
            return i14;
        }
        int i15 = this.mScenario - extraconfiguration.mScenario;
        if (i15 != 0) {
            return i15;
        }
        int i16 = this.mFlexibleActivitySuitable - extraconfiguration.mFlexibleActivitySuitable;
        if (i16 != 0) {
            return i16;
        }
        return this.mPuttDisplayFlag - extraconfiguration.mPuttDisplayFlag;
    }

    public void setTo(OplusExtraConfiguration extraconfiguration) {
        this.mThemeChanged = extraconfiguration.mThemeChanged;
        this.mThemeChangedFlags = extraconfiguration.mThemeChangedFlags;
        this.mFlipFont = extraconfiguration.mFlipFont;
        this.mUserId = extraconfiguration.mUserId;
        this.mAccessibleChanged = extraconfiguration.mAccessibleChanged;
        this.mUxIconConfig = extraconfiguration.mUxIconConfig;
        this.mFontUserId = extraconfiguration.mFontUserId;
        this.mMaterialColor = extraconfiguration.mMaterialColor;
        this.mFontVariationSettings = extraconfiguration.mFontVariationSettings;
        this.mFoldingAngle = extraconfiguration.mFoldingAngle;
        this.mIconPackName = extraconfiguration.mIconPackName;
        this.mOplusConfigType = extraconfiguration.mOplusConfigType;
        this.mDarkModeDialogBgMaxL = extraconfiguration.mDarkModeDialogBgMaxL;
        this.mDarkModeForegroundMinL = extraconfiguration.mDarkModeForegroundMinL;
        this.mDarkModeBackgroundMaxL = extraconfiguration.mDarkModeBackgroundMaxL;
        this.mOplusChangedConfigs = extraconfiguration.mOplusChangedConfigs;
        this.mFontOpSansSettings = extraconfiguration.mFontOpSansSettings;
        this.mThemePrefix = extraconfiguration.mThemePrefix;
        this.mBurmeseFontFlag = extraconfiguration.mBurmeseFontFlag;
        this.mFlag = extraconfiguration.mFlag;
        this.mScenario = extraconfiguration.mScenario;
        this.mFlexibleActivitySuitable = extraconfiguration.mFlexibleActivitySuitable;
        this.mPuttDisplayFlag = extraconfiguration.mPuttDisplayFlag;
    }

    public String toString() {
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append("mThemeChanged= ").append(this.mThemeChanged).append(", mThemeChangedFlags= ").append(Long.toHexString(this.mThemeChangedFlags)).append(", mFlipFont= ").append(this.mFlipFont).append(", mScenario= ").append(this.mScenario).append(", mAccessibleChanged= ").append(this.mAccessibleChanged).append(", mUxIconConfig= ").append(this.mUxIconConfig).append(", mMaterialColor= ").append(Long.toHexString(this.mMaterialColor)).append(", mUserId= ").append(this.mUserId).append(", mFontUserId= ").append(this.mFontUserId).append(", mFontVariationSettings= ").append(Integer.toHexString(this.mFontVariationSettings)).append(", mFoldingAngle = ").append(this.mFoldingAngle).append(", mIconPackName= ").append(this.mIconPackName).append(", mDarkModeBackgroundMaxL= ").append(this.mDarkModeBackgroundMaxL).append(", mDarkModeDialogBgMaxL= ").append(this.mDarkModeDialogBgMaxL).append(", mDarkModeForegroundMinL= ").append(this.mDarkModeForegroundMinL).append(", mOplusConfigType= ").append(this.mOplusConfigType).append(", mOplusChangedConfigs= ").append(this.mOplusChangedConfigs).append(", OpSans= ").append(this.mFontOpSansSettings).append(", mBurmeseFontFlag= ").append(this.mBurmeseFontFlag).append(", mFlag= ").append(Integer.toHexString(this.mFlag)).append(", mFlexibleActivitySuitable= ").append(this.mFlexibleActivitySuitable).append(", mPuttDisplayFlag= ").append(this.mPuttDisplayFlag);
        if ((this.mFlag & 2) != 0) {
            stringbuilder.append(", extraMode=").append("oplus-magic-windows");
        }
        return stringbuilder.toString();
    }

    public void setToDefaults() {
        this.mThemeChanged = 0;
        this.mThemeChangedFlags = 0L;
        this.mFlipFont = 0;
        this.mUserId = -1;
        this.mAccessibleChanged = 0;
        this.mUxIconConfig = 0L;
        this.mFontUserId = -1;
        this.mMaterialColor = -1L;
        this.mFontVariationSettings = -1;
        this.mFoldingAngle = -1.0f;
        this.mIconPackName = "";
        this.mOplusConfigType = 0L;
        this.mDarkModeBackgroundMaxL = -1.0f;
        this.mDarkModeForegroundMinL = -1.0f;
        this.mDarkModeDialogBgMaxL = -1.0f;
        this.mOplusChangedConfigs = 0L;
        this.mBurmeseFontFlag = -1;
        this.mFontOpSansSettings = -1;
        this.mThemePrefix = "";
        this.mFlag = 0;
        this.mScenario = -1;
        this.mFlexibleActivitySuitable = -1;
        this.mPuttDisplayFlag = -1;
    }

    public int updateFrom(OplusExtraConfiguration extraconfiguration) {
        int i = 0;
        if (extraconfiguration.mThemeChanged > 0 && this.mThemeChanged != extraconfiguration.mThemeChanged) {
            i = 0 | THEME_OLD_SKIN_CHANGED;
            this.mThemeChanged = extraconfiguration.mThemeChanged;
            this.mThemeChangedFlags = extraconfiguration.mThemeChangedFlags;
            if (extraconfiguration.mUserId >= 0) {
                this.mUserId = extraconfiguration.mUserId;
            }
            this.mThemePrefix = extraconfiguration.mThemePrefix;
        }
        if (extraconfiguration.mAccessibleChanged != 0 && this.mAccessibleChanged != extraconfiguration.mAccessibleChanged) {
            i |= 67108864;
            this.mAccessibleChanged = extraconfiguration.mAccessibleChanged;
            if (extraconfiguration.mUserId >= 0) {
                this.mUserId = extraconfiguration.mUserId;
            }
        }
        if (extraconfiguration.mFlipFont > 0 && this.mFlipFont != extraconfiguration.mFlipFont) {
            i |= 33554432;
            this.mFlipFont = extraconfiguration.mFlipFont;
        }
        if (extraconfiguration.mUserId >= 0 && this.mUserId != extraconfiguration.mUserId) {
            i |= 268435456;
            this.mUserId = extraconfiguration.mUserId;
        }
        if (extraconfiguration.mFontUserId >= 0 && this.mFontUserId != extraconfiguration.mFontUserId) {
            i |= 268435456;
            this.mFontUserId = extraconfiguration.mFontUserId;
        }
        if (extraconfiguration.mUxIconConfig > 0 && extraconfiguration.mUxIconConfig != this.mUxIconConfig) {
            i |= 8388608;
            this.mUxIconConfig = extraconfiguration.mUxIconConfig;
            if (extraconfiguration.mUserId >= 0) {
                this.mUserId = extraconfiguration.mUserId;
            }
        }
        if (isMaterialChanged(extraconfiguration)) {
            i = i | Integer.MIN_VALUE | 67108864;
            this.mMaterialColor = extraconfiguration.mMaterialColor;
            if (extraconfiguration.mUserId >= 0) {
                this.mUserId = extraconfiguration.mUserId;
            }
        }
        if (extraconfiguration.mFontVariationSettings > 0 && extraconfiguration.mFontVariationSettings != this.mFontVariationSettings) {
            i |= 16777216;
            this.mFontVariationSettings = extraconfiguration.mFontVariationSettings;
        }
        if (extraconfiguration.mFoldingAngle > -1.0f && extraconfiguration.mFoldingAngle != this.mFoldingAngle) {
            i |= 65536;
            this.mFoldingAngle = extraconfiguration.mFoldingAngle;
        }
        if (extraconfiguration.mIconPackName != null && !extraconfiguration.mIconPackName.equals("") && !extraconfiguration.mIconPackName.equals(this.mIconPackName)) {
            i |= 8388608;
            this.mIconPackName = extraconfiguration.mIconPackName;
            if (extraconfiguration.mUserId >= 0) {
                this.mUserId = extraconfiguration.mUserId;
            }
        }
        if (isDarkModeBgChanged(extraconfiguration)) {
            i |= 268435456;
            this.mDarkModeBackgroundMaxL = extraconfiguration.mDarkModeBackgroundMaxL;
            this.mOplusConfigType = 1L;
        }
        if (isDarkModeDialogBgChanged(extraconfiguration)) {
            i |= 268435456;
            this.mDarkModeDialogBgMaxL = extraconfiguration.mDarkModeDialogBgMaxL;
            this.mOplusConfigType = 1L;
        }
        if (isDarkModeFgChanged(extraconfiguration)) {
            i |= 268435456;
            this.mDarkModeForegroundMinL = extraconfiguration.mDarkModeForegroundMinL;
            this.mOplusConfigType = 1L;
        }
        if (isOpSansSettingsChanged(extraconfiguration)) {
            i |= 16777216;
            this.mFontOpSansSettings = extraconfiguration.mFontOpSansSettings;
        }
        if (extraconfiguration.mBurmeseFontFlag > 0 && this.mBurmeseFontFlag != extraconfiguration.mBurmeseFontFlag) {
            i |= 33554432;
            this.mBurmeseFontFlag = extraconfiguration.mBurmeseFontFlag;
        }
        if (extraconfiguration.mFlag > 0 && extraconfiguration.mFlag != this.mFlag) {
            this.mFlag = extraconfiguration.mFlag;
        }
        if (extraconfiguration.mScenario >= 0 && extraconfiguration.mScenario != this.mScenario) {
            i |= 524288;
            setScenario(extraconfiguration.mScenario);
        }
        if (extraconfiguration.mFlexibleActivitySuitable != -1 && this.mFlexibleActivitySuitable != extraconfiguration.mFlexibleActivitySuitable) {
            setFlexibleActivitySuitable(extraconfiguration.mFlexibleActivitySuitable);
        }
        if (extraconfiguration.mPuttDisplayFlag != -1 && this.mPuttDisplayFlag != extraconfiguration.mPuttDisplayFlag) {
            setPuttDisplayFlag(extraconfiguration.mPuttDisplayFlag);
        }
        return i;
    }

    public int diff(OplusExtraConfiguration extraconfiguration) {
        int i = 0;
        if (extraconfiguration.mThemeChanged > 0 && this.mThemeChanged != extraconfiguration.mThemeChanged) {
            i = 0 | THEME_OLD_SKIN_CHANGED;
        }
        if (extraconfiguration.mAccessibleChanged != 0 && this.mAccessibleChanged != extraconfiguration.mAccessibleChanged) {
            i |= 67108864;
        }
        if (extraconfiguration.mFlipFont > 0 && this.mFlipFont != extraconfiguration.mFlipFont) {
            i |= 33554432;
        }
        if (extraconfiguration.mUserId >= 0 && this.mUserId != extraconfiguration.mUserId) {
            i |= 268435456;
        }
        if (extraconfiguration.mFontUserId >= 0 && this.mFontUserId != extraconfiguration.mFontUserId) {
            i |= 268435456;
        }
        if (extraconfiguration.mUxIconConfig > 0 && this.mUxIconConfig != extraconfiguration.mUxIconConfig) {
            i |= 8388608;
        }
        if (isMaterialChanged(extraconfiguration)) {
            i = i | Integer.MIN_VALUE | 67108864;
        }
        if (extraconfiguration.mFontVariationSettings > 0 && this.mFontVariationSettings != extraconfiguration.mFontVariationSettings) {
            i |= 16777216;
        }
        if (extraconfiguration.mFoldingAngle > -1.0f && extraconfiguration.mFoldingAngle != this.mFoldingAngle) {
            i |= 65536;
        }
        if (extraconfiguration.mIconPackName != null && !extraconfiguration.mIconPackName.equals("") && !extraconfiguration.mIconPackName.equals(this.mIconPackName)) {
            i |= 8388608;
        }
        if (isDarkModeBgChanged(extraconfiguration)) {
            i |= 268435456;
        }
        if (isDarkModeDialogBgChanged(extraconfiguration)) {
            i |= 268435456;
        }
        if (isDarkModeFgChanged(extraconfiguration)) {
            i |= 268435456;
        }
        if (isOpSansSettingsChanged(extraconfiguration)) {
            i |= 16777216;
        }
        if (extraconfiguration.mBurmeseFontFlag > 0 && this.mBurmeseFontFlag != extraconfiguration.mBurmeseFontFlag) {
            i |= 33554432;
        }
        if (extraconfiguration.mScenario >= 0 && extraconfiguration.mScenario != this.mScenario) {
            return i | 524288;
        }
        return i;
    }

    public static boolean needNewResources(int i) {
        if ((134217728 & i) != 0 || (33554432 & i) != 0 || (i & 512) != 0 || (8388608 & i) != 0) {
            return true;
        }
        return false;
    }

    public static boolean needAccessNewResources(int i) {
        return ((67108864 & i) == 0 && (Integer.MIN_VALUE & i) == 0) ? false : true;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mThemeChanged);
        parcel.writeLong(this.mThemeChangedFlags);
        parcel.writeInt(this.mFlipFont);
        parcel.writeInt(this.mUserId);
        parcel.writeInt(this.mAccessibleChanged);
        parcel.writeLong(this.mUxIconConfig);
        parcel.writeInt(this.mFontUserId);
        parcel.writeLong(this.mMaterialColor);
        parcel.writeInt(this.mFontVariationSettings);
        parcel.writeString(this.mIconPackName);
        parcel.writeLong(this.mOplusConfigType);
        parcel.writeFloat(this.mDarkModeForegroundMinL);
        parcel.writeFloat(this.mDarkModeBackgroundMaxL);
        parcel.writeFloat(this.mDarkModeDialogBgMaxL);
        parcel.writeFloat(this.mFoldingAngle);
        parcel.writeLong(this.mOplusChangedConfigs);
        parcel.writeInt(this.mBurmeseFontFlag);
        parcel.writeInt(this.mFontOpSansSettings);
        parcel.writeString(this.mThemePrefix);
        parcel.writeInt(this.mFlag);
        parcel.writeInt(this.mScenario);
        parcel.writeInt(this.mFlexibleActivitySuitable);
        parcel.writeInt(this.mPuttDisplayFlag);
    }

    public void readFromParcel(Parcel parcel) {
        this.mThemeChanged = parcel.readInt();
        this.mThemeChangedFlags = parcel.readLong();
        this.mFlipFont = parcel.readInt();
        this.mUserId = parcel.readInt();
        this.mAccessibleChanged = parcel.readInt();
        this.mUxIconConfig = parcel.readLong();
        this.mFontUserId = parcel.readInt();
        this.mMaterialColor = parcel.readLong();
        this.mFontVariationSettings = parcel.readInt();
        this.mIconPackName = parcel.readString();
        this.mOplusConfigType = parcel.readLong();
        this.mDarkModeForegroundMinL = parcel.readFloat();
        this.mDarkModeBackgroundMaxL = parcel.readFloat();
        this.mDarkModeDialogBgMaxL = parcel.readFloat();
        this.mFoldingAngle = parcel.readFloat();
        this.mOplusChangedConfigs = parcel.readLong();
        this.mBurmeseFontFlag = parcel.readInt();
        this.mFontOpSansSettings = parcel.readInt();
        this.mThemePrefix = parcel.readString();
        this.mFlag = parcel.readInt();
        this.mScenario = parcel.readInt();
        this.mFlexibleActivitySuitable = parcel.readInt();
        this.mPuttDisplayFlag = parcel.readInt();
    }

    public int hashCode() {
        int i = this.mThemeChanged + ((int) this.mThemeChangedFlags);
        return (((i * 31) + this.mFlipFont + (this.mAccessibleChanged * 16) + (this.mUserId * 8) + ((int) this.mUxIconConfig)) * 31) + this.mScenario + this.mIconPackName.hashCode();
    }

    private boolean isDarkModeBgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeBackgroundMaxL >= 0.0f && extraConfiguration.mDarkModeBackgroundMaxL != this.mDarkModeBackgroundMaxL;
    }

    private boolean isDarkModeFgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeForegroundMinL >= 0.0f && extraConfiguration.mDarkModeForegroundMinL != this.mDarkModeForegroundMinL;
    }

    private boolean isDarkModeDialogBgChanged(OplusExtraConfiguration extraConfiguration) {
        return extraConfiguration.mDarkModeDialogBgMaxL >= 0.0f && extraConfiguration.mDarkModeDialogBgMaxL != this.mDarkModeDialogBgMaxL;
    }

    public static boolean shouldReportExtra(int i, int real) {
        return false;
    }

    private boolean isOpSansSettingsChanged(OplusExtraConfiguration newExtraCfg) {
        return newExtraCfg.mFontOpSansSettings >= 0 && newExtraCfg.mFontOpSansSettings != this.mFontOpSansSettings;
    }

    private boolean isMaterialChanged(OplusExtraConfiguration extraConfig) {
        long oldHigh = this.mMaterialColor >> 32;
        long newHigh = extraConfig.mMaterialColor >> 32;
        return (oldHigh < newHigh || (oldHigh >= 1879048190 && newHigh <= 1)) && extraConfig.mMaterialColor >= 0;
    }

    public int getFlag() {
        return this.mFlag;
    }

    public void setFlag(int flag) {
        this.mFlag = flag;
    }

    public void setScenario(int scenario) {
        this.mScenario = scenario;
    }

    public int getScenario() {
        return this.mScenario;
    }

    public boolean isFlexibleActivitySuitable() {
        return this.mFlexibleActivitySuitable == 1;
    }

    public void setFlexibleActivitySuitable(int flexibleActivitySuitable) {
        this.mFlexibleActivitySuitable = flexibleActivitySuitable;
    }

    public boolean isPuttDisplay() {
        return this.mPuttDisplayFlag == 1;
    }

    public void setPuttDisplayFlag(int puttDisplayFlag) {
        this.mPuttDisplayFlag = puttDisplayFlag;
    }
}
