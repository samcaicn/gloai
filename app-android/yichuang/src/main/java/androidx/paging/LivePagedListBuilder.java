package androidx.paging;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.LiveData;
import androidx.paging.DataSource;
import androidx.paging.PagedList;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LivePagedListBuilder<Key, Value> {
    private PagedList.BoundaryCallback mBoundaryCallback;
    private PagedList.Config mConfig;
    private DataSource.Factory<Key, Value> mDataSourceFactory;
    private Executor mFetchExecutor;
    private Key mInitialLoadKey;

    public LivePagedListBuilder(DataSource.Factory<Key, Value> factory, PagedList.Config config) {
        this.mFetchExecutor = ArchTaskExecutor.getIOThreadExecutor();
        if (config == null) {
            throw new IllegalArgumentException("PagedList.Config must be provided");
        }
        if (factory == null) {
            throw new IllegalArgumentException("DataSource.Factory must be provided");
        }
        this.mDataSourceFactory = factory;
        this.mConfig = config;
    }

    public LivePagedListBuilder(DataSource.Factory<Key, Value> factory, int i) {
        this(factory, new PagedList.Config.Builder().setPageSize(i).build());
    }

    public LivePagedListBuilder<Key, Value> setInitialLoadKey(Key key) {
        this.mInitialLoadKey = key;
        return this;
    }

    public LivePagedListBuilder<Key, Value> setBoundaryCallback(PagedList.BoundaryCallback<Value> boundaryCallback) {
        this.mBoundaryCallback = boundaryCallback;
        return this;
    }

    public LivePagedListBuilder<Key, Value> setFetchExecutor(Executor executor) {
        this.mFetchExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        return this;
    }

    public LiveData<PagedList<Value>> build() {
        return create(this.mInitialLoadKey, this.mConfig, this.mBoundaryCallback, this.mDataSourceFactory, ArchTaskExecutor.getMainThreadExecutor(), this.mFetchExecutor);
    }

    private static <Key, Value> LiveData<PagedList<Value>> create(Key key, PagedList.Config config, PagedList.BoundaryCallback boundaryCallback, DataSource.Factory<Key, Value> factory, Executor executor, Executor executor2) {
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, "com.byted.broadcast.lite");
        return new ComputableLiveData<PagedList<Value>>(executor4, key, factory, config, executor3, executor4, boundaryCallback) { // from class: androidx.paging.LivePagedListBuilder.1
            private final DataSource.InvalidatedCallback mCallback;
            private DataSource<Key, Value> mDataSource;
            private PagedList<Value> mList;
            final /* synthetic */ PagedList.BoundaryCallback val$boundaryCallback;
            final /* synthetic */ PagedList.Config val$config;
            final /* synthetic */ DataSource.Factory val$dataSourceFactory;
            final /* synthetic */ Executor val$fetchExecutor;
            final /* synthetic */ Object val$initialLoadKey;
            final /* synthetic */ Executor val$notifyExecutor;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                    java.util.concurrent.Executor r3 = (java.util.concurrent.Executor) r3
                    java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
                    java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                    java.util.concurrent.Executor r7 = (java.util.concurrent.Executor) r7
                    java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                    java.util.concurrent.Executor r8 = (java.util.concurrent.Executor) r8
                    r2.val$initialLoadKey = r4
                    r2.val$dataSourceFactory = r5
                    r2.val$config = r6
                    r2.val$notifyExecutor = r7
                    r2.val$fetchExecutor = r8
                    r2.val$boundaryCallback = r9
                    r2.<init>(r3)
                    androidx.paging.LivePagedListBuilder$1$1 r3 = new androidx.paging.LivePagedListBuilder$1$1
                    r3.<init>()
                    r2.mCallback = r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.LivePagedListBuilder.AnonymousClass1.<init>(java.util.concurrent.Executor, java.lang.Object, androidx.paging.DataSource$Factory, androidx.paging.PagedList$Config, java.util.concurrent.Executor, java.util.concurrent.Executor, androidx.paging.PagedList$BoundaryCallback):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.ComputableLiveData
            public PagedList<Value> compute() {
                PagedList<Value> build;
                Object obj = this.val$initialLoadKey;
                PagedList<Value> pagedList = this.mList;
                if (pagedList != null) {
                    obj = pagedList.getLastKey();
                }
                do {
                    DataSource<Key, Value> dataSource = this.mDataSource;
                    if (dataSource != null) {
                        dataSource.removeInvalidatedCallback(this.mCallback);
                    }
                    DataSource<Key, Value> create = this.val$dataSourceFactory.create();
                    this.mDataSource = create;
                    create.addInvalidatedCallback(this.mCallback);
                    build = new PagedList.Builder(this.mDataSource, this.val$config).setNotifyExecutor(this.val$notifyExecutor).setFetchExecutor(this.val$fetchExecutor).setBoundaryCallback(this.val$boundaryCallback).setInitialKey(obj).build();
                    this.mList = build;
                } while (build.isDetached());
                return this.mList;
            }
        }.getLiveData();
    }
}
