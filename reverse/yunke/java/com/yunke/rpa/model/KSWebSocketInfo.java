package com.yunke.rpa.model;
public final class KSWebSocketInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String liveStreamId;
    private final int result;
    private final String token;
    private final java.util.List websocketUrls;

    static KSWebSocketInfo()
    {
        com.yunke.rpa.model.KSWebSocketInfo.CREATOR = new com.yunke.rpa.model.KSWebSocketInfo$Creator();
        return;
    }

    public KSWebSocketInfo(String p2, int p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "websocketUrls");
        this.token = p2;
        this.result = p3;
        this.liveStreamId = p4;
        this.websocketUrls = p5;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final String getLiveStreamId()
    {
        return this.liveStreamId;
    }

    public final int getResult()
    {
        return this.result;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final java.util.List getWebsocketUrls()
    {
        return this.websocketUrls;
    }

    public final void setLiveStreamId(String p1)
    {
        this.liveStreamId = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.token);
        p1.writeInt(this.result);
        p1.writeString(this.liveStreamId);
        p1.writeStringList(this.websocketUrls);
        return;
    }
}
