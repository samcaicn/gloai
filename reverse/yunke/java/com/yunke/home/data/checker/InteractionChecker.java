package com.yunke.home.data.checker;
public final class InteractionChecker extends com.yunke.home.data.checker.BaseChecker {

    public InteractionChecker()
    {
        super(105);
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.InteractionChecker p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.i(p1, p2);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "互动话术检查中");
    }

    public Object f(android.content.Context p3, com.yunke.home.data.checker.a p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        p5.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.InteractionChecker$processChecker$flow$1(p4, this, p3, 0)));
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

    public final Object i(String p5, kotlin.coroutines.c p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.home.data.checker.InteractionChecker$downloadFile$1)) {
            v0_2 = new com.yunke.home.data.checker.InteractionChecker$downloadFile$1(this, p6);
        } else {
            v0_2 = ((com.yunke.home.data.checker.InteractionChecker$downloadFile$1) p6);
            String v1_2 = ((com.yunke.home.data.checker.InteractionChecker$downloadFile$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.InteractionChecker$downloadFile$1) p6).label = (v1_2 - -2147483648);
            }
        }
        Object[] v6_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            if (this.e(p5)) {
                return com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p5);
            } else {
                v0_2.L$0 = p5;
                v0_2.label = 1;
                v6_1 = com.yunke.home.data.CheckerHelper.a.b(p5, v0_2);
                if (v6_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                int v4_5 = new IllegalStateException;
                v4_5("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_5;
            } else {
                p5 = ((String) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        if (!((Boolean) v6_1).booleanValue()) {
            Object[] v6_6 = new Object[0];
            timber.log.Timber.a.a("下载失败", v6_6);
            return 0;
        } else {
            String v0_4 = new StringBuilder();
            v0_4.append("下载成功：");
            v0_4.append(p5);
            Object[] v6_7 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v6_7);
            return com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p5);
        }
    }
}
