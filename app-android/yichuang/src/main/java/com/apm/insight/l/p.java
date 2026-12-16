package com.apm.insight.l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.apm.insight.k.f;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class p {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.apm.insight.l.p$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f734a;

        static {
            int[] iArr = new int[f.b.values().length];
            f734a = iArr;
            try {
                iArr[f.b.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f734a[f.b.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f734a[f.b.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f734a[f.b.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f734a[f.b.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f734a[f.b.MOBILE_5G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static String a(Context context) {
        return a(c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000a. Please report as an issue. */
    public static String a(f.b bVar) {
        String str;
        try {
            switch (AnonymousClass1.f734a[bVar.ordinal()]) {
                case 1:
                    str = CJPayBasicUtils.NETWORK_WIFI;
                    return str;
                case 2:
                    str = CJPayBasicUtils.NETWORK_2G;
                    return str;
                case 3:
                    str = CJPayBasicUtils.NETWORK_3G;
                    return str;
                case 4:
                    str = CJPayBasicUtils.NETWORK_4G;
                    return str;
                case 5:
                    str = CJPayBasicUtils.NETWORK_NONE;
                    return str;
                case 6:
                    str = CJPayBasicUtils.NETWORK_MOBILE;
                    return str;
                default:
                    return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager == null || (activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return activeNetworkInfo.isAvailable();
        } catch (Exception unused) {
            return false;
        }
    }

    private static f.b c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager == null) {
                return f.b.NONE;
            }
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite");
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return f.b.WIFI;
                }
                if (type != 0) {
                    return f.b.MOBILE;
                }
                int networkType = ((TelephonyManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")).getNetworkType();
                if (networkType != 3) {
                    if (networkType == 20) {
                        return f.b.MOBILE_5G;
                    }
                    if (networkType != 5 && networkType != 6) {
                        switch (networkType) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                switch (networkType) {
                                    case 12:
                                    case 14:
                                    case 15:
                                        break;
                                    case 13:
                                        return f.b.MOBILE_4G;
                                    default:
                                        return f.b.MOBILE;
                                }
                        }
                    }
                }
                return f.b.MOBILE_3G;
            }
            return f.b.NONE;
        } catch (Throwable unused) {
            return f.b.MOBILE;
        }
    }
}
