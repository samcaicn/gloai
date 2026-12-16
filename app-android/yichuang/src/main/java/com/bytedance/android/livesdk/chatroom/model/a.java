package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: AnchorGuardBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("items")
    private List<C0063a> a;

    @SerializedName("anchor")
    private User b;

    public List<C0063a> a() {
        return this.a;
    }

    /* compiled from: AnchorGuardBean.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.model.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0063a {

        @SerializedName("ward")
        private r a;

        @SerializedName("score")
        private int b;

        @SerializedName("user")
        private User c;

        public r a() {
            return this.a;
        }
    }
}
