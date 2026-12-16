package org.greenrobot.eventbus.util;

import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AsyncExecutor {
    private final EventBus eventBus;
    private final Constructor<?> failureEventConstructor;
    private final Object scope;
    private final Executor threadPool;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface RunnableEx {
        void run() throws Exception;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Builder {
        private EventBus eventBus;
        private Class<?> failureEventType;
        private Executor threadPool;

        private Builder() {
        }

        public Builder threadPool(Executor executor) {
            this.threadPool = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder failureEventType(Class<?> cls) {
            this.failureEventType = cls;
            return this;
        }

        public Builder eventBus(EventBus eventBus) {
            this.eventBus = eventBus;
            return this;
        }

        public AsyncExecutor build() {
            return buildForScope(null);
        }

        public AsyncExecutor buildForScope(Object obj) {
            if (this.eventBus == null) {
                this.eventBus = EventBus.getDefault();
            }
            if (this.threadPool == null) {
                this.threadPool = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("AsyncExecutor$Builder"));
            }
            if (this.failureEventType == null) {
                this.failureEventType = ThrowableFailureEvent.class;
            }
            return new AsyncExecutor(this.threadPool, this.eventBus, this.failureEventType, obj);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AsyncExecutor create() {
        return new Builder().build();
    }

    private AsyncExecutor(Executor executor, EventBus eventBus, Class<?> cls, Object obj) {
        this.threadPool = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        this.eventBus = eventBus;
        this.scope = obj;
        try {
            this.failureEventConstructor = cls.getConstructor(Throwable.class);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Failure event class must have a constructor with one parameter of type Throwable", e2);
        }
    }

    public void execute(RunnableEx runnableEx) {
        this.threadPool.execute(new Runnable(this, (RunnableEx) ZeusTransformUtils.wrapperContextForParams(runnableEx, RunnableEx.class, "com.byted.broadcast.lite")) { // from class: org.greenrobot.eventbus.util.AsyncExecutor.1
            final /* synthetic */ AsyncExecutor this$0;
            final /* synthetic */ RunnableEx val$runnable;

            {
                RunnableEx runnableEx2 = (RunnableEx) ZeusTransformUtils.wrapperContextForParams(r4, RunnableEx.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$runnable = runnableEx2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$runnable.run();
                } catch (Exception e2) {
                    try {
                        Object newInstance = this.this$0.failureEventConstructor.newInstance(e2);
                        if (ZeusTransformUtils.instanceOf(newInstance, HasExecutionScope.class)) {
                            ((HasExecutionScope) ZeusTransformUtils.preCheckCast(newInstance, HasExecutionScope.class, "com.byted.broadcast.lite")).setExecutionScope(this.this$0.scope);
                        }
                        this.this$0.eventBus.post(newInstance);
                    } catch (Exception e3) {
                        this.this$0.eventBus.getLogger().log(Level.SEVERE, "Original exception:", e2);
                        throw new RuntimeException("Could not create failure event", e3);
                    }
                }
            }
        });
    }
}
