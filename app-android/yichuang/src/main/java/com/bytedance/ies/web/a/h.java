package com.bytedance.ies.web.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: JsMsg.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    public String a;
    public String b;
    public String c;
    public JSONObject d;
    public int e;
    public String f;
    public String g;
    public String h;
    public boolean i = true;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("JsMsg{type='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", callback_id='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", func='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", params=");
        sb.append(this.d);
        sb.append(", version=");
        sb.append(this.e);
        sb.append(", namespace=");
        sb.append(this.f);
        sb.append(", iFrameUrl=");
        sb.append(this.g);
        sb.append(", permissionGroup=");
        sb.append(TextUtils.isEmpty(this.h) ? "" : this.h);
        sb.append('}');
        return sb.toString();
    }
}
