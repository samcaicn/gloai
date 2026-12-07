package com.yunke.tts;
public final class InterruptRequest$Companion {

    private InterruptRequest$Companion()
    {
        return;
    }

    public synthetic InterruptRequest$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.tts.InterruptRequest afterParagraph$default(com.yunke.tts.InterruptRequest$Companion p1, String p2, String p3, com.yunke.tts.e p4, com.yunke.tts.f p5, Long p6, Long p7, j4.l p8, int p9, Object p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        return p1.afterParagraph(p2, p3, p4, p5, p6, p7, p8);
    }

    public static synthetic com.yunke.tts.InterruptRequest afterSentence$default(com.yunke.tts.InterruptRequest$Companion p1, String p2, String p3, com.yunke.tts.e p4, com.yunke.tts.f p5, Long p6, Long p7, j4.l p8, int p9, Object p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        return p1.afterSentence(p2, p3, p4, p5, p6, p7, p8);
    }

    public static synthetic com.yunke.tts.InterruptRequest immediate$default(com.yunke.tts.InterruptRequest$Companion p1, String p2, String p3, com.yunke.tts.e p4, com.yunke.tts.f p5, Long p6, Long p7, j4.l p8, int p9, Object p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        return p1.immediate(p2, p3, p4, p5, p6, p7, p8);
    }

    public final com.yunke.tts.InterruptRequest afterParagraph(String p14, String p15, com.yunke.tts.e p16, com.yunke.tts.f p17, Long p18, Long p19, j4.l p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "speakerId");
        String v1_1 = System.currentTimeMillis();
        StringBuilder v13_2 = new StringBuilder;
        v13_2();
        v13_2.append("para_");
        v13_2.append(v1_1);
        return new com.yunke.tts.InterruptRequest(v13_2.toString(), p14, com.yunke.tts.InterruptPriority.AFTER_PARAGRAPH, p15, p16, p17, p18, p19, 0, p20, 256, 0);
    }

    public final com.yunke.tts.InterruptRequest afterSentence(String p14, String p15, com.yunke.tts.e p16, com.yunke.tts.f p17, Long p18, Long p19, j4.l p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "speakerId");
        String v1_1 = System.currentTimeMillis();
        StringBuilder v13_2 = new StringBuilder;
        v13_2();
        v13_2.append("sent_");
        v13_2.append(v1_1);
        return new com.yunke.tts.InterruptRequest(v13_2.toString(), p14, com.yunke.tts.InterruptPriority.AFTER_SENTENCE, p15, p16, p17, p18, p19, 0, p20, 256, 0);
    }

    public final com.yunke.tts.InterruptRequest immediate(String p14, String p15, com.yunke.tts.e p16, com.yunke.tts.f p17, Long p18, Long p19, j4.l p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "speakerId");
        String v1_1 = System.currentTimeMillis();
        StringBuilder v13_2 = new StringBuilder;
        v13_2();
        v13_2.append("imm_");
        v13_2.append(v1_1);
        return new com.yunke.tts.InterruptRequest(v13_2.toString(), p14, com.yunke.tts.InterruptPriority.IMMEDIATE, p15, p16, p17, p18, p19, 0, p20, 256, 0);
    }
}
