package android.tracing.perfetto;

import android.tracing.perfetto.DataSourceInstance;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface TraceFunction<DataSourceInstanceType extends DataSourceInstance, TlsStateType, IncrementalStateType> {
    void trace(TracingContext<DataSourceInstanceType, TlsStateType, IncrementalStateType> tracingContext);
}
