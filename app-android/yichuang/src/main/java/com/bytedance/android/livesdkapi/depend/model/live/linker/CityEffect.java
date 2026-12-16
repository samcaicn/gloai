package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CityEffect {

    @SerializedName("city")
    public String city;

    @SerializedName("effect_resource")
    public ImageModel cityEffect;

    @SerializedName("show_effect_user_id_list")
    public List<String> showEffectUserIdList;
}
