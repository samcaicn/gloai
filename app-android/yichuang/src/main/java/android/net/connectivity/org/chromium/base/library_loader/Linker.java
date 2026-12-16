package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.Log;
import android.net.connectivity.org.chromium.base.StreamUtil;
import android.net.connectivity.org.chromium.base.metrics.RecordHistogram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class Linker {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String BASE_LOAD_ADDRESS = "org.chromium.base.android.linker.base_load_address";
    private static final boolean DEBUG = false;
    private static final String LINKER_JNI_LIBRARY = "chromium_android_linker";
    static final String SHARED_RELROS = "org.chromium.base.android.linker.shared_relros";
    private static final String TAG = "Linker";
    private static Linker sLinkerForAssert;
    private static Natives sNativesInstance;
    protected LibInfo mLocalLibInfo;
    private LibInfo mRemoteLibInfo;
    private final Object mLock = new Object();
    boolean mRelroProducer = true;
    private int mState = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        void findMemoryRegionAtRandomAddress(LibInfo libInfo);

        boolean findRegionReservedByWebViewZygote(LibInfo libInfo);

        int getRelroSharingResult();

        boolean loadLibrary(String str, LibInfo libInfo, boolean z);

        void reserveMemoryForLibrary(LibInfo libInfo);

        boolean useRelros(long j, LibInfo libInfo);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface PreferAddress {
        public static final int FIND_RESERVED = 0;
        public static final int RESERVE_HINT = 1;
        public static final int RESERVE_RANDOM = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private @interface RelroSharingMode {
        public static final int CONSUME = 2;
        public static final int NO_SHARING = 0;
        public static final int PRODUCE = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private @interface State {
        public static final int DONE = 3;
        public static final int DONE_PROVIDE_RELRO = 2;
        public static final int INITIALIZED = 1;
        public static final int UNINITIALIZED = 0;
    }

    void pretendLibraryIsLoadedForTesting() {
        synchronized (this.mLock) {
            this.mState = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Linker() {
        sLinkerForAssert = this;
    }

    private String preferAddressToString(int a) {
        switch (a) {
            case 0:
                return "FIND_RESERVED";
            case 1:
                return "RESERVE_HINT";
            case 2:
                return "RESERVE_RANDOM";
            default:
                return String.valueOf(a);
        }
    }

    boolean isNonZeroLoadAddress(LibInfo libInfo) {
        return (libInfo == null || libInfo.mLoadAddress == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ensureInitialized(boolean asRelroProducer, int preference, long addressHint) {
        synchronized (this.mLock) {
            if (this.mState != 0) {
                return;
            }
            chooseAndReserveMemoryRange(asRelroProducer, preference, addressHint);
            this.mState = 1;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000e. Please report as an issue. */
    private void chooseAndReserveMemoryRange(boolean asRelroProducer, int preference, long addressHint) {
        this.mLocalLibInfo = new LibInfo();
        this.mRelroProducer = asRelroProducer;
        loadLinkerJniLibraryLocked();
        switch (preference) {
            case 0:
                boolean reservationFound = getLinkerJni().findRegionReservedByWebViewZygote(this.mLocalLibInfo);
                if (reservationFound && (addressHint == 0 || addressHint == this.mLocalLibInfo.mLoadAddress)) {
                    return;
                }
                break;
            case 1:
                this.mLocalLibInfo.mLoadAddress = addressHint;
                if (addressHint != 0) {
                    getLinkerJni().reserveMemoryForLibrary(this.mLocalLibInfo);
                    if (this.mLocalLibInfo.mLoadAddress != 0) {
                        return;
                    }
                }
            case 2:
                getLinkerJni().findMemoryRegionAtRandomAddress(this.mLocalLibInfo);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long extractLoadAddressFromBundle(Bundle bundle) {
        return bundle.getLong(BASE_LOAD_ADDRESS, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putLoadAddressToBundle(Bundle bundle) {
        synchronized (this.mLock) {
            if (this.mLocalLibInfo != null && this.mLocalLibInfo.mLoadAddress != 0) {
                bundle.putLong(BASE_LOAD_ADDRESS, this.mLocalLibInfo.mLoadAddress);
            }
        }
    }

    private boolean shouldAtomicallyReplaceRelroAfterLoad() {
        return (this.mRemoteLibInfo == null || this.mState != 3 || this.mLocalLibInfo.mLoadAddress == 0) ? false : true;
    }

    private void attemptLoadLibraryLocked(String library, int relroMode) {
        loadLibraryImplLocked(library, relroMode);
        if (shouldAtomicallyReplaceRelroAfterLoad()) {
            atomicReplaceRelroLocked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void loadLibrary(String library) {
        synchronized (this.mLock) {
            try {
                ensureInitializedImplicitlyAsLastResort();
                attemptLoadLibraryLocked(library, this.mRelroProducer ? 1 : 2);
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "Failed to load native library with shared RELRO, retrying without");
                try {
                    this.mLocalLibInfo.mLoadAddress = 0L;
                    attemptLoadLibraryLocked(library, 0);
                } catch (UnsatisfiedLinkError e2) {
                    Log.w(TAG, "Failed to load native library without RELRO sharing");
                    throw e2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putSharedRelrosToBundle(Bundle bundle) {
        Bundle relros = null;
        synchronized (this.mLock) {
            if (this.mState == 2) {
                relros = this.mLocalLibInfo.toBundle();
            }
            bundle.putBundle(SHARED_RELROS, relros);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void takeSharedRelrosFromBundle(Bundle bundle) {
        LibInfo newRemote;
        Bundle relros = bundle.getBundle(SHARED_RELROS);
        if (relros == null || (newRemote = LibInfo.fromBundle(relros)) == null) {
            return;
        }
        synchronized (this.mLock) {
            if (this.mRemoteLibInfo == null || this.mRemoteLibInfo.mRelroFd == -1) {
                this.mRemoteLibInfo = newRemote;
                if (this.mState == 3) {
                    atomicReplaceRelroLocked(false);
                }
            }
        }
    }

    private void loadWithoutProducingRelro(String libFilePath) {
        if (!getLinkerJni().loadLibrary(libFilePath, this.mLocalLibInfo, false)) {
            resetAndThrow(String.format("Unable to load library: %s", libFilePath), null);
        }
    }

    private void loadAndProduceSharedRelro(String libFilePath) {
        this.mLocalLibInfo.mLibFilePath = libFilePath;
        if (!getLinkerJni().loadLibrary(libFilePath, this.mLocalLibInfo, true)) {
            Log.e(TAG, "Unable to load with Linker, using the system linker instead");
            this.mLocalLibInfo.mRelroFd = -1;
        }
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroProvidedSuccessfully", this.mLocalLibInfo.mRelroFd != -1);
    }

    private void loadLibraryImplLocked(String library, int relroMode) {
        if (!"monochrome".equals(library)) {
            Log.i(TAG, "loadLibraryImplLocked: %s, relroMode=%d", library, Integer.valueOf(relroMode));
        }
        String libFilePath = System.mapLibraryName(library);
        if (relroMode == 0) {
            this.mState = 3;
        } else if (relroMode == 1) {
            loadAndProduceSharedRelro(libFilePath);
            this.mState = 2;
        } else {
            loadWithoutProducingRelro(libFilePath);
            this.mState = 3;
        }
        try {
            System.loadLibrary(library);
        } catch (UnsatisfiedLinkError e) {
            resetAndThrow("Failed at System.loadLibrary()", e);
        }
    }

    private void atomicReplaceRelroLocked(boolean relroAvailableImmediately) {
        if (this.mRemoteLibInfo.mRelroFd == -1 || this.mLocalLibInfo == null) {
            return;
        }
        getLinkerJni().useRelros(this.mLocalLibInfo.mLoadAddress, this.mRemoteLibInfo);
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroAvailableImmediately", relroAvailableImmediately);
        int status = getLinkerJni().getRelroSharingResult();
        RecordHistogram.recordEnumeratedHistogram("ChromiumAndroidLinker.RelroSharingStatus2", status, 9);
    }

    void loadLinkerJniLibraryLocked() {
        LibraryLoader.setEnvForNative();
        System.loadLibrary(LINKER_JNI_LIBRARY);
    }

    private void ensureInitializedImplicitlyAsLastResort() {
        ensureInitialized(true, 2, 0L);
    }

    private void resetAndThrow(String message, UnsatisfiedLinkError cause) {
        this.mState = 1;
        Log.e(TAG, message);
        UnsatisfiedLinkError e = new UnsatisfiedLinkError(message);
        if (cause != null) {
            e.initCause(cause);
            throw e;
        }
        throw e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class LibInfo implements Parcelable {
        public static final Parcelable.Creator<LibInfo> CREATOR = new Parcelable.Creator<LibInfo>() { // from class: android.net.connectivity.org.chromium.base.library_loader.Linker.LibInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo createFromParcel(Parcel in) {
                return new LibInfo(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo[] newArray(int size) {
                return new LibInfo[size];
            }
        };
        private static final String EXTRA_LINKER_LIB_INFO = "libinfo";
        public String mLibFilePath;
        public long mLoadAddress;
        public long mLoadSize;
        public int mRelroFd;
        public long mRelroSize;
        public long mRelroStart;

        LibInfo() {
            this.mRelroFd = -1;
        }

        LibInfo(Parcel in) {
            this.mRelroFd = -1;
            this.mLibFilePath = in.readString();
            this.mLoadAddress = in.readLong();
            this.mLoadSize = in.readLong();
            this.mRelroStart = in.readLong();
            this.mRelroSize = in.readLong();
            boolean hasRelroFd = in.readInt() != 0;
            if (hasRelroFd) {
                ParcelFileDescriptor fd = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(in);
                if (fd != null) {
                    this.mRelroFd = fd.detachFd();
                    return;
                }
                return;
            }
            this.mRelroFd = -1;
        }

        public void close() {
            if (this.mRelroFd >= 0) {
                StreamUtil.closeQuietly(ParcelFileDescriptor.adoptFd(this.mRelroFd));
                this.mRelroFd = -1;
            }
        }

        public static LibInfo fromBundle(Bundle bundle) {
            bundle.setClassLoader(Linker.class.getClassLoader());
            return (LibInfo) bundle.getParcelable(EXTRA_LINKER_LIB_INFO);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(EXTRA_LINKER_LIB_INFO, this);
            return bundle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeString(this.mLibFilePath);
            out.writeLong(this.mLoadAddress);
            out.writeLong(this.mLoadSize);
            out.writeLong(this.mRelroStart);
            out.writeLong(this.mRelroSize);
            out.writeInt(this.mRelroFd >= 0 ? 1 : 0);
            if (this.mRelroFd >= 0) {
                try {
                    ParcelFileDescriptor fd = ParcelFileDescriptor.fromFd(this.mRelroFd);
                    fd.writeToParcel(out, 0);
                    fd.close();
                } catch (IOException e) {
                    Log.e(Linker.TAG, "Can't write LibInfo file descriptor to parcel", (Throwable) e);
                }
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }
    }

    static void setLinkerNativesForTesting(Natives instance) {
        sNativesInstance = instance;
        sLinkerForAssert = null;
    }

    static Natives getLinkerJni() {
        return sNativesInstance != null ? sNativesInstance : new LinkerJni();
    }
}
