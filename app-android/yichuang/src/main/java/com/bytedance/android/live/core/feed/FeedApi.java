package com.bytedance.android.live.core.feed;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface FeedApi {
    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3);

    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4);

    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4, @Query("ad_offset") int i);

    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("enter_source") String str3);

    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("enter_source") String str3, @QueryMap Map<String, Object> map);

    @GET("/webcast/openapi/ranklist/hot/")
    Observable<com.bytedance.android.live.network.response.b<com.bytedance.android.live.base.model.rank.b, com.bytedance.android.live.base.model.feed.a>> hotRank();

    @PbRequest(PbRequest.SwitchType.FEED)
    @GET
    Observable<com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a>> newFeed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("offset") long j2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        BIG_CARD(1),
        SMALL_CARD(2),
        SMALL_CARD_BANNER(5),
        MORE_TAB(6),
        TOB_DATA_PROVIDER(7),
        RANK(8);

        int g;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.g = i;
        }

        public int a() {
            return this.g;
        }
    }
}
