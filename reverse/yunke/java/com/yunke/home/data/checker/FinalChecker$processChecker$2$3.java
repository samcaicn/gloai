package com.yunke.home.data.checker;
final class FinalChecker$processChecker$2$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.live.LiveService $liveService;

    public FinalChecker$processChecker$2$3(com.yunke.api.live.LiveService p1)
    {
        this.$liveService = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(this.$liveService.isGreenMattingAuth());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
