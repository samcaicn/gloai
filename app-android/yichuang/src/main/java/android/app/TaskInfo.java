package android.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.window.WindowContainerToken;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class TaskInfo {
    public static final int PROPERTY_VALUE_UNSET = -1;
    private static final String TAG = "TaskInfo";
    public ComponentName baseActivity;
    public Intent baseIntent;
    public int defaultMinSize;
    public Rect displayCutoutInsets;
    public int displayId;
    public boolean isFocused;
    public boolean isInFlexibleEmbedded;
    public boolean isResizeable;
    public boolean isRunning;
    public boolean isSleeping;
    public boolean isTopActivityTransparent;
    public boolean isVisible;
    public boolean isVisibleRequested;
    public long lastActiveTime;
    public int lastParentTaskIdBeforePip;
    public int launchIntoPipHostTaskId;
    public Bundle mOplusExtraBundle;
    public LocusId mTopActivityLocusId;
    public int minHeight;
    public int minWidth;
    public int numActivities;
    public ComponentName origActivity;
    public int parentTaskId;
    public PictureInPictureParams pictureInPictureParams;
    public int pid;
    public Point positionInParent;
    public ComponentName realActivity;
    public int resizeMode;
    public boolean shouldDockBigOverlays;
    public boolean supportsMultiWindow;
    public boolean supportsPocketStudioMultiWindow;
    public boolean supportsSplitScreenMultiWindow;
    public ActivityManager.TaskDescription taskDescription;
    public int taskId;
    public WindowContainerToken token;
    public ComponentName topActivity;
    public ActivityInfo topActivityInfo;
    public Rect topActivityLetterboxInsets;
    public int topActivityType;
    public int uid;
    public int userId;
    public int displayAreaFeatureId = -1;
    public final Configuration configuration = new Configuration();
    public ArrayList<IBinder> launchCookies = new ArrayList<>();
    public AppCompatTaskInfo appCompatTaskInfo = AppCompatTaskInfo.create();

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaskInfo() {
    }

    private TaskInfo(Parcel source) {
        readFromParcel(source);
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public WindowContainerToken getToken() {
        return this.token;
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public PictureInPictureParams getPictureInPictureParams() {
        return this.pictureInPictureParams;
    }

    public boolean shouldDockBigOverlays() {
        return this.shouldDockBigOverlays;
    }

    public int getWindowingMode() {
        return this.configuration.windowConfiguration.getWindowingMode();
    }

    public boolean isFreeform() {
        return this.configuration.windowConfiguration.getWindowingMode() == 5;
    }

    public int getActivityType() {
        return this.configuration.windowConfiguration.getActivityType();
    }

    public void addLaunchCookie(IBinder cookie) {
        if (cookie == null || this.launchCookies.contains(cookie)) {
            return;
        }
        this.launchCookies.add(cookie);
    }

    public boolean containsLaunchCookie(IBinder cookie) {
        return this.launchCookies.contains(cookie);
    }

    public int getParentTaskId() {
        return this.parentTaskId;
    }

    public boolean hasParentTask() {
        return this.parentTaskId != -1;
    }

    public int getDisplayId() {
        return this.displayId;
    }

    public boolean equalsForTaskOrganizer(TaskInfo that) {
        return that != null && this.topActivityType == that.topActivityType && this.isResizeable == that.isResizeable && this.supportsMultiWindow == that.supportsMultiWindow && this.displayAreaFeatureId == that.displayAreaFeatureId && Objects.equals(this.positionInParent, that.positionInParent) && Objects.equals(this.pictureInPictureParams, that.pictureInPictureParams) && Objects.equals(Boolean.valueOf(this.shouldDockBigOverlays), Boolean.valueOf(that.shouldDockBigOverlays)) && Objects.equals(this.displayCutoutInsets, that.displayCutoutInsets) && getWindowingMode() == that.getWindowingMode() && this.configuration.uiMode == that.configuration.uiMode && Objects.equals(this.taskDescription, that.taskDescription) && this.isFocused == that.isFocused && this.isVisible == that.isVisible && this.isVisibleRequested == that.isVisibleRequested && this.isSleeping == that.isSleeping && Objects.equals(this.mTopActivityLocusId, that.mTopActivityLocusId) && this.parentTaskId == that.parentTaskId && Objects.equals(this.topActivity, that.topActivity) && this.isTopActivityTransparent == that.isTopActivityTransparent && this.appCompatTaskInfo.equalsForTaskOrganizer(that.appCompatTaskInfo);
    }

    public boolean equalsForCompatUi(TaskInfo that) {
        if (that == null) {
            return false;
        }
        boolean hasCompatUI = this.appCompatTaskInfo.hasCompatUI();
        if (this.displayId != that.displayId || this.taskId != that.taskId || this.isFocused != that.isFocused || this.isTopActivityTransparent != that.isTopActivityTransparent || !this.appCompatTaskInfo.equalsForCompatUi(that.appCompatTaskInfo)) {
            return false;
        }
        if (hasCompatUI && !this.configuration.windowConfiguration.getBounds().equals(that.configuration.windowConfiguration.getBounds())) {
            return false;
        }
        if (hasCompatUI && this.configuration.getLayoutDirection() != that.configuration.getLayoutDirection()) {
            return false;
        }
        if (!hasCompatUI || this.configuration.uiMode == that.configuration.uiMode) {
            return !hasCompatUI || this.isVisible == that.isVisible;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void readFromParcel(Parcel source) {
        this.userId = source.readInt();
        this.taskId = source.readInt();
        this.displayId = source.readInt();
        this.isRunning = source.readBoolean();
        this.baseIntent = (Intent) source.readTypedObject(Intent.CREATOR);
        this.baseActivity = ComponentName.readFromParcel(source);
        this.topActivity = ComponentName.readFromParcel(source);
        this.origActivity = ComponentName.readFromParcel(source);
        this.realActivity = ComponentName.readFromParcel(source);
        this.numActivities = source.readInt();
        this.lastActiveTime = source.readLong();
        this.taskDescription = (ActivityManager.TaskDescription) source.readTypedObject(ActivityManager.TaskDescription.CREATOR);
        this.supportsMultiWindow = source.readBoolean();
        this.resizeMode = source.readInt();
        this.configuration.readFromParcel(source);
        this.token = (WindowContainerToken) WindowContainerToken.CREATOR.createFromParcel(source);
        this.topActivityType = source.readInt();
        this.pictureInPictureParams = (PictureInPictureParams) source.readTypedObject(PictureInPictureParams.CREATOR);
        this.shouldDockBigOverlays = source.readBoolean();
        this.launchIntoPipHostTaskId = source.readInt();
        this.lastParentTaskIdBeforePip = source.readInt();
        this.displayCutoutInsets = (Rect) source.readTypedObject(Rect.CREATOR);
        this.topActivityInfo = (ActivityInfo) source.readTypedObject(ActivityInfo.CREATOR);
        this.isResizeable = source.readBoolean();
        this.minWidth = source.readInt();
        this.minHeight = source.readInt();
        this.defaultMinSize = source.readInt();
        source.readBinderList(this.launchCookies);
        this.positionInParent = (Point) source.readTypedObject(Point.CREATOR);
        this.parentTaskId = source.readInt();
        this.isFocused = source.readBoolean();
        this.isVisible = source.readBoolean();
        this.isVisibleRequested = source.readBoolean();
        this.isSleeping = source.readBoolean();
        this.mTopActivityLocusId = (LocusId) source.readTypedObject(LocusId.CREATOR);
        this.displayAreaFeatureId = source.readInt();
        this.isTopActivityTransparent = source.readBoolean();
        this.appCompatTaskInfo = (AppCompatTaskInfo) source.readTypedObject(AppCompatTaskInfo.CREATOR);
        this.topActivityLetterboxInsets = (Rect) source.readTypedObject(Rect.CREATOR);
        this.supportsSplitScreenMultiWindow = source.readBoolean();
        this.supportsPocketStudioMultiWindow = source.readBoolean();
        this.isInFlexibleEmbedded = source.readBoolean();
        this.uid = source.readInt();
        this.pid = source.readInt();
        this.mOplusExtraBundle = source.readBundle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.userId);
        dest.writeInt(this.taskId);
        dest.writeInt(this.displayId);
        dest.writeBoolean(this.isRunning);
        dest.writeTypedObject(this.baseIntent, 0);
        ComponentName.writeToParcel(this.baseActivity, dest);
        ComponentName.writeToParcel(this.topActivity, dest);
        ComponentName.writeToParcel(this.origActivity, dest);
        ComponentName.writeToParcel(this.realActivity, dest);
        dest.writeInt(this.numActivities);
        dest.writeLong(this.lastActiveTime);
        dest.writeTypedObject(this.taskDescription, flags);
        dest.writeBoolean(this.supportsMultiWindow);
        dest.writeInt(this.resizeMode);
        this.configuration.writeToParcel(dest, flags);
        this.token.writeToParcel(dest, flags);
        dest.writeInt(this.topActivityType);
        dest.writeTypedObject(this.pictureInPictureParams, flags);
        dest.writeBoolean(this.shouldDockBigOverlays);
        dest.writeInt(this.launchIntoPipHostTaskId);
        dest.writeInt(this.lastParentTaskIdBeforePip);
        dest.writeTypedObject(this.displayCutoutInsets, flags);
        dest.writeTypedObject(this.topActivityInfo, flags);
        dest.writeBoolean(this.isResizeable);
        dest.writeInt(this.minWidth);
        dest.writeInt(this.minHeight);
        dest.writeInt(this.defaultMinSize);
        dest.writeBinderList(this.launchCookies);
        dest.writeTypedObject(this.positionInParent, flags);
        dest.writeInt(this.parentTaskId);
        dest.writeBoolean(this.isFocused);
        dest.writeBoolean(this.isVisible);
        dest.writeBoolean(this.isVisibleRequested);
        dest.writeBoolean(this.isSleeping);
        dest.writeTypedObject(this.mTopActivityLocusId, flags);
        dest.writeInt(this.displayAreaFeatureId);
        dest.writeBoolean(this.isTopActivityTransparent);
        dest.writeTypedObject(this.appCompatTaskInfo, flags);
        dest.writeTypedObject(this.topActivityLetterboxInsets, flags);
        dest.writeBoolean(this.supportsSplitScreenMultiWindow);
        dest.writeBoolean(this.supportsPocketStudioMultiWindow);
        dest.writeBoolean(this.isInFlexibleEmbedded);
        dest.writeInt(this.uid);
        dest.writeInt(this.pid);
        dest.writeBundle(this.mOplusExtraBundle);
    }

    public String toString() {
        return "TaskInfo{userId=" + this.userId + " taskId=" + this.taskId + " displayId=" + this.displayId + " isRunning=" + this.isRunning + " baseIntent=" + this.baseIntent + " baseActivity=" + this.baseActivity + " topActivity=" + this.topActivity + " origActivity=" + this.origActivity + " realActivity=" + this.realActivity + " numActivities=" + this.numActivities + " lastActiveTime=" + this.lastActiveTime + " supportsSplitScreenMultiWindow=" + this.supportsSplitScreenMultiWindow + " supportsMultiWindow=" + this.supportsMultiWindow + " supportsPocketStudioMultiWindow=" + this.supportsPocketStudioMultiWindow + " isInFlexibleEmbedded = " + this.isInFlexibleEmbedded + " uid = " + this.uid + " pid = " + this.pid + " resizeMode=" + this.resizeMode + " isResizeable=" + this.isResizeable + " minWidth=" + this.minWidth + " minHeight=" + this.minHeight + " defaultMinSize=" + this.defaultMinSize + " token=" + this.token + " topActivityType=" + this.topActivityType + " pictureInPictureParams=" + this.pictureInPictureParams + " shouldDockBigOverlays=" + this.shouldDockBigOverlays + " launchIntoPipHostTaskId=" + this.launchIntoPipHostTaskId + " lastParentTaskIdBeforePip=" + this.lastParentTaskIdBeforePip + " displayCutoutSafeInsets=" + this.displayCutoutInsets + " topActivityInfo=" + this.topActivityInfo + " launchCookies=" + this.launchCookies + " positionInParent=" + this.positionInParent + " parentTaskId=" + this.parentTaskId + " isFocused=" + this.isFocused + " isVisible=" + this.isVisible + " isVisibleRequested=" + this.isVisibleRequested + " isSleeping=" + this.isSleeping + " locusId=" + this.mTopActivityLocusId + " displayAreaFeatureId=" + this.displayAreaFeatureId + " isTopActivityTransparent=" + this.isTopActivityTransparent + " appCompatTaskInfo=" + this.appCompatTaskInfo + " topActivityLetterboxInsets=" + this.topActivityLetterboxInsets + " mOplusExtraBundle = " + this.mOplusExtraBundle + "}";
    }
}
