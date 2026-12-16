package com.bytedance.android.livesdkapi.message;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextPiece {

    @SerializedName("format")
    TextFormat format;

    @SerializedName("gift_value")
    TextPieceGift giftValue;

    @SerializedName("heart_value")
    TextPieceHeart heartValue;

    @SerializedName("image_value")
    TextPieceImage imageValue;

    @SerializedName("pattern_ref_value")
    TextPiecePatternRef patternRefValue;

    @SerializedName("string_value")
    String stringValue = "";

    @SerializedName("type")
    int type;

    @SerializedName("user_value")
    TextPieceUser userValue;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public TextFormat getFormat() {
        return this.format;
    }

    public String getFormatColor() {
        TextFormat textFormat = this.format;
        if (textFormat != null) {
            return textFormat.color;
        }
        return null;
    }

    public void setFormat(TextFormat textFormat) {
        this.format = textFormat;
    }

    public TextPieceUser getUserValue() {
        return this.userValue;
    }

    public void setUserValue(TextPieceUser textPieceUser) {
        this.userValue = textPieceUser;
    }

    public TextPieceGift getGiftValue() {
        return this.giftValue;
    }

    public void setGiftValue(TextPieceGift textPieceGift) {
        this.giftValue = textPieceGift;
    }

    public TextPieceHeart getHeartValue() {
        return this.heartValue;
    }

    public void setHeartValue(TextPieceHeart textPieceHeart) {
        this.heartValue = textPieceHeart;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public void setStringValue(String str) {
        this.stringValue = str;
    }

    public TextPiecePatternRef getPatternRefValue() {
        return this.patternRefValue;
    }

    public void setPatternRefValue(TextPiecePatternRef textPiecePatternRef) {
        this.patternRefValue = textPiecePatternRef;
    }

    public TextPieceImage getImageValue() {
        return this.imageValue;
    }

    public void setImageValue(TextPieceImage textPieceImage) {
        this.imageValue = textPieceImage;
    }
}
