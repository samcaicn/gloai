package com.bytedance.android.live.broadcast.api;

import com.bytedance.android.live.broadcast.api.model.WeightLocationResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: LocationApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007H'J(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\u000bH'¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/LocationApi;", "", "getLightRoomLocation", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/WeightLocationResponse;", "longitude", "", "latitude", "getLocationDesc", "Lcom/bytedance/android/live/broadcast/api/model/LocationResponse;", "", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LocationApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/lightweight_room/location/")
    Observable<com.bytedance.android.live.network.response.d<WeightLocationResponse>> getLightRoomLocation(@Field("longitude") String longitude, @Field("latitude") String latitude);

    @GET("/webcast/openapi/location/regeo/")
    Observable<com.bytedance.android.live.network.response.d<Object>> getLocationDesc(@Query("longitude") double longitude, @Query("latitude") double latitude);
}
