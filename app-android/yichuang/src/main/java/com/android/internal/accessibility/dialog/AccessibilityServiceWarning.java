package com.android.internal.accessibility.dialog;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.BidiFormatter;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class AccessibilityServiceWarning {
    public static AlertDialog createAccessibilityServiceWarningDialog(Context context, AccessibilityServiceInfo info, View.OnClickListener allowListener, View.OnClickListener denyListener, View.OnClickListener uninstallListener) {
        AlertDialog ad = new AlertDialog.Builder(context).setView(createAccessibilityServiceWarningDialogContentView(context, info, allowListener, denyListener, uninstallListener)).setCancelable(true).create();
        Window window = ad.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.privateFlags |= 524288;
        params.type = WindowManager.LayoutParams.TYPE_SYSTEM_DIALOG;
        window.setAttributes(params);
        return ad;
    }

    public static View createAccessibilityServiceWarningDialogContentView(Context context, AccessibilityServiceInfo info, View.OnClickListener allowListener, View.OnClickListener denyListener, View.OnClickListener uninstallListener) {
        Drawable icon;
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(LayoutInflater.class);
        View content = inflater.inflate(R.layout.accessibility_shortcut_chooser_item, (ViewGroup) null);
        if (info.getResolveInfo().getIconResource() == 0) {
            icon = context.getDrawable(R.drawable.ic_commit_search_api_holo_light);
        } else {
            icon = info.getResolveInfo().loadIcon(context.getPackageManager());
        }
        ImageView permissionDialogIcon = (ImageView) content.findViewById(R.id.action_bar_container);
        permissionDialogIcon.setImageDrawable(icon);
        TextView permissionDialogTitle = (TextView) content.findViewById(R.id.action_bar_spinner);
        permissionDialogTitle.lambda$setTextAsync$0(context.getString(R.string.accessibility_system_action_quick_settings_label, getServiceName(context, info)));
        Button permissionAllowButton = (Button) content.findViewById(R.id.action_bar_subtitle);
        Button permissionDenyButton = (Button) content.findViewById(R.id.action_bar_title);
        permissionAllowButton.setOnClickListener(allowListener);
        permissionAllowButton.setOnTouchListener(getTouchConsumingListener());
        permissionDenyButton.setOnClickListener(denyListener);
        Button uninstallButton = (Button) content.findViewById(R.id.action_context_bar);
        if (!info.getResolveInfo().serviceInfo.applicationInfo.isSystemApp()) {
            uninstallButton.setVisibility(0);
            uninstallButton.setOnClickListener(uninstallListener);
        }
        return content;
    }

    public static View.OnTouchListener getTouchConsumingListener() {
        return new View.OnTouchListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityServiceWarning$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AccessibilityServiceWarning.lambda$getTouchConsumingListener$0(view, motionEvent);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$getTouchConsumingListener$0(View view, MotionEvent event) {
        if ((event.getFlags() & 1) == 0 && (event.getFlags() & 2) == 0) {
            return false;
        }
        if (event.getAction() == 1) {
            Toast.makeText(view.getContext(), R.string.accessibility_system_action_on_screen_a11y_shortcut_chooser_label, 0).show();
        }
        return true;
    }

    private static CharSequence getServiceName(Context context, AccessibilityServiceInfo info) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        CharSequence label = info.getResolveInfo().loadLabel(context.getPackageManager());
        return BidiFormatter.getInstance(locale).unicodeWrap(label);
    }
}
