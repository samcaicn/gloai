package com.yunke.tts;
public final class InterruptPhraseManager$PhraseItem$Companion {

    private InterruptPhraseManager$PhraseItem$Companion()
    {
        return;
    }

    public synthetic InterruptPhraseManager$PhraseItem$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.tts.InterruptPhraseManager$PhraseItem fromEntity(com.yunke.tts.db.table.TTSPhraseEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "entity");
        return new com.yunke.tts.InterruptPhraseManager$PhraseItem(p12.f(), p12.j(), p12.e(), p12.n(), p12.m(), p12.i(), p12.l(), p12.g());
    }
}
