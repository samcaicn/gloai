package ca.da.da;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.UUID;

/* compiled from: Cdid.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static b<String> f406a = new a();

    /* compiled from: Cdid.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends b<String> {
        @Override // ca.da.da.b
        public String a(Object[] objArr) {
            SharedPreferences sharedPreferences = (SharedPreferences) ZeusTransformUtils.preCheckCast(objArr[0], SharedPreferences.class, "com.byted.broadcast.lite");
            String string = sharedPreferences.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String uuid = UUID.randomUUID().toString();
            ca.ca.ca.ca.a.a(sharedPreferences, "cdid", uuid);
            return uuid;
        }
    }
}
