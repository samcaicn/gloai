package android.view;

import android.os.Parcel;
import com.oplus.animation.LaunchViewInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RemoteAnimationTargetExtImpl implements IRemoteAnimationTargetExt {
    private boolean mInPreReady;
    private LaunchViewInfo mLaunchViewInfo;
    private RemoteAnimationTarget mRemoteAnimationTarget;
    private SurfaceControl mTaskLeash;
    private boolean mTaskNotInRecents;
    private boolean mHasMismatchBoundsTarget = false;
    private boolean mMergeBackAnimationToRecents = false;
    private boolean mIsBalAllow = false;
    private int mRequestTransitionTaskId = -1;
    private int mTransitionId = -1;

    public RemoteAnimationTargetExtImpl(Object base) {
        this.mRemoteAnimationTarget = (RemoteAnimationTarget) base;
    }

    public Object getOplusLaunchViewInfo() {
        return this.mLaunchViewInfo;
    }

    public void setOplusLaunchViewInfo(Object viewInfo) {
        this.mLaunchViewInfo = (LaunchViewInfo) viewInfo;
    }

    public SurfaceControl getTaskLeash() {
        return this.mTaskLeash;
    }

    public void setTaskLeash(SurfaceControl taskLeash) {
        this.mTaskLeash = taskLeash;
    }

    public boolean getIsBalAllow() {
        return this.mIsBalAllow;
    }

    public void setIsBalAllow(boolean isBalAllow) {
        this.mIsBalAllow = isBalAllow;
    }

    public void setMergeBackAnimationToRecents(boolean mergeBackAnimationToRecents) {
        this.mMergeBackAnimationToRecents = mergeBackAnimationToRecents;
    }

    public boolean getMergeBackAnimationToRecents() {
        return this.mMergeBackAnimationToRecents;
    }

    public void markMismatchBoundsTarget(boolean mismatchBounds) {
        this.mHasMismatchBoundsTarget = mismatchBounds;
    }

    public boolean hasMismatchBoundsTarget() {
        return this.mHasMismatchBoundsTarget;
    }

    public void setIsTaskNotInRecents(boolean inRecents) {
        this.mTaskNotInRecents = inRecents;
    }

    public boolean getIsTaskNotInRecents() {
        return this.mTaskNotInRecents;
    }

    public int getRequestTransitionTaskId() {
        return this.mRequestTransitionTaskId;
    }

    public void setRequestTransitionTaskId(int requestTransitionTaskId) {
        this.mRequestTransitionTaskId = requestTransitionTaskId;
    }

    public void setInPreReady(boolean inPreReady) {
        this.mInPreReady = inPreReady;
    }

    public boolean getInPreReady() {
        return this.mInPreReady;
    }

    public void setTransitionId(int id) {
        this.mTransitionId = id;
    }

    public int getTransitionId() {
        return this.mTransitionId;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mLaunchViewInfo, flags);
        dest.writeParcelable(this.mTaskLeash, flags);
        dest.writeBoolean(this.mHasMismatchBoundsTarget);
        dest.writeBoolean(this.mMergeBackAnimationToRecents);
        dest.writeBoolean(this.mIsBalAllow);
        dest.writeBoolean(this.mTaskNotInRecents);
        dest.writeBoolean(this.mInPreReady);
        dest.writeInt(this.mTransitionId);
        dest.writeInt(this.mRequestTransitionTaskId);
    }

    public void readFromParcel(Parcel in) {
        this.mLaunchViewInfo = (LaunchViewInfo) in.readParcelable(LaunchViewInfo.class.getClassLoader(), LaunchViewInfo.class);
        this.mTaskLeash = (SurfaceControl) in.readParcelable(SurfaceControl.class.getClassLoader(), SurfaceControl.class);
        this.mHasMismatchBoundsTarget = in.readBoolean();
        this.mMergeBackAnimationToRecents = in.readBoolean();
        this.mIsBalAllow = in.readBoolean();
        this.mTaskNotInRecents = in.readBoolean();
        this.mInPreReady = in.readBoolean();
        this.mTransitionId = in.readInt();
        this.mRequestTransitionTaskId = in.readInt();
    }
}
