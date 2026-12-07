package com.yunke.tts;
final class TTSCacheManager$cleanupOrphanFiles$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.tts.TTSCacheManager this$0;

    public TTSCacheManager$cleanupOrphanFiles$1(com.yunke.tts.TTSCacheManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.tts.TTSCacheManager.a(this.this$0, this);
    }
}
