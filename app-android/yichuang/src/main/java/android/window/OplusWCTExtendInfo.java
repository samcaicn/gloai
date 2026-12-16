package android.window;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class OplusWCTExtendInfo implements Parcelable {
    public static final Parcelable.Creator<OplusWCTExtendInfo> CREATOR = new Parcelable.Creator<OplusWCTExtendInfo>() { // from class: android.window.OplusWCTExtendInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusWCTExtendInfo createFromParcel(Parcel in) {
            return new OplusWCTExtendInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusWCTExtendInfo[] newArray(int size) {
            return new OplusWCTExtendInfo[size];
        }
    };
    private int mFlags;
    private boolean mForceFinishRemote;
    private boolean mInterruptTransition;
    private boolean mIsRecentTransition;
    private boolean mMinimizedToNormal;
    private long mRecentFinishSeqId;
    private boolean mRecentFinishToHome;
    private boolean mRemoteInterrupt;
    private long mStartActivitySeqId;

    public OplusWCTExtendInfo() {
        this.mRemoteInterrupt = false;
        this.mInterruptTransition = false;
        this.mIsRecentTransition = false;
        this.mForceFinishRemote = false;
        this.mRecentFinishToHome = false;
        this.mRecentFinishSeqId = 0L;
        this.mStartActivitySeqId = 0L;
        this.mMinimizedToNormal = false;
        this.mFlags = 0;
    }

    protected OplusWCTExtendInfo(Parcel in) {
        this.mRemoteInterrupt = false;
        this.mInterruptTransition = false;
        this.mIsRecentTransition = false;
        this.mForceFinishRemote = false;
        this.mRecentFinishToHome = false;
        this.mRecentFinishSeqId = 0L;
        this.mStartActivitySeqId = 0L;
        this.mMinimizedToNormal = false;
        this.mFlags = 0;
        this.mRemoteInterrupt = in.readBoolean();
        this.mInterruptTransition = in.readBoolean();
        this.mIsRecentTransition = in.readBoolean();
        this.mForceFinishRemote = in.readBoolean();
        this.mRecentFinishToHome = in.readBoolean();
        this.mRecentFinishSeqId = in.readLong();
        this.mStartActivitySeqId = in.readLong();
        this.mMinimizedToNormal = in.readBoolean();
        this.mFlags = in.readInt();
    }

    public void setRemoteInterrupt(boolean interruptAnim) {
        this.mRemoteInterrupt = interruptAnim;
    }

    public boolean getRemoteInterrupt() {
        return this.mRemoteInterrupt;
    }

    public boolean isInterruptTransition() {
        return this.mInterruptTransition;
    }

    public void setInterruptTransition(boolean interruptTransition) {
        this.mInterruptTransition = interruptTransition;
    }

    public boolean isForceFinishRemote() {
        return this.mForceFinishRemote;
    }

    public void setForceFinishRemote(boolean force) {
        this.mForceFinishRemote = force;
    }

    public boolean isRecentTransition() {
        return this.mIsRecentTransition;
    }

    public void setRecentTransition(boolean isRecentTransition) {
        this.mIsRecentTransition = isRecentTransition;
    }

    public boolean isRecentFinishToHome() {
        return this.mRecentFinishToHome;
    }

    public void setRecentFinishToHome(boolean toHome) {
        this.mRecentFinishToHome = toHome;
    }

    public void setRecentFinishSeq(long seqId) {
        this.mRecentFinishSeqId = seqId;
    }

    public long getRecentFinishSeq() {
        return this.mRecentFinishSeqId;
    }

    public void setStartActivitySeq(long seqId) {
        this.mStartActivitySeqId = seqId;
    }

    public long getStartActivitySeq() {
        return this.mStartActivitySeqId;
    }

    public void addFlags(int flags, int mask) {
        this.mFlags = (this.mFlags & (~mask)) | (flags & mask);
    }

    public void addFlags(int flags) {
        this.mFlags |= flags;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public void setMinimizedToNormal(boolean isMinimizedToNormal) {
        this.mMinimizedToNormal = isMinimizedToNormal;
    }

    public boolean isMinimizedToNormal() {
        return this.mMinimizedToNormal;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.mRemoteInterrupt);
        dest.writeBoolean(this.mInterruptTransition);
        dest.writeBoolean(this.mIsRecentTransition);
        dest.writeBoolean(this.mForceFinishRemote);
        dest.writeBoolean(this.mRecentFinishToHome);
        dest.writeLong(this.mRecentFinishSeqId);
        dest.writeLong(this.mStartActivitySeqId);
        dest.writeBoolean(this.mMinimizedToNormal);
        dest.writeInt(this.mFlags);
    }

    public String toString() {
        return "OplusWCTExtendInfo{remoteInterrupt=" + this.mRemoteInterrupt + ", interruptTransition=" + this.mInterruptTransition + ", isRecentTransition=" + this.mIsRecentTransition + ", forceFinishRemote=" + this.mForceFinishRemote + ", isRecentFinishToHome=" + this.mRecentFinishToHome + ", recentFinishSeqId=" + this.mRecentFinishSeqId + ", startActivitySeqId=" + this.mStartActivitySeqId + ", minimizedToNormal=" + this.mMinimizedToNormal + '}';
    }
}
