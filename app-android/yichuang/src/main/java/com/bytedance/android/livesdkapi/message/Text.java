package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Text {

    @SerializedName("default_format")
    TextFormat defaultFormat;

    @SerializedName("default_pattern")
    String defaultPattern;

    @SerializedName(Api.KEY_ENCRYPT_RESP_KEY)
    String key;

    @SerializedName("pieces")
    List<TextPiece> pieces;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getDefaultPattern() {
        return this.defaultPattern;
    }

    public void setDefaultPattern(String str) {
        this.defaultPattern = str;
    }

    public TextFormat getDefaultFormat() {
        return this.defaultFormat;
    }

    public String getDefaultColor() {
        TextFormat textFormat = this.defaultFormat;
        if (textFormat != null) {
            return textFormat.color;
        }
        return null;
    }

    public void setDefaultFormat(TextFormat textFormat) {
        this.defaultFormat = textFormat;
    }

    public List<TextPiece> getPieces() {
        return this.pieces;
    }

    public void setPieces(List<TextPiece> list) {
        this.pieces = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
