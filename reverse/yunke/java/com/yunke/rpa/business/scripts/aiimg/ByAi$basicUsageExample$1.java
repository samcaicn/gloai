package com.yunke.rpa.business.scripts.aiimg;
final class ByAi$basicUsageExample$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    final synthetic String $findStr;
    int label;

    public ByAi$basicUsageExample$1(String p1, android.content.Context p2, kotlin.coroutines.c p3)
    {
        this.$findStr = p1;
        this.$context = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.aiimg.ByAi$basicUsageExample$1(this.$findStr, this.$context, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ByAi$basicUsageExample$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p16)
    {
        String v0_4;
        Object v12 = kotlin.coroutines.intrinsics.a.e();
        String v0_3 = this.label;
        try {
            if (v0_3 == null) {
                kotlin.e.b(p16);
                String v0_1;
                String v0_0 = com.yunke.base.data.d.a.l();
                if (v0_0 == null) {
                    v0_1 = "";
                } else {
                    v0_1 = v0_0.getCompany();
                    if (v0_1 == null) {
                    }
                }
                timber.log.Timber$b v10 = v0_1;
                Object[] v2_0 = this.$findStr;
                StringBuilder v3_0 = this.$context;
                this.label = 1;
                v0_4 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", v2_0, v3_0, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN, 1, "", 1, "ai图像识别", com.yunke.rpa.business.scripts.aiimg.TextMatchMode.EQUALS, v10, this);
                if (v0_4 != v12) {
                    String v0_7 = ((java.util.List) v0_4);
                    if ((v0_7 == null) || (v0_7.isEmpty())) {
                        Object[] v2_1 = new Object[0];
                        timber.log.Timber.a.v("脚本执行").a("未找到指定文字", v2_1);
                    } else {
                        String v0_11 = ((com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel) v0_7.get(0));
                        if (v0_11 != null) {
                            timber.log.Timber$b v1_6 = timber.log.Timber.a.v("脚本执行");
                            Object[] v2_2 = v0_11.getContent();
                            String v0_12 = v0_11.getBbox();
                            StringBuilder v3_2 = new StringBuilder();
                            v3_2.append("找到文字：");
                            v3_2.append(v2_2);
                            v3_2.append("，坐标：");
                            v3_2.append(v0_12);
                            Object[] v2_4 = new Object[0];
                            v1_6.a(v3_2.toString(), v2_4);
                        }
                    }
                } else {
                    return v12;
                }
            } else {
                if (v0_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p16);
                    v0_4 = p16;
                }
            }
        } catch (String v0_14) {
            timber.log.Timber$b v1_8 = timber.log.Timber.a.v("脚本执行");
            String v0_15 = v0_14.getMessage();
            Object[] v2_6 = new StringBuilder();
            v2_6.append("查找文字异常：");
            v2_6.append(v0_15);
            Object[] v2_7 = new Object[0];
            v1_8.r(v2_6.toString(), v2_7);
        }
        return kotlin.l.a;
    }
}
