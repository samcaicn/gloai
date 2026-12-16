package com.bytedance.android.live.saas.middleware;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;
import java.util.Set;
import javax.inject.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkHelper_MembersInjector implements b<BDLiveSdkHelper> {
    private final a<Set<IBDLiveSdkInit>> providersProvider;

    public /* synthetic */ void injectMembers(Object obj) {
        injectMembers((BDLiveSdkHelper) ZeusTransformUtils.preCheckCast(obj, BDLiveSdkHelper.class, "com.byted.broadcast.lite"));
    }

    public BDLiveSdkHelper_MembersInjector(a<Set<IBDLiveSdkInit>> aVar) {
        this.providersProvider = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static b<BDLiveSdkHelper> create(a<Set<IBDLiveSdkInit>> aVar) {
        return new BDLiveSdkHelper_MembersInjector((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void injectMembers(BDLiveSdkHelper bDLiveSdkHelper) {
        injectProviders(bDLiveSdkHelper, (Set) ZeusTransformUtils.preCheckCast(this.providersProvider.get(), Set.class, "com.byted.broadcast.lite"));
    }

    public static void injectProviders(BDLiveSdkHelper bDLiveSdkHelper, Set<IBDLiveSdkInit> set) {
        bDLiveSdkHelper.providers = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
    }
}
