package com.volcengine.zeus.activity;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Application;
import android.app.Dialog;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.LoaderManager;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.SharedElementCallback;
import android.app.TaskStackBuilder;
import android.app.VoiceInteractor;
import android.app.assist.AssistContent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.PersistableBundle;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toolbar;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.volcengine.zeus.plugin.Plugin;
import glide.a0.a.c.b;
import glide.a0.a.c.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Consumer;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class GenerateProxyAppCompatActivity extends AppCompatActivity implements b {
    public Plugin mPlugin;
    public GeneratePluginAppCompatActivity mTargetActivity;

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.addContentView(view, layoutParams);
        } else {
            super.addContentView(view, layoutParams);
        }
    }

    public void attachBaseContext(Context context) {
        c.d(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void closeContextMenu() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.closeContextMenu();
        } else {
            super/*android.app.Activity*/.closeContextMenu();
        }
    }

    public void closeOptionsMenu() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.closeOptionsMenu();
        } else {
            super.closeOptionsMenu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PendingIntent createPendingResult(int i2, Intent intent, int i3) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.createPendingResult(i2, intent, i3);
        }
        return super/*android.app.Activity*/.createPendingResult(i2, intent, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchGenericMotionEvent(motionEvent);
        }
        return super/*android.app.Activity*/.dispatchGenericMotionEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchKeyEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchKeyShortcutEvent(keyEvent);
        }
        return super/*androidx.core.app.ComponentActivity*/.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        return super/*android.app.Activity*/.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchTouchEvent(motionEvent);
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.dispatchTrackballEvent(motionEvent);
        }
        return super/*android.app.Activity*/.dispatchTrackballEvent(motionEvent);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.dump(str, fileDescriptor, printWriter, strArr);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void enterPictureInPictureMode() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.enterPictureInPictureMode();
        } else {
            super/*android.app.Activity*/.enterPictureInPictureMode();
        }
    }

    public View findViewById(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.findViewById(i2);
        }
        return super.findViewById(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.a0.a.c.b
    public void finish() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finish();
        } else {
            super/*android.app.Activity*/.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishActivity(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishActivity(i2);
        } else {
            super/*android.app.Activity*/.finishActivity(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishActivityFromChild(Activity activity, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishActivityFromChild(activity, i2);
        } else {
            super/*android.app.Activity*/.finishActivityFromChild(activity, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishAffinity() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishAffinity();
        } else {
            super/*android.app.Activity*/.finishAffinity();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishAfterTransition() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishAfterTransition();
        } else {
            super/*android.app.Activity*/.finishAfterTransition();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishAndRemoveTask() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishAndRemoveTask();
        } else {
            super/*android.app.Activity*/.finishAndRemoveTask();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishFromChild(Activity activity) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.finishFromChild(activity);
        } else {
            super/*android.app.Activity*/.finishFromChild(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionBar getActionBar() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getActionBar();
        }
        return super/*android.app.Activity*/.getActionBar();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentName getCallingActivity() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getCallingActivity();
        }
        return super/*android.app.Activity*/.getCallingActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getCallingPackage() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getCallingPackage();
        }
        return super/*android.app.Activity*/.getCallingPackage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getChangingConfigurations() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getChangingConfigurations();
        }
        return super/*android.app.Activity*/.getChangingConfigurations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentName getComponentName() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getComponentName();
        }
        return super/*android.app.Activity*/.getComponentName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Scene getContentScene() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getContentScene();
        }
        return super/*android.app.Activity*/.getContentScene();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionManager getContentTransitionManager() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getContentTransitionManager();
        }
        return super/*android.app.Activity*/.getContentTransitionManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View getCurrentFocus() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getCurrentFocus();
        }
        return super/*android.app.Activity*/.getCurrentFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentManager getFragmentManager() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getFragmentManager();
        }
        return super/*android.app.Activity*/.getFragmentManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.a0.a.c.b
    public Intent getIntent() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getIntent();
        }
        return super/*android.app.Activity*/.getIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object getLastNonConfigurationInstance() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getLastNonConfigurationInstance();
        }
        return super/*android.app.Activity*/.getLastNonConfigurationInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutInflater getLayoutInflater() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getLayoutInflater();
        }
        return super/*android.app.Activity*/.getLayoutInflater();
    }

    public Lifecycle getLifecycle() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getLifecycle();
        }
        return super/*androidx.activity.ComponentActivity*/.getLifecycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoaderManager getLoaderManager() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getLoaderManager();
        }
        return super/*android.app.Activity*/.getLoaderManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getLocalClassName() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getLocalClassName();
        }
        return super/*android.app.Activity*/.getLocalClassName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getMaxNumPictureInPictureActions() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getMaxNumPictureInPictureActions();
        }
        return super/*android.app.Activity*/.getMaxNumPictureInPictureActions();
    }

    public MenuInflater getMenuInflater() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getMenuInflater();
        }
        return super.getMenuInflater();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getParentActivityIntent() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getParentActivityIntent();
        }
        return super/*android.app.Activity*/.getParentActivityIntent();
    }

    @Override // glide.a0.a.c.b
    public Plugin getPlugin() {
        return this.mPlugin;
    }

    @Override // glide.a0.a.c.b
    public abstract String getPluginPkgName();

    /* JADX WARN: Multi-variable type inference failed */
    public SharedPreferences getPreferences(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getPreferences(i2);
        }
        return super/*android.app.Activity*/.getPreferences(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri getReferrer() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getReferrer();
        }
        return super/*android.app.Activity*/.getReferrer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getRequestedOrientation() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getRequestedOrientation();
        }
        return super/*android.app.Activity*/.getRequestedOrientation();
    }

    public androidx.appcompat.app.ActionBar getSupportActionBar() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getSupportActionBar();
        }
        return super.getSupportActionBar();
    }

    public androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getSupportFragmentManager();
        }
        return super/*androidx.fragment.app.FragmentActivity*/.getSupportFragmentManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object getSystemService(String str) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getSystemService(str);
        }
        return super/*android.app.Activity*/.getSystemService(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTaskId() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getTaskId();
        }
        return super/*android.app.Activity*/.getTaskId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceInteractor getVoiceInteractor() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getVoiceInteractor();
        }
        return super/*android.app.Activity*/.getVoiceInteractor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Window getWindow() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getWindow();
        }
        return super/*android.app.Activity*/.getWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowManager getWindowManager() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.getWindowManager();
        }
        return super/*android.app.Activity*/.getWindowManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean hasWindowFocus() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.hasWindowFocus();
        }
        return super/*android.app.Activity*/.hasWindowFocus();
    }

    public void invalidateOptionsMenu() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.invalidateOptionsMenu();
        } else {
            super.invalidateOptionsMenu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isActivityTransitionRunning() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isActivityTransitionRunning();
        }
        return super/*android.app.Activity*/.isActivityTransitionRunning();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isChangingConfigurations() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isChangingConfigurations();
        }
        return super/*android.app.Activity*/.isChangingConfigurations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDestroyed() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isDestroyed();
        }
        return super/*android.app.Activity*/.isDestroyed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isFinishing() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isFinishing();
        }
        return super/*android.app.Activity*/.isFinishing();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isImmersive() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isImmersive();
        }
        return super/*android.app.Activity*/.isImmersive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isInMultiWindowMode() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isInMultiWindowMode();
        }
        return super/*android.app.Activity*/.isInMultiWindowMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isInPictureInPictureMode() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isInPictureInPictureMode();
        }
        return super/*android.app.Activity*/.isInPictureInPictureMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isLocalVoiceInteractionSupported() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isLocalVoiceInteractionSupported();
        }
        return super/*android.app.Activity*/.isLocalVoiceInteractionSupported();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isTaskRoot() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isTaskRoot();
        }
        return super/*android.app.Activity*/.isTaskRoot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isVoiceInteraction() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isVoiceInteraction();
        }
        return super/*android.app.Activity*/.isVoiceInteraction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isVoiceInteractionRoot() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.isVoiceInteractionRoot();
        }
        return super/*android.app.Activity*/.isVoiceInteractionRoot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean moveTaskToBack(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.moveTaskToBack(z);
        }
        return super/*android.app.Activity*/.moveTaskToBack(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean navigateUpTo(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.navigateUpTo(intent);
        }
        return super/*android.app.Activity*/.navigateUpTo(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean navigateUpToFromChild(Activity activity, Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.navigateUpToFromChild(activity, intent);
        }
        return super/*android.app.Activity*/.navigateUpToFromChild(activity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActionModeFinished(ActionMode actionMode) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onActionModeFinished(actionMode);
        } else {
            super/*android.app.Activity*/.onActionModeFinished(actionMode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActionModeStarted(ActionMode actionMode) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onActionModeStarted(actionMode);
        } else {
            super/*android.app.Activity*/.onActionModeStarted(actionMode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityReenter(int i2, Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onActivityReenter(i2, intent);
        } else {
            super/*android.app.Activity*/.onActivityReenter(i2, intent);
        }
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onActivityResult(i2, i3, intent);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i2, i3, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onApplyThemeResource(Resources.Theme theme, int i2, boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onApplyThemeResource(theme, i2, z);
        } else {
            super/*android.app.Activity*/.onApplyThemeResource(theme, i2, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachFragment(Fragment fragment) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onAttachFragment(fragment);
        } else {
            super/*android.app.Activity*/.onAttachFragment(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onAttachedToWindow();
        } else {
            super/*android.app.Activity*/.onAttachedToWindow();
        }
    }

    public void onBackPressed() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onBackPressed();
        } else {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onChildTitleChanged(Activity activity, CharSequence charSequence) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onChildTitleChanged(activity, charSequence);
        } else {
            super/*android.app.Activity*/.onChildTitleChanged(activity, charSequence);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
        }
    }

    public void onContentChanged() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onContentChanged();
        } else {
            super.onContentChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onContextItemSelected(MenuItem menuItem) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onContextItemSelected(menuItem);
        }
        return super/*android.app.Activity*/.onContextItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onContextMenuClosed(Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onContextMenuClosed(menu);
        } else {
            super/*android.app.Activity*/.onContextMenuClosed(menu);
        }
    }

    public void onCreate(Bundle bundle) {
        c.e(this, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            super/*android.app.Activity*/.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence onCreateDescription() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateDescription();
        }
        return super/*android.app.Activity*/.onCreateDescription();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dialog onCreateDialog(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateDialog(i2);
        }
        return super/*android.app.Activity*/.onCreateDialog(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onCreateNavigateUpTaskStack(taskStackBuilder);
        } else {
            super/*android.app.Activity*/.onCreateNavigateUpTaskStack(taskStackBuilder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateOptionsMenu(menu);
        }
        return super/*android.app.Activity*/.onCreateOptionsMenu(menu);
    }

    public boolean onCreatePanelMenu(int i2, Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreatePanelMenu(i2, menu);
        }
        return super/*androidx.fragment.app.FragmentActivity*/.onCreatePanelMenu(i2, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View onCreatePanelView(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreatePanelView(i2);
        }
        return super/*android.app.Activity*/.onCreatePanelView(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateThumbnail(bitmap, canvas);
        }
        return super/*android.app.Activity*/.onCreateThumbnail(bitmap, canvas);
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateView(view, str, context, attributeSet);
        }
        return super/*androidx.fragment.app.FragmentActivity*/.onCreateView(view, str, context, attributeSet);
    }

    public void onDestroy() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onDestroy();
        } else {
            super.onDestroy();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onDetachedFromWindow();
        } else {
            super/*android.app.Activity*/.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onEnterAnimationComplete() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onEnterAnimationComplete();
        } else {
            super/*android.app.Activity*/.onEnterAnimationComplete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onGenericMotionEvent(motionEvent);
        }
        return super/*android.app.Activity*/.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onGetDirectActions(cancellationSignal, consumer);
        } else {
            super/*android.app.Activity*/.onGetDirectActions(cancellationSignal, consumer);
        }
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onKeyDown(i2, keyEvent);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onKeyLongPress(i2, keyEvent);
        }
        return super/*android.app.Activity*/.onKeyLongPress(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyMultiple(int i2, int i3, KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onKeyMultiple(i2, i3, keyEvent);
        }
        return super/*android.app.Activity*/.onKeyMultiple(i2, i3, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyShortcut(int i2, KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onKeyShortcut(i2, keyEvent);
        }
        return super/*android.app.Activity*/.onKeyShortcut(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onKeyUp(i2, keyEvent);
        }
        return super/*android.app.Activity*/.onKeyUp(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLocalVoiceInteractionStarted() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onLocalVoiceInteractionStarted();
        } else {
            super/*android.app.Activity*/.onLocalVoiceInteractionStarted();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLocalVoiceInteractionStopped() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onLocalVoiceInteractionStopped();
        } else {
            super/*android.app.Activity*/.onLocalVoiceInteractionStopped();
        }
    }

    public void onLowMemory() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onLowMemory();
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onLowMemory();
        }
    }

    public boolean onMenuOpened(int i2, Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onMenuOpened(i2, menu);
        }
        return super.onMenuOpened(i2, menu);
    }

    public void onMultiWindowModeChanged(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onMultiWindowModeChanged(z);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onMultiWindowModeChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onNavigateUp() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onNavigateUp();
        }
        return super/*android.app.Activity*/.onNavigateUp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onNavigateUpFromChild(Activity activity) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onNavigateUpFromChild(activity);
        }
        return super/*android.app.Activity*/.onNavigateUpFromChild(activity);
    }

    public void onNewIntent(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onNewIntent(intent);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onNewIntent(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onOptionsItemSelected(menuItem);
        }
        return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onOptionsMenuClosed(Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onOptionsMenuClosed(menu);
        } else {
            super/*android.app.Activity*/.onOptionsMenuClosed(menu);
        }
    }

    public void onPanelClosed(int i2, Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPanelClosed(i2, menu);
        } else {
            super.onPanelClosed(i2, menu);
        }
    }

    public void onPause() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPause();
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onPause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
        } else {
            super/*android.app.Activity*/.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
        }
    }

    public void onPictureInPictureModeChanged(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPictureInPictureModeChanged(z);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onPictureInPictureModeChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onPictureInPictureRequested() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onPictureInPictureRequested();
        }
        return super/*android.app.Activity*/.onPictureInPictureRequested();
    }

    public void onPostCreate(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPostCreate(bundle);
        } else {
            super.onPostCreate(bundle);
        }
    }

    public void onPostResume() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPostResume();
        } else {
            super.onPostResume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPrepareDialog(int i2, Dialog dialog) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPrepareDialog(i2, dialog);
        } else {
            super/*android.app.Activity*/.onPrepareDialog(i2, dialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPrepareNavigateUpTaskStack(taskStackBuilder);
        } else {
            super/*android.app.Activity*/.onPrepareNavigateUpTaskStack(taskStackBuilder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onPrepareOptionsMenu(Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onPrepareOptionsMenu(menu);
        }
        return super/*android.app.Activity*/.onPrepareOptionsMenu(menu);
    }

    public boolean onPreparePanel(int i2, View view, Menu menu) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onPreparePanel(i2, view, menu);
        }
        return super/*androidx.fragment.app.FragmentActivity*/.onPreparePanel(i2, view, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onProvideAssistContent(AssistContent assistContent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onProvideAssistContent(assistContent);
        } else {
            super/*android.app.Activity*/.onProvideAssistContent(assistContent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onProvideAssistData(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onProvideAssistData(bundle);
        } else {
            super/*android.app.Activity*/.onProvideAssistData(bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onProvideKeyboardShortcuts(list, menu, i2);
        } else {
            super/*android.app.Activity*/.onProvideKeyboardShortcuts(list, menu, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri onProvideReferrer() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onProvideReferrer();
        }
        return super/*android.app.Activity*/.onProvideReferrer();
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onRequestPermissionsResult(i2, strArr, iArr);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i2, strArr, iArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onRestart();
        } else {
            super/*android.app.Activity*/.onRestart();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onRestoreInstanceState(bundle);
        } else {
            super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        }
    }

    public void onResume() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onResume();
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onResume();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onSaveInstanceState(bundle);
        } else {
            super.onSaveInstanceState(bundle);
        }
        bundle.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onSearchRequested() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onSearchRequested();
        }
        return super/*android.app.Activity*/.onSearchRequested();
    }

    public void onStart() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onStart();
        } else {
            super.onStart();
        }
    }

    public void onStateNotSaved() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onStateNotSaved();
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onStateNotSaved();
        }
    }

    public void onStop() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onStop();
        } else {
            super.onStop();
        }
    }

    public void onTitleChanged(CharSequence charSequence, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onTitleChanged(charSequence, i2);
        } else {
            super.onTitleChanged(charSequence, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTopResumedActivityChanged(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onTopResumedActivityChanged(z);
        } else {
            super/*android.app.Activity*/.onTopResumedActivityChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onTouchEvent(motionEvent);
        }
        return super/*android.app.Activity*/.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onTrackballEvent(motionEvent);
        }
        return super/*android.app.Activity*/.onTrackballEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTrimMemory(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onTrimMemory(i2);
        } else {
            super/*android.app.Activity*/.onTrimMemory(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onUserInteraction();
        } else {
            super/*android.app.Activity*/.onUserInteraction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserLeaveHint() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onUserLeaveHint();
        } else {
            super/*android.app.Activity*/.onUserLeaveHint();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onVisibleBehindCanceled() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onVisibleBehindCanceled();
        } else {
            super/*android.app.Activity*/.onVisibleBehindCanceled();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onWindowAttributesChanged(layoutParams);
        } else {
            super/*android.app.Activity*/.onWindowAttributesChanged(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onWindowFocusChanged(z);
        } else {
            super/*android.app.Activity*/.onWindowFocusChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onWindowStartingActionMode(callback);
        }
        return super/*android.app.Activity*/.onWindowStartingActionMode(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void openContextMenu(View view) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.openContextMenu(view);
        } else {
            super/*android.app.Activity*/.openContextMenu(view);
        }
    }

    public void openOptionsMenu() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.openOptionsMenu();
        } else {
            super.openOptionsMenu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void overridePendingTransition(int i2, int i3) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.overridePendingTransition(i2, i3);
        } else {
            super/*android.app.Activity*/.overridePendingTransition(i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void postponeEnterTransition() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.postponeEnterTransition();
        } else {
            super/*android.app.Activity*/.postponeEnterTransition();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void recreate() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.recreate();
        } else {
            super/*android.app.Activity*/.recreate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        } else {
            super/*android.app.Activity*/.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void registerForContextMenu(View view) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.registerForContextMenu(view);
        } else {
            super/*android.app.Activity*/.registerForContextMenu(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean releaseInstance() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.releaseInstance();
        }
        return super/*android.app.Activity*/.releaseInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reportFullyDrawn() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.reportFullyDrawn();
        } else {
            super/*android.app.Activity*/.reportFullyDrawn();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.requestDragAndDropPermissions(dragEvent);
        }
        return super/*android.app.Activity*/.requestDragAndDropPermissions(dragEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean requestVisibleBehind(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.requestVisibleBehind(z);
        }
        return super/*android.app.Activity*/.requestVisibleBehind(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setActionBar(Toolbar toolbar) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setActionBar(toolbar);
        } else {
            super/*android.app.Activity*/.setActionBar(toolbar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentTransitionManager(TransitionManager transitionManager) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setContentTransitionManager(transitionManager);
        } else {
            super/*android.app.Activity*/.setContentTransitionManager(transitionManager);
        }
    }

    public void setContentView(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setContentView(i2);
        } else {
            super.setContentView(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setEnterSharedElementCallback(sharedElementCallback);
        } else {
            super/*android.app.Activity*/.setEnterSharedElementCallback(sharedElementCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setExitSharedElementCallback(sharedElementCallback);
        } else {
            super/*android.app.Activity*/.setExitSharedElementCallback(sharedElementCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFinishOnTouchOutside(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setFinishOnTouchOutside(z);
        } else {
            super/*android.app.Activity*/.setFinishOnTouchOutside(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImmersive(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setImmersive(z);
        } else {
            super/*android.app.Activity*/.setImmersive(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setInheritShowWhenLocked(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setInheritShowWhenLocked(z);
        } else {
            super/*android.app.Activity*/.setInheritShowWhenLocked(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIntent(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setIntent(intent);
        } else {
            super/*android.app.Activity*/.setIntent(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLocusContext(LocusId locusId, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setLocusContext(locusId, bundle);
        } else {
            super/*android.app.Activity*/.setLocusContext(locusId, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setPictureInPictureParams(pictureInPictureParams);
        } else {
            super/*android.app.Activity*/.setPictureInPictureParams(pictureInPictureParams);
        }
    }

    @Override // glide.a0.a.c.b
    public void setPlugin(Plugin plugin) {
        this.mPlugin = plugin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRequestedOrientation(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setRequestedOrientation(i2);
        } else {
            super/*android.app.Activity*/.setRequestedOrientation(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShowWhenLocked(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setShowWhenLocked(z);
        } else {
            super/*android.app.Activity*/.setShowWhenLocked(z);
        }
    }

    @Override // glide.a0.a.c.b
    public void setTargetActivity(IPluginActivity iPluginActivity) {
        this.mTargetActivity = (GeneratePluginAppCompatActivity) iPluginActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTaskDescription(taskDescription);
        } else {
            super/*android.app.Activity*/.setTaskDescription(taskDescription);
        }
    }

    public void setTheme(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTheme(i2);
        } else {
            super.setTheme(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTitle(i2);
        } else {
            super/*android.app.Activity*/.setTitle(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleColor(int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTitleColor(i2);
        } else {
            super/*android.app.Activity*/.setTitleColor(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setTranslucent(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.setTranslucent(z);
        }
        return super/*android.app.Activity*/.setTranslucent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTurnScreenOn(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTurnScreenOn(z);
        } else {
            super/*android.app.Activity*/.setTurnScreenOn(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setVisible(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setVisible(z);
        } else {
            super/*android.app.Activity*/.setVisible(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setVrModeEnabled(boolean z, ComponentName componentName) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setVrModeEnabled(z, componentName);
        } else {
            super/*android.app.Activity*/.setVrModeEnabled(z, componentName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldShowRequestPermissionRationale(String str) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.shouldShowRequestPermissionRationale(str);
        }
        return super/*android.app.Activity*/.shouldShowRequestPermissionRationale(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldUpRecreateTask(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.shouldUpRecreateTask(intent);
        }
        return super/*android.app.Activity*/.shouldUpRecreateTask(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean showAssist(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.showAssist(bundle);
        }
        return super/*android.app.Activity*/.showAssist(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showLockTaskEscapeMessage() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.showLockTaskEscapeMessage();
        } else {
            super/*android.app.Activity*/.showLockTaskEscapeMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode startActionMode(ActionMode.Callback callback) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startActionMode(callback);
        }
        return super/*android.app.Activity*/.startActionMode(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivities(Intent[] intentArr) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivities(intentArr);
        } else {
            super/*android.app.Activity*/.startActivities(intentArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivity(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivity(intent);
        } else {
            super/*android.app.Activity*/.startActivity(intent);
        }
    }

    public void startActivityForResult(Intent intent, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityForResult(intent, i2);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.startActivityForResult(intent, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivityFromChild(Activity activity, Intent intent, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityFromChild(activity, intent, i2);
        } else {
            super/*android.app.Activity*/.startActivityFromChild(activity, intent, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityFromFragment(fragment, intent, i2);
        } else {
            super/*android.app.Activity*/.startActivityFromFragment(fragment, intent, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean startActivityIfNeeded(Intent intent, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startActivityIfNeeded(intent, i2);
        }
        return super/*android.app.Activity*/.startActivityIfNeeded(intent, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSender(intentSender, intent, i2, i3, i4);
        } else {
            super/*android.app.Activity*/.startIntentSender(intentSender, intent, i2, i3, i4);
        }
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5);
        } else {
            super/*android.app.Activity*/.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startLocalVoiceInteraction(Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startLocalVoiceInteraction(bundle);
        } else {
            super/*android.app.Activity*/.startLocalVoiceInteraction(bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startLockTask() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startLockTask();
        } else {
            super/*android.app.Activity*/.startLockTask();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startManagingCursor(Cursor cursor) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startManagingCursor(cursor);
        } else {
            super/*android.app.Activity*/.startManagingCursor(cursor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean startNextMatchingActivity(Intent intent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startNextMatchingActivity(intent);
        }
        return super/*android.app.Activity*/.startNextMatchingActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startPostponedEnterTransition() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startPostponedEnterTransition();
        } else {
            super/*android.app.Activity*/.startPostponedEnterTransition();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startSearch(String str, boolean z, Bundle bundle, boolean z2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startSearch(str, z, bundle, z2);
        } else {
            super/*android.app.Activity*/.startSearch(str, z, bundle, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void stopLocalVoiceInteraction() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.stopLocalVoiceInteraction();
        } else {
            super/*android.app.Activity*/.stopLocalVoiceInteraction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void stopLockTask() {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.stopLockTask();
        } else {
            super/*android.app.Activity*/.stopLockTask();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void stopManagingCursor(Cursor cursor) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.stopManagingCursor(cursor);
        } else {
            super/*android.app.Activity*/.stopManagingCursor(cursor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void takeKeyEvents(boolean z) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.takeKeyEvents(z);
        } else {
            super/*android.app.Activity*/.takeKeyEvents(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void triggerSearch(String str, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.triggerSearch(str, bundle);
        } else {
            super/*android.app.Activity*/.triggerSearch(str, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        } else {
            super/*android.app.Activity*/.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unregisterForContextMenu(View view) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.unregisterForContextMenu(view);
        } else {
            super/*android.app.Activity*/.unregisterForContextMenu(view);
        }
    }

    public void zeusSuperAddContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addContentView(view, layoutParams);
    }

    @Override // glide.a0.a.c.b
    public void zeusSuperAttachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperCloseContextMenu() {
        super/*android.app.Activity*/.closeContextMenu();
    }

    public void zeusSuperCloseOptionsMenu() {
        super.closeOptionsMenu();
    }

    public boolean zeusSuperConvertToTranslucent(Activity.TranslucentConversionListener translucentConversionListener, ActivityOptions activityOptions) {
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("convertToTranslucent", Class.forName("android.app.Activity$TranslucentConversionListener"), ActivityOptions.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(this, translucentConversionListener, activityOptions)).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PendingIntent zeusSuperCreatePendingResult(int i2, Intent intent, int i3) {
        return super/*android.app.Activity*/.createPendingResult(i2, intent, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperDispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.dispatchGenericMotionEvent(motionEvent);
    }

    public boolean zeusSuperDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean zeusSuperDispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super/*androidx.core.app.ComponentActivity*/.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperDispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return super/*android.app.Activity*/.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperDispatchTouchEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperDispatchTrackballEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.dispatchTrackballEvent(motionEvent);
    }

    public void zeusSuperDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super/*androidx.fragment.app.FragmentActivity*/.dump(str, fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperEnterPictureInPictureMode() {
        super/*android.app.Activity*/.enterPictureInPictureMode();
    }

    public View zeusSuperFindViewById(int i2) {
        return super.findViewById(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinish() {
        super/*android.app.Activity*/.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishActivity(int i2) {
        super/*android.app.Activity*/.finishActivity(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishActivityFromChild(Activity activity, int i2) {
        super/*android.app.Activity*/.finishActivityFromChild(activity, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishAffinity() {
        super/*android.app.Activity*/.finishAffinity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishAfterTransition() {
        super/*android.app.Activity*/.finishAfterTransition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishAndRemoveTask() {
        super/*android.app.Activity*/.finishAndRemoveTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperFinishFromChild(Activity activity) {
        super/*android.app.Activity*/.finishFromChild(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionBar zeusSuperGetActionBar() {
        return super/*android.app.Activity*/.getActionBar();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentName zeusSuperGetCallingActivity() {
        return super/*android.app.Activity*/.getCallingActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String zeusSuperGetCallingPackage() {
        return super/*android.app.Activity*/.getCallingPackage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int zeusSuperGetChangingConfigurations() {
        return super/*android.app.Activity*/.getChangingConfigurations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentName zeusSuperGetComponentName() {
        return super/*android.app.Activity*/.getComponentName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Scene zeusSuperGetContentScene() {
        return super/*android.app.Activity*/.getContentScene();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionManager zeusSuperGetContentTransitionManager() {
        return super/*android.app.Activity*/.getContentTransitionManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View zeusSuperGetCurrentFocus() {
        return super/*android.app.Activity*/.getCurrentFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentManager zeusSuperGetFragmentManager() {
        return super/*android.app.Activity*/.getFragmentManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent zeusSuperGetIntent() {
        return super/*android.app.Activity*/.getIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object zeusSuperGetLastNonConfigurationInstance() {
        return super/*android.app.Activity*/.getLastNonConfigurationInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutInflater zeusSuperGetLayoutInflater() {
        return super/*android.app.Activity*/.getLayoutInflater();
    }

    public Lifecycle zeusSuperGetLifecycle() {
        return super/*androidx.activity.ComponentActivity*/.getLifecycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoaderManager zeusSuperGetLoaderManager() {
        return super/*android.app.Activity*/.getLoaderManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String zeusSuperGetLocalClassName() {
        return super/*android.app.Activity*/.getLocalClassName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int zeusSuperGetMaxNumPictureInPictureActions() {
        return super/*android.app.Activity*/.getMaxNumPictureInPictureActions();
    }

    public MenuInflater zeusSuperGetMenuInflater() {
        return super.getMenuInflater();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent zeusSuperGetParentActivityIntent() {
        return super/*android.app.Activity*/.getParentActivityIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedPreferences zeusSuperGetPreferences(int i2) {
        return super/*android.app.Activity*/.getPreferences(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri zeusSuperGetReferrer() {
        return super/*android.app.Activity*/.getReferrer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int zeusSuperGetRequestedOrientation() {
        return super/*android.app.Activity*/.getRequestedOrientation();
    }

    public androidx.appcompat.app.ActionBar zeusSuperGetSupportActionBar() {
        return super.getSupportActionBar();
    }

    public androidx.fragment.app.FragmentManager zeusSuperGetSupportFragmentManager() {
        return super/*androidx.fragment.app.FragmentActivity*/.getSupportFragmentManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object zeusSuperGetSystemService(String str) {
        return super/*android.app.Activity*/.getSystemService(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int zeusSuperGetTaskId() {
        return super/*android.app.Activity*/.getTaskId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceInteractor zeusSuperGetVoiceInteractor() {
        return super/*android.app.Activity*/.getVoiceInteractor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Window zeusSuperGetWindow() {
        return super/*android.app.Activity*/.getWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowManager zeusSuperGetWindowManager() {
        return super/*android.app.Activity*/.getWindowManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperHasWindowFocus() {
        return super/*android.app.Activity*/.hasWindowFocus();
    }

    public void zeusSuperInvalidateOptionsMenu() {
        super.invalidateOptionsMenu();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsActivityTransitionRunning() {
        return super/*android.app.Activity*/.isActivityTransitionRunning();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsChangingConfigurations() {
        return super/*android.app.Activity*/.isChangingConfigurations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsDestroyed() {
        return super/*android.app.Activity*/.isDestroyed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsFinishing() {
        return super/*android.app.Activity*/.isFinishing();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsImmersive() {
        return super/*android.app.Activity*/.isImmersive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsInMultiWindowMode() {
        return super/*android.app.Activity*/.isInMultiWindowMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsInPictureInPictureMode() {
        return super/*android.app.Activity*/.isInPictureInPictureMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsLocalVoiceInteractionSupported() {
        return super/*android.app.Activity*/.isLocalVoiceInteractionSupported();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsTaskRoot() {
        return super/*android.app.Activity*/.isTaskRoot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsVoiceInteraction() {
        return super/*android.app.Activity*/.isVoiceInteraction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperIsVoiceInteractionRoot() {
        return super/*android.app.Activity*/.isVoiceInteractionRoot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperMoveTaskToBack(boolean z) {
        return super/*android.app.Activity*/.moveTaskToBack(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperNavigateUpTo(Intent intent) {
        return super/*android.app.Activity*/.navigateUpTo(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperNavigateUpToFromChild(Activity activity, Intent intent) {
        return super/*android.app.Activity*/.navigateUpToFromChild(activity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnActionModeFinished(ActionMode actionMode) {
        super/*android.app.Activity*/.onActionModeFinished(actionMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnActionModeStarted(ActionMode actionMode) {
        super/*android.app.Activity*/.onActionModeStarted(actionMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnActivityReenter(int i2, Intent intent) {
        super/*android.app.Activity*/.onActivityReenter(i2, intent);
    }

    public void zeusSuperOnActivityResult(int i2, int i3, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i2, i3, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnApplyThemeResource(Resources.Theme theme, int i2, boolean z) {
        super/*android.app.Activity*/.onApplyThemeResource(theme, i2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnAttachFragment(Fragment fragment) {
        super/*android.app.Activity*/.onAttachFragment(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnAttachedToWindow() {
        super/*android.app.Activity*/.onAttachedToWindow();
    }

    public void zeusSuperOnBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnChildTitleChanged(Activity activity, CharSequence charSequence) {
        super/*android.app.Activity*/.onChildTitleChanged(activity, charSequence);
    }

    public void zeusSuperOnConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void zeusSuperOnContentChanged() {
        super.onContentChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnContextItemSelected(MenuItem menuItem) {
        return super/*android.app.Activity*/.onContextItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnContextMenuClosed(Menu menu) {
        super/*android.app.Activity*/.onContextMenuClosed(menu);
    }

    @Override // glide.a0.a.c.b
    public void zeusSuperOnCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super/*android.app.Activity*/.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence zeusSuperOnCreateDescription() {
        return super/*android.app.Activity*/.onCreateDescription();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dialog zeusSuperOnCreateDialog(int i2) {
        return super/*android.app.Activity*/.onCreateDialog(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super/*android.app.Activity*/.onCreateNavigateUpTaskStack(taskStackBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnCreateOptionsMenu(Menu menu) {
        return super/*android.app.Activity*/.onCreateOptionsMenu(menu);
    }

    public boolean zeusSuperOnCreatePanelMenu(int i2, Menu menu) {
        return super/*androidx.fragment.app.FragmentActivity*/.onCreatePanelMenu(i2, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View zeusSuperOnCreatePanelView(int i2) {
        return super/*android.app.Activity*/.onCreatePanelView(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return super/*android.app.Activity*/.onCreateThumbnail(bitmap, canvas);
    }

    public View zeusSuperOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return super/*androidx.fragment.app.FragmentActivity*/.onCreateView(view, str, context, attributeSet);
    }

    public void zeusSuperOnDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnDetachedFromWindow() {
        super/*android.app.Activity*/.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnEnterAnimationComplete() {
        super/*android.app.Activity*/.onEnterAnimationComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnGenericMotionEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        super/*android.app.Activity*/.onGetDirectActions(cancellationSignal, consumer);
    }

    public boolean zeusSuperOnKeyDown(int i2, KeyEvent keyEvent) {
        return super.onKeyDown(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnKeyLongPress(int i2, KeyEvent keyEvent) {
        return super/*android.app.Activity*/.onKeyLongPress(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnKeyMultiple(int i2, int i3, KeyEvent keyEvent) {
        return super/*android.app.Activity*/.onKeyMultiple(i2, i3, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnKeyShortcut(int i2, KeyEvent keyEvent) {
        return super/*android.app.Activity*/.onKeyShortcut(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnKeyUp(int i2, KeyEvent keyEvent) {
        return super/*android.app.Activity*/.onKeyUp(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnLocalVoiceInteractionStarted() {
        super/*android.app.Activity*/.onLocalVoiceInteractionStarted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnLocalVoiceInteractionStopped() {
        super/*android.app.Activity*/.onLocalVoiceInteractionStopped();
    }

    public void zeusSuperOnLowMemory() {
        super/*androidx.fragment.app.FragmentActivity*/.onLowMemory();
    }

    public boolean zeusSuperOnMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    public void zeusSuperOnMultiWindowModeChanged(boolean z) {
        super/*androidx.fragment.app.FragmentActivity*/.onMultiWindowModeChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnNavigateUp() {
        return super/*android.app.Activity*/.onNavigateUp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnNavigateUpFromChild(Activity activity) {
        return super/*android.app.Activity*/.onNavigateUpFromChild(activity);
    }

    public void zeusSuperOnNewIntent(Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onNewIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnOptionsItemSelected(MenuItem menuItem) {
        return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnOptionsMenuClosed(Menu menu) {
        super/*android.app.Activity*/.onOptionsMenuClosed(menu);
    }

    public void zeusSuperOnPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    public void zeusSuperOnPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        super/*android.app.Activity*/.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    public void zeusSuperOnPictureInPictureModeChanged(boolean z) {
        super/*androidx.fragment.app.FragmentActivity*/.onPictureInPictureModeChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnPictureInPictureRequested() {
        return super/*android.app.Activity*/.onPictureInPictureRequested();
    }

    public void zeusSuperOnPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void zeusSuperOnPostResume() {
        super.onPostResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPrepareDialog(int i2, Dialog dialog) {
        super/*android.app.Activity*/.onPrepareDialog(i2, dialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super/*android.app.Activity*/.onPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnPrepareOptionsMenu(Menu menu) {
        return super/*android.app.Activity*/.onPrepareOptionsMenu(menu);
    }

    public boolean zeusSuperOnPreparePanel(int i2, View view, Menu menu) {
        return super/*androidx.fragment.app.FragmentActivity*/.onPreparePanel(i2, view, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnProvideAssistContent(AssistContent assistContent) {
        super/*android.app.Activity*/.onProvideAssistContent(assistContent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnProvideAssistData(Bundle bundle) {
        super/*android.app.Activity*/.onProvideAssistData(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        super/*android.app.Activity*/.onProvideKeyboardShortcuts(list, menu, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri zeusSuperOnProvideReferrer() {
        return super/*android.app.Activity*/.onProvideReferrer();
    }

    public void zeusSuperOnRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i2, strArr, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnRestart() {
        super/*android.app.Activity*/.onRestart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
    }

    public void zeusSuperOnResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
    }

    public void zeusSuperOnSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnSearchRequested() {
        return super/*android.app.Activity*/.onSearchRequested();
    }

    public void zeusSuperOnStart() {
        super.onStart();
    }

    public void zeusSuperOnStateNotSaved() {
        super/*androidx.fragment.app.FragmentActivity*/.onStateNotSaved();
    }

    public void zeusSuperOnStop() {
        super.onStop();
    }

    public void zeusSuperOnTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnTopResumedActivityChanged(boolean z) {
        super/*android.app.Activity*/.onTopResumedActivityChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnTouchEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnTrackballEvent(MotionEvent motionEvent) {
        return super/*android.app.Activity*/.onTrackballEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnTrimMemory(int i2) {
        super/*android.app.Activity*/.onTrimMemory(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnUserLeaveHint() {
        super/*android.app.Activity*/.onUserLeaveHint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnVisibleBehindCanceled() {
        super/*android.app.Activity*/.onVisibleBehindCanceled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        super/*android.app.Activity*/.onWindowAttributesChanged(layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnWindowFocusChanged(boolean z) {
        super/*android.app.Activity*/.onWindowFocusChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode zeusSuperOnWindowStartingActionMode(ActionMode.Callback callback) {
        return super/*android.app.Activity*/.onWindowStartingActionMode(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOpenContextMenu(View view) {
        super/*android.app.Activity*/.openContextMenu(view);
    }

    public void zeusSuperOpenOptionsMenu() {
        super.openOptionsMenu();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOverridePendingTransition(int i2, int i3) {
        super/*android.app.Activity*/.overridePendingTransition(i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperPostponeEnterTransition() {
        super/*android.app.Activity*/.postponeEnterTransition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperRecreate() {
        super/*android.app.Activity*/.recreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperRegisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super/*android.app.Activity*/.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperRegisterForContextMenu(View view) {
        super/*android.app.Activity*/.registerForContextMenu(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperReleaseInstance() {
        return super/*android.app.Activity*/.releaseInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperReportFullyDrawn() {
        super/*android.app.Activity*/.reportFullyDrawn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropPermissions zeusSuperRequestDragAndDropPermissions(DragEvent dragEvent) {
        return super/*android.app.Activity*/.requestDragAndDropPermissions(dragEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperRequestVisibleBehind(boolean z) {
        return super/*android.app.Activity*/.requestVisibleBehind(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetActionBar(Toolbar toolbar) {
        super/*android.app.Activity*/.setActionBar(toolbar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetContentTransitionManager(TransitionManager transitionManager) {
        super/*android.app.Activity*/.setContentTransitionManager(transitionManager);
    }

    public void zeusSuperSetContentView(int i2) {
        super.setContentView(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super/*android.app.Activity*/.setEnterSharedElementCallback(sharedElementCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super/*android.app.Activity*/.setExitSharedElementCallback(sharedElementCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetFinishOnTouchOutside(boolean z) {
        super/*android.app.Activity*/.setFinishOnTouchOutside(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetImmersive(boolean z) {
        super/*android.app.Activity*/.setImmersive(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetInheritShowWhenLocked(boolean z) {
        super/*android.app.Activity*/.setInheritShowWhenLocked(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetIntent(Intent intent) {
        super/*android.app.Activity*/.setIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetLocusContext(LocusId locusId, Bundle bundle) {
        super/*android.app.Activity*/.setLocusContext(locusId, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        super/*android.app.Activity*/.setPictureInPictureParams(pictureInPictureParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetRequestedOrientation(int i2) {
        super/*android.app.Activity*/.setRequestedOrientation(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetShowWhenLocked(boolean z) {
        super/*android.app.Activity*/.setShowWhenLocked(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetTaskDescription(ActivityManager.TaskDescription taskDescription) {
        super/*android.app.Activity*/.setTaskDescription(taskDescription);
    }

    @Override // glide.a0.a.c.b
    public void zeusSuperSetTheme(int i2) {
        super.setTheme(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetTitle(int i2) {
        super/*android.app.Activity*/.setTitle(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetTitleColor(int i2) {
        super/*android.app.Activity*/.setTitleColor(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperSetTranslucent(boolean z) {
        return super/*android.app.Activity*/.setTranslucent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetTurnScreenOn(boolean z) {
        super/*android.app.Activity*/.setTurnScreenOn(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetVisible(boolean z) {
        super/*android.app.Activity*/.setVisible(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetVrModeEnabled(boolean z, ComponentName componentName) {
        super/*android.app.Activity*/.setVrModeEnabled(z, componentName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperShouldShowRequestPermissionRationale(String str) {
        return super/*android.app.Activity*/.shouldShowRequestPermissionRationale(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperShouldUpRecreateTask(Intent intent) {
        return super/*android.app.Activity*/.shouldUpRecreateTask(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperShowAssist(Bundle bundle) {
        return super/*android.app.Activity*/.showAssist(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperShowLockTaskEscapeMessage() {
        super/*android.app.Activity*/.showLockTaskEscapeMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode zeusSuperStartActionMode(ActionMode.Callback callback) {
        return super/*android.app.Activity*/.startActionMode(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivities(Intent[] intentArr) {
        super/*android.app.Activity*/.startActivities(intentArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivity(Intent intent) {
        super/*android.app.Activity*/.startActivity(intent);
    }

    public void zeusSuperStartActivityForResult(Intent intent, int i2) {
        super/*androidx.fragment.app.FragmentActivity*/.startActivityForResult(intent, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivityFromChild(Activity activity, Intent intent, int i2) {
        super/*android.app.Activity*/.startActivityFromChild(activity, intent, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivityFromFragment(Fragment fragment, Intent intent, int i2) {
        super/*android.app.Activity*/.startActivityFromFragment(fragment, intent, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperStartActivityIfNeeded(Intent intent, int i2) {
        return super/*android.app.Activity*/.startActivityIfNeeded(intent, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4) {
        super/*android.app.Activity*/.startIntentSender(intentSender, intent, i2, i3, i4);
    }

    public void zeusSuperStartIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        super/*androidx.fragment.app.FragmentActivity*/.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        super/*android.app.Activity*/.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartLocalVoiceInteraction(Bundle bundle) {
        super/*android.app.Activity*/.startLocalVoiceInteraction(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartLockTask() {
        super/*android.app.Activity*/.startLockTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartManagingCursor(Cursor cursor) {
        super/*android.app.Activity*/.startManagingCursor(cursor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperStartNextMatchingActivity(Intent intent) {
        return super/*android.app.Activity*/.startNextMatchingActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartPostponedEnterTransition() {
        super/*android.app.Activity*/.startPostponedEnterTransition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartSearch(String str, boolean z, Bundle bundle, boolean z2) {
        super/*android.app.Activity*/.startSearch(str, z, bundle, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStopLocalVoiceInteraction() {
        super/*android.app.Activity*/.stopLocalVoiceInteraction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStopLockTask() {
        super/*android.app.Activity*/.stopLockTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStopManagingCursor(Cursor cursor) {
        super/*android.app.Activity*/.stopManagingCursor(cursor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperTakeKeyEvents(boolean z) {
        super/*android.app.Activity*/.takeKeyEvents(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperTriggerSearch(String str, Bundle bundle) {
        super/*android.app.Activity*/.triggerSearch(str, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperUnregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super/*android.app.Activity*/.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperUnregisterForContextMenu(View view) {
        super/*android.app.Activity*/.unregisterForContextMenu(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onCreate(bundle, persistableBundle);
        } else {
            super/*android.app.Activity*/.onCreate(bundle, persistableBundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperEnterPictureInPictureMode(PictureInPictureParams pictureInPictureParams) {
        return super/*android.app.Activity*/.enterPictureInPictureMode(pictureInPictureParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super/*android.app.Activity*/.onCreate(bundle, persistableBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dialog zeusSuperOnCreateDialog(int i2, Bundle bundle) {
        return super/*android.app.Activity*/.onCreateDialog(i2, bundle);
    }

    public View zeusSuperOnCreateView(String str, Context context, AttributeSet attributeSet) {
        return super/*androidx.fragment.app.FragmentActivity*/.onCreateView(str, context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnMultiWindowModeChanged(boolean z, Configuration configuration) {
        super/*android.app.Activity*/.onMultiWindowModeChanged(z, configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super/*android.app.Activity*/.onPictureInPictureModeChanged(z, configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super/*android.app.Activity*/.onPostCreate(bundle, persistableBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnPrepareDialog(int i2, Dialog dialog, Bundle bundle) {
        super/*android.app.Activity*/.onPrepareDialog(i2, dialog, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle, persistableBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperOnSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super/*android.app.Activity*/.onSaveInstanceState(bundle, persistableBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperOnSearchRequested(SearchEvent searchEvent) {
        return super/*android.app.Activity*/.onSearchRequested(searchEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode zeusSuperOnWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        return super/*android.app.Activity*/.onWindowStartingActionMode(callback, i2);
    }

    public void zeusSuperSetContentView(View view) {
        super.setContentView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperSetTitle(CharSequence charSequence) {
        super/*android.app.Activity*/.setTitle(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode zeusSuperStartActionMode(ActionMode.Callback callback, int i2) {
        return super/*android.app.Activity*/.startActionMode(callback, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivities(Intent[] intentArr, Bundle bundle) {
        super/*android.app.Activity*/.startActivities(intentArr, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivity(Intent intent, Bundle bundle) {
        super/*android.app.Activity*/.startActivity(intent, bundle);
    }

    public void zeusSuperStartActivityForResult(Intent intent, int i2, Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.startActivityForResult(intent, i2, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivityFromChild(Activity activity, Intent intent, int i2, Bundle bundle) {
        super/*android.app.Activity*/.startActivityFromChild(activity, intent, i2, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartActivityFromFragment(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        super/*android.app.Activity*/.startActivityFromFragment(fragment, intent, i2, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperStartActivityIfNeeded(Intent intent, int i2, Bundle bundle) {
        return super/*android.app.Activity*/.startActivityIfNeeded(intent, i2, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        super/*android.app.Activity*/.startIntentSender(intentSender, intent, i2, i3, i4, bundle);
    }

    public void zeusSuperStartIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zeusSuperStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        super/*android.app.Activity*/.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean zeusSuperStartNextMatchingActivity(Intent intent, Bundle bundle) {
        return super/*android.app.Activity*/.startNextMatchingActivity(intent, bundle);
    }

    public void zeusSuperSetContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean enterPictureInPictureMode(PictureInPictureParams pictureInPictureParams) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.enterPictureInPictureMode(pictureInPictureParams);
        }
        return super/*android.app.Activity*/.enterPictureInPictureMode(pictureInPictureParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dialog onCreateDialog(int i2, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateDialog(i2, bundle);
        }
        return super/*android.app.Activity*/.onCreateDialog(i2, bundle);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onCreateView(str, context, attributeSet);
        }
        return super/*androidx.fragment.app.FragmentActivity*/.onCreateView(str, context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onMultiWindowModeChanged(z, configuration);
        } else {
            super/*android.app.Activity*/.onMultiWindowModeChanged(z, configuration);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPictureInPictureModeChanged(z, configuration);
        } else {
            super/*android.app.Activity*/.onPictureInPictureModeChanged(z, configuration);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPostCreate(bundle, persistableBundle);
        } else {
            super/*android.app.Activity*/.onPostCreate(bundle, persistableBundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPrepareDialog(int i2, Dialog dialog, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onPrepareDialog(i2, dialog, bundle);
        } else {
            super/*android.app.Activity*/.onPrepareDialog(i2, dialog, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onRestoreInstanceState(bundle, persistableBundle);
        } else {
            super/*android.app.Activity*/.onRestoreInstanceState(bundle, persistableBundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onSearchRequested(SearchEvent searchEvent) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onSearchRequested(searchEvent);
        }
        return super/*android.app.Activity*/.onSearchRequested(searchEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.onWindowStartingActionMode(callback, i2);
        }
        return super/*android.app.Activity*/.onWindowStartingActionMode(callback, i2);
    }

    public void setContentView(View view) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setContentView(view);
        } else {
            super.setContentView(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(CharSequence charSequence) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setTitle(charSequence);
        } else {
            super/*android.app.Activity*/.setTitle(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionMode startActionMode(ActionMode.Callback callback, int i2) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startActionMode(callback, i2);
        }
        return super/*android.app.Activity*/.startActionMode(callback, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivities(Intent[] intentArr, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivities(intentArr, bundle);
        } else {
            super/*android.app.Activity*/.startActivities(intentArr, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivity(Intent intent, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivity(intent, bundle);
        } else {
            super/*android.app.Activity*/.startActivity(intent, bundle);
        }
    }

    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityForResult(intent, i2, bundle);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.startActivityForResult(intent, i2, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivityFromChild(Activity activity, Intent intent, int i2, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityFromChild(activity, intent, i2, bundle);
        } else {
            super/*android.app.Activity*/.startActivityFromChild(activity, intent, i2, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startActivityFromFragment(fragment, intent, i2, bundle);
        } else {
            super/*android.app.Activity*/.startActivityFromFragment(fragment, intent, i2, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean startActivityIfNeeded(Intent intent, int i2, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startActivityIfNeeded(intent, i2, bundle);
        }
        return super/*android.app.Activity*/.startActivityIfNeeded(intent, i2, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSender(intentSender, intent, i2, i3, i4, bundle);
        } else {
            super/*android.app.Activity*/.startIntentSender(intentSender, intent, i2, i3, i4, bundle);
        }
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            super/*android.app.Activity*/.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean startNextMatchingActivity(Intent intent, Bundle bundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            return generatePluginAppCompatActivity.startNextMatchingActivity(intent, bundle);
        }
        return super/*android.app.Activity*/.startNextMatchingActivity(intent, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.onSaveInstanceState(bundle, persistableBundle);
        } else {
            super/*android.app.Activity*/.onSaveInstanceState(bundle, persistableBundle);
        }
        bundle.clear();
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        GeneratePluginAppCompatActivity generatePluginAppCompatActivity = this.mTargetActivity;
        if (generatePluginAppCompatActivity != null) {
            generatePluginAppCompatActivity.setContentView(view, layoutParams);
        } else {
            super.setContentView(view, layoutParams);
        }
    }
}
