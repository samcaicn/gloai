package com.yunke.helper.assistreply.aggregate;
public final class MessageAggregator {
    public static final int g = 8;
    private final kotlinx.coroutines.CoroutineScope a;
    private final kotlin.jvm.functions.Function1 b;
    private final java.util.LinkedHashMap c;
    private long d;
    private long e;
    private kotlinx.coroutines.Job f;

    static MessageAggregator()
    {
        return;
    }

    public MessageAggregator(kotlinx.coroutines.CoroutineScope p2, kotlin.jvm.functions.Function1 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onTrigger");
        this.a = p2;
        this.b = p3;
        this.c = new java.util.LinkedHashMap();
        return;
    }

    public static final synthetic void a(com.yunke.helper.assistreply.aggregate.MessageAggregator p0, com.yunke.helper.assistreply.aggregate.TriggerSource p1, boolean p2)
    {
        p0.e(p1, p2);
        return;
    }

    public static final synthetic long b(com.yunke.helper.assistreply.aggregate.MessageAggregator p2)
    {
        return p2.e;
    }

    public static final synthetic long c(com.yunke.helper.assistreply.aggregate.MessageAggregator p2)
    {
        return p2.d;
    }

    private final void e(com.yunke.helper.assistreply.aggregate.TriggerSource p4, boolean p5)
    {
        java.util.ArrayList v0_0 = this.f;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.f = 0;
        this.h(p4, new java.util.ArrayList(this.c.values()), p5);
        this.c.clear();
        this.d = 0;
        this.e = 0;
        return;
    }

    private final void h(com.yunke.helper.assistreply.aggregate.TriggerSource p6, java.util.List p7, boolean p8)
    {
        if (!p7.isEmpty()) {
            boolean v2_1 = 1;
            if (p7.size() <= 1) {
                v2_1 = 0;
            }
            String v7_1;
            com.yunke.helper.assistreply.aggregate.GenerationTrigger v0_2 = new com.yunke.helper.assistreply.aggregate.GenerationTrigger(p6, p7, v2_1, p8);
            int v1_0 = p7.size();
            boolean v2_0 = v0_2.j();
            if (!p8) {
                v7_1 = "";
            } else {
                String v7_2 = p7.size();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("（基于连续 ");
                v3_1.append(v7_2);
                v3_1.append(" 条消息）");
                v7_1 = v3_1.toString();
            }
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("AssistReply [AGG] ===== TRIGGER ===== source=");
            v3_3.append(p6);
            v3_3.append(" 条数=");
            v3_3.append(v1_0);
            v3_3.append(" multi=");
            v3_3.append(v2_0);
            v3_3.append(" forced=");
            v3_3.append(p8);
            v3_3.append(v7_1);
            com.yunke.util.j.d(v3_3.toString());
            this.b.invoke(v0_2);
            return;
        } else {
            com.yunke.util.j.d("AssistReply [AGG] 窗口为空，跳过触发");
            return;
        }
    }

    private final void l(com.yunke.helper.assistreply.aggregate.TriggerSource p10)
    {
        kotlinx.coroutines.Job v0 = this.f;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.f = kotlinx.coroutines.BuildersKt.launch$default(this.a, 0, 0, new com.yunke.helper.assistreply.aggregate.MessageAggregator$a(this, p10, 0), 3, 0);
        return;
    }

    public final void d()
    {
        long v0_0 = this.f;
        if (v0_0 != 0) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.f = 0;
        this.c.clear();
        this.d = 0;
        this.e = 0;
        return;
    }

    public final void f(com.yunke.helper.assistreply.aggregate.TriggerSource p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "messages");
        String v0_5 = p6.iterator();
        while (v0_5.hasNext()) {
            int v1_4 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_5.next());
            this.c.put(v1_4.k(), v1_4);
        }
        String v0_1 = p6.size();
        int v1_2 = (this.c.size() - p6.size());
        int v6_3 = new StringBuilder();
        v6_3.append("AssistReply [AGG] backlog 回放批跳过静默立即触发（本批=");
        v6_3.append(v0_1);
        v6_3.append(" 合并冻结=");
        v6_3.append(v1_2);
        v6_3.append("）");
        com.yunke.util.j.d(v6_3.toString());
        this.e(p5, 0);
        return;
    }

    public final void g(com.yunke.helper.assistreply.aggregate.TriggerSource p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.d();
        this.h(p2, p3, 0);
        return;
    }

    public final void i(com.yunke.helper.assistreply.aggregate.TriggerSource p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "messages");
        if ((!p8.isEmpty()) || (!this.c.isEmpty())) {
            int v0_1 = System.currentTimeMillis();
            if (this.c.isEmpty()) {
                this.d = v0_1;
            }
            String v2_2 = p8.iterator();
            while (v2_2.hasNext()) {
                com.yunke.helper.accessibility.chatdetect.VisibleMessage v3_2 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v2_2.next());
                this.c.put(v3_2.k(), v3_2);
            }
            this.e = v0_1;
            int v8_1 = p8.size();
            int v0_4 = this.c.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("AssistReply [AGG] offer ");
            v1_1.append(v8_1);
            v1_1.append("条(source=");
            v1_1.append(p7);
            v1_1.append(") 窗口累计=");
            v1_1.append(v0_4);
            v1_1.append(" 静默=2000ms");
            com.yunke.util.j.d(v1_1.toString());
            if (this.c.size() < 20) {
                this.l(p7);
                return;
            } else {
                com.yunke.util.j.d("AssistReply [AGG] 达条数上限 20 条，强制触发");
                this.e(p7, 1);
                return;
            }
        } else {
            return;
        }
    }

    public final void j()
    {
        kotlinx.coroutines.Job v0 = this.f;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.f = 0;
        return;
    }

    public final void k(com.yunke.helper.assistreply.aggregate.TriggerSource p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "source");
        if ((!this.c.isEmpty()) && (this.f == null)) {
            String v0_1 = this.c.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("AssistReply [AGG] 恢复冻结窗口（累计=");
            v1_1.append(v0_1);
            v1_1.append("条）");
            com.yunke.util.j.d(v1_1.toString());
            this.l(p4);
        }
        return;
    }
}
