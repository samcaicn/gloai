package com.yunke.tts;
final class InterruptPhraseManager$initialize$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    Object L$0;
    int label;
    final synthetic com.yunke.tts.InterruptPhraseManager this$0;

    public InterruptPhraseManager$initialize$2(com.yunke.tts.InterruptPhraseManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.InterruptPhraseManager$initialize$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.InterruptPhraseManager$initialize$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p32)
    {
        Object[] v7_5;
        Object v2_12;
        Object v2_10;
        int v8_5;
        int v8_2;
        Object[] v1_0;
        Object v2_20;
        Object[] v1_6 = kotlin.coroutines.intrinsics.a.e();
        Object v2_13 = this.label;
        if (v2_13 == null) {
            kotlin.e.b(p32);
            Object v2_7 = com.yunke.tts.InterruptPhraseManager.a(this.this$0);
            this.label = 1;
            v2_10 = v2_7.getCount("prefix", this);
            if (v2_10 != v1_6) {
                v2_12 = ((Number) v2_10).intValue();
                com.yunke.tts.db.table.TTSPhraseEntity v11_7 = com.yunke.tts.InterruptPhraseManager.a(this.this$0);
                this.I$0 = v2_12;
                this.label = 2;
                v8_5 = v11_7.getCount("suffix", this);
                if (v8_5 != v1_6) {
                    v8_2 = ((Number) v8_5).intValue();
                    if (v2_12 != null) {
                        if (v8_2 == 0) {
                            Object v2_1 = com.yunke.tts.InterruptPhraseManager.c(this.this$0);
                            Object[] v7_4 = new java.util.ArrayList(kotlin.collections.p.t(v2_1, 10));
                            Object v2_2 = v2_1.iterator();
                            int v19_0 = 0;
                            while (v2_2.hasNext()) {
                                com.yunke.tts.InterruptPhraseManager$a v5_2 = v2_2.next();
                                int v8_3 = (v19_0 + 1);
                                if (v19_0 < 0) {
                                    kotlin.collections.o.s();
                                }
                                com.yunke.tts.InterruptPhraseManager$a v5_3 = ((com.yunke.tts.InterruptPhraseManager$a) v5_2);
                                v7_4.add(new com.yunke.tts.db.table.TTSPhraseEntity(0, "suffix", v5_3.c(), v5_3.a(), 1, 1, v19_0, 0, v5_3.b(), 0, 0, 1665, 0));
                                v19_0 = v8_3;
                            }
                            Object v2_4 = com.yunke.tts.InterruptPhraseManager.a(this.this$0);
                            this.L$0 = v7_4;
                            this.label = 4;
                            if (v2_4.insertAll(v7_4, this) != v1_6) {
                                v1_0 = v7_4;
                                Object v2_9 = timber.log.Timber.a.v("InterruptPhraseManager");
                                Object[] v1_3 = v1_0.size();
                                StringBuilder v4_1 = new StringBuilder();
                                v4_1.append("Inserted ");
                                v4_1.append(v1_3);
                                v4_1.append(" preset suffixes");
                                Object[] v3_0 = new Object[0];
                                v2_9.a(v4_1.toString(), v3_0);
                            } else {
                                return v1_6;
                            }
                        }
                    } else {
                        Object v2_15 = com.yunke.tts.InterruptPhraseManager.b(this.this$0);
                        com.yunke.tts.db.table.TTSPhraseEntity v11_9 = new java.util.ArrayList(kotlin.collections.p.t(v2_15, 10));
                        Object v2_16 = v2_15.iterator();
                        int v20_1 = 0;
                        while (v2_16.hasNext()) {
                            long v12_3 = v2_16.next();
                            int v30 = (v20_1 + 1);
                            if (v20_1 < 0) {
                                kotlin.collections.o.s();
                            }
                            long v13_0 = ((com.yunke.tts.InterruptPhraseManager$a) v12_3);
                            v11_9.add(new com.yunke.tts.db.table.TTSPhraseEntity(0, "prefix", v13_0.c(), v13_0.a(), 1, 1, v20_1, 0, v13_0.b(), 0, 0, 1665, 0));
                            v20_1 = v30;
                        }
                        Object v2_18 = com.yunke.tts.InterruptPhraseManager.a(this.this$0);
                        this.L$0 = v11_9;
                        this.I$0 = v8_2;
                        this.label = 3;
                        if (v2_18.insertAll(v11_9, this) != v1_6) {
                            v2_20 = v8_2;
                            v7_5 = v11_9;
                            int v8_1 = timber.log.Timber.a.v("InterruptPhraseManager");
                            Object[] v7_0 = v7_5.size();
                            com.yunke.tts.db.table.TTSPhraseEntity v11_1 = new StringBuilder();
                            v11_1.append("Inserted ");
                            v11_1.append(v7_0);
                            v11_1.append(" preset prefixes");
                            com.yunke.tts.db.table.TTSPhraseEntity v11_2 = new Object[0];
                            v8_1.a(v11_1.toString(), v11_2);
                            v8_2 = v2_20;
                        }
                    }
                }
            }
        } else {
            if (v2_13 == 1) {
                kotlin.e.b(p32);
                v2_10 = p32;
            } else {
                if (v2_13 == 2) {
                    v2_12 = this.I$0;
                    kotlin.e.b(p32);
                    v8_5 = p32;
                } else {
                    if (v2_13 == 3) {
                        v2_20 = this.I$0;
                        v7_5 = ((java.util.List) this.L$0);
                        kotlin.e.b(p32);
                    } else {
                        if (v2_13 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_0 = ((java.util.List) this.L$0);
                            kotlin.e.b(p32);
                        }
                    }
                }
            }
        }
        com.yunke.tts.InterruptPhraseManager.d(this.this$0, 1);
        return kotlin.l.a;
    }
}
