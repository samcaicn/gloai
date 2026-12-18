package net.ossrs.yasea;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import glide.w_.a.m.a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SrsEncoder {
    public static final String ACODEC = "audio/mp4a-latm";
    private static final String TAG = "SrsEncoder";
    public static final String VCODEC = "video/avc";
    public static final int VFPS = 24;
    public static final int VGOP = 48;
    public static int vBitrate = 4096000;
    public static int vOutHeight = 640;
    public static int vOutWidth = 360;
    public static int vPrevHeight = 360;
    public static int vPrevWidth = 640;
    public static String x264Preset = "veryfast";
    private boolean isSendPsp;
    public IEncoderCallback mEncodeCallback;
    private long mPausetime;
    private long mPresentTimeUs;
    private long time;
    private MediaCodec vencoder;
    private MediaCodecInfo vmci;
    private boolean useSoftEncoder = false;
    private boolean canSoftEncode = false;
    private int mVideoColorFormat = chooseVideoEncoder();

    static {
        System.loadLibrary("yuv");
        System.loadLibrary("enc");
    }

    private native byte[] ARGBToI420(int[] iArr, int i2, int i3, boolean z, int i4);

    private native byte[] ARGBToI420Scaled(int[] iArr, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8);

    private native byte[] ARGBToNV12(int[] iArr, int i2, int i3, boolean z, int i4);

    private native byte[] ARGBToNV12Scaled(int[] iArr, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8);

    private native byte[] NV21ToI420Scaled(byte[] bArr, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8);

    private native byte[] NV21ToNV12Scaled(byte[] bArr, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8);

    private native int RGBASoftEncode(byte[] bArr, int i2, int i3, boolean z, int i4, long j2);

    private native byte[] RGBAToI420(byte[] bArr, int i2, int i3, boolean z, int i4);

    private native byte[] RGBAToNV12(byte[] bArr, int i2, int i3, boolean z, int i4);

    private MediaCodecInfo chooseVideoEncoder(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < codecCount; i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                for (int i3 = 0; i3 < supportedTypes.length; i3++) {
                    if (supportedTypes[i3].equalsIgnoreCase(VCODEC)) {
                        Log.i(TAG, String.format("vencoder %s types: %s", codecInfoAt.getName(), supportedTypes[i3]));
                        if (str == null || codecInfoAt.getName().contains(str)) {
                            return codecInfoAt;
                        }
                    }
                }
            }
        }
        return null;
    }

    private native void closeSoftEncoder();

    private byte[] hwRgbaFrame(byte[] bArr, int i2, int i3, int i4) {
        int i5 = this.mVideoColorFormat;
        if (i5 == 19) {
            return RGBAToI420(bArr, i2, i3, true, i4);
        }
        if (i5 == 21) {
            return RGBAToNV12(bArr, i2, i3, true, i4);
        }
        throw new IllegalStateException("Unsupported color format!");
    }

    private void onSoftEncodedData(byte[] bArr, long j2, boolean z) {
        IEncoderCallback iEncoderCallback = this.mEncodeCallback;
        if (iEncoderCallback != null) {
            iEncoderCallback.onEncodeCallback(bArr);
        }
    }

    private native boolean openSoftEncoder();

    private native void setEncoderBitrate(int i2);

    private native void setEncoderFps(int i2);

    private native void setEncoderGop(int i2);

    private native void setEncoderPreset(String str);

    private native void setEncoderResolution(int i2, int i3);

    private void swRgbaFrame(byte[] bArr, int i2, int i3, int i4, long j2) {
        RGBASoftEncode(bArr, i2, i3, true, i4, j2);
    }

    public boolean canHardEncode() {
        return this.vencoder != null;
    }

    public boolean canSoftEncode() {
        return this.canSoftEncode;
    }

    public boolean isEnabled() {
        return canHardEncode() || canSoftEncode();
    }

    public boolean isSoftEncoder() {
        return this.useSoftEncoder;
    }

    public void onEncodeData(byte[] bArr, long j2) {
        try {
            int dequeueInputBuffer = this.vencoder.dequeueInputBuffer(-1L);
            if (dequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.vencoder.getInputBuffer(dequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(bArr, 0, bArr.length);
                this.vencoder.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, j2, 0);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.vencoder.dequeueOutputBuffer(bufferInfo, 0L);
            while (dequeueOutputBuffer >= 0) {
                if (!this.isSendPsp) {
                    try {
                        MediaFormat outputFormat = this.vencoder.getOutputFormat();
                        ByteBuffer byteBuffer = outputFormat.getByteBuffer("csd-0");
                        ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-1");
                        byte[] bArr2 = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr2, 0, byteBuffer.remaining());
                        byte[] bArr3 = new byte[byteBuffer2.remaining()];
                        byteBuffer2.get(bArr3, 0, byteBuffer2.remaining());
                        Vector<byte[]> vector = new Vector<>();
                        vector.add(bArr2);
                        vector.add(bArr3);
                        IEncoderCallback iEncoderCallback = this.mEncodeCallback;
                        if (iEncoderCallback != null) {
                            iEncoderCallback.onEncodeSpsAndPpsCallback(vector);
                            this.isSendPsp = true;
                            Log.d("H264", "已发送SPS/PPS配置数据");
                        }
                    } catch (Exception e) {
                        Log.e("H264", "获取SPS/PPS失败", e);
                    }
                }
                ByteBuffer outputBuffer = this.vencoder.getOutputBuffer(dequeueOutputBuffer);
                int remaining = outputBuffer.remaining();
                byte[] bArr4 = new byte[remaining];
                outputBuffer.get(bArr4, 0, remaining);
                IEncoderCallback iEncoderCallback2 = this.mEncodeCallback;
                if (iEncoderCallback2 != null) {
                    iEncoderCallback2.onEncodeCallback(bArr4);
                }
                this.vencoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                dequeueOutputBuffer = this.vencoder.dequeueOutputBuffer(bufferInfo, 0L);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void onGetRgbaFrame(byte[] bArr, int i2, int i3, int i4) {
        long nanoTime = (System.nanoTime() / 1000) - this.mPresentTimeUs;
        if (this.useSoftEncoder) {
            this.time = System.currentTimeMillis();
            swRgbaFrame(bArr, i2, i3, i4, nanoTime);
            return;
        }
        this.time = System.currentTimeMillis();
        byte[] hwRgbaFrame = hwRgbaFrame(bArr, i2, i3, i4);
        if (hwRgbaFrame != null) {
            onEncodeData(hwRgbaFrame, nanoTime);
        } else {
            a.a("libyuv failure");
        }
    }

    public void onNv21ToNv12(byte[] bArr, int i2, int i3, int i4) {
        long nanoTime = (System.nanoTime() / 1000) - this.mPresentTimeUs;
        byte[] NV21ToNV12Scaled = NV21ToNV12Scaled(bArr, i2, i3, false, i4, 0, 0, i2, i3);
        if (NV21ToNV12Scaled != null) {
            onEncodeData(NV21ToNV12Scaled, nanoTime);
        } else {
            a.a("libyuv failure");
        }
    }

    public void pause() {
        this.mPausetime = System.nanoTime() / 1000;
    }

    public void resume() {
        this.mPresentTimeUs += (System.nanoTime() / 1000) - this.mPausetime;
        this.mPausetime = 0L;
    }

    public void setEncodeCallback(IEncoderCallback iEncoderCallback) {
        this.mEncodeCallback = iEncoderCallback;
    }

    public void setPreviewResolution(int i2, int i3) {
        vPrevWidth = i2;
        vPrevHeight = i3;
        vOutWidth = Math.min(i2, i3);
        vOutHeight = Math.max(vPrevWidth, vPrevHeight);
    }

    public void setSendPsp(boolean z) {
        this.isSendPsp = z;
    }

    public boolean start() {
        this.mPresentTimeUs = System.nanoTime() / 1000;
        if (!this.useSoftEncoder && (vOutWidth % 32 != 0 || vOutHeight % 32 != 0)) {
            this.vmci.getName().contains("MTK");
        }
        setEncoderResolution(vOutWidth, vOutHeight);
        setEncoderFps(24);
        setEncoderGop(48);
        setEncoderBitrate(vBitrate);
        setEncoderPreset(x264Preset);
        if (this.useSoftEncoder) {
            boolean openSoftEncoder = openSoftEncoder();
            this.canSoftEncode = openSoftEncoder;
            if (!openSoftEncoder) {
                return false;
            }
        }
        try {
            this.vencoder = MediaCodec.createByCodecName(this.vmci.getName());
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(VCODEC, vOutWidth, vOutHeight);
            createVideoFormat.setInteger("color-format", this.mVideoColorFormat);
            createVideoFormat.setInteger("max-input-size", 0);
            createVideoFormat.setInteger("bitrate-mode", 2);
            vBitrate = 6144000;
            createVideoFormat.setInteger("bitrate", 6144000);
            createVideoFormat.setInteger("frame-rate", 24);
            createVideoFormat.setInteger("i-frame-interval", 1);
            this.vencoder.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.vencoder.start();
            return true;
        } catch (IOException e) {
            Log.e(TAG, "create vencoder failed.");
            e.printStackTrace();
            return false;
        }
    }

    public void stop() {
        if (this.useSoftEncoder) {
            closeSoftEncoder();
            this.canSoftEncode = false;
        }
        if (this.vencoder != null) {
            Log.i(TAG, "stop vencoder");
            try {
                this.vencoder.stop();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            this.vencoder.release();
            this.vencoder = null;
        }
    }

    public void switchToHardEncoder() {
        this.useSoftEncoder = false;
    }

    public void switchToSoftEncoder() {
        this.useSoftEncoder = true;
    }

    private int chooseVideoEncoder() {
        MediaCodecInfo chooseVideoEncoder = chooseVideoEncoder(null);
        this.vmci = chooseVideoEncoder;
        MediaCodecInfo.CodecCapabilities capabilitiesForType = chooseVideoEncoder.getCapabilitiesForType(VCODEC);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = capabilitiesForType.colorFormats;
            if (i2 >= iArr.length) {
                break;
            }
            int i4 = iArr[i2];
            Log.i(TAG, String.format("vencoder %s supports color fomart 0x%x(%d)", this.vmci.getName(), Integer.valueOf(i4), Integer.valueOf(i4)));
            if (i4 >= 19 && i4 <= 21 && i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        int i5 = 0;
        while (true) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
            if (i5 >= codecProfileLevelArr.length) {
                Log.i(TAG, String.format("vencoder %s choose color format 0x%x(%d)", this.vmci.getName(), Integer.valueOf(i3), Integer.valueOf(i3)));
                return i3;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i5];
            Log.i(TAG, String.format("vencoder %s support profile %d, level %d", this.vmci.getName(), Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level)));
            i5++;
        }
    }
}
