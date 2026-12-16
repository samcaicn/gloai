package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaSession2;
import android.media.Session2Command;
import android.media.Session2CommandGroup;
import android.media.internal.utils.build.SdkLevel;
import android.media.session.MediaSessionManager;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Process;
import android.os.ResultReceiver;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public class MediaSession2 implements AutoCloseable {
    final SessionCallback mCallback;
    final Executor mCallbackExecutor;
    private boolean mClosed;
    private final MediaCommunicationManager mCommunicationManager;
    final Context mContext;
    private ForegroundServiceEventCallback mForegroundServiceEventCallback;
    private final MediaSessionManager mMediaSessionManager;
    private boolean mPlaybackActive;
    private final Handler mResultHandler;
    private final PendingIntent mSessionActivity;
    private final String mSessionId;
    final Session2Link mSessionStub;
    private final Session2Token mSessionToken;
    static final String TAG = "MediaSession2";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private static final List<String> SESSION_ID_LIST = new ArrayList();
    final Object mLock = new Object();
    final Map<Controller2Link, ControllerInfo> mConnectedControllers = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class ForegroundServiceEventCallback {
        public void onPlaybackActiveChanged(MediaSession2 mediaSession2, boolean z) {
        }

        public void onSessionClosed(MediaSession2 mediaSession2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class SessionCallback {
        public void onCommandResult(@NonNull MediaSession2 mediaSession2, @NonNull ControllerInfo controllerInfo, @NonNull Object obj, @NonNull Session2Command session2Command, @NonNull Session2Command.Result result) {
        }

        @Nullable
        public Session2CommandGroup onConnect(@NonNull MediaSession2 mediaSession2, @NonNull ControllerInfo controllerInfo) {
            return null;
        }

        public void onDisconnected(@NonNull MediaSession2 mediaSession2, @NonNull ControllerInfo controllerInfo) {
        }

        public void onPostConnect(@NonNull MediaSession2 mediaSession2, @NonNull ControllerInfo controllerInfo) {
        }

        @Nullable
        public Session2Command.Result onSessionCommand(@NonNull MediaSession2 mediaSession2, @NonNull ControllerInfo controllerInfo, @NonNull Session2Command session2Command, @Nullable Bundle bundle) {
            return null;
        }
    }

    MediaSession2(@NonNull Context context, @NonNull String str, PendingIntent pendingIntent, @NonNull Executor executor, @NonNull SessionCallback sessionCallback, @NonNull Bundle bundle) {
        synchronized (MediaSession2.class) {
            List<String> list = SESSION_ID_LIST;
            if (list.contains(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            list.add(str);
        }
        this.mContext = context;
        this.mSessionId = str;
        this.mSessionActivity = pendingIntent;
        this.mCallbackExecutor = executor;
        this.mCallback = sessionCallback;
        Session2Link session2Link = new Session2Link(this);
        this.mSessionStub = session2Link;
        this.mSessionToken = new Session2Token(Process.myUid(), 0, context.getPackageName(), session2Link, bundle);
        if (SdkLevel.isAtLeastS()) {
            this.mCommunicationManager = (MediaCommunicationManager) context.getSystemService(MediaCommunicationManager.class);
            this.mMediaSessionManager = null;
        } else {
            this.mMediaSessionManager = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
            this.mCommunicationManager = null;
        }
        this.mResultHandler = new Handler(context.getMainLooper());
        this.mClosed = DEBUG;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            synchronized (this.mLock) {
                try {
                    if (this.mClosed) {
                        return;
                    }
                    this.mClosed = true;
                    List<ControllerInfo> connectedControllers = getConnectedControllers();
                    this.mConnectedControllers.clear();
                    ForegroundServiceEventCallback foregroundServiceEventCallback = this.mForegroundServiceEventCallback;
                    this.mForegroundServiceEventCallback = null;
                    synchronized (MediaSession2.class) {
                        SESSION_ID_LIST.remove(this.mSessionId);
                    }
                    if (foregroundServiceEventCallback != null) {
                        foregroundServiceEventCallback.onSessionClosed(this);
                    }
                    Iterator<ControllerInfo> it = connectedControllers.iterator();
                    while (it.hasNext()) {
                        it.next().notifyDisconnected();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    @NonNull
    public String getId() {
        return this.mSessionId;
    }

    @NonNull
    public Session2Token getToken() {
        return this.mSessionToken;
    }

    public void broadcastSessionCommand(@NonNull Session2Command session2Command, @Nullable Bundle bundle) {
        if (session2Command == null) {
            throw new IllegalArgumentException("command shouldn't be null");
        }
        Iterator<ControllerInfo> it = getConnectedControllers().iterator();
        while (it.hasNext()) {
            it.next().sendSessionCommand(session2Command, bundle, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.media.MediaSession2$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public class AnonymousClass1 extends ResultReceiver {
        final /* synthetic */ Session2Command val$command;
        final /* synthetic */ ControllerInfo val$controller;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Handler handler, ControllerInfo controllerInfo, Session2Command session2Command) {
            super(handler);
            this.val$controller = controllerInfo;
            this.val$command = session2Command;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int i, final Bundle bundle) {
            this.val$controller.receiveCommandResult(this);
            Executor executor = MediaSession2.this.mCallbackExecutor;
            final ControllerInfo controllerInfo = this.val$controller;
            final Session2Command session2Command = this.val$command;
            executor.execute(new Runnable() { // from class: android.media.MediaSession2$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MediaSession2.AnonymousClass1.this.lambda$onReceiveResult$0(controllerInfo, session2Command, i, bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceiveResult$0(ControllerInfo controllerInfo, Session2Command session2Command, int i, Bundle bundle) {
            MediaSession2 mediaSession2 = MediaSession2.this;
            mediaSession2.mCallback.onCommandResult(mediaSession2, controllerInfo, this, session2Command, new Session2Command.Result(i, bundle));
        }
    }

    @NonNull
    public Object sendSessionCommand(@NonNull ControllerInfo controllerInfo, @NonNull Session2Command session2Command, @Nullable Bundle bundle) {
        if (controllerInfo == null) {
            throw new IllegalArgumentException("controller shouldn't be null");
        }
        if (session2Command == null) {
            throw new IllegalArgumentException("command shouldn't be null");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.mResultHandler, controllerInfo, session2Command);
        controllerInfo.sendSessionCommand(session2Command, bundle, anonymousClass1);
        return anonymousClass1;
    }

    public void cancelSessionCommand(@NonNull ControllerInfo controllerInfo, @NonNull Object obj) {
        if (controllerInfo == null) {
            throw new IllegalArgumentException("controller shouldn't be null");
        }
        if (obj == null) {
            throw new IllegalArgumentException("token shouldn't be null");
        }
        controllerInfo.cancelSessionCommand(obj);
    }

    public void setPlaybackActive(boolean z) {
        synchronized (this.mLock) {
            try {
                if (this.mPlaybackActive == z) {
                    return;
                }
                this.mPlaybackActive = z;
                ForegroundServiceEventCallback foregroundServiceEventCallback = this.mForegroundServiceEventCallback;
                if (foregroundServiceEventCallback != null) {
                    foregroundServiceEventCallback.onPlaybackActiveChanged(this, z);
                }
                Iterator<ControllerInfo> it = getConnectedControllers().iterator();
                while (it.hasNext()) {
                    it.next().notifyPlaybackActiveChanged(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isPlaybackActive() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mPlaybackActive;
        }
        return z;
    }

    @NonNull
    public List<ControllerInfo> getConnectedControllers() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            arrayList.addAll(this.mConnectedControllers.values());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasCustomParcelable(@Nullable Bundle bundle) {
        Parcel obtain;
        if (bundle == null) {
            return DEBUG;
        }
        Parcel parcel = null;
        try {
            try {
                obtain = Parcel.obtain();
            } catch (BadParcelableException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            obtain.writeBundle(bundle);
            obtain.setDataPosition(0);
            Bundle readBundle = obtain.readBundle(null);
            Iterator<String> it = readBundle.keySet().iterator();
            while (it.hasNext()) {
                readBundle.get(it.next());
            }
            obtain.recycle();
            return DEBUG;
        } catch (BadParcelableException e2) {
            e = e2;
            parcel = obtain;
            Log.d(TAG, "Custom parcelable in bundle.", e);
            if (parcel == null) {
                return true;
            }
            parcel.recycle();
            return true;
        } catch (Throwable th2) {
            th = th2;
            parcel = obtain;
            if (parcel != null) {
                parcel.recycle();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isClosed() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mClosed;
        }
        return z;
    }

    SessionCallback getCallback() {
        return this.mCallback;
    }

    boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        if (SdkLevel.isAtLeastS()) {
            return this.mCommunicationManager.isTrustedForMediaControl(remoteUserInfo);
        }
        return this.mMediaSessionManager.isTrustedForMediaControl(remoteUserInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setForegroundServiceEventCallback(ForegroundServiceEventCallback foregroundServiceEventCallback) {
        synchronized (this.mLock) {
            try {
                ForegroundServiceEventCallback foregroundServiceEventCallback2 = this.mForegroundServiceEventCallback;
                if (foregroundServiceEventCallback2 == foregroundServiceEventCallback) {
                    return;
                }
                if (foregroundServiceEventCallback2 != null && foregroundServiceEventCallback != null) {
                    throw new IllegalStateException("A session cannot be added to multiple services");
                }
                this.mForegroundServiceEventCallback = foregroundServiceEventCallback;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onConnect(final Controller2Link controller2Link, int i, int i2, int i3, Bundle bundle) {
        if (i == 0) {
            i = bundle.getInt("android.media.key.PID");
        }
        MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(bundle.getString("android.media.key.PACKAGE_NAME"), i, i2);
        Bundle bundle2 = bundle.getBundle("android.media.key.CONNECTION_HINTS");
        if (bundle2 == null) {
            Log.w(TAG, "connectionHints shouldn't be null.");
            bundle2 = Bundle.EMPTY;
        } else if (hasCustomParcelable(bundle2)) {
            Log.w(TAG, "connectionHints contain custom parcelable. Ignoring.");
            bundle2 = Bundle.EMPTY;
        }
        final ControllerInfo controllerInfo = new ControllerInfo(remoteUserInfo, isTrustedForMediaControl(remoteUserInfo), controller2Link, bundle2);
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaSession2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MediaSession2.this.lambda$onConnect$0(controllerInfo, controller2Link);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnect$0(ControllerInfo controllerInfo, Controller2Link controller2Link) {
        try {
            if (isClosed()) {
                if (DEBUG) {
                    Log.d(TAG, "Rejecting connection or notifying that session is closed, controllerInfo=" + controllerInfo);
                }
                synchronized (this.mLock) {
                    this.mConnectedControllers.remove(controller2Link);
                }
                controllerInfo.notifyDisconnected();
                return;
            }
            Session2CommandGroup onConnect = this.mCallback.onConnect(this, controllerInfo);
            controllerInfo.mAllowedCommands = onConnect;
            if (onConnect == null && !controllerInfo.isTrusted()) {
                if (DEBUG) {
                    Log.d(TAG, "Rejecting connection or notifying that session is closed, controllerInfo=" + controllerInfo);
                }
                synchronized (this.mLock) {
                    this.mConnectedControllers.remove(controller2Link);
                }
                controllerInfo.notifyDisconnected();
                return;
            }
            if (controllerInfo.mAllowedCommands == null) {
                controllerInfo.mAllowedCommands = new Session2CommandGroup.Builder().build();
            }
            boolean z = DEBUG;
            if (z) {
                Log.d(TAG, "Accepting connection: " + controllerInfo);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.media.key.SESSION2LINK", this.mSessionStub);
            bundle.putParcelable("android.media.key.ALLOWED_COMMANDS", controllerInfo.mAllowedCommands);
            bundle.putBoolean("android.media.key.PLAYBACK_ACTIVE", isPlaybackActive());
            bundle.putBundle("android.media.key.TOKEN_EXTRAS", this.mSessionToken.getExtras());
            if (isClosed()) {
                if (z) {
                    Log.d(TAG, "Rejecting connection or notifying that session is closed, controllerInfo=" + controllerInfo);
                }
                synchronized (this.mLock) {
                    this.mConnectedControllers.remove(controller2Link);
                }
                controllerInfo.notifyDisconnected();
                return;
            }
            controllerInfo.notifyConnected(bundle);
            synchronized (this.mLock) {
                try {
                    if (this.mConnectedControllers.containsKey(controller2Link)) {
                        Log.w(TAG, "Controller " + controllerInfo + " has sent connection request multiple times");
                    }
                    this.mConnectedControllers.put(controller2Link, controllerInfo);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.mCallback.onPostConnect(this, controllerInfo);
            if (isClosed()) {
                if (z) {
                    Log.d(TAG, "Rejecting connection or notifying that session is closed, controllerInfo=" + controllerInfo);
                }
                synchronized (this.mLock) {
                    this.mConnectedControllers.remove(controller2Link);
                }
                controllerInfo.notifyDisconnected();
            }
        } catch (Throwable th2) {
            if (DEBUG) {
                Log.d(TAG, "Rejecting connection or notifying that session is closed, controllerInfo=" + controllerInfo);
            }
            synchronized (this.mLock) {
                this.mConnectedControllers.remove(controller2Link);
                controllerInfo.notifyDisconnected();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDisconnect(@NonNull Controller2Link controller2Link, int i) {
        final ControllerInfo remove;
        synchronized (this.mLock) {
            remove = this.mConnectedControllers.remove(controller2Link);
        }
        if (remove == null) {
            return;
        }
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaSession2$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MediaSession2.this.lambda$onDisconnect$1(remove);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisconnect$1(ControllerInfo controllerInfo) {
        this.mCallback.onDisconnected(this, controllerInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSessionCommand(@NonNull Controller2Link controller2Link, final int i, final Session2Command session2Command, final Bundle bundle, @Nullable final ResultReceiver resultReceiver) {
        final ControllerInfo controllerInfo;
        if (controller2Link == null) {
            return;
        }
        synchronized (this.mLock) {
            controllerInfo = this.mConnectedControllers.get(controller2Link);
        }
        if (controllerInfo == null) {
            return;
        }
        synchronized (this.mLock) {
            controllerInfo.addRequestedCommandSeqNumber(i);
        }
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaSession2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediaSession2.this.lambda$onSessionCommand$2(controllerInfo, i, resultReceiver, session2Command, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSessionCommand$2(ControllerInfo controllerInfo, int i, ResultReceiver resultReceiver, Session2Command session2Command, Bundle bundle) {
        if (!controllerInfo.removeRequestedCommandSeqNumber(i)) {
            if (resultReceiver != null) {
                resultReceiver.send(1, null);
                return;
            }
            return;
        }
        Session2Command.Result onSessionCommand = this.mCallback.onSessionCommand(this, controllerInfo, session2Command, bundle);
        if (resultReceiver != null) {
            if (onSessionCommand == null) {
                resultReceiver.send(1, null);
            } else {
                resultReceiver.send(onSessionCommand.getResultCode(), onSessionCommand.getResultData());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onCancelCommand(@NonNull Controller2Link controller2Link, int i) {
        ControllerInfo controllerInfo;
        synchronized (this.mLock) {
            controllerInfo = this.mConnectedControllers.get(controller2Link);
        }
        if (controllerInfo == null) {
            return;
        }
        controllerInfo.removeRequestedCommandSeqNumber(i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class Builder {
        private SessionCallback mCallback;
        private Executor mCallbackExecutor;
        private Context mContext;
        private Bundle mExtras;
        private String mId;
        private PendingIntent mSessionActivity;

        public Builder(@NonNull Context context) {
            if (context == null) {
                throw new IllegalArgumentException("context shouldn't be null");
            }
            this.mContext = context;
        }

        @NonNull
        public Builder setSessionActivity(@Nullable PendingIntent pendingIntent) {
            this.mSessionActivity = pendingIntent;
            return this;
        }

        @NonNull
        public Builder setId(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("id shouldn't be null");
            }
            this.mId = str;
            return this;
        }

        @NonNull
        public Builder setSessionCallback(@NonNull Executor executor, @NonNull SessionCallback sessionCallback) {
            this.mCallbackExecutor = executor;
            this.mCallback = sessionCallback;
            return this;
        }

        @NonNull
        public Builder setExtras(@NonNull Bundle bundle) {
            if (bundle == null) {
                throw new NullPointerException("extras shouldn't be null");
            }
            if (MediaSession2.hasCustomParcelable(bundle)) {
                throw new IllegalArgumentException("extras shouldn't contain any custom parcelables");
            }
            this.mExtras = new Bundle(bundle);
            return this;
        }

        @NonNull
        public MediaSession2 build() {
            if (this.mCallbackExecutor == null) {
                this.mCallbackExecutor = this.mContext.getMainExecutor();
            }
            if (this.mCallback == null) {
                this.mCallback = new SessionCallback() { // from class: android.media.MediaSession2.Builder.1
                };
            }
            if (this.mId == null) {
                this.mId = "";
            }
            if (this.mExtras == null) {
                this.mExtras = Bundle.EMPTY;
            }
            MediaSession2 mediaSession2 = new MediaSession2(this.mContext, this.mId, this.mSessionActivity, this.mCallbackExecutor, this.mCallback, this.mExtras);
            try {
                if (SdkLevel.isAtLeastS()) {
                    ((MediaCommunicationManager) this.mContext.getSystemService(MediaCommunicationManager.class)).notifySession2Created(mediaSession2.getToken());
                } else {
                    ((MediaSessionManager) this.mContext.getSystemService(MediaSessionManager.class)).notifySession2Created(mediaSession2.getToken());
                }
                return mediaSession2;
            } catch (Exception e) {
                mediaSession2.close();
                throw e;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class ControllerInfo {
        Session2CommandGroup mAllowedCommands;
        private final Bundle mConnectionHints;
        private final Controller2Link mControllerBinder;
        private final boolean mIsTrusted;
        private int mNextSeqNumber;
        private final MediaSessionManager.RemoteUserInfo mRemoteUserInfo;
        private final Object mLock = new Object();
        private ArrayMap<ResultReceiver, Integer> mPendingCommands = new ArrayMap<>();
        private ArraySet<Integer> mRequestedCommandSeqNumbers = new ArraySet<>();

        /* JADX INFO: Access modifiers changed from: package-private */
        public ControllerInfo(@NonNull MediaSessionManager.RemoteUserInfo remoteUserInfo, boolean z, @Nullable Controller2Link controller2Link, @NonNull Bundle bundle) {
            this.mRemoteUserInfo = remoteUserInfo;
            this.mIsTrusted = z;
            this.mControllerBinder = controller2Link;
            this.mConnectionHints = bundle;
        }

        @NonNull
        public MediaSessionManager.RemoteUserInfo getRemoteUserInfo() {
            return this.mRemoteUserInfo;
        }

        @NonNull
        public String getPackageName() {
            return this.mRemoteUserInfo.getPackageName();
        }

        public int getUid() {
            return this.mRemoteUserInfo.getUid();
        }

        @NonNull
        public Bundle getConnectionHints() {
            return new Bundle(this.mConnectionHints);
        }

        public boolean isTrusted() {
            return this.mIsTrusted;
        }

        public int hashCode() {
            return Objects.hash(this.mControllerBinder, this.mRemoteUserInfo);
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof ControllerInfo)) {
                return MediaSession2.DEBUG;
            }
            if (this == obj) {
                return true;
            }
            ControllerInfo controllerInfo = (ControllerInfo) obj;
            Controller2Link controller2Link = this.mControllerBinder;
            if (controller2Link != null || controllerInfo.mControllerBinder != null) {
                return Objects.equals(controller2Link, controllerInfo.mControllerBinder);
            }
            return this.mRemoteUserInfo.equals(controllerInfo.mRemoteUserInfo);
        }

        @NonNull
        public String toString() {
            return "ControllerInfo {pkg=" + this.mRemoteUserInfo.getPackageName() + ", uid=" + this.mRemoteUserInfo.getUid() + ", allowedCommands=" + this.mAllowedCommands + "})";
        }

        void notifyConnected(Bundle bundle) {
            Controller2Link controller2Link = this.mControllerBinder;
            if (controller2Link == null) {
                return;
            }
            try {
                controller2Link.notifyConnected(getNextSeqNumber(), bundle);
            } catch (RuntimeException unused) {
            }
        }

        void notifyDisconnected() {
            Controller2Link controller2Link = this.mControllerBinder;
            if (controller2Link == null) {
                return;
            }
            try {
                controller2Link.notifyDisconnected(getNextSeqNumber());
            } catch (RuntimeException unused) {
            }
        }

        void notifyPlaybackActiveChanged(boolean z) {
            Controller2Link controller2Link = this.mControllerBinder;
            if (controller2Link == null) {
                return;
            }
            try {
                controller2Link.notifyPlaybackActiveChanged(getNextSeqNumber(), z);
            } catch (RuntimeException unused) {
            }
        }

        void sendSessionCommand(Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) {
            if (this.mControllerBinder == null) {
                return;
            }
            try {
                int nextSeqNumber = getNextSeqNumber();
                synchronized (this.mLock) {
                    this.mPendingCommands.put(resultReceiver, Integer.valueOf(nextSeqNumber));
                }
                this.mControllerBinder.sendSessionCommand(nextSeqNumber, session2Command, bundle, resultReceiver);
            } catch (RuntimeException unused) {
                synchronized (this.mLock) {
                    this.mPendingCommands.remove(resultReceiver);
                    resultReceiver.send(-1, null);
                }
            }
        }

        void cancelSessionCommand(@NonNull Object obj) {
            Integer remove;
            if (this.mControllerBinder == null) {
                return;
            }
            synchronized (this.mLock) {
                remove = this.mPendingCommands.remove(obj);
            }
            if (remove != null) {
                this.mControllerBinder.cancelSessionCommand(remove.intValue());
            }
        }

        void receiveCommandResult(ResultReceiver resultReceiver) {
            synchronized (this.mLock) {
                this.mPendingCommands.remove(resultReceiver);
            }
        }

        void addRequestedCommandSeqNumber(int i) {
            synchronized (this.mLock) {
                this.mRequestedCommandSeqNumbers.add(Integer.valueOf(i));
            }
        }

        boolean removeRequestedCommandSeqNumber(int i) {
            boolean remove;
            synchronized (this.mLock) {
                remove = this.mRequestedCommandSeqNumbers.remove(Integer.valueOf(i));
            }
            return remove;
        }

        private int getNextSeqNumber() {
            int i;
            synchronized (this.mLock) {
                i = this.mNextSeqNumber;
                this.mNextSeqNumber = i + 1;
            }
            return i;
        }
    }
}
