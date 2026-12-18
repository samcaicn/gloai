package com.bytedance.android.live.core.verify.api;

import com.bytedance.android.live.core.verify.responbean.CertificationQuery;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.model.GetCertificationEntranceResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ZhimaVerifyApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0003\u0010\u000e\u001a\u00020\rH'J0\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u00032\u001a\b\u0001\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0012H'J0\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\u001a\b\u0001\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0012H'R \u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/verify/api/ZhimaVerifyApi;", "", "certificationEntrance", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/model/GetCertificationEntranceResponse;", "getCertificationEntrance", "()Lio/reactivex/Observable;", "getCertificationStatusForAll", "Lcom/bytedance/android/live/base/model/verify/CertificationStatus;", "openAppId", "", "thirdUserId", "", "openCertToken", "getCertificationSubmit", "Lcom/bytedance/android/live/core/verify/responbean/CertificationSubmit;", "map", "", "queryCertificationResult", "Lcom/bytedance/android/live/core/verify/responbean/CertificationQuery;", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ZhimaVerifyApi {
    @GET("/webcast/certification/get_certification_entrance/")
    Observable<d<GetCertificationEntranceResponse>> getCertificationEntrance();

    @GET("/webcast/openapi/certification/get_certification_status/")
    Observable<d<com.bytedance.android.live.base.model.f_.a>> getCertificationStatusForAll(@Query("open_app_id") int openAppId, @Query("third_user_id") String thirdUserId, @Query("open_cert_token") String openCertToken);

    @FormUrlEncoded
    @POST("/webcast/openapi/certification/auth/")
    Observable<d<Object>> getCertificationSubmit(@FieldMap Map<String, String> map);

    @GET("/webcast/openapi/certification/query/")
    Observable<d<CertificationQuery>> queryCertificationResult(@QueryMap Map<String, String> map);

    /* compiled from: ZhimaVerifyApi.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static /* synthetic */ Observable a(ZhimaVerifyApi zhimaVerifyApi, int i, String str, String str2, int i2, Object obj) {
            ZhimaVerifyApi zhimaVerifyApi2 = (ZhimaVerifyApi) ZeusTransformUtils.wrapperContextForParams(zhimaVerifyApi, ZhimaVerifyApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCertificationStatusForAll");
            }
            if ((i2 & 1) != 0) {
                i = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId();
            }
            if ((i2 & 2) != 0) {
                str = "";
            }
            if ((i2 & 4) != 0) {
                str2 = "";
            }
            return zhimaVerifyApi2.getCertificationStatusForAll(i, str, str2);
        }
    }
}
