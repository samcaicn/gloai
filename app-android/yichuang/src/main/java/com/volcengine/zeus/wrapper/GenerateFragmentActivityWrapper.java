package com.volcengine.zeus.wrapper;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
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
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import com.volcengine.zeus.PluginContext;
import glide.a0.a.a0.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.function.Consumer;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class GenerateFragmentActivityWrapper extends FragmentActivity implements a {
    public FragmentActivity mOriginActivity;
    public PluginContext pluginContext;

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.mOriginActivity.addContentView(view, layoutParams);
    }

    public void closeContextMenu() {
        this.mOriginActivity.closeContextMenu();
    }

    public void closeOptionsMenu() {
        this.mOriginActivity.closeOptionsMenu();
    }

    public PendingIntent createPendingResult(int i2, Intent intent, int i3) {
        return this.mOriginActivity.createPendingResult(i2, intent, i3);
    }

    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.dispatchGenericMotionEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.mOriginActivity.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.mOriginActivity.dispatchKeyShortcutEvent(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.mOriginActivity.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.dispatchTouchEvent(motionEvent);
    }

    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.dispatchTrackballEvent(motionEvent);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.mOriginActivity.dump(str, fileDescriptor, printWriter, strArr);
    }

    public void enterPictureInPictureMode() {
        this.mOriginActivity.enterPictureInPictureMode();
    }

    public View findViewById(int i2) {
        return this.mOriginActivity.findViewById(i2);
    }

    public void finish() {
        this.mOriginActivity.finish();
    }

    public void finishActivity(int i2) {
        this.mOriginActivity.finishActivity(i2);
    }

    public void finishActivityFromChild(Activity activity, int i2) {
        this.mOriginActivity.finishActivityFromChild(activity, i2);
    }

    public void finishAffinity() {
        this.mOriginActivity.finishAffinity();
    }

    public void finishAfterTransition() {
        this.mOriginActivity.finishAfterTransition();
    }

    public void finishAndRemoveTask() {
        this.mOriginActivity.finishAndRemoveTask();
    }

    public void finishFromChild(Activity activity) {
        this.mOriginActivity.finishFromChild(activity);
    }

    public ActionBar getActionBar() {
        return this.mOriginActivity.getActionBar();
    }

    public ComponentName getCallingActivity() {
        return this.mOriginActivity.getCallingActivity();
    }

    public String getCallingPackage() {
        return this.mOriginActivity.getCallingPackage();
    }

    public int getChangingConfigurations() {
        return this.mOriginActivity.getChangingConfigurations();
    }

    public ComponentName getComponentName() {
        return this.mOriginActivity.getComponentName();
    }

    public Scene getContentScene() {
        return this.mOriginActivity.getContentScene();
    }

    public TransitionManager getContentTransitionManager() {
        return this.mOriginActivity.getContentTransitionManager();
    }

    public View getCurrentFocus() {
        return this.mOriginActivity.getCurrentFocus();
    }

    public ComponentActivity.ExtraData getExtraData(Class cls) {
        return this.mOriginActivity.getExtraData(cls);
    }

    public FragmentManager getFragmentManager() {
        return this.mOriginActivity.getFragmentManager();
    }

    public Intent getIntent() {
        return this.mOriginActivity.getIntent();
    }

    public Object getLastNonConfigurationInstance() {
        return this.mOriginActivity.getLastNonConfigurationInstance();
    }

    public LayoutInflater getLayoutInflater() {
        return this.mOriginActivity.getLayoutInflater();
    }

    public Lifecycle getLifecycle() {
        return this.mOriginActivity.getLifecycle();
    }

    public LoaderManager getLoaderManager() {
        return this.mOriginActivity.getLoaderManager();
    }

    public String getLocalClassName() {
        return this.mOriginActivity.getLocalClassName();
    }

    public int getMaxNumPictureInPictureActions() {
        return this.mOriginActivity.getMaxNumPictureInPictureActions();
    }

    public MenuInflater getMenuInflater() {
        return this.mOriginActivity.getMenuInflater();
    }

    public Intent getParentActivityIntent() {
        return this.mOriginActivity.getParentActivityIntent();
    }

    public SharedPreferences getPreferences(int i2) {
        return this.mOriginActivity.getPreferences(i2);
    }

    public Uri getReferrer() {
        return this.mOriginActivity.getReferrer();
    }

    public int getRequestedOrientation() {
        return this.mOriginActivity.getRequestedOrientation();
    }

    public androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        return this.mOriginActivity.getSupportFragmentManager();
    }

    public androidx.loader.app.LoaderManager getSupportLoaderManager() {
        return this.mOriginActivity.getSupportLoaderManager();
    }

    public Object getSystemService(String str) {
        return this.pluginContext.getSystemService(str);
    }

    public int getTaskId() {
        return this.mOriginActivity.getTaskId();
    }

    public ViewModelStore getViewModelStore() {
        return this.mOriginActivity.getViewModelStore();
    }

    public VoiceInteractor getVoiceInteractor() {
        return this.mOriginActivity.getVoiceInteractor();
    }

    public Window getWindow() {
        return this.mOriginActivity.getWindow();
    }

    public WindowManager getWindowManager() {
        return this.mOriginActivity.getWindowManager();
    }

    public boolean hasWindowFocus() {
        return this.mOriginActivity.hasWindowFocus();
    }

    public int hashCode() {
        return this.mOriginActivity.hashCode();
    }

    public void invalidateOptionsMenu() {
        this.mOriginActivity.invalidateOptionsMenu();
    }

    public boolean isActivityTransitionRunning() {
        return this.mOriginActivity.isActivityTransitionRunning();
    }

    public boolean isChangingConfigurations() {
        return this.mOriginActivity.isChangingConfigurations();
    }

    public boolean isDestroyed() {
        return this.mOriginActivity.isDestroyed();
    }

    public boolean isFinishing() {
        return this.mOriginActivity.isFinishing();
    }

    public boolean isImmersive() {
        return this.mOriginActivity.isImmersive();
    }

    public boolean isInMultiWindowMode() {
        return this.mOriginActivity.isInMultiWindowMode();
    }

    public boolean isInPictureInPictureMode() {
        return this.mOriginActivity.isInPictureInPictureMode();
    }

    public boolean isLocalVoiceInteractionSupported() {
        return this.mOriginActivity.isLocalVoiceInteractionSupported();
    }

    public boolean isTaskRoot() {
        return this.mOriginActivity.isTaskRoot();
    }

    public boolean isVoiceInteraction() {
        return this.mOriginActivity.isVoiceInteraction();
    }

    public boolean isVoiceInteractionRoot() {
        return this.mOriginActivity.isVoiceInteractionRoot();
    }

    public boolean moveTaskToBack(boolean z) {
        return this.mOriginActivity.moveTaskToBack(z);
    }

    public boolean navigateUpTo(Intent intent) {
        return this.mOriginActivity.navigateUpTo(intent);
    }

    public boolean navigateUpToFromChild(Activity activity, Intent intent) {
        return this.mOriginActivity.navigateUpToFromChild(activity, intent);
    }

    public void onActionModeFinished(ActionMode actionMode) {
        this.mOriginActivity.onActionModeFinished(actionMode);
    }

    public void onActionModeStarted(ActionMode actionMode) {
        this.mOriginActivity.onActionModeStarted(actionMode);
    }

    public void onActivityReenter(int i2, Intent intent) {
        this.mOriginActivity.onActivityReenter(i2, intent);
    }

    public void onAttachFragment(Fragment fragment) {
        this.mOriginActivity.onAttachFragment(fragment);
    }

    public void onAttachedToWindow() {
        this.mOriginActivity.onAttachedToWindow();
    }

    public void onBackPressed() {
        this.mOriginActivity.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.mOriginActivity.onConfigurationChanged(configuration);
    }

    public void onContentChanged() {
        this.mOriginActivity.onContentChanged();
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return this.mOriginActivity.onContextItemSelected(menuItem);
    }

    public void onContextMenuClosed(Menu menu) {
        this.mOriginActivity.onContextMenuClosed(menu);
    }

    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        this.mOriginActivity.onCreate(bundle, persistableBundle);
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mOriginActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public CharSequence onCreateDescription() {
        return this.mOriginActivity.onCreateDescription();
    }

    public void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        this.mOriginActivity.onCreateNavigateUpTaskStack(taskStackBuilder);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        return this.mOriginActivity.onCreateOptionsMenu(menu);
    }

    public boolean onCreatePanelMenu(int i2, Menu menu) {
        return this.mOriginActivity.onCreatePanelMenu(i2, menu);
    }

    public View onCreatePanelView(int i2) {
        return this.mOriginActivity.onCreatePanelView(i2);
    }

    public boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return this.mOriginActivity.onCreateThumbnail(bitmap, canvas);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return this.mOriginActivity.onCreateView(str, context, attributeSet);
    }

    public void onDetachedFromWindow() {
        this.mOriginActivity.onDetachedFromWindow();
    }

    public void onEnterAnimationComplete() {
        this.mOriginActivity.onEnterAnimationComplete();
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.onGenericMotionEvent(motionEvent);
    }

    public void onGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        this.mOriginActivity.onGetDirectActions(cancellationSignal, consumer);
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        return this.mOriginActivity.onKeyDown(i2, keyEvent);
    }

    public boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        return this.mOriginActivity.onKeyLongPress(i2, keyEvent);
    }

    public boolean onKeyMultiple(int i2, int i3, KeyEvent keyEvent) {
        return this.mOriginActivity.onKeyMultiple(i2, i3, keyEvent);
    }

    public boolean onKeyShortcut(int i2, KeyEvent keyEvent) {
        return this.mOriginActivity.onKeyShortcut(i2, keyEvent);
    }

    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        return this.mOriginActivity.onKeyUp(i2, keyEvent);
    }

    public void onLocalVoiceInteractionStarted() {
        this.mOriginActivity.onLocalVoiceInteractionStarted();
    }

    public void onLocalVoiceInteractionStopped() {
        this.mOriginActivity.onLocalVoiceInteractionStopped();
    }

    public void onLowMemory() {
        this.mOriginActivity.onLowMemory();
    }

    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        return this.mOriginActivity.onMenuItemSelected(i2, menuItem);
    }

    public boolean onMenuOpened(int i2, Menu menu) {
        return this.mOriginActivity.onMenuOpened(i2, menu);
    }

    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.mOriginActivity.onMultiWindowModeChanged(z, configuration);
    }

    public boolean onNavigateUp() {
        return this.mOriginActivity.onNavigateUp();
    }

    public boolean onNavigateUpFromChild(Activity activity) {
        return this.mOriginActivity.onNavigateUpFromChild(activity);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.mOriginActivity.onOptionsItemSelected(menuItem);
    }

    public void onOptionsMenuClosed(Menu menu) {
        this.mOriginActivity.onOptionsMenuClosed(menu);
    }

    public void onPanelClosed(int i2, Menu menu) {
        this.mOriginActivity.onPanelClosed(i2, menu);
    }

    public void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        this.mOriginActivity.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.mOriginActivity.onPictureInPictureModeChanged(z, configuration);
    }

    public boolean onPictureInPictureRequested() {
        return this.mOriginActivity.onPictureInPictureRequested();
    }

    public void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        this.mOriginActivity.onPostCreate(bundle, persistableBundle);
    }

    public void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        this.mOriginActivity.onPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        return this.mOriginActivity.onPrepareOptionsMenu(menu);
    }

    public boolean onPreparePanel(int i2, View view, Menu menu) {
        return this.mOriginActivity.onPreparePanel(i2, view, menu);
    }

    public void onProvideAssistContent(AssistContent assistContent) {
        this.mOriginActivity.onProvideAssistContent(assistContent);
    }

    public void onProvideAssistData(Bundle bundle) {
        this.mOriginActivity.onProvideAssistData(bundle);
    }

    public void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        this.mOriginActivity.onProvideKeyboardShortcuts(list, menu, i2);
    }

    public Uri onProvideReferrer() {
        return this.mOriginActivity.onProvideReferrer();
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.mOriginActivity.onRequestPermissionsResult(i2, strArr, iArr);
    }

    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        this.mOriginActivity.onRestoreInstanceState(bundle, persistableBundle);
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        this.mOriginActivity.onSaveInstanceState(bundle, persistableBundle);
    }

    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.mOriginActivity.onSearchRequested(searchEvent);
    }

    public void onStateNotSaved() {
        this.mOriginActivity.onStateNotSaved();
    }

    public void onTopResumedActivityChanged(boolean z) {
        this.mOriginActivity.onTopResumedActivityChanged(z);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.onTouchEvent(motionEvent);
    }

    public boolean onTrackballEvent(MotionEvent motionEvent) {
        return this.mOriginActivity.onTrackballEvent(motionEvent);
    }

    public void onTrimMemory(int i2) {
        this.mOriginActivity.onTrimMemory(i2);
    }

    public void onUserInteraction() {
        this.mOriginActivity.onUserInteraction();
    }

    public void onVisibleBehindCanceled() {
        this.mOriginActivity.onVisibleBehindCanceled();
    }

    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.mOriginActivity.onWindowAttributesChanged(layoutParams);
    }

    public void onWindowFocusChanged(boolean z) {
        this.mOriginActivity.onWindowFocusChanged(z);
    }

    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.mOriginActivity.onWindowStartingActionMode(callback);
    }

    public void openContextMenu(View view) {
        this.mOriginActivity.openContextMenu(view);
    }

    public void openOptionsMenu() {
        this.mOriginActivity.openOptionsMenu();
    }

    public void overridePendingTransition(int i2, int i3) {
        this.mOriginActivity.overridePendingTransition(i2, i3);
    }

    public void postponeEnterTransition() {
        this.mOriginActivity.postponeEnterTransition();
    }

    public void putExtraData(ComponentActivity.ExtraData extraData) {
        this.mOriginActivity.putExtraData(extraData);
    }

    public void recreate() {
        this.mOriginActivity.recreate();
    }

    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.mOriginActivity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public void registerForContextMenu(View view) {
        this.mOriginActivity.registerForContextMenu(view);
    }

    public boolean releaseInstance() {
        return this.mOriginActivity.releaseInstance();
    }

    public void reportFullyDrawn() {
        this.mOriginActivity.reportFullyDrawn();
    }

    public DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent) {
        return this.mOriginActivity.requestDragAndDropPermissions(dragEvent);
    }

    public boolean requestVisibleBehind(boolean z) {
        return this.mOriginActivity.requestVisibleBehind(z);
    }

    public void setActionBar(Toolbar toolbar) {
        this.mOriginActivity.setActionBar(toolbar);
    }

    public void setContentTransitionManager(TransitionManager transitionManager) {
        this.mOriginActivity.setContentTransitionManager(transitionManager);
    }

    public void setContentView(int i2) {
        this.mOriginActivity.setContentView(i2);
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        this.mOriginActivity.setEnterSharedElementCallback(sharedElementCallback);
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        this.mOriginActivity.setExitSharedElementCallback(sharedElementCallback);
    }

    public void setFinishOnTouchOutside(boolean z) {
        this.mOriginActivity.setFinishOnTouchOutside(z);
    }

    public void setImmersive(boolean z) {
        this.mOriginActivity.setImmersive(z);
    }

    public void setInheritShowWhenLocked(boolean z) {
        this.mOriginActivity.setInheritShowWhenLocked(z);
    }

    public void setIntent(Intent intent) {
        this.mOriginActivity.setIntent(intent);
    }

    public void setLocusContext(LocusId locusId, Bundle bundle) {
        this.mOriginActivity.setLocusContext(locusId, bundle);
    }

    public void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        this.mOriginActivity.setPictureInPictureParams(pictureInPictureParams);
    }

    public void setRequestedOrientation(int i2) {
        this.mOriginActivity.setRequestedOrientation(i2);
    }

    public void setShowWhenLocked(boolean z) {
        this.mOriginActivity.setShowWhenLocked(z);
    }

    public void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        this.mOriginActivity.setTaskDescription(taskDescription);
    }

    public void setTheme(int i2) {
        this.mOriginActivity.setTheme(i2);
    }

    public void setTitle(CharSequence charSequence) {
        this.mOriginActivity.setTitle(charSequence);
    }

    public void setTitleColor(int i2) {
        this.mOriginActivity.setTitleColor(i2);
    }

    public boolean setTranslucent(boolean z) {
        return this.mOriginActivity.setTranslucent(z);
    }

    public void setTurnScreenOn(boolean z) {
        this.mOriginActivity.setTurnScreenOn(z);
    }

    public void setVisible(boolean z) {
        this.mOriginActivity.setVisible(z);
    }

    public void setVrModeEnabled(boolean z, ComponentName componentName) {
        this.mOriginActivity.setVrModeEnabled(z, componentName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.a0.a.a0.a
    public void setWrapperActivityTheme(int i2) {
        try {
            super/*android.app.Activity*/.setTheme(i2);
        } catch (Exception unused) {
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        return this.mOriginActivity.shouldShowRequestPermissionRationale(str);
    }

    public boolean shouldUpRecreateTask(Intent intent) {
        return this.mOriginActivity.shouldUpRecreateTask(intent);
    }

    public boolean showAssist(Bundle bundle) {
        return this.mOriginActivity.showAssist(bundle);
    }

    public void showLockTaskEscapeMessage() {
        this.mOriginActivity.showLockTaskEscapeMessage();
    }

    public ActionMode startActionMode(ActionMode.Callback callback) {
        return this.mOriginActivity.startActionMode(callback);
    }

    public void startActivities(Intent[] intentArr) {
        this.mOriginActivity.startActivities(intentArr);
    }

    public void startActivity(Intent intent) {
        this.mOriginActivity.startActivity(intent);
    }

    public void startActivityForResult(Intent intent, int i2) {
        this.mOriginActivity.startActivityForResult(intent, i2);
    }

    public void startActivityFromChild(Activity activity, Intent intent, int i2) {
        this.mOriginActivity.startActivityFromChild(activity, intent, i2);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2) {
        this.mOriginActivity.startActivityFromFragment(fragment, intent, i2);
    }

    public boolean startActivityIfNeeded(Intent intent, int i2) {
        return this.mOriginActivity.startActivityIfNeeded(intent, i2);
    }

    public void startIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4) {
        this.mOriginActivity.startIntentSender(intentSender, intent, i2, i3, i4);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        this.mOriginActivity.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    public void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        this.mOriginActivity.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5);
    }

    public void startIntentSenderFromFragment(androidx.fragment.app.Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        this.mOriginActivity.startIntentSenderFromFragment(fragment, intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public void startLocalVoiceInteraction(Bundle bundle) {
        this.mOriginActivity.startLocalVoiceInteraction(bundle);
    }

    public void startLockTask() {
        this.mOriginActivity.startLockTask();
    }

    public void startManagingCursor(Cursor cursor) {
        this.mOriginActivity.startManagingCursor(cursor);
    }

    public boolean startNextMatchingActivity(Intent intent) {
        return this.mOriginActivity.startNextMatchingActivity(intent);
    }

    public void startPostponedEnterTransition() {
        this.mOriginActivity.startPostponedEnterTransition();
    }

    public void startSearch(String str, boolean z, Bundle bundle, boolean z2) {
        this.mOriginActivity.startSearch(str, z, bundle, z2);
    }

    public void stopLocalVoiceInteraction() {
        this.mOriginActivity.stopLocalVoiceInteraction();
    }

    public void stopLockTask() {
        this.mOriginActivity.stopLockTask();
    }

    public void stopManagingCursor(Cursor cursor) {
        this.mOriginActivity.stopManagingCursor(cursor);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return this.mOriginActivity.superDispatchKeyEvent(keyEvent);
    }

    public void supportFinishAfterTransition() {
        this.mOriginActivity.supportFinishAfterTransition();
    }

    public void supportInvalidateOptionsMenu() {
        this.mOriginActivity.supportInvalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        this.mOriginActivity.supportPostponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        this.mOriginActivity.supportStartPostponedEnterTransition();
    }

    public void takeKeyEvents(boolean z) {
        this.mOriginActivity.takeKeyEvents(z);
    }

    public void triggerSearch(String str, Bundle bundle) {
        this.mOriginActivity.triggerSearch(str, bundle);
    }

    public void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.mOriginActivity.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public void unregisterForContextMenu(View view) {
        this.mOriginActivity.unregisterForContextMenu(view);
    }

    public boolean enterPictureInPictureMode(PictureInPictureParams pictureInPictureParams) {
        return this.mOriginActivity.enterPictureInPictureMode(pictureInPictureParams);
    }

    public void onAttachFragment(androidx.fragment.app.Fragment fragment) {
        this.mOriginActivity.onAttachFragment(fragment);
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mOriginActivity.onCreateView(view, str, context, attributeSet);
    }

    public void onMultiWindowModeChanged(boolean z) {
        this.mOriginActivity.onMultiWindowModeChanged(z);
    }

    public void onPictureInPictureModeChanged(boolean z) {
        this.mOriginActivity.onPictureInPictureModeChanged(z);
    }

    public boolean onSearchRequested() {
        return this.mOriginActivity.onSearchRequested();
    }

    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        return this.mOriginActivity.onWindowStartingActionMode(callback, i2);
    }

    public void setContentView(View view) {
        this.mOriginActivity.setContentView(view);
    }

    public void setEnterSharedElementCallback(androidx.core.app.SharedElementCallback sharedElementCallback) {
        this.mOriginActivity.setEnterSharedElementCallback(sharedElementCallback);
    }

    public void setExitSharedElementCallback(androidx.core.app.SharedElementCallback sharedElementCallback) {
        this.mOriginActivity.setExitSharedElementCallback(sharedElementCallback);
    }

    public void setTitle(int i2) {
        this.mOriginActivity.setTitle(i2);
    }

    public ActionMode startActionMode(ActionMode.Callback callback, int i2) {
        return this.mOriginActivity.startActionMode(callback, i2);
    }

    public void startActivities(Intent[] intentArr, Bundle bundle) {
        this.mOriginActivity.startActivities(intentArr, bundle);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        this.mOriginActivity.startActivity(intent, bundle);
    }

    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        this.mOriginActivity.startActivityForResult(intent, i2, bundle);
    }

    public void startActivityFromChild(Activity activity, Intent intent, int i2, Bundle bundle) {
        this.mOriginActivity.startActivityFromChild(activity, intent, i2, bundle);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        this.mOriginActivity.startActivityFromFragment(fragment, intent, i2, bundle);
    }

    public boolean startActivityIfNeeded(Intent intent, int i2, Bundle bundle) {
        return this.mOriginActivity.startActivityIfNeeded(intent, i2, bundle);
    }

    public void startIntentSender(IntentSender intentSender, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        this.mOriginActivity.startIntentSender(intentSender, intent, i2, i3, i4, bundle);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        this.mOriginActivity.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        this.mOriginActivity.startIntentSenderFromChild(activity, intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public boolean startNextMatchingActivity(Intent intent, Bundle bundle) {
        return this.mOriginActivity.startNextMatchingActivity(intent, bundle);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.mOriginActivity.setContentView(view, layoutParams);
    }

    public void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i2) {
        this.mOriginActivity.startActivityFromFragment(fragment, intent, i2);
    }

    public void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i2, Bundle bundle) {
        this.mOriginActivity.startActivityFromFragment(fragment, intent, i2, bundle);
    }
}
