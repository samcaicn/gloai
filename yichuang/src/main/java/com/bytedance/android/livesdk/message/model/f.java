package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: AuthorizationNotifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends i {

    @SerializedName("from")
    public String a;

    @SerializedName("content")
    public String b;

    @SerializedName("style")
    public String c;

    @SerializedName("user_content")
    public b d;

    @SerializedName("user_relation")
    public c e;

    /* compiled from: AuthorizationNotifyMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("show")
        public boolean a;

        @SerializedName("is_authorized")
        public boolean b;

        @SerializedName(IHostAction.BUNDLE_TITLE)
        public String c;

        @SerializedName("content")
        public String d;

        @SerializedName("detail")
        public String e;
    }

    /* compiled from: AuthorizationNotifyMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b extends a {
    }

    /* compiled from: AuthorizationNotifyMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c extends a {
    }

    public f() {
        setType(MessageType.AUTH_NOTIFY_MESSAGE);
    }
}
