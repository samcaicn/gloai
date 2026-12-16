package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.Portal;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.google.gson.annotations.SerializedName;

/* compiled from: PortalMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class db extends i {

    @SerializedName("type")
    public int a;

    @SerializedName("portal_id")
    public long b;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public long c;

    @SerializedName("portal_buy")
    protected b d;

    @SerializedName("portal_invite")
    protected d e;

    @SerializedName("portal_finish")
    protected c f;

    @SerializedName("portal")
    public Portal g;

    @SerializedName("next_ping_time")
    public long h;

    @SerializedName("payload")
    public a i;

    /* compiled from: PortalMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
    }

    /* compiled from: PortalMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b implements a {

        @SerializedName("sugar_daddy")
        public User a;
    }

    /* compiled from: PortalMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c implements a {

        @SerializedName("lucky_person")
        public User a;
    }

    /* compiled from: PortalMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d implements a {

        @SerializedName("invite_count_down")
        public long a;

        @SerializedName("sugar_daddy")
        public User b;

        @SerializedName("anchor")
        public User c;

        @SerializedName("cover")
        public ImageModel d;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return true;
    }

    public db() {
        this.type = MessageType.PORTAL_MESSAGE;
    }

    public boolean canText() {
        CommonMessageData baseMessage = getBaseMessage();
        return (baseMessage == null || baseMessage.displayText == null) ? false : true;
    }
}
