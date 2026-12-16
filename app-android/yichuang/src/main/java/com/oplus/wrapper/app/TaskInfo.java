package com.oplus.wrapper.app;

import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.os.IBinder;
import com.oplus.wrapper.window.WindowContainerToken;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TaskInfo {
    private final android.app.TaskInfo mTarget;

    public TaskInfo(android.app.TaskInfo taskInfo) {
        this.mTarget = taskInfo;
    }

    public ActivityInfo getTopActivityInfo() {
        return this.mTarget.topActivityInfo;
    }

    public void setTopActivityInfo(ActivityInfo value) {
        this.mTarget.topActivityInfo = value;
    }

    public ComponentName getRealActivity() {
        return this.mTarget.realActivity;
    }

    public void setRealActivity(ComponentName acvitity) {
        this.mTarget.realActivity = acvitity;
    }

    public Configuration getConfiguration() {
        return this.mTarget.configuration;
    }

    public int getUserId() {
        return this.mTarget.userId;
    }

    public void setUserId(int userId) {
        this.mTarget.userId = userId;
    }

    public long getLastActiveTime() {
        return this.mTarget.lastActiveTime;
    }

    public void setLastActiveTime(long time) {
        this.mTarget.lastActiveTime = time;
    }

    public int getDisplayId() {
        return this.mTarget.displayId;
    }

    public void setDisplayId(int displayId) {
        this.mTarget.displayId = displayId;
    }

    public boolean getSupportsMultiWindow() {
        return this.mTarget.supportsMultiWindow;
    }

    public void setSupportsMultiWindow(boolean support) {
        this.mTarget.supportsMultiWindow = support;
    }

    public int getWindowingMode() {
        return this.mTarget.getWindowingMode();
    }

    public int getActivityType() {
        return this.mTarget.getActivityType();
    }

    public int getTopActivityType() {
        return this.mTarget.topActivityType;
    }

    public void setTopActivityType(int type) {
        this.mTarget.topActivityType = type;
    }

    public PictureInPictureParams getPictureInPictureParams() {
        return this.mTarget.getPictureInPictureParams();
    }

    public WindowContainerToken getToken() {
        return new WindowContainerToken(this.mTarget.getToken());
    }

    public ArrayList<IBinder> getLaunchCookies() {
        return this.mTarget.launchCookies;
    }

    public void setLaunchCookies(ArrayList<IBinder> list) {
        this.mTarget.launchCookies = list;
    }

    public int getParentTaskId() {
        return this.mTarget.getParentTaskId();
    }
}
