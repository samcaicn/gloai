package com.oplus.wrapper.net;

import android.content.Context;
import android.content.Intent;
import android.net.INetworkPolicyManager;
import android.net.NetworkPolicyManager;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.telephony.SubscriptionPlan;
import android.util.Log;
import android.util.Pair;
import java.time.ZonedDateTime;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkPolicyManagerWrapper {
    public static final String EXTRA_NETWORK_TEMPLATE = "android.net.NETWORK_TEMPLATE";
    private static final String TAG = "NPMWrapper";
    private final android.net.NetworkPolicyManager mNetworkPolicyManager;
    private NetworkPolicyManager.SubscriptionCallback mSubscriptionCallback;

    private NetworkPolicyManagerWrapper(android.net.NetworkPolicyManager networkPolicyManager) {
        this.mNetworkPolicyManager = networkPolicyManager;
        Log.i(TAG, "NPMWrapper init");
    }

    public int getUidPolicy(int uid) {
        return this.mNetworkPolicyManager.getUidPolicy(uid);
    }

    public boolean getRestrictBackground() {
        return this.mNetworkPolicyManager.getRestrictBackground();
    }

    public NetworkPolicy getPolicy(int matchRule, String subscriberId) {
        if (this.mNetworkPolicyManager == null) {
            return null;
        }
        android.net.NetworkPolicy[] policies = this.mNetworkPolicyManager.getNetworkPolicies();
        if (policies != null) {
            for (android.net.NetworkPolicy policy : policies) {
                if (policy != null && policy.template.getMatchRule() == 1) {
                    Set<String> ids = policy.template.getSubscriberIds();
                    if (subscriberId == null) {
                        if (ids.size() == 0 || (ids.size() == 1 && ids.toArray()[0] == null)) {
                            return new NetworkPolicy(policy);
                        }
                    } else if (ids.size() == 1 && subscriberId.equals(ids.toArray()[0])) {
                        return new NetworkPolicy(policy);
                    }
                }
            }
        }
        Log.e(TAG, "policy null," + matchRule + "," + subscriberId);
        return null;
    }

    public static NetworkPolicyManagerWrapper from(Context context) {
        android.net.NetworkPolicyManager networkPolicyManager = android.net.NetworkPolicyManager.from(context);
        if (networkPolicyManager == null) {
            Log.i(TAG, "NPMWrapper init failed");
            return null;
        }
        return new NetworkPolicyManagerWrapper(networkPolicyManager);
    }

    public void snoozePolicy(NetworkTemplateWrapper template) {
        INetworkPolicyManager policyService = INetworkPolicyManager.Stub.asInterface(ServiceManager.getService("netpolicy"));
        try {
            policyService.snoozeLimit(template.getNetworkTemplate());
        } catch (RemoteException e) {
            Log.w(TAG, "problem snoozing network policy", e);
        }
    }

    public NetworkPolicy[] getNetworkPolicies() {
        android.net.NetworkPolicy[] result = this.mNetworkPolicyManager.getNetworkPolicies();
        int length = result.length;
        NetworkPolicy[] policies = new NetworkPolicy[length];
        for (int i = 0; i < length; i++) {
            policies[i] = new NetworkPolicy(result[i]);
        }
        return policies;
    }

    public Intent putNetworkTemplateExtra(Intent intent, NetworkTemplateWrapper template) {
        intent.putExtra(EXTRA_NETWORK_TEMPLATE, (Parcelable) template.getNetworkTemplate());
        return intent;
    }

    public static Iterator<Pair<ZonedDateTime, ZonedDateTime>> cycleIterator(NetworkPolicy policy) {
        return android.net.NetworkPolicyManager.cycleIterator(policy.getPolicy());
    }

    public void registerSubscriptionCallback(final SubscriptionCallbackWrapper wrapper) {
        this.mSubscriptionCallback = new NetworkPolicyManager.SubscriptionCallback() { // from class: com.oplus.wrapper.net.NetworkPolicyManagerWrapper.1
            public void onSubscriptionOverride(int subId, int overrideMask, int overrideValue, int[] networkTypes) {
                if (wrapper != null) {
                    wrapper.onSubscriptionOverride(subId, overrideMask, overrideValue, networkTypes);
                }
            }

            public void onSubscriptionPlansChanged(int subId, SubscriptionPlan[] plans) {
                super.onSubscriptionPlansChanged(subId, plans);
                if (wrapper != null) {
                    wrapper.onSubscriptionPlansChanged(subId, plans);
                }
            }
        };
        if (this.mNetworkPolicyManager != null) {
            this.mNetworkPolicyManager.registerSubscriptionCallback(this.mSubscriptionCallback);
        }
    }

    public void unregisterSubscriptionCallback(SubscriptionCallbackWrapper wrapper) {
        if (this.mNetworkPolicyManager != null && this.mSubscriptionCallback != null) {
            this.mNetworkPolicyManager.unregisterSubscriptionCallback(this.mSubscriptionCallback);
            this.mSubscriptionCallback = null;
        }
    }

    public int getRestrictBackgroundStatus(int uid) {
        if (this.mNetworkPolicyManager != null) {
            return this.mNetworkPolicyManager.getRestrictBackgroundStatus(uid);
        }
        return -1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SubscriptionCallbackWrapper {
        public void onSubscriptionOverride(int subId, int overrideMask, int overrideValue, int[] networkTypes) {
        }

        public void onSubscriptionPlansChanged(int subId, SubscriptionPlan[] plans) {
        }
    }
}
