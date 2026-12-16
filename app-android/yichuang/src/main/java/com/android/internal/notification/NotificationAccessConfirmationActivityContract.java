package com.android.internal.notification;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class NotificationAccessConfirmationActivityContract {
    public static final String EXTRA_COMPONENT_NAME = "component_name";
    public static final String EXTRA_USER_ID = "user_id";

    public static Intent launcherIntent(Context context, int userId, ComponentName component) {
        return new Intent().setComponent(ComponentName.unflattenFromString(context.getString(R.string.default_wallpaper_component))).putExtra(EXTRA_USER_ID, userId).putExtra(EXTRA_COMPONENT_NAME, component);
    }
}
