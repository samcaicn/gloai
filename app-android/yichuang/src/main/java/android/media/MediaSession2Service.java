package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.IMediaSession2Service;
import android.media.MediaSession2;
import android.media.MediaSession2Service;
import android.media.session.MediaSessionManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public abstract class MediaSession2Service extends Service {
    public static final String SERVICE_INTERFACE = "android.media.MediaSession2Service";
    private MediaSessionManager mMediaSessionManager;
    private NotificationManager mNotificationManager;
    private Intent mStartSelfIntent;
    private MediaSession2ServiceStub mStub;
    private static final String TAG = "MediaSession2Service";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final MediaSession2.ForegroundServiceEventCallback mForegroundServiceEventCallback = new MediaSession2.ForegroundServiceEventCallback() { // from class: android.media.MediaSession2Service.1
        @Override // android.media.MediaSession2.ForegroundServiceEventCallback
        public void onPlaybackActiveChanged(MediaSession2 mediaSession2, boolean z) {
            MediaSession2Service.this.onPlaybackActiveChanged(mediaSession2, z);
        }

        @Override // android.media.MediaSession2.ForegroundServiceEventCallback
        public void onSessionClosed(MediaSession2 mediaSession2) {
            MediaSession2Service.this.removeSession(mediaSession2);
        }
    };
    private final Object mLock = new Object();
    private Map<String, MediaSession2> mSessions = new ArrayMap();
    private Map<MediaSession2, MediaNotification> mNotifications = new ArrayMap();

    @Nullable
    public abstract MediaSession2 onGetSession(@NonNull MediaSession2.ControllerInfo controllerInfo);

    @Nullable
    public abstract MediaNotification onUpdateNotification(@NonNull MediaSession2 mediaSession2);

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        synchronized (this.mLock) {
            this.mStub = new MediaSession2ServiceStub(this);
            this.mStartSelfIntent = new Intent(this, getClass());
            this.mNotificationManager = (NotificationManager) getSystemService("notification");
            this.mMediaSessionManager = (MediaSessionManager) getSystemService("media_session");
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NonNull Intent intent) {
        MediaSession2ServiceStub mediaSession2ServiceStub;
        if (!SERVICE_INTERFACE.equals(intent.getAction())) {
            return null;
        }
        synchronized (this.mLock) {
            mediaSession2ServiceStub = this.mStub;
        }
        return mediaSession2ServiceStub;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.mLock) {
            try {
                Iterator<MediaSession2> it = getSessions().iterator();
                while (it.hasNext()) {
                    removeSession(it.next());
                }
                this.mSessions.clear();
                this.mNotifications.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mStub.close();
    }

    public final void addSession(@NonNull MediaSession2 mediaSession2) {
        if (mediaSession2 == null) {
            throw new IllegalArgumentException("session shouldn't be null");
        }
        if (mediaSession2.isClosed()) {
            throw new IllegalArgumentException("session is already closed");
        }
        synchronized (this.mLock) {
            try {
                MediaSession2 mediaSession22 = this.mSessions.get(mediaSession2.getId());
                if (mediaSession22 == null) {
                    this.mSessions.put(mediaSession2.getId(), mediaSession2);
                    mediaSession2.setForegroundServiceEventCallback(this.mForegroundServiceEventCallback);
                    return;
                }
                if (mediaSession22 != mediaSession2) {
                    Log.w(TAG, "Session ID should be unique, ID=" + mediaSession2.getId() + ", previous=" + mediaSession22 + ", session=" + mediaSession2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeSession(@NonNull MediaSession2 mediaSession2) {
        if (mediaSession2 == null) {
            throw new IllegalArgumentException("session shouldn't be null");
        }
        synchronized (this.mLock) {
            try {
                if (this.mSessions.get(mediaSession2.getId()) != mediaSession2) {
                    return;
                }
                this.mSessions.remove(mediaSession2.getId());
                MediaNotification remove = this.mNotifications.remove(mediaSession2);
                mediaSession2.setForegroundServiceEventCallback(null);
                if (remove != null) {
                    this.mNotificationManager.cancel(remove.getNotificationId());
                }
                if (getSessions().isEmpty()) {
                    stopForeground(DEBUG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public final List<MediaSession2> getSessions() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            arrayList.addAll(this.mSessions.values());
        }
        return arrayList;
    }

    @NonNull
    MediaSessionManager getMediaSessionManager() {
        MediaSessionManager mediaSessionManager;
        synchronized (this.mLock) {
            mediaSessionManager = this.mMediaSessionManager;
        }
        return mediaSessionManager;
    }

    void onPlaybackActiveChanged(MediaSession2 mediaSession2, boolean z) {
        MediaNotification onUpdateNotification = onUpdateNotification(mediaSession2);
        if (onUpdateNotification == null) {
            return;
        }
        synchronized (this.mLock) {
            this.mNotifications.put(mediaSession2, onUpdateNotification);
        }
        int notificationId = onUpdateNotification.getNotificationId();
        Notification notification = onUpdateNotification.getNotification();
        if (!z) {
            this.mNotificationManager.notify(notificationId, notification);
        } else {
            startForegroundService(this.mStartSelfIntent);
            startForeground(notificationId, notification);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class MediaNotification {
        private final Notification mNotification;
        private final int mNotificationId;

        public MediaNotification(int i, @NonNull Notification notification) {
            if (notification == null) {
                throw new IllegalArgumentException("notification shouldn't be null");
            }
            this.mNotificationId = i;
            this.mNotification = notification;
        }

        public int getNotificationId() {
            return this.mNotificationId;
        }

        @NonNull
        public Notification getNotification() {
            return this.mNotification;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class MediaSession2ServiceStub extends IMediaSession2Service.Stub implements AutoCloseable {
        final Handler mHandler;
        final WeakReference<MediaSession2Service> mService;

        MediaSession2ServiceStub(MediaSession2Service mediaSession2Service) {
            this.mService = new WeakReference<>(mediaSession2Service);
            this.mHandler = new Handler(mediaSession2Service.getMainLooper());
        }

        @Override // android.media.IMediaSession2Service
        public void connect(final Controller2Link controller2Link, final int i, final Bundle bundle) {
            if (this.mService.get() == null) {
                if (MediaSession2Service.DEBUG) {
                    Log.d(MediaSession2Service.TAG, "Service is already destroyed");
                    return;
                }
                return;
            }
            if (controller2Link == null || bundle == null) {
                if (MediaSession2Service.DEBUG) {
                    Log.d(MediaSession2Service.TAG, "Ignoring calls with illegal arguments, caller=" + controller2Link + ", connectionRequest=" + bundle);
                    return;
                }
                return;
            }
            final int callingPid = Binder.getCallingPid();
            final int callingUid = Binder.getCallingUid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.mHandler.post(new Runnable() { // from class: android.media.MediaSession2Service$MediaSession2ServiceStub$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSession2Service.MediaSession2ServiceStub.this.lambda$connect$0(bundle, callingPid, callingUid, controller2Link, i);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$connect$0(Bundle bundle, int i, int i2, Controller2Link controller2Link, int i3) {
            boolean z = true;
            try {
                try {
                    MediaSession2Service mediaSession2Service = this.mService.get();
                    if (mediaSession2Service == null) {
                        if (MediaSession2Service.DEBUG) {
                            Log.d(MediaSession2Service.TAG, "Service isn't available");
                        }
                        if (MediaSession2Service.DEBUG) {
                            Log.d(MediaSession2Service.TAG, "Notifying the controller of its disconnection");
                        }
                        try {
                            controller2Link.notifyDisconnected(0);
                            return;
                        } catch (RuntimeException unused) {
                            return;
                        }
                    }
                    MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(bundle.getString("android.media.key.PACKAGE_NAME"), i == 0 ? bundle.getInt("android.media.key.PID") : i, i2);
                    Bundle bundle2 = bundle.getBundle("android.media.key.CONNECTION_HINTS");
                    if (bundle2 == null) {
                        Log.w(MediaSession2Service.TAG, "connectionHints shouldn't be null.");
                        bundle2 = Bundle.EMPTY;
                    } else if (MediaSession2.hasCustomParcelable(bundle2)) {
                        Log.w(MediaSession2Service.TAG, "connectionHints contain custom parcelable. Ignoring.");
                        bundle2 = Bundle.EMPTY;
                    }
                    MediaSession2.ControllerInfo controllerInfo = new MediaSession2.ControllerInfo(remoteUserInfo, mediaSession2Service.getMediaSessionManager().isTrustedForMediaControl(remoteUserInfo), controller2Link, bundle2);
                    if (MediaSession2Service.DEBUG) {
                        Log.d(MediaSession2Service.TAG, "Handling incoming connection request from the controller=" + controllerInfo);
                    }
                    MediaSession2 onGetSession = mediaSession2Service.onGetSession(controllerInfo);
                    if (onGetSession == null) {
                        if (MediaSession2Service.DEBUG) {
                            Log.d(MediaSession2Service.TAG, "Rejecting incoming connection request from the controller=" + controllerInfo);
                        }
                        if (MediaSession2Service.DEBUG) {
                            Log.d(MediaSession2Service.TAG, "Notifying the controller of its disconnection");
                        }
                        try {
                            controller2Link.notifyDisconnected(0);
                            return;
                        } catch (RuntimeException unused2) {
                            return;
                        }
                    }
                    mediaSession2Service.addSession(onGetSession);
                    try {
                        onGetSession.onConnect(controller2Link, i, i2, i3, bundle);
                    } catch (Exception e) {
                        e = e;
                        z = false;
                        Log.w(MediaSession2Service.TAG, "Failed to add a session to session service", e);
                        if (z) {
                            if (MediaSession2Service.DEBUG) {
                                Log.d(MediaSession2Service.TAG, "Notifying the controller of its disconnection");
                            }
                            try {
                                controller2Link.notifyDisconnected(0);
                            } catch (RuntimeException unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (z) {
                            if (MediaSession2Service.DEBUG) {
                                Log.d(MediaSession2Service.TAG, "Notifying the controller of its disconnection");
                            }
                            try {
                                controller2Link.notifyDisconnected(0);
                            } catch (RuntimeException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.mHandler.removeCallbacksAndMessages(null);
            this.mService.clear();
        }
    }
}
