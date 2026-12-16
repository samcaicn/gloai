package com.motion.core.video.transcoder.export;

import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.motion.core.video.transcoder.internal.io.MediaSource;
import com.motion.core.video.transcoder.internal.io.Muxer;
import com.motion.core.video.transcoder.internal.io.SystemMediaMuxer;
import com.motion.core.video.transcoder.internal.transcoder.PassthroughTrackTranscoder;
import com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder;
import com.motion.core.video.transcoder.internal.transcoder.VideoTrackTranscoder;
import com.motion.core.video.transcoder.internal.utils.MediaFormatUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SimpleTranscoder implements Handler.Callback {
    private static final String TAG = "SimpleTranscoder";
    public static final int TRANSCODER_ERROR = 1;
    private static final int TRANSCODER_MSG_DRAIN_TRACKS = 1;
    private static final int TRANSCODER_MSG_END = 2;
    private static final int TRANSCODER_MSG_START = 0;
    public static final int TRANSCODER_SUCCESS = 0;
    private static final int TRANSCODER_WAIT_SECOND = 5;
    private MediaSource mMediaSource;
    private Muxer mMuxer;
    private String mOutputFilePath;
    private List<TrackConfig> mTrackConfigs;
    private List<TrackTranscoder> mTrackTranscoders;
    private ITranscodeListener mTranscodeListener;
    private HandlerThread mTranscodeThread = null;
    private Handler mHandler = null;
    private boolean mResultSuccess = false;
    private String mErrorMsg = "";

    public SimpleTranscoder(MediaSource mediaSource, String outputFilePath, List<TrackConfig> trackConfigs) {
        this.mMediaSource = mediaSource;
        this.mOutputFilePath = outputFilePath;
        this.mTrackConfigs = trackConfigs;
    }

    public void start(ITranscodeListener transcodeListener) {
        this.mTranscodeListener = transcodeListener;
        this.mTranscodeThread = new HandlerThread("TranscodeThread");
        this.mTranscodeThread.start();
        this.mHandler = new Handler(this.mTranscodeThread.getLooper(), this);
        this.mHandler.sendEmptyMessage(0);
    }

    public int startSync() {
        final boolean[] zArr = {false};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        start(new ITranscodeListener() { // from class: com.motion.core.video.transcoder.export.SimpleTranscoder.1
            @Override // com.motion.core.video.transcoder.export.ITranscodeListener
            public void onFinish(String path) {
                zArr[0] = true;
                countDownLatch.countDown();
            }

            @Override // com.motion.core.video.transcoder.export.ITranscodeListener
            public void onProgress(int progress) {
            }

            @Override // com.motion.core.video.transcoder.export.ITranscodeListener
            public void onError(int code, String msg) {
                Log.e(SimpleTranscoder.TAG, "transcode error, msg: " + msg);
                zArr[0] = false;
                countDownLatch.countDown();
            }
        });
        try {
            if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
                zArr[0] = false;
                Log.e(TAG, "wait timeout, transcode fail");
                stop();
            }
        } catch (InterruptedException e) {
            Log.e(TAG, "countDownLatch interrupted ");
            zArr[0] = false;
            stop();
        }
        return !zArr[0] ? 1 : 0;
    }

    public void stop() {
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessage(2);
        }
    }

    private void startInternal() {
        int trackCount = this.mMediaSource.getTrackCount();
        if (trackCount == 0) {
            this.mResultSuccess = false;
            this.mErrorMsg = "mediaSource Error";
            Log.e(TAG, "mediaSource error");
            stop();
            return;
        }
        int enableTrackCount = 0;
        for (TrackConfig trackConfig : this.mTrackConfigs) {
            if (trackConfig.mIsEnable) {
                enableTrackCount++;
            }
        }
        this.mMuxer = new SystemMediaMuxer(this.mOutputFilePath, enableTrackCount, 0, 0);
        this.mTrackTranscoders = new ArrayList();
        int targetTrack = 0;
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = this.mMediaSource.getTrackFormat(i);
            if (trackFormat != null) {
                TrackConfig config = this.mTrackConfigs.get(i);
                if (config.mIsEnable) {
                    if (MediaFormatUtils.isAudio(trackFormat)) {
                        this.mTrackTranscoders.add(new PassthroughTrackTranscoder(this.mMediaSource, i, targetTrack, this.mMuxer, config));
                        targetTrack++;
                    } else if (MediaFormatUtils.isVideo(trackFormat)) {
                        this.mTrackTranscoders.add(new VideoTrackTranscoder(this.mMediaSource, i, targetTrack, this.mMuxer, config));
                        targetTrack++;
                    }
                }
            }
        }
        for (TrackTranscoder trackTranscoder : this.mTrackTranscoders) {
            trackTranscoder.start();
        }
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessage(1);
        }
    }

    private void drainTracksInternal() {
        boolean complete = true;
        Iterator<TrackTranscoder> it = this.mTrackTranscoders.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            TrackTranscoder trackTranscoder = it.next();
            int result = trackTranscoder.processNextFrame();
            if (result != 4) {
                z = false;
            }
            complete &= z;
        }
        if (complete) {
            this.mResultSuccess = true;
            if (this.mHandler != null) {
                this.mHandler.sendEmptyMessage(2);
                return;
            }
            return;
        }
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessage(1);
        }
    }

    private void endInternal() {
        if (this.mTrackTranscoders != null) {
            for (TrackTranscoder trackTranscoder : this.mTrackTranscoders) {
                try {
                    trackTranscoder.stop();
                } catch (Exception e) {
                    Log.e(TAG, "trackTranscoder stop error: " + e.getMessage());
                }
            }
            this.mTrackTranscoders = null;
        }
        if (this.mMediaSource != null) {
            try {
                this.mMediaSource.release();
            } catch (Exception e2) {
                Log.e(TAG, "mediaSource release error: " + e2.getMessage());
            }
            this.mMediaSource = null;
        }
        if (this.mMuxer != null) {
            try {
                this.mMuxer.release();
            } catch (Exception e3) {
                Log.e(TAG, "muxer release error: " + e3.getMessage());
                this.mResultSuccess = false;
                this.mErrorMsg = e3.getMessage();
            }
            this.mMuxer = null;
        }
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        if (this.mTranscodeThread != null) {
            this.mTranscodeThread.quitSafely();
            this.mTranscodeThread = null;
        }
        if (this.mTranscodeListener != null) {
            if (this.mResultSuccess) {
                this.mTranscodeListener.onFinish(this.mOutputFilePath);
            } else {
                this.mTranscodeListener.onError(1, this.mErrorMsg);
            }
            this.mTranscodeListener = null;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        try {
            switch (msg.what) {
                case 0:
                    startInternal();
                    break;
                case 1:
                    drainTracksInternal();
                    break;
                case 2:
                    endInternal();
                    break;
            }
            return true;
        } catch (Exception e) {
            Log.d(TAG, "transcoder error: " + e.getMessage());
            this.mErrorMsg = e.getMessage();
            this.mResultSuccess = false;
            endInternal();
            return true;
        }
    }
}
