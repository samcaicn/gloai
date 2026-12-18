package com.bytedance.android.live.saas.middleware.utuid;

import com.bytedance.android.dy.saas.utuid.EmptyUtUidStoreImpl;
import com.bytedance.android.dy.saas.utuid.IUtUidStore;
import com.bytedance.android.dy.saas.utuid.UtUidConfig;
import com.bytedance.android.dy.saas.utuid.UtUidStoreImpl;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.IConfiguration;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UtUidProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utuid/UtUidProxy;", "Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;", "Lcom/bytedance/android/dy/saas/utuid/IUtUidStore;", "Lcom/bytedance/android/dy/saas/utuid/UtUidConfig;", "()V", "create", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "conf", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UtUidProxy implements IConfiguration<d, e> {
    @Override // com.bytedance.android.live.saas.middleware.base.IConfiguration
    public /* synthetic */ BaseFunction<d, e> create(e eVar) {
        return create2((e) ZeusTransformUtils.preCheckCast(eVar, e.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: create, reason: avoid collision after fix types in other method */
    public BaseFunction<d, e> create2(e eVar) {
        l.d(eVar, "conf");
        if (!eVar.a()) {
            return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<d, e>() { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidProxy$create$1
                @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
                public d getImpl() {
                    return (d) ZeusTransformUtils.preCheckCast(b.a, d.class, "com.byted.broadcast.lite");
                }
            }, BaseFunction.class, "com.byted.broadcast.lite");
        }
        return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<d, e>() { // from class: com.bytedance.android.live.saas.middleware.utuid.UtUidProxy$create$2
            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public ISdkInitTask<e> getTask() {
                return (ISdkInitTask) ZeusTransformUtils.preCheckCast(new UtUidInitTask(), ISdkInitTask.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public d getImpl() {
                return (d) ZeusTransformUtils.preCheckCast(glide.a, d.class, "com.byted.broadcast.lite");
            }
        }, BaseFunction.class, "com.byted.broadcast.lite");
    }
}
