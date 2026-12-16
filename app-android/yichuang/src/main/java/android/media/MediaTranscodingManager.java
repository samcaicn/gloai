package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.annotation.SystemApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.IMediaTranscodingService;
import android.media.ITranscodingClientCallback;
import android.media.MediaTranscodingManager;
import android.media.internal.utils.build.SdkLevel;
import android.net.Uri;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.ServiceSpecificException;
import android.system.Os;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import java.io.FileNotFoundException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SystemApi
@RequiresApi(TranscodingSessionPriority.kHigh)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class MediaTranscodingManager {
    private static final float BPP = 0.25f;
    private static final int CONNECT_SERVICE_RETRY_COUNT = 100;
    private static final int INTERVAL_CONNECT_SERVICE_RETRY_MS = 40;
    private static final String TAG = "MediaTranscodingManager";
    private static MediaTranscodingManager sMediaTranscodingManager;
    private ContentResolver mContentResolver;
    private final Context mContext;
    private final String mPackageName;
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private final HashMap<Integer, TranscodingSession> mPendingTranscodingSessions = new HashMap<>();
    private final Object mLock = new Object();

    @NonNull
    @GuardedBy({"mLock"})
    private ITranscodingClient mTranscodingClient = null;
    private ITranscodingClientCallback mTranscodingClientCallback = new ITranscodingClientCallback.Stub() { // from class: android.media.MediaTranscodingManager.1
        @Override // android.media.ITranscodingClientCallback
        public void onAwaitNumberOfSessionsChanged(int i, int i2, int i3) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public ParcelFileDescriptor openFileDescriptor(String str, String str2) throws RemoteException {
            if (!str2.equals("r") && !str2.equals("w") && !str2.equals("rw")) {
                Log.e(MediaTranscodingManager.TAG, "Unsupport mode: " + str2);
                return null;
            }
            Uri parse = Uri.parse(str);
            try {
                AssetFileDescriptor openAssetFileDescriptor = MediaTranscodingManager.this.mContentResolver.openAssetFileDescriptor(parse, str2);
                if (openAssetFileDescriptor != null) {
                    return openAssetFileDescriptor.getParcelFileDescriptor();
                }
            } catch (FileNotFoundException e) {
                Log.w(MediaTranscodingManager.TAG, "Cannot find content uri: " + parse, e);
            } catch (SecurityException e2) {
                Log.w(MediaTranscodingManager.TAG, "Cannot open content uri: " + parse, e2);
            } catch (Exception e3) {
                Log.w(MediaTranscodingManager.TAG, "Unknown content uri: " + parse, e3);
            }
            return null;
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingStarted(int i) throws RemoteException {
            MediaTranscodingManager.this.updateStatus(i, 2);
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingPaused(int i) throws RemoteException {
            MediaTranscodingManager.this.updateStatus(i, 4);
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingResumed(int i) throws RemoteException {
            MediaTranscodingManager.this.updateStatus(i, 2);
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingFinished(int i, TranscodingResultParcel transcodingResultParcel) throws RemoteException {
            MediaTranscodingManager.this.handleTranscodingFinished(i, transcodingResultParcel);
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingFailed(int i, int i2) throws RemoteException {
            MediaTranscodingManager.this.handleTranscodingFailed(i, i2);
        }

        @Override // android.media.ITranscodingClientCallback
        public void onProgressUpdate(int i, int i2) throws RemoteException {
            MediaTranscodingManager.this.handleTranscodingProgressUpdate(i, i2);
        }
    };
    private final int mUid = Os.getuid();
    private final int mPid = Os.getpid();

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public interface OnTranscodingFinishedListener {
        void onTranscodingFinished(@NonNull TranscodingSession transcodingSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTranscodingFinished(int i, TranscodingResultParcel transcodingResultParcel) {
        synchronized (this.mPendingTranscodingSessions) {
            try {
                final TranscodingSession remove = this.mPendingTranscodingSessions.remove(Integer.valueOf(i));
                if (remove == null) {
                    Log.e(TAG, "Session " + i + " is not in Pendingsessions");
                    return;
                }
                remove.updateStatusAndResult(3, 2, 0);
                if (remove.mListener != null && remove.mListenerExecutor != null) {
                    remove.mListenerExecutor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaTranscodingManager.lambda$handleTranscodingFinished$0(MediaTranscodingManager.TranscodingSession.this);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleTranscodingFinished$0(TranscodingSession transcodingSession) {
        transcodingSession.mListener.onTranscodingFinished(transcodingSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTranscodingFailed(int i, int i2) {
        synchronized (this.mPendingTranscodingSessions) {
            try {
                final TranscodingSession remove = this.mPendingTranscodingSessions.remove(Integer.valueOf(i));
                if (remove == null) {
                    Log.e(TAG, "Session " + i + " is not in Pendingsessions");
                    return;
                }
                remove.updateStatusAndResult(3, 3, i2);
                if (remove.mListener != null && remove.mListenerExecutor != null) {
                    remove.mListenerExecutor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaTranscodingManager.lambda$handleTranscodingFailed$1(MediaTranscodingManager.TranscodingSession.this);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleTranscodingFailed$1(TranscodingSession transcodingSession) {
        transcodingSession.mListener.onTranscodingFinished(transcodingSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTranscodingProgressUpdate(int i, int i2) {
        synchronized (this.mPendingTranscodingSessions) {
            try {
                TranscodingSession transcodingSession = this.mPendingTranscodingSessions.get(Integer.valueOf(i));
                if (transcodingSession == null) {
                    Log.e(TAG, "Session " + i + " is not in Pendingsessions");
                    return;
                }
                transcodingSession.updateProgress(i2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private IMediaTranscodingService getService(boolean z) {
        if (!SdkLevel.isAtLeastS()) {
            return null;
        }
        int i = !z ? 1 : CONNECT_SERVICE_RETRY_COUNT;
        Log.i(TAG, "get service with retry " + i);
        for (int i2 = 1; i2 <= i; i2++) {
            Log.d(TAG, "Trying to connect to service. Try count: " + i2);
            IMediaTranscodingService asInterface = IMediaTranscodingService.Stub.asInterface(MediaFrameworkInitializer.getMediaServiceManager().getMediaTranscodingServiceRegisterer().get());
            if (asInterface != null) {
                return asInterface;
            }
            try {
                Thread.sleep(40L);
            } catch (InterruptedException unused) {
            }
        }
        Log.w(TAG, "Failed to get service");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onClientDied, reason: merged with bridge method [inline-methods] */
    public void lambda$registerClient$4() {
        synchronized (this.mLock) {
            this.mTranscodingClient = null;
        }
        this.mExecutor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MediaTranscodingManager.this.lambda$onClientDied$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClientDied$3() {
        boolean z;
        ArrayList<TranscodingSession> arrayList = new ArrayList();
        synchronized (this.mPendingTranscodingSessions) {
            try {
                Iterator<Map.Entry<Integer, TranscodingSession>> it = this.mPendingTranscodingSessions.entrySet().iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, TranscodingSession> next = it.next();
                    final TranscodingSession value = next.getValue();
                    if (value.getStatus() == 2) {
                        value.updateStatusAndResult(3, 3, 2);
                        this.mPendingTranscodingSessions.remove(next.getKey());
                        if (value.mListener != null && value.mListenerExecutor != null) {
                            Log.i(TAG, "Notify client session failed");
                            value.mListenerExecutor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MediaTranscodingManager.lambda$onClientDied$2(MediaTranscodingManager.TranscodingSession.this);
                                }
                            });
                        }
                    } else if (value.getStatus() == 1 || value.getStatus() == 4) {
                        arrayList.add(value);
                    }
                }
            } finally {
            }
        }
        IMediaTranscodingService service = getService(true);
        if (service != null) {
            synchronized (this.mLock) {
                ITranscodingClient registerClient = registerClient(service);
                this.mTranscodingClient = registerClient;
                if (registerClient == null) {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        for (TranscodingSession transcodingSession : arrayList) {
            if (!z) {
                handleTranscodingFailed(transcodingSession.getSessionId(), 0);
            }
            try {
                transcodingSession.retryInternal(false);
            } catch (Exception unused) {
                handleTranscodingFailed(transcodingSession.getSessionId(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onClientDied$2(TranscodingSession transcodingSession) {
        transcodingSession.mListener.onTranscodingFinished(transcodingSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatus(int i, int i2) {
        synchronized (this.mPendingTranscodingSessions) {
            try {
                TranscodingSession transcodingSession = this.mPendingTranscodingSessions.get(Integer.valueOf(i));
                if (transcodingSession == null) {
                    Log.e(TAG, "Session " + i + " is not in Pendingsessions");
                    return;
                }
                transcodingSession.updateStatus(i2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private ITranscodingClient registerClient(IMediaTranscodingService iMediaTranscodingService) {
        synchronized (this.mLock) {
            try {
                ITranscodingClientCallback iTranscodingClientCallback = this.mTranscodingClientCallback;
                String str = this.mPackageName;
                ITranscodingClient registerClient = iMediaTranscodingService.registerClient(iTranscodingClientCallback, str, str);
                this.mTranscodingClient = registerClient;
                if (registerClient != null) {
                    registerClient.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: android.media.MediaTranscodingManager$$ExternalSyntheticLambda2
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            MediaTranscodingManager.this.lambda$registerClient$4();
                        }
                    }, 0);
                }
            } catch (Exception e) {
                Log.e(TAG, "Failed to register new client due to exception " + e);
                this.mTranscodingClient = null;
            }
        }
        return this.mTranscodingClient;
    }

    public MediaTranscodingManager(@NonNull Context context) {
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mPackageName = context.getPackageName();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class TranscodingRequest {
        public static final int PRIORITY_OFFLINE = 2;
        public static final int PRIORITY_REALTIME = 1;
        public static final int PRIORITY_UNKNOWN = 0;
        public static final int TRANSCODING_TYPE_IMAGE = 2;
        public static final int TRANSCODING_TYPE_UNKNOWN = 0;
        public static final int TRANSCODING_TYPE_VIDEO = 1;
        private int mClientPid;
        private int mClientUid;

        @Nullable
        private ParcelFileDescriptor mDestinationFileDescriptor;

        @NonNull
        private Uri mDestinationUri;

        @Nullable
        private MediaFormat mImageFormat;
        private int mPriority;

        @Nullable
        private ParcelFileDescriptor mSourceFileDescriptor;

        @NonNull
        private Uri mSourceUri;

        @VisibleForTesting
        private TranscodingTestConfig mTestConfig;
        private int mType;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public @interface TranscodingPriority {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public @interface TranscodingType {
        }

        abstract void writeFormatToParcel(TranscodingRequestParcel transcodingRequestParcel);

        TranscodingRequest() {
            this.mClientUid = -1;
            this.mClientPid = -1;
            this.mType = 0;
            this.mPriority = 0;
            this.mImageFormat = null;
            this.mTestConfig = null;
        }

        private TranscodingRequest(Builder builder) {
            this.mClientUid = -1;
            this.mClientPid = -1;
            this.mType = 0;
            this.mPriority = 0;
            this.mImageFormat = null;
            this.mTestConfig = null;
            this.mSourceUri = builder.mSourceUri;
            this.mSourceFileDescriptor = builder.mSourceFileDescriptor;
            this.mDestinationUri = builder.mDestinationUri;
            this.mDestinationFileDescriptor = builder.mDestinationFileDescriptor;
            this.mClientUid = builder.mClientUid;
            this.mClientPid = builder.mClientPid;
            this.mPriority = builder.mPriority;
            this.mType = builder.mType;
            this.mTestConfig = builder.mTestConfig;
        }

        public int getType() {
            return this.mType;
        }

        @NonNull
        public Uri getSourceUri() {
            return this.mSourceUri;
        }

        @Nullable
        public ParcelFileDescriptor getSourceFileDescriptor() {
            return this.mSourceFileDescriptor;
        }

        public int getClientUid() {
            return this.mClientUid;
        }

        public int getClientPid() {
            return this.mClientPid;
        }

        @NonNull
        public Uri getDestinationUri() {
            return this.mDestinationUri;
        }

        @Nullable
        public ParcelFileDescriptor getDestinationFileDescriptor() {
            return this.mDestinationFileDescriptor;
        }

        public int getPriority() {
            return this.mPriority;
        }

        @Nullable
        public TranscodingTestConfig getTestConfig() {
            return this.mTestConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public TranscodingRequestParcel writeToParcel(@NonNull Context context) {
            TranscodingRequestParcel transcodingRequestParcel = new TranscodingRequestParcel();
            if (this.mPriority == 2) {
                transcodingRequestParcel.priority = 0;
            } else {
                transcodingRequestParcel.priority = 21;
            }
            transcodingRequestParcel.transcodingType = this.mType;
            transcodingRequestParcel.sourceFilePath = this.mSourceUri.toString();
            transcodingRequestParcel.sourceFd = this.mSourceFileDescriptor;
            transcodingRequestParcel.destinationFilePath = this.mDestinationUri.toString();
            transcodingRequestParcel.destinationFd = this.mDestinationFileDescriptor;
            int i = this.mClientUid;
            transcodingRequestParcel.clientUid = i;
            transcodingRequestParcel.clientPid = this.mClientPid;
            if (i < 0) {
                transcodingRequestParcel.clientPackageName = context.getPackageName();
            } else {
                String nameForUid = context.getPackageManager().getNameForUid(this.mClientUid);
                if (nameForUid == null) {
                    Log.w(MediaTranscodingManager.TAG, "Failed to find package for uid: " + this.mClientUid);
                    nameForUid = "Unavailable";
                }
                transcodingRequestParcel.clientPackageName = nameForUid;
            }
            writeFormatToParcel(transcodingRequestParcel);
            TranscodingTestConfig transcodingTestConfig = this.mTestConfig;
            if (transcodingTestConfig != null) {
                transcodingRequestParcel.isForTesting = true;
                transcodingRequestParcel.testConfig = transcodingTestConfig;
            }
            return transcodingRequestParcel;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public static abstract class Builder<T extends Builder<T>> {
            private int mClientPid;
            private int mClientUid;

            @Nullable
            private ParcelFileDescriptor mDestinationFileDescriptor;

            @NonNull
            private Uri mDestinationUri;
            private int mPriority;

            @Nullable
            private ParcelFileDescriptor mSourceFileDescriptor;

            @NonNull
            private Uri mSourceUri;
            private TranscodingTestConfig mTestConfig;
            private int mType;

            abstract T self();

            private Builder(int i, @NonNull Uri uri, @NonNull Uri uri2) {
                this.mSourceFileDescriptor = null;
                this.mDestinationFileDescriptor = null;
                this.mClientUid = -1;
                this.mClientPid = -1;
                this.mPriority = 0;
                this.mType = i;
                if (uri != null) {
                    Uri uri3 = Uri.EMPTY;
                    if (!uri3.equals(uri)) {
                        this.mSourceUri = uri;
                        if (uri2 == null || uri3.equals(uri2)) {
                            throw new IllegalArgumentException("You must specify a non-empty destination Uri.");
                        }
                        this.mDestinationUri = uri2;
                        return;
                    }
                }
                throw new IllegalArgumentException("You must specify a non-empty source Uri.");
            }

            @NonNull
            public T setSourceFileDescriptor(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
                if (parcelFileDescriptor == null || parcelFileDescriptor.getFd() < 0) {
                    throw new IllegalArgumentException("Invalid source descriptor.");
                }
                this.mSourceFileDescriptor = parcelFileDescriptor;
                return self();
            }

            @NonNull
            public T setDestinationFileDescriptor(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
                if (parcelFileDescriptor == null || parcelFileDescriptor.getFd() < 0) {
                    throw new IllegalArgumentException("Invalid destination descriptor.");
                }
                this.mDestinationFileDescriptor = parcelFileDescriptor;
                return self();
            }

            @NonNull
            public T setClientUid(int i) {
                if (i < 0) {
                    throw new IllegalArgumentException("Invalid Uid");
                }
                this.mClientUid = i;
                return self();
            }

            @NonNull
            public T setClientPid(int i) {
                if (i < 0) {
                    throw new IllegalArgumentException("Invalid pid");
                }
                this.mClientPid = i;
                return self();
            }

            @NonNull
            public T setPriority(int i) {
                if (i != 2 && i != 1) {
                    throw new IllegalArgumentException("Invalid priority: " + i);
                }
                this.mPriority = i;
                return self();
            }

            @NonNull
            @VisibleForTesting
            public T setTestConfig(@NonNull TranscodingTestConfig transcodingTestConfig) {
                this.mTestConfig = transcodingTestConfig;
                return self();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public static abstract class MediaFormatResolver {

            @NonNull
            private ApplicationMediaCapabilities mClientCaps;

            abstract boolean shouldTranscode();

            MediaFormatResolver() {
            }

            MediaFormatResolver(@NonNull ApplicationMediaCapabilities applicationMediaCapabilities) {
                if (applicationMediaCapabilities == null) {
                    throw new IllegalArgumentException("Client capabilities must not be null");
                }
                this.mClientCaps = applicationMediaCapabilities;
            }

            @NonNull
            ApplicationMediaCapabilities getClientCapabilities() {
                return this.mClientCaps;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public static class VideoFormatResolver extends MediaFormatResolver {
            private static final int BIT_RATE = 20000000;
            private MediaFormat mSrcAudioFormatHint;
            private MediaFormat mSrcVideoFormatHint;

            private static int getDefaultBitrate(int i, int i2, float f) {
                return (int) (i * i2 * f * MediaTranscodingManager.BPP);
            }

            public VideoFormatResolver(@NonNull ApplicationMediaCapabilities applicationMediaCapabilities, @NonNull MediaFormat mediaFormat) {
                super(applicationMediaCapabilities);
                this.mSrcVideoFormatHint = mediaFormat;
            }

            VideoFormatResolver(@NonNull ApplicationMediaCapabilities applicationMediaCapabilities, @NonNull MediaFormat mediaFormat, @NonNull MediaFormat mediaFormat2) {
                super(applicationMediaCapabilities);
                this.mSrcVideoFormatHint = mediaFormat;
                this.mSrcAudioFormatHint = mediaFormat2;
            }

            @Override // android.media.MediaTranscodingManager.TranscodingRequest.MediaFormatResolver
            public boolean shouldTranscode() {
                return !getClientCapabilities().isVideoMimeTypeSupported("video/hevc") && "video/hevc".equals(this.mSrcVideoFormatHint.getString("mime"));
            }

            @Nullable
            public MediaFormat resolveVideoFormat() {
                if (!shouldTranscode()) {
                    return null;
                }
                MediaFormat mediaFormat = new MediaFormat(this.mSrcVideoFormatHint);
                mediaFormat.setString("mime", "video/avc");
                int integer = this.mSrcVideoFormatHint.getInteger("width", -1);
                int integer2 = this.mSrcVideoFormatHint.getInteger("height", -1);
                if (integer <= 0 || integer2 <= 0) {
                    throw new IllegalArgumentException("Source Width and height must be larger than 0");
                }
                float floatValue = this.mSrcVideoFormatHint.getNumber("frame-rate", Double.valueOf(30.0d)).floatValue();
                if (floatValue <= 0.0f) {
                    throw new IllegalArgumentException("frameRate must be larger than 0");
                }
                mediaFormat.setInteger("bitrate", getAVCBitrate(integer, integer2, floatValue));
                return mediaFormat;
            }

            private static int getAVCBitrate(int i, int i2, float f) {
                CamcorderProfile camcorderProfile;
                int i3;
                int[] iArr = {0, 1};
                int[] iArr2 = {8, 6, 5, 4, 0};
                int i4 = -1;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = iArr[i5];
                    int i7 = 0;
                    while (true) {
                        if (i7 < 5) {
                            int i8 = iArr2[i7];
                            if (CamcorderProfile.hasProfile(i6, i8) && (((i == (i3 = (camcorderProfile = CamcorderProfile.get(i6, i8)).videoFrameWidth) && i2 == camcorderProfile.videoFrameHeight) || (i2 == i3 && i == camcorderProfile.videoFrameHeight)) && ((int) f) == camcorderProfile.videoFrameRate && camcorderProfile.videoCodec == 2)) {
                                int i9 = camcorderProfile.videoBitRate;
                                if (i4 < i9) {
                                    i4 = i9;
                                }
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (i4 == -1) {
                    Log.w(MediaTranscodingManager.TAG, "Failed to find CamcorderProfile for w: " + i + "h: " + i2 + " fps: " + f);
                    i4 = getDefaultBitrate(i, i2, f);
                }
                Log.d(MediaTranscodingManager.TAG, "Using bitrate " + i4 + " for " + i + " " + i2 + " " + f);
                return i4;
            }

            @Nullable
            public MediaFormat resolveAudioFormat() {
                shouldTranscode();
                return null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class VideoTranscodingRequest extends TranscodingRequest {

        @Nullable
        private MediaFormat mAudioTrackFormat;

        @Nullable
        private MediaFormat mVideoTrackFormat;

        private VideoTranscodingRequest(Builder builder) {
            super(builder);
            this.mVideoTrackFormat = null;
            this.mAudioTrackFormat = null;
            this.mVideoTrackFormat = builder.mVideoTrackFormat;
            this.mAudioTrackFormat = builder.mAudioTrackFormat;
        }

        @NonNull
        public MediaFormat getVideoTrackFormat() {
            return this.mVideoTrackFormat;
        }

        @Override // android.media.MediaTranscodingManager.TranscodingRequest
        void writeFormatToParcel(TranscodingRequestParcel transcodingRequestParcel) {
            transcodingRequestParcel.requestedVideoTrackFormat = convertToVideoTrackFormat(this.mVideoTrackFormat);
        }

        private static TranscodingVideoTrackFormat convertToVideoTrackFormat(MediaFormat mediaFormat) {
            if (mediaFormat == null) {
                throw new IllegalArgumentException("Invalid MediaFormat");
            }
            TranscodingVideoTrackFormat transcodingVideoTrackFormat = new TranscodingVideoTrackFormat();
            if (mediaFormat.containsKey("mime")) {
                String string = mediaFormat.getString("mime");
                if ("video/avc".equals(string)) {
                    transcodingVideoTrackFormat.codecType = 1;
                } else if ("video/hevc".equals(string)) {
                    transcodingVideoTrackFormat.codecType = 2;
                } else {
                    throw new UnsupportedOperationException("Only support transcode to avc/hevc");
                }
            }
            if (mediaFormat.containsKey("bitrate")) {
                int integer = mediaFormat.getInteger("bitrate");
                if (integer <= 0) {
                    throw new IllegalArgumentException("Bitrate must be larger than 0");
                }
                transcodingVideoTrackFormat.bitrateBps = integer;
            }
            if (mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
                int integer2 = mediaFormat.getInteger("width");
                int integer3 = mediaFormat.getInteger("height");
                if (integer2 <= 0 || integer3 <= 0) {
                    throw new IllegalArgumentException("Width and height must be larger than 0");
                }
                transcodingVideoTrackFormat.width = integer2;
                transcodingVideoTrackFormat.height = integer3;
            }
            if (mediaFormat.containsKey("profile")) {
                int integer4 = mediaFormat.getInteger("profile");
                if (integer4 <= 0) {
                    throw new IllegalArgumentException("Invalid codec profile");
                }
                transcodingVideoTrackFormat.profile = integer4;
            }
            if (mediaFormat.containsKey("level")) {
                int integer5 = mediaFormat.getInteger("level");
                if (integer5 <= 0) {
                    throw new IllegalArgumentException("Invalid codec level");
                }
                transcodingVideoTrackFormat.level = integer5;
            }
            return transcodingVideoTrackFormat;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public static final class Builder extends TranscodingRequest.Builder<Builder> {

            @Nullable
            private MediaFormat mAudioTrackFormat;

            @Nullable
            private MediaFormat mVideoTrackFormat;

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            public Builder self() {
                return this;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.media.MediaTranscodingManager$TranscodingRequest$Builder, android.media.MediaTranscodingManager$VideoTranscodingRequest$Builder] */
            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            public /* bridge */ /* synthetic */ Builder setPriority(int i) {
                return super.setPriority(i);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.media.MediaTranscodingManager$TranscodingRequest$Builder, android.media.MediaTranscodingManager$VideoTranscodingRequest$Builder] */
            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            @VisibleForTesting
            public /* bridge */ /* synthetic */ Builder setTestConfig(@NonNull TranscodingTestConfig transcodingTestConfig) {
                return super.setTestConfig(transcodingTestConfig);
            }

            public Builder(@NonNull Uri uri, @NonNull Uri uri2, @NonNull MediaFormat mediaFormat) {
                super(1, uri, uri2);
                this.mVideoTrackFormat = null;
                this.mAudioTrackFormat = null;
                setVideoTrackFormat(mediaFormat);
            }

            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            public Builder setClientUid(int i) {
                super.setClientUid(i);
                return self();
            }

            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            public Builder setClientPid(int i) {
                super.setClientPid(i);
                return self();
            }

            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            public Builder setSourceFileDescriptor(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
                super.setSourceFileDescriptor(parcelFileDescriptor);
                return self();
            }

            @Override // android.media.MediaTranscodingManager.TranscodingRequest.Builder
            @NonNull
            public Builder setDestinationFileDescriptor(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
                super.setDestinationFileDescriptor(parcelFileDescriptor);
                return self();
            }

            private void setVideoTrackFormat(@NonNull MediaFormat mediaFormat) {
                if (mediaFormat == null) {
                    throw new IllegalArgumentException("videoFormat must not be null");
                }
                String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : null;
                if (string == null || !string.startsWith("video/")) {
                    throw new IllegalArgumentException("Invalid video format: wrong mime type");
                }
                this.mVideoTrackFormat = mediaFormat;
            }

            @NonNull
            public VideoTranscodingRequest build() {
                return new VideoTranscodingRequest(this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class TranscodingSession {
        public static final int ERROR_DROPPED_BY_SERVICE = 1;
        public static final int ERROR_NONE = 0;
        public static final int ERROR_SERVICE_DIED = 2;
        public static final int RESULT_CANCELED = 4;
        public static final int RESULT_ERROR = 3;
        public static final int RESULT_NONE = 1;
        public static final int RESULT_SUCCESS = 2;
        public static final int STATUS_FINISHED = 3;
        public static final int STATUS_PAUSED = 4;
        public static final int STATUS_PENDING = 1;
        public static final int STATUS_RUNNING = 2;

        @GuardedBy({"mLock"})
        private int mErrorCode;

        @GuardedBy({"mLock"})
        private boolean mHasRetried;
        private OnTranscodingFinishedListener mListener;
        private Executor mListenerExecutor;
        private final Object mLock;
        private final MediaTranscodingManager mManager;

        @GuardedBy({"mLock"})
        private int mProgress;

        @GuardedBy({"mLock"})
        private Executor mProgressUpdateExecutor;

        @GuardedBy({"mLock"})
        private int mProgressUpdateInterval;

        @GuardedBy({"mLock"})
        private OnProgressUpdateListener mProgressUpdateListener;
        private final TranscodingRequest mRequest;

        @GuardedBy({"mLock"})
        private int mResult;
        private int mSessionId;

        @GuardedBy({"mLock"})
        private int mStatus;

        @FunctionalInterface
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public interface OnProgressUpdateListener {
            void onProgressUpdate(@NonNull TranscodingSession transcodingSession, int i);
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public @interface Result {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public @interface Status {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public @interface TranscodingSessionErrorCode {
        }

        private TranscodingSession(@NonNull MediaTranscodingManager mediaTranscodingManager, @NonNull TranscodingRequest transcodingRequest, @NonNull TranscodingSessionParcel transcodingSessionParcel, @NonNull Executor executor, @NonNull OnTranscodingFinishedListener onTranscodingFinishedListener) {
            this.mSessionId = -1;
            this.mLock = new Object();
            this.mProgressUpdateExecutor = null;
            this.mProgressUpdateListener = null;
            this.mProgress = 0;
            this.mProgressUpdateInterval = 0;
            this.mStatus = 1;
            this.mResult = 1;
            this.mErrorCode = 0;
            this.mHasRetried = false;
            Objects.requireNonNull(mediaTranscodingManager, "manager must not be null");
            Objects.requireNonNull(transcodingSessionParcel, "parcel must not be null");
            Objects.requireNonNull(executor, "listenerExecutor must not be null");
            Objects.requireNonNull(onTranscodingFinishedListener, "listener must not be null");
            this.mManager = mediaTranscodingManager;
            this.mSessionId = transcodingSessionParcel.sessionId;
            this.mListenerExecutor = executor;
            this.mListener = onTranscodingFinishedListener;
            this.mRequest = transcodingRequest;
        }

        public void setOnProgressUpdateListener(@NonNull Executor executor, @NonNull OnProgressUpdateListener onProgressUpdateListener) {
            synchronized (this.mLock) {
                Objects.requireNonNull(executor, "listenerExecutor must not be null");
                Objects.requireNonNull(onProgressUpdateListener, "listener must not be null");
                this.mProgressUpdateExecutor = executor;
                this.mProgressUpdateListener = onProgressUpdateListener;
            }
        }

        public void clearOnProgressUpdateListener() {
            synchronized (this.mLock) {
                this.mProgressUpdateExecutor = null;
                this.mProgressUpdateListener = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateStatusAndResult(int i, int i2, int i3) {
            synchronized (this.mLock) {
                this.mStatus = i;
                this.mResult = i2;
                this.mErrorCode = i3;
            }
        }

        public int getErrorCode() {
            int i;
            synchronized (this.mLock) {
                i = this.mErrorCode;
            }
            return i;
        }

        public boolean retry() {
            return retryInternal(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean retryInternal(boolean z) {
            synchronized (this.mLock) {
                try {
                    int i = this.mStatus;
                    if (i == 1 || i == 2) {
                        throw new UnsupportedOperationException("Failed to retry as session is in processing");
                    }
                    if (this.mHasRetried) {
                        throw new UnsupportedOperationException("Session has been retried already");
                    }
                    ITranscodingClient transcodingClient = this.mManager.getTranscodingClient();
                    if (transcodingClient == null) {
                        Log.e(MediaTranscodingManager.TAG, "Service rebooting. Try again later");
                        return false;
                    }
                    synchronized (this.mManager.mPendingTranscodingSessions) {
                        try {
                            TranscodingSessionParcel transcodingSessionParcel = new TranscodingSessionParcel();
                            if (!transcodingClient.submitRequest(this.mRequest.writeToParcel(this.mManager.mContext), transcodingSessionParcel)) {
                                this.mHasRetried = true;
                                throw new UnsupportedOperationException("Failed to enqueue request");
                            }
                            this.mSessionId = transcodingSessionParcel.sessionId;
                            this.mManager.mPendingTranscodingSessions.put(Integer.valueOf(this.mSessionId), this);
                            this.mStatus = 1;
                            this.mHasRetried = z;
                        } catch (RemoteException unused) {
                            return false;
                        }
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void cancel() {
            synchronized (this.mLock) {
                if (this.mStatus != 3) {
                    try {
                        ITranscodingClient transcodingClient = this.mManager.getTranscodingClient();
                        if (transcodingClient != null) {
                            transcodingClient.cancelSession(this.mSessionId);
                        }
                    } catch (RemoteException e) {
                        Log.e(MediaTranscodingManager.TAG, "Failed to cancel the session due to exception:  " + e);
                    }
                    this.mStatus = 3;
                    this.mResult = 4;
                    this.mListenerExecutor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$TranscodingSession$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaTranscodingManager.TranscodingSession.this.lambda$cancel$0();
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$cancel$0() {
            this.mListener.onTranscodingFinished(this);
        }

        public int getProgress() {
            int i;
            synchronized (this.mLock) {
                i = this.mProgress;
            }
            return i;
        }

        public int getStatus() {
            int i;
            synchronized (this.mLock) {
                i = this.mStatus;
            }
            return i;
        }

        public boolean addClientUid(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Invalid Uid");
            }
            ITranscodingClient transcodingClient = this.mManager.getTranscodingClient();
            if (transcodingClient == null) {
                Log.e(MediaTranscodingManager.TAG, "Service is dead...");
                return false;
            }
            try {
                if (transcodingClient.addClientUid(this.mSessionId, i)) {
                    return true;
                }
                Log.e(MediaTranscodingManager.TAG, "Failed to add client uid");
                return false;
            } catch (Exception e) {
                Log.e(MediaTranscodingManager.TAG, "Failed to get client uids due to " + e);
                return false;
            }
        }

        @NonNull
        public List<Integer> getClientUids() {
            ArrayList arrayList = new ArrayList();
            ITranscodingClient transcodingClient = this.mManager.getTranscodingClient();
            if (transcodingClient == null) {
                Log.e(MediaTranscodingManager.TAG, "Service is dead...");
                return arrayList;
            }
            try {
                for (int i : transcodingClient.getClientUids(this.mSessionId)) {
                    arrayList.add(Integer.valueOf(i));
                }
            } catch (Exception e) {
                Log.e(MediaTranscodingManager.TAG, "Failed to get client uids due to " + e);
            }
            return arrayList;
        }

        public int getSessionId() {
            return this.mSessionId;
        }

        public int getResult() {
            int i;
            synchronized (this.mLock) {
                i = this.mResult;
            }
            return i;
        }

        public String toString() {
            String str;
            String str2;
            int i = this.mResult;
            if (i == 1) {
                str = "RESULT_NONE";
            } else if (i == 2) {
                str = "RESULT_SUCCESS";
            } else if (i == 3) {
                str = "RESULT_ERROR(" + this.mErrorCode + ")";
            } else if (i == 4) {
                str = "RESULT_CANCELED";
            } else {
                str = String.valueOf(i);
            }
            int i2 = this.mStatus;
            if (i2 == 1) {
                str2 = "STATUS_PENDING";
            } else if (i2 == 2) {
                str2 = "STATUS_RUNNING";
            } else if (i2 == 3) {
                str2 = "STATUS_FINISHED";
            } else if (i2 == 4) {
                str2 = "STATUS_PAUSED";
            } else {
                str2 = String.valueOf(i2);
            }
            return String.format(" session: {id: %d, status: %s, result: %s, progress: %d}", Integer.valueOf(this.mSessionId), str2, str, Integer.valueOf(this.mProgress));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateProgress(final int i) {
            final OnProgressUpdateListener onProgressUpdateListener;
            synchronized (this.mLock) {
                try {
                    this.mProgress = i;
                    Executor executor = this.mProgressUpdateExecutor;
                    if (executor != null && (onProgressUpdateListener = this.mProgressUpdateListener) != null) {
                        executor.execute(new Runnable() { // from class: android.media.MediaTranscodingManager$TranscodingSession$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                MediaTranscodingManager.TranscodingSession.this.lambda$updateProgress$1(onProgressUpdateListener, i);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateProgress$1(OnProgressUpdateListener onProgressUpdateListener, int i) {
            onProgressUpdateListener.onProgressUpdate(this, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateStatus(int i) {
            synchronized (this.mLock) {
                this.mStatus = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ITranscodingClient getTranscodingClient() {
        ITranscodingClient iTranscodingClient;
        synchronized (this.mLock) {
            iTranscodingClient = this.mTranscodingClient;
        }
        return iTranscodingClient;
    }

    @Nullable
    public TranscodingSession enqueueRequest(@NonNull TranscodingRequest transcodingRequest, @NonNull Executor executor, @NonNull OnTranscodingFinishedListener onTranscodingFinishedListener) {
        Log.i(TAG, "enqueueRequest called.");
        Objects.requireNonNull(transcodingRequest, "transcodingRequest must not be null");
        Objects.requireNonNull(executor, "listenerExecutor must not be null");
        Objects.requireNonNull(onTranscodingFinishedListener, "listener must not be null");
        TranscodingRequestParcel writeToParcel = transcodingRequest.writeToParcel(this.mContext);
        Log.i(TAG, "Getting transcoding request " + transcodingRequest.getSourceUri());
        try {
            TranscodingSessionParcel transcodingSessionParcel = new TranscodingSessionParcel();
            synchronized (this.mPendingTranscodingSessions) {
                synchronized (this.mLock) {
                    if (this.mTranscodingClient == null) {
                        IMediaTranscodingService service = getService(false);
                        if (service == null) {
                            Log.w(TAG, "Service rebooting. Try again later");
                            return null;
                        }
                        ITranscodingClient registerClient = registerClient(service);
                        this.mTranscodingClient = registerClient;
                        if (registerClient == null) {
                            Log.w(TAG, "Service rebooting. Try again later");
                            return null;
                        }
                    }
                    if (!this.mTranscodingClient.submitRequest(writeToParcel, transcodingSessionParcel)) {
                        throw new UnsupportedOperationException("Failed to enqueue request");
                    }
                    TranscodingSession transcodingSession = new TranscodingSession(transcodingRequest, transcodingSessionParcel, executor, onTranscodingFinishedListener);
                    this.mPendingTranscodingSessions.put(Integer.valueOf(transcodingSession.getSessionId()), transcodingSession);
                    return transcodingSession;
                }
            }
        } catch (RemoteException unused) {
            Log.w(TAG, "Service rebooting. Try again later");
            return null;
        } catch (ServiceSpecificException e) {
            throw new UnsupportedOperationException("Failed to submit request to Transcoding service. Error: " + e);
        }
    }
}
