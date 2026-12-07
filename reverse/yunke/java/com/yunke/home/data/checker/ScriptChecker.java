package com.yunke.home.data.checker;
public final class ScriptChecker extends com.yunke.home.data.checker.BaseChecker {
    public static final com.yunke.home.data.checker.ScriptChecker$Companion Companion;
    public final kotlin.c c;
    public final kotlin.c d;

    static ScriptChecker()
    {
        com.yunke.home.data.checker.ScriptChecker.Companion = new com.yunke.home.data.checker.ScriptChecker$Companion(0);
        return;
    }

    public ScriptChecker()
    {
        super(107);
        super.c = kotlin.d.a(com.yunke.home.data.checker.ScriptChecker$studioRepository$2.INSTANCE);
        super.d = kotlin.d.a(com.yunke.home.data.checker.ScriptChecker$remoteScriptDao$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.api.home.model.RemoteScriptEntity h(com.yunke.home.data.checker.ScriptChecker p0, String p1, String p2, com.yunke.home.model.response.LiveScriptResponse p3)
    {
        return p0.k(p1, p2, p3);
    }

    public static final synthetic com.yunke.api.home.model.RemoteScriptDao i(com.yunke.home.data.checker.ScriptChecker p0)
    {
        return p0.l();
    }

    public static final synthetic com.yunke.home.data.StudioRepository j(com.yunke.home.data.checker.ScriptChecker p0)
    {
        return p0.m();
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "剧本检查中");
    }

    public Object f(android.content.Context p3, com.yunke.home.data.checker.a p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        p5.add(kotlinx.coroutines.flow.e.z(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.ScriptChecker$processChecker$flow$1(p4, this, 0)), kotlinx.coroutines.x0.b()));
        kotlin.l v2_1 = this.d();
        if (v2_1 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v2_3 = v2_1.f(p3, p4, p5, p6);
            if (v2_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v2_3;
            }
        }
    }

    public final com.yunke.api.home.model.RemoteScriptEntity k(String p22, String p23, com.yunke.home.model.response.LiveScriptResponse p24)
    {
        long v1_3 = p24.getContent();
        if (v1_3 == 0) {
            v1_3 = "";
        }
        long v1_0;
        String v5 = v1_3;
        long v1_16 = p24.getGoodsId();
        if (v1_16 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = v1_16.longValue();
        }
        int v8;
        long v6 = v1_0;
        long v1_1 = p24.getGoods();
        String v2 = 0;
        if (v1_1 == 0) {
            v8 = 0;
        } else {
            v8 = v1_1.getName();
        }
        int v9;
        long v1_4 = p24.getGoods();
        String v3_0 = 0;
        if (v1_4 == 0) {
            v9 = 0;
        } else {
            v9 = v1_4.getPrice();
        }
        long v1_6 = p24.getGoods();
        if (v1_6 != 0) {
            v3_0 = v1_6.getOriginPrice();
        }
        int v11;
        int v10 = v3_0;
        long v1_7 = p24.getGoods();
        if (v1_7 == 0) {
            v11 = 0;
        } else {
            v11 = v1_7.getFirstCategory();
        }
        int v12;
        long v1_9 = p24.getGoods();
        if (v1_9 == 0) {
            v12 = 0;
        } else {
            v12 = v1_9.getSecondCategory();
        }
        int v13;
        long v1_11 = p24.getGoods();
        if (v1_11 == 0) {
            v13 = 0;
        } else {
            v13 = v1_11.getSaleTips();
        }
        int v14;
        long v1_13 = p24.getGoods();
        if (v1_13 == 0) {
            v14 = 0;
        } else {
            v14 = v1_13.getDiscounts();
        }
        long v1_15 = p24.getGoods();
        if (v1_15 != 0) {
            v2 = v1_15.getSalesGuarantee();
        }
        return new com.yunke.api.home.model.RemoteScriptEntity(0, p22, p23, v5, v6, v8, v9, v10, v11, v12, v13, v14, v2, p24.getPage(), 0, 16385, 0);
    }

    public final com.yunke.api.home.model.RemoteScriptDao l()
    {
        return ((com.yunke.api.home.model.RemoteScriptDao) this.d.getValue());
    }

    public final com.yunke.home.data.StudioRepository m()
    {
        return ((com.yunke.home.data.StudioRepository) this.c.getValue());
    }
}
