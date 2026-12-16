package com.bytedance.android.livesdk.ao;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Set;

/* compiled from: LiveDnsConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("pull_stream_host")
    public Map<String, Set<String>> a = null;

    @SerializedName("push_stream_host")
    public Map<String, Set<String>> b = null;

    @SerializedName("dns_ttl")
    public long c = 0;

    @SerializedName("enable_http_dns")
    public boolean d = true;

    @SerializedName("enable_node_sort")
    public boolean e = true;

    @SerializedName("enable_ping")
    public boolean f = true;

    @SerializedName("enable_tt_httpdns")
    public boolean g = false;
}
