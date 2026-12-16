package com.bytedance.android.live.saas.middleware.di;

import com.bytedance.android.live.saas.middleware.BDLiveSdkHelper;
import com.bytedance.android.live.saas.middleware.alog.ALogProxy;
import com.bytedance.android.live.saas.middleware.applog.AppLogProxy;
import com.bytedance.android.live.saas.middleware.applog.di.AppLogModule2B;
import com.bytedance.android.live.saas.middleware.fresco.FrescoProxy;
import com.bytedance.android.live.saas.middleware.fresco.di.FrescoModule2B;
import com.bytedance.android.live.saas.middleware.monitor.MonitorProxy;
import com.bytedance.android.live.saas.middleware.monitor.di.MonitorModule2B;
import com.bytedance.android.live.saas.middleware.network.NetworkProxy;
import com.bytedance.android.live.saas.middleware.network.di.CornetModule2B;
import com.bytedance.android.live.saas.middleware.npth.NpthProxy;
import com.bytedance.android.live.saas.middleware.npth.di.NpthModule2B;
import com.bytedance.android.live.saas.middleware.sec.SecProxy;
import com.bytedance.android.live.saas.middleware.sec.di.SecModule2B;
import com.bytedance.android.live.saas.middleware.vlog.di.VLogModule2B;
import dagger.Component;
import javax.inject.Singleton;

@Component(modules = {AppLogModule2B.class, BDLiveSdkModule2B.class, CornetModule2B.class, NpthModule2B.class, SecModule2B.class, MonitorModule2B.class, VLogModule2B.class, FrescoModule2B.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface _BDComponent {
    void inject(BDLiveSdkHelper bDLiveSdkHelper);

    void inject(ALogProxy aLogProxy);

    void inject(AppLogProxy appLogProxy);

    void inject(FrescoProxy frescoProxy);

    void inject(MonitorProxy monitorProxy);

    void inject(NetworkProxy networkProxy);

    void inject(NpthProxy npthProxy);

    void inject(SecProxy secProxy);
}
