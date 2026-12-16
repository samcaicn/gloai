package com.bytedance.android.livesdkapi.message;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ProtoMessageFetchResult {

    @SerializedName("cursor")
    public String cursor;

    @SerializedName("fetch_interval")
    public long fetchInterval;

    @SerializedName("fetch_type")
    public int fetchType;

    @SerializedName("heartbeat_duration")
    public long heartbeatDuration;

    @SerializedName("internal_ext")
    public String internalExt;

    @SerializedName("messages")
    public List<BaseProtoMessage> messages;

    @SerializedName("need_ack")
    public boolean needAck;

    @SerializedName("now")
    public long now;

    @SerializedName("push_server")
    public String pushServer;

    @SerializedName("route_params")
    public Map<String, String> routeParams;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class BaseProtoMessage {

        @SerializedName("method")
        public String method;

        @SerializedName("msg_id")
        public long msgId;

        @SerializedName("msg_type")
        public int msgType;

        @SerializedName("payload")
        public byte[] payload;
    }
}
