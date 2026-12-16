package com.bytedance.android.livesdk.official.feed;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* compiled from: RecommendItemBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {

    @SerializedName("type")
    public long a;

    @SerializedName("room")
    public Room b;

    @SerializedName("user")
    public User c;
    public a d;

    /* compiled from: RecommendItemBean.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("text_before_action")
        public String a;

        @SerializedName("text_after_action")
        public String b;

        @SerializedName("authentication_info")
        public String c;

        @SerializedName("edit_script")
        public String d;

        public a(String str, String str2, String str3, String str4) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        public String toString() {
            return "ReCommendConfig{buttonBeforeText='" + this.a + "', buttonAfterText='" + this.b + "', authInfo='" + this.c + "', editScript='" + this.d + "'}";
        }
    }

    public String toString() {
        return "RecommendItemBean{type=" + this.a + ", room=" + this.b + ", user=" + this.c + ", reCommendConfig=" + this.d + '}';
    }
}
