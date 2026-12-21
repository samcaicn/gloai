package com.android.internal.protolog;

import com.android.internal.protolog.IBaseProtoLogImplExt;
import com.android.internal.protolog.common.ILogger;
import com.android.internal.protolog.common.IProtoLogGroup;
import com.android.internal.protolog.common.LogLevel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BaseProtoLogImplExtImpl implements IBaseProtoLogImplExt {
    private final LegacyProtoLogImpl mBase;
    private IBaseProtoLogImplExt.LogMonitor mLogMonitor;
    private IProtoLogChangeListener mProtoLogChangeListener;

    public BaseProtoLogImplExtImpl(Object base) {
        this.mBase = (LegacyProtoLogImpl) base;
    }

    public int setLogging(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
        List<String> groupsList = updateGroupList(new ArrayList<>(Arrays.asList(groups)));
        if (groupsList == null) {
            return -1;
        }
        return this.mBase.getWrapper().setLogging(setTextLogging, value, logger, (String[]) groupsList.toArray(new String[0]));
    }

    public void onLogStateChanged(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
        if (this.mProtoLogChangeListener != null) {
            this.mProtoLogChangeListener.onLogStateChanged(setTextLogging, value, logger, groups);
        }
    }

    public void setLogListener(IProtoLogChangeListener listener) {
        this.mProtoLogChangeListener = listener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0033, code lost:
    
        if (r2.equals("defaultlog") != false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.List<java.lang.String> updateGroupList(java.util.List<java.lang.String> r5) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.protolog.BaseProtoLogImplExtImpl.updateGroupList(java.util.List):java.util.List");
    }

    private List<String> buildDefaultTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_CONTAINERS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_FOCUS_LIGHT.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_ADD_REMOVE.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_STARTING_WINDOW.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_MOVEMENT.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_LOCKTASK.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_ORGANIZER.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_APP_TRANSITIONS.name());
        return groupsList;
    }

    private List<String> buildWindowTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_CONTAINERS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_FOCUS_LIGHT.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_ADD_REMOVE.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_FOCUS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_STARTING_WINDOW.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_MOVEMENT.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_LOCKTASK.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_TASKS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_ORGANIZER.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_APP_TRANSITIONS.name());
        return groupsList;
    }

    private List<String> buildRefreshTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_RESIZE.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_STATES.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_IME.name());
        return groupsList;
    }

    private List<String> buildAnimationTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_APP_TRANSITIONS_ANIM.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_RECENTS_ANIMATIONS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_DRAW.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_REMOTE_ANIMATIONS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_TRANSITIONS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_TRANSITIONS_MIN.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_SYNC_ENGINE.name());
        return groupsList;
    }

    private List<String> buildScreenTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_SCREEN_ON.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_BOOT.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_KEEP_SCREEN_ON.name());
        return groupsList;
    }

    private List<String> buildAppTokenTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_APP_TRANSITIONS.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_SWITCH.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_WINDOW_TRANSITIONS.name());
        return groupsList;
    }

    private List<String> buildConfigTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_ORIENTATION.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_CONFIGURATION.name());
        return groupsList;
    }

    private List<String> buildTraceTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_DEBUG_SYNC_ENGINE.name());
        return groupsList;
    }

    private List<String> buildSurfaceTags(List<String> groupsList) {
        groupsList.add(ProtoLogGroup.WM_SHOW_TRANSACTIONS.name());
        groupsList.add(ProtoLogGroup.WM_SHOW_SURFACE_ALLOC.name());
        groupsList.add(ProtoLogGroup.WM_DEBUG_SYNC_ENGINE.name());
        return groupsList;
    }

    public void setLogMonitor(IBaseProtoLogImplExt.LogMonitor monitor) {
        if (this.mLogMonitor != monitor) {
            this.mLogMonitor = monitor;
        }
    }

    public void log(LogLevel level, IProtoLogGroup group, int messageHash, int paramsMask, String messageString, Object[] args) {
        if (this.mLogMonitor != null) {
            this.mLogMonitor.log(level, group, messageHash, paramsMask, messageString, args);
        }
    }

    public boolean isProtoEnabled() {
        return this.mLogMonitor != null;
    }
}
