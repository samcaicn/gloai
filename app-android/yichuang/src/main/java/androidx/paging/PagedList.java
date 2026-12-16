package androidx.paging;

import androidx.appcompat.widget.ActivityChooserView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class PagedList<T> extends AbstractList<T> {
    final Executor mBackgroundThreadExecutor;
    final BoundaryCallback<T> mBoundaryCallback;
    private boolean mBoundaryCallbackBeginDeferred;
    private boolean mBoundaryCallbackEndDeferred;
    private final ArrayList<WeakReference<Callback>> mCallbacks;
    final Config mConfig;
    private final AtomicBoolean mDetached;
    private int mHighestIndexAccessed;
    T mLastItem;
    int mLastLoad;
    private int mLowestIndexAccessed;
    final Executor mMainThreadExecutor;
    final PagedStorage<T> mStorage;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class BoundaryCallback<T> {
        public void onItemAtEndLoaded(T t) {
        }

        public void onItemAtFrontLoaded(T t) {
        }

        public void onZeroItemsLoaded() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class Callback {
        public abstract void onChanged(int i, int i2);

        public abstract void onInserted(int i, int i2);

        public abstract void onRemoved(int i, int i2);
    }

    abstract void dispatchUpdatesSinceSnapshot(PagedList<T> pagedList, Callback callback);

    public abstract DataSource<?, T> getDataSource();

    public abstract Object getLastKey();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isContiguous();

    abstract void loadAroundInternal(int i);

    static /* synthetic */ PagedList access$000(DataSource dataSource, Executor executor, Executor executor2, BoundaryCallback boundaryCallback, Config config, Object obj) {
        return create(dataSource, (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite"), (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite"), boundaryCallback, config, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PagedList(PagedStorage<T> pagedStorage, Executor executor, Executor executor2, BoundaryCallback<T> boundaryCallback, Config config) {
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite");
        this.mLastLoad = 0;
        this.mLastItem = null;
        this.mBoundaryCallbackBeginDeferred = false;
        this.mBoundaryCallbackEndDeferred = false;
        this.mLowestIndexAccessed = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mHighestIndexAccessed = Integer.MIN_VALUE;
        this.mDetached = new AtomicBoolean(false);
        this.mCallbacks = new ArrayList<>();
        this.mStorage = pagedStorage;
        this.mMainThreadExecutor = executor3;
        this.mBackgroundThreadExecutor = executor4;
        this.mBoundaryCallback = boundaryCallback;
        this.mConfig = config;
    }

    private static <K, T> PagedList<T> create(DataSource<K, T> dataSource, Executor executor, Executor executor2, BoundaryCallback<T> boundaryCallback, Config config, K k) {
        int i;
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite");
        if (dataSource.isContiguous() || !config.enablePlaceholders) {
            if (!dataSource.isContiguous()) {
                dataSource = ((PositionalDataSource) ZeusTransformUtils.preCheckCast(dataSource, PositionalDataSource.class, "com.byted.broadcast.lite")).wrapAsContiguousWithoutPlaceholders();
                if (k != null) {
                    i = ((Integer) ZeusTransformUtils.preCheckCast(k, Integer.class, "com.byted.broadcast.lite")).intValue();
                    return new ContiguousPagedList((ContiguousDataSource) ZeusTransformUtils.preCheckCast(dataSource, ContiguousDataSource.class, "com.byted.broadcast.lite"), executor3, executor4, boundaryCallback, config, k, i);
                }
            }
            i = -1;
            return new ContiguousPagedList((ContiguousDataSource) ZeusTransformUtils.preCheckCast(dataSource, ContiguousDataSource.class, "com.byted.broadcast.lite"), executor3, executor4, boundaryCallback, config, k, i);
        }
        return new TiledPagedList((PositionalDataSource) ZeusTransformUtils.preCheckCast(dataSource, PositionalDataSource.class, "com.byted.broadcast.lite"), executor3, executor4, boundaryCallback, config, k != null ? ((Integer) ZeusTransformUtils.preCheckCast(k, Integer.class, "com.byted.broadcast.lite")).intValue() : 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Builder<Key, Value> {
        private BoundaryCallback mBoundaryCallback;
        private final Config mConfig;
        private final DataSource<Key, Value> mDataSource;
        private Executor mFetchExecutor;
        private Key mInitialKey;
        private Executor mNotifyExecutor;

        public Builder(DataSource<Key, Value> dataSource, Config config) {
            if (dataSource == null) {
                throw new IllegalArgumentException("DataSource may not be null");
            }
            if (config == null) {
                throw new IllegalArgumentException("Config may not be null");
            }
            this.mDataSource = dataSource;
            this.mConfig = config;
        }

        public Builder(DataSource<Key, Value> dataSource, int i) {
            this(dataSource, new Config.Builder().setPageSize(i).build());
        }

        public Builder<Key, Value> setNotifyExecutor(Executor executor) {
            this.mNotifyExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder<Key, Value> setFetchExecutor(Executor executor) {
            this.mFetchExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder<Key, Value> setBoundaryCallback(BoundaryCallback boundaryCallback) {
            this.mBoundaryCallback = boundaryCallback;
            return this;
        }

        public Builder<Key, Value> setInitialKey(Key key) {
            this.mInitialKey = key;
            return this;
        }

        public PagedList<Value> build() {
            Executor executor = this.mNotifyExecutor;
            if (executor == null) {
                throw new IllegalArgumentException("MainThreadExecutor required");
            }
            Executor executor2 = this.mFetchExecutor;
            if (executor2 == null) {
                throw new IllegalArgumentException("BackgroundThreadExecutor required");
            }
            return PagedList.access$000(this.mDataSource, executor, executor2, this.mBoundaryCallback, this.mConfig, this.mInitialKey);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        T t = this.mStorage.get(i);
        if (t != null) {
            this.mLastItem = t;
        }
        return t;
    }

    public void loadAround(int i) {
        this.mLastLoad = getPositionOffset() + i;
        loadAroundInternal(i);
        this.mLowestIndexAccessed = Math.min(this.mLowestIndexAccessed, i);
        this.mHighestIndexAccessed = Math.max(this.mHighestIndexAccessed, i);
        tryDispatchBoundaryCallbacks(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deferBoundaryCallbacks(final boolean z, final boolean z2, final boolean z3) {
        if (this.mBoundaryCallback == null) {
            throw new IllegalStateException("Can't defer BoundaryCallback, no instance");
        }
        if (this.mLowestIndexAccessed == Integer.MAX_VALUE) {
            this.mLowestIndexAccessed = this.mStorage.size();
        }
        if (this.mHighestIndexAccessed == Integer.MIN_VALUE) {
            this.mHighestIndexAccessed = 0;
        }
        if (z || z2 || z3) {
            this.mMainThreadExecutor.execute(new Runnable() { // from class: androidx.paging.PagedList.1
                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        PagedList.this.mBoundaryCallback.onZeroItemsLoaded();
                    }
                    if (z2) {
                        PagedList.this.mBoundaryCallbackBeginDeferred = true;
                    }
                    if (z3) {
                        PagedList.this.mBoundaryCallbackEndDeferred = true;
                    }
                    PagedList.this.tryDispatchBoundaryCallbacks(false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryDispatchBoundaryCallbacks(boolean z) {
        final boolean z2 = this.mBoundaryCallbackBeginDeferred && this.mLowestIndexAccessed <= this.mConfig.prefetchDistance;
        final boolean z3 = this.mBoundaryCallbackEndDeferred && this.mHighestIndexAccessed >= (size() - 1) - this.mConfig.prefetchDistance;
        if (z2 || z3) {
            if (z2) {
                this.mBoundaryCallbackBeginDeferred = false;
            }
            if (z3) {
                this.mBoundaryCallbackEndDeferred = false;
            }
            if (z) {
                this.mMainThreadExecutor.execute(new Runnable() { // from class: androidx.paging.PagedList.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PagedList.this.dispatchBoundaryCallbacks(z2, z3);
                    }
                });
            } else {
                dispatchBoundaryCallbacks(z2, z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchBoundaryCallbacks(boolean z, boolean z2) {
        if (z) {
            this.mBoundaryCallback.onItemAtFrontLoaded(this.mStorage.getFirstLoadedItem());
        }
        if (z2) {
            this.mBoundaryCallback.onItemAtEndLoaded(this.mStorage.getLastLoadedItem());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void offsetAccessIndices(int i) {
        this.mLastLoad += i;
        this.mLowestIndexAccessed += i;
        this.mHighestIndexAccessed += i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.mStorage.size();
    }

    public boolean isImmutable() {
        return isDetached();
    }

    public List<T> snapshot() {
        return isImmutable() ? this : new SnapshotPagedList(this);
    }

    public Config getConfig() {
        return this.mConfig;
    }

    public boolean isDetached() {
        return this.mDetached.get();
    }

    public void detach() {
        this.mDetached.set(true);
    }

    public int getPositionOffset() {
        return this.mStorage.getPositionOffset();
    }

    public void addWeakCallback(List<T> list, Callback callback) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null && list2 != this) {
            if (list2.isEmpty()) {
                if (!this.mStorage.isEmpty()) {
                    callback.onInserted(0, this.mStorage.size());
                }
            } else {
                dispatchUpdatesSinceSnapshot((PagedList) ZeusTransformUtils.preCheckCast(list2, PagedList.class, "com.byted.broadcast.lite"), callback);
            }
        }
        for (int size = this.mCallbacks.size() - 1; size >= 0; size--) {
            if (((Callback) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.mCallbacks.get(size), WeakReference.class, "com.byted.broadcast.lite")).get(), Callback.class, "com.byted.broadcast.lite")) == null) {
                this.mCallbacks.remove(size);
            }
        }
        this.mCallbacks.add(new WeakReference<>(callback));
    }

    public void removeWeakCallback(Callback callback) {
        for (int size = this.mCallbacks.size() - 1; size >= 0; size--) {
            Callback callback2 = (Callback) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.mCallbacks.get(size), WeakReference.class, "com.byted.broadcast.lite")).get(), Callback.class, "com.byted.broadcast.lite");
            if (callback2 == null || callback2 == callback) {
                this.mCallbacks.remove(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyInserted(int i, int i2) {
        if (i2 != 0) {
            for (int size = this.mCallbacks.size() - 1; size >= 0; size--) {
                Callback callback = (Callback) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.mCallbacks.get(size), WeakReference.class, "com.byted.broadcast.lite")).get(), Callback.class, "com.byted.broadcast.lite");
                if (callback != null) {
                    callback.onInserted(i, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyChanged(int i, int i2) {
        if (i2 != 0) {
            for (int size = this.mCallbacks.size() - 1; size >= 0; size--) {
                Callback callback = (Callback) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.mCallbacks.get(size), WeakReference.class, "com.byted.broadcast.lite")).get(), Callback.class, "com.byted.broadcast.lite");
                if (callback != null) {
                    callback.onChanged(i, i2);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Config {
        public final boolean enablePlaceholders;
        public final int initialLoadSizeHint;
        public final int pageSize;
        public final int prefetchDistance;

        private Config(int i, int i2, boolean z, int i3) {
            this.pageSize = i;
            this.prefetchDistance = i2;
            this.enablePlaceholders = z;
            this.initialLoadSizeHint = i3;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class Builder {
            private int mPageSize = -1;
            private int mPrefetchDistance = -1;
            private int mInitialLoadSizeHint = -1;
            private boolean mEnablePlaceholders = true;

            public Builder setPageSize(int i) {
                this.mPageSize = i;
                return this;
            }

            public Builder setPrefetchDistance(int i) {
                this.mPrefetchDistance = i;
                return this;
            }

            public Builder setEnablePlaceholders(boolean z) {
                this.mEnablePlaceholders = z;
                return this;
            }

            public Builder setInitialLoadSizeHint(int i) {
                this.mInitialLoadSizeHint = i;
                return this;
            }

            public Config build() {
                int i = this.mPageSize;
                if (i < 1) {
                    throw new IllegalArgumentException("Page size must be a positive number");
                }
                if (this.mPrefetchDistance < 0) {
                    this.mPrefetchDistance = i;
                }
                if (this.mInitialLoadSizeHint < 0) {
                    this.mInitialLoadSizeHint = i * 3;
                }
                boolean z = this.mEnablePlaceholders;
                if (!z && this.mPrefetchDistance == 0) {
                    throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
                }
                return new Config(i, this.mPrefetchDistance, z, this.mInitialLoadSizeHint);
            }
        }
    }
}
