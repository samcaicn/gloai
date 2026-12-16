package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserPrivilegeChangeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class et extends i {

    @SerializedName("user_privilege_type")
    public int a;

    @SerializedName("user_open_id")
    public String b;

    @SerializedName("avatar_border")
    public ImageModel c;

    @SerializedName("thumb_avatar_border")
    public ImageModel d;

    public et() {
        setType(MessageType.USER_PRIVILEGE_CHANGE);
    }

    /* compiled from: UserPrivilegeChangeMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        Unknown(0),
        AvatarBorder(1);

        public final int c;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.c = i;
        }
    }
}
