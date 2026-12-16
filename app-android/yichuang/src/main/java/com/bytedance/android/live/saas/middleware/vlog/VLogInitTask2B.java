package com.bytedance.android.live.saas.middleware.vlog;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VLogInitTask2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\t\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/vlog/VLogInitTask2B;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/alog/ALogConfig;", "context", "Landroid/content/Context;", "debug", "", "aLogConfig", "(Landroid/content/Context;ZLcom/bytedance/android/live/saas/middleware/alog/ALogConfig;)V", "mALogConfig", "mContext", "mDebug", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VLogInitTask2B implements ISdkInitTask<ALogConfig> {
    private ALogConfig mALogConfig;
    private Context mContext;
    private boolean mDebug;

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
    }

    public VLogInitTask2B(Context context, boolean z, ALogConfig aLogConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aLogConfig, "aLogConfig");
        this.mContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.mDebug = z;
        this.mALogConfig = aLogConfig;
    }

    public /* synthetic */ VLogInitTask2B(Context context, boolean z, ALogConfig aLogConfig, int i, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? false : z, aLogConfig);
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, ALogConfig aLogConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (ALogConfig) ZeusTransformUtils.preCheckCast(aLogConfig, ALogConfig.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, ALogConfig params) {
        l.d((Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite"), "app");
        l.d(params, "params");
        BDLiveVLogSDK2B.INSTANCE.init(this.mContext, this.mDebug, this.mALogConfig);
    }
}
