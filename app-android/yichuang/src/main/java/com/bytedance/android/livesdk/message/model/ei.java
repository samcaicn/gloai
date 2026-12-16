package com.bytedance.android.livesdk.message.model;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SocialMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ei extends i {

    @SerializedName("action")
    long a;

    @SerializedName("user")
    User b;

    @SerializedName("share_target")
    String c;

    @SerializedName("share_type")
    long d;

    public ei() {
        this.type = MessageType.SOCIAL;
    }

    public long a() {
        return this.a;
    }

    public User b() {
        return this.b;
    }

    public void a(User user) {
        this.b = user;
    }

    public String c() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int i = (int) this.a;
        if (i != 1) {
            return i != 3 ? "" : ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_share, "string", "ttlive_live_user_share"));
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_follow, "string", "ttlive_live_user_follow"));
    }

    public boolean canText() {
        return this.b != null;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
