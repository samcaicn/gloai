package com.yunke.home.ui.liveStream.checker;
public final class LiveCheckerViewModel$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$a(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p1, com.yunke.api.live.model.LiveInfo p2)
    {
        this.this$0 = p1;
        this.$liveInfo = p2;
        return;
    }

    public final Object emit(com.yunke.home.model.vo.LiveCheckVO p3, kotlin.coroutines.c p4)
    {
        String v1_2 = new Object[0];
        timber.log.Timber.a.a(p3.toString(), v1_2);
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.f(this.this$0).setValue(p3);
        if (p3.isError()) {
            com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v4_2 = this.this$0;
            String v0_1 = this.$liveInfo.getRealRoomCode();
            if (v0_1 == null) {
                v0_1 = "";
            }
            com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.h(v4_2, v0_1, this.$liveInfo.getTaskInfo().getLivePlatform(), p3.getStateMessage(), p3.getCode());
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.home.model.vo.LiveCheckVO) p1), p2);
    }
}
