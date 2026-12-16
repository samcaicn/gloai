package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.livesdkapi.wallet.TaskGiftWallet;
import com.google.gson.annotations.SerializedName;

/* compiled from: SendTaskGiftResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {

    @SerializedName("msg_id")
    private long a;

    @SerializedName("task_gift")
    private TaskGiftWallet b;

    @SerializedName("repeat_count")
    private int c;

    @SerializedName("describe")
    private String d;

    @SerializedName("gift_id")
    private long e;

    public long a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }
}
