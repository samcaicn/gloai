package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import androidx.paging.ItemKeyedDataSource;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.IdentityHashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class WrapperItemKeyedDataSource<K, A, B> extends ItemKeyedDataSource<K, B> {
    private final IdentityHashMap<B, K> mKeyMap;
    private final Function<List<A>, List<B>> mListFunction;
    private final ItemKeyedDataSource<K, A> mSource;

    static /* synthetic */ List access$000(WrapperItemKeyedDataSource wrapperItemKeyedDataSource, List list) {
        return wrapperItemKeyedDataSource.convertWithStashedKeys((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrapperItemKeyedDataSource(ItemKeyedDataSource<K, A> itemKeyedDataSource, Function<List<A>, List<B>> function) {
        Function<List<A>, List<B>> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        this.mKeyMap = new IdentityHashMap<>();
        this.mSource = itemKeyedDataSource;
        this.mListFunction = function2;
    }

    @Override // androidx.paging.DataSource
    public void addInvalidatedCallback(DataSource.InvalidatedCallback invalidatedCallback) {
        this.mSource.addInvalidatedCallback((DataSource.InvalidatedCallback) ZeusTransformUtils.wrapperContextForParams(invalidatedCallback, DataSource.InvalidatedCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.paging.DataSource
    public void removeInvalidatedCallback(DataSource.InvalidatedCallback invalidatedCallback) {
        this.mSource.removeInvalidatedCallback((DataSource.InvalidatedCallback) ZeusTransformUtils.wrapperContextForParams(invalidatedCallback, DataSource.InvalidatedCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.paging.DataSource
    public void invalidate() {
        this.mSource.invalidate();
    }

    @Override // androidx.paging.DataSource
    public boolean isInvalid() {
        return this.mSource.isInvalid();
    }

    private List<B> convertWithStashedKeys(List<A> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<B> convert = convert(this.mListFunction, list2);
        synchronized (this.mKeyMap) {
            for (int i = 0; i < convert.size(); i++) {
                this.mKeyMap.put(convert.get(i), this.mSource.getKey(list2.get(i)));
            }
        }
        return convert;
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public void loadInitial(ItemKeyedDataSource.LoadInitialParams<K> loadInitialParams, final ItemKeyedDataSource.LoadInitialCallback<B> loadInitialCallback) {
        this.mSource.loadInitial(loadInitialParams, new ItemKeyedDataSource.LoadInitialCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource.1
            @Override // androidx.paging.ItemKeyedDataSource.LoadInitialCallback
            public void onResult(List<A> list, int i, int i2) {
                loadInitialCallback.onResult(WrapperItemKeyedDataSource.access$000(WrapperItemKeyedDataSource.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")), i, i2);
            }

            @Override // androidx.paging.ItemKeyedDataSource.LoadCallback
            public void onResult(List<A> list) {
                loadInitialCallback.onResult(WrapperItemKeyedDataSource.access$000(WrapperItemKeyedDataSource.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")));
            }
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public void loadAfter(ItemKeyedDataSource.LoadParams<K> loadParams, final ItemKeyedDataSource.LoadCallback<B> loadCallback) {
        this.mSource.loadAfter(loadParams, new ItemKeyedDataSource.LoadCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource.2
            @Override // androidx.paging.ItemKeyedDataSource.LoadCallback
            public void onResult(List<A> list) {
                loadCallback.onResult(WrapperItemKeyedDataSource.access$000(WrapperItemKeyedDataSource.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")));
            }
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public void loadBefore(ItemKeyedDataSource.LoadParams<K> loadParams, final ItemKeyedDataSource.LoadCallback<B> loadCallback) {
        this.mSource.loadBefore(loadParams, new ItemKeyedDataSource.LoadCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource.3
            @Override // androidx.paging.ItemKeyedDataSource.LoadCallback
            public void onResult(List<A> list) {
                loadCallback.onResult(WrapperItemKeyedDataSource.access$000(WrapperItemKeyedDataSource.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")));
            }
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public K getKey(B b2) {
        K k;
        synchronized (this.mKeyMap) {
            k = this.mKeyMap.get(b2);
        }
        return k;
    }
}
