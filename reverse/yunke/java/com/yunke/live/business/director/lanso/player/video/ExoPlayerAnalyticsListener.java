package com.yunke.live.business.director.lanso.player.video;
public final class ExoPlayerAnalyticsListener implements androidx.media3.exoplayer.analytics.AnalyticsListener {
    public final String a;
    public final boolean b;

    public ExoPlayerAnalyticsListener()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ExoPlayerAnalyticsListener(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic ExoPlayerAnalyticsListener(String p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "ExoPlayerAnalytics";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final String a(int p2)
    {
        if (p2 == null) {
            return "不复用";
        } else {
            if (p2 == 2) {
                return "复用(需重配置)";
            } else {
                if (p2 == 3) {
                    return "复用(无重配置)";
                } else {
                    String v1_1 = new StringBuilder;
                    v1_1();
                    v1_1.append("未知(");
                    v1_1.append(p2);
                    v1_1.append(")");
                    return v1_1.toString();
                }
            }
        }
    }

    public final String b(int p2)
    {
        switch (p2) {
            case 1:
                return "媒体数据";
            case 2:
                return "初始化数据";
            case 3:
                return "DRM";
            case 4:
                return "清单文件";
            case 5:
                return "时间同步";
            case 6:
                return "广告";
            case 7:
                return "渐进式直播";
            default:
                String v1_3 = new StringBuilder;
                v1_3();
                v1_3.append("未知(");
                v1_3.append(p2);
                v1_3.append(")");
                return v1_3.toString();
        }
    }

    public final String c(int p2)
    {
        if (p2 == null) {
            return "无效";
        } else {
            if (p2 == 268435456) {
                return "16位大端";
            } else {
                if (p2 == 2) {
                    return "16位";
                } else {
                    if (p2 == 3) {
                        return "8位";
                    } else {
                        if (p2 == 4) {
                            return "浮点";
                        } else {
                            if (p2 == 21) {
                                return "24位";
                            } else {
                                if (p2 == 22) {
                                    return "32位";
                                } else {
                                    String v1_9 = new StringBuilder;
                                    v1_9();
                                    v1_9.append("未知(");
                                    v1_9.append(p2);
                                    v1_9.append(")");
                                    return v1_9.toString();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final String d(int p2)
    {
        if (p2 == -2) {
            return "无";
        } else {
            if (p2 == -1) {
                return "未知";
            } else {
                if (p2 == 1) {
                    return "音频";
                } else {
                    if (p2 == 2) {
                        return "视频";
                    } else {
                        if (p2 == 3) {
                            return "字幕";
                        } else {
                            if (p2 == 5) {
                                return "元数据";
                            } else {
                                if (p2 == 6) {
                                    return "相机运动";
                                } else {
                                    String v1_11 = new StringBuilder;
                                    v1_11();
                                    v1_11.append("其他(");
                                    v1_11.append(p2);
                                    v1_11.append(")");
                                    return v1_11.toString();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(androidx.media3.common.Format p8)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v(this.a);
        String v1_6 = p8.sampleRate;
        int v2 = p8.channelCount;
        int v3_1 = (p8.bitrate / 1000);
        String v4 = p8.codecs;
        String v5 = p8.containerMimeType;
        String v7_1 = this.c(p8.pcmEncoding);
        Object[] v8_3 = new StringBuilder();
        v8_3.append("【音频格式变化】采样率: ");
        v8_3.append(v1_6);
        v8_3.append("Hz, 声道数: ");
        v8_3.append(v2);
        v8_3.append(", 码率: ");
        v8_3.append(v3_1);
        v8_3.append("kbps, 编解码: ");
        v8_3.append(v4);
        v8_3.append(", 容器: ");
        v8_3.append(v5);
        v8_3.append(", PCM编码: ");
        v8_3.append(v7_1);
        Object[] v8_5 = new Object[0];
        v0_1.k(v8_3.toString(), v8_5);
        return;
    }

    public final void f(androidx.media3.common.Format p8)
    {
        timber.log.Timber$b v7_2 = timber.log.Timber.a.v(this.a);
        Object[] v0_8 = p8.width;
        int v1 = p8.height;
        float v2 = p8.frameRate;
        int v3_1 = (p8.bitrate / 1000);
        String v4 = p8.codecs;
        String v8_1 = p8.containerMimeType;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("【视频格式变化】分辨率: ");
        v5_1.append(v0_8);
        v5_1.append("x");
        v5_1.append(v1);
        v5_1.append("@");
        v5_1.append(v2);
        v5_1.append("fps, 码率: ");
        v5_1.append(v3_1);
        v5_1.append("kbps, 编解码: ");
        v5_1.append(v4);
        v5_1.append(", 容器: ");
        v5_1.append(v8_1);
        Object[] v0_7 = new Object[0];
        v7_2.k(v5_1.toString(), v0_7);
        return;
    }

    public void onAudioAttributesChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.common.AudioAttributes p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioAttributes");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_5 = new StringBuilder();
        v2_5.append("onAudioAttributesChanged:");
        v2_5.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.a(v2_5.toString(), v3_2);
        return;
    }

    public void onAudioCodecError(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, Exception p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioCodecError");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).t(p3, "【音频编解码错误】", v2_4);
        return;
    }

    public void onAudioDecoderInitialized(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, String p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderName");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_5 = new StringBuilder();
        v2_5.append("【音频解码器初始化】名称: ");
        v2_5.append(p3);
        v2_5.append(", 耗时: ");
        v2_5.append(p4);
        v2_5.append("ms");
        Object[] v3_4 = new Object[0];
        v1_2.k(v2_5.toString(), v3_4);
        return;
    }

    public void onAudioDecoderReleased(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderName");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_5 = new StringBuilder();
        v2_5.append("【音频解码器释放】名称: ");
        v2_5.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.a(v2_5.toString(), v3_2);
        return;
    }

    public void onAudioDisabled(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p4, androidx.media3.exoplayer.DecoderCounters p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "decoderCounters");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v(this.a);
        String v4_6 = p5.renderedOutputBufferCount;
        int v0_1 = p5.droppedBufferCount;
        Object[] v5_1 = p5.skippedOutputBufferCount;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("【音频解码器禁用】渲染帧数: ");
        v1_1.append(v4_6);
        v1_1.append(", 丢帧数: ");
        v1_1.append(v0_1);
        v1_1.append(", 跳帧数: ");
        v1_1.append(v5_1);
        Object[] v5_3 = new Object[0];
        v3_2.a(v1_1.toString(), v5_3);
        return;
    }

    public void onAudioEnabled(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.DecoderCounters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderCounters");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).a("【音频解码器启用】", v2_4);
        return;
    }

    public void onAudioInputFormatChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p6, androidx.media3.common.Format p7, androidx.media3.exoplayer.DecoderReuseEvaluation p8)
    {
        StringBuilder v8_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "format");
        if (p8 == null) {
            v8_3 = 0;
        } else {
            v8_3 = p8.result;
        }
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v(this.a);
        String v1_0 = p7.sampleRate;
        int v2 = p7.channelCount;
        String v3 = p7.codecs;
        String v7_2 = this.c(p7.pcmEncoding);
        String v5_1 = this.a(v8_3);
        StringBuilder v8_2 = new StringBuilder();
        v8_2.append("【音频输入格式变化】采样率: ");
        v8_2.append(v1_0);
        v8_2.append("Hz, 声道数: ");
        v8_2.append(v2);
        v8_2.append(", 编解码: ");
        v8_2.append(v3);
        v8_2.append(", PCM编码: ");
        v8_2.append(v7_2);
        v8_2.append(", 解码器复用: ");
        v8_2.append(v5_1);
        Object[] v6_2 = new Object[0];
        v0_1.k(v8_2.toString(), v6_2);
        return;
    }

    public void onAudioPositionAdvancing(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        if (this.b) {
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
            String v2_5 = new StringBuilder();
            v2_5.append("【音频位置推进】播放开始系统时间: ");
            v2_5.append(p3);
            v2_5.append("ms");
            Object[] v3_3 = new Object[0];
            v1_2.p(v2_5.toString(), v3_3);
        }
        return;
    }

    public void onAudioSessionIdChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_4 = new StringBuilder();
        v2_4.append("onAudioSessionIdChanged:");
        v2_4.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.r(v2_4.toString(), v3_2);
        return;
    }

    public void onAudioSinkError(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, Exception p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioSinkError");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).t(p3, "【音频输出错误】", v2_4);
        return;
    }

    public void onAudioTrackInitialized(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.audio.AudioSink$AudioTrackConfig p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioTrackConfig");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).a("onAudioTrackInitialized", v2_4);
        return;
    }

    public void onAudioTrackReleased(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.audio.AudioSink$AudioTrackConfig p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioTrackConfig");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).a("onAudioTrackReleased", v2_4);
        return;
    }

    public void onAudioUnderrun(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, int p3, long p4, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_4 = new StringBuilder();
        v2_4.append("【音频缓冲区下溢】缓冲区大小: ");
        v2_4.append(p3);
        v2_4.append("字节 (");
        v2_4.append(p4);
        v2_4.append("ms), 距上次喂数据: ");
        v2_4.append(p6);
        v2_4.append("ms");
        Object[] v3_5 = new Object[0];
        v1_2.r(v2_4.toString(), v3_5);
        return;
    }

    public void onBandwidthEstimate(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p3, int p4, long p5, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "eventTime");
        if ((this.b) && (p4 > null)) {
            timber.log.Timber$b v2_2 = timber.log.Timber.a.v(this.a);
            String v7_1 = (p7 / ((long) 1000));
            String v5_1 = (p5 / ((long) 1024));
            String v3_3 = new StringBuilder();
            v3_3.append("【带宽估算】估算带宽: ");
            v3_3.append(v7_1);
            v3_3.append("kbps, 已加载: ");
            v3_3.append(v5_1);
            v3_3.append("KB, 耗时: ");
            v3_3.append(p4);
            v3_3.append("ms");
            Object[] v4_3 = new Object[0];
            v2_2.p(v3_3.toString(), v4_3);
        }
        return;
    }

    public void onDownstreamFormatChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.source.MediaLoadData p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mediaLoadData");
        androidx.media3.common.Format v2_2 = p3.trackFormat;
        if (v2_2 != null) {
            int v3_1 = p3.trackType;
            if (v3_1 == 1) {
                this.e(v2_2);
                return;
            } else {
                if (v3_1 == 2) {
                    this.f(v2_2);
                    return;
                }
            }
        }
        return;
    }

    public void onDroppedVideoFrames(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, int p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        if (p3 > null) {
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
            String v2_4 = new StringBuilder();
            v2_4.append("【视频丢帧】数量: ");
            v2_4.append(p3);
            v2_4.append(", 时长: ");
            v2_4.append(p4);
            v2_4.append("ms");
            Object[] v3_4 = new Object[0];
            v1_2.r(v2_4.toString(), v3_4);
        }
        return;
    }

    public void onLoadCompleted(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p9, androidx.media3.exoplayer.source.LoadEventInfo p10, androidx.media3.exoplayer.source.MediaLoadData p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "loadEventInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "mediaLoadData");
        long v0_1 = p10.loadDurationMs;
        Object[] v9_6 = p10.bytesLoaded;
        long v2 = 0;
        if (v0_1 > 0) {
            v2 = (v9_6 / v0_1);
        }
        timber.log.Timber$b v4_1 = timber.log.Timber.a.v(this.a);
        String v5_2 = this.b(p11.dataType);
        String v8_1 = this.d(p11.trackType);
        Object[] v9_2 = (v9_6 / ((long) 1024));
        StringBuilder v11_4 = new StringBuilder();
        v11_4.append("【加载完成】类型: ");
        v11_4.append(v5_2);
        v11_4.append(", 轨道类型: ");
        v11_4.append(v8_1);
        v11_4.append(", 耗时: ");
        v11_4.append(v0_1);
        v11_4.append("ms, 大小: ");
        v11_4.append(v9_2);
        v11_4.append("KB, 速度: ");
        v11_4.append(v2);
        v11_4.append("KB/s");
        Object[] v9_5 = new Object[0];
        v4_1.a(v11_4.toString(), v9_5);
        return;
    }

    public void onLoadError(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.source.LoadEventInfo p3, androidx.media3.exoplayer.source.MediaLoadData p4, java.io.IOException p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "loadEventInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mediaLoadData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "error");
        if (p6 == null) {
            timber.log.Timber$b v2_1 = timber.log.Timber.a.v(this.a);
            String v6_3 = this.b(p4.dataType);
            String v1_1 = this.d(p4.trackType);
            Object[] v3_2 = p3.dataSpec.uri;
            String v4_2 = p5.getMessage();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("【加载错误】类型: ");
            v5_2.append(v6_3);
            v5_2.append(", 轨道类型: ");
            v5_2.append(v1_1);
            v5_2.append(", URL: ");
            v5_2.append(v3_2);
            v5_2.append(", error = ");
            v5_2.append(v4_2);
            Object[] v3_4 = new Object[0];
            v2_1.r(v5_2.toString(), v3_4);
        }
        return;
    }

    public void onLoadStarted(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p3, androidx.media3.exoplayer.source.LoadEventInfo p4, androidx.media3.exoplayer.source.MediaLoadData p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "loadEventInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mediaLoadData");
        timber.log.Timber$b v3_4 = timber.log.Timber.a.v(this.a);
        String v0_2 = this.b(p5.dataType);
        String v2_1 = this.d(p5.trackType);
        Object[] v4_2 = p4.dataSpec.uri;
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append("【加载开始】类型: ");
        v5_3.append(v0_2);
        v5_3.append(", 轨道类型: ");
        v5_3.append(v2_1);
        v5_3.append(", URL: ");
        v5_3.append(v4_2);
        Object[] v4_4 = new Object[0];
        v3_4.a(v5_3.toString(), v4_4);
        return;
    }

    public void onPlaybackStateChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_4 = new StringBuilder();
        v2_4.append("onPlaybackStateChanged:");
        v2_4.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.a(v2_4.toString(), v3_2);
        return;
    }

    public void onPlayerError(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.common.PlaybackException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "error");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).t(p3, "【onPlayerError】", v2_4);
        return;
    }

    public void onPlayerErrorChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.common.PlaybackException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        super.onPlayerErrorChanged(p2, p3);
        Object[] v2_3 = new Object[0];
        timber.log.Timber.a.v(this.a).t(p3, "【onPlayerErrorChanged】", v2_3);
        return;
    }

    public void onVideoDecoderInitialized(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, String p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderName");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_5 = new StringBuilder();
        v2_5.append("【视频解码器初始化】名称: ");
        v2_5.append(p3);
        v2_5.append(", 耗时: ");
        v2_5.append(p4);
        v2_5.append("ms");
        Object[] v3_4 = new Object[0];
        v1_2.k(v2_5.toString(), v3_4);
        return;
    }

    public void onVideoDecoderReleased(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderName");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_5 = new StringBuilder();
        v2_5.append("【视频解码器释放】名称: ");
        v2_5.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.a(v2_5.toString(), v3_2);
        return;
    }

    public void onVideoDisabled(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p4, androidx.media3.exoplayer.DecoderCounters p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "decoderCounters");
        timber.log.Timber$b v3_2 = timber.log.Timber.a.v(this.a);
        String v4_6 = p5.renderedOutputBufferCount;
        int v0_1 = p5.droppedBufferCount;
        Object[] v5_1 = p5.skippedOutputBufferCount;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("【视频解码器禁用】渲染帧数: ");
        v1_1.append(v4_6);
        v1_1.append(", 丢帧数: ");
        v1_1.append(v0_1);
        v1_1.append(", 跳帧数: ");
        v1_1.append(v5_1);
        Object[] v5_3 = new Object[0];
        v3_2.a(v1_1.toString(), v5_3);
        return;
    }

    public void onVideoEnabled(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, androidx.media3.exoplayer.DecoderCounters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "decoderCounters");
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.v(this.a).a("【视频解码器启用】", v2_4);
        return;
    }

    public void onVideoFrameProcessingOffset(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p3, long p4, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "eventTime");
        if (p6 > 0) {
            Object[] v4_5 = ((p4 / ((long) p6)) / ((long) 1000));
            if (v4_5 > 20) {
                timber.log.Timber$b v2_2 = timber.log.Timber.a.v(this.a);
                String v3_3 = new StringBuilder();
                v3_3.append("【视频帧处理】平均延迟: ");
                v3_3.append(v4_5);
                v3_3.append("ms, 帧数: ");
                v3_3.append(p6);
                Object[] v4_3 = new Object[0];
                v2_2.a(v3_3.toString(), v4_3);
            }
        }
        return;
    }

    public void onVideoInputFormatChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p5, androidx.media3.common.Format p6, androidx.media3.exoplayer.DecoderReuseEvaluation p7)
    {
        StringBuilder v7_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "eventTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "format");
        if (p7 == null) {
            v7_3 = 0;
        } else {
            v7_3 = p7.result;
        }
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v(this.a);
        String v1_0 = p6.width;
        int v2 = p6.height;
        String v6_1 = p6.codecs;
        String v4_1 = this.a(v7_3);
        StringBuilder v7_2 = new StringBuilder();
        v7_2.append("【视频输入格式变化】分辨率: ");
        v7_2.append(v1_0);
        v7_2.append("x");
        v7_2.append(v2);
        v7_2.append(", 编解码: ");
        v7_2.append(v6_1);
        v7_2.append(", 解码器复用: ");
        v7_2.append(v4_1);
        Object[] v5_2 = new Object[0];
        v0_1.k(v7_2.toString(), v5_2);
        return;
    }

    public void onVolumeChanged(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime p2, float p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventTime");
        timber.log.Timber$b v1_2 = timber.log.Timber.a.v(this.a);
        String v2_4 = new StringBuilder();
        v2_4.append("onVolumeChanged:");
        v2_4.append(p3);
        Object[] v3_2 = new Object[0];
        v1_2.a(v2_4.toString(), v3_2);
        return;
    }
}
