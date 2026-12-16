package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: RemindMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dp extends i {

    @SerializedName("content")
    public String a;

    @SerializedName("notice_type")
    public int b;

    @SerializedName("style")
    public String c;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public Text d;

    @SerializedName("violation_reason")
    public Text e;

    @SerializedName("display_text")
    public Text f;

    @SerializedName("tips_title")
    public Text g;

    @SerializedName("tips_url")
    public String h;

    @SerializedName("notice_title")
    public Text i;

    @SerializedName("notice_content")
    public Text j;

    @SerializedName("notice_time")
    public int k;

    @SerializedName("limit_notice_key")
    public String l;

    @SerializedName("event_name")
    public String m;

    public dp() {
        this.type = MessageType.REMIND;
    }

    public void a(String str) {
        this.a = str;
    }

    public int a() {
        return this.b;
    }

    public void a(int i) {
        this.b = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
