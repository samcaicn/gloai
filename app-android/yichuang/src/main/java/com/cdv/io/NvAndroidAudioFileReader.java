package com.cdv.io;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.cdv.utils.NvAndroidUtils;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidAudioFileReader {
    private static final int ERROR_AGAIN = 3;
    private static final int ERROR_EOF = 1;
    private static final int ERROR_FAIL = 2;
    private static final int ERROR_OK = 0;
    public static int SINGLE_WAIT_TIMEOUT_MS = 2;
    private static final String TAG = "NvAndroidAudioFileReader";
    public static int TOTAL_WAIT_TIMEOUT_MS = 5000;
    private static Handler m_handler;
    private static Object m_handlerMutex = new Object();
    private static HandlerThread m_handlerThread;
    private static final boolean m_verbose = false;
    public String m_audioFilePath = null;
    public int m_desiredAudioStreamIndex = -1;
    public Context m_context = null;
    private boolean m_debug = false;
    private Handler m_callbackHandler = null;
    private MediaExtractor m_extractor = null;
    private int m_audioTrackIndex = -1;
    private MediaFormat m_trackFormat = null;
    private String m_mimeType = null;
    private long m_duration = 0;
    private boolean m_seekUsedToWorkWell = false;
    private MediaCodec m_decoder = null;
    private boolean m_decoderStarted = false;
    private Object m_asyncEvent = new Object();
    private ArrayDeque<Integer> m_inputBufferIndices = new ArrayDeque<>();
    private ArrayDeque<Pair<Integer, MediaCodec.BufferInfo>> m_outputBufferInfos = new ArrayDeque<>();
    public MediaCodec.CodecException m_asyncException = null;
    private boolean m_sawInputEOS = false;
    private boolean m_sawOutputEOS = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class AudioFrame {
        public ByteBuffer audioFrame;
        public int channelCount;
        public long pts;
        public int retCode;
        public int sampleCount;
        public int sampleRate;
        public int sampleSize;
    }

    private int HandleAsyncError() {
        if (this.m_asyncException == null) {
            return 0;
        }
        this.m_asyncException = null;
        return 2;
    }

    private void cleanupDecoder() {
        MediaCodec mediaCodec = this.m_decoder;
        if (mediaCodec != null) {
            if (this.m_decoderStarted) {
                try {
                    mediaCodec.flush();
                } catch (Exception unused) {
                }
                synchronized (this.m_asyncEvent) {
                    this.m_inputBufferIndices.clear();
                    this.m_outputBufferInfos.clear();
                    this.m_asyncException = null;
                }
                try {
                    this.m_decoder.stop();
                } catch (Exception e2) {
                    Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                    this.m_decoder = null;
                }
            }
            try {
                this.m_decoder.release();
            } catch (Exception unused2) {
            }
            this.m_decoder = null;
            this.m_decoderStarted = false;
        }
        this.m_sawInputEOS = false;
        this.m_sawOutputEOS = false;
    }

    private boolean createMediaExtractor() {
        MediaExtractor createMediaExtractorFromMediaFilePath = NvAndroidUtils.createMediaExtractorFromMediaFilePath(this.m_context, this.m_audioFilePath);
        this.m_extractor = createMediaExtractorFromMediaFilePath;
        if (createMediaExtractorFromMediaFilePath == null) {
            return false;
        }
        try {
            int trackCount = createMediaExtractorFromMediaFilePath.getTrackCount();
            int i = this.m_desiredAudioStreamIndex;
            if (i >= trackCount) {
                i = -1;
            }
            for (int i2 = 0; i2 < trackCount; i2++) {
                if (this.m_extractor.getTrackFormat(i2).getString("mime").startsWith("audio/") && (i < 0 || i == 0)) {
                    this.m_audioTrackIndex = i2;
                    break;
                }
            }
            int i3 = this.m_audioTrackIndex;
            if (i3 < 0) {
                Log.e(TAG, "Failed to find a audio track from " + this.m_audioFilePath);
                return false;
            }
            this.m_extractor.selectTrack(i3);
            MediaFormat trackFormat = this.m_extractor.getTrackFormat(this.m_audioTrackIndex);
            this.m_trackFormat = trackFormat;
            long j = trackFormat.getLong("durationUs");
            this.m_duration = j;
            if (j > 0) {
                this.m_mimeType = this.m_trackFormat.getString("mime");
                return true;
            }
            Log.e(TAG, "Failed to detect audio track duration from " + this.m_audioFilePath);
            return false;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return false;
        }
    }

    private AudioFrame decodeNextFrame() {
        int sendPacket;
        AudioFrame audioFrame = new AudioFrame();
        int i = 0;
        while (!this.m_sawOutputEOS) {
            if (!this.m_sawInputEOS && (sendPacket = sendPacket()) == 2) {
                audioFrame.retCode = sendPacket;
                return audioFrame;
            }
            int receiveFrame = receiveFrame(audioFrame);
            if (receiveFrame == 0) {
                return audioFrame;
            }
            if (receiveFrame == 1) {
                audioFrame.retCode = 1;
                return audioFrame;
            }
            if (receiveFrame != 3 && (i = i + 1) > 100) {
                Log.e(TAG, "We have tried too many times and can't decode a audio frame!");
                audioFrame.retCode = 2;
                return audioFrame;
            }
        }
        audioFrame.retCode = 1;
        return audioFrame;
    }

    private Handler fetchInternalCallbackHandler() {
        try {
            synchronized (m_handlerMutex) {
                Handler handler = m_handler;
                if (handler != null) {
                    return handler;
                }
                HandlerThread handlerThread = new HandlerThread("Audio reader handler thread");
                m_handlerThread = handlerThread;
                handlerThread.start();
                Handler handler2 = new Handler(m_handlerThread.getLooper());
                m_handler = handler2;
                return handler2;
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return null;
        }
    }

    private boolean fillAudioFrameFormat(MediaFormat mediaFormat, AudioFrame audioFrame) {
        int i;
        if (mediaFormat != null && mediaFormat.containsKey("channel-count")) {
            audioFrame.channelCount = mediaFormat.getInteger("channel-count");
            if (mediaFormat.containsKey("sample-rate")) {
                audioFrame.sampleRate = mediaFormat.getInteger("sample-rate");
                if (!mediaFormat.containsKey("pcm-encoding")) {
                    audioFrame.sampleSize = 16;
                    return true;
                }
                int integer = mediaFormat.getInteger("pcm-encoding");
                audioFrame.sampleSize = 16;
                if (integer == 3) {
                    i = 8;
                } else {
                    if (integer != 4) {
                        return true;
                    }
                    i = 32;
                }
                audioFrame.sampleSize = i;
                return true;
            }
        }
        return false;
    }

    private boolean isValid() {
        return (this.m_extractor == null || this.m_decoder == null) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0026, code lost:
    
        r2 = r12.m_outputBufferInfos.pop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x002f, code lost:
    
        r0 = r2.second;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0038, code lost:
    
        if ((((android.media.MediaCodec.BufferInfo) r0).flags & 4) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003a, code lost:
    
        r12.m_sawOutputEOS = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0040, code lost:
    
        if (((android.media.MediaCodec.BufferInfo) r0).size > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0042, code lost:
    
        r12.m_decoder.releaseOutputBuffer(((java.lang.Integer) r2.first).intValue(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0051, code lost:
    
        if (r12.m_sawOutputEOS == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0054, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0068, code lost:
    
        if (fillAudioFrameFormat(r12.m_decoder.getOutputFormat(((java.lang.Integer) r2.first).intValue()), r13) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x006a, code lost:
    
        android.util.Log.e(com.cdv.io.NvAndroidAudioFileReader.TAG, "fillAudioFrameFormat() failed!");
        r12.m_decoder.releaseOutputBuffer(((java.lang.Integer) r2.first).intValue(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x007e, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007f, code lost:
    
        r13.sampleCount = ((android.media.MediaCodec.BufferInfo) r2.second).size / ((r13.sampleSize / 8) * r13.channelCount);
        r0 = r12.m_decoder.getOutputBuffer(((java.lang.Integer) r2.first).intValue());
        r0.position(0);
        r0.limit(((android.media.MediaCodec.BufferInfo) r2.second).size);
        r1 = java.nio.ByteBuffer.allocateDirect(((android.media.MediaCodec.BufferInfo) r2.second).size);
        r1.put(r0);
        r13.audioFrame = r1;
        r13.pts = ((android.media.MediaCodec.BufferInfo) r2.second).presentationTimeUs;
        r13.retCode = 0;
        r12.m_decoder.releaseOutputBuffer(((java.lang.Integer) r2.first).intValue(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d2, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010a, code lost:
    
        android.util.Log.e(com.cdv.io.NvAndroidAudioFileReader.TAG, cn.sharesdk.onekeyshare.BuildConfig.FLAVOR + r13.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        if (r0 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0126, code lost:
    
        r12.m_decoder.releaseOutputBuffer(((java.lang.Integer) r0.first).intValue(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0133, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d4, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d5, code lost:
    
        r0 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int receiveFrame(com.cdv.io.NvAndroidAudioFileReader.AudioFrame r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidAudioFileReader.receiveFrame(com.cdv.io.NvAndroidAudioFileReader$AudioFrame):int");
    }

    private int sendPacket() {
        int intValue;
        if (this.m_sawInputEOS) {
            return 2;
        }
        long currentTimeMillis = this.m_debug ? 0L : System.currentTimeMillis();
        while (true) {
            try {
                synchronized (this.m_asyncEvent) {
                    int HandleAsyncError = HandleAsyncError();
                    if (HandleAsyncError != 0) {
                        return HandleAsyncError;
                    }
                    if (!this.m_inputBufferIndices.isEmpty()) {
                        intValue = this.m_inputBufferIndices.pop().intValue();
                    } else {
                        if (!this.m_outputBufferInfos.isEmpty()) {
                            return 3;
                        }
                        this.m_asyncEvent.wait(SINGLE_WAIT_TIMEOUT_MS);
                        if (!this.m_debug && System.currentTimeMillis() - currentTimeMillis > TOTAL_WAIT_TIMEOUT_MS) {
                            Log.e(TAG, "sendPacket(): total wait time expired!");
                            return 2;
                        }
                    }
                }
                int readSampleData = this.m_extractor.readSampleData(this.m_decoder.getInputBuffer(intValue), 0);
                if (readSampleData < 0) {
                    this.m_decoder.queueInputBuffer(intValue, 0, 0, 0L, 4);
                    this.m_sawInputEOS = true;
                } else {
                    if (this.m_extractor.getSampleTrackIndex() != this.m_audioTrackIndex) {
                        Log.w(TAG, "WEIRD: got sample from track " + this.m_extractor.getSampleTrackIndex() + ", expected " + this.m_audioTrackIndex);
                    }
                    this.m_decoder.queueInputBuffer(intValue, 0, readSampleData, this.m_extractor.getSampleTime(), 0);
                    this.m_extractor.advance();
                }
                return 0;
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                return 2;
            }
        }
    }

    private boolean setupDecoder(String str) {
        try {
            this.m_decoder = MediaCodec.createDecoderByType(str);
            MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.cdv.io.NvAndroidAudioFileReader.1
                @Override // android.media.MediaCodec.Callback
                public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                    Log.e(NvAndroidAudioFileReader.TAG, "MediaCodec audio decoder report error: " + codecException.getMessage());
                    synchronized (NvAndroidAudioFileReader.this.m_asyncEvent) {
                        NvAndroidAudioFileReader nvAndroidAudioFileReader = NvAndroidAudioFileReader.this;
                        nvAndroidAudioFileReader.m_asyncException = codecException;
                        nvAndroidAudioFileReader.m_asyncEvent.notify();
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
                    synchronized (NvAndroidAudioFileReader.this.m_asyncEvent) {
                        NvAndroidAudioFileReader.this.m_inputBufferIndices.add(Integer.valueOf(i));
                        NvAndroidAudioFileReader.this.m_asyncEvent.notify();
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
                    synchronized (NvAndroidAudioFileReader.this.m_asyncEvent) {
                        NvAndroidAudioFileReader.this.m_outputBufferInfos.add(new Pair(Integer.valueOf(i), bufferInfo));
                        NvAndroidAudioFileReader.this.m_asyncEvent.notify();
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
                }
            };
            if (Build.VERSION.SDK_INT >= 23) {
                this.m_decoder.setCallback(callback, this.m_callbackHandler);
            } else {
                this.m_decoder.setCallback(callback);
            }
            this.m_decoder.configure(this.m_trackFormat, (Surface) null, (MediaCrypto) null, 0);
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            cleanupDecoder();
            return false;
        }
    }

    public void closeFile() {
        cleanupDecoder();
        MediaExtractor mediaExtractor = this.m_extractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.m_extractor = null;
        }
        this.m_audioTrackIndex = -1;
        this.m_trackFormat = null;
        this.m_duration = 0L;
    }

    public AudioFrame getNextAudioFrameForPlayback() {
        if (!isValid()) {
            AudioFrame audioFrame = new AudioFrame();
            audioFrame.retCode = 1;
            return audioFrame;
        }
        try {
            return decodeNextFrame();
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            cleanupDecoder();
            return null;
        }
    }

    public boolean openFile(String str, int i, Context context, Handler handler, boolean z) {
        this.m_audioFilePath = str;
        this.m_desiredAudioStreamIndex = i;
        this.m_context = context;
        this.m_debug = z;
        if (isValid()) {
            Log.e(TAG, "You can't call OpenFile() twice!");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23 && handler == null) {
            handler = fetchInternalCallbackHandler();
        }
        this.m_callbackHandler = handler;
        if (!createMediaExtractor()) {
            closeFile();
            return false;
        }
        if (setupDecoder(this.m_mimeType)) {
            return true;
        }
        closeFile();
        return false;
    }

    public int startPlayback(long j) {
        if (!isValid()) {
            return 1;
        }
        long max = Math.max(j, 0L);
        if (max >= this.m_duration) {
            return 1;
        }
        try {
            this.m_extractor.seekTo(max, 0);
            if (this.m_extractor.getSampleTime() >= 0 || max >= this.m_duration || !this.m_seekUsedToWorkWell) {
                this.m_seekUsedToWorkWell = true;
            } else {
                this.m_extractor.release();
                this.m_extractor = null;
                if (!createMediaExtractor()) {
                    return 2;
                }
                this.m_extractor.seekTo(max, 0);
            }
            try {
                if (!this.m_sawInputEOS && !this.m_sawOutputEOS) {
                    if (this.m_decoderStarted) {
                        try {
                            this.m_decoder.flush();
                        } catch (Exception unused) {
                        }
                    }
                    synchronized (this.m_asyncEvent) {
                        this.m_inputBufferIndices.clear();
                        this.m_outputBufferInfos.clear();
                        this.m_asyncException = null;
                    }
                    this.m_decoder.start();
                    this.m_decoderStarted = true;
                    return 0;
                }
                this.m_decoder.start();
                this.m_decoderStarted = true;
                return 0;
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                return 2;
            }
            cleanupDecoder();
            if (!setupDecoder(this.m_trackFormat.getString("mime"))) {
                return 2;
            }
        } catch (Exception e3) {
            Log.e(TAG, BuildConfig.FLAVOR + e3.getMessage());
            return 2;
        }
    }
}
