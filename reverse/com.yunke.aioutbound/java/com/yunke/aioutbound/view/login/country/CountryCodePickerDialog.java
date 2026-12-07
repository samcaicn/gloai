package com.yunke.aioutbound.view.login.country;
public final class CountryCodePickerDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int e;
    public final String a;
    public final kotlin.jvm.functions.Function1 b;
    public final wn0 c;
    public java.util.List d;

    public CountryCodePickerDialog(android.content.Context p1, String p2, kotlin.jvm.functions.Function1 p3)
    {
        p1.getClass();
        p3.getClass();
        super(p1);
        super.a = p2;
        super.b = p3;
        super.c = new wn0(new j0(super, 27));
        super.d = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public final void c(boolean p4)
    {
        androidx.appcompat.widget.AppCompatTextView v0_1 = ((com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding) this.getMViewBinding());
        int v1 = 0;
        if (v0_1 != null) {
            androidx.appcompat.widget.AppCompatTextView v0_2 = v0_1.tvEmpty;
            if (v0_2 != null) {
                int v2;
                if (!p4) {
                    v2 = 8;
                } else {
                    v2 = 0;
                }
                v0_2.setVisibility(v2);
            }
        }
        androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding) this.getMViewBinding());
        if (v3_2 != null) {
            androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.recyclerView;
            if (v3_3 != null) {
                if (p4) {
                    v1 = 4;
                }
                v3_3.setVisibility(v1);
            }
        }
        return;
    }

    public final void initData()
    {
        android.view.Window v0_8;
        if (this.getMViewBinding() == null) {
            v0_8 = 0;
        } else {
            v0_8 = 1;
        }
        android.view.Window v0_4;
        String v2_2 = new StringBuilder("initData start, initialSelectedIso=");
        int v3_8 = this.a;
        v2_2.append(v3_8);
        v2_2.append(", mViewBinding=");
        v2_2.append(v0_8);
        com.yunke.lib_common.util.LogUtil.i("CountryCodePickerDialog", v2_2.toString());
        android.view.Window v0_3 = ((com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding) this.getMViewBinding());
        int v4_1 = 0;
        if (v0_3 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.recyclerView;
        }
        if (v0_4 != null) {
            v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            wn0 v5_2 = this.c;
            v0_4.setAdapter(v5_2);
            android.view.Window v0_6 = q40.f.p();
            this.d = v0_6;
            android.view.Window v0_7 = v0_6.size();
            StringBuilder v6_3 = ((un0) kotlin.collections.CollectionsKt.firstOrNull(this.d));
            if (v6_3 != null) {
                v4_1 = v6_3.a;
            }
            StringBuilder v6_5 = new StringBuilder("fullList loaded, size=");
            v6_5.append(v0_7);
            v6_5.append(", first=");
            v6_5.append(v4_1);
            com.yunke.lib_common.util.LogUtil.i("CountryCodePickerDialog", v6_5.toString());
            v5_2.d(this.d, v3_8);
            this.c(this.d.isEmpty());
            android.view.Window v0_15 = ((com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding) this.getMViewBinding());
            if (v0_15 != null) {
                android.view.Window v0_16 = v0_15.tvClose;
                if (v0_16 != null) {
                    v0_16.setOnClickListener(new i(this, 23));
                }
            }
            android.view.Window v0_18 = ((com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding) this.getMViewBinding());
            if (v0_18 != null) {
                android.view.Window v0_19 = v0_18.etSearch;
                if (v0_19 != null) {
                    v0_19.addTextChangedListener(new a9(this, 3));
                }
            }
            android.view.Window v0_20 = this.getWindow();
            if (v0_20 != null) {
                v0_20.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
                v0_20.setDimAmount(1053609165);
                v0_20.setGravity(80);
                v0_20.setSoftInputMode(16);
                android.view.WindowManager$LayoutParams v1_4 = v0_20.getAttributes();
                v1_4.width = -1;
                v1_4.height = ((int) (((float) this.getContext().getResources().getDisplayMetrics().heightPixels) * 1061997773));
                v0_20.setAttributes(v1_4);
            }
            com.yunke.lib_common.util.LogUtil.i("CountryCodePickerDialog", "initData done");
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.e("CountryCodePickerDialog", "recyclerView is null! ViewBinding inflate failed");
            return;
        }
    }
}
