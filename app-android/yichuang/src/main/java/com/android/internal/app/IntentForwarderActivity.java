package com.android.internal.app;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.ActivityThread;
import android.app.AppGlobals;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.IPackageManager;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.metrics.LogMaker;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.util.Log;
import android.util.Slog;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.internal.accessibility.common.ShortcutConstants;
import com.android.internal.app.IntentForwarderActivity;
import com.android.internal.hidden_from_bootclasspath.android.os.Flags;
import com.android.internal.logging.MetricsLogger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class IntentForwarderActivity extends Activity {
    public static final String EXTRA_SKIP_USER_CONFIRMATION = "com.android.internal.app.EXTRA_SKIP_USER_CONFIRMATION";
    private static final String TEL_SCHEME = "tel";
    protected ExecutorService mExecutorService;
    private Injector mInjector;
    private MetricsLogger mMetricsLogger;
    public static String TAG = "IntentForwarderActivity";
    public static String FORWARD_INTENT_TO_PARENT = "com.android.internal.app.ForwardIntentToParent";
    public static String FORWARD_INTENT_TO_MANAGED_PROFILE = "com.android.internal.app.ForwardIntentToManagedProfile";
    private static final Set<String> ALLOWED_TEXT_MESSAGE_SCHEMES = new HashSet(Arrays.asList("sms", "smsto", "mms", "mmsto"));
    private static final ComponentName RESOLVER_COMPONENT_NAME = new ComponentName(ShortcutConstants.CHOOSER_PACKAGE_NAME, ResolverActivity.class.getName());

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public interface Injector {
        IPackageManager getIPackageManager();

        PackageManager getPackageManager();

        UserManager getUserManager();

        CompletableFuture<ResolveInfo> resolveActivityAsUser(Intent intent, int i, int i2);

        CompletableFuture<ResolveInfo> resolveActivityAsUser(Intent intent, String str, int i, int i2);

        void showToast(String str, int i);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mExecutorService.shutdown();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String userMessage;
        int targetUserId;
        UserInfo managedProfile;
        super.onCreate(savedInstanceState);
        this.mInjector = createInjector();
        this.mExecutorService = Executors.newSingleThreadExecutor();
        Intent intentReceived = getIntent();
        String className = intentReceived.getComponent().getClassName();
        if (className.equals(FORWARD_INTENT_TO_PARENT)) {
            String userMessage2 = getForwardToPersonalMessage();
            int targetUserId2 = getProfileParent();
            getMetricsLogger().write(new LogMaker(1661).setSubtype(1));
            userMessage = userMessage2;
            targetUserId = targetUserId2;
            managedProfile = null;
        } else {
            String userMessage3 = FORWARD_INTENT_TO_MANAGED_PROFILE;
            if (className.equals(userMessage3)) {
                String userMessage4 = getForwardToWorkMessage();
                UserInfo managedProfile2 = getManagedProfile();
                int targetUserId3 = managedProfile2 == null ? -10000 : managedProfile2.id;
                getMetricsLogger().write(new LogMaker(1661).setSubtype(2));
                userMessage = userMessage4;
                targetUserId = targetUserId3;
                managedProfile = managedProfile2;
            } else {
                String userMessage5 = TAG;
                Slog.wtf(userMessage5, IntentForwarderActivity.class.getName() + " cannot be called directly");
                userMessage = null;
                targetUserId = -10000;
                managedProfile = null;
            }
        }
        if (targetUserId == -10000) {
            finish();
            return;
        }
        if ("android.intent.action.CHOOSER".equals(intentReceived.getAction())) {
            launchChooserActivityWithCorrectTab(intentReceived, className);
            return;
        }
        int callingUserId = getUserId();
        String resolvedType = intentReceived.resolveTypeIfNeeded(getContentResolver());
        Intent newIntent = canForward(intentReceived, getUserId(), targetUserId, this.mInjector.getIPackageManager(), resolvedType);
        if (newIntent == null) {
            Slog.wtf(TAG, "the intent: " + intentReceived + " cannot be forwarded from user " + callingUserId + " to user " + targetUserId);
            finish();
            return;
        }
        newIntent.prepareToLeaveUser(callingUserId);
        CompletableFuture<ResolveInfo> targetResolveInfoFuture = this.mInjector.resolveActivityAsUser(newIntent, resolvedType, 65536, targetUserId);
        if (isPrivateProfile(callingUserId)) {
            buildAndExecuteForPrivateProfile(intentReceived, className, newIntent, callingUserId, targetUserId);
        } else {
            buildAndExecute(targetResolveInfoFuture, intentReceived, className, newIntent, callingUserId, targetUserId, userMessage, managedProfile);
        }
    }

    private void buildAndExecute(CompletableFuture<ResolveInfo> targetResolveInfoFuture, final Intent intentReceived, final String className, final Intent newIntent, final int callingUserId, final int targetUserId, final String userMessage, final UserInfo managedProfile) {
        targetResolveInfoFuture.thenApplyAsync(new Function() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda10
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ResolveInfo lambda$buildAndExecute$0;
                lambda$buildAndExecute$0 = IntentForwarderActivity.this.lambda$buildAndExecute$0(intentReceived, className, newIntent, callingUserId, targetUserId, (ResolveInfo) obj);
                return lambda$buildAndExecute$0;
            }
        }, (Executor) this.mExecutorService).thenAcceptAsync((Consumer<? super U>) new Consumer() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda11
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IntentForwarderActivity.this.lambda$buildAndExecute$1(className, intentReceived, userMessage, newIntent, managedProfile, (ResolveInfo) obj);
            }
        }, getApplicationContext().getMainExecutor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ResolveInfo lambda$buildAndExecute$0(Intent intentReceived, String className, Intent newIntent, int callingUserId, int targetUserId, ResolveInfo targetResolveInfo) {
        if (isResolverActivityResolveInfo(targetResolveInfo)) {
            launchResolverActivityWithCorrectTab(intentReceived, className, newIntent, callingUserId, targetUserId, false);
        } else if (className.equals(FORWARD_INTENT_TO_PARENT)) {
            startActivityAsCaller(newIntent, targetUserId);
        }
        return targetResolveInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAndExecute$1(String className, Intent intentReceived, String userMessage, Intent newIntent, UserInfo managedProfile, ResolveInfo result) {
        if (className.equals(FORWARD_INTENT_TO_PARENT)) {
            maybeShowDisclosure(intentReceived, result, userMessage);
            finish();
        } else if (className.equals(FORWARD_INTENT_TO_MANAGED_PROFILE)) {
            maybeShowUserConsentMiniResolver(result, newIntent, managedProfile);
        }
    }

    private void buildAndExecuteForPrivateProfile(final Intent intentReceived, final String className, final Intent newIntent, final int callingUserId, final int targetUserId) {
        CompletableFuture<ResolveInfo> targetResolveInfoFuture = this.mInjector.resolveActivityAsUser(newIntent, 65536, targetUserId);
        targetResolveInfoFuture.thenAcceptAsync(new Consumer() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IntentForwarderActivity.this.lambda$buildAndExecuteForPrivateProfile$2(intentReceived, className, newIntent, callingUserId, targetUserId, (ResolveInfo) obj);
            }
        }, getApplicationContext().getMainExecutor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAndExecuteForPrivateProfile$2(Intent intentReceived, String className, Intent newIntent, int callingUserId, int targetUserId, ResolveInfo targetResolveInfo) {
        if (isResolverActivityResolveInfo(targetResolveInfo)) {
            launchResolverActivityWithCorrectTab(intentReceived, className, newIntent, callingUserId, targetUserId, true);
        } else {
            maybeShowUserConsentMiniResolverPrivate(targetResolveInfo, newIntent, targetUserId);
        }
    }

    private void maybeShowUserConsentMiniResolver(ResolveInfo target, Intent launchIntent, UserInfo managedProfile) {
        if (target == null || isIntentForwarderResolveInfo(target) || !isDeviceProvisioned()) {
            finish();
            return;
        }
        int targetUserId = managedProfile == null ? -10000 : managedProfile.id;
        String callingPackage = getLaunchedFromPackage();
        boolean privilegedCallerAskedToSkipUserConsent = launchIntent.getBooleanExtra(EXTRA_SKIP_USER_CONFIRMATION, false) && callingPackage != null && getPackageManager().checkPermission("android.permission.INTERACT_ACROSS_USERS", callingPackage) == 0;
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) getSystemService(DevicePolicyManager.class);
        ComponentName profileOwnerName = devicePolicyManager.getProfileOwnerAsUser(targetUserId);
        boolean intentToLaunchProfileOwner = profileOwnerName != null && profileOwnerName.getPackageName().equals(target.getComponentInfo().packageName);
        if (privilegedCallerAskedToSkipUserConsent || intentToLaunchProfileOwner) {
            Log.i("IntentForwarderActivity", String.format("Skipping user consent for redirection into the managed profile for intent [%s], privilegedCallerAskedToSkipUserConsent=[%s], intentToLaunchProfileOwner=[%s]", launchIntent, Boolean.valueOf(privilegedCallerAskedToSkipUserConsent), Boolean.valueOf(intentToLaunchProfileOwner)));
            startActivityAsCaller(launchIntent, targetUserId);
            finish();
            return;
        }
        Log.i("IntentForwarderActivity", String.format("Showing user consent for redirection into the managed profile for intent [%s] and  calling package [%s]", launchIntent, callingPackage));
        PackageManager packageManagerForTargetUser = createContextAsUser(UserHandle.of(targetUserId), 0).getPackageManager();
        buildMiniResolver(target, launchIntent, targetUserId, getOpenInWorkMessage(launchIntent, target.loadLabel(packageManagerForTargetUser)), packageManagerForTargetUser);
        ((Button) findViewById(R.id.colorType)).setText(getOpenInWorkButtonString(launchIntent));
        View telephonyInfo = findViewById(R.id.original_app_icon);
        if ((isDialerIntent(launchIntent) || isTextMessageIntent(launchIntent)) && devicePolicyManager.getManagedSubscriptionsPolicy().getPolicyType() == 1) {
            telephonyInfo.setVisibility(0);
            ((TextView) findViewById(R.id.outsideInset)).lambda$setTextAsync$0(getWorkTelephonyInfoSectionMessage(launchIntent));
        } else {
            telephonyInfo.setVisibility(8);
        }
    }

    private void maybeShowUserConsentMiniResolverPrivate(ResolveInfo target, Intent launchIntent, int targetUserId) {
        if (target == null || isIntentForwarderResolveInfo(target)) {
            finish();
            return;
        }
        String callingPackage = getCallingPackage();
        Log.i("IntentForwarderActivity", String.format("Showing user consent for redirection into the main profile for intent [%s] and  calling package [%s]", launchIntent, callingPackage));
        PackageManager packageManagerForTargetUser = createContextAsUser(UserHandle.of(targetUserId), 0).getPackageManager();
        buildMiniResolver(target, launchIntent, targetUserId, getString(R.string.permlab_requestDeletePackages, new Object[]{target.loadLabel(packageManagerForTargetUser)}), packageManagerForTargetUser);
        View telephonyInfo = findViewById(R.id.original_app_icon);
        telephonyInfo.setVisibility(0);
        if (isTextMessageIntent(launchIntent)) {
            ((TextView) findViewById(R.id.outsideInset)).setText(R.string.permlab_requestPasswordComplexity);
        } else {
            ((TextView) findViewById(R.id.outsideInset)).setText(R.string.permlab_route_media_output);
        }
    }

    private void buildMiniResolver(ResolveInfo target, final Intent launchIntent, final int targetUserId, String resolverTitle, PackageManager pmForTargetUser) {
        setContentView(R.layout.notification_template_material_messaging);
        findViewById(16909668).setElevation(0.0f);
        ImageView icon = (ImageView) findViewById(R.id.icon);
        icon.setImageDrawable(getAppIcon(target, launchIntent, targetUserId, pmForTargetUser));
        View buttonContainer = findViewById(R.id.collapsing);
        buttonContainer.setPadding(0, 0, 0, buttonContainer.getPaddingBottom());
        ((TextView) findViewById(R.id.repeat)).lambda$setTextAsync$0(resolverTitle);
        ((Button) findViewById(16909732)).setText(R.string.cancel);
        findViewById(16909732).setOnClickListener(new View.OnClickListener() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntentForwarderActivity.this.lambda$buildMiniResolver$3(view);
            }
        });
        findViewById(R.id.colorType).setOnClickListener(new View.OnClickListener() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntentForwarderActivity.this.lambda$buildMiniResolver$4(launchIntent, targetUserId, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildMiniResolver$3(View v) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildMiniResolver$4(Intent launchIntent, int targetUserId, View v) {
        startActivityAsCaller(launchIntent, ActivityOptions.makeCustomAnimation(getApplicationContext(), R.anim.activity_open_enter, R.anim.options_panel_exit).toBundle(), false, targetUserId);
        finish();
    }

    private Drawable getAppIcon(ResolveInfo target, Intent launchIntent, int targetUserId, PackageManager packageManagerForTargetUser) {
        if (isDialerIntent(launchIntent)) {
            TelecomManager telecomManager = (TelecomManager) getApplicationContext().getSystemService(TelecomManager.class);
            String defaultDialerPackageName = telecomManager.getDefaultDialerPackage(UserHandle.of(targetUserId));
            try {
                return packageManagerForTargetUser.getApplicationInfo(defaultDialerPackageName, 0).loadIcon(packageManagerForTargetUser);
            } catch (PackageManager.NameNotFoundException e) {
                Slog.w(TAG, "Cannot load icon for default dialer package");
            }
        }
        return target.loadIcon(packageManagerForTargetUser);
    }

    private int getOpenInWorkButtonString(Intent launchIntent) {
        if (isDialerIntent(launchIntent)) {
            return R.string.permlab_register_sim_subscription;
        }
        if (isTextMessageIntent(launchIntent)) {
            return R.string.permlab_sdcardRead;
        }
        return 17042075;
    }

    private String getOpenInWorkMessage(Intent launchIntent, final CharSequence targetLabel) {
        if (isDialerIntent(launchIntent)) {
            return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.MINIRESOLVER_CALL_FROM_WORK", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    String lambda$getOpenInWorkMessage$5;
                    lambda$getOpenInWorkMessage$5 = IntentForwarderActivity.this.lambda$getOpenInWorkMessage$5();
                    return lambda$getOpenInWorkMessage$5;
                }
            });
        }
        if (isTextMessageIntent(launchIntent)) {
            return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.MINIRESOLVER_SWITCH_TO_WORK", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    String lambda$getOpenInWorkMessage$6;
                    lambda$getOpenInWorkMessage$6 = IntentForwarderActivity.this.lambda$getOpenInWorkMessage$6();
                    return lambda$getOpenInWorkMessage$6;
                }
            });
        }
        return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.MINIRESOLVER_OPEN_WORK", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda8
            @Override // java.util.function.Supplier
            public final Object get() {
                String lambda$getOpenInWorkMessage$7;
                lambda$getOpenInWorkMessage$7 = IntentForwarderActivity.this.lambda$getOpenInWorkMessage$7(targetLabel);
                return lambda$getOpenInWorkMessage$7;
            }
        }, targetLabel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getOpenInWorkMessage$5() {
        return getString(R.string.permlab_removeDrmCertificates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getOpenInWorkMessage$6() {
        return getString(R.string.permlab_sdcardWrite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getOpenInWorkMessage$7(CharSequence targetLabel) {
        return getString(R.string.permlab_requestInstallPackages, new Object[]{targetLabel});
    }

    private String getWorkTelephonyInfoSectionMessage(Intent launchIntent) {
        if (isDialerIntent(launchIntent)) {
            return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.MINIRESOLVER_WORK_TELEPHONY_INFORMATION", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    String lambda$getWorkTelephonyInfoSectionMessage$8;
                    lambda$getWorkTelephonyInfoSectionMessage$8 = IntentForwarderActivity.this.lambda$getWorkTelephonyInfoSectionMessage$8();
                    return lambda$getWorkTelephonyInfoSectionMessage$8;
                }
            });
        }
        if (isTextMessageIntent(launchIntent)) {
            return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.MINIRESOLVER_WORK_TELEPHONY_INFORMATION", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    String lambda$getWorkTelephonyInfoSectionMessage$9;
                    lambda$getWorkTelephonyInfoSectionMessage$9 = IntentForwarderActivity.this.lambda$getWorkTelephonyInfoSectionMessage$9();
                    return lambda$getWorkTelephonyInfoSectionMessage$9;
                }
            });
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getWorkTelephonyInfoSectionMessage$8() {
        return getString(R.string.permlab_reorderTasks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getWorkTelephonyInfoSectionMessage$9() {
        return getString(R.string.permlab_runInBackground);
    }

    private String getForwardToPersonalMessage() {
        return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.FORWARD_INTENT_TO_PERSONAL", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda9
            @Override // java.util.function.Supplier
            public final Object get() {
                String lambda$getForwardToPersonalMessage$10;
                lambda$getForwardToPersonalMessage$10 = IntentForwarderActivity.this.lambda$getForwardToPersonalMessage$10();
                return lambda$getForwardToPersonalMessage$10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getForwardToPersonalMessage$10() {
        return getString(R.string.lockscreen_transport_play_description);
    }

    private String getForwardToWorkMessage() {
        return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.FORWARD_INTENT_TO_WORK", new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$$ExternalSyntheticLambda3
            @Override // java.util.function.Supplier
            public final Object get() {
                String lambda$getForwardToWorkMessage$11;
                lambda$getForwardToWorkMessage$11 = IntentForwarderActivity.this.lambda$getForwardToWorkMessage$11();
                return lambda$getForwardToWorkMessage$11;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getForwardToWorkMessage$11() {
        return getString(R.string.lockscreen_transport_prev_description);
    }

    private boolean isIntentForwarderResolveInfo(ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || !ShortcutConstants.CHOOSER_PACKAGE_NAME.equals(activityInfo.packageName)) {
            return false;
        }
        return activityInfo.name.equals(FORWARD_INTENT_TO_PARENT) || activityInfo.name.equals(FORWARD_INTENT_TO_MANAGED_PROFILE);
    }

    private boolean isResolverActivityResolveInfo(ResolveInfo resolveInfo) {
        return (resolveInfo == null || resolveInfo.activityInfo == null || !RESOLVER_COMPONENT_NAME.equals(resolveInfo.activityInfo.getComponentName())) ? false : true;
    }

    private void maybeShowDisclosure(Intent intentReceived, ResolveInfo resolveInfo, String message) {
        if (shouldShowDisclosure(resolveInfo, intentReceived) && message != null) {
            this.mInjector.showToast(message, 1);
        }
    }

    private void startActivityAsCaller(Intent newIntent, int userId) {
        try {
            startActivityAsCaller(newIntent, null, false, userId);
        } catch (RuntimeException e) {
            Slog.wtf(TAG, "Unable to launch as UID " + getLaunchedFromUid() + " package " + getLaunchedFromPackage() + ", while running in " + ActivityThread.currentProcessName(), e);
        }
    }

    private void launchChooserActivityWithCorrectTab(Intent intentReceived, String className) {
        int selectedProfile = findSelectedProfile(className);
        sanitizeIntent(intentReceived);
        intentReceived.putExtra("com.android.internal.app.ResolverActivity.EXTRA_SELECTED_PROFILE", selectedProfile);
        Intent innerIntent = (Intent) intentReceived.getParcelableExtra("android.intent.extra.INTENT", Intent.class);
        if (innerIntent == null) {
            Slog.wtf(TAG, "Cannot start a chooser intent with no extra android.intent.extra.INTENT");
            return;
        }
        sanitizeIntent(innerIntent);
        startActivityAsCaller(intentReceived, null, false, getUserId());
        finish();
    }

    private void launchResolverActivityWithCorrectTab(Intent intentReceived, String className, Intent newIntent, int callingUserId, int targetUserId, boolean singleTabOnly) {
        ResolveInfo callingResolveInfo = this.mInjector.resolveActivityAsUser(newIntent, 65536, callingUserId).join();
        int userId = isIntentForwarderResolveInfo(callingResolveInfo) ? targetUserId : callingUserId;
        int selectedProfile = findSelectedProfile(className);
        sanitizeIntent(intentReceived);
        if (intentReceived.getSelector() != null) {
            sanitizeIntent(intentReceived.getSelector());
        }
        intentReceived.putExtra("com.android.internal.app.ResolverActivity.EXTRA_SELECTED_PROFILE", selectedProfile);
        intentReceived.putExtra("com.android.internal.app.ResolverActivity.EXTRA_CALLING_USER", UserHandle.of(callingUserId));
        if (singleTabOnly) {
            intentReceived.putExtra("com.android.internal.app.ResolverActivity.EXTRA_RESTRICT_TO_SINGLE_USER", true);
        }
        startActivityAsCaller(intentReceived, null, false, userId);
        finish();
    }

    private int findSelectedProfile(String className) {
        if (className.equals(FORWARD_INTENT_TO_PARENT)) {
            return 0;
        }
        if (className.equals(FORWARD_INTENT_TO_MANAGED_PROFILE)) {
            return 1;
        }
        return -1;
    }

    private boolean shouldShowDisclosure(ResolveInfo ri, Intent intent) {
        if (!isDeviceProvisioned()) {
            return false;
        }
        if (ri == null || ri.activityInfo == null) {
            return true;
        }
        if (ri.activityInfo.applicationInfo.isSystemApp() && (isDialerIntent(intent) || isTextMessageIntent(intent))) {
            return false;
        }
        return true ^ isTargetResolverOrChooserActivity(ri.activityInfo);
    }

    private boolean isDeviceProvisioned() {
        return Settings.Global.getInt(getContentResolver(), "device_provisioned", 0) != 0;
    }

    private boolean isTextMessageIntent(Intent intent) {
        return ("android.intent.action.SENDTO".equals(intent.getAction()) || isViewActionIntent(intent)) && ALLOWED_TEXT_MESSAGE_SCHEMES.contains(intent.getScheme());
    }

    private boolean isDialerIntent(Intent intent) {
        return "android.intent.action.DIAL".equals(intent.getAction()) || "android.intent.action.CALL".equals(intent.getAction()) || "android.intent.action.CALL_PRIVILEGED".equals(intent.getAction()) || "android.intent.action.CALL_EMERGENCY".equals(intent.getAction()) || (isViewActionIntent(intent) && TEL_SCHEME.equals(intent.getScheme()));
    }

    private boolean isViewActionIntent(Intent intent) {
        return "android.intent.action.VIEW".equals(intent.getAction()) && intent.hasCategory("android.intent.category.BROWSABLE");
    }

    private boolean isTargetResolverOrChooserActivity(ActivityInfo activityInfo) {
        if (ShortcutConstants.CHOOSER_PACKAGE_NAME.equals(activityInfo.packageName)) {
            return ResolverActivity.class.getName().equals(activityInfo.name) || ChooserActivity.class.getName().equals(activityInfo.name);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent canForward(Intent incomingIntent, int sourceUserId, int targetUserId, IPackageManager packageManager, String resolvedType) {
        Intent forwardIntent = new Intent(incomingIntent);
        forwardIntent.addFlags(50331648);
        sanitizeIntent(forwardIntent);
        if (!canForwardInner(forwardIntent, sourceUserId, targetUserId, packageManager, resolvedType)) {
            return null;
        }
        if (forwardIntent.getSelector() != null) {
            sanitizeIntent(forwardIntent.getSelector());
            if (!canForwardInner(forwardIntent.getSelector(), sourceUserId, targetUserId, packageManager, resolvedType)) {
                return null;
            }
        }
        return forwardIntent;
    }

    private static boolean canForwardInner(Intent intent, int sourceUserId, int targetUserId, IPackageManager packageManager, String resolvedType) {
        if ("android.intent.action.CHOOSER".equals(intent.getAction())) {
            return false;
        }
        try {
        } catch (RemoteException e) {
            Slog.e(TAG, "PackageManagerService is dead?");
        }
        return packageManager.canForwardTo(intent, resolvedType, sourceUserId, targetUserId);
    }

    private UserInfo getManagedProfile() {
        List<UserInfo> relatedUsers = this.mInjector.getUserManager().getProfiles(UserHandle.myUserId());
        for (UserInfo userInfo : relatedUsers) {
            if (userInfo.isManagedProfile()) {
                return userInfo;
            }
        }
        Slog.wtf(TAG, FORWARD_INTENT_TO_MANAGED_PROFILE + " has been called, but there is no managed profile");
        return null;
    }

    private UserInfo getPrivateProfile() {
        List<UserInfo> relatedUsers = this.mInjector.getUserManager().getProfiles(UserHandle.myUserId());
        for (UserInfo userInfo : relatedUsers) {
            if (userInfo.isPrivateProfile()) {
                return userInfo;
            }
        }
        return null;
    }

    private int getProfileParent() {
        UserInfo parent = this.mInjector.getUserManager().getProfileParent(UserHandle.myUserId());
        if (parent == null) {
            Slog.wtf(TAG, FORWARD_INTENT_TO_PARENT + " has been called, but there is no parent");
            return -10000;
        }
        return parent.id;
    }

    private static void sanitizeIntent(Intent intent) {
        intent.setPackage(null);
        intent.setComponent(null);
    }

    protected MetricsLogger getMetricsLogger() {
        if (this.mMetricsLogger == null) {
            this.mMetricsLogger = new MetricsLogger();
        }
        return this.mMetricsLogger;
    }

    private boolean isPrivateProfile(int userId) {
        UserInfo privateProfile = getPrivateProfile();
        return privateSpaceFlagsEnabled() && privateProfile != null && privateProfile.id == userId;
    }

    private boolean privateSpaceFlagsEnabled() {
        return Flags.allowPrivateProfile() && android.multiuser.Flags.enablePrivateSpaceFeatures() && android.multiuser.Flags.enablePrivateSpaceIntentRedirection();
    }

    protected Injector createInjector() {
        return new InjectorImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public class InjectorImpl implements Injector {
        private InjectorImpl() {
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public IPackageManager getIPackageManager() {
            return AppGlobals.getPackageManager();
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public UserManager getUserManager() {
            return (UserManager) IntentForwarderActivity.this.getSystemService(UserManager.class);
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public PackageManager getPackageManager() {
            return IntentForwarderActivity.this.getPackageManager();
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public CompletableFuture<ResolveInfo> resolveActivityAsUser(final Intent intent, final String resolvedType, final int flags, final int userId) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$InjectorImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    ResolveInfo lambda$resolveActivityAsUser$0;
                    lambda$resolveActivityAsUser$0 = IntentForwarderActivity.InjectorImpl.this.lambda$resolveActivityAsUser$0(intent, resolvedType, flags, userId);
                    return lambda$resolveActivityAsUser$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ResolveInfo lambda$resolveActivityAsUser$0(Intent intent, String resolvedType, int flags, int userId) {
            return getPackageManager().resolveActivityAsUser(intent, resolvedType, flags, userId);
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public CompletableFuture<ResolveInfo> resolveActivityAsUser(final Intent intent, final int flags, final int userId) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.android.internal.app.IntentForwarderActivity$InjectorImpl$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    ResolveInfo lambda$resolveActivityAsUser$1;
                    lambda$resolveActivityAsUser$1 = IntentForwarderActivity.InjectorImpl.this.lambda$resolveActivityAsUser$1(intent, flags, userId);
                    return lambda$resolveActivityAsUser$1;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ResolveInfo lambda$resolveActivityAsUser$1(Intent intent, int flags, int userId) {
            return getPackageManager().resolveActivityAsUser(intent, flags, userId);
        }

        @Override // com.android.internal.app.IntentForwarderActivity.Injector
        public void showToast(String message, int duration) {
            Toast.makeText(IntentForwarderActivity.this, message, duration).show();
        }
    }
}
