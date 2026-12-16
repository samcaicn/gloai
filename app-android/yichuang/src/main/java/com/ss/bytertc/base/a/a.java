package com.ss.bytertc.base.a;

import android.content.Context;
import android.content.Intent;
import com.ss.bytertc.base.a.b;
import com.ss.bytertc.engine.utils.c;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NetworkConnectChangeReceiver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends PluginBroadcastReceiver {
    private b.a a;
    private InterfaceC0041a b;

    /* compiled from: NetworkConnectChangeReceiver.java */
    /* renamed from: com.ss.bytertc.base.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0041a {
        void call(int i);
    }

    public a(InterfaceC0041a interfaceC0041a) {
        InterfaceC0041a interfaceC0041a2 = (InterfaceC0041a) ZeusTransformUtils.wrapperContextForParams(interfaceC0041a, InterfaceC0041a.class, "com.byted.broadcast.lite");
        this.a = b.a.NONE;
        this.b = interfaceC0041a2;
    }

    public void onReceive(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || "android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction()) || "android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
            b.a a = b.a(context2);
            c.a("NetworkConnectChangeReceiver", "this: " + hashCode() + " before: " + this.a + " now: " + a);
            if (this.a == b.a.NONE || a != b.a.UNKNOWN) {
                if (this.a != a) {
                    int a2 = a(a);
                    InterfaceC0041a interfaceC0041a = this.b;
                    if (interfaceC0041a != null) {
                        interfaceC0041a.call(a2);
                    }
                }
                this.a = a;
            }
        }
    }

    private int a(b.a aVar) {
        if (aVar.a()) {
            return getType(aVar);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NetworkConnectChangeReceiver.java */
    /* renamed from: com.ss.bytertc.base.a.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.a.values().length];
            a = iArr;
            try {
                iArr[b.a.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.a.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.a.MOBILE_2G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.a.MOBILE_3G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.a.MOBILE_4G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.a.MOBILE_5G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private int getType(b.a aVar) {
        switch (AnonymousClass1.a[aVar.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return -1;
        }
    }
}
