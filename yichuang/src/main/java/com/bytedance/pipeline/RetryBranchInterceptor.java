package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.RealInterceptorChain;
import com.bytedance.pipeline.SubBranchInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class RetryBranchInterceptor<IN, OUT> extends SubBranchInterceptor<IN, OUT> {
    private String curBranchName;

    public abstract String defaultBranchName(Chain<OUT> chain, IN in);

    public abstract String nextBranchName(Chain<OUT> chain, IN in, Throwable th, String str);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.pipeline.Interceptor
    public final Object intercept(Chain<OUT> chain, IN in) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.curBranchName = defaultBranchName(new UnProceedChain(chain2), in);
        SubBranchInterceptor.Branch branch = (SubBranchInterceptor.Branch) ZeusTransformUtils.preCheckCast(getBranches().get(this.curBranchName), SubBranchInterceptor.Branch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (branch != null) {
            List<Pipe> list = branch.mPipes;
            try {
                Object proceed = Factory.assemble(list, chain2, this).proceed(in);
                return !isMergeBranch(list) ? proceed : chain2.proceed(proceed);
            } catch (RealInterceptorChain.ChainException e) {
                this.curBranchName = nextBranchName(new UnProceedChain(chain2), in, e.getCause(), this.curBranchName);
                branch = (SubBranchInterceptor.Branch) ZeusTransformUtils.preCheckCast(getBranches().get(this.curBranchName), SubBranchInterceptor.Branch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable th) {
                this.curBranchName = nextBranchName(new UnProceedChain(chain2), in, th, this.curBranchName);
                branch = (SubBranchInterceptor.Branch) ZeusTransformUtils.preCheckCast(getBranches().get(this.curBranchName), SubBranchInterceptor.Branch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.curBranchName);
    }

    public String getCurBranchName() {
        return this.curBranchName;
    }
}
