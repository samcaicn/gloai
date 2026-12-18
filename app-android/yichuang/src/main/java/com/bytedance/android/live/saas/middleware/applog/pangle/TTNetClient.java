package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.sdk.component.b.a_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TTNetClient {
    private static volatile TTNetClient sClient;
    private Context mContext;
    private final a netClient;

    private TTNetClient(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.mContext = ZeusTransformUtils.wrapperContext(context2 == null ? BDLiveSdk.context : (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.netClient = new a.a().a(10000L, TimeUnit.MILLISECONDS).b(10000L, TimeUnit.MILLISECONDS).c(10000L, TimeUnit.MILLISECONDS).a(true).a();
    }

    public static TTNetClient get() {
        if (sClient == null) {
            synchronized (TTNetClient.class) {
                if (sClient == null) {
                    sClient = new TTNetClient(BDLiveSdk.context);
                }
            }
        }
        return sClient;
    }

    public a getNetClient() {
        return this.netClient;
    }
}
