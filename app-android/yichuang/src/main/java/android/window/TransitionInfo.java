package android.window;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.NtpTrustedTime;
import android.view.SurfaceControl;
import android.view.WindowManager;
import com.android.internal.accessibility.common.ShortcutConstants;
import com.android.window.flags.Flags;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class TransitionInfo implements Parcelable {
    public static final Parcelable.Creator<TransitionInfo> CREATOR = new Parcelable.Creator<TransitionInfo>() { // from class: android.window.TransitionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransitionInfo createFromParcel(Parcel in) {
            return new TransitionInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransitionInfo[] newArray(int size) {
            return new TransitionInfo[size];
        }
    };
    public static final int FLAGS_IS_NON_APP_WINDOW = 65794;
    public static final int FLAGS_IS_OCCLUDED_NO_ANIMATION = 294912;
    public static final int FLAG_BACK_GESTURE_ANIMATED = 131072;
    public static final int FLAG_CONFIG_AT_END = 4194304;
    public static final int FLAG_CROSS_PROFILE_OWNER_THUMBNAIL = 4096;
    public static final int FLAG_CROSS_PROFILE_WORK_THUMBNAIL = 8192;
    public static final int FLAG_DISPLAY_HAS_ALERT_WINDOWS = 128;
    public static final int FLAG_FILLS_TASK = 1024;
    public static final int FLAG_FIRST_CUSTOM = 8388608;
    public static final int FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY = 512;
    public static final int FLAG_IS_BEHIND_STARTING_WINDOW = 16384;
    public static final int FLAG_IS_DISPLAY = 32;
    public static final int FLAG_IS_INPUT_METHOD = 256;
    public static final int FLAG_IS_OCCLUDED = 32768;
    public static final int FLAG_IS_SYSTEM_WINDOW = 65536;
    public static final int FLAG_IS_VOICE_INTERACTION = 16;
    public static final int FLAG_IS_WALLPAPER = 2;
    public static final int FLAG_MOVED_TO_TOP = 1048576;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_NO_ANIMATION = 262144;
    public static final int FLAG_SHOW_WALLPAPER = 1;
    public static final int FLAG_STARTING_WINDOW_TRANSFER_RECIPIENT = 8;
    public static final int FLAG_SYNC = 2097152;
    public static final int FLAG_TASK_LAUNCHING_BEHIND = 524288;
    public static final int FLAG_TRANSLUCENT = 4;
    public static final int FLAG_WILL_IME_SHOWN = 2048;
    private static final String TAG = "TransitionInfo";
    private final ArrayList<Change> mChanges;
    private int mDebugId;
    public ITransitionInfoExt mExt;
    private int mFlags;

    @Deprecated
    private AnimationOptions mOptions;
    private final ArrayList<Root> mRoots;
    private int mTrack;
    private final int mType;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public @interface ChangeFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public @interface TransitionMode {
    }

    public TransitionInfo(int type, int flags) {
        this.mTrack = 0;
        this.mChanges = new ArrayList<>();
        this.mRoots = new ArrayList<>();
        this.mDebugId = -1;
        this.mExt = (ITransitionInfoExt) ExtLoader.type(ITransitionInfoExt.class).base(this).create();
        this.mType = type;
        this.mFlags = flags;
        this.mExt.setExtendedInfo(new OplusTransitionExtendedInfo());
    }

    private TransitionInfo(Parcel in) {
        this.mTrack = 0;
        this.mChanges = new ArrayList<>();
        this.mRoots = new ArrayList<>();
        this.mDebugId = -1;
        this.mExt = (ITransitionInfoExt) ExtLoader.type(ITransitionInfoExt.class).base(this).create();
        this.mType = in.readInt();
        this.mFlags = in.readInt();
        in.readTypedList(this.mChanges, Change.CREATOR);
        in.readTypedList(this.mRoots, Root.CREATOR);
        this.mOptions = (AnimationOptions) in.readTypedObject(AnimationOptions.CREATOR);
        this.mDebugId = in.readInt();
        this.mTrack = in.readInt();
        this.mExt.readFromParcel(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mType);
        dest.writeInt(this.mFlags);
        dest.writeTypedList(this.mChanges);
        dest.writeTypedList(this.mRoots, flags);
        dest.writeTypedObject(this.mOptions, flags);
        dest.writeInt(this.mDebugId);
        dest.writeInt(this.mTrack);
        this.mExt.writeToParcel(dest, flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addRootLeash(int displayId, SurfaceControl leash, int offsetLeft, int offsetTop) {
        this.mRoots.add(new Root(displayId, leash, offsetLeft, offsetTop));
    }

    public void addRoot(Root other) {
        this.mRoots.add(other);
    }

    @Deprecated
    public void setAnimationOptions(AnimationOptions options) {
        if (Flags.moveAnimationOptionsToChange()) {
            return;
        }
        this.mOptions = options;
    }

    public int getType() {
        return this.mType;
    }

    public void setFlags(int flags) {
        this.mFlags = flags;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public int getRootCount() {
        return this.mRoots.size();
    }

    public Root getRoot(int idx) {
        return this.mRoots.get(idx);
    }

    public int findRootIndex(int displayId) {
        for (int i = 0; i < this.mRoots.size(); i++) {
            if (this.mRoots.get(i).mDisplayId == displayId) {
                return i;
            }
        }
        return -1;
    }

    @Deprecated
    public SurfaceControl getRootLeash() {
        if (this.mRoots.isEmpty()) {
            throw new IllegalStateException("Trying to get a root leash from a no-op transition.");
        }
        if (this.mRoots.size() > 1) {
            Log.e(TAG, "Assuming one animation root when there are more.", new Throwable());
        }
        return this.mRoots.get(0).mLeash;
    }

    @Deprecated
    public AnimationOptions getAnimationOptions() {
        return this.mOptions;
    }

    public List<Change> getChanges() {
        return this.mChanges;
    }

    public Change getChange(WindowContainerToken token) {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            if (token.equals(this.mChanges.get(i).mContainer)) {
                return this.mChanges.get(i);
            }
        }
        return null;
    }

    public void addChange(Change change) {
        this.mChanges.add(change);
    }

    public boolean hasChangesOrSideEffects() {
        return (this.mChanges.isEmpty() && !isKeyguardGoingAway() && (this.mFlags & 2048) == 0) ? false : true;
    }

    public boolean isKeyguardGoingAway() {
        return (this.mFlags & 256) != 0;
    }

    public int getTrack() {
        return this.mTrack;
    }

    public void setTrack(int track) {
        this.mTrack = track;
    }

    public void setDebugId(int id) {
        this.mDebugId = id;
    }

    public int getDebugId() {
        return this.mDebugId;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String prefix) {
        String changesLineStart;
        boolean shouldPrettyPrint = (prefix.isEmpty() || this.mChanges.isEmpty()) ? false : true;
        String perChangeLineStart = "";
        String innerPrefix = shouldPrettyPrint ? prefix + "    " : "";
        if (!shouldPrettyPrint) {
            changesLineStart = "";
        } else {
            changesLineStart = "\n" + prefix;
        }
        if (shouldPrettyPrint) {
            perChangeLineStart = "\n" + innerPrefix;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{id=").append(this.mDebugId).append(" t=").append(WindowManager.transitTypeToString(this.mType)).append(" f=0x").append(Integer.toHexString(this.mFlags)).append(" trk=").append(this.mTrack);
        if (this.mOptions != null) {
            sb.append(" opt=").append(this.mOptions);
        }
        sb.append(" r=[");
        for (int i = 0; i < this.mRoots.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(this.mRoots.get(i).mDisplayId).append("@").append(this.mRoots.get(i).mOffset);
        }
        sb.append("] c=[");
        sb.append(perChangeLineStart);
        for (int i2 = 0; i2 < this.mChanges.size(); i2++) {
            if (i2 > 0) {
                sb.append(',');
                sb.append(perChangeLineStart);
            }
            sb.append(this.mChanges.get(i2));
        }
        sb.append(changesLineStart);
        sb.append("] extendInfo=[");
        sb.append(this.mExt.getExtendedInfo());
        sb.append("]}");
        return sb.toString();
    }

    public static String modeToString(int mode) {
        switch (mode) {
            case 0:
                return "NONE";
            case 1:
                return "OPEN";
            case 2:
                return "CLOSE";
            case 3:
                return "TO_FRONT";
            case 4:
                return "TO_BACK";
            case 5:
            default:
                return "<unknown:" + mode + ">";
            case 6:
                return "CHANGE";
        }
    }

    public static String flagsToString(int flags) {
        if (flags == 0) {
            return "NONE";
        }
        StringBuilder sb = new StringBuilder();
        if ((flags & 1) != 0) {
            sb.append("SHOW_WALLPAPER");
        }
        if ((flags & 2) != 0) {
            sb.append("IS_WALLPAPER");
        }
        if ((flags & 256) != 0) {
            sb.append("IS_INPUT_METHOD");
        }
        if ((flags & 4) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("TRANSLUCENT");
        }
        if ((flags & 8) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("STARTING_WINDOW_TRANSFER");
        }
        if ((flags & 16) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_VOICE_INTERACTION");
        }
        if ((flags & 32) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_DISPLAY");
        }
        if ((flags & 128) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("DISPLAY_HAS_ALERT_WINDOWS");
        }
        if ((flags & 512) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IN_TASK_WITH_EMBEDDED_ACTIVITY");
        }
        if ((flags & 1024) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FILLS_TASK");
        }
        if ((flags & 16384) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_BEHIND_STARTING_WINDOW");
        }
        if ((32768 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("IS_OCCLUDED");
        }
        if ((65536 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FLAG_IS_SYSTEM_WINDOW");
        }
        if ((131072 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FLAG_BACK_GESTURE_ANIMATED");
        }
        if ((262144 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("NO_ANIMATION");
        }
        if ((524288 & flags) != 0) {
            sb.append((sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER) + "TASK_LAUNCHING_BEHIND");
        }
        if ((2097152 & flags) != 0) {
            sb.append((sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER) + "SYNC");
        }
        if ((8388608 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("FIRST_CUSTOM");
        }
        if ((4194304 & flags) != 0) {
            sb.append(sb.length() == 0 ? "" : NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER).append("CONFIG_AT_END");
        }
        if ((1048576 & flags) != 0) {
            sb.append(sb.length() != 0 ? NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER : "").append("MOVE_TO_TOP");
        }
        return sb.toString();
    }

    public static boolean isIndependent(Change change, TransitionInfo info) {
        if (change.getParent() == null) {
            return true;
        }
        if (change.getLastParent() != null && !change.getLastParent().equals(change.getParent())) {
            return true;
        }
        if (change.getMode() == 6 || change.hasFlags(512)) {
            return false;
        }
        Change parentChg = info.getChange(change.getParent());
        while (parentChg != null && parentChg.getMode() == 6) {
            if (parentChg.getParent() == null) {
                return true;
            }
            parentChg = info.getChange(parentChg.getParent());
        }
        return false;
    }

    public void releaseAnimSurfaces() {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            Change c = this.mChanges.get(i);
            if (c.mSnapshot != null) {
                c.mSnapshot.release();
                c.mSnapshot = null;
            }
        }
        for (int i2 = 0; i2 < this.mRoots.size(); i2++) {
            this.mRoots.get(i2).mLeash.release();
        }
    }

    public void releaseAllSurfaces() {
        releaseAnimSurfaces();
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            this.mChanges.get(i).getLeash().release();
        }
    }

    public void setUnreleasedWarningCallSiteForAllSurfaces(String callsite) {
        for (int i = this.mChanges.size() - 1; i >= 0; i--) {
            this.mChanges.get(i).getLeash().setUnreleasedWarningCallSite(callsite);
        }
    }

    public TransitionInfo localRemoteCopy() {
        TransitionInfo out = new TransitionInfo(this.mType, this.mFlags);
        out.mTrack = this.mTrack;
        out.mDebugId = this.mDebugId;
        for (int i = 0; i < this.mChanges.size(); i++) {
            out.mChanges.add(this.mChanges.get(i).localRemoteCopy());
        }
        for (int i2 = 0; i2 < this.mRoots.size(); i2++) {
            out.mRoots.add(this.mRoots.get(i2).localRemoteCopy());
        }
        out.mOptions = this.mOptions;
        return out;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class Change implements Parcelable {
        public static final Parcelable.Creator<Change> CREATOR = new Parcelable.Creator<Change>() { // from class: android.window.TransitionInfo.Change.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Change createFromParcel(Parcel in) {
                return new Change(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Change[] newArray(int size) {
                return new Change[size];
            }
        };
        private ComponentName mActivityComponent;
        private boolean mAllowEnterPip;
        private AnimationOptions mAnimationOptions;
        private int mBackgroundColor;
        private final WindowContainerToken mContainer;
        private final Rect mEndAbsBounds;
        private int mEndDisplayId;
        private int mEndFixedRotation;
        private final Point mEndRelOffset;
        private int mEndRotation;
        private int mFlags;
        public Bundle mFlexibleTaskBundle;
        private WindowContainerToken mLastParent;
        private SurfaceControl mLeash;
        private int mMode;
        private WindowContainerToken mParent;
        public Bundle mPriBundle;
        private int mRotationAnimation;
        private SurfaceControl mSnapshot;
        private float mSnapshotLuma;
        private final Rect mStartAbsBounds;
        private int mStartDisplayId;
        private int mStartRotation;
        public Bundle mSubScenarioBundle;
        private ActivityManager.RunningTaskInfo mTaskInfo;
        public Bundle mWindowInfoBundle;

        public Change(WindowContainerToken container, SurfaceControl leash) {
            this.mPriBundle = new Bundle();
            this.mSubScenarioBundle = new Bundle();
            this.mFlexibleTaskBundle = new Bundle();
            this.mWindowInfoBundle = new Bundle();
            this.mMode = 0;
            this.mFlags = 0;
            this.mStartAbsBounds = new Rect();
            this.mEndAbsBounds = new Rect();
            this.mEndRelOffset = new Point();
            this.mTaskInfo = null;
            this.mStartDisplayId = -1;
            this.mEndDisplayId = -1;
            this.mStartRotation = -1;
            this.mEndRotation = -1;
            this.mEndFixedRotation = -1;
            this.mRotationAnimation = -1;
            this.mSnapshot = null;
            this.mActivityComponent = null;
            this.mAnimationOptions = null;
            this.mContainer = container;
            this.mLeash = leash;
        }

        private Change(Parcel in) {
            this.mPriBundle = new Bundle();
            this.mSubScenarioBundle = new Bundle();
            this.mFlexibleTaskBundle = new Bundle();
            this.mWindowInfoBundle = new Bundle();
            this.mMode = 0;
            this.mFlags = 0;
            this.mStartAbsBounds = new Rect();
            this.mEndAbsBounds = new Rect();
            this.mEndRelOffset = new Point();
            this.mTaskInfo = null;
            this.mStartDisplayId = -1;
            this.mEndDisplayId = -1;
            this.mStartRotation = -1;
            this.mEndRotation = -1;
            this.mEndFixedRotation = -1;
            this.mRotationAnimation = -1;
            this.mSnapshot = null;
            this.mActivityComponent = null;
            this.mAnimationOptions = null;
            this.mContainer = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mParent = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mLastParent = (WindowContainerToken) in.readTypedObject(WindowContainerToken.CREATOR);
            this.mLeash = new SurfaceControl();
            this.mLeash.readFromParcel(in);
            this.mMode = in.readInt();
            this.mFlags = in.readInt();
            this.mStartAbsBounds.readFromParcel(in);
            this.mEndAbsBounds.readFromParcel(in);
            this.mEndRelOffset.readFromParcel(in);
            this.mTaskInfo = (ActivityManager.RunningTaskInfo) in.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
            this.mAllowEnterPip = in.readBoolean();
            this.mStartDisplayId = in.readInt();
            this.mEndDisplayId = in.readInt();
            this.mStartRotation = in.readInt();
            this.mEndRotation = in.readInt();
            this.mEndFixedRotation = in.readInt();
            this.mRotationAnimation = in.readInt();
            this.mBackgroundColor = in.readInt();
            this.mSnapshot = (SurfaceControl) in.readTypedObject(SurfaceControl.CREATOR);
            this.mSnapshotLuma = in.readFloat();
            this.mActivityComponent = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mAnimationOptions = (AnimationOptions) in.readTypedObject(AnimationOptions.CREATOR);
            this.mPriBundle = in.readBundle();
            this.mSubScenarioBundle = in.readBundle();
            this.mFlexibleTaskBundle = in.readBundle();
            this.mWindowInfoBundle = in.readBundle();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Change localRemoteCopy() {
            Change out = new Change(this.mContainer, new SurfaceControl(this.mLeash, "localRemote"));
            out.mParent = this.mParent;
            out.mLastParent = this.mLastParent;
            out.mMode = this.mMode;
            out.mFlags = this.mFlags;
            out.mStartAbsBounds.set(this.mStartAbsBounds);
            out.mEndAbsBounds.set(this.mEndAbsBounds);
            out.mEndRelOffset.set(this.mEndRelOffset);
            out.mTaskInfo = this.mTaskInfo;
            out.mAllowEnterPip = this.mAllowEnterPip;
            out.mStartDisplayId = this.mStartDisplayId;
            out.mEndDisplayId = this.mEndDisplayId;
            out.mStartRotation = this.mStartRotation;
            out.mEndRotation = this.mEndRotation;
            out.mEndFixedRotation = this.mEndFixedRotation;
            out.mRotationAnimation = this.mRotationAnimation;
            out.mBackgroundColor = this.mBackgroundColor;
            out.mSnapshot = this.mSnapshot != null ? new SurfaceControl(this.mSnapshot, "localRemote") : null;
            out.mSnapshotLuma = this.mSnapshotLuma;
            out.mActivityComponent = this.mActivityComponent;
            out.mAnimationOptions = this.mAnimationOptions;
            out.mPriBundle = this.mPriBundle;
            out.mSubScenarioBundle = this.mSubScenarioBundle;
            out.mFlexibleTaskBundle = this.mFlexibleTaskBundle;
            out.mWindowInfoBundle = this.mWindowInfoBundle;
            return out;
        }

        public void setParent(WindowContainerToken parent) {
            this.mParent = parent;
        }

        public void setLastParent(WindowContainerToken lastParent) {
            this.mLastParent = lastParent;
        }

        public void setLeash(SurfaceControl leash) {
            this.mLeash = (SurfaceControl) Objects.requireNonNull(leash);
        }

        public void setMode(int mode) {
            this.mMode = mode;
        }

        public void setFlags(int flags) {
            this.mFlags = flags;
        }

        public void setStartAbsBounds(Rect rect) {
            this.mStartAbsBounds.set(rect);
        }

        public void setEndAbsBounds(Rect rect) {
            this.mEndAbsBounds.set(rect);
        }

        public void setEndRelOffset(int left, int top) {
            this.mEndRelOffset.set(left, top);
        }

        public void setTaskInfo(ActivityManager.RunningTaskInfo taskInfo) {
            this.mTaskInfo = taskInfo;
        }

        public void setAllowEnterPip(boolean allowEnterPip) {
            this.mAllowEnterPip = allowEnterPip;
        }

        public void setDisplayId(int start, int end) {
            this.mStartDisplayId = start;
            this.mEndDisplayId = end;
        }

        public void setRotation(int start, int end) {
            this.mStartRotation = start;
            this.mEndRotation = end;
        }

        public void setEndFixedRotation(int endFixedRotation) {
            this.mEndFixedRotation = endFixedRotation;
        }

        public void setRotationAnimation(int anim) {
            this.mRotationAnimation = anim;
        }

        public void setBackgroundColor(int backgroundColor) {
            this.mBackgroundColor = backgroundColor;
        }

        public void setSnapshot(SurfaceControl snapshot, float luma) {
            this.mSnapshot = snapshot;
            this.mSnapshotLuma = luma;
        }

        public void setActivityComponent(ComponentName component) {
            this.mActivityComponent = component;
        }

        public void setAnimationOptions(AnimationOptions options) {
            if (!Flags.moveAnimationOptionsToChange()) {
                return;
            }
            this.mAnimationOptions = options;
        }

        public WindowContainerToken getContainer() {
            return this.mContainer;
        }

        public WindowContainerToken getParent() {
            return this.mParent;
        }

        public WindowContainerToken getLastParent() {
            return this.mLastParent;
        }

        public int getMode() {
            return this.mMode;
        }

        public int getFlags() {
            return this.mFlags;
        }

        public boolean hasFlags(int flags) {
            return (this.mFlags & flags) != 0;
        }

        public boolean hasAllFlags(int flags) {
            return (this.mFlags & flags) == flags;
        }

        public Rect getStartAbsBounds() {
            return this.mStartAbsBounds;
        }

        public Rect getEndAbsBounds() {
            return this.mEndAbsBounds;
        }

        public Point getEndRelOffset() {
            return this.mEndRelOffset;
        }

        public SurfaceControl getLeash() {
            return this.mLeash;
        }

        public ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.mTaskInfo;
        }

        public boolean isAllowEnterPip() {
            return this.mAllowEnterPip;
        }

        public int getStartDisplayId() {
            return this.mStartDisplayId;
        }

        public int getEndDisplayId() {
            return this.mEndDisplayId;
        }

        public int getStartRotation() {
            return this.mStartRotation;
        }

        public int getEndRotation() {
            return this.mEndRotation;
        }

        public int getEndFixedRotation() {
            return this.mEndFixedRotation;
        }

        public int getRotationAnimation() {
            return this.mRotationAnimation;
        }

        public int getBackgroundColor() {
            return this.mBackgroundColor;
        }

        public SurfaceControl getSnapshot() {
            return this.mSnapshot;
        }

        public float getSnapshotLuma() {
            return this.mSnapshotLuma;
        }

        public ComponentName getActivityComponent() {
            return this.mActivityComponent;
        }

        public AnimationOptions getAnimationOptions() {
            return this.mAnimationOptions;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedObject(this.mContainer, flags);
            dest.writeTypedObject(this.mParent, flags);
            dest.writeTypedObject(this.mLastParent, flags);
            this.mLeash.writeToParcel(dest, flags);
            dest.writeInt(this.mMode);
            dest.writeInt(this.mFlags);
            this.mStartAbsBounds.writeToParcel(dest, flags);
            this.mEndAbsBounds.writeToParcel(dest, flags);
            this.mEndRelOffset.writeToParcel(dest, flags);
            dest.writeTypedObject(this.mTaskInfo, flags);
            dest.writeBoolean(this.mAllowEnterPip);
            dest.writeInt(this.mStartDisplayId);
            dest.writeInt(this.mEndDisplayId);
            dest.writeInt(this.mStartRotation);
            dest.writeInt(this.mEndRotation);
            dest.writeInt(this.mEndFixedRotation);
            dest.writeInt(this.mRotationAnimation);
            dest.writeInt(this.mBackgroundColor);
            dest.writeTypedObject(this.mSnapshot, flags);
            dest.writeFloat(this.mSnapshotLuma);
            dest.writeTypedObject(this.mActivityComponent, flags);
            dest.writeTypedObject(this.mAnimationOptions, flags);
            dest.writeBundle(this.mPriBundle);
            dest.writeBundle(this.mSubScenarioBundle);
            dest.writeBundle(this.mFlexibleTaskBundle);
            dest.writeBundle(this.mWindowInfoBundle);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            sb.append(this.mContainer);
            sb.append(" m=");
            sb.append(TransitionInfo.modeToString(this.mMode));
            sb.append(" f=");
            sb.append(TransitionInfo.flagsToString(this.mFlags));
            if (this.mParent != null) {
                sb.append(" p=");
                sb.append(this.mParent);
            }
            if (this.mLeash != null) {
                sb.append(" leash=");
                sb.append(this.mLeash);
            }
            sb.append(" sb=");
            sb.append(this.mStartAbsBounds);
            sb.append(" eb=");
            sb.append(this.mEndAbsBounds);
            if (this.mEndRelOffset.x != 0 || this.mEndRelOffset.y != 0) {
                sb.append(" eo=");
                sb.append(this.mEndRelOffset);
            }
            sb.append(" d=");
            if (this.mStartDisplayId != this.mEndDisplayId) {
                sb.append(this.mStartDisplayId).append("->");
            }
            sb.append(this.mEndDisplayId);
            if (this.mStartRotation != this.mEndRotation) {
                sb.append(" r=");
                sb.append(this.mStartRotation);
                sb.append("->");
                sb.append(this.mEndRotation);
                sb.append(ShortcutConstants.SERVICES_SEPARATOR);
                sb.append(this.mRotationAnimation);
            }
            if (this.mEndFixedRotation != -1) {
                sb.append(" endFixedRotation=");
                sb.append(this.mEndFixedRotation);
            }
            if (this.mBackgroundColor != 0) {
                sb.append(" bc=").append(Integer.toHexString(this.mBackgroundColor));
            }
            if (this.mSnapshot != null) {
                sb.append(" snapshot=");
                sb.append(this.mSnapshot);
            }
            if (this.mLastParent != null) {
                sb.append(" lastParent=");
                sb.append(this.mLastParent);
            }
            if (this.mActivityComponent != null) {
                sb.append(" component=");
                sb.append(this.mActivityComponent.flattenToShortString());
            }
            if (this.mTaskInfo != null) {
                sb.append(" taskParent=");
                sb.append(this.mTaskInfo.parentTaskId);
            }
            if (this.mAnimationOptions != null) {
                sb.append(" opt=").append(this.mAnimationOptions);
            }
            sb.append('}');
            return sb.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class AnimationOptions implements Parcelable {
        public static final Parcelable.Creator<AnimationOptions> CREATOR = new Parcelable.Creator<AnimationOptions>() { // from class: android.window.TransitionInfo.AnimationOptions.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationOptions createFromParcel(Parcel in) {
                return new AnimationOptions(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationOptions[] newArray(int size) {
                return new AnimationOptions[size];
            }
        };
        public static final int DEFAULT_ANIMATION_RESOURCES_ID = -1;
        private int mAnimations;
        private int mBackgroundColor;
        private int mChangeResId;
        private CustomActivityTransition mCustomActivityCloseTransition;
        private CustomActivityTransition mCustomActivityOpenTransition;
        private int mEnterResId;
        private int mExitResId;
        private boolean mOverrideTaskTransition;
        private String mPackageName;
        private HardwareBuffer mThumbnail;
        private final Rect mTransitionBounds;
        private int mType;

        private AnimationOptions(int type) {
            this.mEnterResId = -1;
            this.mChangeResId = -1;
            this.mExitResId = -1;
            this.mTransitionBounds = new Rect();
            this.mType = type;
        }

        private AnimationOptions(Parcel in) {
            this.mEnterResId = -1;
            this.mChangeResId = -1;
            this.mExitResId = -1;
            this.mTransitionBounds = new Rect();
            this.mType = in.readInt();
            this.mEnterResId = in.readInt();
            this.mChangeResId = in.readInt();
            this.mExitResId = in.readInt();
            this.mBackgroundColor = in.readInt();
            this.mOverrideTaskTransition = in.readBoolean();
            this.mPackageName = in.readString();
            this.mTransitionBounds.readFromParcel(in);
            this.mThumbnail = (HardwareBuffer) in.readTypedObject(HardwareBuffer.CREATOR);
            this.mAnimations = in.readInt();
            this.mCustomActivityOpenTransition = (CustomActivityTransition) in.readTypedObject(CustomActivityTransition.CREATOR);
            this.mCustomActivityCloseTransition = (CustomActivityTransition) in.readTypedObject(CustomActivityTransition.CREATOR);
        }

        public static AnimationOptions makeCommonAnimOptions(String packageName) {
            AnimationOptions options = new AnimationOptions(14);
            options.mPackageName = packageName;
            return options;
        }

        public static AnimationOptions makeAnimOptionsFromLayoutParameters(WindowManager.LayoutParams lp) {
            AnimationOptions options = new AnimationOptions(14);
            options.mPackageName = lp.packageName;
            options.mAnimations = lp.windowAnimations;
            return options;
        }

        public void addOptionsFromLayoutParameters(WindowManager.LayoutParams lp) {
            this.mAnimations = lp.windowAnimations;
        }

        public void addCustomActivityTransition(boolean isOpen, int enterResId, int exitResId, int backgroundColor) {
            CustomActivityTransition customTransition = isOpen ? this.mCustomActivityOpenTransition : this.mCustomActivityCloseTransition;
            if (customTransition == null) {
                customTransition = new CustomActivityTransition();
                if (isOpen) {
                    this.mCustomActivityOpenTransition = customTransition;
                } else {
                    this.mCustomActivityCloseTransition = customTransition;
                }
            }
            customTransition.addCustomActivityTransition(enterResId, exitResId, backgroundColor);
        }

        public static AnimationOptions makeCustomAnimOptions(String packageName, int enterResId, int exitResId, int backgroundColor, boolean overrideTaskTransition) {
            return makeCustomAnimOptions(packageName, enterResId, -1, exitResId, backgroundColor, overrideTaskTransition);
        }

        public static AnimationOptions makeCustomAnimOptions(String packageName, int enterResId, int changeResId, int exitResId, int backgroundColor, boolean overrideTaskTransition) {
            AnimationOptions options = new AnimationOptions(1);
            options.mPackageName = packageName;
            options.mEnterResId = enterResId;
            options.mChangeResId = changeResId;
            options.mExitResId = exitResId;
            options.mBackgroundColor = backgroundColor;
            options.mOverrideTaskTransition = overrideTaskTransition;
            return options;
        }

        public static AnimationOptions makeClipRevealAnimOptions(int startX, int startY, int width, int height) {
            AnimationOptions options = new AnimationOptions(11);
            options.mTransitionBounds.set(startX, startY, startX + width, startY + height);
            return options;
        }

        public static AnimationOptions makeScaleUpAnimOptions(int startX, int startY, int width, int height) {
            AnimationOptions options = new AnimationOptions(2);
            options.mTransitionBounds.set(startX, startY, startX + width, startY + height);
            return options;
        }

        public static AnimationOptions makeThumbnailAnimOptions(HardwareBuffer srcThumb, int startX, int startY, boolean scaleUp) {
            AnimationOptions options = new AnimationOptions(scaleUp ? 3 : 4);
            options.mTransitionBounds.set(startX, startY, startX, startY);
            options.mThumbnail = srcThumb;
            return options;
        }

        public static AnimationOptions makeCrossProfileAnimOptions() {
            AnimationOptions options = new AnimationOptions(12);
            return options;
        }

        public static AnimationOptions makeSceneTransitionAnimOptions() {
            AnimationOptions options = new AnimationOptions(5);
            return options;
        }

        public int getType() {
            return this.mType;
        }

        public int getEnterResId() {
            return this.mEnterResId;
        }

        public int getChangeResId() {
            return this.mChangeResId;
        }

        public int getExitResId() {
            return this.mExitResId;
        }

        public int getBackgroundColor() {
            return this.mBackgroundColor;
        }

        public boolean getOverrideTaskTransition() {
            return this.mOverrideTaskTransition;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public Rect getTransitionBounds() {
            return this.mTransitionBounds;
        }

        public HardwareBuffer getThumbnail() {
            return this.mThumbnail;
        }

        public int getAnimations() {
            return this.mAnimations;
        }

        public CustomActivityTransition getCustomActivityTransition(boolean open) {
            return open ? this.mCustomActivityOpenTransition : this.mCustomActivityCloseTransition;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mType);
            dest.writeInt(this.mEnterResId);
            dest.writeInt(this.mChangeResId);
            dest.writeInt(this.mExitResId);
            dest.writeInt(this.mBackgroundColor);
            dest.writeBoolean(this.mOverrideTaskTransition);
            dest.writeString(this.mPackageName);
            this.mTransitionBounds.writeToParcel(dest, flags);
            dest.writeTypedObject(this.mThumbnail, flags);
            dest.writeInt(this.mAnimations);
            dest.writeTypedObject(this.mCustomActivityOpenTransition, flags);
            dest.writeTypedObject(this.mCustomActivityCloseTransition, flags);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private static String typeToString(int mode) {
            switch (mode) {
                case 1:
                    return "CUSTOM";
                case 2:
                    return "SCALE_UP";
                case 3:
                    return "THUMBNAIL_SCALE_UP";
                case 4:
                    return "THUMBNAIL_SCALE_DOWN";
                case 5:
                    return "SCENE_TRANSITION";
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 13:
                default:
                    return "<" + mode + ">";
                case 11:
                    return "CLIP_REVEAL";
                case 12:
                    return "OPEN_CROSS_PROFILE_APPS";
                case 14:
                    return "FROM_STYLE";
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(32);
            sb.append("{t=").append(typeToString(this.mType));
            if (this.mOverrideTaskTransition) {
                sb.append(" overrideTask=true");
            }
            if (!this.mTransitionBounds.isEmpty()) {
                sb.append(" bounds=").append(this.mTransitionBounds);
            }
            if (this.mEnterResId != -1) {
                sb.append(" enterResId=").append(this.mEnterResId);
            }
            if (this.mChangeResId != -1) {
                sb.append(" changeResId=").append(this.mChangeResId);
            }
            if (this.mExitResId != -1) {
                sb.append(" exitResId=").append(this.mExitResId);
            }
            sb.append('}');
            return sb.toString();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
        public static final class CustomActivityTransition implements Parcelable {
            public static final Parcelable.Creator<CustomActivityTransition> CREATOR = new Parcelable.Creator<CustomActivityTransition>() { // from class: android.window.TransitionInfo.AnimationOptions.CustomActivityTransition.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition createFromParcel(Parcel in) {
                    return new CustomActivityTransition(in);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public CustomActivityTransition[] newArray(int size) {
                    return new CustomActivityTransition[size];
                }
            };
            private int mCustomBackgroundColor;
            private int mCustomEnterResId;
            private int mCustomExitResId;

            public int getCustomEnterResId() {
                return this.mCustomEnterResId;
            }

            public int getCustomExitResId() {
                return this.mCustomExitResId;
            }

            public int getCustomBackgroundColor() {
                return this.mCustomBackgroundColor;
            }

            CustomActivityTransition() {
            }

            CustomActivityTransition(Parcel in) {
                this.mCustomEnterResId = in.readInt();
                this.mCustomExitResId = in.readInt();
                this.mCustomBackgroundColor = in.readInt();
            }

            public void addCustomActivityTransition(int enterResId, int exitResId, int backgroundColor) {
                this.mCustomEnterResId = enterResId;
                this.mCustomExitResId = exitResId;
                this.mCustomBackgroundColor = backgroundColor;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.mCustomEnterResId);
                dest.writeInt(this.mCustomExitResId);
                dest.writeInt(this.mCustomBackgroundColor);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class Root implements Parcelable {
        public static final Parcelable.Creator<Root> CREATOR = new Parcelable.Creator<Root>() { // from class: android.window.TransitionInfo.Root.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Root createFromParcel(Parcel in) {
                return new Root(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Root[] newArray(int size) {
                return new Root[size];
            }
        };
        private final int mDisplayId;
        private final SurfaceControl mLeash;
        private final Point mOffset;

        public Root(int displayId, SurfaceControl leash, int offsetLeft, int offsetTop) {
            this.mOffset = new Point();
            this.mDisplayId = displayId;
            this.mLeash = leash;
            this.mOffset.set(offsetLeft, offsetTop);
        }

        private Root(Parcel in) {
            this.mOffset = new Point();
            this.mDisplayId = in.readInt();
            this.mLeash = new SurfaceControl();
            this.mLeash.readFromParcel(in);
            this.mLeash.setUnreleasedWarningCallSite("TransitionInfo.Root");
            this.mOffset.readFromParcel(in);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Root localRemoteCopy() {
            return new Root(this.mDisplayId, new SurfaceControl(this.mLeash, "localRemote"), this.mOffset.x, this.mOffset.y);
        }

        public int getDisplayId() {
            return this.mDisplayId;
        }

        public SurfaceControl getLeash() {
            return this.mLeash;
        }

        public Point getOffset() {
            return this.mOffset;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mDisplayId);
            this.mLeash.writeToParcel(dest, flags);
            this.mOffset.writeToParcel(dest, flags);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return this.mDisplayId + "@" + this.mOffset + ":" + this.mLeash;
        }
    }
}
