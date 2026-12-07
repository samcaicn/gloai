package com.yunke.home.data.checker;
public final class NetworkEnvChecker extends com.yunke.home.data.checker.BaseChecker {

    public NetworkEnvChecker()
    {
        super(101);
        return;
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "网络环境检查中");
    }

    public Object f(android.content.Context p3, com.yunke.home.data.checker.a p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        p5.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.NetworkEnvChecker$processChecker$2(this, 0)));
        kotlin.l v2_3 = this.d();
        if (v2_3 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v2_1 = v2_3.f(p3, p4, p5, p6);
            if (v2_1 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v2_1;
            }
        }
    }
}
