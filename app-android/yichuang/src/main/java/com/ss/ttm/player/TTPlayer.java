package com.ss.ttm.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.util.Log;
import android.view.Surface;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTPlayer {
    private static final String TAG = "TTPlayer";
    private static String mAppPath = null;
    private static String mCachePath = null;
    private static String mCrashPath = null;
    private static ILibraryLoader mDebugLibLoader = new DefaultLibraryLoader(true);
    private static boolean mIsIPCPlayer = false;
    private static boolean mSetLibraryLoader = false;
    private static int mSupportSampleRateNB;
    private static int[] mSupportSampleRates;
    private Context mContext;
    private FrameMetadataListener mFrameMetadataListener;
    private long mHandle;
    private long mId;
    private long mMediaDataSource;
    private IPlayerNotifyer mNotifyer;
    private MediaPlayer.OnScreenshotListener mScreenshotListener;
    private int mTracker;

    private static final native void _close(long j);

    private final native long _create(Context context, int i, String str);

    private static final native String _getAppPath();

    private static final native int _getCurrentPosition(long j);

    private static final native double _getDoubleValue(long j, int i, double d2);

    private static final native int _getDuration(long j);

    private static final native float _getFloatValue(long j, int i, float f2);

    private static final native int _getIntValue(long j, int i, int i2);

    private static final native Object _getJObjectValue(long j, int i);

    private static final native long _getLongValue(long j, int i, long j2);

    private static final native String _getStringValue(long j, int i);

    private static final native int _getVideoHeight(long j);

    private static final native int _getVideoWidth(long j);

    private static final native int _isLooping(long j);

    private static final native int _isPlaying(long j);

    private static final native void _mouseEvent(long j, int i, int i2, int i3);

    private static final native int _pause(long j);

    private static final native int _prepare(long j);

    private static final native void _prevClose(long j);

    private static final native void _registerPlayerInfo();

    private static final native void _release(long j);

    private static final native int _reset(long j);

    private static final native void _rotateCamera(long j, float f2, float f3);

    private static final native int _seek(long j, int i);

    private static final native void _setABRStrategy(long j, ABRStrategy aBRStrategy);

    private static final native void _setAIBarrageInfo(long j, MaskInfo maskInfo);

    private static final native void _setAudioProcessor(long j, AudioProcessor audioProcessor);

    private static final native void _setDataSource(long j, IMediaDataSource iMediaDataSource);

    private static final native void _setDataSource(long j, String str);

    private static final native void _setDataSourceFd(long j, int i);

    private static final native int _setDoubleValue(long j, int i, double d2);

    private static final native int _setFloatValue(long j, int i, float f2);

    private static final native void _setGlobalIntForKey(int i, int i2);

    private static final native int _setIntValue(long j, int i, int i2);

    private static final native void _setLoadControl(long j, LoadControl loadControl);

    private static final native int _setLongValue(long j, int i, long j2);

    private static final native void _setLooping(long j, int i);

    private static final native void _setMaskInfo(long j, MaskInfo maskInfo);

    private static final native void _setMediaTransport(long j, MediaTransport mediaTransport);

    private static final native int _setStringValue(long j, int i, String str);

    private static final native void _setSubInfo(long j, SubInfo subInfo);

    private static final native void _setSupportFormatNB(int i);

    private static final native void _setSupprotSampleRates(int[] iArr, int i);

    private static final native int _setSurfaceValue(long j, long j2);

    private static final native int _setVideoSurface(long j, Surface surface);

    private static final native void _setVolume(long j, float f2, float f3);

    private static final native int _start(long j);

    private static final native void _stop(long j);

    private static final native void _switchStream(long j, int i, int i2);

    private static final native void _takeScreenshot(long j);

    private static final void checkPlayerModel() {
    }

    static {
        synchronized (TTPlayer.class) {
            TTPlayerLibLoader.loadLibrary();
            try {
                detectAudioFormat();
            } catch (UnsatisfiedLinkError e2) {
                String errorInfo = TTPlayerLibLoader.getErrorInfo();
                if (errorInfo != null) {
                    throw new UnsatisfiedLinkError(errorInfo);
                }
                throw e2;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class DefaultLibraryLoader implements ILibraryLoader {
        boolean mLoadLibraryPath;

        public DefaultLibraryLoader(boolean z) {
            this.mLoadLibraryPath = z;
        }

        @Override // com.ss.ttm.player.ILibraryLoader
        public boolean onLoadNativeLibs(List<String> list) {
            Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                try {
                    if (this.mLoadLibraryPath) {
                        System.load(str);
                    } else {
                        System.loadLibrary(str);
                    }
                } catch (Throwable th) {
                    Log.e(TTPlayer.TAG, "load lib failed = " + th.getMessage());
                    return false;
                }
            }
            return true;
        }
    }

    private static void detectAudioFormat() {
        if (mSupportSampleRateNB == 0) {
            int[] iArr = new int[AudioFormats.getDefaultSampleRatesNB()];
            mSupportSampleRates = iArr;
            int maxSupportedSampleRates = AudioFormats.getMaxSupportedSampleRates(iArr);
            mSupportSampleRateNB = maxSupportedSampleRates;
            _setSupprotSampleRates(mSupportSampleRates, maxSupportedSampleRates);
        }
    }

    public final long getHandle() {
        return this.mHandle;
    }

    public static final void setTempFileDir(String str) {
        mAppPath = str;
    }

    public static final String getAppPath() {
        return mAppPath;
    }

    public static final void setCachePath(String str) {
        mCachePath = str;
    }

    public static final String getCachePath() {
        return mCachePath;
    }

    public static final void setCrashPath(String str) {
        mCrashPath = str;
    }

    public static final String getCrashPath() {
        return mCrashPath;
    }

    public static void setIsIPPlayer(boolean z) {
        mIsIPCPlayer = z;
    }

    public static final void setGlobalIntOptionForKey(int i, int i2) {
        _setGlobalIntForKey(i, i2);
    }

    public static boolean isIPPlayer() {
        return mIsIPCPlayer;
    }

    public static void registerPlayerInfo() {
        _registerPlayerInfo();
    }

    public long getNativePlayer() {
        return this.mHandle;
    }

    public TTPlayer(Context context, long j) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.mTracker = 0;
        this.mContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        create(j);
    }

    public Context getContext() {
        return this.mContext;
    }

    private void create(long j) throws Exception {
        this.mNotifyer = null;
        Context context = this.mContext;
        boolean z = mIsIPCPlayer;
        long _create = _create(context, z ? 1 : 0, mAppPath);
        this.mHandle = _create;
        this.mId = j;
        if (_create == 0) {
            throw new Exception("create native player is fail.");
        }
    }

    public int prepare() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _prepare(j);
    }

    public int close() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _close(j);
        return 0;
    }

    public int prevClose() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _setVideoSurface(j, null);
        return 0;
    }

    public int start() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _start(j);
    }

    public int pause() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _pause(j);
    }

    public int reset() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _reset(j);
    }

    public int stop() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _stop(j);
        return 0;
    }

    public void release() {
        long j = this.mHandle;
        if (j != 0) {
            _release(j);
            this.mHandle = 0L;
        }
        this.mNotifyer = null;
        this.mScreenshotListener = null;
    }

    public int setVideoSurface(Surface surface) {
        long j = this.mHandle;
        if (j != 0) {
            return _setVideoSurface(j, surface);
        }
        return -1;
    }

    public int setSurfaceValue(long j) {
        return _setSurfaceValue(this.mHandle, j);
    }

    public void setDataSource(String str) {
        long j = this.mHandle;
        if (j != 0) {
            _setDataSource(j, str);
        }
    }

    public void setDataSourceFd(int i) {
        long j = this.mHandle;
        if (j != 0) {
            _setDataSourceFd(j, i);
        }
    }

    public int getIntOption(int i, int i2) {
        if (i == 11) {
            return _getIntValue(this.mHandle, i, i2);
        }
        if (i != 51) {
            switch (i) {
                case 1:
                    return _getDuration(this.mHandle);
                case 2:
                    return _getCurrentPosition(this.mHandle);
                case 3:
                    return _getVideoWidth(this.mHandle);
                case 4:
                    return _getVideoHeight(this.mHandle);
                case 5:
                    return _isLooping(this.mHandle);
                case 6:
                    return _isPlaying(this.mHandle);
                default:
                    return _getIntValue(this.mHandle, i, i2);
            }
        }
        return this.mTracker;
    }

    public void setLooping(int i) {
        _setLooping(this.mHandle, i);
    }

    public void setVolume(float f2, float f3) {
        _setVolume(this.mHandle, f2, f3);
    }

    public void mouseEvent(int i, int i2, int i3) {
        _mouseEvent(this.mHandle, i, i2, i3);
    }

    public void seekTo(int i) {
        _seek(this.mHandle, i);
    }

    public void setNotifyerState(long j) {
        _setIntValue(this.mHandle, 16, (int) j);
    }

    public void takeScreenshot() {
        _takeScreenshot(this.mHandle);
    }

    public void switchStream(int i, int i2) {
        _switchStream(this.mHandle, i, i2);
    }

    public void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        this.mScreenshotListener = (MediaPlayer.OnScreenshotListener) ZeusTransformUtils.wrapperContextForParams(onScreenshotListener, MediaPlayer.OnScreenshotListener.class, "com.byted.broadcast.lite");
    }

    public final void takeScreenshotComplete(Bitmap bitmap) {
        MediaPlayer.OnScreenshotListener onScreenshotListener = this.mScreenshotListener;
        if (onScreenshotListener != null) {
            onScreenshotListener.onTakeScreenShotCompletion(bitmap);
        }
    }

    public void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
        Map<Integer, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onFrameAboutToBeRendered(i, j, j2, map2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void updateFrameTerminatedDTS(int i, long j, long j2) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.updateFrameTerminatedDTS(i, j, j2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void frameDTSNotify(int i, long j, long j2) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.frameDTSNotify(i, j2, j);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onNotify(int i, int i2, int i3, String str) {
        try {
            IPlayerNotifyer iPlayerNotifyer = this.mNotifyer;
            if (iPlayerNotifyer != null) {
                iPlayerNotifyer.handlePlayerNotify(this.mId, i, i2, i3, str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void receiveBinarySei(ByteBuffer byteBuffer) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.receiveBinarySei(byteBuffer);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void onLogInfo(int i, int i2, String str) {
        IPlayerNotifyer iPlayerNotifyer = this.mNotifyer;
        if (iPlayerNotifyer != null) {
            try {
                iPlayerNotifyer.handleErrorNotify(this.mId, i, i2, str);
            } catch (Throwable unused) {
            }
        }
    }

    public void setNotifyer(IPlayerNotifyer iPlayerNotifyer) {
        this.mNotifyer = (IPlayerNotifyer) ZeusTransformUtils.wrapperContextForParams(iPlayerNotifyer, IPlayerNotifyer.class, "com.byted.broadcast.lite");
    }

    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mFrameMetadataListener = (FrameMetadataListener) ZeusTransformUtils.wrapperContextForParams(frameMetadataListener, FrameMetadataListener.class, "com.byted.broadcast.lite");
    }

    public int setIntOption(int i, int i2) throws RemoteException {
        if (i == 111) {
            int length = TTPlayerKeys.SupportSampleRates.length;
            int[] iArr = new int[TTPlayerKeys.SupportSampleRates.length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (((1 << i4) & i2) == 0) {
                    iArr[i3] = TTPlayerKeys.SupportSampleRates[i4];
                    i3++;
                }
            }
            _setSupprotSampleRates(iArr, i3);
            return 0;
        }
        return _setIntValue(this.mHandle, i, i2);
    }

    public void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalArgumentException, SecurityException, IllegalStateException {
        IMediaDataSource iMediaDataSource2 = (IMediaDataSource) ZeusTransformUtils.wrapperContextForParams(iMediaDataSource, IMediaDataSource.class, "com.byted.broadcast.lite");
        long j = this.mHandle;
        if (j != 0) {
            _setDataSource(j, iMediaDataSource2);
        }
    }

    public void setLoadControl(LoadControl loadControl) {
        long j = this.mHandle;
        if (j != 0) {
            _setLoadControl(j, loadControl);
        }
    }

    public void setMaskInfo(MaskInfo maskInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setMaskInfo(j, maskInfo);
        }
    }

    public void setAIBarrageInfo(MaskInfo maskInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setAIBarrageInfo(j, maskInfo);
        }
    }

    public void setSubInfo(SubInfo subInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setSubInfo(j, subInfo);
        }
    }

    public void setMediaTransport(MediaTransport mediaTransport) {
        long j = this.mHandle;
        if (j != 0) {
            _setMediaTransport(j, mediaTransport);
        }
    }

    public void setAudioProcessor(AudioProcessor audioProcessor) {
        long j = this.mHandle;
        if (j != 0) {
            _setAudioProcessor(j, audioProcessor);
        }
    }

    public void setABRStrategy(ABRStrategy aBRStrategy) {
        long j = this.mHandle;
        if (j != 0) {
            _setABRStrategy(j, aBRStrategy);
        }
    }

    public static int isUsedThreadPool() {
        return TTPlayerConfiger.getValue(24, false) ? 1 : 0;
    }

    public static int getThreadPoolStackSize() {
        return TTPlayerConfiger.getValue(25, 32);
    }

    public int setStringOption(int i, String str) {
        return _setStringValue(this.mHandle, i, str);
    }

    public String getStringOption(int i) {
        return _getStringValue(this.mHandle, i);
    }

    public int setLongOption(int i, long j) {
        return _setLongValue(this.mHandle, i, j);
    }

    public long getLongOption(int i, long j) {
        if (i == 50) {
            return this.mHandle;
        }
        return _getLongValue(this.mHandle, i, j);
    }

    public void rotateCamera(float f2, float f3) {
        _rotateCamera(this.mHandle, f2, f3);
    }

    public int setFloatOption(int i, float f2) {
        return _setFloatValue(this.mHandle, i, f2);
    }

    public int setDoubleOption(int i, double d2) {
        return _setDoubleValue(this.mHandle, i, d2);
    }

    public float getFloatOption(int i, float f2) {
        return _getFloatValue(this.mHandle, i, f2);
    }

    public double getDoubleOption(int i, double d2) {
        return _getDoubleValue(this.mHandle, i, d2);
    }

    public Object getObjectValue(int i) {
        return _getJObjectValue(this.mHandle, i);
    }
}
