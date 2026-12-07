package com.yunke.home.data.checker;
final class FinalChecker$ensureMainProcessAuth$authorized$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $needGreen;

    public FinalChecker$ensureMainProcessAuth$authorized$1(boolean p1)
    {
        this.$needGreen = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        com.yunke.api.live.LanSoContext v0 = com.yunke.api.live.LanSoContext.a;
        int v1 = v0.o();
        if (this.$needGreen) {
            if ((v1 == 0) || (!v0.n())) {
                v1 = 0;
            } else {
                v1 = 1;
            }
        }
        return Boolean.valueOf(v1);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
