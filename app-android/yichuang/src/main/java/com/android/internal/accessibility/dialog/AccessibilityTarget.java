package com.android.internal.accessibility.dialog;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.Flags;
import com.android.internal.accessibility.dialog.TargetAdapter;
import com.android.internal.accessibility.util.ShortcutUtils;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class AccessibilityTarget implements TargetOperations, OnTargetSelectedListener, OnTargetCheckedChangeListener {
    private ComponentName mComponentName;
    private Context mContext;
    private int mFragmentType;
    private Drawable mIcon;
    private String mId;
    private String mKey;
    private CharSequence mLabel;
    private boolean mShortcutEnabled;
    private int mShortcutType;
    private CharSequence mStateDescription;
    private int mUid;

    public AccessibilityTarget(Context context, int shortcutType, int fragmentType, boolean isShortcutSwitched, String id, int uid, CharSequence label, Drawable icon, String key) {
        this.mContext = context;
        this.mShortcutType = shortcutType;
        this.mFragmentType = fragmentType;
        this.mShortcutEnabled = isShortcutSwitched;
        this.mId = id;
        this.mUid = uid;
        this.mComponentName = ComponentName.unflattenFromString(id);
        this.mLabel = label;
        this.mIcon = icon;
        this.mKey = key;
    }

    @Override // com.android.internal.accessibility.dialog.TargetOperations
    public void updateActionItem(TargetAdapter.ViewHolder holder, int shortcutMenuMode) {
        holder.mCheckBoxView.setEnabled(true);
        holder.mIconView.setEnabled(true);
        holder.mLabelView.setEnabled(true);
        holder.mStatusView.setEnabled(true);
        boolean isEditMenuMode = shortcutMenuMode == 1;
        holder.mCheckBoxView.setChecked(isEditMenuMode && isShortcutEnabled());
        holder.mCheckBoxView.setVisibility(isEditMenuMode ? 0 : 8);
        holder.mIconView.setImageDrawable(getIcon());
        holder.mLabelView.lambda$setTextAsync$0(getLabel());
        holder.mStatusView.setVisibility(8);
    }

    @Override // com.android.internal.accessibility.dialog.OnTargetSelectedListener
    public void onSelected() {
        AccessibilityManager am = (AccessibilityManager) getContext().getSystemService(AccessibilityManager.class);
        switch (getShortcutType()) {
            case 1:
                am.notifyAccessibilityButtonClicked(getContext().getDisplayId(), getId());
                return;
            case 2:
                am.performAccessibilityShortcut(getId());
                return;
            default:
                throw new IllegalStateException("Unexpected shortcut type");
        }
    }

    @Override // com.android.internal.accessibility.dialog.OnTargetCheckedChangeListener
    public void onCheckedChanged(boolean isChecked) {
        setShortcutEnabled(isChecked);
        if (Flags.migrateEnableShortcuts()) {
            AccessibilityManager am = (AccessibilityManager) getContext().getSystemService(AccessibilityManager.class);
            am.enableShortcutsForTargets(isChecked, getShortcutType(), Set.of(this.mId), UserHandle.myUserId());
        } else if (isChecked) {
            ShortcutUtils.optInValueToSettings(getContext(), getShortcutType(), getId());
        } else {
            ShortcutUtils.optOutValueFromSettings(getContext(), getShortcutType(), getId());
        }
    }

    public void setStateDescription(CharSequence stateDescription) {
        this.mStateDescription = stateDescription;
    }

    public CharSequence getStateDescription() {
        return this.mStateDescription;
    }

    public void setShortcutEnabled(boolean enabled) {
        this.mShortcutEnabled = enabled;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getShortcutType() {
        return this.mShortcutType;
    }

    public int getFragmentType() {
        return this.mFragmentType;
    }

    public boolean isShortcutEnabled() {
        return this.mShortcutEnabled;
    }

    public String getId() {
        return this.mId;
    }

    public int getUid() {
        return this.mUid;
    }

    public ComponentName getComponentName() {
        return this.mComponentName;
    }

    public CharSequence getLabel() {
        return this.mLabel;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public String getKey() {
        return this.mKey;
    }
}
