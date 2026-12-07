package com.yunke.helper.assistreply.timeline;
public final class SuggestionTimeline {
    private static final com.yunke.helper.assistreply.timeline.SuggestionTimeline$a c = None;
    public static final int d = 0;
    public static final int e = 500;
    private final kotlinx.coroutines.flow.MutableStateFlow a;
    private final kotlinx.coroutines.flow.StateFlow b;

    static SuggestionTimeline()
    {
        com.yunke.helper.assistreply.timeline.SuggestionTimeline.c = new com.yunke.helper.assistreply.timeline.SuggestionTimeline$a(0);
        com.yunke.helper.assistreply.timeline.SuggestionTimeline.d = 8;
        return;
    }

    public SuggestionTimeline()
    {
        kotlinx.coroutines.flow.StateFlow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(kotlin.collections.CollectionsKt.emptyList());
        this.a = v0_1;
        this.b = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        return;
    }

    private final void i(String p5, kotlin.jvm.functions.Function1 p6)
    {
        java.util.List v0_3 = ((java.util.List) this.a.getValue());
        Object v1_1 = v0_3.iterator();
        int v2 = 0;
        while (v1_1.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v1_1.next()).t(), p5)) {
                v2++;
            }
            if (v2 >= 0) {
                kotlinx.coroutines.flow.MutableStateFlow v5_1 = this.a;
                java.util.List v0_2 = kotlin.collections.CollectionsKt.toMutableList(v0_3);
                v0_2.set(v2, p6.invoke(v0_2.get(v2)));
                v5_1.setValue(v0_2);
                return;
            } else {
                return;
            }
        }
        v2 = -1;
    }

    public final void a(String p22, String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "text");
        java.util.List v3_0 = ((java.util.List) this.a.getValue());
        String v4_0 = v3_0.iterator();
        int v5 = 0;
        while (v4_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v4_0.next()).t(), p22)) {
                v5++;
            }
            if (v5 >= 0) {
                kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.a;
                java.util.List v3_2 = kotlin.collections.CollectionsKt.toMutableList(v3_0);
                com.yunke.helper.assistreply.timeline.Suggestion v6_6 = ((com.yunke.helper.assistreply.timeline.Suggestion) v3_2.get(v5));
                String v4_2 = v6_6.p();
                int v7_1 = new StringBuilder();
                v7_1.append(v4_2);
                v7_1.append(p23);
                v3_2.set(v5, com.yunke.helper.assistreply.timeline.Suggestion.m(v6_6, 0, 0, 0, 0, 0, 0, 0, v7_1.toString(), 0, 0, 0, 1919, 0));
                v1_1.setValue(v3_2);
            }
            return;
        }
        v5 = -1;
    }

    public final void b(com.yunke.helper.assistreply.timeline.Suggestion p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "suggestion");
        this.a.setValue(kotlin.collections.CollectionsKt.takeLast(kotlin.collections.CollectionsKt.plus(((java.util.Collection) this.a.getValue()), p2), 500));
        return;
    }

    public final void c()
    {
        this.a.setValue(kotlin.collections.CollectionsKt.emptyList());
        return;
    }

    public final void d(String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "requestId");
        java.util.List v2_4 = ((java.util.List) this.a.getValue());
        com.yunke.helper.assistreply.timeline.Suggestion v3_2 = v2_4.iterator();
        int v4 = 0;
        while (v3_2.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_2.next()).t(), p21)) {
                v4++;
            }
            if (v4 >= 0) {
                kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.a;
                java.util.List v2_1 = kotlin.collections.CollectionsKt.toMutableList(v2_4);
                v2_1.set(v4, com.yunke.helper.assistreply.timeline.Suggestion.m(((com.yunke.helper.assistreply.timeline.Suggestion) v2_1.get(v4)), 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.assistreply.timeline.SuggestionStatus.d, 0, 1535, 0));
                v1_1.setValue(v2_1);
            }
            return;
        }
        v4 = -1;
    }

    public final void e(String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "requestId");
        java.util.List v2_4 = ((java.util.List) this.a.getValue());
        com.yunke.helper.assistreply.timeline.Suggestion v3_2 = v2_4.iterator();
        int v4 = 0;
        while (v3_2.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_2.next()).t(), p21)) {
                v4++;
            }
            if (v4 >= 0) {
                kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.a;
                java.util.List v2_1 = kotlin.collections.CollectionsKt.toMutableList(v2_4);
                v2_1.set(v4, com.yunke.helper.assistreply.timeline.Suggestion.m(((com.yunke.helper.assistreply.timeline.Suggestion) v2_1.get(v4)), 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, 1535, 0));
                v1_1.setValue(v2_1);
            }
            return;
        }
        v4 = -1;
    }

    public final kotlinx.coroutines.flow.StateFlow f()
    {
        return this.b;
    }

    public final void g(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "requestId");
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.a;
        java.util.Iterator v1_1 = ((Iterable) v0_1.getValue());
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            Object v3_1 = v1_2.next();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_1).t(), p6)) {
                v2_1.add(v3_1);
            }
        }
        v0_1.setValue(v2_1);
        return;
    }

    public final void h(String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "requestId");
        java.util.List v2_4 = ((java.util.List) this.a.getValue());
        com.yunke.helper.assistreply.timeline.Suggestion v3_2 = v2_4.iterator();
        int v4 = 0;
        while (v3_2.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_2.next()).t(), p21)) {
                v4++;
            }
            if (v4 >= 0) {
                kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.a;
                java.util.List v2_1 = kotlin.collections.CollectionsKt.toMutableList(v2_4);
                v2_1.set(v4, com.yunke.helper.assistreply.timeline.Suggestion.m(((com.yunke.helper.assistreply.timeline.Suggestion) v2_1.get(v4)), 0, 0, 0, 0, 0, 0, 0, "", System.currentTimeMillis(), com.yunke.helper.assistreply.timeline.SuggestionStatus.b, 0, 1151, 0));
                v1_1.setValue(v2_1);
            }
            return;
        }
        v4 = -1;
    }

    public final void j(String p19, java.util.List p20, boolean p21, boolean p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "messages");
        java.util.List v2_0 = ((java.util.List) this.a.getValue());
        com.yunke.helper.assistreply.timeline.Suggestion v3_0 = v2_0.iterator();
        int v4_0 = 0;
        while (v3_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_0.next()).t(), p19)) {
                v4_0++;
            }
            int v1_1 = v4_0;
            if (v1_1 >= 0) {
                com.yunke.helper.assistreply.timeline.Suggestion v3_1 = this.a;
                java.util.List v2_2 = kotlin.collections.CollectionsKt.toMutableList(v2_0);
                kotlinx.coroutines.flow.MutableStateFlow v0_1 = v3_1;
                v2_2.set(v1_1, com.yunke.helper.assistreply.timeline.Suggestion.m(((com.yunke.helper.assistreply.timeline.Suggestion) v2_2.get(v1_1)), 0, 0, 0, 0, p20, p21, p22, 0, 0, 0, 0, 1935, 0));
                v0_1.setValue(v2_2);
            }
            return;
        }
        v4_0 = -1;
    }

    public final void k(String p20, java.util.List p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "rows");
        java.util.List v2_0 = ((java.util.List) this.a.getValue());
        com.yunke.helper.assistreply.timeline.Suggestion v3_0 = v2_0.iterator();
        int v4_0 = 0;
        while (v3_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v3_0.next()).t(), p20)) {
                v4_0++;
            }
            int v1_1 = v4_0;
            if (v1_1 >= 0) {
                com.yunke.helper.assistreply.timeline.Suggestion v3_1 = this.a;
                java.util.List v2_2 = kotlin.collections.CollectionsKt.toMutableList(v2_0);
                kotlinx.coroutines.flow.MutableStateFlow v0_1 = v3_1;
                v2_2.set(v1_1, com.yunke.helper.assistreply.timeline.Suggestion.m(((com.yunke.helper.assistreply.timeline.Suggestion) v2_2.get(v1_1)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p21, 1023, 0));
                v0_1.setValue(v2_2);
            }
            return;
        }
        v4_0 = -1;
    }
}
