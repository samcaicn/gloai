package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: FansclubGuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am extends i {

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public Text a;

    @SerializedName("sub_title")
    public Text b;

    public am() {
        setType(MessageType.FANS_CLUB_GUIDE);
    }
}
