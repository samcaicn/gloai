package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.Logger;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkMicSignalMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cd extends i {

    @SerializedName("content")
    String a;
    private com.bytedance.android.livesdk.message.f b;

    public cd() {
        this.type = MessageType.LINK_MIC_SIGNAL;
    }

    public String a() {
        return this.a;
    }

    public com.bytedance.android.livesdk.message.f b() {
        com.bytedance.android.livesdk.message.f fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        try {
            com.bytedance.android.livesdk.message.f fVar2 = (com.bytedance.android.livesdk.message.f) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.a.replaceAll("\\\\", ""), com.bytedance.android.livesdk.message.f.class), com.bytedance.android.livesdk.message.f.class, "com.byted.broadcast.lite");
            this.b = fVar2;
            return fVar2;
        } catch (Exception e) {
            Logger.e(e.toString());
            return null;
        }
    }
}
