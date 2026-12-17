package com.bytedance.android.live.saas.middleware.utuid.network;

import com.bytedance.android.dy.saas.utuid.network.IUtUidNetwork;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.NetworkClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NetworkUtUidImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010%\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J0\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utuid/network/NetworkUtUidImpl;", "Lcom/bytedance/android/dy/saas/utuid/network/IUtUidNetwork;", "()V", "getSdkVersion", "", "post", IHostAction.BUNDLE_URL, "data", "", "requestHeaders", "", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkUtUidImpl implements a {
    public String getSdkVersion() {
        return String.valueOf(2114);
    }

    public String post(String url, byte[] data, Map<String, String> requestHeaders) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(requestHeaders, Map.class, "com.byted.broadcast.lite");
        l.d(url, IHostAction.BUNDLE_URL);
        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
        reqContext.addCommonParams = true;
        String post = NetworkClient.getDefault().post(url, data, map, reqContext);
        l.b(post, "NetworkClient.getDefault…ata, requestHeaders, ctx)");
        return post;
    }
}
