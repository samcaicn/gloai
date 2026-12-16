package e.b.a.i;

import android.content.Context;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* compiled from: LocaleLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f306e;

    public l(Context context) {
        super(true, true);
        this.f306e = context;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        h.c(jSONObject, "language", this.f306e.getResources().getConfiguration().locale.getLanguage());
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            rawOffset = 12;
        }
        jSONObject.put("timezone", rawOffset);
        h.c(jSONObject, "region", Locale.getDefault().getCountry());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        h.c(jSONObject, "tz_name", timeZone.getID());
        jSONObject.put("tz_offset", timeZone.getOffset(System.currentTimeMillis()) / PlatformPageAdapter.MIN_CLICK_INTERVAL);
        return true;
    }
}
