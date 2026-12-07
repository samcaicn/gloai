package com.yunke.repository.net.util;
final class FlowKtxKt$collectIn$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 $listenerBuilder;

    FlowKtxKt$collectIn$1$1(kotlin.jvm.functions.Function1 p1)
    {
        this.$listenerBuilder = p1;
        return;
    }

    public final Object emit(com.yunke.repository.net.model.RequestCallBack p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.repository.net.util.ResultBuilderKt.parseData(p1, this.$listenerBuilder);
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.emit(((com.yunke.repository.net.model.RequestCallBack) p1), p2);
    }
}
