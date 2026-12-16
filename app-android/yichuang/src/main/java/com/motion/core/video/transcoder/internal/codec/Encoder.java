package com.motion.core.video.transcoder.internal.codec;

import android.media.MediaFormat;
import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface Encoder {
    Surface createInputSurface();

    int dequeueInputFrame(long j);

    int dequeueOutputFrame(long j);

    Frame getInputFrame(int i);

    String getName();

    MediaFormat getOutputFormat();

    Frame getOutputFrame(int i);

    void init(MediaFormat mediaFormat);

    boolean isRunning();

    void queueInputFrame(Frame frame);

    void release();

    void releaseOutputFrame(int i);

    void signalEndOfInputStream();

    void start();

    void stop();
}
