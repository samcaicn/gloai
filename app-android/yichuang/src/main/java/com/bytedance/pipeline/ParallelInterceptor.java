package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.RealInterceptorChain;
import com.bytedance.pipeline.exception.ParallelException;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ParallelInterceptor<T> extends Interceptor<List<T>, T> {
    private Executor executor;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain chain, Object obj) throws Throwable {
        return intercept((Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final Object intercept(Chain<T> chain, List<T> list) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CountDownLatch countDownLatch = new CountDownLatch(list2.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.executor.execute(new Runnable(this, chain2, it.next(), copyOnWriteArrayList, copyOnWriteArrayList2, countDownLatch) { // from class: com.bytedance.pipeline.ParallelInterceptor.1
                final /* synthetic */ ParallelInterceptor this$0;
                final /* synthetic */ Chain val$chain;
                final /* synthetic */ CountDownLatch val$countDownLatch;
                final /* synthetic */ Object val$object;
                final /* synthetic */ List val$result;
                final /* synthetic */ List val$throwable;

                {
                    Chain chain3 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain2, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    List list3 = (List) ZeusTransformUtils.wrapperContextForParams(copyOnWriteArrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    List list4 = (List) ZeusTransformUtils.wrapperContextForParams(copyOnWriteArrayList2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$chain = chain3;
                    this.val$object = r5;
                    this.val$result = list3;
                    this.val$throwable = list4;
                    this.val$countDownLatch = countDownLatch;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            try {
                                this.val$result.add(this.val$chain.proceed(this.val$object));
                            } catch (RealInterceptorChain.ChainException e) {
                                Throwable cause = e.getCause();
                                this.val$throwable.add(cause);
                                this.this$0.postException(cause);
                            }
                        } finally {
                            this.val$countDownLatch.countDown();
                        }
                        this.val$countDownLatch.countDown();
                    } catch (Throwable th) {
                        this.val$countDownLatch.countDown();
                    }
                }
            });
        }
        countDownLatch.await();
        if (copyOnWriteArrayList2.isEmpty()) {
            return copyOnWriteArrayList;
        }
        throw new ParallelException(copyOnWriteArrayList2);
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        if (objArr != null) {
            if (objArr.length != 1) {
                throw new IllegalArgumentException("ParallelInterceptor only need one param");
            }
            if (!ZeusTransformUtils.instanceOf(objArr[0], Executor.class)) {
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
            this.executor = (Executor) ZeusTransformUtils.preCheckCast(objArr[0], Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return;
        }
        this.executor = PThreadExecutorsUtils.newFixedThreadPool(2, new DefaultThreadFactory("ParallelInterceptor"));
    }
}
