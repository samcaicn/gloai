package com.yunke.api.live.model;
public final class YKDanmakuMessage extends com.yunke.api.live.model.BaseMessageNano {
    private final String text;

    public YKDanmakuMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.text = p2;
        return;
    }

    public final String getText()
    {
        return this.text;
    }

    public String toString()
    {
        String v0_0 = this.isAnchor();
        String v1 = this.getUserName();
        String v2 = this.getUserId();
        String v5_3 = this.text;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("YKDanmakuMessage(isAnchor=");
        v3_1.append(v0_0);
        v3_1.append(", userName=");
        v3_1.append(v1);
        v3_1.append(", userId=");
        v3_1.append(v2);
        v3_1.append(", text=\'");
        v3_1.append(v5_3);
        v3_1.append("\')");
        return v3_1.toString();
    }
}
