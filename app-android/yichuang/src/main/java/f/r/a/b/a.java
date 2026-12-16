package f.r.a.b;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.bean.CourseRemarkBean;
import f.w.a.m.i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveConfigManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: LiveConfigManager.java */
    /* renamed from: f.r.a.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0172a extends TypeToken<ArrayList<CourseRemarkBean>> {
    }

    public static String a(String str) {
        String str2 = "";
        String i = i.i("course_remark", "");
        if (!TextUtils.isEmpty(i)) {
            for (CourseRemarkBean courseRemarkBean : (List) new Gson().fromJson(i, new C0172a().getType())) {
                if (TextUtils.equals(str, courseRemarkBean.getKey123())) {
                    str2 = courseRemarkBean.getRemark();
                }
            }
        }
        return str2;
    }
}
