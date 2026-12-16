package com.motion.core.video.transcoder.internal.transcoder;

import com.motion.core.video.transcoder.export.TrackConfig;
import com.motion.core.video.transcoder.internal.io.MediaSource;
import com.motion.core.video.transcoder.internal.io.Muxer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class TrackTranscoder {
    protected static final int DEFAULT_BUFFER_SIZE = 1048576;
    public static final int NO_SELECTED_TRACK = -1;
    public static final int RESULT_TRACK_EOS = 4;
    public static final int RESULT_TRACK_FORMAT_CHANGE = 1;
    public static final int RESULT_TRACK_FRAME_SKIP = 3;
    public static final int RESULT_TRACK_PROCESS = 2;
    protected MediaSource mMediaSource;
    protected Muxer mMuxer;
    protected int mSourceTrack;
    protected int mTargetTrack;
    protected final TrackConfig mTrackConfig;
    protected boolean mIsTrackAdd = false;
    protected boolean mIsSourceEOF = false;
    protected boolean mIsDecoderEOF = false;
    protected boolean mIsEncoderEOF = false;

    public abstract int processNextFrame();

    public abstract void start();

    public abstract void stop();

    /* JADX INFO: Access modifiers changed from: package-private */
    public TrackTranscoder(MediaSource mediaSource, int sourceTrack, int targetTrack, Muxer muxer, TrackConfig config) {
        this.mMediaSource = null;
        this.mSourceTrack = 0;
        this.mMuxer = null;
        this.mMediaSource = mediaSource;
        this.mSourceTrack = sourceTrack;
        this.mTargetTrack = targetTrack;
        this.mMuxer = muxer;
        this.mTrackConfig = config;
    }
}
