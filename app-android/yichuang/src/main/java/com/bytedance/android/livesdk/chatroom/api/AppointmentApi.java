package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.model.AppointmentStatusData;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: AppointmentApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\u0006H'J\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/api/AppointmentApi;", "", "cancelAppointment", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "type", "", "getAppointmentStatus", "Lcom/bytedance/android/livesdk/chatroom/model/AppointmentStatusData;", "groupId", "makeAppointment", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface AppointmentApi {
    @FormUrlEncoded
    @POST("/webcast/appointment/cancel/")
    Observable<d<Object>> cancelAppointment(@Field("group_id") long type);

    @GET("/webcast/appointment/group/status/")
    Observable<d<AppointmentStatusData>> getAppointmentStatus(@Query("group_id") long groupId);

    @FormUrlEncoded
    @POST("/webcast/appointment/make/")
    Observable<d<Object>> makeAppointment(@Field("group_id") long type);
}
