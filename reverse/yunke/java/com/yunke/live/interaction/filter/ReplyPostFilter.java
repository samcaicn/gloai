package com.yunke.live.interaction.filter;
public final class ReplyPostFilter {
    public static final com.yunke.live.interaction.filter.ReplyPostFilter$Companion Companion;
    public final java.util.Set a;
    public final java.util.Set b;

    static ReplyPostFilter()
    {
        com.yunke.live.interaction.filter.ReplyPostFilter.Companion = new com.yunke.live.interaction.filter.ReplyPostFilter$Companion(0);
        return;
    }

    public ReplyPostFilter()
    {
        java.util.Set v0_0 = com.yunke.live.interaction.filter.BarrageFilterWords.a;
        this.a = v0_0.b();
        this.b = v0_0.a();
        return;
    }

    public final boolean a(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "reply");
        String v6_3 = kotlin.text.StringsKt__StringsKt.T0(p6).toString();
        if (v6_3.length() != 0) {
            Object[] v0_1 = this.a;
            if ((v0_1 == null) || (!v0_1.isEmpty())) {
                Object[] v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    if (kotlin.text.StringsKt__StringsKt.I(v6_3, ((String) v0_2.next()), 1)) {
                        timber.log.Timber$b v5_2 = timber.log.Timber.a.v("ReplyPostFilter");
                        Object[] v0_4 = new StringBuilder();
                        v0_4.append("后置拦截(违禁词): ");
                        v0_4.append(v6_3);
                        Object[] v0_5 = new Object[0];
                        v5_2.a(v0_4.toString(), v0_5);
                        return 0;
                    }
                }
            }
            timber.log.Timber$b v5_3 = this.b;
            if ((v5_3 == null) || (!v5_3.isEmpty())) {
                timber.log.Timber$b v5_4 = v5_3.iterator();
                while (v5_4.hasNext()) {
                    if (kotlin.text.StringsKt__StringsKt.I(v6_3, ((String) v5_4.next()), 1)) {
                        timber.log.Timber$b v5_6 = timber.log.Timber.a.v("ReplyPostFilter");
                        Object[] v0_12 = new StringBuilder();
                        v0_12.append("后置拦截(广告): ");
                        v0_12.append(v6_3);
                        Object[] v0_13 = new Object[0];
                        v5_6.a(v0_12.toString(), v0_13);
                        return 0;
                    }
                }
            }
            if (!com.yunke.live.interaction.filter.BarrageFilterWords.a.c().containsMatchIn(v6_3)) {
                return 1;
            } else {
                timber.log.Timber$b v5_11 = timber.log.Timber.a.v("ReplyPostFilter");
                Object[] v0_16 = new StringBuilder();
                v0_16.append("后置拦截(链接): ");
                v0_16.append(v6_3);
                Object[] v0_17 = new Object[0];
                v5_11.a(v0_16.toString(), v0_17);
                return 0;
            }
        } else {
            String v6_6 = new Object[0];
            timber.log.Timber.a.v("ReplyPostFilter").p("后置拦截(空回复)", v6_6);
            return 0;
        }
    }
}
