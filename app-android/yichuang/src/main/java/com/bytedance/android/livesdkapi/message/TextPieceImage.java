package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextPieceImage {
    protected int height;

    @SerializedName("image")
    ImageModel imageModel;
    protected int localResId;
    protected float scaleX;
    protected float scaleY;
    protected int width;
    protected ResourceType resourceType = ResourceType.NetWork;
    protected ExtraOpt extraOpt = ExtraOpt.NONE;
    protected boolean needExtraSpace = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ExtraOpt {
        NONE,
        OTHER;

        public static ExtraOpt valueOf(String str) {
            return (ExtraOpt) ZeusTransformUtils.preCheckCast(Enum.valueOf(ExtraOpt.class, str), ExtraOpt.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ResourceType {
        Local,
        NetWork;

        public static ResourceType valueOf(String str) {
            return (ResourceType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ResourceType.class, str), ResourceType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public ImageModel getImageModel() {
        return this.imageModel;
    }

    public void setImageModel(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public void setScaleX(float f) {
        this.scaleX = f;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public void setScaleY(float f) {
        this.scaleY = f;
    }

    public ResourceType getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public int getLocalResId() {
        return this.localResId;
    }

    public void setLocalResId(int i) {
        this.localResId = i;
    }

    public ExtraOpt getExtraOpt() {
        return this.extraOpt;
    }

    public boolean isNeedExtraSpace() {
        return this.needExtraSpace;
    }

    public void setNeedExtraSpace(boolean z) {
        this.needExtraSpace = z;
    }
}
