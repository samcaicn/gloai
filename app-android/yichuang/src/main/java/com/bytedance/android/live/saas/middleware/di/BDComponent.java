package com.bytedance.android.live.saas.middleware.di;

import com.bytedance.android.live.saas.middleware.BDLiveSdkHelper;
import com.bytedance.android.live.saas.middleware.alog.ALogProxy;
import com.bytedance.android.live.saas.middleware.applog.AppLogImp2B;
import com.bytedance.android.live.saas.middleware.applog.AppLogProxy;
import com.bytedance.android.live.saas.middleware.fresco.FrescoProxy;
import com.bytedance.android.live.saas.middleware.monitor.MonitorProxy;
import com.bytedance.android.live.saas.middleware.network.NetworkProxy;
import com.bytedance.android.live.saas.middleware.npth.NpthProxy;
import com.bytedance.android.live.saas.middleware.sec.SecProxy;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: BDComponent.kt */
@Singleton
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/di/BDComponent;", "", "inject", "", "helper", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkHelper;", "alog", "Lcom/bytedance/android/live/saas/middleware/alog/ALogProxy;", AppLogImp2B.TAG, "Lcom/bytedance/android/live/saas/middleware/applog/AppLogProxy;", "fresco", "Lcom/bytedance/android/live/saas/middleware/fresco/FrescoProxy;", "config", "Lcom/bytedance/android/live/saas/middleware/monitor/MonitorProxy;", "Lcom/bytedance/android/live/saas/middleware/network/NetworkProxy;", "npth", "Lcom/bytedance/android/live/saas/middleware/npth/NpthProxy;", "sec", "Lcom/bytedance/android/live/saas/middleware/sec/SecProxy;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface BDComponent {
    void inject(BDLiveSdkHelper helper);

    void inject(ALogProxy alog);

    void inject(AppLogProxy applog);

    void inject(FrescoProxy fresco);

    void inject(MonitorProxy config);

    void inject(NetworkProxy config);

    void inject(NpthProxy npth);

    void inject(SecProxy sec);
}
