package com.bytedance.android.live.broadcast.api;

import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.ab;

/* compiled from: LivePrivilegeSettingApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J<\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH'¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/LivePrivilegeSettingApi;", "", "getPrivilegeBarrageSetting", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/ScreenChatSettingGetResponse;", "setPrivilegeBarrageSetting", "", "isAllowed", "", "followType", "", "fansType", "activeType", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LivePrivilegeSettingApi {
    @PbRequest(PbRequest.SwitchType.PREVIEW)
    @POST("/webcast/openapi/privilege/screen_chat/setting/get/")
    Observable<com.bytedance.android.live.network.response.d<ScreenChatSettingGetResponse>> getPrivilegeBarrageSetting();

    @PbRequest(PbRequest.SwitchType.PREVIEW)
    @POST("/webcast/openapi/privilege/screen_chat/setting/set/")
    Observable<com.bytedance.android.live.network.response.d<ab>> setPrivilegeBarrageSetting(@Query("allow") boolean isAllowed, @Query("follow_type") int followType, @Query("fansclub_type") int fansType, @Query("active_type") int activeType);
}
