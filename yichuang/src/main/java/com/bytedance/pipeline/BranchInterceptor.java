package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.SubBranchInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BranchInterceptor<IN, OUT> extends SubBranchInterceptor<IN, OUT> {
    public abstract String branchName(Chain<OUT> chain, IN in);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.pipeline.Interceptor
    public final Object intercept(Chain<OUT> chain, IN in) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String branchName = branchName(new UnProceedChain(chain2), in);
        SubBranchInterceptor.Branch branch = (SubBranchInterceptor.Branch) ZeusTransformUtils.preCheckCast(getBranches().get(branchName), SubBranchInterceptor.Branch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (branch == null) {
            throw new IllegalArgumentException("can not found branch, branch name is：" + branchName);
        }
        List<Pipe> list = branch.mPipes;
        Object proceed = Factory.assemble(list, chain2, this).proceed(in);
        return !isMergeBranch(list) ? proceed : chain2.proceed(proceed);
    }
}
