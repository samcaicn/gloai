package android.window;

import android.annotation.NonNull;
import android.app.IApplicationThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.IRecentsAnimationRunner;
import android.window.IRemoteTransition;
import com.android.internal.util.AnnotationValidations;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class RemoteTransition implements Parcelable {
    public static final Parcelable.Creator<RemoteTransition> CREATOR = new Parcelable.Creator<RemoteTransition>() { // from class: android.window.RemoteTransition.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteTransition[] newArray(int size) {
            return new RemoteTransition[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteTransition createFromParcel(Parcel in) {
            return new RemoteTransition(in);
        }
    };
    private IApplicationThread mAppThread;
    private String mDebugName;
    private IRecentsAnimationRunner mRecentsAnimRunner;
    private IRemoteTransition mRemoteTransition;
    private int mUserIdTransition;

    public RemoteTransition(IRemoteTransition remoteTransition) {
        this(remoteTransition, null, null);
    }

    public RemoteTransition(IRemoteTransition remoteTransition, String debugName) {
        this(remoteTransition, null, debugName);
    }

    public IBinder asBinder() {
        return this.mRemoteTransition.asBinder();
    }

    public RemoteTransition(IRemoteTransition remoteTransition, IApplicationThread appThread, String debugName) {
        this.mUserIdTransition = -1;
        this.mRemoteTransition = remoteTransition;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mRemoteTransition);
        this.mAppThread = appThread;
        this.mDebugName = debugName;
    }

    public RemoteTransition(IRemoteTransition remoteTransition, IRecentsAnimationRunner recentAnimRunner, IApplicationThread appThread, String debugName) {
        this.mUserIdTransition = -1;
        this.mRemoteTransition = remoteTransition;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mRemoteTransition);
        this.mRecentsAnimRunner = recentAnimRunner;
        this.mAppThread = appThread;
        this.mDebugName = debugName;
    }

    public IRemoteTransition getRemoteTransition() {
        return this.mRemoteTransition;
    }

    public IRecentsAnimationRunner getRecentAnimRunner() {
        return this.mRecentsAnimRunner;
    }

    public int getUserIdTransition() {
        return this.mUserIdTransition;
    }

    public void setUserIdTransition(int userIdTransition) {
        this.mUserIdTransition = userIdTransition;
    }

    public void setRecentAnimRunner(IRecentsAnimationRunner recentAnimRunner) {
        this.mRecentsAnimRunner = recentAnimRunner;
    }

    public IApplicationThread getAppThread() {
        return this.mAppThread;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public RemoteTransition setRemoteTransition(IRemoteTransition value) {
        this.mRemoteTransition = value;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mRemoteTransition);
        return this;
    }

    public RemoteTransition setAppThread(IApplicationThread value) {
        this.mAppThread = value;
        return this;
    }

    public RemoteTransition setDebugName(String value) {
        this.mDebugName = value;
        return this;
    }

    public String toString() {
        return "RemoteTransition { remoteTransition = " + this.mRemoteTransition + ", recentAnimRunner = " + this.mRecentsAnimRunner + ", appThread = " + this.mAppThread + ", debugName = " + this.mDebugName + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        byte flg = this.mAppThread != null ? (byte) (0 | 2) : (byte) 0;
        if (this.mDebugName != null) {
            flg = (byte) (flg | 4);
        }
        if (this.mRecentsAnimRunner != null) {
            flg = (byte) (flg | 8);
        }
        dest.writeByte(flg);
        dest.writeStrongInterface(this.mRemoteTransition);
        if (this.mRecentsAnimRunner != null) {
            dest.writeStrongInterface(this.mRecentsAnimRunner);
        }
        if (this.mAppThread != null) {
            dest.writeStrongInterface(this.mAppThread);
        }
        if (this.mDebugName != null) {
            dest.writeString(this.mDebugName);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected RemoteTransition(Parcel in) {
        this.mUserIdTransition = -1;
        byte flg = in.readByte();
        IRemoteTransition remoteTransition = IRemoteTransition.Stub.asInterface(in.readStrongBinder());
        IRecentsAnimationRunner recentsAnimRunner = (flg & 8) == 0 ? null : IRecentsAnimationRunner.Stub.asInterface(in.readStrongBinder());
        IApplicationThread appThread = (flg & 2) == 0 ? null : IApplicationThread.Stub.asInterface(in.readStrongBinder());
        String debugName = (flg & 4) == 0 ? null : in.readString();
        this.mRemoteTransition = remoteTransition;
        AnnotationValidations.validate(NonNull.class, (NonNull) null, this.mRemoteTransition);
        this.mRecentsAnimRunner = recentsAnimRunner;
        this.mAppThread = appThread;
        this.mDebugName = debugName;
    }
}
