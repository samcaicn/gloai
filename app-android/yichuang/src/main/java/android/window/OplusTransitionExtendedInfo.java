package android.window;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.IRecentsAnimationController;
import android.view.SurfaceControl;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class OplusTransitionExtendedInfo implements Parcelable {
    public static final Parcelable.Creator<OplusTransitionExtendedInfo> CREATOR = new Parcelable.Creator<OplusTransitionExtendedInfo>() { // from class: android.window.OplusTransitionExtendedInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusTransitionExtendedInfo createFromParcel(Parcel in) {
            return new OplusTransitionExtendedInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusTransitionExtendedInfo[] newArray(int size) {
            return new OplusTransitionExtendedInfo[size];
        }
    };
    private static final int POSITION_ARRAY_SIZE = 4;
    private int mAbortTransitionOnShellReason;
    private int[] mAnimStartingPosition;
    private String mAnimationStylePackageName;
    private boolean mAssistScreenShowing;
    private boolean mAvoidInterceptKeyEventToHome;
    private boolean mHasMismatchBoundsTarget;
    private boolean mInOplusCompatMode;
    private boolean mInPreReady;
    private boolean mInRemoteScene;
    private boolean mIsBalAllow;
    private boolean mIsFromHome;
    private boolean mIsFromOverlay;
    private boolean mIsLaunchFromDrive;
    private boolean mIsLaunchFromSpruce;
    private boolean mIsOpeningStkDialogActivity;
    private boolean mIsOplusAnimRes;
    private boolean mIsProcessRunning;
    private boolean mIsTranslucentActivityToHome;
    private SurfaceControl mParentLeashForBgColor;
    private boolean mPreStart;
    private IRecentsAnimationController mRecentsController;
    private int mRequestTransitionTaskId;
    private IBinder mShellApplyToken;
    private boolean mSkipRemoteTransition;
    private boolean mTaskNotInRecent;
    private SurfaceControl.Transaction mTmpFinishT;
    private IBinder mToken;
    private int mTransitionId;
    private int mUserIdTransition;

    public OplusTransitionExtendedInfo() {
        this.mAbortTransitionOnShellReason = 0;
        this.mRequestTransitionTaskId = -1;
        this.mUserIdTransition = -1;
        this.mAnimStartingPosition = new int[4];
        this.mTransitionId = -1;
        this.mIsOpeningStkDialogActivity = false;
        this.mSkipRemoteTransition = false;
    }

    protected OplusTransitionExtendedInfo(Parcel in) {
        this.mAbortTransitionOnShellReason = 0;
        this.mRequestTransitionTaskId = -1;
        this.mUserIdTransition = -1;
        this.mAnimStartingPosition = new int[4];
        this.mTransitionId = -1;
        this.mIsOpeningStkDialogActivity = false;
        this.mSkipRemoteTransition = false;
        this.mTmpFinishT = (SurfaceControl.Transaction) in.readParcelable(SurfaceControl.Transaction.class.getClassLoader(), SurfaceControl.Transaction.class);
        this.mInOplusCompatMode = in.readBoolean();
        this.mAnimationStylePackageName = in.readString();
        this.mIsProcessRunning = in.readBoolean();
        this.mHasMismatchBoundsTarget = in.readBoolean();
        if (in.readInt() == 1) {
            this.mRecentsController = IRecentsAnimationController.Stub.asInterface(in.readStrongBinder());
        }
        this.mIsFromHome = in.readBoolean();
        this.mIsBalAllow = in.readBoolean();
        this.mIsFromOverlay = in.readBoolean();
        this.mTaskNotInRecent = in.readBoolean();
        this.mIsLaunchFromSpruce = in.readBoolean();
        this.mIsLaunchFromDrive = in.readBoolean();
        this.mIsTranslucentActivityToHome = in.readBoolean();
        this.mAvoidInterceptKeyEventToHome = in.readBoolean();
        this.mParentLeashForBgColor = (SurfaceControl) in.readParcelable(SurfaceControl.class.getClassLoader(), SurfaceControl.class);
        this.mIsOplusAnimRes = in.readBoolean();
        this.mAssistScreenShowing = in.readBoolean();
        this.mUserIdTransition = in.readByte();
        this.mInRemoteScene = in.readBoolean();
        this.mInPreReady = in.readBoolean();
        this.mPreStart = in.readBoolean();
        this.mToken = in.readStrongBinder();
        this.mShellApplyToken = in.readStrongBinder();
        this.mRequestTransitionTaskId = in.readInt();
        this.mAbortTransitionOnShellReason = in.readInt();
        this.mTransitionId = in.readInt();
        this.mSkipRemoteTransition = in.readBoolean();
        in.readIntArray(this.mAnimStartingPosition);
        this.mIsOpeningStkDialogActivity = in.readBoolean();
    }

    public String getAnimationStylePackageName() {
        return this.mAnimationStylePackageName;
    }

    public void setAnimationStylePackageName(String mAnimationStylePackageName) {
        this.mAnimationStylePackageName = mAnimationStylePackageName;
    }

    public boolean isAssistScreenShowing() {
        return this.mAssistScreenShowing;
    }

    public void setAssistScreenShowing(boolean assistScreenShowing) {
        this.mAssistScreenShowing = assistScreenShowing;
    }

    public int getAbortTransitionOnShellReason() {
        return this.mAbortTransitionOnShellReason;
    }

    public void setAbortTransitionOnShell(int abortReason) {
        this.mAbortTransitionOnShellReason = abortReason;
    }

    public int getRequestTransitionTaskId() {
        return this.mRequestTransitionTaskId;
    }

    public void setRequestTransitionTaskId(int requestTransitionTaskId) {
        this.mRequestTransitionTaskId = requestTransitionTaskId;
    }

    public void setTmpFinishT(SurfaceControl.Transaction tmpFinishT) {
        this.mTmpFinishT = tmpFinishT;
    }

    public SurfaceControl.Transaction getTmpFinishT() {
        return this.mTmpFinishT;
    }

    public void setOplusCompatMode(boolean inOplusCompatMode) {
        this.mInOplusCompatMode = inOplusCompatMode;
    }

    public boolean inOplusCompatMode() {
        return this.mInOplusCompatMode;
    }

    public void setProcessRunning(boolean isProcessRunning) {
        this.mIsProcessRunning = isProcessRunning;
    }

    public boolean isProcessRunning() {
        return this.mIsProcessRunning;
    }

    public void markMismatchBoundsTarget(boolean mismatchBounds) {
        this.mHasMismatchBoundsTarget = mismatchBounds;
    }

    public boolean hasMismatchBoundsTarget() {
        return this.mHasMismatchBoundsTarget;
    }

    public void setRecentsController(IRecentsAnimationController controller) {
        this.mRecentsController = controller;
    }

    public IRecentsAnimationController getRecentsController() {
        return this.mRecentsController;
    }

    public void setIsFromHome(boolean fromHome) {
        this.mIsFromHome = fromHome;
    }

    public boolean getIsFromHome() {
        return this.mIsFromHome;
    }

    public int getUserIdTransition() {
        return this.mUserIdTransition;
    }

    public void setUserIdTransition(int userIdTransition) {
        this.mUserIdTransition = userIdTransition;
    }

    public void setIsBalAllow(boolean balAllow) {
        this.mIsBalAllow = balAllow;
    }

    public boolean getIsBalAllow() {
        return this.mIsBalAllow;
    }

    public void setIsFromOverlay(boolean fromOverlay) {
        this.mIsFromOverlay = fromOverlay;
    }

    public boolean getIsFromOverlay() {
        return this.mIsFromOverlay;
    }

    public void setTaskNotInRecents(boolean inRecent) {
        this.mTaskNotInRecent = inRecent;
    }

    public void setIsLaunchFromSpruce(boolean fromSpruce) {
        this.mIsLaunchFromSpruce = fromSpruce;
    }

    public void setSkipRemoteTransition(boolean skipRemoteTransition) {
        this.mSkipRemoteTransition = skipRemoteTransition;
    }

    public boolean getSkipRemoteTransition() {
        return this.mSkipRemoteTransition;
    }

    public boolean getIsLaunchFromSpruce() {
        return this.mIsLaunchFromSpruce;
    }

    public void setIsLaunchFromDrive(boolean isLaunchFromDrive) {
        this.mIsLaunchFromDrive = isLaunchFromDrive;
    }

    public boolean getIsLaunchFromDrive() {
        return this.mIsLaunchFromDrive;
    }

    public boolean getTaskNotInRecent() {
        return this.mTaskNotInRecent;
    }

    public void setIsTranslucentActivityToHome(boolean isTranslucentActivityToHome) {
        this.mIsTranslucentActivityToHome = isTranslucentActivityToHome;
    }

    public boolean getIsTranslucentActivityToHome() {
        return this.mIsTranslucentActivityToHome;
    }

    public void setAvoidInterceptKeyEventToHome(boolean avoidInterceptKeyEventToHome) {
        this.mAvoidInterceptKeyEventToHome = avoidInterceptKeyEventToHome;
    }

    public boolean getAvoidInterceptKeyEventToHome() {
        return this.mAvoidInterceptKeyEventToHome;
    }

    public void setParentLeashForBgColor(SurfaceControl parentLeash) {
        this.mParentLeashForBgColor = parentLeash;
    }

    public SurfaceControl getParentLeashForBgColor() {
        return this.mParentLeashForBgColor;
    }

    public void setIsOplusAnimRes(boolean isOplusAnim) {
        this.mIsOplusAnimRes = isOplusAnim;
    }

    public boolean isOplusAnimRes() {
        return this.mIsOplusAnimRes;
    }

    public void setInRemoteScene(boolean inRemoteScene) {
        this.mInRemoteScene = inRemoteScene;
    }

    public boolean getInRemoteScene() {
        return this.mInRemoteScene;
    }

    public void setInPreReady(boolean inPreReady) {
        this.mInPreReady = inPreReady;
    }

    public boolean getInPreReady() {
        return this.mInPreReady;
    }

    public void setPreStart(boolean preStart) {
        this.mPreStart = preStart;
    }

    public boolean getPreStart() {
        return this.mPreStart;
    }

    public void setTransitionId(int id) {
        this.mTransitionId = id;
    }

    public int getTransitionId() {
        return this.mTransitionId;
    }

    public void setTranstionToken(IBinder token) {
        this.mToken = token;
    }

    public IBinder getToken() {
        return this.mToken;
    }

    public void setShellApplyToken(IBinder shellApplyToken) {
        this.mShellApplyToken = shellApplyToken;
    }

    public IBinder getShellApplyToken() {
        return this.mShellApplyToken;
    }

    public void setAnimStartingPosition(int[] pos) {
        if (pos != null) {
            this.mAnimStartingPosition = Arrays.copyOf(pos, pos.length);
        }
    }

    public int[] getAnimStartingPosition() {
        return this.mAnimStartingPosition;
    }

    public boolean getIsOpeningStkDialogActivity() {
        return this.mIsOpeningStkDialogActivity;
    }

    public void setIsOpeningStkDialogActivity(boolean openingStkDialog) {
        this.mIsOpeningStkDialogActivity = openingStkDialog;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mTmpFinishT, flags);
        dest.writeBoolean(this.mInOplusCompatMode);
        dest.writeString(this.mAnimationStylePackageName);
        dest.writeBoolean(this.mIsProcessRunning);
        dest.writeBoolean(this.mHasMismatchBoundsTarget);
        if (this.mRecentsController != null) {
            dest.writeInt(1);
            dest.writeStrongBinder(this.mRecentsController.asBinder());
        } else {
            dest.writeInt(0);
        }
        dest.writeBoolean(this.mIsFromHome);
        dest.writeBoolean(this.mIsBalAllow);
        dest.writeBoolean(this.mIsFromOverlay);
        dest.writeBoolean(this.mTaskNotInRecent);
        dest.writeBoolean(this.mIsLaunchFromSpruce);
        dest.writeBoolean(this.mIsLaunchFromDrive);
        dest.writeBoolean(this.mIsTranslucentActivityToHome);
        dest.writeBoolean(this.mAvoidInterceptKeyEventToHome);
        dest.writeParcelable(this.mParentLeashForBgColor, flags);
        dest.writeBoolean(this.mIsOplusAnimRes);
        dest.writeBoolean(this.mAssistScreenShowing);
        dest.writeInt(this.mUserIdTransition);
        dest.writeBoolean(this.mInRemoteScene);
        dest.writeBoolean(this.mInPreReady);
        dest.writeBoolean(this.mPreStart);
        dest.writeStrongBinder(this.mToken);
        dest.writeStrongBinder(this.mShellApplyToken);
        dest.writeInt(this.mRequestTransitionTaskId);
        dest.writeInt(this.mAbortTransitionOnShellReason);
        dest.writeInt(this.mTransitionId);
        dest.writeBoolean(this.mSkipRemoteTransition);
        dest.writeIntArray(this.mAnimStartingPosition);
        dest.writeBoolean(this.mIsOpeningStkDialogActivity);
    }

    public String toString() {
        return "OplusTransitionExtendedInfo{mTmpFinishT=" + this.mTmpFinishT + ", mInOplusCompatMode=" + this.mInOplusCompatMode + ", mIsProcessRunning=" + this.mIsProcessRunning + ", mHasMismatchBoundsTarget=" + this.mHasMismatchBoundsTarget + ", mRecentsController=" + this.mRecentsController + ", mIsTranslucentActivityToHome=" + this.mIsTranslucentActivityToHome + ", mAvoidInterceptKeyEventToHome=" + this.mAvoidInterceptKeyEventToHome + ", mIsFromHome=" + this.mIsFromHome + ", mParentLeash=" + this.mParentLeashForBgColor + ", mIsOplusAnimRes=" + this.mIsOplusAnimRes + ", mIsFromOverlay=" + this.mIsFromOverlay + ", mIsBalAllow=" + this.mIsBalAllow + ", mTaskNotInRecent=" + this.mTaskNotInRecent + ", mIsLaunchFromSpruce=" + this.mIsLaunchFromSpruce + ", mIsLaunchFromDrive=" + this.mIsLaunchFromDrive + ", mAssistScreenShowing=" + this.mAssistScreenShowing + ", mUserIdTransition=" + this.mUserIdTransition + ", mInRemoteScene=" + this.mInRemoteScene + ", mInPreReady=" + this.mInPreReady + ", mPreStart=" + this.mPreStart + ", mToken=" + this.mToken + ", mShellApplyToken=" + this.mShellApplyToken + ", mRequestTransitionTaskId=" + this.mRequestTransitionTaskId + ", mAbortTransitionOnShell=" + this.mAbortTransitionOnShellReason + ", mTransitionId=" + this.mTransitionId + ", mSkipRemoteTransition" + this.mSkipRemoteTransition + ", mAnimStartingPosition=" + Arrays.toString(this.mAnimStartingPosition) + ", mIsOpeningStkDialogActivity=" + this.mIsOpeningStkDialogActivity + '}';
    }
}
