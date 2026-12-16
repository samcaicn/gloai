package com.android.internal.telephony.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.net.module.annotation.NonNull;
import com.android.net.module.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ConnectivitySettingsUtils {
    public static final String PRIVATE_DNS_DEFAULT_MODE = "private_dns_default_mode";
    public static final String PRIVATE_DNS_MODE = "private_dns_mode";
    public static final int PRIVATE_DNS_MODE_OFF = 1;
    public static final String PRIVATE_DNS_MODE_OFF_STRING = "off";
    public static final int PRIVATE_DNS_MODE_OPPORTUNISTIC = 2;
    public static final String PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING = "opportunistic";
    public static final int PRIVATE_DNS_MODE_PROVIDER_HOSTNAME = 3;
    public static final String PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING = "hostname";
    public static final String PRIVATE_DNS_SPECIFIER = "private_dns_specifier";

    public static String getPrivateDnsModeAsString(int i) {
        if (i == 1) {
            return PRIVATE_DNS_MODE_OFF_STRING;
        }
        if (i == 2) {
            return PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING;
        }
        if (i == 3) {
            return PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING;
        }
        throw new IllegalArgumentException("Invalid private dns mode: " + i);
    }

    private static int getPrivateDnsModeAsInt(String str) {
        char c;
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        int hashCode = str.hashCode();
        if (hashCode == -539229175) {
            if (str.equals(PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != -299803597) {
            if (hashCode == 109935 && str.equals(PRIVATE_DNS_MODE_OFF_STRING)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            return c != 1 ? 2 : 3;
        }
        return 1;
    }

    public static int getPrivateDnsMode(@NonNull Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        String string = Settings.Global.getString(contentResolver, PRIVATE_DNS_MODE);
        if (TextUtils.isEmpty(string)) {
            string = Settings.Global.getString(contentResolver, PRIVATE_DNS_DEFAULT_MODE);
        }
        return getPrivateDnsModeAsInt(string);
    }

    public static void setPrivateDnsMode(@NonNull Context context, int i) {
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException("Invalid private dns mode: " + i);
        }
        Settings.Global.putString(context.getContentResolver(), PRIVATE_DNS_MODE, getPrivateDnsModeAsString(i));
    }

    @Nullable
    public static String getPrivateDnsHostname(@NonNull Context context) {
        return Settings.Global.getString(context.getContentResolver(), PRIVATE_DNS_SPECIFIER);
    }

    public static void setPrivateDnsHostname(@NonNull Context context, @Nullable String str) {
        Settings.Global.putString(context.getContentResolver(), PRIVATE_DNS_SPECIFIER, str);
    }
}
