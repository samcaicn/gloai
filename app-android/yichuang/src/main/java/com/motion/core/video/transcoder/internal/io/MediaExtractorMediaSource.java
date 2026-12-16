package com.motion.core.video.transcoder.internal.io;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaExtractorMediaSource implements MediaSource {
    private long mDuration;
    private MediaExtractor mMediaExtractor;
    private int mOrientationHint;
    private long mSize = 0;

    public MediaExtractorMediaSource(Context context, Uri uri) {
        this.mMediaExtractor = null;
        this.mOrientationHint = 0;
        this.mDuration = 0L;
        this.mMediaExtractor = new MediaExtractor();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.mMediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
            mediaMetadataRetriever.setDataSource(context, uri);
            String rotation = mediaMetadataRetriever.extractMetadata(24);
            if (rotation != null) {
                this.mOrientationHint = Integer.parseInt(rotation);
            }
            String durationStr = mediaMetadataRetriever.extractMetadata(9);
            this.mDuration = durationStr != null ? Long.parseLong(durationStr) : -1L;
            releaseQuietly(mediaMetadataRetriever);
        } catch (IOException e) {
            releaseQuietly(mediaMetadataRetriever);
        }
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public int getOrientationHint() {
        return this.mOrientationHint;
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public int getTrackCount() {
        return this.mMediaExtractor.getTrackCount();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public MediaFormat getTrackFormat(int track) {
        return this.mMediaExtractor.getTrackFormat(track);
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public void selectTrack(int track) {
        this.mMediaExtractor.selectTrack(track);
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public void seekTo(long position, int mode) {
        this.mMediaExtractor.seekTo(position, mode);
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public int getSampleTrackIndex() {
        return this.mMediaExtractor.getSampleTrackIndex();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public int readSampleData(ByteBuffer buffer, int offset) {
        return this.mMediaExtractor.readSampleData(buffer, offset);
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public long getSampleTime() {
        return this.mMediaExtractor.getSampleTime();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public int getSampleFlags() {
        return this.mMediaExtractor.getSampleFlags();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public void advance() {
        this.mMediaExtractor.advance();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public void release() {
        this.mMediaExtractor.release();
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public long getSize() {
        return this.mSize;
    }

    @Override // com.motion.core.video.transcoder.internal.io.MediaSource
    public long getDuration() {
        return this.mDuration;
    }

    private void releaseQuietly(MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            mediaMetadataRetriever.release();
        } catch (IOException e) {
        }
    }
}
