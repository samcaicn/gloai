package com.yunke.home.data.checker;
final class FinalChecker$processChecker$2$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.live.LiveService $liveService;

    public FinalChecker$processChecker$2$4(com.yunke.api.live.LiveService p1)
    {
        this.$liveService = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.k("主进程抠绿已授权，同步 init 到 live 进程（加载本地授权）", v1_1);
        this.$liveService.initLS();
        return;
    }
}
