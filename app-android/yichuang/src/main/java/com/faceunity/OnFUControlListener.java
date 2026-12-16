package com.faceunity;

import com.faceunity.entity.Effect;
import com.faceunity.entity.LightMakeupItem;
import com.faceunity.entity.MakeupEntity;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface OnFUControlListener {
    void onBlurLevelSelected(float f2);

    void onBlurTypeSelected(float f2);

    void onCheekNarrowSelected(float f2);

    void onCheekSmallSelected(float f2);

    void onCheekThinningSelected(float f2);

    void onCheekVSelected(float f2);

    void onColorLevelSelected(float f2);

    void onEffectSelected(Effect effect);

    void onEyeBrightSelected(float f2);

    void onEyeEnlargeSelected(float f2);

    void onFilterLevelSelected(float f2);

    void onFilterNameSelected(String str);

    void onHairSelected(int i, int i2, float f2);

    void onHairStrengthSelected(int i, float f2);

    void onIntensityChinSelected(float f2);

    void onIntensityForeheadSelected(float f2);

    void onIntensityMouthSelected(float f2);

    void onIntensityNoseSelected(float f2);

    void onLightMakeupCombinationSelected(List<LightMakeupItem> list);

    void onLightMakeupItemLevelChanged(LightMakeupItem lightMakeupItem);

    void onMusicFilterTime(long j);

    void onPosterInputPhoto(int i, int i2, byte[] bArr, float[] fArr);

    void onPosterTemplateSelected(int i, int i2, byte[] bArr, float[] fArr);

    void onRedLevelSelected(float f2);

    void onSharpenLevelSelected(float f2);

    void onToothWhitenSelected(float f2);

    void selectMakeup(MakeupEntity makeupEntity, Map<String, Object> map);

    void setBeautificationOn(boolean z);

    void setBodySlimIntensity(float f2);

    void setCanthusIntensity(float f2);

    void setCartoonFilter(int i);

    void setEyeRotateIntensity(float f2);

    void setEyeSpaceIntensity(float f2);

    void setHeadSlimIntensity(float f2);

    void setHipSlimIntensity(float f2);

    void setLegSlimIntensity(float f2);

    void setLegThinSlimIntensity(float f2);

    void setLongNoseIntensity(float f2);

    void setMakeupItemColor(String str, double[] dArr);

    void setMakeupItemIntensity(String str, double d2);

    void setMakeupItemParam(Map<String, Object> map);

    void setPhiltrumIntensity(float f2);

    void setRemoveNasolabialFoldsStrength(float f2);

    void setRemovePouchStrength(float f2);

    void setShoulderSlimIntensity(float f2);

    void setSmileIntensity(float f2);

    void setWaistSlimIntensity(float f2);
}
