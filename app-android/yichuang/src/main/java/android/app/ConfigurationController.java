package android.app;

import android.app.servertransaction.ClientTransactionListenerController;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.os.Debug;
import android.os.LocaleList;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.WindowManagerGlobal;
import android.window.ConfigurationHelper;
import java.util.ArrayList;
import java.util.Locale;
import system.ext.loader.core.ExtLoader;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class ConfigurationController {
    private static final String TAG = "ConfigurationController";
    private final ActivityThreadInternal mActivityThread;
    private Configuration mCompatConfiguration;
    private Configuration mConfiguration;
    private Configuration mPendingConfiguration;
    private final ResourcesManager mResourcesManager = ResourcesManager.getInstance();
    public IConfigurationControllerExt mConfigurationControllerExt = (IConfigurationControllerExt) ExtLoader.type(IConfigurationControllerExt.class).create();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConfigurationController(ActivityThreadInternal activityThread) {
        this.mActivityThread = activityThread;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Configuration updatePendingConfiguration(Configuration config) {
        synchronized (this.mResourcesManager) {
            if (this.mPendingConfiguration != null && !this.mPendingConfiguration.isOtherSeqNewer(config)) {
                return null;
            }
            this.mPendingConfiguration = config;
            return this.mPendingConfiguration;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Configuration getPendingConfiguration(boolean clearPending) {
        Configuration outConfig = null;
        synchronized (this.mResourcesManager) {
            if (this.mPendingConfiguration != null) {
                outConfig = this.mPendingConfiguration;
                if (clearPending) {
                    this.mPendingConfiguration = null;
                }
            }
        }
        return outConfig;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCompatConfiguration(Configuration config) {
        this.mCompatConfiguration = new Configuration(config);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Configuration getCompatConfiguration() {
        return this.mCompatConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Configuration applyCompatConfiguration() {
        Configuration config = this.mConfiguration;
        int displayDensity = config.densityDpi;
        if (this.mCompatConfiguration == null) {
            this.mCompatConfiguration = new Configuration();
        }
        this.mCompatConfiguration.setTo(this.mConfiguration);
        if (this.mResourcesManager.applyCompatConfiguration(displayDensity, this.mCompatConfiguration)) {
            return this.mCompatConfiguration;
        }
        return config;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setConfiguration(Configuration config) {
        this.mConfiguration = new Configuration(config);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Configuration getConfiguration() {
        return this.mConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleConfigurationChanged(Configuration config) {
        Trace.traceBegin(64L, "configChanged");
        handleConfigurationChanged(config, null);
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleConfigurationChanged(CompatibilityInfo compat) {
        handleConfigurationChanged(this.mConfiguration, compat);
        WindowManagerGlobal.getInstance().reportNewConfiguration(this.mConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleConfigurationChanged(Configuration config, CompatibilityInfo compat) {
        ClientTransactionListenerController controller = ClientTransactionListenerController.getInstance();
        Context contextToUpdate = ActivityThread.currentApplication();
        controller.onContextConfigurationPreChanged(contextToUpdate);
        try {
            handleConfigurationChangedInner(config, compat);
        } finally {
            controller.onContextConfigurationPostChanged(contextToUpdate);
        }
    }

    private void handleConfigurationChangedInner(Configuration config, CompatibilityInfo compat) {
        Resources.Theme systemTheme = this.mActivityThread.getSystemContext().getTheme();
        ContextImpl systemUiContext = this.mActivityThread.getSystemUiContextNoCreate();
        Resources.Theme systemUiTheme = systemUiContext != null ? systemUiContext.getTheme() : null;
        synchronized (this.mResourcesManager) {
            if (this.mPendingConfiguration != null) {
                if (!this.mPendingConfiguration.isOtherSeqNewer(config)) {
                    config = this.mPendingConfiguration;
                    updateDefaultDensity(config.densityDpi);
                }
                this.mPendingConfiguration = null;
            }
            if (config == null) {
                return;
            }
            boolean equivalent = this.mConfiguration != null && this.mConfiguration.diffPublicOnly(config) == 0;
            if (ActivityThread.DEBUG_CONFIGURATION) {
                Slog.v(TAG, "Handle configuration changed: " + config);
                Slog.i(TAG, "handleConfigurationChanged: " + equivalent + ", config: " + config + " \n, curconfig: " + this.mConfiguration + " \n" + Debug.getCallers(10));
            }
            Application app = this.mActivityThread.getApplication();
            app.getResources();
            this.mConfigurationControllerExt.handleConfigurationChangedBeforeApplyResource(app, config);
            if (this.mConfigurationControllerExt.loggingWhenFolding(config, this.mActivityThread)) {
                Slog.d(TAG, "FSS_handleConfigurationChanged: " + equivalent + ", config: " + config + " \n, curConfig: " + this.mConfiguration);
            }
            this.mResourcesManager.applyConfigurationToResources(config, compat);
            updateLocaleListFromAppContext(app.getApplicationContext());
            if (this.mConfiguration == null) {
                this.mConfiguration = new Configuration();
            }
            if (this.mConfiguration.isOtherSeqNewer(config) || compat != null) {
                this.mConfigurationControllerExt.hookHandleConfigurationChangedForBracket(app, this.mConfiguration, config);
                int configDiff = this.mConfiguration.updateFrom(config);
                Configuration config2 = applyCompatConfiguration();
                HardwareRenderer.sendDeviceConfigurationForDebugging(config2);
                if ((systemTheme.getChangingConfigurations() & configDiff) != 0) {
                    systemTheme.rebase();
                }
                if (systemUiTheme != null && (systemUiTheme.getChangingConfigurations() & configDiff) != 0) {
                    systemUiTheme.rebase();
                }
                ArrayList<ComponentCallbacks2> callbacks = this.mActivityThread.collectComponentCallbacks(false);
                ConfigurationHelper.freeTextLayoutCachesIfNeeded(configDiff);
                this.mConfigurationControllerExt.updateFoldStateForApplication();
                if (!this.mConfigurationControllerExt.hookHandleConfigurationChanged(null, config2, configDiff, this.mConfiguration) && callbacks != null) {
                    int size = callbacks.size();
                    for (int i = 0; i < size; i++) {
                        ComponentCallbacks2 cb = callbacks.get(i);
                        if (!equivalent) {
                            if (ActivityThread.DEBUG_CONFIGURATION || this.mConfigurationControllerExt.loggingWhenFolding(config2, this.mActivityThread)) {
                                Slog.d(TAG, "handleConfigurationChanged cb =" + cb + ", config = " + config2);
                            }
                            performConfigurationChanged(cb, config2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void performConfigurationChanged(ComponentCallbacks2 componentCallbacks2, Configuration newConfig) {
        Configuration contextThemeWrapperOverrideConfig = null;
        if (componentCallbacks2 instanceof ContextThemeWrapper) {
            ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) componentCallbacks2;
            contextThemeWrapperOverrideConfig = contextThemeWrapper.getOverrideConfiguration();
        }
        Configuration configToReport = createNewConfigAndUpdateIfNotNull(newConfig, contextThemeWrapperOverrideConfig);
        this.mConfigurationControllerExt.onConfigurationChanged(componentCallbacks2, configToReport, this.mActivityThread.getApplication());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateDefaultDensity(int densityDpi) {
        if (!this.mActivityThread.isInDensityCompatMode() && densityDpi != 0 && densityDpi != DisplayMetrics.DENSITY_DEVICE) {
            DisplayMetrics.DENSITY_DEVICE = densityDpi;
            Bitmap.setDefaultDensity(densityDpi);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCurDefaultDisplayDpi() {
        return this.mConfiguration.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateLocaleListFromAppContext(Context context) {
        if (context.getResources() == null) {
            Slog.w(TAG, "updateLocaleList app resources is null: " + context.getPackageName());
            return;
        }
        Locale bestLocale = context.getResources().getConfiguration().getLocales().get(0);
        LocaleList newLocaleList = this.mResourcesManager.getConfiguration().getLocales();
        int newLocaleListSize = newLocaleList.size();
        for (int i = 0; i < newLocaleListSize; i++) {
            if (bestLocale.equals(newLocaleList.get(i))) {
                LocaleList.setDefault(newLocaleList, i);
                return;
            }
        }
        LocaleList.setDefault(new LocaleList(bestLocale, newLocaleList));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Configuration createNewConfigAndUpdateIfNotNull(Configuration base, Configuration override) {
        if (override == null) {
            return base;
        }
        Configuration newConfig = new Configuration(base);
        newConfig.updateFrom(override);
        return newConfig;
    }
}
