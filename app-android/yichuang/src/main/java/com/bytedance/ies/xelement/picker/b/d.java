package com.bytedance.ies.xelement.picker.b;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.e.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: TimePickerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends a<d> {
    private com.bytedance.ies.xelement.picker.c.c a;
    private String b;
    private String c;
    private String d;
    private String e;

    public d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = ":";
        com.bytedance.ies.xelement.picker.c.c cVar = new com.bytedance.ies.xelement.picker.c.c();
        this.a = cVar;
        cVar.f = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xelement.picker.b.a
    com.bytedance.ies.xelement.picker.c.a a() {
        return this.a;
    }

    public d a(j jVar) {
        this.a.D = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public d b(String str) {
        if ("hour".equals(str)) {
            this.a.G = new boolean[]{true, false, false};
        } else if ("minute".equals(str)) {
            this.a.G = new boolean[]{true, true, false};
        } else if ("second".equals(str)) {
            this.a.G = new boolean[]{true, true, true};
        } else {
            this.a.G = new boolean[]{true, true, false};
        }
        return this;
    }

    private String c() {
        boolean[] zArr = this.a.G;
        if (zArr == null || zArr.length != 3) {
            return "HH" + this.b + "mm";
        }
        boolean z = zArr[0];
        boolean z2 = zArr[1];
        boolean z3 = zArr[2];
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("HH");
            if (z2 || z3) {
                sb.append(this.b);
            }
        }
        if (z2) {
            sb.append("mm");
            if (z3) {
                sb.append(this.b);
            }
        }
        if (z3) {
            sb.append("ss");
        }
        return sb.toString();
    }

    public d c(String str) {
        if (str == null) {
            this.b = ":";
        } else {
            this.b = str;
        }
        return this;
    }

    public d d(String str) {
        this.c = str;
        return this;
    }

    public d a(String str, String str2) {
        this.d = str;
        this.e = str2;
        return this;
    }

    public d a(LocalizeAdapter localizeAdapter) {
        this.a.X = (LocalizeAdapter) ZeusTransformUtils.wrapperContextForParams(localizeAdapter, LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public com.bytedance.ies.xelement.picker.view.d b() {
        SimpleDateFormat simpleDateFormat;
        this.a.Y = this.b;
        try {
            simpleDateFormat = new SimpleDateFormat(c(), Locale.getDefault());
        } catch (Exception unused) {
            String str = this.d;
            if (str != null) {
                this.d = str.replace(this.b, ":");
            }
            String str2 = this.e;
            if (str2 != null) {
                this.e = str2.replace(this.b, ":");
            }
            String str3 = this.c;
            if (str3 != null) {
                this.c = str3.replace(this.b, ":");
            }
            this.b = ":";
            simpleDateFormat = new SimpleDateFormat(c(), Locale.getDefault());
        }
        String str4 = this.d;
        if (str4 != null) {
            try {
                Date parse = simpleDateFormat.parse(str4);
                this.a.I = Calendar.getInstance();
                this.a.I.setTime(parse);
            } catch (ParseException unused2) {
            }
        }
        if (this.a.I == null) {
            this.a.I = Calendar.getInstance();
            this.a.I.set(2000, 0, 1, 0, 0, 0);
        }
        String str5 = this.e;
        if (str5 != null) {
            try {
                Date parse2 = simpleDateFormat.parse(str5);
                this.a.J = Calendar.getInstance();
                this.a.J.setTimeInMillis(parse2.getTime());
            } catch (ParseException unused3) {
            }
        }
        if (this.a.J == null) {
            this.a.J = Calendar.getInstance();
            this.a.J.set(2000, 0, 1, 23, 59, 59);
        }
        String str6 = this.c;
        if (str6 != null) {
            try {
                Date parse3 = simpleDateFormat.parse(str6);
                this.a.H = Calendar.getInstance();
                this.a.H.setTime(parse3);
            } catch (ParseException unused4) {
            }
        }
        if (this.a.H == null) {
            this.a.H = Calendar.getInstance();
        }
        return new com.bytedance.ies.xelement.picker.view.d(this.a);
    }
}
