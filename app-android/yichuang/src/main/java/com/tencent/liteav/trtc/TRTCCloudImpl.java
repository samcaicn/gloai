package com.tencent.liteav.trtc;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.audio.TXAudioEffectManagerImpl;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.TimeUtil;
import com.tencent.liteav.base.util.f;
import com.tencent.liteav.beauty.TXBeautyManager;
import com.tencent.liteav.beauty.TXBeautyManagerImpl;
import com.tencent.liteav.device.TXDeviceManager;
import com.tencent.liteav.device.TXDeviceManagerImpl;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class TRTCCloudImpl extends TRTCCloud implements TXAudioEffectManager.TXMusicPlayObserver {
    private static boolean a;
    private static TRTCCloudImpl b;
    private Context c;
    private TRTCCloudListener d;

    @NonNull
    private TrtcCloudJni e;
    private TRTCCloud.BGMNotify f;

    @NonNull
    private TXAudioEffectManagerImpl g;

    @NonNull
    private TXDeviceManagerImpl h;

    @NonNull
    private TXBeautyManager i;
    private int j;
    private ArrayList<TRTCCloudImpl> k = new ArrayList<>();

    private TRTCCloudImpl(Context context) {
        b(context);
        this.c = context;
        a(context, 0L);
    }

    private static void b(@NonNull Context context) {
        synchronized (TRTCCloudImpl.class) {
            if (!a) {
                ContextUtils.initApplicationContext(context.getApplicationContext());
                ContextUtils.setDataDirectorySuffix("liteav");
                TrtcCloudJni.init(0);
                a = true;
            }
        }
    }

    public static TRTCCloud createInstance(Context context) {
        return new TRTCCloudImpl(context);
    }

    public static void destroyInstance(TRTCCloud tRTCCloud) {
        if (tRTCCloud instanceof TRTCCloudImpl) {
            ((TRTCCloudImpl) tRTCCloud).e.destroy();
        } else {
            LiteavLog.w("TRTCCloudImpl", "destroyInstance trtcCloud=".concat(String.valueOf(tRTCCloud)));
        }
    }

    public void ConnectOtherRoom(String str) {
        this.e.connectOtherRoom(str);
    }

    public void DisconnectOtherRoom() {
        this.e.disconnectOtherRoom();
    }

    public void callExperimentalAPI(String str) {
        this.e.callExperimentalAPI(str);
    }

    public int checkAudioCapabilitySupport(int i) {
        return (i == 2 && this.h.isLowLatencyEarMonitorSupported()) ? 1 : 0;
    }

    public TRTCCloud createSubCloud() {
        TRTCCloudImpl tRTCCloudImpl;
        synchronized (TRTCCloudImpl.class) {
            tRTCCloudImpl = new TRTCCloudImpl(ContextUtils.getApplicationContext(), this.e.getTrtcCloudJni());
            this.k.add(tRTCCloudImpl);
        }
        return tRTCCloudImpl;
    }

    public void destroySubCloud(TRTCCloud tRTCCloud) {
        synchronized (TRTCCloudImpl.class) {
            if (tRTCCloud instanceof TRTCCloudImpl) {
                LiteavLog.i("TRTCCloudImpl", "destructor destroySubCloud");
                ((TRTCCloudImpl) tRTCCloud).e.destroy();
                this.k.remove(tRTCCloud);
            }
        }
    }

    public void enable3DSpatialAudioEffect(boolean z) {
        this.e.enable3DSpatialAudioEffect(z);
    }

    public void enableAudioEarMonitoring(boolean z) {
        this.g.enableVoiceEarMonitor(z);
    }

    public void enableAudioVolumeEvaluation(int i, boolean z) {
        this.e.enableAudioVolumeEvaluation(i, z);
    }

    public void enableCustomAudioCapture(boolean z) {
        this.e.enableCustomAudioCapture(z);
    }

    public void enableCustomAudioRendering(boolean z) {
        this.e.enableCustomAudioRendering(z);
    }

    public void enableCustomVideoCapture(int i, boolean z) {
        this.e.enableCustomVideoCapture(i, z);
    }

    public int enableEncSmallVideoStream(boolean z, TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
        return this.e.enableEncSmallVideoStream(z, tRTCVideoEncParam);
    }

    public void enableMixExternalAudioFrame(boolean z, boolean z2) {
        this.e.enableMixExternalAudioFrame(z, z2);
    }

    public boolean enableTorch(boolean z) {
        return this.h.enableCameraTorch(z);
    }

    public void enterRoom(TRTCCloudDef.TRTCParams tRTCParams, int i) {
        this.e.enterRoom(tRTCParams, i);
    }

    public void exitRoom() {
        this.e.exitRoom();
        try {
            File file = new File(b());
            if (file.exists() && file.isDirectory() && f.a(file, 5) > 52428800) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (Exception e) {
            LiteavLog.w("TRTCCloudImpl", "clearCache error " + e.toString());
        }
    }

    public long generateCustomPTS() {
        return TimeUtil.a();
    }

    public int getAudioCaptureVolume() {
        return this.e.getAudioCaptureVolume();
    }

    public TXAudioEffectManager getAudioEffectManager() {
        return this.g;
    }

    public int getAudioPlayoutVolume() {
        return this.e.getAudioPlayoutVolume();
    }

    public int getBGMDuration(String str) {
        return (int) this.g.getMusicDurationInMS(str);
    }

    public TXBeautyManager getBeautyManager() {
        return this.i;
    }

    public void getCustomAudioRenderingFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        this.e.getCustomAudioRenderingFrame(tRTCAudioFrame);
    }

    public TXDeviceManager getDeviceManager() {
        return this.h;
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        return this.h.isCameraAutoFocusFaceModeSupported();
    }

    public boolean isCameraFocusPositionInPreviewSupported() {
        return this.h.isCameraFocusPositionInPreviewSupported();
    }

    public boolean isCameraTorchSupported() {
        return this.h.isCameraTorchSupported();
    }

    public boolean isCameraZoomSupported() {
        return this.h.isCameraZoomSupported();
    }

    public int mixExternalAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        return this.e.mixExternalAudioFrame(tRTCAudioFrame);
    }

    public void muteAllRemoteAudio(boolean z) {
        this.e.muteAllRemoteAudio(z);
    }

    public void muteAllRemoteVideoStreams(boolean z) {
        this.e.muteAllRemoteVideoStreams(z);
    }

    public void muteLocalAudio(boolean z) {
        this.e.muteLocalAudio(z);
    }

    public void muteLocalVideo(int i, boolean z) {
        this.e.muteLocalVideo(i, z);
    }

    public void muteRemoteAudio(String str, boolean z) {
        this.e.muteRemoteAudio(str, z);
    }

    public void muteRemoteVideoStream(String str, int i, boolean z) {
        this.e.muteRemoteVideoStream(str, i, z);
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onComplete(int i, int i2) {
        TRTCCloud.BGMNotify bGMNotify = this.f;
        if (bGMNotify != null) {
            bGMNotify.onBGMComplete(i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onPlayProgress(int i, long j, long j2) {
        TRTCCloud.BGMNotify bGMNotify = this.f;
        if (bGMNotify != null) {
            bGMNotify.onBGMProgress(j, j2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onStart(int i, int i2) {
        TRTCCloud.BGMNotify bGMNotify = this.f;
        if (bGMNotify != null) {
            bGMNotify.onBGMStart(i2);
        }
    }

    public void pauseAudioEffect(int i) {
        this.g.pauseAudioEffect(i);
    }

    public void pauseBGM() {
        this.g.pausePlayMusic(Integer.MAX_VALUE);
    }

    public void pauseScreenCapture() {
        this.e.pauseScreenCapture(this.j);
    }

    public void playAudioEffect(TRTCCloudDef.TRTCAudioEffectParam tRTCAudioEffectParam) {
        if (tRTCAudioEffectParam == null) {
            return;
        }
        final int i = tRTCAudioEffectParam.effectId;
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(i, b(tRTCAudioEffectParam.path));
        audioMusicParam.publish = tRTCAudioEffectParam.publish;
        audioMusicParam.loopCount = tRTCAudioEffectParam.loopCount;
        audioMusicParam.isShortFile = true;
        this.g.playAudioEffect(audioMusicParam);
        this.g.setEffectObserver(i, new TXAudioEffectManager.TXMusicPlayObserver() { // from class: com.tencent.liteav.trtc.TRTCCloudImpl.1
            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public final void onComplete(int i2, int i3) {
                TRTCCloudListener tRTCCloudListener = TRTCCloudImpl.this.d;
                if (tRTCCloudListener != null) {
                    tRTCCloudListener.onAudioEffectFinished(i, i3);
                }
            }

            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public final void onPlayProgress(int i2, long j, long j2) {
            }

            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public final void onStart(int i2, int i3) {
                TRTCCloudListener tRTCCloudListener = TRTCCloudImpl.this.d;
                if (tRTCCloudListener == null || i3 >= 0) {
                    return;
                }
                tRTCCloudListener.onAudioEffectFinished(i, i3);
            }
        });
    }

    public void playBGM(String str, TRTCCloud.BGMNotify bGMNotify) {
        this.f = bGMNotify;
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(Integer.MAX_VALUE, str);
        audioMusicParam.publish = true;
        audioMusicParam.loopCount = 0;
        this.g.setMusicObserver(Integer.MAX_VALUE, this);
        this.g.startPlayMusic(audioMusicParam);
    }

    public void resumeAudioEffect(int i) {
        this.g.resumeAudioEffect(i);
    }

    public void resumeBGM() {
        this.g.resumePlayMusic(Integer.MAX_VALUE);
    }

    public void resumeScreenCapture() {
        this.e.resumeScreenCapture(this.j);
    }

    public void selectMotionTmpl(String str) {
        this.i.setMotionTmpl(str);
    }

    public void sendCustomAudioData(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        this.e.sendCustomAudioData(tRTCAudioFrame);
    }

    public boolean sendCustomCmdMsg(int i, byte[] bArr, boolean z, boolean z2) {
        if (bArr == null) {
            LiteavLog.w("TRTCCloudImpl", "custom msg data is null.");
            return false;
        }
        return this.e.sendCustomCmdMsg(i, bArr, z, z2);
    }

    public void sendCustomVideoData(int i, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        if (tRTCVideoFrame == null) {
            LiteavLog.w("TRTCCloudImpl", "sendCustomVideoData frame is null");
            return;
        }
        if (tRTCVideoFrame.bufferType == 2) {
            GLES20.glFinish();
        }
        this.e.sendCustomVideoData(i, tRTCVideoFrame);
    }

    public boolean sendSEIMsg(byte[] bArr, int i) {
        if (bArr != null && i != 0) {
            return this.e.sendSEIMsg(bArr, i);
        }
        LiteavLog.w("TRTCCloudImpl", "sei msg data is null or repeatCount is zero.");
        return false;
    }

    public void set3DSpatialReceivingRange(String str, int i) {
        this.e.set3DSpatialReceivingRange(str, i);
    }

    public void setAllAudioEffectsVolume(int i) {
        this.g.setAllAudioEffectsVolume(i);
    }

    public void setAudioCaptureVolume(int i) {
        this.e.setAudioCaptureVolume(i);
    }

    public void setAudioEffectVolume(int i, int i2) {
        this.g.setAudioEffectVolume(i, i2);
    }

    public void setAudioFrameListener(TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener) {
        this.e.setAudioFrameListener(tRTCAudioFrameListener);
    }

    public void setAudioPlayoutVolume(int i) {
        this.e.setAudioPlayoutVolume(i);
    }

    public void setAudioQuality(int i) {
        this.e.setAudioQuality(i);
    }

    public void setAudioRoute(int i) {
        this.h.setAudioRoute(TXDeviceManagerImpl.audioRouteFromInt(i));
    }

    public void setBGMPlayoutVolume(int i) {
        this.g.setMusicPlayoutVolume(Integer.MAX_VALUE, i);
    }

    public int setBGMPosition(int i) {
        this.g.seekMusicToPosInMS(Integer.MAX_VALUE, i);
        return 0;
    }

    public void setBGMPublishVolume(int i) {
        this.g.setMusicPublishVolume(Integer.MAX_VALUE, i);
    }

    public void setBGMVolume(int i) {
        this.g.setMusicPlayoutVolume(Integer.MAX_VALUE, i);
        this.g.setMusicPublishVolume(Integer.MAX_VALUE, i);
    }

    public void setBeautyStyle(int i, int i2, int i3, int i4) {
        this.i.setBeautyStyle(i);
        this.i.setBeautyLevel(i2);
        this.i.setWhitenessLevel(i3);
        this.i.setRuddyLevel(i4);
    }

    public int setCapturedRawAudioFrameCallbackFormat(TRTCCloudDef.TRTCAudioFrameCallbackFormat tRTCAudioFrameCallbackFormat) {
        return this.e.setCapturedRawAudioFrameCallbackFormat(tRTCAudioFrameCallbackFormat.sampleRate, tRTCAudioFrameCallbackFormat.channel, tRTCAudioFrameCallbackFormat.samplesPerCall, tRTCAudioFrameCallbackFormat.mode);
    }

    public void setChinLevel(int i) {
        this.i.setChinLevel(i);
    }

    public void setDebugViewMargin(String str, TRTCCloud.TRTCViewMargin tRTCViewMargin) {
    }

    public void setDefaultStreamRecvMode(boolean z, boolean z2) {
        this.e.setDefaultStreamRecvMode(z, z2);
    }

    public void setEyeScaleLevel(int i) {
        this.i.setEyeScaleLevel(i);
    }

    public void setFaceShortLevel(int i) {
        this.i.setFaceShortLevel(i);
    }

    public void setFaceSlimLevel(int i) {
        this.i.setFaceSlimLevel(i);
    }

    public void setFaceVLevel(int i) {
        this.i.setFaceVLevel(i);
    }

    public void setFilter(Bitmap bitmap) {
        this.i.setFilter(bitmap);
    }

    public void setFilterConcentration(float f) {
        this.i.setFilterStrength(f);
    }

    public void setFocusPosition(int i, int i2) {
        this.h.setCameraFocusPosition(i, i2);
    }

    public void setGSensorMode(int i) {
        this.e.setGSensorMode(0, i);
    }

    public boolean setGreenScreenFile(String str) {
        return false;
    }

    public void setListener(TRTCCloudListener tRTCCloudListener) {
        Log.d("TRTCCloudImpl", "setListener ".concat(String.valueOf(tRTCCloudListener)), new Object[0]);
        this.d = tRTCCloudListener;
        this.e.setListener(tRTCCloudListener);
    }

    public void setListenerHandler(Handler handler) {
        this.e.setListenerHandler(handler);
    }

    public int setLocalProcessedAudioFrameCallbackFormat(TRTCCloudDef.TRTCAudioFrameCallbackFormat tRTCAudioFrameCallbackFormat) {
        return this.e.setLocalProcessedAudioFrameCallbackFormat(tRTCAudioFrameCallbackFormat.sampleRate, tRTCAudioFrameCallbackFormat.channel, tRTCAudioFrameCallbackFormat.samplesPerCall, tRTCAudioFrameCallbackFormat.mode);
    }

    public void setLocalRenderParams(TRTCCloudDef.TRTCRenderParams tRTCRenderParams) {
        setLocalViewFillMode(tRTCRenderParams.fillMode);
        setLocalViewRotation(tRTCRenderParams.rotation);
        setLocalViewMirror(tRTCRenderParams.mirrorType);
    }

    public int setLocalVideoProcessListener(int i, int i2, TRTCCloudListener.TRTCVideoFrameListener tRTCVideoFrameListener) {
        return this.e.setLocalVideoProcessListener(0, i, i2, tRTCVideoFrameListener);
    }

    public int setLocalVideoRenderListener(int i, int i2, TRTCCloudListener.TRTCVideoRenderListener tRTCVideoRenderListener) {
        return this.e.setLocalVideoRenderListener(i, i2, tRTCVideoRenderListener);
    }

    public void setLocalViewFillMode(int i) {
        this.e.setLocalViewFillMode(i);
    }

    public void setLocalViewMirror(int i) {
        this.e.setLocalViewMirror(i);
    }

    public void setLocalViewRotation(int i) {
        this.e.setLocalViewRotation(b(i));
    }

    public void setMicVolumeOnMixing(int i) {
        this.g.setVoiceCaptureVolume(i);
    }

    public void setMixExternalAudioVolume(int i, int i2) {
        this.e.setMixExternalAudioVolume(i, i2);
    }

    public void setMixTranscodingConfig(TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig) {
        this.e.setMixTranscodingConfig(tRTCTranscodingConfig);
    }

    public int setMixedPlayAudioFrameCallbackFormat(TRTCCloudDef.TRTCAudioFrameCallbackFormat tRTCAudioFrameCallbackFormat) {
        return this.e.setMixedPlayAudioFrameCallbackFormat(tRTCAudioFrameCallbackFormat.sampleRate, tRTCAudioFrameCallbackFormat.channel, tRTCAudioFrameCallbackFormat.samplesPerCall, tRTCAudioFrameCallbackFormat.mode);
    }

    public void setMotionMute(boolean z) {
        this.i.setMotionMute(z);
    }

    public void setNetworkQosParam(TRTCCloudDef.TRTCNetworkQosParam tRTCNetworkQosParam) {
        this.e.setNetworkQosParam(tRTCNetworkQosParam);
    }

    public void setNoseSlimLevel(int i) {
        this.i.setNoseSlimLevel(i);
    }

    public int setPriorRemoteVideoStreamType(int i) {
        return this.e.setPriorRemoteVideoStreamType(i);
    }

    public void setRemoteAudioParallelParams(TRTCCloudDef.TRTCAudioParallelParams tRTCAudioParallelParams) {
        this.e.setRemoteAudioParallelParams(tRTCAudioParallelParams);
    }

    public void setRemoteAudioVolume(String str, int i) {
        this.e.setRemoteAudioVolume(str, i);
    }

    public void setRemoteRenderParams(String str, int i, TRTCCloudDef.TRTCRenderParams tRTCRenderParams) {
        this.e.setRemoteViewFillMode(str, i, tRTCRenderParams.fillMode);
        this.e.setRemoteViewRotation(str, i, b(tRTCRenderParams.rotation));
        this.e.setRemoteViewMirror(str, i, tRTCRenderParams.mirrorType);
    }

    public void setRemoteSubStreamViewFillMode(String str, int i) {
        this.e.setRemoteViewFillMode(str, 2, i);
    }

    public void setRemoteSubStreamViewRotation(String str, int i) {
        this.e.setRemoteViewRotation(str, 2, b(i));
    }

    public int setRemoteVideoRenderListener(String str, int i, int i2, TRTCCloudListener.TRTCVideoRenderListener tRTCVideoRenderListener) {
        return this.e.setRemoteVideoRenderListener(str, i, i2, tRTCVideoRenderListener);
    }

    public int setRemoteVideoStreamType(String str, int i) {
        return this.e.setRemoteVideoStreamType(str, i);
    }

    public void setRemoteViewFillMode(String str, int i) {
        this.e.setRemoteViewFillMode(str, 0, i);
    }

    public void setRemoteViewRotation(String str, int i) {
        this.e.setRemoteViewRotation(str, 0, b(i));
    }

    public void setReverbType(int i) {
        this.g.setVoiceReverbType(TXAudioEffectManagerImpl.voiceReverbTypeFromInt(i));
    }

    public void setSubStreamEncoderParam(TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
        this.e.setVideoEncoderParams(2, tRTCVideoEncParam);
    }

    public void setSystemVolumeType(int i) {
        this.h.setSystemVolumeType(TXDeviceManagerImpl.systemVolumeTypefromInt(i));
    }

    public void setVideoEncoderMirror(boolean z) {
        this.e.setVideoEncoderMirror(z);
    }

    public void setVideoEncoderParam(TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
        this.e.setVideoEncoderParams(0, tRTCVideoEncParam);
    }

    public void setVideoEncoderRotation(int i) {
        this.e.setVideoEncoderRotation(b(i));
    }

    public void setVideoMuteImage(Bitmap bitmap, int i) {
        this.e.setVideoMuteImage(0, bitmap, i);
    }

    public boolean setVoiceChangerType(int i) {
        this.g.setVoiceChangerType(TXAudioEffectManagerImpl.voiceChangerTypeFromInt(i));
        return true;
    }

    public void setWatermark(Bitmap bitmap, int i, float f, float f2, float f3) {
        this.e.setWatermark(bitmap, i, f, f2, f3);
    }

    public void setZoom(int i) {
        this.h.setCameraZoomRatio(i);
    }

    public void showDebugView(int i) {
        this.e.showDashboardManager(i);
    }

    public void snapshotVideo(String str, int i, TRTCCloudListener.TRTCSnapshotListener tRTCSnapshotListener) {
        this.e.snapshotVideo(str, i, tRTCSnapshotListener);
    }

    public int startAudioRecording(TRTCCloudDef.TRTCAudioRecordingParams tRTCAudioRecordingParams) {
        return this.e.startAudioRecording(tRTCAudioRecordingParams);
    }

    public void startLocalAudio(int i) {
        this.e.startLocalAudio(i);
    }

    public void startLocalPreview(boolean z, TXCloudVideoView tXCloudVideoView) {
        this.e.startLocalPreview(z, tXCloudVideoView);
    }

    public void startLocalRecording(TRTCCloudDef.TRTCLocalRecordingParams tRTCLocalRecordingParams) {
        this.e.startLocalRecording(tRTCLocalRecordingParams);
    }

    public void startPublishCDNStream(TRTCCloudDef.TRTCPublishCDNParam tRTCPublishCDNParam) {
        this.e.startPublishCDNStream(tRTCPublishCDNParam);
    }

    public void startPublishMediaStream(TRTCCloudDef.TRTCPublishTarget tRTCPublishTarget, TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam, TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
        this.e.startPublishMediaStream(tRTCPublishTarget, tRTCStreamEncoderParam, tRTCStreamMixingConfig);
    }

    public void startPublishing(String str, int i) {
        this.e.startPublishing(str, i);
    }

    public void startRemoteSubStreamView(String str, TXCloudVideoView tXCloudVideoView) {
        startRemoteView(str, 2, tXCloudVideoView);
    }

    public void startRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.e.startRemoteView(str, i, tXCloudVideoView);
    }

    public void startScreenCapture(int i, TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam, TRTCCloudDef.TRTCScreenShareParams tRTCScreenShareParams) {
        this.j = i;
        this.e.startScreenCapture(i, tRTCVideoEncParam, tRTCScreenShareParams);
    }

    public int startSpeedTest(TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams) {
        this.e.startSpeedTest(true, tRTCSpeedTestParams);
        return 0;
    }

    public void startSystemAudioLoopback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 29) {
            LiteavLog.e("TRTCCloudImpl", "current system don't support system audio loopback");
        } else {
            this.e.startSystemAudioLoopback();
        }
    }

    public void stopAllAudioEffects() {
        this.g.stopAllAudioEffects();
    }

    public void stopAllRemoteView() {
        this.e.stopAllRemoteView();
    }

    public void stopAudioEffect(int i) {
        this.g.stopAudioEffect(i);
    }

    public void stopAudioRecording() {
        this.e.stopAudioRecording();
    }

    public void stopBGM() {
        this.g.stopPlayMusic(Integer.MAX_VALUE);
        this.g.setMusicObserver(Integer.MAX_VALUE, null);
    }

    public void stopLocalAudio() {
        this.e.stopLocalAudio();
    }

    public void stopLocalPreview() {
        this.e.stopLocalPreview();
    }

    public void stopLocalRecording() {
        this.e.stopLocalRecording();
    }

    public void stopPublishCDNStream() {
        this.e.stopPublishCDNStream();
    }

    public void stopPublishMediaStream(String str) {
        this.e.stopPublishMediaStream(str);
    }

    public void stopPublishing() {
        this.e.stopPublishing();
    }

    public void stopRemoteSubStreamView(String str) {
        stopRemoteView(str, 2);
    }

    public void stopRemoteView(String str, int i) {
        this.e.stopRemoteView(str, i);
    }

    public void stopScreenCapture() {
        this.e.stopScreenCapture(this.j);
    }

    public void stopSpeedTest() {
        this.e.stopSpeedTest();
    }

    public void stopSystemAudioLoopback() {
        this.e.stopSystemAudioLoopback();
    }

    public void switchCamera() {
        this.h.switchCamera(!this.h.isFrontCamera());
    }

    public void switchRole(int i) {
        this.e.switchRole(i);
    }

    public void switchRoom(TRTCCloudDef.TRTCSwitchRoomConfig tRTCSwitchRoomConfig) {
        this.e.switchRoom(tRTCSwitchRoomConfig);
    }

    public void updateLocalView(TXCloudVideoView tXCloudVideoView) {
        this.e.updateLocalView(tXCloudVideoView);
    }

    public void updatePublishMediaStream(String str, TRTCCloudDef.TRTCPublishTarget tRTCPublishTarget, TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam, TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
        this.e.updatePublishMediaStream(str, tRTCPublishTarget, tRTCStreamEncoderParam, tRTCStreamMixingConfig);
    }

    public void updateRemote3DSpatialPosition(String str, int[] iArr) {
        this.e.updateRemote3DSpatialPosition(str, iArr);
    }

    public void updateRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.e.updateRemoteView(str, i, tXCloudVideoView);
    }

    public void updateSelf3DSpatialPosition(int[] iArr, float[] fArr, float[] fArr2, float[] fArr3) {
        this.e.updateSelf3DSpatialPosition(iArr, fArr, fArr2, fArr3);
    }

    public static TRTCCloud a(Context context) {
        TRTCCloudImpl tRTCCloudImpl;
        synchronized (TRTCCloudImpl.class) {
            if (b == null) {
                b = new TRTCCloudImpl(context);
            }
            tRTCCloudImpl = b;
        }
        return tRTCCloudImpl;
    }

    public void enableAudioVolumeEvaluation(int i) {
        enableAudioVolumeEvaluation(i, false);
    }

    public void enableCustomVideoCapture(boolean z) {
        enableCustomVideoCapture(0, z);
    }

    public void muteLocalVideo(boolean z) {
        this.e.muteLocalVideo(0, z);
    }

    public void muteRemoteVideoStream(String str, boolean z) {
        muteRemoteVideoStream(str, 0, z);
    }

    public void startLocalAudio() {
        this.e.startLocalAudio();
    }

    public void startRemoteView(String str, TXCloudVideoView tXCloudVideoView) {
        this.e.startRemoteView(str, tXCloudVideoView);
    }

    public void startSpeedTest(int i, String str, String str2) {
        TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams = new TRTCCloudDef.TRTCSpeedTestParams();
        tRTCSpeedTestParams.sdkAppId = i;
        tRTCSpeedTestParams.userId = str;
        tRTCSpeedTestParams.userSig = str2;
        this.e.startSpeedTest(false, tRTCSpeedTestParams);
    }

    public void stopRemoteView(String str) {
        this.e.stopRemoteView(str);
    }

    public void switchRole(int i, String str) {
        this.e.switchRole(i, str);
    }

    public void startScreenCapture(TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam, TRTCCloudDef.TRTCScreenShareParams tRTCScreenShareParams) {
        this.j = 0;
        startScreenCapture(0, tRTCVideoEncParam, tRTCScreenShareParams);
    }

    public void sendCustomVideoData(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        sendCustomVideoData(0, tRTCVideoFrame);
    }

    private TRTCCloudImpl(Context context, long j) {
        b(context);
        this.c = context;
        a(context, j);
    }

    public static void a() {
        synchronized (TRTCCloudImpl.class) {
            if (b != null) {
                LiteavLog.i("TRTCCloudImpl", "destructor destroySharedInstance");
                Iterator<TRTCCloudImpl> it = b.k.iterator();
                while (it.hasNext()) {
                    it.next().e.destroy();
                }
                b.e.destroy();
                b = null;
            }
        }
    }

    public static void b(boolean z) {
        TrtcCloudJni.setLogCompressEnabled(z);
    }

    private String b() {
        return this.c.getCacheDir() + File.separator + "liteav_effect";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #1 {Exception -> 0x010e, blocks: (B:11:0x003f, B:13:0x004e, B:14:0x005e, B:17:0x006a, B:18:0x00a4, B:20:0x00aa, B:22:0x00b5, B:26:0x00bf, B:35:0x00d2, B:36:0x00d5, B:37:0x00d8, B:42:0x00f8, B:44:0x00fd, B:50:0x0102, B:55:0x0107, B:52:0x010d, B:67:0x008a, B:68:0x0052, B:70:0x0058, B:75:0x0028, B:10:0x0018), top: B:9:0x0018, inners: #5 }] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.trtc.TRTCCloudImpl.b(java.lang.String):java.lang.String");
    }

    private void a(Context context, long j) {
        this.c = context.getApplicationContext();
        if (j == 0) {
            this.e = new TrtcCloudJni();
        } else {
            this.e = new TrtcCloudJni(j);
        }
        this.h = new TXDeviceManagerImpl(this.e.createDeviceManager());
        this.g = new TXAudioEffectManagerImpl(this.e.createAudioEffectManager());
        this.i = new TXBeautyManagerImpl(this.e.createBeautyManager());
    }

    public static void a(int i) {
        TrtcCloudJni.setLogLevel(i);
    }

    public static void a(boolean z) {
        TrtcCloudJni.setConsoleEnabled(z);
    }

    public static void a(String str) {
        TrtcCloudJni.setLogDirPath(str);
    }

    private static int b(int i) {
        if (i < 0) {
            return 0;
        }
        return i > 3 ? (i / 90) % 4 : i;
    }
}
