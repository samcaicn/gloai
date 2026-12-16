package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: QuizResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class di {

    @SerializedName(IHostAction.BUNDLE_TITLE)
    String a;

    @SerializedName("result")
    Text b;

    @SerializedName("gain")
    Text c;

    public void setResult(Text text) {
        this.b = text;
    }
}
