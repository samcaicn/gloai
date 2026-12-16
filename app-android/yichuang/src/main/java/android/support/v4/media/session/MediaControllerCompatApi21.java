package android.support.v4.media.session;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MediaControllerCompatApi21 {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface Callback {
        void onAudioInfoChanged(int i, int i2, int i3, int i4, int i5);

        void onExtrasChanged(Bundle bundle);

        void onMetadataChanged(Object obj);

        void onPlaybackStateChanged(Object obj);

        void onQueueChanged(List<?> list);

        void onQueueTitleChanged(CharSequence charSequence);

        void onSessionDestroyed();

        void onSessionEvent(String str, Bundle bundle);
    }

    public static Object fromToken(Context context, Object obj) {
        return new MediaController((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (MediaSession.Token) ZeusTransformUtils.preCheckCast(obj, MediaSession.Token.class, "com.byted.broadcast.lite"));
    }

    public static Object createCallback(Callback callback) {
        return new CallbackProxy((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"));
    }

    public static void registerCallback(Object obj, Object obj2, Handler handler) {
        ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).registerCallback((MediaController.Callback) ZeusTransformUtils.preCheckCast(obj2, MediaController.Callback.class, "com.byted.broadcast.lite"), handler);
    }

    public static void unregisterCallback(Object obj, Object obj2) {
        ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).unregisterCallback((MediaController.Callback) ZeusTransformUtils.preCheckCast(obj2, MediaController.Callback.class, "com.byted.broadcast.lite"));
    }

    public static void setMediaController(Activity activity, Object obj) {
        ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).setMediaController((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite"));
    }

    public static Object getMediaController(Activity activity) {
        return ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getMediaController();
    }

    public static Object getSessionToken(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getSessionToken();
    }

    public static Object getTransportControls(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getTransportControls();
    }

    public static Object getPlaybackState(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getPlaybackState();
    }

    public static Object getMetadata(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getMetadata();
    }

    public static List<Object> getQueue(Object obj) {
        List<MediaSession.QueueItem> queue = ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getQueue();
        if (queue == null) {
            return null;
        }
        return new ArrayList(queue);
    }

    public static CharSequence getQueueTitle(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getQueueTitle();
    }

    public static Bundle getExtras(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getExtras();
    }

    public static int getRatingType(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getRatingType();
    }

    public static long getFlags(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getFlags();
    }

    public static Object getPlaybackInfo(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getPlaybackInfo();
    }

    public static PendingIntent getSessionActivity(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getSessionActivity();
    }

    public static boolean dispatchMediaButtonEvent(Object obj, KeyEvent keyEvent) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).dispatchMediaButtonEvent(keyEvent);
    }

    public static void setVolumeTo(Object obj, int i, int i2) {
        ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).setVolumeTo(i, i2);
    }

    public static void adjustVolume(Object obj, int i, int i2) {
        ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).adjustVolume(i, i2);
    }

    public static void sendCommand(Object obj, String str, Bundle bundle, ResultReceiver resultReceiver) {
        ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).sendCommand(str, bundle, resultReceiver);
    }

    public static String getPackageName(Object obj) {
        return ((MediaController) ZeusTransformUtils.preCheckCast(obj, MediaController.class, "com.byted.broadcast.lite")).getPackageName();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class TransportControls {
        public static void play(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).play();
        }

        public static void pause(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).pause();
        }

        public static void stop(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).stop();
        }

        public static void seekTo(Object obj, long j) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).seekTo(j);
        }

        public static void fastForward(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).fastForward();
        }

        public static void rewind(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).rewind();
        }

        public static void skipToNext(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).skipToNext();
        }

        public static void skipToPrevious(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).skipToPrevious();
        }

        public static void setRating(Object obj, Object obj2) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).setRating((Rating) ZeusTransformUtils.preCheckCast(obj2, Rating.class, "com.byted.broadcast.lite"));
        }

        public static void playFromMediaId(Object obj, String str, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).playFromMediaId(str, bundle);
        }

        public static void playFromSearch(Object obj, String str, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).playFromSearch(str, bundle);
        }

        public static void skipToQueueItem(Object obj, long j) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).skipToQueueItem(j);
        }

        public static void sendCustomAction(Object obj, String str, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).sendCustomAction(str, bundle);
        }

        private TransportControls() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class PlaybackInfo {
        private static final int FLAG_SCO = 4;
        private static final int STREAM_BLUETOOTH_SCO = 6;
        private static final int STREAM_SYSTEM_ENFORCED = 7;

        public static int getPlaybackType(Object obj) {
            return ((MediaController.PlaybackInfo) ZeusTransformUtils.preCheckCast(obj, MediaController.PlaybackInfo.class, "com.byted.broadcast.lite")).getPlaybackType();
        }

        public static AudioAttributes getAudioAttributes(Object obj) {
            return ((MediaController.PlaybackInfo) ZeusTransformUtils.preCheckCast(obj, MediaController.PlaybackInfo.class, "com.byted.broadcast.lite")).getAudioAttributes();
        }

        public static int getLegacyAudioStream(Object obj) {
            return toLegacyStreamType(getAudioAttributes(obj));
        }

        public static int getVolumeControl(Object obj) {
            return ((MediaController.PlaybackInfo) ZeusTransformUtils.preCheckCast(obj, MediaController.PlaybackInfo.class, "com.byted.broadcast.lite")).getVolumeControl();
        }

        public static int getMaxVolume(Object obj) {
            return ((MediaController.PlaybackInfo) ZeusTransformUtils.preCheckCast(obj, MediaController.PlaybackInfo.class, "com.byted.broadcast.lite")).getMaxVolume();
        }

        public static int getCurrentVolume(Object obj) {
            return ((MediaController.PlaybackInfo) ZeusTransformUtils.preCheckCast(obj, MediaController.PlaybackInfo.class, "com.byted.broadcast.lite")).getCurrentVolume();
        }

        private static int toLegacyStreamType(AudioAttributes audioAttributes) {
            if ((audioAttributes.getFlags() & 1) == 1) {
                return 7;
            }
            if ((audioAttributes.getFlags() & 4) == 4) {
                return 6;
            }
            int usage = audioAttributes.getUsage();
            if (usage == 13) {
                return 1;
            }
            switch (usage) {
                case 2:
                    return 0;
                case 3:
                    return 8;
                case 4:
                    return 4;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    return 5;
                case 6:
                    return 2;
                default:
                    return 3;
            }
        }

        private PlaybackInfo() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CallbackProxy<T extends Callback> extends MediaController.Callback {
        protected final T mCallback;

        public CallbackProxy(T t) {
            this.mCallback = (T) ZeusTransformUtils.wrapperContextForParams(t, Callback.class, "com.byted.broadcast.lite");
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            this.mCallback.onSessionDestroyed();
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            this.mCallback.onSessionEvent(str, bundle);
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            this.mCallback.onPlaybackStateChanged(playbackState);
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            this.mCallback.onMetadataChanged(mediaMetadata);
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            this.mCallback.onQueueChanged((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            this.mCallback.onQueueTitleChanged((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            this.mCallback.onExtrasChanged(bundle);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            this.mCallback.onAudioInfoChanged(playbackInfo.getPlaybackType(), PlaybackInfo.getLegacyAudioStream(playbackInfo), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }
    }

    private MediaControllerCompatApi21() {
    }
}
