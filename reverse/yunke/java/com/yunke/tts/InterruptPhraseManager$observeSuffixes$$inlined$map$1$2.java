package com.yunke.tts;
public final class InterruptPhraseManager$observeSuffixes$$inlined$map$1$2 implements kotlinx.coroutines.flow.d {
    final synthetic kotlinx.coroutines.flow.d $this_unsafeFlow;

    public InterruptPhraseManager$observeSuffixes$$inlined$map$1$2(kotlinx.coroutines.flow.d p1)
    {
        this.$this_unsafeFlow = p1;
        return;
    }

    public final Object emit(Object p6, kotlin.coroutines.c p7)
    {
        com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1 v0_2;
        if (!(p7 instanceof com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1(this, p7);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1) p7);
            Object v1_2 = ((com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$observeSuffixes$$inlined$map$1$2$1) p7).label = (v1_2 - -2147483648);
            }
        }
        java.util.ArrayList v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.InterruptPhraseManager$PhraseItem v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            Object v5_1 = this.$this_unsafeFlow;
            java.util.ArrayList v7_3 = new java.util.ArrayList(kotlin.collections.p.t(((java.util.List) p6), 10));
            String v6_2 = ((java.util.List) p6).iterator();
            while (v6_2.hasNext()) {
                v7_3.add(com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion.fromEntity(((com.yunke.tts.db.table.TTSPhraseEntity) v6_2.next())));
            }
            v0_2.label = 1;
            if (v5_1.emit(v7_3, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                Object v5_3 = new IllegalStateException;
                v5_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_3;
            } else {
                kotlin.e.b(v7_1);
            }
        }
        return kotlin.l.a;
    }
}
