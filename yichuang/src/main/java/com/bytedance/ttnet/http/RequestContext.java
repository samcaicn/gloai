package com.bytedance.ttnet.http;

import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RequestContext extends BaseRequestContext {
    public int cdn_request_num;
    public long decode_time;
    public boolean force_no_https;
    public JSONObject headers;
    public int https_to_http;
    public String local_sign;
    public String ss_sign;
    public boolean using_https;
    public int https_fail_times = -1;
    public boolean need_header = false;
    public boolean body_is_json = false;
}
