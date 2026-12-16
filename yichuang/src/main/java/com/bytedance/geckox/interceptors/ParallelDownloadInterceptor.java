package com.bytedance.geckox.interceptors;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.policy.queue.PriorityTagTask;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ParallelDownloadInterceptor extends Interceptor<List<UpdatePackage>, UpdatePackage> {
    private static AtomicInteger mPostfix = new AtomicInteger(1);
    private static AtomicInteger mUpdatingPackageCount = new AtomicInteger(0);
    private Executor executor;
    private OptionCheckUpdateParams optionParams;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<UpdatePackage> chain, List<UpdatePackage> list) throws Throwable {
        return intercept2((Chain<UpdatePackage>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List<UpdatePackage>) ZeusTransformUtils.preCheckCast(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public final Object intercept2(Chain<UpdatePackage> chain, List<UpdatePackage> list) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        OptionCheckUpdateParams optionCheckUpdateParams = this.optionParams;
        int channelUpdatePriority = optionCheckUpdateParams != null ? optionCheckUpdateParams.getChannelUpdatePriority() : 1;
        mUpdatingPackageCount.addAndGet(list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(it.next(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.executor.execute(new PriorityTagTask(this, ((3 - channelUpdatePriority) * 100000) + mPostfix.getAndIncrement(), new PriorityTagTask.TaskProps(((Integer) ZeusTransformUtils.preCheckCast(chain2.getPipelineData(Constants.PipelineBundleKey.REQ_TYPE), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), updatePackage.getAccessKey(), updatePackage.getGroupName(), updatePackage.getChannel()), chain2, channelUpdatePriority, updatePackage) { // from class: com.bytedance.geckox.interceptors.ParallelDownloadInterceptor.1
                final /* synthetic */ ParallelDownloadInterceptor this$0;
                final /* synthetic */ Chain val$chain;
                final /* synthetic */ int val$finalPriority;
                final /* synthetic */ UpdatePackage val$object;

                {
                    Chain chain3 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain2, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$chain = chain3;
                    this.val$finalPriority = channelUpdatePriority;
                    this.val$object = updatePackage;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (GeckoGlobalManager.inst().getUpdateTaskManager() == null || !GeckoGlobalManager.inst().getUpdateTaskManager().waitIfPaused()) {
                        try {
                            this.val$chain.setPipelineData(Constants.PipelineBundleKey.UPDATE_PRIORITY, Integer.valueOf(this.val$finalPriority));
                            this.val$chain.proceed(this.val$object);
                            if (ParallelDownloadInterceptor.mUpdatingPackageCount.decrementAndGet() == 0) {
                                ParallelDownloadInterceptor.mPostfix.set(0);
                            }
                        } catch (Throwable th) {
                            this.this$0.postException(th);
                        }
                    }
                }
            });
        }
        return null;
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        if (objArr != null) {
            if (!ZeusTransformUtils.instanceOf(objArr[0], Executor.class)) {
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
            this.executor = (Executor) ZeusTransformUtils.preCheckCast(objArr[0], Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (objArr[1] == null) {
                this.optionParams = null;
                return;
            } else {
                this.optionParams = (OptionCheckUpdateParams) ZeusTransformUtils.preCheckCast(objArr[1], OptionCheckUpdateParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return;
            }
        }
        this.executor = PThreadExecutorsUtils.newFixedThreadPool(2, new DefaultThreadFactory("ParallelDownloadInterceptor"));
    }
}
