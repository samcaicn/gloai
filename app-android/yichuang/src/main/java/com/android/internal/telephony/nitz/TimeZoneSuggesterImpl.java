package com.android.internal.telephony.nitz;

import androidx.annotation.NonNull;
import android.app.timezonedetector.TelephonyTimeZoneSuggestion;
import android.text.TextUtils;
import android.timezone.CountryTimeZones;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.NitzData;
import com.android.internal.telephony.NitzSignal;
import com.android.internal.telephony.NitzStateMachine;
import com.android.internal.telephony.nitz.NitzStateMachineImpl;
import com.android.internal.telephony.nitz.TimeZoneLookupHelper;
import java.util.Objects;

@VisibleForTesting
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TimeZoneSuggesterImpl implements NitzStateMachineImpl.TimeZoneSuggester {
    private final NitzStateMachine.DeviceState mDeviceState;
    private final TimeZoneLookupHelper mTimeZoneLookupHelper;

    @VisibleForTesting
    public TimeZoneSuggesterImpl(@NonNull NitzStateMachine.DeviceState deviceState, @NonNull TimeZoneLookupHelper timeZoneLookupHelper) {
        Objects.requireNonNull(deviceState);
        this.mDeviceState = deviceState;
        Objects.requireNonNull(timeZoneLookupHelper);
        this.mTimeZoneLookupHelper = timeZoneLookupHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0046  */
    @Override // com.android.internal.telephony.nitz.NitzStateMachineImpl.TimeZoneSuggester
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.timezonedetector.TelephonyTimeZoneSuggestion getTimeZoneSuggestion(int r5, @androidx.annotation.Nullable java.lang.String r6, @androidx.annotation.Nullable com.android.internal.telephony.NitzSignal r7) {
        /*
            r4 = this;
            if (r7 == 0) goto L43
            com.android.internal.telephony.NitzData r0 = r7.getNitzData()     // Catch: java.lang.RuntimeException -> L41
            java.util.TimeZone r1 = r0.getEmulatorHostTimeZone()     // Catch: java.lang.RuntimeException -> L41
            if (r1 == 0) goto L43
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r1 = new android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder     // Catch: java.lang.RuntimeException -> L41
            r1.<init>(r5)     // Catch: java.lang.RuntimeException -> L41
            java.util.TimeZone r2 = r0.getEmulatorHostTimeZone()     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r2 = r2.getID()     // Catch: java.lang.RuntimeException -> L41
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r1 = r1.setZoneId(r2)     // Catch: java.lang.RuntimeException -> L41
            r2 = 4
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r1 = r1.setMatchType(r2)     // Catch: java.lang.RuntimeException -> L41
            r2 = 1
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r1 = r1.setQuality(r2)     // Catch: java.lang.RuntimeException -> L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L41
            r2.<init>()     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r3 = "Emulator time zone override: "
            r2.append(r3)     // Catch: java.lang.RuntimeException -> L41
            r2.append(r0)     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r0 = r2.toString()     // Catch: java.lang.RuntimeException -> L41
            android.app.timezonedetector.TelephonyTimeZoneSuggestion$Builder r0 = r1.addDebugInfo(r0)     // Catch: java.lang.RuntimeException -> L41
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = r0.build()     // Catch: java.lang.RuntimeException -> L41
            goto L44
        L41:
            r4 = move-exception
            goto L9a
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L47
            goto L96
        L47:
            if (r6 != 0) goto L6d
            if (r7 != 0) goto L52
            java.lang.String r4 = "getTimeZoneSuggestion: nitzSignal=null, countryIsoCode=null"
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = android.app.timezonedetector.TelephonyTimeZoneSuggestion.createEmptySuggestion(r5, r4)     // Catch: java.lang.RuntimeException -> L41
            goto L96
        L52:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L41
            r4.<init>()     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r0 = "getTimeZoneSuggestion: nitzSignal="
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L41
            r4.append(r7)     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r0 = ", countryIsoCode=null"
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L41
            java.lang.String r4 = r4.toString()     // Catch: java.lang.RuntimeException -> L41
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = android.app.timezonedetector.TelephonyTimeZoneSuggestion.createEmptySuggestion(r5, r4)     // Catch: java.lang.RuntimeException -> L41
            goto L96
        L6d:
            if (r7 != 0) goto L87
            boolean r0 = r6.isEmpty()     // Catch: java.lang.RuntimeException -> L41
            if (r0 == 0) goto L7c
            java.lang.String r4 = "getTimeZoneSuggestion: nitzSignal=null, countryIsoCode=\"\""
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = android.app.timezonedetector.TelephonyTimeZoneSuggestion.createEmptySuggestion(r5, r4)     // Catch: java.lang.RuntimeException -> L41
            goto L96
        L7c:
            com.android.internal.telephony.NitzStateMachine$DeviceState r0 = r4.mDeviceState     // Catch: java.lang.RuntimeException -> L41
            long r0 = r0.currentTimeMillis()     // Catch: java.lang.RuntimeException -> L41
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = r4.findTimeZoneFromNetworkCountryCode(r5, r6, r0)     // Catch: java.lang.RuntimeException -> L41
            goto L96
        L87:
            boolean r0 = r6.isEmpty()     // Catch: java.lang.RuntimeException -> L41
            if (r0 == 0) goto L92
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = r4.findTimeZoneForTestNetwork(r5, r7)     // Catch: java.lang.RuntimeException -> L41
            goto L96
        L92:
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r0 = r4.findTimeZoneFromCountryAndNitz(r5, r6, r7)     // Catch: java.lang.RuntimeException -> L41
        L96:
            java.util.Objects.requireNonNull(r0)     // Catch: java.lang.RuntimeException -> L41
            return r0
        L9a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "getTimeZoneSuggestion: Error during lookup:  countryIsoCode="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ", nitzSignal="
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = ", e="
            r0.append(r6)
            java.lang.String r6 = r4.getMessage()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            android.app.timezonedetector.TelephonyTimeZoneSuggestion r5 = android.app.timezonedetector.TelephonyTimeZoneSuggestion.createEmptySuggestion(r5, r6)
            java.lang.String r7 = "NitzStateMachineImpl"
            com.android.telephony.Rlog.w(r7, r6, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.nitz.TimeZoneSuggesterImpl.getTimeZoneSuggestion(int, java.lang.String, com.android.internal.telephony.NitzSignal):android.app.timezonedetector.TelephonyTimeZoneSuggestion");
    }

    @NonNull
    private TelephonyTimeZoneSuggestion findTimeZoneForTestNetwork(int i, @NonNull NitzSignal nitzSignal) {
        Objects.requireNonNull(nitzSignal);
        NitzData nitzData = nitzSignal.getNitzData();
        Objects.requireNonNull(nitzData);
        TelephonyTimeZoneSuggestion.Builder builder = new TelephonyTimeZoneSuggestion.Builder(i);
        builder.addDebugInfo("findTimeZoneForTestNetwork: nitzSignal=" + nitzSignal);
        CountryTimeZones.OffsetResult lookupByNitz = this.mTimeZoneLookupHelper.lookupByNitz(nitzData);
        if (lookupByNitz == null) {
            builder.addDebugInfo("findTimeZoneForTestNetwork: No zone found");
        } else {
            builder.setZoneId(lookupByNitz.getTimeZone().getID());
            builder.setMatchType(5);
            builder.setQuality(lookupByNitz.isOnlyMatch() ? 1 : 2);
            builder.addDebugInfo("findTimeZoneForTestNetwork: lookupResult=" + lookupByNitz);
        }
        return builder.build();
    }

    @NonNull
    private TelephonyTimeZoneSuggestion findTimeZoneFromCountryAndNitz(int i, @NonNull String str, @NonNull NitzSignal nitzSignal) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(nitzSignal);
        TelephonyTimeZoneSuggestion.Builder builder = new TelephonyTimeZoneSuggestion.Builder(i);
        builder.addDebugInfo("findTimeZoneFromCountryAndNitz: countryIsoCode=" + str + ", nitzSignal=" + nitzSignal);
        NitzData nitzData = nitzSignal.getNitzData();
        Objects.requireNonNull(nitzData);
        if (isNitzSignalOffsetInfoBogus(str, nitzData)) {
            builder.addDebugInfo("findTimeZoneFromCountryAndNitz: NITZ signal looks bogus");
            return builder.build();
        }
        CountryTimeZones.OffsetResult lookupByNitzCountry = this.mTimeZoneLookupHelper.lookupByNitzCountry(nitzData, str);
        if (lookupByNitzCountry != null) {
            builder.setZoneId(lookupByNitzCountry.getTimeZone().getID());
            builder.setMatchType(3);
            builder.setQuality(lookupByNitzCountry.isOnlyMatch() ? 1 : 2);
            builder.addDebugInfo("findTimeZoneFromCountryAndNitz: lookupResult=" + lookupByNitzCountry);
            return builder.build();
        }
        TimeZoneLookupHelper.CountryResult lookupByCountry = this.mTimeZoneLookupHelper.lookupByCountry(str, nitzData.getCurrentTimeInMillis());
        if (lookupByCountry == null) {
            builder.addDebugInfo("findTimeZoneFromCountryAndNitz: lookupByCountry() country not recognized");
            return builder.build();
        }
        int i2 = lookupByCountry.quality;
        if (i2 == 1 || i2 == 2) {
            builder.setZoneId(lookupByCountry.zoneId);
            builder.setMatchType(2);
            builder.setQuality(1);
            builder.addDebugInfo("findTimeZoneFromCountryAndNitz: high quality country-only suggestion: countryResult=" + lookupByCountry);
            return builder.build();
        }
        builder.addDebugInfo("findTimeZoneFromCountryAndNitz: country-only suggestion quality not high enough. countryResult=" + lookupByCountry);
        return builder.build();
    }

    @NonNull
    private TelephonyTimeZoneSuggestion findTimeZoneFromNetworkCountryCode(int i, @NonNull String str, long j) {
        Objects.requireNonNull(str);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("countryIsoCode must not be empty");
        }
        TelephonyTimeZoneSuggestion.Builder builder = new TelephonyTimeZoneSuggestion.Builder(i);
        builder.addDebugInfo("findTimeZoneFromNetworkCountryCode: whenMillis=" + j + ", countryIsoCode=" + str);
        TimeZoneLookupHelper.CountryResult lookupByCountry = this.mTimeZoneLookupHelper.lookupByCountry(str, j);
        if (lookupByCountry != null) {
            builder.setZoneId(lookupByCountry.zoneId);
            int i2 = 2;
            builder.setMatchType(2);
            int i3 = lookupByCountry.quality;
            int i4 = 1;
            if (i3 != 1 && i3 != 2) {
                i4 = 3;
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalArgumentException("lookupResult.quality not recognized: countryIsoCode=" + str + ", whenMillis=" + j + ", lookupResult=" + lookupByCountry);
                    }
                }
                builder.setQuality(i2);
                builder.addDebugInfo("findTimeZoneFromNetworkCountryCode: lookupResult=" + lookupByCountry);
            }
            i2 = i4;
            builder.setQuality(i2);
            builder.addDebugInfo("findTimeZoneFromNetworkCountryCode: lookupResult=" + lookupByCountry);
        } else {
            builder.addDebugInfo("findTimeZoneFromNetworkCountryCode: Country not recognized?");
        }
        return builder.build();
    }

    private boolean isNitzSignalOffsetInfoBogus(String str, NitzData nitzData) {
        return (TextUtils.isEmpty(str) || nitzData.getLocalOffsetMillis() != 0 || countryUsesUtc(str, nitzData)) ? false : true;
    }

    private boolean countryUsesUtc(String str, NitzData nitzData) {
        return this.mTimeZoneLookupHelper.countryUsesUtc(str, nitzData.getCurrentTimeInMillis());
    }
}
