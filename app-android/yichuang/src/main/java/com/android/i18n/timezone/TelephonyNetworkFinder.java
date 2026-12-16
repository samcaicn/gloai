package com.android.i18n.timezone;

import com.android.i18n.timezone.TelephonyNetwork;
import com.android.i18n.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TelephonyNetworkFinder {
    private final List<TelephonyNetwork> networksList;
    private final Map<TelephonyNetwork.MccMnc, TelephonyNetwork> networksMap;

    public static TelephonyNetworkFinder create(List<TelephonyNetwork> networksList) {
        Set<String> validCountryIsoCodes = new HashSet<>();
        for (String validCountryIsoCode : Locale.getISOCountries()) {
            validCountryIsoCodes.add(XmlUtils.normalizeCountryIso(validCountryIsoCode));
        }
        Map<TelephonyNetwork.MccMnc, TelephonyNetwork> networksMap = new HashMap<>();
        for (TelephonyNetwork network : networksList) {
            if (!validCountryIsoCodes.contains(network.getCountryIsoCode())) {
                Log.w("Unrecognized country code: " + network.getCountryIsoCode() + " for telephony network=" + network);
            }
            TelephonyNetwork.MccMnc mccMnc = network.getMccMnc();
            TelephonyNetwork existingEntry = networksMap.put(mccMnc, network);
            if (existingEntry != null) {
                Log.w("Duplicate MccMnc detected for " + mccMnc + ". New entry=" + network + " replacing previous entry.");
            }
        }
        return new TelephonyNetworkFinder(Collections.unmodifiableList(new ArrayList(networksList)), networksMap);
    }

    private TelephonyNetworkFinder(List<TelephonyNetwork> networksList, Map<TelephonyNetwork.MccMnc, TelephonyNetwork> networksMap) {
        this.networksList = networksList;
        this.networksMap = networksMap;
    }

    public TelephonyNetwork findNetworkByMccMnc(String mcc, String mnc) {
        return this.networksMap.get(new TelephonyNetwork.MccMnc(mcc, mnc));
    }

    public List<TelephonyNetwork> getAll() {
        return this.networksList;
    }
}
