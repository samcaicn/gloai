package com.bytedance.android.livesdkapi.feed;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IFeedSceneTracer {
    public static final String CITY_FEED_SCENE = "city_feed_scene";
    public static final String FOLLOW_FEED_SCENE = "follow_feed_scene";
    public static final String LIVE_FEED_SCENE = "live_feed_scene";

    void end(String str);

    void realStart(String str);

    void start(String str);
}
