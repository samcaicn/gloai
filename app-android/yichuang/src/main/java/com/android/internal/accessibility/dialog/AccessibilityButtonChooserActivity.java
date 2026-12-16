package com.android.internal.accessibility.dialog;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.accessibility.util.AccessibilityStatsLogUtils;
import com.android.internal.widget.ResolverDrawerLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class AccessibilityButtonChooserActivity extends Activity {
    private final List<AccessibilityTarget> mTargets = new ArrayList();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int i;
        int i2;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.accessibility_button_chooser);
        ResolverDrawerLayout rdl = findViewById(R.id.date_picker_header_date);
        if (rdl != null) {
            rdl.setOnDismissedListener(new ResolverDrawerLayout.OnDismissedListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityButtonChooserActivity$$ExternalSyntheticLambda0
                public final void onDismissed() {
                    AccessibilityButtonChooserActivity.this.finish();
                }
            });
        }
        String component = Settings.Secure.getString(getContentResolver(), "accessibility_button_target_component");
        AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService(AccessibilityManager.class);
        boolean isTouchExploreOn = accessibilityManager.isTouchExplorationEnabled();
        boolean isGestureNavigateEnabled = 2 == getResources().getInteger(R.integer.db_connection_pool_size);
        if (isGestureNavigateEnabled) {
            TextView promptPrologue = (TextView) findViewById(R.id.action3);
            if (isTouchExploreOn) {
                i2 = R.string.accessibility_system_action_screenshot_label;
            } else {
                i2 = R.string.action_bar_home_description;
            }
            promptPrologue.setText(i2);
        }
        if (TextUtils.isEmpty(component)) {
            TextView prompt = (TextView) findViewById(R.id.action2);
            if (isGestureNavigateEnabled) {
                if (isTouchExploreOn) {
                    i = R.string.accessibility_system_action_recents_label;
                } else {
                    i = R.string.accessibility_uncheck_legacy_item_warning;
                }
                prompt.setText(i);
            }
            prompt.setVisibility(0);
        }
        this.mTargets.addAll(AccessibilityTargetHelper.getTargets(this, 1));
        GridView gridview = (GridView) findViewById(R.id.action1);
        gridview.setAdapter((ListAdapter) new ButtonTargetAdapter(this.mTargets));
        gridview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.android.internal.accessibility.dialog.AccessibilityButtonChooserActivity$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
                AccessibilityButtonChooserActivity.this.lambda$onCreate$0(adapterView, view, i3, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(AdapterView parent, View view, int position, long id) {
        String name = this.mTargets.get(position).getId();
        if (name.equals(AccessibilityShortcutController.MAGNIFICATION_CONTROLLER_NAME)) {
            name = AccessibilityShortcutController.MAGNIFICATION_COMPONENT_NAME.flattenToString();
        }
        ComponentName componentName = ComponentName.unflattenFromString(name);
        AccessibilityStatsLogUtils.logAccessibilityButtonLongPressStatus(componentName);
        Settings.Secure.putString(getContentResolver(), "accessibility_button_target_component", this.mTargets.get(position).getId());
        finish();
    }
}
