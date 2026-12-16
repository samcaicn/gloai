package com.bytedance.android.livesdk.chatroom.backtrack;

import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;

/* compiled from: AnchorBacktrackStateChangeEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    private IAnchorBacktrackService.State a;
    private IAnchorBacktrackService.State b;
    private String c;

    public f(IAnchorBacktrackService.State state, IAnchorBacktrackService.State state2, String str) {
        this.a = state;
        this.b = state2;
        this.c = str;
    }

    public IAnchorBacktrackService.State a() {
        return this.a;
    }

    public IAnchorBacktrackService.State b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }
}
