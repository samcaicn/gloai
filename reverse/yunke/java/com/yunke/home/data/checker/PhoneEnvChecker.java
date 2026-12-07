package com.yunke.home.data.checker;
public final class PhoneEnvChecker extends com.yunke.home.data.checker.BaseChecker {
    public final com.yunke.api.live.model.LiveInfo c;

    public PhoneEnvChecker(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        super(100);
        super.c = p2;
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo h(com.yunke.home.data.checker.PhoneEnvChecker p0)
    {
        return p0.c;
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "手机环境检查中");
    }

    public Object f(android.content.Context p3, com.yunke.home.data.checker.a p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        p5.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.PhoneEnvChecker$processChecker$2(p3, this, 0)));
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
