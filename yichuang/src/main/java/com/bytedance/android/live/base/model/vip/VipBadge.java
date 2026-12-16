package com.bytedance.android.live.base.model.vip;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VipBadge {
    public static final long TYPE_DEFAULT = 1;
    public static final long TYPE_RANK = 2;
    public static final long TYPE_UNKNOWN = 0;

    @SerializedName("icons")
    Map<Long, ImageModel> icons;

    public Map<Long, ImageModel> getIcons() {
        return this.icons;
    }

    public void setIcons(Map<Long, ImageModel> map) {
        this.icons = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
