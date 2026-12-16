package com.bytedance.android.livesdk.customize.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: UserSettingApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J \u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00040\u00032\b\b\u0003\u0010\n\u001a\u00020\u0007H'J,\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00032\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\rH'¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/customize/api/UserSettingApi;", "", "getUserRelationSyncSwitch", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "userOpenId", "", "getUserSetting", "Lcom/bytedance/android/livesdk/customize/api/UserSetting;", "fields", "updateUserSetting", "setting", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface UserSettingApi {
    @GET("/webcast/openapi/user/relation/sync_switch/")
    Observable<d<RelationSyncSwitch>> getUserRelationSyncSwitch(@Query("user_open_id") String userOpenId);

    @GET("/webcast/openapi/user/setting/")
    Observable<d<UserSetting>> getUserSetting(@Query("fields") String fields);

    @FormUrlEncoded
    @POST("/webcast/openapi/user/setting/update/")
    Observable<d<Object>> updateUserSetting(@FieldMap Map<String, String> setting);

    /* compiled from: UserSettingApi.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static /* synthetic */ Observable a(UserSettingApi userSettingApi, String str, int i, Object obj) {
            UserSettingApi userSettingApi2 = (UserSettingApi) ZeusTransformUtils.wrapperContextForParams(userSettingApi, UserSettingApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserSetting");
            }
            if ((i & 1) != 0) {
                str = "relation_sync_to_host";
            }
            return userSettingApi2.getUserSetting(str);
        }
    }
}
