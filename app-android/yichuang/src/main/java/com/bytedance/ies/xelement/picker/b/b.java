package com.bytedance.ies.xelement.picker.b;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.e.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: DatePickerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends a<b> {
    private com.bytedance.ies.xelement.picker.c.c a;
    private String b;
    private String c;
    private String d;
    private String e;

    public b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = Constants.KEY_SEPARATOR;
        com.bytedance.ies.xelement.picker.c.c cVar = new com.bytedance.ies.xelement.picker.c.c();
        this.a = cVar;
        cVar.f = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xelement.picker.b.a
    com.bytedance.ies.xelement.picker.c.a a() {
        return this.a;
    }

    public b a(j jVar) {
        this.a.D = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public b b(String str) {
        if ("year".equals(str)) {
            this.a.F = new boolean[]{true, false, false};
        } else if ("month".equals(str)) {
            this.a.F = new boolean[]{true, true, false};
        } else if ("day".equals(str)) {
            this.a.F = new boolean[]{true, true, true};
        } else {
            this.a.G = new boolean[]{true, true, true};
        }
        return this;
    }

    private String c() {
        boolean[] zArr = this.a.F;
        if (zArr == null || zArr.length != 3) {
            return "yyyy" + this.b + "MM" + this.b + "dd";
        }
        boolean z = zArr[0];
        boolean z2 = zArr[1];
        boolean z3 = zArr[2];
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("yyyy");
            if (z2 || z3) {
                sb.append(this.b);
            }
        }
        if (z2) {
            sb.append("MM");
            if (z3) {
                sb.append(this.b);
            }
        }
        if (z3) {
            sb.append("dd");
        }
        return sb.toString();
    }

    public b c(String str) {
        if (str == null) {
            this.b = Constants.KEY_SEPARATOR;
        } else {
            this.b = str;
        }
        return this;
    }

    public b d(String str) {
        this.c = str;
        return this;
    }

    public b a(String str, String str2) {
        this.d = str;
        this.e = str2;
        return this;
    }

    public b a(LocalizeAdapter localizeAdapter) {
        this.a.X = (LocalizeAdapter) ZeusTransformUtils.wrapperContextForParams(localizeAdapter, LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public com.bytedance.ies.xelement.picker.view.b b() {
        SimpleDateFormat simpleDateFormat;
        this.a.Y = this.b;
        try {
            simpleDateFormat = new SimpleDateFormat(c(), Locale.getDefault());
        } catch (Exception unused) {
            String str = this.d;
            if (str != null) {
                this.d = str.replace(this.b, Constants.KEY_SEPARATOR);
            }
            String str2 = this.e;
            if (str2 != null) {
                this.e = str2.replace(this.b, Constants.KEY_SEPARATOR);
            }
            String str3 = this.c;
            if (str3 != null) {
                this.c = str3.replace(this.b, Constants.KEY_SEPARATOR);
            }
            this.b = Constants.KEY_SEPARATOR;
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
        String str5 = this.e;
        if (str5 != null) {
            try {
                Date parse2 = simpleDateFormat.parse(str5);
                this.a.J = Calendar.getInstance();
                this.a.J.setTime(parse2);
            } catch (ParseException unused3) {
            }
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
        return new com.bytedance.ies.xelement.picker.view.b(this.a);
    }
}
