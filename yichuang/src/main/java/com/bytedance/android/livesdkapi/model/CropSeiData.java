package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CropSeiData {

    @SerializedName("crop_h")
    public int cropH;

    @SerializedName("crop_w")
    public int cropW;

    @SerializedName("crop_x")
    public int cropX;

    @SerializedName("crop_y")
    public int cropY;

    @SerializedName("stride_h")
    public int strideH;

    @SerializedName("stride_w")
    public int strideW;

    public boolean isValid() {
        return this.strideW >= 0 && this.cropW >= 0 && this.strideH >= 0 && this.cropH >= 0;
    }

    public static CropSeiData parseCropSei(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        CropSeiData cropSeiData = new CropSeiData();
        if (!jSONObject.has("crop_x")) {
            return null;
        }
        cropSeiData.cropX = jSONObject.optInt("crop_x");
        if (!jSONObject.has("crop_y")) {
            return null;
        }
        cropSeiData.cropY = jSONObject.optInt("crop_y");
        if (!jSONObject.has("crop_w")) {
            return null;
        }
        cropSeiData.cropW = jSONObject.optInt("crop_w");
        if (!jSONObject.has("crop_h")) {
            return null;
        }
        cropSeiData.cropH = jSONObject.optInt("crop_h");
        if (!jSONObject.has("stride_w")) {
            return null;
        }
        cropSeiData.strideW = jSONObject.optInt("stride_w");
        if (!jSONObject.has("stride_h")) {
            return null;
        }
        cropSeiData.strideH = jSONObject.optInt("stride_h");
        return cropSeiData;
    }

    public static CropSeiData parseCropSeiFromStr(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("live_crop")) {
                return parseCropSei(jSONObject.getJSONObject("live_crop"));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isLegalCropSei() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.cropH;
        if (i6 <= 0 || (i = this.cropW) <= 0 || (i2 = this.strideW) <= 0 || (i3 = this.strideH) <= 0 || (i4 = this.cropX) < 0 || i4 > i2 || (i5 = this.cropY) < 0 || i5 > i3 || i > i2 || i6 > i3) {
            return false;
        }
        return i6 < i3 || i < i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CropSeiData cropSeiData = (CropSeiData) ZeusTransformUtils.preCheckCast(obj, CropSeiData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.cropX == cropSeiData.cropX && this.cropY == cropSeiData.cropY && this.cropW == cropSeiData.cropW && this.cropH == cropSeiData.cropH && this.strideW == cropSeiData.strideW && this.strideH == cropSeiData.strideH;
    }

    public int hashCode() {
        return Arrays.hashCode(new int[]{this.cropX, this.cropY, this.cropW, this.cropH, this.strideW, this.strideH});
    }

    public String toString() {
        return "CropSeiData{cropX=" + this.cropX + ", cropY=" + this.cropY + ", cropW=" + this.cropW + ", cropH=" + this.cropH + ", strideW=" + this.strideW + ", strideH=" + this.strideH + '}';
    }
}
