package com.ss.ttm.player;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ttm.utils.Util;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class AJMediaCodec {
    private static final int AV_TRC_ARIB_STD_B67 = 18;
    private static final int AV_TRC_SMPTE2084 = 16;
    private static final int CODEC_ERROR = -10000;
    private static final int CODEC_EXCEPTION_ERROR = -10001;
    private static final int CODEC_ILLEGAL_ARGUMENT = -10003;
    private static final int CODEC_ILLEGAL_STATE = -10002;
    private static final double FIX_VERSION = 0.18041d;
    private static final long INPUT_TIMEOUT_US = 30000;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int NO_VALUE = -1;
    private static final int PIXEL_FORMAT_NV12 = 3;
    private static final int PIXEL_FORMAT_YUV420P = 0;
    private static final String TAG = "aj_media_codec";
    private static final String VENDOR_OPPO_PROPERTY = "persist.sys.aweme.hdsupport";
    private static final String VERSION_PROPERTY = "ro.config.hw_codec_support";
    private Handler mAsyncHandler;
    private HandlerThread mAsyncThread;
    private MediaCodec.BufferInfo mBufferInfo;
    private Surface mDummySurface;
    private String mExceptionInfo;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec;
    private ByteBuffer[] mOutputBuffers;
    private static ArrayList<MediaCodecInfo> mVideoHWDecoderCodecs = new ArrayList<>();
    private static Object mCodecListLock = new Object();
    private static boolean mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mIsInitDetected = false;
    private static boolean mIsByteVC1Blocklist = false;
    private static boolean mNeedByteVC1WorkAround = false;
    private static int mIsByteVC1BlocklistEnable = 1;
    private static Object mAsyncLock = new Object();
    private static volatile int mCodecInstanceNums = 0;
    private boolean mInputBuffersValid = false;
    private android.media.MediaFormat mOutputMediaFormat = null;
    private AJMediaFormat mAJMediaFormat = new AJMediaFormat();
    private int mMcMode = 0;
    private long mHandler = 0;
    private int mPendingFlushCount = 0;
    private int mEnableSingleCodec = 0;

    private static final native void _clearBufferIndex(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onEmptyBuffer(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onError(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onFilledBuffer(long j, int i, int i2, int i3, long j2, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onFormatChanged(long j, int i, AJMediaFormat aJMediaFormat);

    static /* synthetic */ void access$900(AJMediaCodec aJMediaCodec, Runnable runnable) {
        aJMediaCodec.onFlushCompleted((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public boolean MTKByteVC1NeedWorkAround() {
        return mNeedByteVC1WorkAround;
    }

    public static String getProperty(String str, String str2) {
        try {
            try {
                Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
                return (String) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(forName.getMethod(MonitorConstants.CONNECT_TYPE_GET, String.class, String.class).invoke(forName, str, str2), String.class, "com.byted.broadcast.lite"), String.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                e2.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    public AJMediaCodec() {
        boolean z = false;
        if (!mIsInitDetected) {
            if (Util.HARDWARE.toLowerCase(Locale.US).startsWith("mt") && Util.SDK_INT < 26) {
                z = true;
            }
            mNeedByteVC1WorkAround = z;
            if (isHisiByteVC1BlockList() || isMtkByteVC1BlockList()) {
                mIsByteVC1Blocklist = true;
            }
        }
        codecNeedsSetOutputSurfaceWorkaround();
        mIsInitDetected = true;
        Log.i(TAG, "initialize, need workaround " + mDeviceNeedsSetOutputSurfaceWorkaround);
    }

    public void setHandler(long j) {
        Log.d(TAG, "ttmn: setHandler " + j);
        this.mHandler = j;
    }

    public void setMode(int i) {
        Log.d(TAG, "ttmn: mode " + i);
        this.mMcMode = i;
    }

    public void setSingleCodec(int i) {
        Log.d(TAG, "ttmn: EnableSingleCodec " + i);
        this.mEnableSingleCodec = i;
    }

    public String getErrorInfo() {
        return this.mExceptionInfo;
    }

    private boolean isHisiByteVC1BlockList() {
        String property = getProperty("ro.board.platform", null);
        if (Util.SDK_INT != 26 || property == null) {
            return false;
        }
        if (!property.startsWith("kirin960") && !property.startsWith("hi3660")) {
            return false;
        }
        double d2 = 0.0d;
        try {
            d2 = Double.parseDouble(getProperty(VERSION_PROPERTY, "0.0"));
        } catch (NumberFormatException unused) {
            Log.w(TAG, "vendor property abnormal");
        }
        return d2 < FIX_VERSION;
    }

    private boolean supportSetSurface() {
        return !mDeviceNeedsSetOutputSurfaceWorkaround;
    }

    private boolean isMtkByteVC1BlockList() {
        String lowerCase = Util.HARDWARE.toLowerCase(Locale.US);
        return lowerCase.startsWith("mt6763") || lowerCase.startsWith("mt6757") || lowerCase.startsWith("mt6739") || lowerCase.startsWith("mt6750");
    }

    public int vendorOppoHWEnable() {
        if (Util.BARND.equals("OPPO")) {
            String property = getProperty(VENDOR_OPPO_PROPERTY, "1");
            Log.i(TAG, "oppo property = " + property);
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException unused) {
                Log.w(TAG, "vendor oppo property abnormal");
            }
        }
        return 1;
    }

    public int createByCodecName(String str) {
        Log.i(TAG, "createByCodecName = " + str);
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(str);
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            Log.d(TAG, "createByCodecName fail = " + e2.toString());
            return -1;
        }
    }

    private static void maybeSetInteger(android.media.MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    private static void maybeSetCsdBuffers(android.media.MediaFormat mediaFormat, ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return;
        }
        mediaFormat.setByteBuffer("csd-" + i, byteBuffer);
    }

    private void createDummySurface() {
        Log.d(TAG, "create dummy surface");
        this.mDummySurface = DummySurface.newInstanceV17(false);
    }

    public int setCallback(int i) {
        Log.d(TAG, "ttmn: set callback func.");
        if (i == 0) {
            return 0;
        }
        try {
            MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.ss.ttm.player.AJMediaCodec.1
                @Override // android.media.MediaCodec.Callback
                public void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        AJMediaCodec._onEmptyBuffer(AJMediaCodec.this.mHandler, i2);
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        AJMediaCodec._onFilledBuffer(AJMediaCodec.this.mHandler, i2, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                    Log.e(AJMediaCodec.TAG, "ttmn: " + codecException);
                    AJMediaCodec._onError(AJMediaCodec.this.mHandler);
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputFormatChanged(MediaCodec mediaCodec, android.media.MediaFormat mediaFormat) {
                    int i2;
                    int integer;
                    int integer2;
                    AJMediaCodec.this.mOutputMediaFormat = mediaFormat;
                    if (mediaFormat != null) {
                        try {
                            String string = mediaFormat.getString("mime");
                            if (string.startsWith(MediaFormat.KEY_VIDEO)) {
                                boolean z = mediaFormat.containsKey(AJMediaCodec.KEY_CROP_RIGHT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_LEFT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_BOTTOM) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_TOP);
                                AJMediaFormat aJMediaFormat = AJMediaCodec.this.mAJMediaFormat;
                                if (z) {
                                    integer = (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_RIGHT) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_LEFT)) + 1;
                                } else {
                                    integer = mediaFormat.getInteger("width");
                                }
                                aJMediaFormat.width = integer;
                                AJMediaFormat aJMediaFormat2 = AJMediaCodec.this.mAJMediaFormat;
                                if (z) {
                                    integer2 = (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_BOTTOM) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_TOP)) + 1;
                                } else {
                                    integer2 = mediaFormat.getInteger("height");
                                }
                                aJMediaFormat2.height = integer2;
                                int integer3 = mediaFormat.containsKey("color-format") ? mediaFormat.getInteger("color-format") : 0;
                                if (integer3 == 21 || integer3 == 2130706688 || integer3 == 2141391872) {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 3;
                                } else {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 0;
                                }
                                int integer4 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : 0;
                                if (integer4 == 6) {
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 16;
                                } else if (integer4 != 7) {
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 0;
                                } else {
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 18;
                                }
                                AJMediaCodec.this.mAJMediaFormat.sliceHeight = mediaFormat.containsKey("slice-height") ? mediaFormat.getInteger("slice-height") : 0;
                                AJMediaCodec.this.mAJMediaFormat.stride = mediaFormat.containsKey("stride") ? mediaFormat.getInteger("stride") : 0;
                            }
                            if (string.startsWith(MediaFormat.KEY_AUDIO)) {
                                AJMediaCodec.this.mAJMediaFormat.sampleRate = mediaFormat.containsKey(MediaFormat.KEY_SAMPLE_RATE) ? mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE) : 0;
                                AJMediaCodec.this.mAJMediaFormat.channelCount = mediaFormat.containsKey(MediaFormat.KEY_CHANNEL_COUNT) ? mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT) : 0;
                            }
                        } catch (Exception unused) {
                            AJMediaCodec.this.mAJMediaFormat.reset();
                            i2 = -1;
                            AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, -1, AJMediaCodec.this.mAJMediaFormat);
                        }
                    }
                    i2 = 0;
                    AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, i2, AJMediaCodec.this.mAJMediaFormat);
                }
            };
            if (Util.SDK_INT < 23) {
                this.mMediaCodec.setCallback(callback);
                this.mAsyncHandler = new Handler(Looper.getMainLooper());
            } else {
                Log.i("ttmn", "create async thread");
                HandlerThread handlerThread = new HandlerThread("mc_async");
                this.mAsyncThread = handlerThread;
                handlerThread.start();
                Handler handler = new Handler(this.mAsyncThread.getLooper());
                this.mAsyncHandler = handler;
                this.mMediaCodec.setCallback(callback, handler);
            }
            Log.d(TAG, "ttmn: success to set callback func.");
            return 0;
        } catch (Exception unused) {
            Log.e(TAG, "ttmn: failed to set callback");
            return -1;
        }
    }

    private void onFlushCompleted(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        int i = this.mPendingFlushCount - 1;
        this.mPendingFlushCount = i;
        if (i <= 0 && i >= 0) {
            _clearBufferIndex(this.mHandler);
            try {
                runnable2.run();
            } catch (Exception unused) {
            }
        }
    }

    public int configure(int i, int i2, int i3, int i4, int i5, String str, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, Surface surface, boolean z, boolean z2, int i6, int i7, boolean z3, int i8, boolean z4, boolean z5, int i9, int i10) {
        Surface surface2 = surface;
        int i11 = i6;
        int i12 = i7;
        Log.d(TAG, "ttmn: configure =" + surface2 + ", surfaceConfigure =" + z);
        if (Util.SDK_INT >= 21) {
            setCallback(this.mMcMode);
        }
        android.media.MediaFormat mediaFormat = new android.media.MediaFormat();
        mediaFormat.setString("mime", str);
        maybeSetInteger(mediaFormat, "width", i);
        maybeSetInteger(mediaFormat, "height", i2);
        if (i11 != -1 && i12 != -1) {
            if (i11 <= i) {
                i11 = i;
            }
            maybeSetInteger(mediaFormat, "max-width", i11);
            if (i12 <= i2) {
                i12 = i2;
            }
            maybeSetInteger(mediaFormat, "max-height", i12);
        }
        maybeSetInteger(mediaFormat, MediaFormat.KEY_SAMPLE_RATE, i4);
        maybeSetInteger(mediaFormat, MediaFormat.KEY_CHANNEL_COUNT, i5);
        Log.i(TAG, "format  = " + mediaFormat);
        int maxInputSize = getMaxInputSize(str, i, i2);
        Log.i(TAG, "max input = " + maxInputSize);
        maybeSetInteger(mediaFormat, "max-input-size", maxInputSize);
        maybeSetCsdBuffers(mediaFormat, byteBuffer, 0);
        maybeSetCsdBuffers(mediaFormat, byteBuffer2, 1);
        maybeSetCsdBuffers(mediaFormat, byteBuffer3, 2);
        if (z) {
            if (Util.SDK_INT >= 21) {
                maybeSetInteger(mediaFormat, "rotation-degrees", i3);
            }
            if ((surface2 == null || !surface.isValid()) && this.mDummySurface == null && Util.SDK_INT >= 23 && !mDeviceNeedsSetOutputSurfaceWorkaround) {
                Log.i(TAG, "create dummy surface");
                createDummySurface();
                surface2 = this.mDummySurface;
            }
            if (surface2 == null) {
                this.mExceptionInfo = "Error: configure with null surface";
                return CODEC_ILLEGAL_ARGUMENT;
            }
        }
        if (Util.SDK_INT >= 23 && z2) {
            mediaFormat.setInteger("priority", 0);
        }
        if (z3) {
            VendorQTI.setupVpp(mediaFormat, i8);
        }
        if (z4) {
            VendorQTI.debugEffect(mediaFormat);
        }
        if (z5) {
            VendorQTI.enableLowLatency(mediaFormat);
        }
        if (i10 > 0 && i9 >= 0) {
            String dolbyCodecs = MediaCodecUtil.getDolbyCodecs(i9, i10);
            Log.d(TAG, "dv codecs = " + dolbyCodecs);
            Pair<Integer, Integer> dolbyVisionProfileAndLevel = MediaCodecUtil.getDolbyVisionProfileAndLevel(dolbyCodecs, dolbyCodecs.split("\\."));
            if (dolbyVisionProfileAndLevel != null) {
                Log.d(TAG, "dv profile & level  = " + dolbyVisionProfileAndLevel.toString());
                maybeSetInteger(mediaFormat, "profile", ((Integer) ZeusTransformUtils.preCheckCast(dolbyVisionProfileAndLevel.first, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }
        try {
            if (this.mEnableSingleCodec == 1 && mCodecInstanceNums > 0) {
                return -1;
            }
            this.mMediaCodec.configure(mediaFormat, surface2, (MediaCrypto) null, 0);
            if (this.mEnableSingleCodec == 1) {
                mCodecInstanceNums++;
            }
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            Log.d(TAG, "configure failed = " + this.mMediaCodec + ", ex=" + e2.toString());
            if (ZeusTransformUtils.instanceOf(e2, IllegalArgumentException.class)) {
                return CODEC_ILLEGAL_ARGUMENT;
            }
            return -1;
        }
    }

    public int start() {
        Log.i(TAG, "start");
        try {
            this.mMediaCodec.start();
            if (this.mMcMode == 0) {
                this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                if (Util.SDK_INT >= 21) {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                }
            } else {
                this.mInputBuffers = null;
                this.mOutputBuffers = null;
            }
            this.mInputBuffersValid = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            Log.i(TAG, "start end");
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            return -1;
        }
    }

    public int open(int i, int i2, int i3, String str, String str2, ByteBuffer byteBuffer, Surface surface) {
        Log.i(TAG, "open, rotation = " + i3 + "; codecName = " + str + "; codecType =" + str2);
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(str);
            Log.i(TAG, "configure mediacodec");
            android.media.MediaFormat mediaFormat = new android.media.MediaFormat();
            mediaFormat.setString("mime", str2);
            maybeSetInteger(mediaFormat, "width", i);
            maybeSetInteger(mediaFormat, "height", i2);
            if (byteBuffer != null) {
                mediaFormat.setByteBuffer("csd-0", byteBuffer);
            }
            if (surface != null && Util.SDK_INT >= 21) {
                maybeSetInteger(mediaFormat, "rotation-degrees", i3);
            }
            try {
                this.mMediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
                Log.i(TAG, "mediacodec start");
                try {
                    this.mMediaCodec.start();
                    this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                    this.mInputBuffersValid = true;
                    Log.d(TAG, String.format(Locale.US, "open() input params. width:%d,height:%d", Integer.valueOf(i), Integer.valueOf(i2)));
                    return 0;
                } catch (Exception e2) {
                    Log.d(TAG, e2.toString());
                    return -1;
                }
            } catch (Exception e3) {
                Log.d(TAG, e3.toString());
                return -1;
            }
        } catch (Exception e4) {
            Log.d(TAG, e4.toString());
            return -1;
        }
    }

    public int stop() {
        if (this.mInputBuffersValid) {
            Log.i(TAG, "stop");
            try {
                this.mInputBuffersValid = false;
                this.mMediaCodec.stop();
            } catch (Exception unused) {
                Log.d(TAG, "mediacodec stop exception");
                return -1;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r5.mEnableSingleCodec == 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        com.ss.ttm.player.AJMediaCodec.mCodecInstanceNums--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        android.util.Log.i(com.ss.ttm.player.AJMediaCodec.TAG, "codec release end");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r5.mEnableSingleCodec != 1) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void releaseCodec(android.media.MediaCodec r6) {
        /*
            r5 = this;
            java.lang.String r0 = "codec release end"
            java.lang.String r1 = "aj_media_codec"
            if (r6 != 0) goto L7
            return
        L7:
            r2 = 0
            r3 = 1
            r6.release()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L3b
            android.view.Surface r6 = r5.mDummySurface
            if (r6 == 0) goto L15
            r6.release()
            r5.mDummySurface = r2
        L15:
            int r6 = r5.mEnableSingleCodec
            if (r6 != r3) goto L1e
        L19:
            int r6 = com.ss.ttm.player.AJMediaCodec.mCodecInstanceNums
            int r6 = r6 - r3
            com.ss.ttm.player.AJMediaCodec.mCodecInstanceNums = r6
        L1e:
            android.util.Log.i(r1, r0)
            goto L4b
        L22:
            r6 = move-exception
            android.view.Surface r4 = r5.mDummySurface
            if (r4 == 0) goto L2e
            android.view.Surface r4 = r5.mDummySurface
            r4.release()
            r5.mDummySurface = r2
        L2e:
            int r2 = r5.mEnableSingleCodec
            if (r2 != r3) goto L37
            int r2 = com.ss.ttm.player.AJMediaCodec.mCodecInstanceNums
            int r2 = r2 - r3
            com.ss.ttm.player.AJMediaCodec.mCodecInstanceNums = r2
        L37:
            android.util.Log.i(r1, r0)
            throw r6
        L3b:
            android.view.Surface r6 = r5.mDummySurface
            if (r6 == 0) goto L46
            android.view.Surface r6 = r5.mDummySurface
            r6.release()
            r5.mDummySurface = r2
        L46:
            int r6 = r5.mEnableSingleCodec
            if (r6 != r3) goto L1e
            goto L19
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.releaseCodec(android.media.MediaCodec):void");
    }

    public void close() {
        Log.i(TAG, "close start");
        if (this.mMediaCodec != null) {
            stop();
            final MediaCodec mediaCodec = this.mMediaCodec;
            this.mInputBuffers = null;
            this.mOutputBuffers = null;
            if (this.mMcMode == 1 && Util.SDK_INT >= 23) {
                this.mAsyncThread.quit();
            }
            this.mMediaCodec = null;
            try {
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.i(AJMediaCodec.TAG, "start releaseCodec task");
                        AJMediaCodec.this.releaseCodec(mediaCodec);
                    }
                });
            } catch (Throwable unused) {
                Log.w(TAG, "new thread failed");
                releaseCodec(mediaCodec);
            }
        }
        Log.i(TAG, "close end");
    }

    private int renderOutputBufferV21(int i, long j) {
        try {
            this.mMediaCodec.releaseOutputBuffer(i, j);
            return 0;
        } catch (Exception unused) {
            return CODEC_ERROR;
        }
    }

    public int handleCodecExceptionV21(Exception exc) {
        if (ZeusTransformUtils.instanceOf(exc, MediaCodec.CodecException.class)) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) ZeusTransformUtils.preCheckCast(exc, MediaCodec.CodecException.class, "com.byted.broadcast.lite");
            if (Util.SDK_INT >= 23) {
                Log.d(TAG, "exception codecExc isRecoverable: " + codecException.isRecoverable() + ", errorcode: " + codecException.getErrorCode());
                if (!codecException.isRecoverable() && codecException.getErrorCode() != 1100 && codecException.getErrorCode() != 1101) {
                    return CODEC_EXCEPTION_ERROR;
                }
            } else {
                Log.d(TAG, "exception codecExc isRecoverable: " + codecException.isRecoverable());
                if (!codecException.isRecoverable()) {
                    return CODEC_EXCEPTION_ERROR;
                }
            }
        }
        return ZeusTransformUtils.instanceOf(exc, IllegalStateException.class) ? CODEC_ILLEGAL_STATE : CODEC_ERROR;
    }

    public int handleCodecException(Exception exc) {
        this.mExceptionInfo = exc.toString();
        if (Util.SDK_INT >= 21) {
            return handleCodecExceptionV21(exc);
        }
        return ZeusTransformUtils.instanceOf(exc, IllegalStateException.class) ? CODEC_ILLEGAL_STATE : CODEC_ERROR;
    }

    public int dequeueInputBuffer(long j) {
        try {
            return this.mMediaCodec.dequeueInputBuffer(j);
        } catch (Exception e2) {
            Log.d(TAG, "dequeueInputBuffer failed, exception: " + e2);
            return handleCodecException(e2);
        }
    }

    public ByteBuffer[] getInputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mInputBuffers;
        }
        return null;
    }

    public ByteBuffer getInputBuffer(int i) {
        if (this.mInputBuffersValid) {
            try {
                return this.mMediaCodec.getInputBuffer(i);
            } catch (Exception e2) {
                Log.e(TAG, "getInputBuffer failed, exception: " + e2);
            }
        }
        return null;
    }

    public int queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        try {
            this.mMediaCodec.queueInputBuffer(i, i2, i3, j, i4);
            return 0;
        } catch (Exception e2) {
            Log.d(TAG, "queueInputBuffer failed, exception: " + e2);
            return handleCodecException(e2);
        }
    }

    public int setOutputSurface(Surface surface) {
        Log.d(TAG, "setoutput surface = " + surface);
        if (mDeviceNeedsSetOutputSurfaceWorkaround || !this.mInputBuffersValid) {
            return -1;
        }
        if (surface == null) {
            if (this.mDummySurface == null) {
                createDummySurface();
            }
            surface = this.mDummySurface;
            Log.i(TAG, "use dummy surface");
        }
        Log.d(TAG, "setoutputSurface = " + surface);
        return setOutputSurfaceV23(this.mMediaCodec, surface);
    }

    public int write(AJMediaCodecFrame aJMediaCodecFrame) {
        if (aJMediaCodecFrame == null || aJMediaCodecFrame.data == null) {
            Log.d(TAG, "buffer is nullpoint");
            return -1;
        }
        try {
            int dequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(INPUT_TIMEOUT_US);
            if (dequeueInputBuffer < 0) {
                return dequeueInputBuffer == -1 ? 4 : -1;
            }
            this.mInputBuffers[dequeueInputBuffer].put(aJMediaCodecFrame.data);
            this.mMediaCodec.queueInputBuffer(dequeueInputBuffer, 0, aJMediaCodecFrame.size, aJMediaCodecFrame.pts, 0);
            return 0;
        } catch (Exception e2) {
            Log.e(TAG, "write meet exception =" + e2);
            return -1;
        }
    }

    public int read(AJMediaCodecFrame aJMediaCodecFrame, long j) {
        while (true) {
            try {
                int dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
                if (dequeueOutputBuffer >= 0) {
                    aJMediaCodecFrame.data = this.mOutputBuffers[dequeueOutputBuffer];
                    aJMediaCodecFrame.pts = this.mBufferInfo.presentationTimeUs;
                    aJMediaCodecFrame.index = dequeueOutputBuffer;
                    aJMediaCodecFrame.size = this.mBufferInfo.size;
                    aJMediaCodecFrame.flags = this.mBufferInfo.flags;
                    return 0;
                }
                if (dequeueOutputBuffer != -3) {
                    if (dequeueOutputBuffer != -2) {
                        if (dequeueOutputBuffer != -1) {
                            Log.e(TAG, "error, idx = " + dequeueOutputBuffer);
                        }
                        return -1;
                    }
                    Log.i(TAG, "INFO_OUTPUT_FORMAT_CHANGED");
                    try {
                        this.mOutputMediaFormat = this.mMediaCodec.getOutputFormat();
                        if (this.mOutputBuffers == null) {
                            try {
                                this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                            } catch (Exception e2) {
                                Log.i(TAG, "getOutputBuffers e = " + e2);
                                return handleCodecException(e2);
                            }
                        }
                        return dequeueOutputBuffer;
                    } catch (Exception e3) {
                        Log.i(TAG, "getOutputFormat e =" + e3);
                        return handleCodecException(e3);
                    }
                }
                Log.i(TAG, "INFO_OUTPUT_BUFFERS_CHANGED");
                try {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                } catch (Exception e4) {
                    Log.i(TAG, "getOutputBuffers e = " + e4);
                    return handleCodecException(e4);
                }
            } catch (Exception e5) {
                Log.i(TAG, "dequeueOutputBuffer e :" + e5);
                return handleCodecException(e5);
            }
        }
    }

    public void flush() {
        Log.i(TAG, "flush");
        try {
            this.mMediaCodec.flush();
            if (this.mMcMode == 1) {
                synchronized (mAsyncLock) {
                    this.mPendingFlushCount++;
                    this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (AJMediaCodec.this.mMediaCodec != null) {
                                    AJMediaCodec aJMediaCodec = AJMediaCodec.this;
                                    final MediaCodec mediaCodec = aJMediaCodec.mMediaCodec;
                                    mediaCodec.getClass();
                                    AJMediaCodec.access$900(aJMediaCodec, new Runnable() { // from class: com.ss.ttm.player.-$$Lambda$eDpY_fTfY9aVkUSlR57RZPPXgr0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            mediaCodec.start();
                                        }
                                    });
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception unused) {
        }
        Log.i(TAG, "flush done");
    }

    public int releaseBuffer(int i, boolean z, long j) {
        if (Util.SDK_INT >= 21 && z) {
            return renderOutputBufferV21(i, j);
        }
        try {
            this.mMediaCodec.releaseOutputBuffer(i, z);
            return 0;
        } catch (Exception e2) {
            return handleCodecException(e2);
        }
    }

    public int getFormatWidth() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                if (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) {
                    return (this.mOutputMediaFormat.getInteger(KEY_CROP_RIGHT) - this.mOutputMediaFormat.getInteger(KEY_CROP_LEFT)) + 1;
                }
                return this.mOutputMediaFormat.getInteger("width");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getFormatHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                if (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) {
                    return (this.mOutputMediaFormat.getInteger(KEY_CROP_BOTTOM) - this.mOutputMediaFormat.getInteger(KEY_CROP_TOP)) + 1;
                }
                return this.mOutputMediaFormat.getInteger("height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getStride() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("stride");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getSliceHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("slice-height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getSampleRate() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getChannelCount() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getColorFormat() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-format");
                return (integer == 21 || integer == 2130706688 || integer == 2141391872) ? 3 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getColorTransfer() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-transfer");
                if (integer != 6) {
                    return integer != 7 ? 0 : 18;
                }
                return 16;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int getOSVerion() {
        return Util.SDK_INT;
    }

    public void speedEnhance(float f2) {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23 || f2 <= 30.0f) {
            return;
        }
        Log.i(TAG, "rate " + f2);
        Bundle bundle = new Bundle();
        bundle.putFloat("operating-rate", f2);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e2) {
            Log.w(TAG, "setParameters failed ret = " + e2);
        }
    }

    public void decodeFRC(int i) {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23) {
            return;
        }
        Log.i(TAG, "frc level = " + i);
        Bundle bundle = new Bundle();
        bundle.putInt("vivo.video-dec.dynamic-frc", i);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e2) {
            Log.w(TAG, "setParameters failed ret = " + e2);
        }
    }

    public String getBestCodecName(String str) {
        String[] supportedTypes;
        AJMediaCodecRank aJMediaCodecRank;
        if (Util.SDK_INT < 16) {
            Log.d(TAG, "API < 16");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("video/hevc") && mIsByteVC1Blocklist && mIsByteVC1BlocklistEnable > 0) {
            Log.w(TAG, "the device is hw decoder blocklist," + Util.HARDWARE);
            return null;
        }
        Log.i(TAG, "detect hardware codec by codecType = " + str);
        ArrayList arrayList = new ArrayList();
        synchronized (mCodecListLock) {
            boolean z = !mVideoHWDecoderCodecs.isEmpty();
            try {
                int size = z ? mVideoHWDecoderCodecs.size() : MediaCodecList.getCodecCount();
                for (int i = 0; i < size && (!z || arrayList.isEmpty()); i++) {
                    MediaCodecInfo codecInfoAt = z ? (MediaCodecInfo) ZeusTransformUtils.preCheckCast(mVideoHWDecoderCodecs.get(i), MediaCodecInfo.class, "com.byted.broadcast.lite") : MediaCodecList.getCodecInfoAt(i);
                    String name = codecInfoAt.getName();
                    Log.d(TAG, "found codec name : " + name);
                    if (!codecInfoAt.isEncoder() && !name.startsWith("OMX.google") && !name.startsWith("c2.android") && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                        for (String str2 : supportedTypes) {
                            if (!TextUtils.isEmpty(str2)) {
                                if (!z && str2.startsWith("video/")) {
                                    mVideoHWDecoderCodecs.add(codecInfoAt);
                                }
                                if (str2.equalsIgnoreCase(str)) {
                                    Log.d(TAG, "codec types : " + str2);
                                    if ((name.startsWith("OMX.") || name.startsWith("c2.")) && !name.startsWith("OMX.pv") && !name.startsWith("OMX.ittiam") && !name.contains("ffmpeg") && !name.contains("avcodec") && !name.contains("secure") && ((!name.startsWith("OMX.MTK.") || Util.SDK_INT >= 18) && !codecNeedsFlushWorkaround(name) && (aJMediaCodecRank = AJMediaCodecRank.setupRank(codecInfoAt, str)) != null)) {
                                        Log.i(TAG, "codec : " + aJMediaCodecRank.mMediaCodecInfo.getName() + ",  rank : " + aJMediaCodecRank.mRank);
                                        if (aJMediaCodecRank.mRank == 40 && Util.SDK_INT < 21) {
                                            Log.w(TAG, "skip vendor mediacodec api impl ambiguous");
                                        } else if (aJMediaCodecRank.mRank == 20) {
                                            Log.w(TAG, "skip vendor software codec");
                                        } else {
                                            arrayList.add(aJMediaCodecRank);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                AJMediaCodecRank aJMediaCodecRank2 = (AJMediaCodecRank) ZeusTransformUtils.preCheckCast(arrayList.get(0), AJMediaCodecRank.class, "com.byted.broadcast.lite");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AJMediaCodecRank aJMediaCodecRank3 = (AJMediaCodecRank) ZeusTransformUtils.preCheckCast(it.next(), AJMediaCodecRank.class, "com.byted.broadcast.lite");
                    if (aJMediaCodecRank3.mRank > aJMediaCodecRank2.mRank) {
                        aJMediaCodecRank2 = aJMediaCodecRank3;
                    }
                }
                return aJMediaCodecRank2.mMediaCodecInfo.getName();
            } catch (Exception unused) {
                Log.w(TAG, "mediaserver died");
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:11:0x008f, B:12:0x001c, B:15:0x0022, B:27:0x0063, B:36:0x008d, B:37:0x0074, B:40:0x007e, B:43:0x0061, B:44:0x003b, B:47:0x0045, B:50:0x004f, B:53:0x0091), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean codecNeedsSetOutputSurfaceWorkaround() {
        /*
            java.lang.Class<com.ss.ttm.player.AJMediaCodec> r0 = com.ss.ttm.player.AJMediaCodec.class
            monitor-enter(r0)
            boolean r1 = com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L91
            int r1 = com.ss.ttm.utils.Util.SDK_INT     // Catch: java.lang.Throwable -> L95
            r2 = 27
            r3 = 1
            if (r1 > r2) goto L1c
            java.lang.String r1 = "dangal"
            java.lang.String r4 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L95
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L1c
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L95
            goto L8f
        L1c:
            int r1 = com.ss.ttm.utils.Util.SDK_INT     // Catch: java.lang.Throwable -> L95
            if (r1 < r2) goto L22
            goto L8f
        L22:
            java.lang.String r1 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L95
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L95
            r4 = 99329(0x18401, float:1.3919E-40)
            r5 = 0
            r6 = 2
            r7 = -1
            if (r2 == r4) goto L4f
            r4 = 3351335(0x332327, float:4.69622E-39)
            if (r2 == r4) goto L45
            r4 = 1865889110(0x6f373556, float:5.6700236E28)
            if (r2 == r4) goto L3b
            goto L59
        L3b:
            java.lang.String r2 = "santoni"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L59
            r1 = 2
            goto L5a
        L45:
            java.lang.String r2 = "mido"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L59
            r1 = 1
            goto L5a
        L4f:
            java.lang.String r2 = "deb"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L59
            r1 = 0
            goto L5a
        L59:
            r1 = -1
        L5a:
            if (r1 == 0) goto L61
            if (r1 == r3) goto L61
            if (r1 == r6) goto L61
            goto L63
        L61:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L95
        L63:
            java.lang.String r1 = com.ss.ttm.utils.Util.MODEL     // Catch: java.lang.Throwable -> L95
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L95
            r4 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r2 == r4) goto L7e
            r4 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r2 == r4) goto L74
            goto L87
        L74:
            java.lang.String r2 = "AFTN"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L87
            r5 = 1
            goto L88
        L7e:
            java.lang.String r2 = "AFTA"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L87
            goto L88
        L87:
            r5 = -1
        L88:
            if (r5 == 0) goto L8d
            if (r5 == r3) goto L8d
            goto L8f
        L8d:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L95
        L8f:
            com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L95
        L91:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            boolean r0 = com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround
            return r0
        L95:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.codecNeedsSetOutputSurfaceWorkaround():boolean");
    }

    private int setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) {
        try {
            mediaCodec.setOutputSurface(surface);
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            Log.w(TAG, "setoutputsurface failed = " + e2);
            return -1;
        }
    }

    public static int ceilDivide(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    private static int getMaxInputSize(String str, int i, int i2) {
        int i3;
        int i4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        if (!str.equals("video/3gpp") && !str.equals("video/mp4v-es")) {
            if (str.equals("video/avc")) {
                if ("BRAVIA 4K 2015".equals(Util.MODEL)) {
                    return -1;
                }
                i3 = ceilDivide(i, 16) * ceilDivide(i2, 16) * 16 * 16;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            }
            if (!str.equals("video/x-vnd.on2.vp8")) {
                if (!str.equals("video/hevc") && !str.equals("video/x-vnd.on2.vp9")) {
                    return -1;
                }
                i3 = i * i2;
                i4 = 4;
                return (i3 * 3) / (i4 * 2);
            }
        }
        i3 = i * i2;
        i4 = 2;
        return (i3 * 3) / (i4 * 2);
    }

    private static boolean codecNeedsFlushWorkaround(String str) {
        return Util.SDK_INT < 18 || (Util.SDK_INT == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (Util.SDK_INT == 19 && Util.MODEL.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    public void setEnableVC1BlockList(int i) {
        mIsByteVC1BlocklistEnable = i;
    }
}
