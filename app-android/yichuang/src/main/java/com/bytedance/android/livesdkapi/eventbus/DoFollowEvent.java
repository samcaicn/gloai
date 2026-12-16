package com.bytedance.android.livesdkapi.eventbus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DoFollowEvent {
    public boolean mDoFollow;
    public String mUserId;

    public DoFollowEvent(String str) {
        this.mUserId = str;
    }

    public DoFollowEvent(String str, boolean z) {
        this.mUserId = str;
        this.mDoFollow = z;
    }
}
