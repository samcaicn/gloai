package com.bytedance.android.live.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ImageModel implements Parcelable {
    public static final Parcelable.Creator<ImageModel> CREATOR = new Parcelable.Creator<ImageModel>() { // from class: com.bytedance.android.live.base.model.ImageModel.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageModel createFromParcel(Parcel parcel) {
            return new ImageModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageModel[] newArray(int i) {
            return new ImageModel[i];
        }
    };
    private static final int HASH_CODE_31 = 31;

    @SerializedName("avg_color")
    public String avgColor;

    @SerializedName("content")
    a content;

    @SerializedName("height")
    public int height;
    private String iconStub;

    @SerializedName("image_type")
    int imageType;

    @SerializedName("is_animated")
    boolean isAnimated;
    private boolean isFeedCandidate;
    private boolean isLoaded;
    private boolean isMonitored;

    @SerializedName("uri")
    public String mUri;

    @SerializedName("url_list")
    public List<String> mUrls;

    @SerializedName("open_web_url")
    public String schema;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageModel(Parcel parcel) {
        this.mUrls = new ArrayList();
        this.mUri = parcel.readString();
        this.mUrls = parcel.createStringArrayList();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.schema = parcel.readString();
        this.imageType = parcel.readInt();
        this.content = (a) ZeusTransformUtils.preCheckCast(parcel.readParcelable(a.class.getClassLoader()), a.class, "com.byted.broadcast.lite");
        this.isAnimated = parcel.readByte() != 0;
        this.isLoaded = parcel.readByte() != 0;
        this.isMonitored = parcel.readByte() != 0;
        this.isFeedCandidate = parcel.readByte() != 0;
    }

    @SerializedName("uri")
    public String getUri() {
        return this.mUri;
    }

    @SerializedName("uri")
    public void setUri(String str) {
        this.mUri = str;
    }

    @SerializedName("url_list")
    public List<String> getUrls() {
        return this.mUrls;
    }

    @SerializedName("url_list")
    public void setUrls(List<String> list) {
        this.mUrls = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @SerializedName("open_web_url")
    public String getSchema() {
        return this.schema;
    }

    @SerializedName("open_web_url")
    public void setSchema(String str) {
        this.schema = str;
    }

    @SerializedName("image_type")
    public int getImageType() {
        return this.imageType;
    }

    @SerializedName("image_type")
    public void setImageType(int i) {
        this.imageType = i;
    }

    @SerializedName("content")
    public a getImageContent() {
        return this.content;
    }

    @SerializedName("content")
    public void setContent(a aVar) {
        this.content = aVar;
    }

    @SerializedName("is_animated")
    public boolean isAnimated() {
        return this.isAnimated;
    }

    @SerializedName("is_animated")
    public void setAnimated(boolean z) {
        this.isAnimated = z;
    }

    public String getIconStub() {
        return this.iconStub;
    }

    public void setIconStub(String str) {
        this.iconStub = str;
    }

    public boolean isLoaded() {
        return this.isLoaded;
    }

    public void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    public boolean isMonitored() {
        return this.isMonitored;
    }

    public void setMonitored(boolean z) {
        this.isMonitored = z;
    }

    public boolean isFeedCandidate() {
        return this.isFeedCandidate;
    }

    public void setFeedCandidate(boolean z) {
        this.isFeedCandidate = z;
    }

    public static String toJsonString(ImageModel imageModel) {
        return imageModel == null ? "" : GsonHelper.get().toJson(imageModel);
    }

    public static ImageModel fromJson(JSONObject jSONObject) {
        return (ImageModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(jSONObject.toString(), ImageModel.class), ImageModel.class, "com.byted.broadcast.lite");
    }

    public static ImageModel fromJson(String str) {
        return (ImageModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, ImageModel.class), ImageModel.class, "com.byted.broadcast.lite");
    }

    public ImageModel() {
        this.mUrls = new ArrayList();
    }

    public ImageModel(String str, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.mUrls = new ArrayList();
        this.mUri = str;
        this.mUrls = list2;
    }

    public ImageModel(String str, List<String> list, String str2) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.mUrls = new ArrayList();
        this.mUri = str;
        this.mUrls = list2;
        this.schema = str2;
    }

    public boolean isValid() {
        List<String> list = this.mUrls;
        return list != null && list.size() > 0;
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

    public String getAvgColor() {
        return this.avgColor;
    }

    public void setAvgColor(String str) {
        this.avgColor = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"uri\":");
        sb.append("\"");
        String str = this.mUri;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\",\"image_type\":");
        sb.append("\"");
        String str2 = this.schema;
        sb.append(str2 != null ? str2 : "");
        sb.append("\",\"url_list\":[");
        List<String> list = this.mUrls;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append("\"");
                sb.append((String) ZeusTransformUtils.preCheckCast(this.mUrls.get(i), String.class, "com.byted.broadcast.lite"));
                sb.append("\"");
                if (i != size - 1) {
                    sb.append(",");
                }
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(obj, ImageModel.class, "com.byted.broadcast.lite");
        return this.width == imageModel.width && this.height == imageModel.height && equals(this.avgColor, imageModel.avgColor) && equals(this.mUri, imageModel.mUri) && equals(this.mUrls, imageModel.mUrls);
    }

    public boolean equalsOnlyUri(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return equals(this.mUri, ((ImageModel) ZeusTransformUtils.preCheckCast(obj, ImageModel.class, "com.byted.broadcast.lite")).mUri);
    }

    public int hashCode() {
        return hash(this.avgColor, this.mUri, this.mUrls, Integer.valueOf(this.width), Integer.valueOf(this.height));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mUri);
        parcel.writeStringList(this.mUrls);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.schema);
        parcel.writeInt(this.imageType);
        parcel.writeParcelable(this.content, i);
        parcel.writeByte(this.isAnimated ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLoaded ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMonitored ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFeedCandidate ? (byte) 1 : (byte) 0);
    }

    public static ImageModel genBy(String str) {
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(Collections.singletonList(str));
        return imageModel;
    }

    private static int hash(Object... objArr) {
        if (objArr == null) {
            return 0;
        }
        int length = objArr.length;
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            i = (i * 31) + (obj == null ? 0 : obj.hashCode());
        }
        return i;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.bytedance.android.live.base.model.ImageModel.a.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i) {
                return new a[i];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("name")
        String f2154a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("font_color")
        String f2155b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("level")
        long f2156c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public a() {
        }

        public a(Parcel parcel) {
            this.f2154a = parcel.readString();
            this.f2155b = parcel.readString();
            this.f2156c = parcel.readLong();
        }

        public String a() {
            return this.f2154a;
        }

        public String b() {
            return this.f2155b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2154a);
            parcel.writeString(this.f2155b);
            parcel.writeLong(this.f2156c);
        }

        public static boolean a(a aVar) {
            return (aVar == null || TextUtils.isEmpty(aVar.a()) || TextUtils.isEmpty(aVar.b())) ? false : true;
        }
    }

    private static boolean equals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public ImageModel copy() {
        return fromJson(toJsonString(this));
    }
}
