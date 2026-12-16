package com.bytedance.android.livesdkapi.eventbus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HorizontalPlayEvent {
    public static final String SOURCE_FOR_LIVE_RECHARGE = "source_for_live_recharge";
    public static final String SOURCE_FOR_SHARE_REQUEST_LANDSCAPE = "source_for_share_request_landscape";
    public static final int WHAT_DISABLE_ANIMATION = 3;
    public static final int WHAT_ENABLE_ANIMATION = 4;
    public static final int WHAT_SWITCH_TO_HORIZONTAL = 2;
    public static final int WHAT_SWITCH_TO_PORTRAIT = 1;
    public Object extra;
    public String source;
    public int what;

    public HorizontalPlayEvent(int i) {
        this.source = "";
        this.what = i;
    }

    public HorizontalPlayEvent(int i, String str) {
        this.source = "";
        this.what = i;
        this.source = str;
    }

    public HorizontalPlayEvent(int i, String str, Object obj) {
        this.source = "";
        this.what = i;
        this.source = str;
        this.extra = obj;
    }
}
