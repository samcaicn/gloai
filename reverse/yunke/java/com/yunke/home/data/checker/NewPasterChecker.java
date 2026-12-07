package com.yunke.home.data.checker;
public final class NewPasterChecker extends com.yunke.home.data.checker.BaseChecker {

    public NewPasterChecker()
    {
        super(106);
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.NewPasterChecker p0, com.yunke.api.studio.model.ImageComponent p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.i(p1, p2, p3);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "贴片检查中");
    }

    public Object f(android.content.Context p5, com.yunke.home.data.checker.a p6, java.util.List p7, kotlin.coroutines.c p8)
    {
        kotlinx.coroutines.flow.c v0_4 = p6.a().getComponents();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        kotlinx.coroutines.flow.c v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            int v2_1 = v0_5.next();
            if ((v2_1 instanceof com.yunke.api.studio.model.ImageComponent)) {
                v1_1.add(v2_1);
            }
        }
        p7.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.NewPasterChecker$processChecker$flow$1(v1_1, this, p6, 0)));
        kotlin.l v4_1 = this.d();
        if (v4_1 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v4_3 = v4_1.f(p5, p6, p7, p8);
            if (v4_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v4_3;
            }
        }
    }

    public final Object i(com.yunke.api.studio.model.ImageComponent p24, kotlinx.coroutines.flow.d p25, kotlin.coroutines.c p26)
    {
        String v1_1;
        int v2_0;
        if (!(p26 instanceof com.yunke.home.data.checker.NewPasterChecker$downloadImages$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.data.checker.NewPasterChecker$downloadImages$1(this, p26);
        } else {
            v1_1 = ((com.yunke.home.data.checker.NewPasterChecker$downloadImages$1) p26);
            int v2_3 = ((com.yunke.home.data.checker.NewPasterChecker$downloadImages$1) p26).label;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewPasterChecker$downloadImages$1) p26).label = (v2_3 - -2147483648);
                v2_0 = this;
            }
        }
        Object v0_5;
        int v4_0;
        boolean v11_0;
        kotlinx.coroutines.flow.d v13_0;
        String v1_2;
        int v2_2;
        Object v14_2;
        kotlinx.coroutines.flow.d v13_1;
        int v26_2;
        Object[] v12_1;
        String v15_8;
        boolean v11_1;
        Object[] v12_0;
        int v4_2;
        Object v0_7 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.a.e();
        int v4_1 = v1_1.label;
        String v8_2 = 1;
        if (v4_1 == 0) {
            kotlin.e.b(v0_7);
            Object v0_15 = p24.getAllImagePaths();
            if (!v0_15.isEmpty()) {
                Object v0_16 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v0_15);
                v11_0 = v1_1;
                v12_0 = v0_16.size();
                v13_0 = 0;
                v1_2 = p25;
                v4_0 = v0_16;
                v0_5 = p24;
                while (v13_0 < v12_0) {
                    Object v14_1 = ((String) v4_0.get(v13_0));
                    if (!kotlin.text.StringsKt__StringsKt.W(v14_1)) {
                        if (com.yunke.base.utils.u.a.a(v14_1)) {
                            if (v2_0.e(v14_1)) {
                                v26_2 = v8_2;
                                v4_0.set(v13_0, com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v14_1));
                                v13_0++;
                                v8_2 = v26_2;
                            } else {
                                v26_2 = v8_2;
                                String v8_6 = new StringBuilder();
                                v8_6.append("贴片文件不存在：");
                                v8_6.append(v14_1);
                                String v8_7 = new Object[0];
                                timber.log.Timber.a.a(v8_6.toString(), v8_7);
                                Object v5_9 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v2_0.c(), "贴片下载中");
                                v11_0.L$0 = v2_0;
                                v11_0.L$1 = v0_5;
                                v11_0.L$2 = v1_2;
                                v11_0.L$3 = v4_0;
                                v11_0.L$4 = v14_1;
                                v11_0.I$0 = v13_0;
                                v11_0.I$1 = v12_0;
                                v11_0.label = 2;
                                if (v1_2.emit(v5_9, v11_0) != v3_0) {
                                    v15_8 = v2_0;
                                    v2_2 = v12_0;
                                    v12_1 = v4_0;
                                    v4_2 = v13_0;
                                    v13_1 = v1_2;
                                    v1_1 = v11_0;
                                    v11_1 = v14_1;
                                    v14_2 = v0_5;
                                    v1_1.L$0 = v15_8;
                                    v1_1.L$1 = v14_2;
                                    v1_1.L$2 = v13_1;
                                    v1_1.L$3 = v12_1;
                                    v1_1.L$4 = v11_1;
                                    v1_1.I$0 = v4_2;
                                    v1_1.I$1 = v2_2;
                                    v1_1.label = 3;
                                    v0_7 = com.yunke.home.data.CheckerHelper.a.b(v11_1, v1_1);
                                    if (v0_7 == v3_0) {
                                        return v3_0;
                                    } else {
                                        if (!((Boolean) v0_7).booleanValue()) {
                                            int v2_5 = new StringBuilder();
                                            v2_5.append("贴片下载失败：");
                                            v2_5.append(v11_1);
                                            int v4_7 = new Object[0];
                                            timber.log.Timber.a.a(v2_5.toString(), v4_7);
                                            Object v0_21 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v15_8.c(), "贴片下载失败", 0, 4, 0);
                                            v1_1.L$0 = 0;
                                            v1_1.L$1 = 0;
                                            v1_1.L$2 = 0;
                                            v1_1.L$3 = 0;
                                            v1_1.L$4 = 0;
                                            v1_1.label = 4;
                                            if (v13_1.emit(v0_21, v1_1) == v3_0) {
                                                return v3_0;
                                            }
                                        } else {
                                            Object v5_2 = new StringBuilder();
                                            v5_2.append("贴片下载成功：");
                                            v5_2.append(v11_1);
                                            String v8_1 = new Object[0];
                                            timber.log.Timber.a.a(v5_2.toString(), v8_1);
                                            v12_1.set(v4_2, com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v11_1));
                                            v11_0 = v1_1;
                                            v1_2 = v13_1;
                                            v0_5 = v14_2;
                                            v13_0 = v4_2;
                                            v4_0 = v12_1;
                                            v12_0 = v2_2;
                                            v2_0 = v15_8;
                                        }
                                        return d4.a.a(0);
                                    }
                                }
                            }
                        } else {
                            if (!w.b.a(new java.io.File(v14_1))) {
                                Object v0_9 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_0.c(), "贴片获取失败", 0, 4, 0);
                                v11_0.L$0 = 0;
                                v11_0.L$1 = 0;
                                v11_0.L$2 = 0;
                                v11_0.L$3 = 0;
                                v11_0.L$4 = 0;
                                v11_0.label = v8_2;
                                if (v1_2.emit(v0_9, v11_0) != v3_0) {
                                    return d4.a.a(0);
                                }
                            }
                        }
                    }
                    v26_2 = v8_2;
                }
                int v26_1 = v8_2;
                v0_5.setImagePathList(v4_0);
                return d4.a.a(v26_1);
            } else {
                return d4.a.a(1);
            }
        } else {
            if (v4_1 == 1) {
                kotlin.e.b(v0_7);
                return d4.a.a(0);
            } else {
                if (v4_1 == 2) {
                    v2_2 = v1_1.I$1;
                    v4_2 = v1_1.I$0;
                    v11_1 = ((String) v1_1.L$4);
                    v12_1 = ((java.util.List) v1_1.L$3);
                    v13_1 = ((kotlinx.coroutines.flow.d) v1_1.L$2);
                    v14_2 = ((com.yunke.api.studio.model.ImageComponent) v1_1.L$1);
                    v15_8 = ((com.yunke.home.data.checker.NewPasterChecker) v1_1.L$0);
                    kotlin.e.b(v0_7);
                    v26_2 = 1;
                } else {
                    if (v4_1 == 3) {
                        v2_2 = v1_1.I$1;
                        v4_2 = v1_1.I$0;
                        v11_1 = ((String) v1_1.L$4);
                        v12_1 = ((java.util.List) v1_1.L$3);
                        v13_1 = ((kotlinx.coroutines.flow.d) v1_1.L$2);
                        v14_2 = ((com.yunke.api.studio.model.ImageComponent) v1_1.L$1);
                        v15_8 = ((com.yunke.home.data.checker.NewPasterChecker) v1_1.L$0);
                        kotlin.e.b(v0_7);
                        v26_2 = 1;
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.e.b(v0_7);
                        }
                    }
                }
            }
        }
        return d4.a.a(0);
    }
}
