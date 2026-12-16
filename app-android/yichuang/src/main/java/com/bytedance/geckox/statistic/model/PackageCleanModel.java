package com.bytedance.geckox.statistic.model;

import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PackageCleanModel {
    public String accessKey;
    public String channel;
    public long cleanDuration;
    public String cleanGroup;
    public int cleanStrategy;
    public int cleanType;
    public int expireAge;
    public long id;
    public int reqType;
    public int statsType;

    public PackageCleanModel(String str, String str2, int i, int i2, long j, long j2, int i3, int i4) {
        this.channel = str2;
        this.accessKey = str;
        this.cleanType = i;
        this.cleanStrategy = i3;
        this.cleanDuration = j2;
        this.statsType = i2;
        this.id = j;
        this.reqType = i4;
    }

    public PackageCleanModel(String str, String str2, long j, int i, int i2, int i3, String str3) {
        this.accessKey = str;
        this.channel = str2;
        this.cleanDuration = j;
        this.statsType = i;
        this.expireAge = i2;
        this.cleanType = i3;
        this.cleanGroup = str3;
    }

    public void putDataToJson(JSONObject jSONObject) throws Exception {
        jSONObject.put("access_key", this.accessKey);
        jSONObject.put(Api.KEY_CHANNEL, this.channel);
        jSONObject.put("stats_type", this.statsType);
        jSONObject.put("clean_duration", this.cleanDuration);
        String str = this.cleanGroup;
        if (str == null) {
            str = "null";
        }
        jSONObject.put("clean_group", str);
        long j = this.id;
        if (j != 0) {
            jSONObject.put("id", j);
        }
        int i = this.reqType;
        if (i != 0) {
            jSONObject.put(Constants.PipelineBundleKey.REQ_TYPE, i);
        }
        int i2 = this.cleanType;
        if (i2 != 0) {
            jSONObject.put("clean_type", i2);
        }
        int i3 = this.cleanStrategy;
        if (i3 != 0) {
            jSONObject.put("clean_strategy", i3);
        }
        int i4 = this.expireAge;
        if (i4 != 0) {
            jSONObject.put("expire_age", i4);
        }
    }
}
