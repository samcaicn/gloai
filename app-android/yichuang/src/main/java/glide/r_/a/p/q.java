package glide.r_.a.p;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ControlCustomizeBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FloatCustomizeKeyBoardDataUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class q {
    public static q n;
    public static Object o = new Object();
    public String[] a = {"人像左上移", "人像上移", "人像右上移", "上一个背景", "人像左移", "人像开关", "人像右移", "下一个背景", "人像左下移", "人像下移", "人像右下移", "上一个场景组", "实景直播", "绿幕直播", "背景播放控制", "下一个场景组", "人像放大", "人像缩小", "背景音开关", "上一个前景图", "人像复位", "滚动飘屏开关", "前景图开关", "下一个前景图", "菜单开关", "镜头翻转", "隐藏机位", "滚动飘屏上移", "滚动飘屏下移", "前景图下移", "摄像投屏", "背景音量放大", "背景音量缩小", "前景图上移", "录屏投屏", "去到进场位置1", "去到位置2", "进场位置1保存", "位置2保存", "抠图抠绿", "抠图抠蓝", "对比模式", "保护区开关"};
    public String[] b = {"抠图抠绿", "抠图抠蓝"};
    public String[] c = {"对比模式"};
    public String[] d = {"保护区开关"};
    public int[] e = {R.drawable.sel_portrait_left_top_move, R.drawable.sel_portrait_top_move, R.drawable.sel_portrait_right_top_move, R.drawable.sel_prev_back, R.drawable.sel_portrait_left_move, R.drawable.sel_portrait_switch, R.drawable.sel_portrait_right_move, R.drawable.sel_next_back, R.drawable.sel_portrait_left_down_move, R.drawable.sel_portrait_down_move, R.drawable.sel_portrait_right_down_move, R.drawable.sel_prev_theme, R.drawable.sel_original_live, R.drawable.sel_green_live, R.drawable.sel_keyboard_bg_video_switch, R.drawable.sel_next_theme, R.drawable.sel_portrait_zoom_in, R.drawable.sel_portrait_zoom_out, R.drawable.sel_back_music_switch, R.drawable.sel_prev_prospect, R.drawable.sel_portrait_reset, R.drawable.sel_keyboard_marquee_switch, R.drawable.sel_prospect_switch, R.drawable.sel_next_prospect, R.drawable.sel_keyboard_menu, R.drawable.sel_keyboard_lens_reversal, R.drawable.sel_hidden_seats, R.drawable.sel_keyboard_marquee_top_move, R.drawable.sel_keyboard_marquee_dowm_move, R.drawable.sel_prospect_down_move, R.drawable.sel_camera_projection, R.drawable.sel_keyboard_bg_volume_up, R.drawable.sel_keyboard_bg_volume_down, R.drawable.sel_prospect_top_move, R.drawable.sel_screen_casting, R.drawable.sel_keyboard_to_position1, R.drawable.sel_keyboard_to_position2, R.drawable.sel_keyboard_position1_save, R.drawable.sel_keyboard_position2_save, R.drawable.sel_custom_kt_green, R.drawable.sel_custom_kt_blue, R.drawable.sel_custom_compare, R.drawable.sel_propect_area};

    /* renamed from: f, reason: collision with root package name */
    public int[] f381f = {R.drawable.sel_custom_kt_green, R.drawable.sel_custom_kt_blue};
    public int[] g = {R.drawable.sel_custom_compare};
    public int[] h = {R.drawable.sel_propect_area};
    public int[] i = {201, 205, 202, 108, 207, 212, 208, 109, 203, 206, 204, 106, 114, 113, 216, 107, 210, 211, 110, 104, 209, 217, 111, 105, 100, 101, 500, 218, 219, 103, 501, 220, 221, 102, 502, 214, 314, 213, 313, 113, 116, 233, 237};
    public int[] j = {113, 116};
    public int[] k = {233};
    public int[] l = {237};
    public int m = 24;

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<ControlCustomizeBean>> {
        public a(q qVar) {
        }
    }

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<ControlCustomizeBean>> {
        public b(q qVar) {
        }
    }

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<ControlCustomizeBean>> {
        public c(q qVar) {
        }
    }

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<ControlCustomizeBean>> {
        public d(q qVar) {
        }
    }

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<ControlCustomizeBean>> {
        public e(q qVar) {
        }
    }

    /* compiled from: FloatCustomizeKeyBoardDataUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<ControlCustomizeBean>> {
        public f(q qVar) {
        }
    }

    public static q h() {
        if (n == null) {
            synchronized (o) {
                if (n == null) {
                    n = new q();
                }
            }
        }
        return n;
    }

    public void a(List<ControlCustomizeBean> list) {
        ArrayList arrayList = new ArrayList();
        for (ControlCustomizeBean controlCustomizeBean : list) {
            if (TextUtils.isEmpty(controlCustomizeBean.getName())) {
                controlCustomizeBean.setRes(R.drawable.icon_customize_item_null);
                arrayList.add(controlCustomizeBean);
            } else {
                String name = controlCustomizeBean.getName();
                int i = 0;
                while (true) {
                    String[] strArr = this.a;
                    if (i < strArr.length) {
                        if (name.equals(strArr[i])) {
                            controlCustomizeBean.setRes(this.e[i]);
                            controlCustomizeBean.setFun(this.i[i]);
                        }
                        i++;
                    }
                }
            }
        }
        j(list, arrayList);
    }

    public List<ControlCustomizeBean> b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.length; i++) {
            ControlCustomizeBean controlCustomizeBean = new ControlCustomizeBean();
            controlCustomizeBean.setName(this.a[i]);
            controlCustomizeBean.setFun(this.i[i]);
            controlCustomizeBean.setRes(this.e[i]);
            arrayList.add(controlCustomizeBean);
        }
        return arrayList;
    }

    public List<ControlCustomizeBean> c(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = this.m * i; i2 < (i + 1) * this.m; i2++) {
            ControlCustomizeBean controlCustomizeBean = new ControlCustomizeBean();
            String[] strArr = this.a;
            if (i2 < strArr.length) {
                controlCustomizeBean.setName(strArr[i2]);
                controlCustomizeBean.setFun(this.i[i2]);
                controlCustomizeBean.setRes(this.e[i2]);
            }
            arrayList.add(controlCustomizeBean);
        }
        return arrayList;
    }

    public List<ControlCustomizeBean> d() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.b.length; i++) {
            ControlCustomizeBean controlCustomizeBean = new ControlCustomizeBean();
            controlCustomizeBean.setName(this.b[i]);
            controlCustomizeBean.setFun(this.j[i]);
            controlCustomizeBean.setRes(this.f381f[i]);
            arrayList.add(controlCustomizeBean);
        }
        return arrayList;
    }

    public List<ControlCustomizeBean> e() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.c.length; i++) {
            ControlCustomizeBean controlCustomizeBean = new ControlCustomizeBean();
            controlCustomizeBean.setName(this.c[i]);
            controlCustomizeBean.setFun(this.k[i]);
            controlCustomizeBean.setRes(this.g[i]);
            arrayList.add(controlCustomizeBean);
        }
        return arrayList;
    }

    public List<ControlCustomizeBean> f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.d.length; i++) {
            ControlCustomizeBean controlCustomizeBean = new ControlCustomizeBean();
            controlCustomizeBean.setName(this.d[i]);
            controlCustomizeBean.setFun(this.l[i]);
            controlCustomizeBean.setRes(this.h[i]);
            arrayList.add(controlCustomizeBean);
        }
        return arrayList;
    }

    public List<ControlCustomizeBean> g(List<ControlCustomizeBean> list) {
        ArrayList arrayList = new ArrayList();
        for (ControlCustomizeBean controlCustomizeBean : list) {
            if (TextUtils.isEmpty(controlCustomizeBean.getName())) {
                arrayList.add(controlCustomizeBean);
            }
        }
        return arrayList;
    }

    public void i() {
        String h = glide.w_.a.m.i.h("control_customize_keyboard_json_page_0");
        String h2 = glide.w_.a.m.i.h("control_customize_keyboard_json_page_1");
        if (TextUtils.isEmpty(h) || TextUtils.isEmpty(h2)) {
            return;
        }
        if (h.contains("跑马灯")) {
            h = h.replace("跑马灯", "滚动飘屏");
            glide.w_.a.m.i.m("control_customize_keyboard_json_page_0", h);
        }
        if (h2.contains("跑马灯")) {
            h2 = h2.replace("跑马灯", "滚动飘屏");
            glide.w_.a.m.i.m("control_customize_keyboard_json_page_1", h2);
        }
        if (TextUtils.isEmpty(glide.w_.a.m.i.h("control_customize_keyboard_json_page_save"))) {
            glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h + h2);
        }
        try {
            String h3 = glide.w_.a.m.i.h("control_customize_keyboard_json_page_save");
            Gson c2 = glide.w_.a.m.f.c();
            if (!h3.contains("抠图抠绿")) {
                List<ControlCustomizeBean> d2 = d();
                List<ControlCustomizeBean> list = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_1"), new a(this).getType());
                List<ControlCustomizeBean> g = g(list);
                if (g.size() >= 2) {
                    for (int i = 0; i < 2; i++) {
                        ControlCustomizeBean controlCustomizeBean = g.get(i);
                        int indexOf = list.indexOf(controlCustomizeBean);
                        list.remove(controlCustomizeBean);
                        if (indexOf >= 0) {
                            list.add(indexOf, d2.get(i));
                        }
                    }
                    glide.w_.a.m.i.m("control_customize_keyboard_json_page_1", c2.toJson(list));
                    h3 = h3 + "抠图抠绿";
                    glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3);
                } else {
                    List<ControlCustomizeBean> list2 = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_0"), new b(this).getType());
                    List<ControlCustomizeBean> g2 = g(list2);
                    if (g2.size() >= 2) {
                        for (int i2 = 0; i2 < 2; i2++) {
                            ControlCustomizeBean controlCustomizeBean2 = g2.get(i2);
                            int indexOf2 = list2.indexOf(controlCustomizeBean2);
                            list2.remove(controlCustomizeBean2);
                            if (indexOf2 >= 0) {
                                list2.add(indexOf2, d2.get(i2));
                            }
                        }
                        glide.w_.a.m.i.m("control_customize_keyboard_json_page_0", c2.toJson(list2));
                        h3 = h3 + "抠图抠绿";
                        glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3);
                    }
                }
            }
            if (!h3.contains("对比模式")) {
                List<ControlCustomizeBean> e2 = e();
                List<ControlCustomizeBean> list3 = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_1"), new c(this).getType());
                List<ControlCustomizeBean> g3 = g(list3);
                if (g3.size() >= 1) {
                    for (int i3 = 0; i3 < 1; i3++) {
                        ControlCustomizeBean controlCustomizeBean3 = g3.get(i3);
                        int indexOf3 = list3.indexOf(controlCustomizeBean3);
                        list3.remove(controlCustomizeBean3);
                        if (indexOf3 >= 0) {
                            list3.add(indexOf3, e2.get(i3));
                        }
                    }
                    glide.w_.a.m.i.m("control_customize_keyboard_json_page_1", c2.toJson(list3));
                    h3 = h3 + "对比模式";
                    glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3);
                } else {
                    List<ControlCustomizeBean> list4 = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_0"), new d(this).getType());
                    List<ControlCustomizeBean> g4 = g(list4);
                    if (g4.size() >= 1) {
                        for (int i4 = 0; i4 < 1; i4++) {
                            ControlCustomizeBean controlCustomizeBean4 = g4.get(i4);
                            int indexOf4 = list4.indexOf(controlCustomizeBean4);
                            list4.remove(controlCustomizeBean4);
                            if (indexOf4 >= 0) {
                                list4.add(indexOf4, e2.get(i4));
                            }
                        }
                        glide.w_.a.m.i.m("control_customize_keyboard_json_page_0", c2.toJson(list4));
                        h3 = h3 + "对比模式";
                        glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3);
                    }
                }
            }
            if (h3.contains("保护区开关")) {
                return;
            }
            List<ControlCustomizeBean> f2 = f();
            List<ControlCustomizeBean> list5 = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_1"), new e(this).getType());
            List<ControlCustomizeBean> g5 = g(list5);
            if (g5.size() >= 1) {
                for (int i5 = 0; i5 < 1; i5++) {
                    ControlCustomizeBean controlCustomizeBean5 = g5.get(i5);
                    int indexOf5 = list5.indexOf(controlCustomizeBean5);
                    list5.remove(controlCustomizeBean5);
                    if (indexOf5 >= 0) {
                        list5.add(indexOf5, f2.get(i5));
                    }
                }
                glide.w_.a.m.i.m("control_customize_keyboard_json_page_1", c2.toJson(list5));
                glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3 + "保护区开关");
                return;
            }
            List<ControlCustomizeBean> list6 = (List) c2.fromJson(glide.w_.a.m.i.h("control_customize_keyboard_json_page_0"), new f(this).getType());
            List<ControlCustomizeBean> g6 = g(list6);
            if (g6.size() >= 1) {
                for (int i6 = 0; i6 < 1; i6++) {
                    ControlCustomizeBean controlCustomizeBean6 = g6.get(i6);
                    int indexOf6 = list6.indexOf(controlCustomizeBean6);
                    list6.remove(controlCustomizeBean6);
                    if (indexOf6 >= 0) {
                        list6.add(indexOf6, f2.get(i6));
                    }
                }
                glide.w_.a.m.i.m("control_customize_keyboard_json_page_0", c2.toJson(list6));
                glide.w_.a.m.i.m("control_customize_keyboard_json_page_save", h3 + "保护区开关");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void j(List<ControlCustomizeBean> list, List<ControlCustomizeBean> list2) {
        int size = list.size() - 24;
        if (size > 0) {
            for (int i = size - 1; i >= 0; i--) {
                if (list2.size() > i) {
                    list.remove(list2.get(i));
                }
            }
        }
    }
}
