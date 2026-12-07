package com.yunke.api.live.model;
public final class YKFollowMessage extends com.yunke.api.live.model.BaseMessageNano {

    public YKFollowMessage()
    {
        return;
    }

    public String toString()
    {
        String v0_0 = this.isAnchor();
        String v1 = this.getUserName();
        String v4_3 = this.getUserId();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("YKFollowMessage(isAnchor=");
        v2_1.append(v0_0);
        v2_1.append(", userName=");
        v2_1.append(v1);
        v2_1.append(", userId=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
