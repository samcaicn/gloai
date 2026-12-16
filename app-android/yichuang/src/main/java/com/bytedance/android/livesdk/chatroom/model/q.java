package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameQuizInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class q {

    @SerializedName("id")
    long a;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    long b;

    @SerializedName("status")
    int c;

    public long a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }
}
