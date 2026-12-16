package com.bytedance.android.livesdk.message.model;

import android.content.Context;
import android.content.res.Resources;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ControlMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aa extends i {

    @SerializedName("action")
    int a;

    @SerializedName("tips")
    String b;

    @SerializedName("extra")
    a c;

    public aa() {
        this.type = MessageType.CONTROL;
    }

    public int a() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public String b() {
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        int i = this.a;
        if (i != 1) {
            return i != 2 ? "" : resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_resume, "string", "ttlive_live_resume"));
        }
        return resources.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_pause, "string", "ttlive_live_pause"));
    }

    public String c() {
        return this.b;
    }

    public a d() {
        return this.c;
    }

    public boolean canText() {
        return !StringUtils.isEmpty(b());
    }

    /* compiled from: ControlMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("ban_info_url")
        String a;

        @SerializedName("reason_no")
        long b;

        @SerializedName(IHostAction.BUNDLE_TITLE)
        Text c;

        @SerializedName("violation_reason")
        Text d;

        @SerializedName("content")
        Text e;

        @SerializedName("source")
        String f;

        public String a() {
            return this.f;
        }
    }
}
