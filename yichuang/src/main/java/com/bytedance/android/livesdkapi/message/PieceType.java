package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum PieceType {
    UNKNOWN(0, ""),
    STRING(1, "string"),
    USER(11, "user"),
    GIFT(12, "gift"),
    HEART(13, "heart"),
    PATTERN_REF(14, "pref"),
    IMAGE(15, "image");

    private int pieceType;
    private String tag;

    public static PieceType valueOf(String str) {
        return (PieceType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PieceType.class, str), PieceType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    PieceType(int i, String str) {
        this.pieceType = i;
        this.tag = str;
    }

    public int getPieceType() {
        return this.pieceType;
    }

    public String getTag() {
        return this.tag;
    }
}
