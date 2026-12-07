package com.yunke.rpa.business.newinteraction.producer.old;
final class OldAIInteractionProducer$optimizeForTTS$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$optimizeForTTS$1 INSTANCE;

    static OldAIInteractionProducer$optimizeForTTS$1()
    {
        com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$optimizeForTTS$1.INSTANCE = new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$optimizeForTTS$1();
        return;
    }

    public OldAIInteractionProducer$optimizeForTTS$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(kotlin.text.j p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "matchResult");
        String v2_7 = p3.getValue();
        String v0_6 = v2_7.hashCode();
        if (v0_6 == 1567) {
            if (v2_7.equals("10")) {
                return "十";
            }
        } else {
            if (v0_6 == 48625) {
                if (v2_7.equals("100")) {
                    return "一百";
                }
            } else {
                if (v0_6 == 1507423) {
                    if (v2_7.equals("1000")) {
                        return "一千";
                    }
                } else {
                    switch (v0_6) {
                        case 48:
                            if (v2_7.equals("0")) {
                                return "零";
                            }
                        case 49:
                            if (v2_7.equals("1")) {
                                return "一";
                            }
                        case 50:
                            if (v2_7.equals("2")) {
                                return "二";
                            }
                        case 51:
                            if (v2_7.equals("3")) {
                                return "三";
                            }
                        case 52:
                            if (v2_7.equals("4")) {
                                return "四";
                            }
                        case 53:
                            if (v2_7.equals("5")) {
                                return "五";
                            }
                        case 54:
                            if (v2_7.equals("6")) {
                                return "六";
                            }
                        case 55:
                            if (v2_7.equals("7")) {
                                return "七";
                            }
                        case 56:
                            if (v2_7.equals("8")) {
                                return "八";
                            }
                        case 57:
                            if (v2_7.equals("9")) {
                                return "九";
                            }
                        default:
                    }
                }
            }
        }
        return p3.getValue();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.text.j) p1));
    }
}
