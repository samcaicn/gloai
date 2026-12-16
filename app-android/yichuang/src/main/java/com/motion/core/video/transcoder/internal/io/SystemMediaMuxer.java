package com.motion.core.video.transcoder.internal.io;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SystemMediaMuxer implements Muxer {
    private static final String TAG = SystemMediaMuxer.class.getSimpleName();
    boolean mIsStarted;
    private MediaFormat[] mMediaFormatsToAdd;
    MediaMuxer mMediaMuxer;
    private int mNumberOfTracksToAdd;
    private String mOutputFilePath;
    private ParcelFileDescriptor mParcelFileDescriptor;
    LinkedList<MediaSample> mSamples;
    private int mTrackCount;

    public SystemMediaMuxer(Context context, Uri outputFileUri, int trackCount, int orientationHint, int outputFormat) {
        try {
            this.mParcelFileDescriptor = context.getContentResolver().openFileDescriptor(outputFileUri, "rwt");
            if (this.mParcelFileDescriptor != null) {
                MediaMuxer mediaMuxer = new MediaMuxer(this.mParcelFileDescriptor.getFileDescriptor(), outputFormat);
                init(mediaMuxer, trackCount, orientationHint);
                return;
            }
            throw new IOException("Inaccessible URI " + outputFileUri);
        } catch (IOException ioException) {
            releaseFileDescriptor();
            Log.e(TAG, "exception: " + ioException.getMessage());
        } catch (IllegalArgumentException illegalArgumentException) {
            Log.e(TAG, "exception: " + illegalArgumentException.getMessage());
        }
    }

    public SystemMediaMuxer(String outputFilePath, int trackCount, int orientationHint, int outputFormat) {
        this.mOutputFilePath = outputFilePath;
        try {
            MediaMuxer mediaMuxer = new MediaMuxer(outputFilePath, outputFormat);
            init(mediaMuxer, trackCount, orientationHint);
        } catch (IOException | IllegalArgumentException e) {
            Log.e(TAG, "exception: " + e.getMessage());
        }
    }

    private void init(MediaMuxer mediaMuxer, int trackCount, int orientationHint) throws IllegalArgumentException {
        this.mTrackCount = trackCount;
        this.mMediaMuxer = mediaMuxer;
        this.mMediaMuxer.setOrientationHint(orientationHint);
        this.mNumberOfTracksToAdd = 0;
        this.mIsStarted = false;
        this.mSamples = new LinkedList<>();
        this.mMediaFormatsToAdd = new MediaFormat[trackCount];
    }

    @Override // com.motion.core.video.transcoder.internal.io.Muxer
    public int addTrack(MediaFormat mediaFormat, int targetTrack) {
        this.mMediaFormatsToAdd[targetTrack] = mediaFormat;
        this.mNumberOfTracksToAdd++;
        if (this.mNumberOfTracksToAdd == this.mTrackCount) {
            Log.d(TAG, "All tracks added, starting MediaMuxer, writing out " + this.mSamples.size() + " queued samples");
            for (MediaFormat trackMediaFormat : this.mMediaFormatsToAdd) {
                this.mMediaMuxer.addTrack(trackMediaFormat);
            }
            this.mMediaMuxer.start();
            this.mIsStarted = true;
            while (!this.mSamples.isEmpty()) {
                MediaSample mediaSample = this.mSamples.removeFirst();
                this.mMediaMuxer.writeSampleData(mediaSample.getTargetTrack(), mediaSample.getBuffer(), mediaSample.getInfo());
            }
        }
        return targetTrack;
    }

    @Override // com.motion.core.video.transcoder.internal.io.Muxer
    public void writeSampleData(int targetTrack, ByteBuffer buffer, MediaCodec.BufferInfo info) {
        if (this.mIsStarted) {
            if (buffer == null) {
                Log.e(TAG, "Trying to write a null buffer, skipping");
                return;
            } else {
                this.mMediaMuxer.writeSampleData(targetTrack, buffer, info);
                return;
            }
        }
        MediaSample mediaSample = new MediaSample(targetTrack, buffer, info);
        this.mSamples.addLast(mediaSample);
    }

    @Override // com.motion.core.video.transcoder.internal.io.Muxer
    public void release() {
        try {
            this.mMediaMuxer.release();
        } finally {
            releaseFileDescriptor();
        }
    }

    private void releaseFileDescriptor() {
        try {
            if (this.mParcelFileDescriptor != null) {
                this.mParcelFileDescriptor.close();
                this.mParcelFileDescriptor = null;
            }
        } catch (IOException e) {
        }
    }
}
