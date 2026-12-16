package android.tracing.perfetto;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class DataSourceInstance implements AutoCloseable {
    private final DataSource mDataSource;
    private final int mInstanceIndex;

    public DataSourceInstance(DataSource dataSource, int instanceIndex) {
        this.mDataSource = dataSource;
        this.mInstanceIndex = instanceIndex;
    }

    protected void onStart(StartCallbackArguments args) {
    }

    protected void onFlush(FlushCallbackArguments args) {
    }

    protected void onStop(StopCallbackArguments args) {
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        release();
    }

    public void release() {
        this.mDataSource.releaseDataSourceInstance(this.mInstanceIndex);
    }

    public final int getInstanceIndex() {
        return this.mInstanceIndex;
    }
}
