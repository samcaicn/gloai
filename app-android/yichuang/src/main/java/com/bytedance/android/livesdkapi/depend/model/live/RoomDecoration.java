package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomDecoration {
    public static final int SUB_TYPE_RESERVE = 2;
    public static final int SUB_TYPE_TIME = 1;
    public static final int TYPE_IMAGE = 2;
    public static final int TYPE_TEXT = 1;

    @SerializedName("content")
    String content;

    @SerializedName("id")
    long id;

    @SerializedName("image")
    ImageModel image;

    @SerializedName("input_rect")
    int[] inputRect;

    @SerializedName("kind")
    int kind;

    @SerializedName("max_length")
    int maxLength;

    @SerializedName("reservation")
    Reservation reservation;

    @SerializedName("h")
    int screenHeight;

    @SerializedName("w")
    int screenWidth;
    public TextComposeOption selectedComposeOption;

    @SerializedName("sit_rect")
    List<Double> sit_rect;

    @SerializedName("sub_type")
    int subType;

    @SerializedName("text_color")
    String textColor;

    @SerializedName("tag")
    public List<TextComposeOption> textComposeOptions;

    @SerializedName("text_size")
    int textSize;

    @SerializedName("type")
    int type;

    @SerializedName("x")
    int x;

    @SerializedName("y")
    int y;

    public RoomDecoration() {
        this.x = -1;
        this.y = -1;
    }

    public RoomDecoration(RoomDecoration roomDecoration) {
        this.x = -1;
        this.y = -1;
        this.image = roomDecoration.image;
        this.textColor = roomDecoration.textColor;
        this.textSize = roomDecoration.textSize;
        this.content = roomDecoration.content;
        this.maxLength = roomDecoration.maxLength;
        this.inputRect = roomDecoration.inputRect;
        this.type = roomDecoration.type;
        this.id = roomDecoration.id;
        this.x = roomDecoration.x;
        this.y = roomDecoration.y;
        this.screenWidth = roomDecoration.screenWidth;
        this.screenHeight = roomDecoration.screenHeight;
        this.subType = roomDecoration.subType;
        this.reservation = roomDecoration.reservation;
        this.selectedComposeOption = roomDecoration.selectedComposeOption;
    }

    public ImageModel getImage() {
        return this.image;
    }

    public void setImage(ImageModel imageModel) {
        this.image = imageModel;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(int i) {
        this.maxLength = i;
    }

    public int[] getInputRect() {
        return this.inputRect;
    }

    public void setInputRect(int[] iArr) {
        this.inputRect = iArr;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public int getX() {
        return this.x;
    }

    @SerializedName("x")
    public void setX(int i) {
        this.x = i;
    }

    public int getY() {
        return this.y;
    }

    @SerializedName("y")
    public void setY(int i) {
        this.y = i;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    @SerializedName("w")
    public void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    @SerializedName("h")
    public void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public List<Double> getSit_rect() {
        return this.sit_rect;
    }

    @SerializedName("sit_rect")
    public void setSit_rect(List<Double> list) {
        this.sit_rect = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int getKind() {
        return this.kind;
    }

    @SerializedName("kind")
    public void setKind(int i) {
        this.kind = i;
    }

    public int getSubType() {
        return this.subType;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public Reservation getReservation() {
        return this.reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public boolean isTextSticker() {
        return this.type == 1;
    }

    public boolean isTimeDecoration() {
        TextComposeOption textComposeOption;
        return isLegacyTimeDecoration() || ((textComposeOption = this.selectedComposeOption) != null && textComposeOption.isTimeText());
    }

    public boolean isLegacyTimeDecoration() {
        return this.type == 1 && this.subType == 1;
    }

    public boolean isReserveDecoration() {
        return this.type == 1 && this.subType == 2 && this.reservation != null;
    }

    public boolean isComposeSticker() {
        List<TextComposeOption> list = this.textComposeOptions;
        return list != null && list.size() > 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TextComposeOption {
        public static final int TYPE_CUSTOM_EDIT = 2;
        public static final int TYPE_TIME = 1;

        @SerializedName("content")
        String content;
        public String customText;

        @SerializedName(AppConstants.BUNDLE_TITLE)
        String title;

        @SerializedName("type")
        int type;

        public int getType() {
            return this.type;
        }

        public String getTitle() {
            return this.title;
        }

        public String getContent() {
            return this.content;
        }

        public boolean isCustomEdit() {
            return this.type == 2;
        }

        public boolean isTimeText() {
            return this.type == 1;
        }
    }
}
