package com.bytedance.android.livesdkapi.depend.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FirstChargeCheck implements Parcelable {
    public static final Parcelable.Creator<FirstChargeCheck> CREATOR = new Parcelable.Creator<FirstChargeCheck>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FirstChargeCheck createFromParcel(Parcel parcel) {
            return new FirstChargeCheck(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FirstChargeCheck[] newArray(int i) {
            return new FirstChargeCheck[i];
        }
    };

    @SerializedName("diamond")
    List<ChargeDeal> chargeDealSet;

    @SerializedName("extra")
    FirstChargeCheckExtra extra;

    @SerializedName("first_charge_package")
    List<FirstChargePackage> firstChargePackage;

    @SerializedName("is_first_charge")
    private boolean isFirstCharge;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FirstChargeCheck(Parcel parcel) {
        this.isFirstCharge = parcel.readByte() != 0;
        this.chargeDealSet = parcel.createTypedArrayList(ChargeDeal.CREATOR);
        this.extra = (FirstChargeCheckExtra) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FirstChargeCheckExtra.class.getClassLoader()), FirstChargeCheckExtra.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.firstChargePackage = parcel.createTypedArrayList(FirstChargePackage.CREATOR);
    }

    public FirstChargeCheck() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isFirstCharge ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.chargeDealSet);
        parcel.writeParcelable(this.extra, i);
        parcel.writeTypedList(this.firstChargePackage);
    }

    public List<FirstChargePackage> getFirstChargePackage() {
        return this.firstChargePackage;
    }

    public FirstChargeCheckExtra getExtra() {
        return this.extra;
    }

    public boolean isFirstCharge() {
        return this.isFirstCharge;
    }

    public List<ChargeDeal> getChargeDealSet() {
        return this.chargeDealSet;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FirstChargeCheckExtra implements Parcelable {
        public static final Parcelable.Creator<FirstChargeCheckExtra> CREATOR = new Parcelable.Creator<FirstChargeCheckExtra>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.FirstChargeCheckExtra.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargeCheckExtra createFromParcel(Parcel parcel) {
                return new FirstChargeCheckExtra(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargeCheckExtra[] newArray(int i) {
                return new FirstChargeCheckExtra[i];
            }
        };
        public static final int TYPE_NEWS_GIFT = 3;
        public static final int TYPE_ONE_CENT = 4;

        @SerializedName("gift_img")
        ImageModel giftImg;

        @SerializedName("giving_desc")
        String givingDesc;

        @SerializedName("intro_bg_img")
        FlexImageStruct introBgImg;

        @SerializedName("intro_charge_btn_text")
        String introChargeBtnText;

        @SerializedName("new_panel_bottom_bg_img")
        FlexImageStruct newPanelBottomBgImg;

        @SerializedName("panel_bottom_bg_img")
        FlexImageStruct panelBottomBgImg;

        @SerializedName("panel_bottom_desc")
        List<RichTextModel> panelBottomDesc;

        @SerializedName("panel_bottom_scheme_url")
        String panelBottomSchemeUrl;

        @SerializedName("panel_top_bg_img")
        FlexImageStruct panelTopBgImg;

        @SerializedName("panel_top_desc")
        List<RichTextModel> panelTopDesc;

        @SerializedName("panel_top_img")
        ImageModel panelTopImg;

        @SerializedName("room_charge_btn_img")
        FlexImageStruct roomChargeBtnImg;

        @SerializedName("room_charge_btn_static_img")
        FlexImageStruct roomChargeBtnStaticImg;

        @SerializedName("room_charge_type")
        int roomChargeType;

        @SerializedName("rule")
        List<String> rule;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FirstChargeCheckExtra() {
        }

        public FirstChargeCheckExtra(Parcel parcel) {
            this.givingDesc = parcel.readString();
            this.giftImg = (ImageModel) ZeusTransformUtils.preCheckCast(parcel.readParcelable(ImageModel.class.getClassLoader()), ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.panelTopImg = (ImageModel) ZeusTransformUtils.preCheckCast(parcel.readParcelable(ImageModel.class.getClassLoader()), ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.rule = parcel.createStringArrayList();
            this.panelBottomDesc = parcel.createTypedArrayList(RichTextModel.CREATOR);
            this.panelBottomBgImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.panelTopBgImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.panelTopDesc = parcel.createTypedArrayList(RichTextModel.CREATOR);
            this.newPanelBottomBgImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.roomChargeBtnImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.introBgImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.introChargeBtnText = parcel.readString();
            this.panelBottomSchemeUrl = parcel.readString();
            this.roomChargeBtnStaticImg = (FlexImageStruct) ZeusTransformUtils.preCheckCast(parcel.readParcelable(FlexImageStruct.class.getClassLoader()), FlexImageStruct.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.roomChargeType = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.givingDesc);
            parcel.writeParcelable(this.giftImg, i);
            parcel.writeParcelable(this.panelTopImg, i);
            parcel.writeStringList(this.rule);
            parcel.writeTypedList(this.panelBottomDesc);
            parcel.writeParcelable(this.panelBottomBgImg, i);
            parcel.writeParcelable(this.panelTopBgImg, i);
            parcel.writeTypedList(this.panelTopDesc);
            parcel.writeParcelable(this.newPanelBottomBgImg, i);
            parcel.writeParcelable(this.roomChargeBtnImg, i);
            parcel.writeParcelable(this.introBgImg, i);
            parcel.writeString(this.introChargeBtnText);
            parcel.writeString(this.panelBottomSchemeUrl);
            parcel.writeParcelable(this.roomChargeBtnStaticImg, i);
            parcel.writeInt(this.roomChargeType);
        }

        public String getGivingDesc() {
            return this.givingDesc;
        }

        public ImageModel getGiftImg() {
            return this.giftImg;
        }

        public ImageModel getPanelTopImg() {
            return this.panelTopImg;
        }

        public List<String> getRule() {
            return this.rule;
        }

        public List<RichTextModel> getPanelBottomDesc() {
            return this.panelBottomDesc;
        }

        public ImageModel getPanelBottomBgImg() {
            FlexImageStruct flexImageStruct = this.panelBottomBgImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.panelBottomBgImg.urlList);
            }
            return null;
        }

        public ImageModel getPanelTopBgImg() {
            FlexImageStruct flexImageStruct = this.panelTopBgImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.panelTopBgImg.urlList);
            }
            return null;
        }

        public List<RichTextModel> getPanelTopDesc() {
            return this.panelTopDesc;
        }

        public ImageModel getNewPanelBottomBgImg() {
            FlexImageStruct flexImageStruct = this.newPanelBottomBgImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.newPanelBottomBgImg.urlList);
            }
            return null;
        }

        public ImageModel getRoomChargeBtnImg() {
            FlexImageStruct flexImageStruct = this.roomChargeBtnImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.roomChargeBtnImg.urlList);
            }
            return null;
        }

        public ImageModel getIntroBgImg() {
            FlexImageStruct flexImageStruct = this.introBgImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.introBgImg.urlList);
            }
            return null;
        }

        public String getIntroChargeBtnText() {
            return this.introChargeBtnText;
        }

        public String getPanelBottomSchemeUrl() {
            return this.panelBottomSchemeUrl;
        }

        public ImageModel getRoomChargeBtnStaticImg() {
            FlexImageStruct flexImageStruct = this.roomChargeBtnStaticImg;
            if (flexImageStruct != null) {
                return new ImageModel(flexImageStruct.uri, this.roomChargeBtnStaticImg.urlList);
            }
            return null;
        }

        public int getRoomChargeType() {
            return this.roomChargeType;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class RichTextModel implements Parcelable {
            public static final Parcelable.Creator<RichTextModel> CREATOR = new Parcelable.Creator<RichTextModel>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public RichTextModel createFromParcel(Parcel parcel) {
                    return new RichTextModel(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public RichTextModel[] newArray(int i) {
                    return new RichTextModel[i];
                }
            };
            public static final String IMG_MODEL = "img";
            public static final String RICH_TEXT_MODEL = "rich_text";
            public static final String TEXT_MODEL = "text";

            @SerializedName("font_color")
            String fontColor;

            @SerializedName("font_size")
            long fontSize;

            @SerializedName(IMG_MODEL)
            ImageModel img;

            @SerializedName(TEXT_MODEL)
            String text;

            @SerializedName("type")
            String type;

            @SerializedName("weight")
            int weight;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public RichTextModel() {
            }

            public RichTextModel(Parcel parcel) {
                this.type = parcel.readString();
                this.text = parcel.readString();
                this.img = (ImageModel) ZeusTransformUtils.preCheckCast(parcel.readParcelable(ImageModel.class.getClassLoader()), ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.fontSize = parcel.readLong();
                this.fontColor = parcel.readString();
                this.weight = parcel.readInt();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeString(this.type);
                parcel.writeString(this.text);
                parcel.writeParcelable(this.img, i);
                parcel.writeLong(this.fontSize);
                parcel.writeString(this.fontColor);
                parcel.writeInt(this.weight);
            }

            public String getType() {
                return this.type;
            }

            public String getText() {
                return this.text;
            }

            public ImageModel getImg() {
                return this.img;
            }

            public long getFontSize() {
                return this.fontSize;
            }

            public String getFontColor() {
                return this.fontColor;
            }

            public int getWeight() {
                return this.weight;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FirstChargePackage implements Parcelable {
        public static final Parcelable.Creator<FirstChargePackage> CREATOR = new Parcelable.Creator<FirstChargePackage>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.FirstChargePackage.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargePackage createFromParcel(Parcel parcel) {
                return new FirstChargePackage(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargePackage[] newArray(int i) {
                return new FirstChargePackage[i];
            }
        };

        @SerializedName("diamond_id")
        int diamondId;

        @SerializedName("item")
        List<FirstChargePackageItem> item;

        @SerializedName(AppConstants.BUNDLE_TITLE)
        String title;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FirstChargePackage() {
        }

        public FirstChargePackage(Parcel parcel) {
            this.title = parcel.readString();
            this.diamondId = parcel.readInt();
            this.item = parcel.createTypedArrayList(FirstChargePackageItem.CREATOR);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.title);
            parcel.writeInt(this.diamondId);
            parcel.writeTypedList(this.item);
        }

        public int getDiamondId() {
            return this.diamondId;
        }

        public String getTitle() {
            return this.title;
        }

        public List<FirstChargePackageItem> getItem() {
            return this.item;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FirstChargePackageItem implements Parcelable {
        public static final Parcelable.Creator<FirstChargePackageItem> CREATOR = new Parcelable.Creator<FirstChargePackageItem>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.FirstChargePackageItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargePackageItem createFromParcel(Parcel parcel) {
                return new FirstChargePackageItem(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FirstChargePackageItem[] newArray(int i) {
                return new FirstChargePackageItem[i];
            }
        };

        @SerializedName("desc")
        String desc;

        @SerializedName("elide_desc")
        String elideDesc;

        @SerializedName(FirstChargeCheckExtra.RichTextModel.IMG_MODEL)
        ImageModel img;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FirstChargePackageItem() {
        }

        public FirstChargePackageItem(Parcel parcel) {
            this.img = (ImageModel) ZeusTransformUtils.preCheckCast(parcel.readParcelable(ImageModel.class.getClassLoader()), ImageModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.desc = parcel.readString();
            this.elideDesc = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.img, i);
            parcel.writeString(this.desc);
            parcel.writeString(this.elideDesc);
        }

        public ImageModel getImg() {
            return this.img;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getElideDesc() {
            return this.elideDesc;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FlexImageStruct implements Parcelable {
        public static final Parcelable.Creator<FlexImageStruct> CREATOR = new Parcelable.Creator<FlexImageStruct>() { // from class: com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck.FlexImageStruct.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FlexImageStruct createFromParcel(Parcel parcel) {
                return new FlexImageStruct(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FlexImageStruct[] newArray(int i) {
                return new FlexImageStruct[i];
            }
        };

        @SerializedName("flex_setting")
        List<Long> flexSetting;

        @SerializedName(AppConstants.BUNDLE_URI)
        String uri;

        @SerializedName("url_list")
        List<String> urlList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FlexImageStruct() {
        }

        public FlexImageStruct(Parcel parcel) {
            this.urlList = parcel.createStringArrayList();
            this.uri = parcel.readString();
            ArrayList arrayList = new ArrayList();
            this.flexSetting = arrayList;
            parcel.readList(arrayList, Long.class.getClassLoader());
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public String getUri() {
            return this.uri;
        }

        public List<Long> getFlexSetting() {
            return this.flexSetting;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStringList(this.urlList);
            parcel.writeString(this.uri);
            parcel.writeList(this.flexSetting);
        }
    }
}
