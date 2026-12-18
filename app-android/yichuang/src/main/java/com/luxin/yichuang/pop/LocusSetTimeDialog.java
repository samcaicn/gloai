package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LocusTimeSelAdapter;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.zb.ZbSettingConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusSetTimeDialog extends Dialog implements View.OnClickListener {
    public EditText a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;

    /* renamed from: f, reason: collision with root package name */
    public RadioGroup f56f;
    public View.OnClickListener g;
    public int h;
    public List<String> i;
    public LinearLayoutManager j;
    public TemplateEntity k;
    public ZbSettingConfig l;
    public boolean m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            int height;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (height = recyclerView.getHeight()) == 0) {
                return;
            }
            int i2 = height / 2;
            glide.w_.a.m.a.b("aaae", "centerPosition:" + LocusSetTimeDialog.this.h);
            if (LocusSetTimeDialog.this.j.findViewByPosition(LocusSetTimeDialog.this.h) != null) {
                float bottom = r0.getBottom() - (r0.getHeight() / 2.0f);
                float f2 = i2;
                int abs = (int) Math.abs(f2 - bottom);
                if (bottom > f2) {
                    recyclerView.scrollBy(0, abs);
                } else {
                    recyclerView.scrollBy(0, -abs);
                }
                glide.w_.a.m.a.b("aaae", "centerY:" + i2);
                glide.w_.a.m.a.b("aaae", "childCenterY:" + bottom);
                glide.w_.a.m.a.b("aaae", "distance:" + abs);
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            int height = recyclerView.getHeight();
            if (height == 0) {
                return;
            }
            int i3 = height / 2;
            int findFirstVisibleItemPosition = LocusSetTimeDialog.this.j.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = LocusSetTimeDialog.this.j.findLastVisibleItemPosition();
            glide.w_.a.m.a.b("aaac", "firstItemPosition:" + findFirstVisibleItemPosition);
            glide.w_.a.m.a.b("aaac", "lastItemPosition:" + findLastVisibleItemPosition);
            int i4 = (findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
            glide.w_.a.m.a.b("aaac", "childCount:" + i4);
            LocusSetTimeDialog.this.h = (i4 / 2) + findFirstVisibleItemPosition;
            glide.w_.a.m.a.b("aaac", "centerPosition:" + LocusSetTimeDialog.this.h);
            for (int i5 = 0; i5 < i4; i5++) {
                View findViewByPosition = LocusSetTimeDialog.this.j.findViewByPosition(findFirstVisibleItemPosition + i5);
                if (findViewByPosition != null) {
                    TextView textView = (TextView) findViewByPosition.findViewById(R.id.tv_time_num);
                    TextView textView2 = (TextView) findViewByPosition.findViewById(R.id.tv_time_s);
                    textView.setTextColor(Color.parseColor("#969696"));
                    textView2.setTextColor(Color.parseColor("#969696"));
                    float f2 = i3;
                    float abs = (1.0f - (Math.abs(f2 - (findViewByPosition.getBottom() - (findViewByPosition.getHeight() / 2.0f))) / f2)) + 0.4f;
                    findViewByPosition.setScaleY(abs);
                    findViewByPosition.setScaleX(abs);
                }
            }
            View findViewByPosition2 = LocusSetTimeDialog.this.j.findViewByPosition(LocusSetTimeDialog.this.h);
            if (findViewByPosition2 != null) {
                TextView textView3 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_num);
                TextView textView4 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_s);
                textView3.setTextColor(Color.parseColor("#000000"));
                textView4.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RadioGroup.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_zt_loop_order /* 2131363782 */:
                        if (LocusSetTimeDialog.this.k != null) {
                            LocusSetTimeDialog.this.k.setLoopType(0);
                        }
                        if (LocusSetTimeDialog.this.l != null) {
                            LocusSetTimeDialog.this.l.setBgLoopType(0);
                            return;
                        }
                        return;
                    case R.id.rb_zt_loop_random /* 2131363783 */:
                        if (LocusSetTimeDialog.this.k != null) {
                            LocusSetTimeDialog.this.k.setLoopType(1);
                        }
                        if (LocusSetTimeDialog.this.l != null) {
                            LocusSetTimeDialog.this.l.setBgLoopType(1);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocusSetTimeDialog.this.e.scrollBy(0, 0);
            View findViewByPosition = LocusSetTimeDialog.this.j.findViewByPosition(LocusSetTimeDialog.this.j.findFirstVisibleItemPosition() + 1);
            if (findViewByPosition != null) {
                LocusSetTimeDialog.this.e.scrollBy(0, findViewByPosition.getHeight() * (this.a - 2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements InputFilter {
        public d() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            String obj = spanned.toString();
            if (!obj.contains(".")) {
                if (obj.length() > 2) {
                    return "";
                }
                return null;
            }
            int indexOf = obj.indexOf(".");
            if (!LocusSetTimeDialog.this.m) {
                if (i4 - indexOf == 3) {
                    return "";
                }
                return null;
            }
            int i5 = i4 - indexOf;
            if ((i5 == 1 && TextUtils.equals("0", charSequence)) || i5 == 2) {
                return "";
            }
            return null;
        }
    }

    public LocusSetTimeDialog(@NonNull Context context) {
        this(context, R.style.Dialog);
    }

    public LocusSetTimeDialog(@NonNull Context context, int i) {
        super(context, i);
        this.i = new ArrayList();
        this.m = true;
    }

    public void g(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    public void h(int i) {
        this.i.clear();
        if (i == 0) {
            this.i.add("");
            this.i.add("");
            this.i.add("0.1");
            this.i.add("0.2");
            this.i.add("0.3");
            this.i.add("0.4");
            this.i.add("0.5");
            this.i.add("0.6");
            this.i.add("0.7");
            this.i.add("0.8");
            this.i.add("0.9");
            this.i.add("1");
            this.i.add("2");
            this.i.add("3");
            this.i.add("4");
            this.i.add("5");
            this.i.add("6");
            this.i.add("7");
            this.i.add("8");
            this.i.add("9");
            this.i.add("10");
            this.i.add("12");
            this.i.add("15");
            this.i.add("20");
            this.i.add("25");
            this.i.add("30");
            this.i.add("");
            this.i.add("");
            return;
        }
        if (i == 1) {
            this.i.add("");
            this.i.add("");
            this.i.add("1");
            this.i.add("2");
            this.i.add("3");
            this.i.add("4");
            this.i.add("5");
            this.i.add("8");
            this.i.add("10");
            this.i.add("15");
            this.i.add("20");
            this.i.add("25");
            this.i.add("30");
            this.i.add("");
            this.i.add("");
            return;
        }
        if (i == 2) {
            this.i.add("");
            this.i.add("");
            this.i.add("按素材时长");
            this.i.add("3");
            this.i.add("4");
            this.i.add("5");
            this.i.add("6");
            this.i.add("7");
            this.i.add("8");
            this.i.add("9");
            this.i.add("10");
            this.i.add("12");
            this.i.add("15");
            this.i.add("20");
            this.i.add("25");
            this.i.add("30");
            this.i.add("");
            this.i.add("");
            return;
        }
        if (i != 3) {
            if (i == 4) {
                this.i.add("");
                this.i.add("");
                this.i.add("0.4");
                this.i.add("0.5");
                this.i.add("0.6");
                this.i.add("0.7");
                this.i.add("0.8");
                this.i.add("0.9");
                this.i.add("1");
                this.i.add("2");
                this.i.add("3");
                this.i.add("4");
                this.i.add("5");
                this.i.add("6");
                this.i.add("7");
                this.i.add("8");
                this.i.add("9");
                this.i.add("10");
                this.i.add("12");
                this.i.add("15");
                this.i.add("20");
                this.i.add("25");
                this.i.add("30");
                this.i.add("");
                this.i.add("");
                return;
            }
            return;
        }
        this.i.add("");
        this.i.add("");
        this.i.add("0");
        this.i.add("0.1");
        this.i.add("0.2");
        this.i.add("0.3");
        this.i.add("0.4");
        this.i.add("0.5");
        this.i.add("0.6");
        this.i.add("0.7");
        this.i.add("0.8");
        this.i.add("0.9");
        this.i.add("1");
        this.i.add("2");
        this.i.add("3");
        this.i.add("4");
        this.i.add("5");
        this.i.add("6");
        this.i.add("7");
        this.i.add("8");
        this.i.add("9");
        this.i.add("10");
        this.i.add("12");
        this.i.add("15");
        this.i.add("20");
        this.i.add("25");
        this.i.add("30");
        this.i.add("");
        this.i.add("");
    }

    public void i(String str) {
        this.a.setHint(str);
    }

    public void j() {
        this.a.setInputType(8194);
        this.a.setFilters(new InputFilter[]{new d()});
    }

    public void k(boolean z) {
        this.m = z;
    }

    public void l(TemplateEntity templateEntity) {
        this.k = templateEntity;
        this.f56f.setVisibility(0);
        if (templateEntity.getLoopType() == 0) {
            this.f56f.check(R.id.rb_zt_loop_order);
        } else {
            this.f56f.check(R.id.rb_zt_loop_random);
        }
    }

    public void m(String str) {
        int indexOf = this.i.indexOf(str);
        glide.w_.a.m.a.b("aaat", "time:" + str + ",index:" + indexOf);
        if (indexOf <= 1) {
            return;
        }
        this.e.post(new c(indexOf));
    }

    public void n(String str) {
        this.d.setText(str);
    }

    public void o(ZbSettingConfig zbSettingConfig) {
        this.l = zbSettingConfig;
        this.f56f.setVisibility(0);
        if (zbSettingConfig.getBgLoopType() == 0) {
            this.f56f.check(R.id.rb_zt_loop_order);
        } else {
            this.f56f.check(R.id.rb_zt_loop_random);
        }
    }

    @Override // android.view.View.OnClickListener
    @OnClick({2131364579, 2131364299})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131364299) {
            if (id != 2131364579) {
                return;
            }
            dismiss();
            return;
        }
        String obj = this.a.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            int size = this.i.size();
            int i = this.h;
            if (size > i) {
                obj = this.i.get(i);
            }
        }
        if (this.g != null) {
            view.setTag(obj);
            this.g.onClick(view);
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_locus_set_time, null);
        this.a = (EditText) inflate.findViewById(R.id.edit_time);
        this.b = (TextView) inflate.findViewById(2131364579);
        this.c = (TextView) inflate.findViewById(2131364299);
        this.d = (TextView) inflate.findViewById(2131365529);
        this.e = inflate.findViewById(R.id.recyclerView);
        RadioGroup radioGroup = (RadioGroup) inflate.findViewById(R.id.rg_zt_loop_mode);
        this.f56f = radioGroup;
        radioGroup.setVisibility(8);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = glide.w_.a.m.c.y() - glide.w_.a.m.c.i(60.0f);
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.j = linearLayoutManager;
        this.e.setLayoutManager(linearLayoutManager);
        this.e.addOnScrollListener(new a());
        this.e.setAdapter(new LocusTimeSelAdapter(this.i));
        this.f56f.setOnCheckedChangeListener(new b());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        j();
    }
}
