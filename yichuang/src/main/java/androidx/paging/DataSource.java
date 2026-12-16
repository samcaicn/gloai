package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.PageResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class DataSource<Key, Value> {
    private AtomicBoolean mInvalid = new AtomicBoolean(false);
    private CopyOnWriteArrayList<InvalidatedCallback> mOnInvalidatedCallbacks = new CopyOnWriteArrayList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InvalidatedCallback {
        void onInvalidated();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isContiguous();

    public abstract <ToValue> DataSource<Key, ToValue> map(Function<Value, ToValue> function);

    public abstract <ToValue> DataSource<Key, ToValue> mapByPage(Function<List<Value>, List<ToValue>> function);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class Factory<Key, Value> {
        public abstract DataSource<Key, Value> create();

        public <ToValue> Factory<Key, ToValue> map(Function<Value, ToValue> function) {
            return mapByPage(DataSource.createListFunction((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")));
        }

        public <ToValue> Factory<Key, ToValue> mapByPage(Function<List<Value>, List<ToValue>> function) {
            return new Factory<Key, ToValue>(this, (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")) { // from class: androidx.paging.DataSource.Factory.1
                final /* synthetic */ Factory this$0;
                final /* synthetic */ Function val$function;

                {
                    Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(r4, Function.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$function = function2;
                }

                @Override // androidx.paging.DataSource.Factory
                public DataSource<Key, ToValue> create() {
                    return this.this$0.create().mapByPage(this.val$function);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <X, Y> Function<List<X>, List<Y>> createListFunction(Function<X, Y> function) {
        return new Function<List<X>, List<Y>>((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")) { // from class: androidx.paging.DataSource.1
            final /* synthetic */ Function val$innerFunc;

            {
                this.val$innerFunc = (Function) ZeusTransformUtils.wrapperContextForParams(r3, Function.class, "com.byted.broadcast.lite");
            }

            @Override // androidx.arch.core.util.Function
            public /* synthetic */ Object apply(Object obj) {
                return apply((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            public List<Y> apply(List<X> list) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                ArrayList arrayList = new ArrayList(list2.size());
                for (int i = 0; i < list2.size(); i++) {
                    arrayList.add(this.val$innerFunc.apply(list2.get(i)));
                }
                return arrayList;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <A, B> List<B> convert(Function<List<A>, List<B>> function, List<A> list) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<B> list3 = (List) ZeusTransformUtils.preCheckCast(function2.apply(list2), List.class, "com.byted.broadcast.lite");
        if (list3.size() == list2.size()) {
            return list3;
        }
        throw new IllegalStateException("Invalid Function " + function2 + " changed return size. This is not supported.");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class LoadCallbackHelper<T> {
        private final DataSource mDataSource;
        private boolean mHasSignalled;
        private Executor mPostExecutor;
        private final PageResult.Receiver<T> mReceiver;
        final int mResultType;
        private final Object mSignalLock;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static void validateInitialLoadParams(List<?> list, int i, int i2) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            if (i < 0) {
                throw new IllegalArgumentException("Position must be non-negative");
            }
            if (list2.size() + i > i2) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
            if (list2.size() == 0 && i2 > 0) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public LoadCallbackHelper(DataSource dataSource, int i, Executor executor, PageResult.Receiver<T> receiver) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            this.mSignalLock = new Object();
            this.mPostExecutor = null;
            this.mHasSignalled = false;
            this.mDataSource = dataSource;
            this.mResultType = i;
            this.mPostExecutor = executor2;
            this.mReceiver = receiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void setPostExecutor(Executor executor) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            synchronized (this.mSignalLock) {
                this.mPostExecutor = executor2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean dispatchInvalidResultIfInvalid() {
            if (!this.mDataSource.isInvalid()) {
                return false;
            }
            dispatchResultToReceiver(PageResult.getInvalidResult());
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void dispatchResultToReceiver(final PageResult<T> pageResult) {
            Executor executor;
            synchronized (this.mSignalLock) {
                if (this.mHasSignalled) {
                    throw new IllegalStateException("callback.onResult already called, cannot call again.");
                }
                this.mHasSignalled = true;
                executor = this.mPostExecutor;
            }
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.paging.DataSource.LoadCallbackHelper.1
                    @Override // java.lang.Runnable
                    public void run() {
                        LoadCallbackHelper.this.mReceiver.onPageResult(LoadCallbackHelper.this.mResultType, pageResult);
                    }
                });
            } else {
                this.mReceiver.onPageResult(this.mResultType, pageResult);
            }
        }
    }

    public void addInvalidatedCallback(InvalidatedCallback invalidatedCallback) {
        this.mOnInvalidatedCallbacks.add((InvalidatedCallback) ZeusTransformUtils.wrapperContextForParams(invalidatedCallback, InvalidatedCallback.class, "com.byted.broadcast.lite"));
    }

    public void removeInvalidatedCallback(InvalidatedCallback invalidatedCallback) {
        this.mOnInvalidatedCallbacks.remove((InvalidatedCallback) ZeusTransformUtils.wrapperContextForParams(invalidatedCallback, InvalidatedCallback.class, "com.byted.broadcast.lite"));
    }

    public void invalidate() {
        if (this.mInvalid.compareAndSet(false, true)) {
            Iterator<InvalidatedCallback> it = this.mOnInvalidatedCallbacks.iterator();
            while (it.hasNext()) {
                ((InvalidatedCallback) ZeusTransformUtils.preCheckCast(it.next(), InvalidatedCallback.class, "com.byted.broadcast.lite")).onInvalidated();
            }
        }
    }

    public boolean isInvalid() {
        return this.mInvalid.get();
    }
}
