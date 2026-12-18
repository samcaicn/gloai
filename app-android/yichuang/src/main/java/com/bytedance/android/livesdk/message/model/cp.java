package com.bytedance.android.livesdk.message.model;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;

/* compiled from: MemberMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cp extends i implements Comparator {

    @SerializedName("user")
    User a;

    @SerializedName("action")
    int b;

    @SerializedName("operator")
    User c;
    int d;
    int e;
    String f;
    long g;

    private boolean d() {
        return false;
    }

    public boolean canText() {
        return false;
    }

    public cp() {
        this.type = MessageType.MEMBER;
    }

    public User a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public String c() {
        User user = this.c;
        String a = user == null ? "" : com.bytedance.android.livesdk.message.j.a(user);
        switch (this.b) {
            case 3:
                if (d()) {
                    return this.a == null ? "" : a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned_by_admin, "string", "ttlive_live_user_talk_banned_by_admin"), com.bytedance.android.livesdk.message.j.a(this.a), a);
                }
                if (this.a == null) {
                    return "";
                }
                return com.bytedance.android.livesdk.message.j.a(this.a) + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned, "string", "ttlive_live_user_talk_banned"), new Object[0]);
            case 4:
                if (d()) {
                    return this.a == null ? "" : a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned_cancel_by_admin, "string", "ttlive_live_user_talk_banned_cancel_by_admin"), com.bytedance.android.livesdk.message.j.a(this.a), a);
                }
                if (this.a == null) {
                    return "";
                }
                return com.bytedance.android.livesdk.message.j.a(this.a) + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned_cancel, "string", "ttlive_live_user_talk_banned_cancel"), new Object[0]);
            case 5:
                return com.bytedance.android.livesdk.message.j.a(this.a) + " " + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_set_admin, "string", "ttlive_live_user_set_admin"), new Object[0]);
            case 6:
                return com.bytedance.android.livesdk.message.j.a(this.a) + " " + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_cancel_admin, "string", "ttlive_live_user_cancel_admin"), new Object[0]);
            case 7:
            case 8:
            default:
                return "";
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned_by_admin, "string", "ttlive_live_user_talk_banned_by_admin");
                Object[] objArr = new Object[2];
                User user2 = this.a;
                objArr[0] = user2 == null ? "" : com.bytedance.android.livesdk.message.j.a(user2);
                User user3 = this.c;
                objArr[1] = user3 != null ? com.bytedance.android.livesdk.message.j.a(user3) : "";
                return a(mapRes, objArr);
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                int mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_user_talk_banned_cancel_by_admin, "string", "ttlive_live_user_talk_banned_cancel_by_admin");
                Object[] objArr2 = new Object[2];
                User user4 = this.a;
                objArr2[0] = user4 == null ? "" : com.bytedance.android.livesdk.message.j.a(user4);
                User user5 = this.c;
                objArr2[1] = user5 != null ? com.bytedance.android.livesdk.message.j.a(user5) : "";
                return a(mapRes2, objArr2);
            case 11:
                if (d()) {
                    if (this.a == null) {
                        return "";
                    }
                    return com.bytedance.android.livesdk.message.j.a(this.a) + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_kicked_out_by_super_admin, "string", "ttlive_live_user_kicked_out_by_super_admin"), new Object[0]);
                }
                if (this.a == null) {
                    return "";
                }
                return com.bytedance.android.livesdk.message.j.a(this.a) + a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_kicked_out, "string", "ttlive_live_user_kicked_out"), new Object[0]);
        }
    }

    private String a(int i, Object... objArr) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (objArr != null && objArr.length > 0) {
            return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(i, objArr);
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(i);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        cp cpVar = (cp) ZeusTransformUtils.preCheckCast(obj, cp.class, "com.byted.broadcast.lite");
        cp cpVar2 = (cp) ZeusTransformUtils.preCheckCast(obj2, cp.class, "com.byted.broadcast.lite");
        int i = cpVar.d;
        int i2 = cpVar2.d;
        if (i == i2) {
            return -1;
        }
        return i - i2;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, cp.class) && getBaseMessage().messageId == ((cp) ZeusTransformUtils.preCheckCast(obj, cp.class, "com.byted.broadcast.lite")).getBaseMessage().messageId;
    }

    public int hashCode() {
        return com.ss.android.a.a.e_.c.a(17, Long.valueOf(getBaseMessage().messageId));
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public String toString() {
        return "MemberMessage{action=" + this.b + ", enterType=" + this.e + ", actionDescription='" + this.f + "', userId=" + this.g + '}';
    }
}
