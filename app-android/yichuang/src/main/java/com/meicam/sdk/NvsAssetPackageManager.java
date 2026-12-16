package com.meicam.sdk;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAssetPackageManager {
    public static final int ASSET_PACKAGE_ASPECT_RATIO_16v9 = 1;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_18v9 = 32;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_1v1 = 2;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_3v4 = 16;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_4v3 = 8;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_9v16 = 4;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_9v18 = 64;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_ALREADY_INSTALLED = 2;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_ASSET_TYPE = 8;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_DECOMPRESSION = 6;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_IMPROPER_STATUS = 5;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_INVALID_PACKAGE = 7;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_IO = 13;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_META_CONTENT = 10;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NAME = 1;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NOT_INSTALLED = 4;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NO_ERROR = 0;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_PERMISSION = 9;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_RESOURCE = 14;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_SDK_VERSION = 11;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_UPGRADE_VERSION = 12;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_WORKING_INPROGRESS = 3;
    public static final int ASSET_PACKAGE_STATUS_INSTALLING = 1;
    public static final int ASSET_PACKAGE_STATUS_NOTINSTALLED = 0;
    public static final int ASSET_PACKAGE_STATUS_READY = 2;
    public static final int ASSET_PACKAGE_STATUS_UPGRADING = 3;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER = 3;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_ANIMATION = 16;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_IN_ANIMATION = 17;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_OUT_ANIMATION = 18;
    public static final int ASSET_PACKAGE_TYPE_ARSCENE = 6;
    public static final int ASSET_PACKAGE_TYPE_AVATAR_MATERIAL = 15;
    public static final int ASSET_PACKAGE_TYPE_AVATAR_MODEL = 14;
    public static final int ASSET_PACKAGE_TYPE_CAPTIONSTYLE = 2;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_ANIMATION = 10;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_CONTEXT = 8;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_IN_ANIMATION = 11;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_OUT_ANIMATION = 12;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_RENDERER = 9;
    public static final int ASSET_PACKAGE_TYPE_CAPTURESCENE = 5;
    public static final int ASSET_PACKAGE_TYPE_COMPOUND_CAPTION = 7;
    public static final int ASSET_PACKAGE_TYPE_FACE_MESH = 20;
    public static final int ASSET_PACKAGE_TYPE_MAKEUP = 19;
    public static final int ASSET_PACKAGE_TYPE_PROJECT = 22;
    public static final int ASSET_PACKAGE_TYPE_TEMPLATE = 13;
    public static final int ASSET_PACKAGE_TYPE_THEME = 4;
    public static final int ASSET_PACKAGE_TYPE_VIDEOFX = 0;
    public static final int ASSET_PACKAGE_TYPE_VIDEOTRANSITION = 1;
    public static final int ASSET_PACKAGE_TYPE_WARP = 21;
    public static final int TEIMPLATE_FOOTAGE_TYPE_AUDIO = 3;
    public static final int TEIMPLATE_FOOTAGE_TYPE_FREEZE_FRAME = 4;
    public static final int TEIMPLATE_FOOTAGE_TYPE_IMAGE = 2;
    public static final int TEIMPLATE_FOOTAGE_TYPE_VIDEO = 1;
    public static final int TEIMPLATE_FOOTAGE_TYPE_VIDEO_IMAGE = 0;
    public long m_internalObject = 0;
    public long m_internalCallbackObject = 0;
    public long m_internalTemplateCallbackObject = 0;
    public AssetPackageManagerCallback m_callback = null;
    public GenerateTemplateCallback m_generateTemplateCallback = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ARSceneBeautyPreset {
        public float amplitude;
        public boolean defaultBeautyEnabled;
        public float defaultBeautyIntensity;
        public boolean enabled;
        public float reddening;
        public boolean sharpenEnabled;
        public float whitening;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ARSceneCameraPreset {
        public float fovy;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ARSceneShapeBeautificationPreset {
        public float chinWarp;
        public boolean enabled;
        public float eyeCornerStretch;
        public float eyeDistanceWarp;
        public float eyeSizeWarp;
        public float eyebrowWarp;
        public float faceLengthWarp;
        public float faceSizeWarp;
        public float faceWidthWarp;
        public float foreheadWarp;
        public float hairlineWarp;
        public float jawWarp;
        public float malarWarp;
        public float mouthCornerLift;
        public float mouthSizeWarp;
        public float mouthWidthWarp;
        public float noseLengthWarp;
        public float noseWidthWarp;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface AssetPackageManagerCallback {
        void onFinishAssetPackageInstallation(String str, String str2, int i2, int i3);

        void onFinishAssetPackageUpgrading(String str, String str2, int i2, int i3);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface GenerateTemplateCallback {
        void onGenerateTemplatePackageFinished(String str, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsTemplateCaptionDesc {
        public int clipIndex;
        public String replaceId;
        public ArrayList<NvsTemplateCaptionDesc> subCaptions;
        public String text;
        public int trackIndex;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsTemplateCompoundCaptionDesc {
        public int clipIndex;
        public ArrayList<NvsTemplateCompoundCaptionItemDesc> itemList;
        public String replaceId;
        public ArrayList<NvsTemplateCompoundCaptionDesc> subCaptions;
        public int trackIndex;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsTemplateCompoundCaptionItemDesc {
        public int index;
        public String text;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsTemplateFootageCorrespondingClipInfo {
        public boolean canReplace;
        public int clipIndex;
        public long inpoint;
        public boolean needReverse;
        public long outpoint;
        public int trackIndex;
        public long trimIn;
        public long trimOut;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsTemplateFootageDesc {
        public boolean canReplace;
        public ArrayList<NvsTemplateFootageCorrespondingClipInfo> correspondingClipInfos;
        public String id;
        public String innerAssetFilePath;
        public ArrayList<String> tags;
        public ArrayList<NvsTemplateFootageDesc> timelineClipFootages;
        public int type;
    }

    public NvsAssetPackageManager(boolean z) {
        nativeSetInternalCallbackObject(z);
        nativeSetTemplateInternalCallbackObject();
    }

    private native boolean nativeChangeTemplateAspectRatio(long j2, String str, int i2);

    private native String nativeDecodeFile(long j2, String str, String str2, boolean z);

    private native ARSceneBeautyPreset nativeGetARSceneAssetPackageBeautyPreset(long j2, String str);

    private native ARSceneCameraPreset nativeGetARSceneAssetPackageCameraPreset(long j2, String str);

    private native String nativeGetARSceneAssetPackagePrompt(long j2, String str);

    private native ARSceneShapeBeautificationPreset nativeGetARSceneAssetPackageShapeBeautificationPreset(long j2, String str);

    private native String nativeGetAssetPackageContentType(long j2, String str, int i2);

    private native String nativeGetAssetPackageIdFromAssetPackageFilePath(long j2, String str);

    private native List<String> nativeGetAssetPackageListOfType(long j2, int i2);

    private native int nativeGetAssetPackageStatus(long j2, String str, int i2);

    private native int nativeGetAssetPackageSupportedAspectRatio(long j2, String str, int i2);

    private native int nativeGetAssetPackageVersion(long j2, String str, int i2);

    private native int nativeGetAssetPackageVersionFromAssetPackageFilePath(long j2, String str);

    private native List<NvsTemplateCaptionDesc> nativeGetTemplateCaptions(long j2, String str);

    private native List<NvsTemplateCompoundCaptionDesc> nativeGetTemplateCompoundCaptions(long j2, String str);

    private native int nativeGetTemplateCurrentAspectRatio(long j2, String str);

    private native int nativeGetTemplateDefaultAspectRatio(long j2, String str);

    private native List<NvsTemplateFootageDesc> nativeGetTemplateFootages(long j2, String str);

    private native String nativeGetVideoFxAssetPackageDescription(long j2, String str);

    private native int nativeInstallAssetPackage(long j2, String str, String str2, int i2, boolean z, StringBuilder sb);

    private native boolean nativeIsARSceneAssetPackageContainFaceMesh(long j2, String str);

    private native boolean nativeIsARSceneAssetPackageContainMakeup(long j2, String str);

    private native boolean nativeIsARSceneAssetPackageContainWarp(long j2, String str);

    private native boolean nativeIsCustomAnimatedSticker(long j2, String str);

    private native boolean nativeIsParticleFX(long j2, String str);

    private native boolean nativeIsThemeContainMusic(long j2, String str);

    private native void nativeSetCallbackInterface(AssetPackageManagerCallback assetPackageManagerCallback);

    private native void nativeSetInternalCallbackObject(boolean z);

    private native void nativeSetTemplateCallbackInterface(GenerateTemplateCallback generateTemplateCallback);

    private native void nativeSetTemplateInternalCallbackObject();

    private native int nativeUninstallAssetPackage(long j2, String str, int i2);

    private native int nativeUpgradeAssetPackage(long j2, String str, String str2, int i2, boolean z, StringBuilder sb);

    private native String navtiveGetDetectionTypeStr(long j2, String str, int i2);

    private native List<NvsExpressionParam> navtiveGetExpValueList(long j2, String str, int i2);

    private native Hashtable navtiveGetTranslationMap(long j2, String str, int i2);

    private native boolean navtiveHasAudioInAssetPackage(long j2, String str, int i2);

    private native boolean navtiveHasDetectionInAssetPackage(long j2, String str, int i2);

    public boolean changeTemplateAspectRatio(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTemplateAspectRatio(this.m_internalObject, str, i2);
    }

    public String decodeFile(String str, String str2, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        return nativeDecodeFile(this.m_internalObject, str, str2, z);
    }

    public ARSceneBeautyPreset getARSceneAssetPackageBeautyPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageBeautyPreset(this.m_internalObject, str);
    }

    public ARSceneCameraPreset getARSceneAssetPackageCameraPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageCameraPreset(this.m_internalObject, str);
    }

    public String getARSceneAssetPackagePrompt(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackagePrompt(this.m_internalObject, str);
    }

    public ARSceneShapeBeautificationPreset getARSceneAssetPackageShapeBeautificationPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageShapeBeautificationPreset(this.m_internalObject, str);
    }

    public String getAssetPackageContentType(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageContentType(this.m_internalObject, str, i2);
    }

    public String getAssetPackageIdFromAssetPackageFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageIdFromAssetPackageFilePath(this.m_internalObject, str);
    }

    public List<String> getAssetPackageListOfType(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageListOfType(this.m_internalObject, i2);
    }

    public int getAssetPackageStatus(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageStatus(this.m_internalObject, str, i2);
    }

    public int getAssetPackageSupportedAspectRatio(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageSupportedAspectRatio(this.m_internalObject, str, i2);
    }

    public int getAssetPackageVersion(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageVersion(this.m_internalObject, str, i2);
    }

    public int getAssetPackageVersionFromAssetPackageFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageVersionFromAssetPackageFilePath(this.m_internalObject, str);
    }

    public String getDetectionTypeStr(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveGetDetectionTypeStr(this.m_internalObject, str, i2);
    }

    public List<NvsExpressionParam> getExpValueList(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveGetExpValueList(this.m_internalObject, str, i2);
    }

    public List<NvsTemplateCaptionDesc> getTemplateCaptions(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCaptions(this.m_internalObject, str);
    }

    public List<NvsTemplateCompoundCaptionDesc> getTemplateCompoundCaptions(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCompoundCaptions(this.m_internalObject, str);
    }

    public int getTemplateCurrentAspectRatio(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCurrentAspectRatio(this.m_internalObject, str);
    }

    public int getTemplateDefaultAspectRatio(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateDefaultAspectRatio(this.m_internalObject, str);
    }

    public List<NvsTemplateFootageDesc> getTemplateFootages(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateFootages(this.m_internalObject, str);
    }

    public Hashtable getTranslationMap(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveGetTranslationMap(this.m_internalObject, str, i2);
    }

    public String getVideoFxAssetPackageDescription(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoFxAssetPackageDescription(this.m_internalObject, str);
    }

    public boolean hasAudioInAssetPackage(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveHasAudioInAssetPackage(this.m_internalObject, str, i2);
    }

    public boolean hasDetectionInAssetPackage(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveHasDetectionInAssetPackage(this.m_internalObject, str, i2);
    }

    public int installAssetPackage(String str, String str2, int i2, boolean z, StringBuilder sb) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInstallAssetPackage(this.m_internalObject, str, str2, i2, z, sb);
    }

    public boolean isARSceneAssetPackageContainFaceMesh(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainFaceMesh(this.m_internalObject, str);
    }

    public boolean isARSceneAssetPackageContainMakeup(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainMakeup(this.m_internalObject, str);
    }

    public boolean isARSceneAssetPackageContainWarp(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainWarp(this.m_internalObject, str);
    }

    public boolean isCustomAnimatedSticker(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsCustomAnimatedSticker(this.m_internalObject, str);
    }

    public boolean isParticleFX(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsParticleFX(this.m_internalObject, str);
    }

    public boolean isThemeContainMusic(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsThemeContainMusic(this.m_internalObject, str);
    }

    public void setCallbackInterface(AssetPackageManagerCallback assetPackageManagerCallback) {
        NvsUtils.checkFunctionInMainThread();
        this.m_callback = assetPackageManagerCallback;
        nativeSetCallbackInterface(assetPackageManagerCallback);
    }

    public void setGenerateTemplateCallbackInterface(GenerateTemplateCallback generateTemplateCallback) {
        NvsUtils.checkFunctionInMainThread();
        this.m_generateTemplateCallback = generateTemplateCallback;
        nativeSetTemplateCallbackInterface(generateTemplateCallback);
    }

    public void setInternalObject(long j2) {
        if (this.m_internalObject != 0) {
            setCallbackInterface(null);
        }
        this.m_internalObject = j2;
    }

    public int uninstallAssetPackage(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeUninstallAssetPackage(this.m_internalObject, str, i2);
    }

    public int upgradeAssetPackage(String str, String str2, int i2, boolean z, StringBuilder sb) {
        NvsUtils.checkFunctionInMainThread();
        return nativeUpgradeAssetPackage(this.m_internalObject, str, str2, i2, z, sb);
    }
}
