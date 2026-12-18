package com.bytedance.sdk.open.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a_;
import com.bytedance.sdk.open.aweme.f.h_;
import com.bytedance.sdk.open.b.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    public static String a = ".openauthorize.AwemeAuthorizedActivity";
    public static String b = ".share.SystemShareActivity";
    public static String c = ".openshare.ShareToContactsActivity";
    public static String d = ".openability.CommonAbilityActivity";
    public static String e = ".opensdk.OpenCameraActivity";
    private static final String[] f = {"com.ss.android.ugc.aweme.share.SystemShareActivity", "com.ss.android.ugc.aweme.opensdk.share.SystemShareActivity"};
    private final e g;
    private final Context h;
    private String i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Comparator<e> {
        a() {
        }

        public int a(e eVar, e eVar2) {
            return eVar.d - eVar2.d;
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(e eVar, e eVar2) {
            return a((e) ZeusTransformUtils.preCheckCast(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (e) ZeusTransformUtils.preCheckCast(eVar2, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.EnumC0095a.values().length];
            a = iArr;
            try {
                iArr[a.EnumC0095a.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.EnumC0095a.DOUYIN_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a.EnumC0095a.LITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.EnumC0095a.HOTSOON_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[a.EnumC0095a.DOUYIN_AND_LITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[a.EnumC0095a.DOUYIN_AND_HOTSOON.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[a.EnumC0095a.LITE_AND_HOTSOON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[a.EnumC0095a.SEARCH_ONLY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[a.EnumC0095a.SELECT_ONLY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[a.EnumC0095a.MAYA_ONLY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public f(Context context, e eVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = null;
        this.g = eVar;
        this.h = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static String a(int i) {
        StringBuilder sb;
        String str;
        if (i == 1) {
            sb = new StringBuilder();
            sb.append("com.ss.android.ugc.aweme");
            str = a;
        } else if (i == 2) {
            sb = new StringBuilder();
            sb.append("com.ss.android.ugc.aweme");
            str = b;
        } else if (i == 3) {
            sb = new StringBuilder();
            sb.append("com.ss.android.ugc.aweme");
            str = c;
        } else if (i == 4) {
            sb = new StringBuilder();
            sb.append("com.ss.android.ugc.aweme");
            str = e;
        } else {
            if (i != 5) {
                return "";
            }
            sb = new StringBuilder();
            sb.append("com.ss.android.ugc.aweme");
            str = d;
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ArrayList<f> a(Context context, a.EnumC0095a enumC0095a) {
        e a2;
        e a3;
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return new ArrayList<>();
        }
        if (enumC0095a == null) {
            enumC0095a = a.EnumC0095a.AUTO;
        }
        g a4 = g.a();
        ArrayList arrayList = new ArrayList();
        switch (b.a[enumC0095a.ordinal()]) {
            case 1:
                ArrayList arrayList2 = new ArrayList(a4.a);
                Collections.sort(arrayList2, new a());
                arrayList.addAll(arrayList2);
                break;
            case 2:
                a2 = g.a("douyin");
                arrayList.add(a2);
                break;
            case 3:
                a2 = g.a("douyinLite");
                arrayList.add(a2);
                break;
            case 4:
                a2 = g.a("dyhts");
                arrayList.add(a2);
                break;
            case 5:
                arrayList.add(g.a("douyin"));
                a2 = g.a("douyinLite");
                arrayList.add(a2);
                break;
            case 6:
                a3 = g.a("douyin");
                arrayList.add(a3);
                a2 = g.a("dyhts");
                arrayList.add(a2);
                break;
            case 7:
                a3 = g.a("douyinLite");
                arrayList.add(a3);
                a2 = g.a("dyhts");
                arrayList.add(a2);
                break;
            case 8:
                str = "douyinSearch";
                a2 = g.a(str);
                arrayList.add(a2);
                break;
            case 9:
                str = "douyinSelect";
                a2 = g.a(str);
                arrayList.add(a2);
                break;
            case 10:
                str = "douyinMaya";
                a2 = g.a(str);
                arrayList.add(a2);
                break;
        }
        ArrayList<f> arrayList3 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar != null) {
                arrayList3.add(new f(context2, eVar));
            }
        }
        return arrayList3;
    }

    private String d() {
        e eVar = this.g;
        if (eVar == null || TextUtils.isEmpty(eVar.f)) {
            return "aea615ab910015038f73c47e45d21466";
        }
        com.bytedance.sdk.open.aweme.f.d_.a("OpenCheckHelper", "use config signature=" + this.g.f);
        return this.g.f;
    }

    private boolean e() {
        return h.a(this.h, c(), d());
    }

    private boolean f() {
        if (!a()) {
            return false;
        }
        for (String str : f) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.ss.android.ugc.aweme.lite", str));
            ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(this.h.getPackageManager(), 65536);
            if (resolveActivityInfo != null && resolveActivityInfo.exported) {
                this.i = str;
                return true;
            }
        }
        return false;
    }

    public boolean a() {
        return com.bytedance.sdk.open.aweme.f.a_.a(this.h, this.g.e);
    }

    public boolean a(int i, int i2) {
        if (!b(i)) {
            return false;
        }
        int max = Math.max(i2, this.g.a(i).f);
        if (i == 1) {
            return com.bytedance.sdk.open.aweme.f.a_.a(this.h, c(), c(i), max) && e();
        }
        if (i != 2) {
            if (i != 3 && i != 4 && i != 5) {
                return false;
            }
        } else if (i2 == 10003 || i2 == 10007 || i2 == 10008) {
            boolean a2 = com.bytedance.sdk.open.aweme.f.a_.a(this.h, c(), c(i), this.g.a(i).f);
            return (i2 == 10003 && TextUtils.equals(b(), "douyinLite")) ? this.g.a(i).f == 1 ? f() : f() && a2 : com.bytedance.sdk.open.aweme.f.a_.a(this.h, c(), c(1), i2 + (-10000)) && a2;
        }
        return com.bytedance.sdk.open.aweme.f.a_.a(this.h, c(), c(i), max);
    }

    public String b() {
        return this.g.c;
    }

    public boolean b(int i) {
        e.a a2;
        e eVar = this.g;
        return eVar.a == 1 && (a2 = eVar.a(i)) != null && a2.a == 1;
    }

    public String c() {
        return this.g.e;
    }

    public String c(int i) {
        if (i == 2 && !TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        e.a a2 = this.g.a(i);
        return (a2 == null || TextUtils.isEmpty(a2.e)) ? a(i) : a2.e;
    }
}
