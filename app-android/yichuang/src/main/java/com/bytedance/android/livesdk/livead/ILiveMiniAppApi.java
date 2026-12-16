package com.bytedance.android.livesdk.livead;

import com.bytedance.android.live.base.model.user.f;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.business.depend.livead.model.BaseResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveAdAuthResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.MiniAppUpdateResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampInfoResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSearchResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSelectionResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* compiled from: ILiveMiniAppApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J1\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0002\u0010\fJ(\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000bH'J\"\u0010\u0011\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u000bH'J(\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000bH'J(\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u000bH'J<\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u001b\u001a\u00020\u000b2\b\b\u0001\u0010\u001c\u001a\u00020\t2\b\b\u0001\u0010\u001d\u001a\u00020\tH'J\u001e\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00040\u00032\b\b\u0001\u0010 \u001a\u00020\u000bH'J<\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\"\u001a\u00020\u000b2\b\b\u0001\u0010#\u001a\u00020\tH'J\u001e\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040%2\b\b\u0001\u0010'\u001a\u00020(H'¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/livead/ILiveMiniAppApi;", "", "checkMiniappAuthList", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/LiveAdAuthResponse;", "checkStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSensitiveResponse;", "businessType", "", "text", "", "(Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/Observable;", "deleteStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "roomId", "stamps", "getStampInfo", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "saveStamp", "searchStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSearchResponse;", "type", "", "keyword", "selectStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSelectionResponse;", "tabId", "page", "pageSize", "updateMicroRecord", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/MiniAppUpdateResponse;", "schema", "updateStamp", "stampId", "status", "uploadAvatar", "Lio/reactivex/Single;", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "typedOutput", "Lcom/bytedance/retrofit2/mime/TypedOutput;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveMiniAppApi {
    @GET("/webcast/openapi/microapp/auth")
    Observable<d<LiveAdAuthResponse>> checkMiniappAuthList();

    @GET("/webcast/openapi/stamp/check/")
    Observable<d<StampSensitiveResponse>> checkStamp(@Query("type") Integer businessType, @Query("text") String text);

    @FormUrlEncoded
    @POST("/webcast/openapi/stamp/delete/")
    Observable<d<BaseResponse>> deleteStamp(@Field("room_id") String roomId, @Field("stamps") String stamps);

    @GET("/webcast/openapi/stamp/info/")
    Observable<d<StampInfoResponse>> getStampInfo(@Query("room_id") String roomId);

    @FormUrlEncoded
    @POST("/webcast/openapi/stamp/save/")
    Observable<d<StampInfoResponse>> saveStamp(@Field("room_id") String roomId, @Field("stamps") String stamps);

    @GET("/webcast/openapi/stamp/search/")
    Observable<d<StampSearchResponse>> searchStamp(@Query("type") long type, @Query("keyword") String keyword);

    @GET("/webcast/openapi/stamp/selection/")
    Observable<d<StampSelectionResponse>> selectStamp(@Query("type") long type, @Query("tab_id") String tabId, @Query("page") int page, @Query("page_size") int pageSize);

    @GET("/webcast/openapi/microapp/record/update/")
    Observable<d<MiniAppUpdateResponse>> updateMicroRecord(@Query("schema") String schema);

    @FormUrlEncoded
    @POST("/webcast/openapi/stamp/status/update/")
    Observable<d<BaseResponse>> updateStamp(@Field("room_id") String roomId, @Field("type") int type, @Field("stamp_id") String stampId, @Field("status") int status);

    @POST("/webcast/openapi/room/upload/image/")
    Single<d<f>> uploadAvatar(@Body TypedOutput typedOutput);
}
