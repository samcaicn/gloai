package com.bytedance.android.livesdkapi.depend.event;

import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FollowStateChangeEvent {
    private FollowPair mFollowPair;

    public FollowStateChangeEvent(FollowPair followPair) {
        this.mFollowPair = followPair;
    }

    public FollowPair getFollowPair() {
        return this.mFollowPair;
    }
}
