package com.bytedance.android.livesdk.message.model;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DiggMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ae extends i {

    @SerializedName("color")
    int a;

    @SerializedName("user")
    User b;

    @SerializedName("icon")
    String c;

    public ae() {
        this.type = MessageType.DIGG;
    }

    public User a() {
        return this.b;
    }

    public String b() {
        if (MessageStyleFormatter.e()) {
            return com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_anchor_text_v2, "string", "ttlive_digg_anchor_text_v2"));
        }
        return com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_anchor_text, "string", "ttlive_digg_anchor_text"));
    }

    public String c() {
        if (MessageStyleFormatter.e()) {
            return com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_audience_text_v2, "string", "ttlive_digg_audience_text_v2"));
        }
        return com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_audience_text, "string", "ttlive_digg_audience_text"));
    }

    public boolean a(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (hVar2 == null || this.b == null) {
            return false;
        }
        return TextUtils.equals(hVar2.getId(), this.b.getId());
    }

    public boolean canText() {
        return this.b != null;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
