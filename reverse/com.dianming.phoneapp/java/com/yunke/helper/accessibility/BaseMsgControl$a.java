package com.yunke.helper.accessibility;
final class BaseMsgControl$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final synthetic com.yunke.helper.accessibility.BaseMsgControl g;

    BaseMsgControl$a(com.yunke.helper.accessibility.BaseMsgControl p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.accessibility.BaseMsgControl$a(this.g, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.accessibility.BaseMsgControl$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p21)
    {
        String v2_4;
        StringBuilder v8_2;
        com.yunke.util.LogUtils v10_0;
        java.util.ArrayList v7_0;
        kotlin.Unit v0_0;
        String v2_5;
        String v9_1;
        com.yunke.helper.accessibility.BaseMsgControl v5_4;
        com.yunke.helper.accessibility.BaseMsgControl v5_0;
        kotlin.Unit v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_17 = this.f;
        try {
            if (v2_17 == null) {
                kotlin.ResultKt.throwOnFailure(p21);
                v2_5 = com.yunke.login.l0.C().userId;
                if (v2_5 == null) {
                    v2_5 = "";
                }
                if (v2_5.length() != 0) {
                    if (this.g.m()) {
                        java.util.ArrayList v7_6 = this.g.l();
                        if ((v7_6 == null) || (this.g.j())) {
                            String v9_4 = this.g.k();
                            com.yunke.util.LogUtils v10_14 = new StringBuilder();
                            v10_14.append(v9_4);
                            v10_14.append("-------- 命中聊天页，开始采集消息--isGroup=");
                            v10_14.append(v7_6);
                            com.yunke.util.LogUtils.a.c(v10_14.toString());
                            StringBuilder v8_9 = this.g;
                            this.a = v2_5;
                            this.f = 1;
                            v5_4 = v8_9.f(v7_6, this);
                            if (v5_4 != v0_1) {
                                com.yunke.helper.accessibility.BaseMsgControl v5_6 = ((java.util.List) v5_4);
                                if (v5_6 != null) {
                                    if (!v5_6.isEmpty()) {
                                        java.util.ArrayList v7_10 = com.yunke.repository.db.AppDB.Companion.get(this.g.g()).getMsgKeywordDao();
                                        StringBuilder v8_1 = new java.util.ArrayList();
                                        v5_0 = v5_6.iterator();
                                        v8_2 = v7_10;
                                        v7_0 = v8_1;
                                        v9_1 = v2_5;
                                        do {
                                            com.yunke.util.LogUtils v10_7 = 0;
                                            if (!v5_0.hasNext()) {
                                                if (!v7_0.isEmpty()) {
                                                    com.yunke.helper.accessibility.BaseMsgControl$a$b v4_1 = this.g.k();
                                                    com.yunke.helper.accessibility.BaseMsgControl v5_2 = com.blankj.utilcode.util.k0.v(v7_0);
                                                    StringBuilder v8_5 = new StringBuilder();
                                                    v8_5.append(v4_1);
                                                    v8_5.append("-------- 命中关键词的消息--");
                                                    v8_5.append(v5_2);
                                                    com.yunke.util.LogUtils.a.c(v8_5.toString());
                                                    String v2_9 = kotlinx.coroutines.Dispatchers.getMain();
                                                    com.yunke.helper.accessibility.BaseMsgControl$a$b v4_5 = new com.yunke.helper.accessibility.BaseMsgControl$a$b(this.g, v7_0, 0);
                                                    this.a = 0;
                                                    this.b = 0;
                                                    this.c = 0;
                                                    this.d = 0;
                                                    this.e = 0;
                                                    this.f = 3;
                                                    if (kotlinx.coroutines.BuildersKt.withContext(v2_9, v4_5, this) == v0_1) {
                                                        return v0_1;
                                                    }
                                                }
                                            } else {
                                                v2_4 = ((com.yunke.repository.db.table.MsgKeywordModel) v5_0.next());
                                            }
                                        } while((!com.yunke.helper.accessibility.BaseMsgControl.e(this.g, v2_4)) || (v8_2.queryCombinationMsg(v2_4.getCombinationMsg(), this.g.getPackageName()) != null));
                                    } else {
                                    }
                                }
                                v0_0 = kotlin.Unit.INSTANCE;
                                com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
                                return v0_0;
                            } else {
                                return v0_1;
                            }
                        } else {
                            String v2_19 = this.g.k();
                            StringBuilder v3_2 = new StringBuilder();
                            v3_2.append(v2_19);
                            v3_2.append("-------- 当前平台不支持群聊场景，跳过--isGroup=");
                            v3_2.append(v7_6);
                            com.yunke.util.LogUtils.a.c(v3_2.toString());
                            v0_0 = kotlin.Unit.INSTANCE;
                            com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
                            return v0_0;
                        }
                    } else {
                        v0_0 = kotlin.Unit.INSTANCE;
                        com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
                        return v0_0;
                    }
                } else {
                    v0_0 = kotlin.Unit.INSTANCE;
                    com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
                    return v0_0;
                }
            } else {
                if (v2_17 == 1) {
                    v2_5 = ((String) this.a);
                    kotlin.ResultKt.throwOnFailure(p21);
                    v5_4 = p21;
                } else {
                    if (v2_17 == 2) {
                        v2_4 = ((com.yunke.repository.db.table.MsgKeywordModel) this.e);
                        v5_0 = ((java.util.Iterator) this.d);
                        v7_0 = ((java.util.List) this.c);
                        v8_2 = ((com.yunke.repository.db.dao.MsgKeywordDao) this.b);
                        v9_1 = ((String) this.a);
                        kotlin.ResultKt.throwOnFailure(p21);
                        v10_0 = p21;
                        String v11_1 = ((java.util.List) v10_0);
                        if (v11_1 == null) {
                        } else {
                            if (!v11_1.isEmpty()) {
                                v2_4.setScriptLibraryId(kotlin.collections.CollectionsKt.joinToString$default(v11_1, ",", 0, 0, 0, 0, com.yunke.helper.accessibility.BaseMsgControl$a$a.a, 30, 0));
                                com.yunke.util.LogUtils v10_4 = new java.util.ArrayList();
                                String v11_2 = v11_1.iterator();
                                while (v11_2.hasNext()) {
                                    StringBuilder v12_5 = ((com.yunke.repository.entity.ScriptLibraryResult) v11_2.next()).getKeys();
                                    if (v12_5 == null) {
                                        v12_5 = kotlin.collections.CollectionsKt.emptyList();
                                    }
                                    kotlin.collections.CollectionsKt.addAll(v10_4, v12_5);
                                }
                                com.yunke.util.LogUtils v10_6 = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.toSet(v10_4), ",", 0, 0, 0, 0, 0, 62, 0);
                                if (v10_6.length() == 0) {
                                    v10_6 = v2_4.getMessage();
                                }
                                v2_4.setKeyword(v10_6);
                                v7_0.add(v2_4);
                            } else {
                            }
                        }
                    } else {
                        if (v2_17 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p21);
                        }
                    }
                }
            }
        } catch (kotlin.Unit v0_4) {
            com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
            throw v0_4;
        } catch (kotlin.Unit v0_9) {
            StringBuilder v3_4 = this.g.k();
            kotlin.Unit v0_10 = v0_9.getMessage();
            com.yunke.helper.accessibility.BaseMsgControl$a$b v4_8 = new StringBuilder();
            v4_8.append(v3_4);
            v4_8.append("-------- collectMessages 异常--");
            v4_8.append(v0_10);
            com.yunke.util.LogUtils.a.c(v4_8.toString());
            v0_0 = kotlin.Unit.INSTANCE;
            com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
            return v0_0;
        }
        com.yunke.helper.accessibility.BaseMsgControl.c(this.g).set(0);
        return kotlin.Unit.INSTANCE;
    }
}
