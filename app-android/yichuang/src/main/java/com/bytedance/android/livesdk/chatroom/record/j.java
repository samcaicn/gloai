package com.bytedance.android.livesdk.chatroom.record;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.MediaPlayerClient;
import com.ss.ttm.player.MediaTransport;
import com.ss.ttm.player.OSPlayerClient;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTPlayerConfiger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: RecordPreviewMediaPlayerWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j implements MediaPlayer {
    private static boolean d = false;
    private MediaPlayerClient a;
    private boolean b = false;
    private String c = "";

    public void selectTrack(int i) {
    }

    public void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalArgumentException, IOException {
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IllegalStateException, IllegalArgumentException, IOException {
    }

    public void setMediaTransport(MediaTransport mediaTransport) {
    }

    public void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener) {
    }

    public void switchStream(int i, int i2) {
    }

    public static MediaPlayer a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        TTPlayerConfiger.setValue(2, false);
        TTPlayerConfiger.setValue(1, true);
        TTPlayerConfiger.setValue(11, true);
        j jVar = new j();
        synchronized (j.class) {
            if (TTPlayerConfiger.isOnTTPlayer()) {
                try {
                    Class forName = ZeusTransformUtils.forName("com.ss.ttm.player.TTPlayerClient", "com.byted.broadcast.lite");
                    Method declaredMethod = forName.getDeclaredMethod("create", MediaPlayer.class, Context.class);
                    declaredMethod.setAccessible(true);
                    jVar.a = (MediaPlayerClient) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(forName, jVar, context2), MediaPlayerClient.class, "com.byted.broadcast.lite");
                    d = true;
                } catch (Throwable th) {
                    th.printStackTrace();
                    jVar.b = true;
                    jVar.c = th.toString();
                }
                if (jVar.a == null) {
                    try {
                        Class forName2 = ZeusTransformUtils.forName("com.ss.ttmplayer.player.TTPlayerClient", "com.byted.broadcast.lite");
                        Method declaredMethod2 = forName2.getDeclaredMethod("create", MediaPlayer.class, Context.class);
                        declaredMethod2.setAccessible(true);
                        jVar.a = (MediaPlayerClient) ZeusTransformUtils.preCheckCast(declaredMethod2.invoke(forName2, jVar, context2), MediaPlayerClient.class, "com.byted.broadcast.lite");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        jVar.b = true;
                        jVar.c = th2.toString();
                    }
                }
            }
            if (jVar.a == null) {
                jVar.a = OSPlayerClient.create(jVar, context2);
            }
        }
        return jVar;
    }

    public boolean isOSPlayer() {
        MediaPlayerClient mediaPlayerClient = this.a;
        return mediaPlayerClient == null || mediaPlayerClient.getType() == 0;
    }

    public int getPlayerType() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getType();
        }
        return 0;
    }

    public void prevClose() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prevClose();
        }
    }

    public void release() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.release();
        }
    }

    public void releaseAsync() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.releaseAsync();
        }
    }

    public void start() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.start();
        }
    }

    public void pause() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.pause();
        }
    }

    public void reset() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.reset();
        }
    }

    public void stop() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.stop();
        }
    }

    public void prepare() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prepare();
        }
    }

    public void prepareAsync() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prepareAsync();
        }
    }

    public int getCurrentPosition() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getCurrentPosition();
        }
        return 0;
    }

    public int getVideoHeight() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoHeight();
        }
        return 0;
    }

    public int getVideoWidth() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoWidth();
        }
        return 0;
    }

    public int getDuration() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getDuration();
        }
        return 0;
    }

    public int getVideoType() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoType();
        }
        return 0;
    }

    public void setPanoVideoControlModel(int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setPanoVideoControlModel(i);
        }
    }

    public void setDisplay(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDisplay(surfaceHolder2);
        }
    }

    public void setSurface(Surface surface) {
        MediaPlayerClient mediaPlayerClient;
        if ((surface == null || surface.isValid()) && (mediaPlayerClient = this.a) != null) {
            mediaPlayerClient.setSurface(surface);
        }
    }

    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(context2, uri, map2);
        }
    }

    public void setDataSource(String str) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(str);
        }
    }

    public void setDataSource(Context context, Uri uri) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(context2, uri);
        }
    }

    public String getDataSource() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getDataSource();
        }
        return null;
    }

    public boolean isPlaying() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isPlaying();
        }
        return false;
    }

    public boolean isLooping() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isLooping();
        }
        return false;
    }

    public void setLooping(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setLooping(z);
        }
    }

    public void setVolume(float f, float f2) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setVolume(f, f2);
        }
    }

    public void mouseEvent(int i, int i2, int i3) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.mouseEvent(i, i2, i3);
        }
    }

    public void seekTo(int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.seekTo(i);
        }
    }

    public void setScreenOnWhilePlaying(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setScreenOnWhilePlaying(z);
        }
    }

    public void setOnLogListener(MediaPlayer.OnLogListener onLogListener) {
        MediaPlayer.OnLogListener onLogListener2 = (MediaPlayer.OnLogListener) ZeusTransformUtils.wrapperContextForParams(onLogListener, MediaPlayer.OnLogListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnLogListener(onLogListener2);
        }
    }

    public void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener2 = (MediaPlayer.OnBufferingUpdateListener) ZeusTransformUtils.wrapperContextForParams(onBufferingUpdateListener, MediaPlayer.OnBufferingUpdateListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnBufferingUpdateListener(onBufferingUpdateListener2);
        }
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        MediaPlayer.OnCompletionListener onCompletionListener2 = (MediaPlayer.OnCompletionListener) ZeusTransformUtils.wrapperContextForParams(onCompletionListener, MediaPlayer.OnCompletionListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnCompletionListener(onCompletionListener2);
        }
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        MediaPlayer.OnErrorListener onErrorListener2 = (MediaPlayer.OnErrorListener) ZeusTransformUtils.wrapperContextForParams(onErrorListener, MediaPlayer.OnErrorListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnErrorListener(onErrorListener2);
        }
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        MediaPlayer.OnInfoListener onInfoListener2 = (MediaPlayer.OnInfoListener) ZeusTransformUtils.wrapperContextForParams(onInfoListener, MediaPlayer.OnInfoListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnInfoListener(onInfoListener2);
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        MediaPlayer.OnPreparedListener onPreparedListener2 = (MediaPlayer.OnPreparedListener) ZeusTransformUtils.wrapperContextForParams(onPreparedListener, MediaPlayer.OnPreparedListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnPreparedListener(onPreparedListener2);
        }
    }

    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        MediaPlayer.OnSeekCompleteListener onSeekCompleteListener2 = (MediaPlayer.OnSeekCompleteListener) ZeusTransformUtils.wrapperContextForParams(onSeekCompleteListener, MediaPlayer.OnSeekCompleteListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnSeekCompleteListener(onSeekCompleteListener2);
        }
    }

    public void setOnVideoSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener2 = (MediaPlayer.OnVideoSizeChangedListener) ZeusTransformUtils.wrapperContextForParams(onVideoSizeChangedListener, MediaPlayer.OnVideoSizeChangedListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnVideoSizeChangedListener(onVideoSizeChangedListener2);
        }
    }

    public void setOnExternInfoListener(MediaPlayer.OnExternInfoListener onExternInfoListener) {
        MediaPlayer.OnExternInfoListener onExternInfoListener2 = (MediaPlayer.OnExternInfoListener) ZeusTransformUtils.wrapperContextForParams(onExternInfoListener, MediaPlayer.OnExternInfoListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnExternInfoListener(onExternInfoListener2);
        }
    }

    public void setIntOption(int i, int i2) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setIntOption(i, i2);
        }
    }

    public int setFloatOption(int i, float f) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient == null) {
            return 0;
        }
        mediaPlayerClient.setFloatOption(i, f);
        return 0;
    }

    public float getFloatOption(int i, float f) {
        MediaPlayerClient mediaPlayerClient = this.a;
        return mediaPlayerClient != null ? mediaPlayerClient.getFloatOption(i, f) : f;
    }

    public void setWakeMode(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setWakeMode(context2, i);
        }
    }

    public void setIsMute(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setIsMute(z);
        }
    }

    public boolean isMute() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isMute();
        }
        return false;
    }

    public void setCacheFile(String str, int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setCacheFile(str, i);
        }
    }

    public void setStringOption(int i, String str) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setStringOption(i, str);
        }
    }

    public int getIntOption(int i, int i2) {
        MediaPlayerClient mediaPlayerClient = this.a;
        return mediaPlayerClient != null ? mediaPlayerClient.getIntOption(i, i2) : i2;
    }

    public String getStringOption(int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getStringOption(i);
        }
        return null;
    }

    public long getLongOption(int i, long j) {
        MediaPlayerClient mediaPlayerClient = this.a;
        return mediaPlayerClient != null ? mediaPlayerClient.getLongOption(i, j) : j;
    }

    public long setLongOption(int i, long j) {
        if (this.a != null) {
            return r0.setLongOption(i, j);
        }
        return -1L;
    }

    public void rotateCamera(float f, float f2) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.rotateCamera(f, f2);
        }
    }

    public void takeScreenshot(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        MediaPlayer.OnScreenshotListener onScreenshotListener2 = (MediaPlayer.OnScreenshotListener) ZeusTransformUtils.wrapperContextForParams(onScreenshotListener, MediaPlayer.OnScreenshotListener.class, "com.byted.broadcast.lite");
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.takeScreenshot(onScreenshotListener2);
        }
    }

    public void setPlaybackParams(PlaybackParams playbackParams) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setPlaybackParams(playbackParams);
        }
    }

    public int getSelectedTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient == null) {
            return 0;
        }
        mediaPlayerClient.getSelectedTrack(i);
        return 0;
    }

    public void deselectTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.deselectTrack(i);
        }
    }

    public MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayerClient mediaPlayerClient = this.a;
        if (mediaPlayerClient == null) {
            return null;
        }
        mediaPlayerClient.getTrackInfo();
        return null;
    }
}
