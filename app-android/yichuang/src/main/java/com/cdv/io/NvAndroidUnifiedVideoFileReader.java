package com.cdv.io;

import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidUnifiedVideoFileReader {
    private static final String TAG = "NvAndroidUnifiedVideoFileReader";
    private static final boolean m_verbose = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class MediaCodecCapabilityEntry {
        public String codecName;
        public int[] colorFormats;
        public String mimeType;
        public int[] profiles;
        public boolean supportLowLatency = false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class SurfaceTextureRemodel extends SurfaceTexture {
        public SurfaceTextureRemodel(int i, boolean z) {
            super(i, z);
        }

        public SurfaceTextureRemodel(boolean z) {
            super(z);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class VideoSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener {
        private long m_id;
        private Surface m_surface;
        private SurfaceTexture m_surfaceTexture;

        public VideoSurfaceTexture(long j, SurfaceTexture surfaceTexture, Surface surface) {
            this.m_id = 0L;
            this.m_id = j;
            this.m_surfaceTexture = surfaceTexture;
            this.m_surface = surface;
        }

        public boolean attachToGLContext(int i) {
            try {
                this.m_surfaceTexture.attachToGLContext(i);
                return true;
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
                return false;
            }
        }

        public void detachFromGLContext() {
            try {
                this.m_surfaceTexture.detachFromGLContext();
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }

        public Surface getSurface() {
            return this.m_surface;
        }

        public SurfaceTexture getSurfaceTexture() {
            return this.m_surfaceTexture;
        }

        public long getTimestamp() {
            try {
                return this.m_surfaceTexture.getTimestamp();
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
                return 0L;
            }
        }

        public void getTransformMatrix(float[] fArr) {
            try {
                this.m_surfaceTexture.getTransformMatrix(fArr);
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            NvAndroidUnifiedVideoFileReader.notifySurfaceTextureFrameAvailable(this.m_id);
        }

        public void release() {
            Surface surface = this.m_surface;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }

        public void releaseTexImage() {
            try {
                this.m_surfaceTexture.releaseTexImage();
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }

        public void updateTexImage() {
            try {
                this.m_surfaceTexture.updateTexImage();
            } catch (Exception e2) {
                Log.e(NvAndroidUnifiedVideoFileReader.TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }
    }

    public static MediaCodecCapabilityEntry[] collectMediaCodecCapabilities(boolean z) {
        try {
            ArrayList arrayList = new ArrayList();
            int codecCount = MediaCodecList.getCodecCount();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt.isEncoder() == (!z)) {
                    String name = codecInfoAt.getName();
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        if (!str.startsWith("audio/") || name.startsWith("OMX.")) {
                            MediaCodecCapabilityEntry mediaCodecCapabilityEntry = new MediaCodecCapabilityEntry();
                            mediaCodecCapabilityEntry.codecName = name;
                            mediaCodecCapabilityEntry.mimeType = str;
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                            if (codecProfileLevelArr != null) {
                                mediaCodecCapabilityEntry.profiles = new int[codecProfileLevelArr.length];
                                for (int i2 = 0; i2 < codecProfileLevelArr.length; i2++) {
                                    mediaCodecCapabilityEntry.profiles[i2] = codecProfileLevelArr[i2].profile;
                                }
                            }
                            mediaCodecCapabilityEntry.colorFormats = capabilitiesForType.colorFormats;
                            if (Build.VERSION.SDK_INT >= 30) {
                                mediaCodecCapabilityEntry.supportLowLatency = capabilitiesForType.isFeatureSupported("low-latency");
                            }
                            arrayList.add(mediaCodecCapabilityEntry);
                        }
                    }
                }
            }
            return (MediaCodecCapabilityEntry[]) arrayList.toArray(new MediaCodecCapabilityEntry[arrayList.size()]);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return null;
        }
    }

    public static VideoSurfaceTexture createVideoSurfaceTexture(long j, int i, boolean z, Handler handler) {
        Surface surface;
        VideoSurfaceTexture videoSurfaceTexture;
        SurfaceTextureRemodel surfaceTextureRemodel;
        try {
            surfaceTextureRemodel = i > 0 ? new SurfaceTextureRemodel(i, z) : Build.VERSION.SDK_INT >= 26 ? new SurfaceTextureRemodel(z) : new SurfaceTextureRemodel(i, z);
            try {
                surface = new Surface(surfaceTextureRemodel);
                try {
                    videoSurfaceTexture = new VideoSurfaceTexture(j, surfaceTextureRemodel, surface);
                } catch (Exception e2) {
                    e = e2;
                    videoSurfaceTexture = null;
                }
            } catch (Exception e3) {
                e = e3;
                surface = null;
                videoSurfaceTexture = null;
            }
            try {
                surfaceTextureRemodel.setOnFrameAvailableListener(videoSurfaceTexture, handler);
                return videoSurfaceTexture;
            } catch (Exception e4) {
                e = e4;
                Log.e(TAG, BuildConfig.FLAVOR + e.getMessage());
                if (videoSurfaceTexture == null) {
                    if (surface != null) {
                        surface.release();
                    }
                    if (surfaceTextureRemodel != null) {
                        surfaceTextureRemodel.release();
                    }
                } else {
                    videoSurfaceTexture.release();
                }
                return null;
            }
        } catch (Exception e5) {
            e = e5;
            surface = null;
            videoSurfaceTexture = null;
            surfaceTextureRemodel = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifySurfaceTextureFrameAvailable(long j);
}
