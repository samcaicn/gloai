package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.IMediaSession2Service;
import android.media.MediaController2;
import android.media.Session2Command;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public class MediaController2 implements AutoCloseable {
    private Session2CommandGroup mAllowedCommands;
    final ControllerCallback mCallback;
    private final Executor mCallbackExecutor;
    private boolean mClosed;
    private Session2Token mConnectedToken;
    private final Context mContext;
    private final Controller2Link mControllerStub;
    private final IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: android.media.MediaController2$$ExternalSyntheticLambda2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            MediaController2.this.lambda$new$0();
        }
    };
    private final Object mLock = new Object();
    private int mNextSeqNumber;
    private ArrayMap<ResultReceiver, Integer> mPendingCommands;
    private boolean mPlaybackActive;
    private ArraySet<Integer> mRequestedCommandSeqNumbers;
    private final Handler mResultHandler;
    private final SessionServiceConnection mServiceConnection;
    private Session2Link mSessionBinder;
    private final Session2Token mSessionToken;
    static final String TAG = "MediaController2";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class ControllerCallback {
        public void onCommandResult(@NonNull MediaController2 mediaController2, @NonNull Object obj, @NonNull Session2Command session2Command, @NonNull Session2Command.Result result) {
        }

        public void onConnected(@NonNull MediaController2 mediaController2, @NonNull Session2CommandGroup session2CommandGroup) {
        }

        public void onDisconnected(@NonNull MediaController2 mediaController2) {
        }

        public void onPlaybackActiveChanged(@NonNull MediaController2 mediaController2, boolean z) {
        }

        @Nullable
        public Session2Command.Result onSessionCommand(@NonNull MediaController2 mediaController2, @NonNull Session2Command session2Command, @Nullable Bundle bundle) {
            return null;
        }
    }

    MediaController2(@NonNull Context context, @NonNull Session2Token session2Token, @NonNull Bundle bundle, @NonNull Executor executor, @NonNull ControllerCallback controllerCallback) {
        boolean requestConnectToService;
        if (context == null) {
            throw new IllegalArgumentException("context shouldn't be null");
        }
        if (session2Token == null) {
            throw new IllegalArgumentException("token shouldn't be null");
        }
        this.mContext = context;
        this.mSessionToken = session2Token;
        this.mCallbackExecutor = executor == null ? context.getMainExecutor() : executor;
        this.mCallback = controllerCallback == null ? new ControllerCallback() { // from class: android.media.MediaController2.1
        } : controllerCallback;
        this.mControllerStub = new Controller2Link(this);
        this.mResultHandler = new Handler(context.getMainLooper());
        this.mNextSeqNumber = 0;
        this.mPendingCommands = new ArrayMap<>();
        this.mRequestedCommandSeqNumbers = new ArraySet<>();
        if (session2Token.getType() == 0) {
            this.mServiceConnection = null;
            requestConnectToService = requestConnectToSession(bundle);
        } else {
            this.mServiceConnection = new SessionServiceConnection(bundle);
            requestConnectToService = requestConnectToService();
        }
        if (requestConnectToService) {
            return;
        }
        lambda$new$0();
    }

    @Override // java.lang.AutoCloseable
    /* renamed from: close, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    return;
                }
                if (DEBUG) {
                    Log.d(TAG, "closing " + this);
                }
                this.mClosed = true;
                SessionServiceConnection sessionServiceConnection = this.mServiceConnection;
                if (sessionServiceConnection != null) {
                    this.mContext.unbindService(sessionServiceConnection);
                }
                Session2Link session2Link = this.mSessionBinder;
                if (session2Link != null) {
                    try {
                        session2Link.disconnect(this.mControllerStub, getNextSeqNumber());
                        this.mSessionBinder.unlinkToDeath(this.mDeathRecipient, 0);
                    } catch (RuntimeException unused) {
                    }
                }
                this.mConnectedToken = null;
                this.mPendingCommands.clear();
                this.mRequestedCommandSeqNumbers.clear();
                this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaController2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaController2.this.lambda$close$1();
                    }
                });
                this.mSessionBinder = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$1() {
        this.mCallback.onDisconnected(this);
    }

    @Nullable
    public Session2Token getConnectedToken() {
        Session2Token session2Token;
        synchronized (this.mLock) {
            session2Token = this.mConnectedToken;
        }
        return session2Token;
    }

    public boolean isPlaybackActive() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mPlaybackActive;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.media.MediaController2$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public class AnonymousClass2 extends ResultReceiver {
        final /* synthetic */ Session2Command val$command;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Handler handler, Session2Command session2Command) {
            super(handler);
            this.val$command = session2Command;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int i, final Bundle bundle) {
            synchronized (MediaController2.this.mLock) {
                MediaController2.this.mPendingCommands.remove(this);
            }
            Executor executor = MediaController2.this.mCallbackExecutor;
            final Session2Command session2Command = this.val$command;
            executor.execute(new Runnable() { // from class: android.media.MediaController2$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MediaController2.AnonymousClass2.this.lambda$onReceiveResult$0(session2Command, i, bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceiveResult$0(Session2Command session2Command, int i, Bundle bundle) {
            MediaController2 mediaController2 = MediaController2.this;
            mediaController2.mCallback.onCommandResult(mediaController2, this, session2Command, new Session2Command.Result(i, bundle));
        }
    }

    @NonNull
    public Object sendSessionCommand(@NonNull Session2Command session2Command, @Nullable Bundle bundle) {
        if (session2Command == null) {
            throw new IllegalArgumentException("command shouldn't be null");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.mResultHandler, session2Command);
        synchronized (this.mLock) {
            if (this.mSessionBinder != null) {
                int nextSeqNumber = getNextSeqNumber();
                this.mPendingCommands.put(anonymousClass2, Integer.valueOf(nextSeqNumber));
                try {
                    this.mSessionBinder.sendSessionCommand(this.mControllerStub, nextSeqNumber, session2Command, bundle, anonymousClass2);
                } catch (RuntimeException unused) {
                    this.mPendingCommands.remove(anonymousClass2);
                    anonymousClass2.send(-1, null);
                }
            }
        }
        return anonymousClass2;
    }

    public void cancelSessionCommand(@NonNull Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("token shouldn't be null");
        }
        synchronized (this.mLock) {
            try {
                if (this.mSessionBinder == null) {
                    return;
                }
                Integer remove = this.mPendingCommands.remove(obj);
                if (remove != null) {
                    this.mSessionBinder.cancelSessionCommand(this.mControllerStub, remove.intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onConnected(int i, Bundle bundle) {
        Session2Link session2Link = (Session2Link) bundle.getParcelable("android.media.key.SESSION2LINK");
        final Session2CommandGroup session2CommandGroup = (Session2CommandGroup) bundle.getParcelable("android.media.key.ALLOWED_COMMANDS");
        boolean z = bundle.getBoolean("android.media.key.PLAYBACK_ACTIVE");
        Bundle bundle2 = bundle.getBundle("android.media.key.TOKEN_EXTRAS");
        if (bundle2 == null) {
            Log.w(TAG, "extras shouldn't be null.");
            bundle2 = Bundle.EMPTY;
        } else if (MediaSession2.hasCustomParcelable(bundle2)) {
            Log.w(TAG, "extras contain custom parcelable. Ignoring.");
            bundle2 = Bundle.EMPTY;
        }
        Bundle bundle3 = bundle2;
        if (DEBUG) {
            Log.d(TAG, "notifyConnected sessionBinder=" + session2Link + ", allowedCommands=" + session2CommandGroup);
        }
        if (session2Link == null || session2CommandGroup == null) {
            lambda$new$0();
            return;
        }
        synchronized (this.mLock) {
            this.mSessionBinder = session2Link;
            this.mAllowedCommands = session2CommandGroup;
            this.mPlaybackActive = z;
            session2Link.linkToDeath(this.mDeathRecipient, 0);
            this.mConnectedToken = new Session2Token(this.mSessionToken.getUid(), 0, this.mSessionToken.getPackageName(), session2Link, bundle3);
        }
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaController2$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MediaController2.this.lambda$onConnected$2(session2CommandGroup);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$2(Session2CommandGroup session2CommandGroup) {
        this.mCallback.onConnected(this, session2CommandGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDisconnected(int i) {
        lambda$new$0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPlaybackActiveChanged(int i, final boolean z) {
        synchronized (this.mLock) {
            this.mPlaybackActive = z;
        }
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaController2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MediaController2.this.lambda$onPlaybackActiveChanged$3(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPlaybackActiveChanged$3(boolean z) {
        this.mCallback.onPlaybackActiveChanged(this, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSessionCommand(final int i, final Session2Command session2Command, final Bundle bundle, @Nullable final ResultReceiver resultReceiver) {
        synchronized (this.mLock) {
            this.mRequestedCommandSeqNumbers.add(Integer.valueOf(i));
        }
        this.mCallbackExecutor.execute(new Runnable() { // from class: android.media.MediaController2$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MediaController2.this.lambda$onSessionCommand$4(i, resultReceiver, session2Command, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSessionCommand$4(int i, ResultReceiver resultReceiver, Session2Command session2Command, Bundle bundle) {
        boolean z;
        synchronized (this.mLock) {
            z = !this.mRequestedCommandSeqNumbers.remove(Integer.valueOf(i));
        }
        if (z) {
            if (resultReceiver != null) {
                resultReceiver.send(1, null);
                return;
            }
            return;
        }
        Session2Command.Result onSessionCommand = this.mCallback.onSessionCommand(this, session2Command, bundle);
        if (resultReceiver != null) {
            if (onSessionCommand == null) {
                resultReceiver.send(1, null);
            } else {
                resultReceiver.send(onSessionCommand.getResultCode(), onSessionCommand.getResultData());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onCancelCommand(int i) {
        synchronized (this.mLock) {
            this.mRequestedCommandSeqNumbers.remove(Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNextSeqNumber() {
        int i;
        synchronized (this.mLock) {
            i = this.mNextSeqNumber;
            this.mNextSeqNumber = i + 1;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle createConnectionRequest(@NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("android.media.key.PACKAGE_NAME", this.mContext.getPackageName());
        bundle2.putInt("android.media.key.PID", Process.myPid());
        bundle2.putBundle("android.media.key.CONNECTION_HINTS", bundle);
        return bundle2;
    }

    private boolean requestConnectToSession(@NonNull Bundle bundle) {
        try {
            this.mSessionToken.getSessionLink().connect(this.mControllerStub, getNextSeqNumber(), createConnectionRequest(bundle));
            return true;
        } catch (RuntimeException e) {
            Log.w(TAG, "Failed to call connection request", e);
            return DEBUG;
        }
    }

    private boolean requestConnectToService() {
        Intent intent = new Intent(MediaSession2Service.SERVICE_INTERFACE);
        intent.setClassName(this.mSessionToken.getPackageName(), this.mSessionToken.getServiceName());
        synchronized (this.mLock) {
            try {
                if (!this.mContext.bindService(intent, this.mServiceConnection, 1)) {
                    Log.w(TAG, "bind to " + this.mSessionToken + " failed");
                    return DEBUG;
                }
                if (DEBUG) {
                    Log.d(TAG, "bind to " + this.mSessionToken + " succeeded");
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class Builder {
        private ControllerCallback mCallback;
        private Executor mCallbackExecutor;
        private Bundle mConnectionHints;
        private Context mContext;
        private Session2Token mToken;

        public Builder(@NonNull Context context, @NonNull Session2Token session2Token) {
            if (context == null) {
                throw new IllegalArgumentException("context shouldn't be null");
            }
            if (session2Token == null) {
                throw new IllegalArgumentException("token shouldn't be null");
            }
            this.mContext = context;
            this.mToken = session2Token;
        }

        @NonNull
        public Builder setConnectionHints(@NonNull Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("connectionHints shouldn't be null");
            }
            if (MediaSession2.hasCustomParcelable(bundle)) {
                throw new IllegalArgumentException("connectionHints shouldn't contain any custom parcelables");
            }
            this.mConnectionHints = new Bundle(bundle);
            return this;
        }

        @NonNull
        public Builder setControllerCallback(@NonNull Executor executor, @NonNull ControllerCallback controllerCallback) {
            if (executor == null) {
                throw new IllegalArgumentException("executor shouldn't be null");
            }
            if (controllerCallback == null) {
                throw new IllegalArgumentException("callback shouldn't be null");
            }
            this.mCallbackExecutor = executor;
            this.mCallback = controllerCallback;
            return this;
        }

        @NonNull
        public MediaController2 build() {
            if (this.mCallbackExecutor == null) {
                this.mCallbackExecutor = this.mContext.getMainExecutor();
            }
            if (this.mCallback == null) {
                this.mCallback = new ControllerCallback() { // from class: android.media.MediaController2.Builder.1
                };
            }
            if (this.mConnectionHints == null) {
                this.mConnectionHints = Bundle.EMPTY;
            }
            return new MediaController2(this.mContext, this.mToken, this.mConnectionHints, this.mCallbackExecutor, this.mCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public class SessionServiceConnection implements ServiceConnection {
        private final Bundle mConnectionHints;

        SessionServiceConnection(@Nullable Bundle bundle) {
            this.mConnectionHints = bundle;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                try {
                    if (MediaController2.DEBUG) {
                        Log.d(MediaController2.TAG, "onServiceConnected " + componentName + " " + this);
                    }
                    if (!MediaController2.this.mSessionToken.getPackageName().equals(componentName.getPackageName())) {
                        Log.wtf(MediaController2.TAG, "Expected connection to " + MediaController2.this.mSessionToken.getPackageName() + " but is connected to " + componentName);
                        MediaController2.this.lambda$new$0();
                        return;
                    }
                    IMediaSession2Service asInterface = IMediaSession2Service.Stub.asInterface(iBinder);
                    if (asInterface == null) {
                        Log.wtf(MediaController2.TAG, "Service interface is missing.");
                        MediaController2.this.lambda$new$0();
                    } else {
                        asInterface.connect(MediaController2.this.mControllerStub, MediaController2.this.getNextSeqNumber(), MediaController2.this.createConnectionRequest(this.mConnectionHints));
                    }
                } catch (RemoteException e) {
                    Log.w(MediaController2.TAG, "Service " + componentName + " has died prematurely", e);
                    MediaController2.this.lambda$new$0();
                }
            } catch (Throwable th) {
                MediaController2.this.lambda$new$0();
                throw th;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (MediaController2.DEBUG) {
                Log.w(MediaController2.TAG, "Session service " + componentName + " is disconnected.");
            }
            MediaController2.this.lambda$new$0();
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            MediaController2.this.lambda$new$0();
        }
    }
}
