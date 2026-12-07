package com.yunke.tts;
public final class ITTSClient$TTSConfig {
    private final boolean disableMarkdownFilter;
    private final String emotion;
    private final Integer emotionScale;
    private final boolean enableTimestamp;
    private final String explicitLanguage;
    private final String format;
    private final int loudnessRate;
    private final int sampleRate;
    private final int silenceDuration;
    private final String speakerId;
    private final int speechRate;

    public ITTSClient$TTSConfig(String p2, int p3, String p4, int p5, int p6, boolean p7, String p8, Integer p9, String p10, boolean p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "format");
        this.speakerId = p2;
        this.sampleRate = p3;
        this.format = p4;
        this.speechRate = p5;
        this.loudnessRate = p6;
        this.enableTimestamp = p7;
        this.emotion = p8;
        this.emotionScale = p9;
        this.explicitLanguage = p10;
        this.disableMarkdownFilter = p11;
        this.silenceDuration = p12;
        return;
    }

    public synthetic ITTSClient$TTSConfig(String p12, int p13, String p14, int p15, int p16, boolean p17, String p18, Integer p19, String p20, boolean p21, int p22, int p23, kotlin.jvm.internal.DefaultConstructorMarker p24)
    {
        int v1_1;
        if ((p23 & 2) == 0) {
            v1_1 = p13;
        } else {
            v1_1 = 48000;
        }
        String v2_1;
        if ((p23 & 4) == 0) {
            v2_1 = p14;
        } else {
            v2_1 = "mp3";
        }
        int v3_0;
        if ((p23 & 8) == 0) {
            v3_0 = p15;
        } else {
            v3_0 = 0;
        }
        int v5_1;
        if ((p23 & 16) == 0) {
            v5_1 = p16;
        } else {
            v5_1 = 0;
        }
        boolean v6_1;
        if ((p23 & 32) == 0) {
            v6_1 = p17;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        String v8 = 0;
        if ((p23 & 64) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = 0;
        }
        Integer v9_1;
        if ((p23 & 128) == 0) {
            v9_1 = p19;
        } else {
            v9_1 = 0;
        }
        if ((p23 & 256) == 0) {
            v8 = p20;
        }
        boolean v10_2;
        if ((p23 & 512) == 0) {
            v10_2 = p21;
        } else {
            v10_2 = 1;
        }
        if ((p23 & 1024) == 0) {
            p24 = p22;
        } else {
            p24 = 0;
        }
        this(p12, v1_1, v2_1, v3_0, v5_1, v6_1, v7_1, v9_1, v8, v10_2, p24);
        return;
    }

    public static synthetic com.yunke.tts.ITTSClient$TTSConfig copy$default(com.yunke.tts.ITTSClient$TTSConfig p0, String p1, int p2, String p3, int p4, int p5, boolean p6, String p7, Integer p8, String p9, boolean p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.speakerId;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.sampleRate;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.format;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.speechRate;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.loudnessRate;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.enableTimestamp;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.emotion;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.emotionScale;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.explicitLanguage;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.disableMarkdownFilter;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.silenceDuration;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.speakerId;
    }

    public final boolean component10()
    {
        return this.disableMarkdownFilter;
    }

    public final int component11()
    {
        return this.silenceDuration;
    }

    public final int component2()
    {
        return this.sampleRate;
    }

    public final String component3()
    {
        return this.format;
    }

    public final int component4()
    {
        return this.speechRate;
    }

    public final int component5()
    {
        return this.loudnessRate;
    }

    public final boolean component6()
    {
        return this.enableTimestamp;
    }

    public final String component7()
    {
        return this.emotion;
    }

    public final Integer component8()
    {
        return this.emotionScale;
    }

    public final String component9()
    {
        return this.explicitLanguage;
    }

    public final com.yunke.tts.ITTSClient$TTSConfig copy(String p13, int p14, String p15, int p16, int p17, boolean p18, String p19, Integer p20, String p21, boolean p22, int p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "format");
        return new com.yunke.tts.ITTSClient$TTSConfig(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.ITTSClient$TTSConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.tts.ITTSClient$TTSConfig) p5).speakerId)) {
                    if (this.sampleRate == ((com.yunke.tts.ITTSClient$TTSConfig) p5).sampleRate) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.format, ((com.yunke.tts.ITTSClient$TTSConfig) p5).format)) {
                            if (this.speechRate == ((com.yunke.tts.ITTSClient$TTSConfig) p5).speechRate) {
                                if (this.loudnessRate == ((com.yunke.tts.ITTSClient$TTSConfig) p5).loudnessRate) {
                                    if (this.enableTimestamp == ((com.yunke.tts.ITTSClient$TTSConfig) p5).enableTimestamp) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.emotion, ((com.yunke.tts.ITTSClient$TTSConfig) p5).emotion)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.emotionScale, ((com.yunke.tts.ITTSClient$TTSConfig) p5).emotionScale)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.explicitLanguage, ((com.yunke.tts.ITTSClient$TTSConfig) p5).explicitLanguage)) {
                                                    if (this.disableMarkdownFilter == ((com.yunke.tts.ITTSClient$TTSConfig) p5).disableMarkdownFilter) {
                                                        if (this.silenceDuration == ((com.yunke.tts.ITTSClient$TTSConfig) p5).silenceDuration) {
                                                            return 1;
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean getDisableMarkdownFilter()
    {
        return this.disableMarkdownFilter;
    }

    public final String getEmotion()
    {
        return this.emotion;
    }

    public final Integer getEmotionScale()
    {
        return this.emotionScale;
    }

    public final boolean getEnableTimestamp()
    {
        return this.enableTimestamp;
    }

    public final String getExplicitLanguage()
    {
        return this.explicitLanguage;
    }

    public final String getFormat()
    {
        return this.format;
    }

    public final int getLoudnessRate()
    {
        return this.loudnessRate;
    }

    public final int getSampleRate()
    {
        return this.sampleRate;
    }

    public final int getSilenceDuration()
    {
        return this.silenceDuration;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public final int getSpeechRate()
    {
        return this.speechRate;
    }

    public int hashCode()
    {
        int v1_8;
        int v0_9 = (((((((((((this.speakerId.hashCode() * 31) + Integer.hashCode(this.sampleRate)) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.speechRate)) * 31) + Integer.hashCode(this.loudnessRate)) * 31) + Boolean.hashCode(this.enableTimestamp)) * 31);
        int v1_7 = this.emotion;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_9 + v1_8) * 31);
        int v1_9 = this.emotionScale;
        if (v1_9 != 0) {
            v1_11 = v1_9.hashCode();
        } else {
            v1_11 = 0;
        }
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.explicitLanguage;
        if (v1_12 != 0) {
            v2 = v1_12.hashCode();
        }
        return (((((v0_14 + v2) * 31) + Boolean.hashCode(this.disableMarkdownFilter)) * 31) + Integer.hashCode(this.silenceDuration));
    }

    public String toString()
    {
        String v0_0 = this.speakerId;
        int v1 = this.sampleRate;
        String v2 = this.format;
        int v3 = this.speechRate;
        int v4 = this.loudnessRate;
        boolean v5 = this.enableTimestamp;
        String v6 = this.emotion;
        Integer v7 = this.emotionScale;
        String v8 = this.explicitLanguage;
        boolean v9 = this.disableMarkdownFilter;
        String v12_1 = this.silenceDuration;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("TTSConfig(speakerId=");
        v10_1.append(v0_0);
        v10_1.append(", sampleRate=");
        v10_1.append(v1);
        v10_1.append(", format=");
        v10_1.append(v2);
        v10_1.append(", speechRate=");
        v10_1.append(v3);
        v10_1.append(", loudnessRate=");
        v10_1.append(v4);
        v10_1.append(", enableTimestamp=");
        v10_1.append(v5);
        v10_1.append(", emotion=");
        v10_1.append(v6);
        v10_1.append(", emotionScale=");
        v10_1.append(v7);
        v10_1.append(", explicitLanguage=");
        v10_1.append(v8);
        v10_1.append(", disableMarkdownFilter=");
        v10_1.append(v9);
        v10_1.append(", silenceDuration=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }
}
