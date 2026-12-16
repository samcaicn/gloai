package android.telephony;

import android.app.SystemServiceRegistry;
import android.compat.Compatibility;
import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.os.TelephonyServiceManager;
import android.provider.Telephony;
import android.telephony.euicc.EuiccCardManager;
import android.telephony.euicc.EuiccManager;
import android.telephony.ims.ImsManager;
import android.telephony.satellite.SatelliteManager;
import com.android.internal.telephony.flags.Flags;
import com.android.internal.util.Preconditions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class TelephonyFrameworkInitializer {
    static final long ENABLE_CHECKING_TELEPHONY_FEATURES = 330583731;
    private static volatile TelephonyServiceManager sTelephonyServiceManager;

    private TelephonyFrameworkInitializer() {
    }

    public static void setTelephonyServiceManager(TelephonyServiceManager telephonyServiceManager) {
        Preconditions.checkState(sTelephonyServiceManager == null, "setTelephonyServiceManager called twice!");
        sTelephonyServiceManager = (TelephonyServiceManager) Preconditions.checkNotNull(telephonyServiceManager);
    }

    private static boolean hasSystemFeature(Context context, String feature) {
        if (!Flags.minimalTelephonyManagersConditionalOnFeatures()) {
            return true;
        }
        int vendorApiLevel = SystemProperties.getInt("ro.vendor.api_level", Build.VERSION.DEVICE_INITIAL_SDK_INT);
        if (vendorApiLevel >= 202404 && Compatibility.isChangeEnabled(ENABLE_CHECKING_TELEPHONY_FEATURES)) {
            return context.getPackageManager().hasSystemFeature(feature);
        }
        return true;
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService("phone", TelephonyManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda0
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$0(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("telephony_subscription_service", SubscriptionManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda1
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$1(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("carrier_config", CarrierConfigManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda2
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$2(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("euicc", EuiccManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda3
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$3(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("euicc_card", EuiccCardManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda4
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$4(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("telephony_ims", ImsManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda5
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$5(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("sms", SmsManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda6
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$6(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService(Telephony.SatelliteDatagrams.PROVIDER_NAME, SatelliteManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.telephony.TelephonyFrameworkInitializer$$ExternalSyntheticLambda7
            public final Object createService(Context context) {
                return TelephonyFrameworkInitializer.lambda$registerServiceWrappers$7(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ TelephonyManager lambda$registerServiceWrappers$0(Context context) {
        return new TelephonyManager(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SubscriptionManager lambda$registerServiceWrappers$1(Context context) {
        return new SubscriptionManager(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ CarrierConfigManager lambda$registerServiceWrappers$2(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.subscription")) {
            return new CarrierConfigManager(context);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ EuiccManager lambda$registerServiceWrappers$3(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.euicc")) {
            return new EuiccManager(context);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ EuiccCardManager lambda$registerServiceWrappers$4(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.euicc")) {
            return new EuiccCardManager(context);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ImsManager lambda$registerServiceWrappers$5(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.ims")) {
            return new ImsManager(context);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SmsManager lambda$registerServiceWrappers$6(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.messaging")) {
            return SmsManager.getSmsManagerForContextAndSubscriptionId(context, Integer.MAX_VALUE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SatelliteManager lambda$registerServiceWrappers$7(Context context) {
        if (hasSystemFeature(context, "android.hardware.telephony.satellite")) {
            return new SatelliteManager(context);
        }
        return null;
    }

    public static TelephonyServiceManager getTelephonyServiceManager() {
        return sTelephonyServiceManager;
    }
}
