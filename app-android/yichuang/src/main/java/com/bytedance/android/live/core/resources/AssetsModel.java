package com.bytedance.android.live.core.resources;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AssetsModel {
    public static final int DOWNLOAD_TYPE_NO = 2;
    public static final int DOWNLOAD_TYPE_UNKONW = 0;
    public static final int DOWNLOAD_TYPE_YES = 1;
    private static final int NUM_31 = 31;
    private static final int NUM_32 = 32;
    public static final int RESOURCE_TYPE_ENTER_WEBP = 6;
    public static final int RESOURCE_TYPE_LOKI = 8;
    public static final int RESOURCE_TYPE_LOTTIE = 2;
    public static final int RESOURCE_TYPE_MP4 = 4;
    public static final int RESOURCE_TYPE_STICKER = 5;
    public static final int RESOURCE_TYPE_WEBP = 1;

    @SerializedName("describe")
    private String describe;

    @SerializedName("download_type")
    private int downloadType;

    @SerializedName("id")
    private long id;

    @SerializedName("md5")
    private String md5;

    @SerializedName("model_requirements")
    public List<String> modelRequirements;

    @SerializedName("name")
    private String name;

    @SerializedName("resource_url")
    private a resourceModel;

    @SerializedName("resource_type")
    private int resourceType;

    @SerializedName("resource_uri")
    private String resourceUri;

    @SerializedName("size")
    private long size;

    public long getId() {
        return this.id;
    }

    @SerializedName("id")
    public void setId(long j) {
        this.id = j;
    }

    public String getName() {
        return this.name;
    }

    @SerializedName("name")
    public void setName(String str) {
        this.name = str;
    }

    public String getDescribe() {
        return this.describe;
    }

    @SerializedName("describe")
    public void setDescribe(String str) {
        this.describe = str;
    }

    public String getMD5() {
        return this.md5;
    }

    @SerializedName("md5")
    public void setMD5(String str) {
        this.md5 = str;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    @SerializedName("resource_type")
    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public String getResourceUri() {
        return this.resourceUri;
    }

    @SerializedName("resource_uri")
    public void setResourceUri(String str) {
        this.resourceUri = str;
    }

    public a getResourceModel() {
        return this.resourceModel;
    }

    @SerializedName("resource_url")
    public void setResourceModel(a aVar) {
        this.resourceModel = aVar;
    }

    public long getSize() {
        return this.size;
    }

    @SerializedName("size")
    public void setSize(long j) {
        this.size = j;
    }

    public int getDownloadType() {
        return this.downloadType;
    }

    @SerializedName("download_type")
    public void setDownloadType(int i) {
        this.downloadType = i;
    }

    public boolean equals(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, AssetsModel.class)) {
            return false;
        }
        AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(obj, AssetsModel.class, "com.byted.broadcast.lite");
        return this.id == assetsModel.id && this.md5.equals(assetsModel.getMD5()) && this.name.equals(assetsModel.getName()) && this.describe.equals(assetsModel.getDescribe()) && this.resourceType == assetsModel.getResourceType() && this.resourceUri.equals(assetsModel.getResourceUri()) && this.size == assetsModel.getSize() && this.downloadType == assetsModel.getDownloadType();
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.describe;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.md5;
        int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.resourceType) * 31;
        String str4 = this.resourceUri;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        a aVar = this.resourceModel;
        int hashCode5 = (hashCode4 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        long j2 = this.size;
        return ((hashCode5 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.downloadType;
    }
}
