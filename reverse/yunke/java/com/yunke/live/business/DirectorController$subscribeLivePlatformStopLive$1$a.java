package com.yunke.live.business;
public final class DirectorController$subscribeLivePlatformStopLive$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.DirectorController this$0;

    public DirectorController$subscribeLivePlatformStopLive$1$a(com.yunke.live.business.DirectorController p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p3, kotlin.coroutines.c p4)
    {
        if (p3 != null) {
            com.yunke.live.business.DirectorController.c(this.this$0).set(1);
        } else {
            if (com.yunke.live.business.DirectorController.c(this.this$0).compareAndSet(1, 0)) {
                Object[] v4_2 = new Object[0];
                timber.log.Timber.a.v("DirectorController").k("unregisterHookListener when stop live", v4_2);
                com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().u();
                com.yunke.live.business.DirectorController.d(this.this$0, 0);
            }
        }
        return kotlin.l.a;
    }
}
