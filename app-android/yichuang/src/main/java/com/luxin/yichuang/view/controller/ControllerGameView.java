package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GameSelAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.GameInfoBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.luxin.yichuang.view.MyTabView;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerGameView extends LinearLayout {
    public int a;
    public String b;
    public String c;
    public int d;
    public int e;

    @BindView(R.id.edit_ancient_user_name)
    public EditText edit_ancient_user_name;

    @BindView(R.id.edit_child_height_user_name)
    public EditText edit_child_height_user_name;

    /* renamed from: f, reason: collision with root package name */
    public String f209f;

    @BindView(R.id.fl_game_phone_top)
    public FrameLayout fl_game_phone_top;
    public String g;
    public String h;
    public String i;

    @BindView(R.id.iv_zk_sq)
    public ImageView ivZkSq;

    @BindView(R.id.iv_zk_sq2)
    public ImageView ivZkSq2;
    public GameSelAdapter j;
    public String k;
    public String l;

    @BindView(R.id.ll_ancient_child_height_bottom)
    public LinearLayout ll_ancient_child_height_bottom;

    @BindView(R.id.ll_center_ancient)
    public LinearLayout ll_center_ancient;

    @BindView(R.id.ll_center_child_height)
    public LinearLayout ll_center_child_height;

    @BindView(R.id.ll_delay_retire_bottom_input)
    public LinearLayout ll_delay_retire_bottom_input;

    @BindView(R.id.ll_game_delay_top)
    public LinearLayout ll_game_delay_top;

    @BindView(R.id.ll_game_phone)
    public LinearLayout ll_game_phone;

    @BindView(R.id.ll_game_phone_btnX)
    public LinearLayout ll_game_phone_btnX;

    @BindView(R.id.ll_game_sel)
    public LinearLayout ll_game_sel;

    @BindView(R.id.ll_phone_bottom_input)
    public LinearLayout ll_phone_bottom_input;

    @BindView(R.id.ll_phone_btn)
    public LinearLayout ll_phone_btn;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;

    @BindView(R.id.rb_sex_nan)
    public RadioButton rb_sex_nan;

    @BindView(R.id.rb_sex_nv)
    public RadioButton rb_sex_nv;

    @BindView(R.id.rg_sex)
    public RadioGroup rg_sex;

    @BindView(R.id.rl_tip)
    public RelativeLayout rl_tip;

    @BindView(R.id.rv_game_sel)
    public RecyclerView rv_game_sel;
    public String s;

    @BindView(R.id.scroll_hs_fx)
    public NestedScrollView scroll_hs_fx;

    @BindView(R.id.scroll_hs_fx2)
    public NestedScrollView scroll_hs_fx2;
    public String t;

    @BindView(R.id.tab_phone_btn)
    public MyTabView tab_phone_btn;

    @BindView(R.id.tab_sel_fx)
    public MyTabView tab_sel_fx;

    @BindView(R.id.tab_sel_fx2)
    public MyTabView tab_sel_fx2;

    @BindView(R.id.tab_sel_hs)
    public MyTabView tab_sel_hs;

    @BindView(R.id.tab_sel_hs2)
    public MyTabView tab_sel_hs2;

    @BindView(R.id.tab_sel_msg)
    public MyTabView tab_sel_msg;

    @BindView(R.id.tab_zbj_msg)
    public MyTabView tab_zbj_msg;

    @BindView(R.id.tv_close_game)
    public TextView tvCloseGame;

    @BindView(R.id.tv_ancient_title)
    public TextView tv_ancient_title;

    @BindView(R.id.tv_birth_date)
    public TextView tv_birth_date;

    @BindView(R.id.tv_fx)
    public TextView tv_fx;

    @BindView(R.id.tv_fx2)
    public TextView tv_fx2;

    @BindView(R.id.tv_game_child_height_title)
    public TextView tv_game_child_height_title;

    @BindView(R.id.tv_game_phone_confirm)
    public TextView tv_game_phone_confirm;

    @BindView(R.id.tv_game_phone_state)
    public TextView tv_game_phone_state;

    @BindView(R.id.tv_game_phone_title)
    public TextView tv_game_phone_title;

    @BindView(R.id.tv_hs)
    public TextView tv_hs;

    @BindView(R.id.tv_hs2)
    public TextView tv_hs2;

    @BindView(R.id.tv_phone)
    public TextView tv_phone;

    @BindView(2131365528)
    public TextView tv_tip_content;
    public String u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ControllerGameView.this.h('X' + String.valueOf(ControllerGameView.this.a) + "#_" + editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
                    case R.id.rb_sex_nan /* 2131363767 */:
                        ControllerGameView.this.rb_sex_nan.setTextColor(glide.w_.a.m.c.p(2131099838));
                        ControllerGameView.this.rb_sex_nv.setTextColor(glide.w_.a.m.c.p(2131099821));
                        ControllerGameView.this.u = "0";
                        return;
                    case R.id.rb_sex_nv /* 2131363768 */:
                        ControllerGameView.this.rb_sex_nan.setTextColor(glide.w_.a.m.c.p(2131099821));
                        ControllerGameView.this.rb_sex_nv.setTextColor(glide.w_.a.m.c.p(2131099838));
                        ControllerGameView.this.u = "1";
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            GameEntity gameEntity = (GameEntity) ControllerGameView.this.j.getItem(i);
            if (ControllerGameView.this.j.b() != gameEntity.getGameType()) {
                ControllerGameView.this.j.c(gameEntity.getGameType());
            } else {
                ControllerGameView.this.j.c(0);
            }
            ControllerGameView.this.h('W' + String.valueOf(ControllerGameView.this.j.b()));
        }
    }

    public ControllerGameView(@NonNull Context context) {
        this(context, null);
    }

    public final void e() {
        int i = this.e;
        if (i == 0) {
            this.tab_zbj_msg.setSel5(true);
            this.tab_sel_msg.setSel5(false);
            this.tab_sel_hs.setSel5(false);
            this.tab_sel_fx.setSel5(false);
            this.scroll_hs_fx.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.tab_zbj_msg.setSel5(false);
            this.tab_sel_msg.setSel5(true);
            this.tab_sel_hs.setSel5(false);
            this.tab_sel_fx.setSel5(false);
            this.scroll_hs_fx.setVisibility(8);
            return;
        }
        if (i == 2) {
            this.tab_zbj_msg.setSel5(false);
            this.tab_sel_msg.setSel5(false);
            this.tab_sel_hs.setSel5(true);
            this.tab_sel_fx.setSel5(false);
            this.scroll_hs_fx.setVisibility(0);
            this.tv_hs.setVisibility(0);
            this.tv_fx.setVisibility(8);
            this.ivZkSq2.setImageResource(R.drawable.icon_game_sq);
            return;
        }
        if (i != 3) {
            return;
        }
        this.tab_zbj_msg.setSel5(false);
        this.tab_sel_msg.setSel5(false);
        this.tab_sel_hs.setSel5(false);
        this.tab_sel_fx.setSel5(true);
        this.scroll_hs_fx.setVisibility(0);
        this.tv_hs.setVisibility(8);
        this.tv_fx.setVisibility(0);
        this.ivZkSq2.setImageResource(R.drawable.icon_game_sq);
    }

    public final void f() {
        glide.w_.a.m.a.b("aaat", "selGameType:" + this.a);
        this.tvCloseGame.setVisibility(0);
        switch (this.a) {
            case 0:
                this.tvCloseGame.setVisibility(8);
                this.ll_game_phone.setVisibility(8);
                this.ll_center_ancient.setVisibility(8);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(8);
                this.ll_game_sel.setVisibility(0);
                return;
            case 1:
            case 2:
                this.ll_game_phone.setVisibility(8);
                this.ll_center_ancient.setVisibility(0);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(0);
                this.tv_hs.setText(this.f209f);
                this.tv_fx.setText(this.g);
                return;
            case 3:
                this.b = "";
                this.tv_phone.setText("");
                this.ll_game_phone.setVisibility(0);
                this.ll_center_ancient.setVisibility(8);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(8);
                this.tv_game_phone_title.setText(this.k);
                this.tv_hs2.setText(this.h);
                this.tv_fx2.setText(this.i);
                this.tv_game_phone_state.setText("爸爸身高187+妈妈身高164（输入：187164）");
                this.fl_game_phone_top.setVisibility(0);
                this.tv_game_phone_state.setVisibility(0);
                this.ll_game_delay_top.setVisibility(8);
                this.tv_phone.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                this.ll_game_phone_btnX.setVisibility(8);
                this.ll_phone_bottom_input.setVisibility(0);
                this.ll_delay_retire_bottom_input.setVisibility(8);
                return;
            case 4:
                this.b = "";
                this.tv_phone.setText("");
                this.ll_game_phone.setVisibility(0);
                this.ll_center_ancient.setVisibility(8);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(8);
                this.tv_game_phone_title.setText(this.l);
                this.tv_hs2.setText(this.o);
                this.tv_fx2.setText(this.p);
                this.tv_phone.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
                this.ll_game_phone_btnX.setVisibility(8);
                this.tv_game_phone_state.setText("尾号后四位");
                this.fl_game_phone_top.setVisibility(0);
                this.tv_game_phone_state.setVisibility(0);
                this.ll_game_delay_top.setVisibility(8);
                this.ll_phone_bottom_input.setVisibility(0);
                this.ll_delay_retire_bottom_input.setVisibility(8);
                return;
            case 5:
                this.b = "";
                this.tv_phone.setText("");
                this.ll_game_phone.setVisibility(0);
                this.ll_center_ancient.setVisibility(8);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(8);
                this.tv_game_phone_title.setText(this.m);
                this.tv_hs2.setText(this.q);
                this.tv_fx2.setText(this.r);
                this.tv_phone.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
                this.ll_game_phone_btnX.setVisibility(8);
                this.tv_game_phone_state.setText("尾号后四位");
                this.fl_game_phone_top.setVisibility(0);
                this.tv_game_phone_state.setVisibility(0);
                this.ll_game_delay_top.setVisibility(8);
                this.ll_phone_bottom_input.setVisibility(0);
                this.ll_delay_retire_bottom_input.setVisibility(8);
                return;
            case 6:
                this.c = "";
                this.tv_birth_date.setText("");
                this.ll_game_phone.setVisibility(0);
                this.ll_center_ancient.setVisibility(8);
                this.ll_center_child_height.setVisibility(8);
                this.ll_ancient_child_height_bottom.setVisibility(8);
                this.tv_game_phone_title.setText(this.n);
                this.tv_hs2.setText(this.s);
                this.tv_fx2.setText(this.t);
                this.tv_phone.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
                this.fl_game_phone_top.setVisibility(8);
                this.tv_game_phone_state.setVisibility(8);
                this.ll_game_delay_top.setVisibility(0);
                this.ll_phone_bottom_input.setVisibility(8);
                this.ll_delay_retire_bottom_input.setVisibility(0);
                return;
            default:
                return;
        }
    }

    public final void g() {
        int i = this.d;
        if (i == 0) {
            this.tab_phone_btn.setSel5(true);
            this.tab_sel_hs2.setSel5(false);
            this.tab_sel_fx2.setSel5(false);
            this.ll_phone_btn.setVisibility(0);
            this.scroll_hs_fx2.setVisibility(8);
            this.ivZkSq.setImageResource(R.drawable.icon_game_sq);
            return;
        }
        if (i == 1) {
            this.tab_phone_btn.setSel5(false);
            this.tab_sel_hs2.setSel5(true);
            this.tab_sel_fx2.setSel5(false);
            this.ll_phone_btn.setVisibility(8);
            this.scroll_hs_fx2.setVisibility(0);
            this.tv_hs2.setVisibility(0);
            this.tv_fx2.setVisibility(8);
            this.ivZkSq.setImageResource(R.drawable.icon_game_sq);
            return;
        }
        if (i != 2) {
            return;
        }
        this.tab_phone_btn.setSel5(false);
        this.tab_sel_hs2.setSel5(false);
        this.tab_sel_fx2.setSel5(true);
        this.ll_phone_btn.setVisibility(8);
        this.scroll_hs_fx2.setVisibility(0);
        this.tv_hs2.setVisibility(8);
        this.tv_fx2.setVisibility(0);
        this.ivZkSq.setImageResource(R.drawable.icon_game_sq);
    }

    public final void h(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.fl_more_game, R.id.tab_phone_btn, R.id.tab_sel_hs2, R.id.tab_sel_fx2, R.id.fl_game_phone_del, R.id.tv_game_phone_btn1, R.id.tv_game_phone_btn2, R.id.tv_game_phone_btn3, R.id.tv_game_phone_btn4, R.id.tv_game_phone_btn5, R.id.tv_game_phone_btn6, R.id.tv_game_phone_btn7, R.id.tv_game_phone_btn8, R.id.tv_game_phone_btn9, R.id.tv_game_phone_btn0, R.id.ll_game_phone_btnX, R.id.tv_game_phone_confirm, R.id.tv_ancient_pt, R.id.tv_ancient_wh, R.id.tv_game_child_height_confirm, R.id.tab_zbj_msg, R.id.tab_sel_msg, R.id.tab_sel_hs, R.id.tab_sel_fx, R.id.tv_game_sel_confirm, R.id.tv_game_sel_cancel, R.id.tv_game_delay_btn0, R.id.fl_game_delay_del, R.id.ll_game_delay_confirm_nan, R.id.ll_game_delay_confirm_nv, R.id.tv_no_qx_affirm, R.id.iv_zk_sq, R.id.iv_zk_sq2, R.id.tv_ancient_user_name_clean, R.id.tv_close_game})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        int id = view.getId();
        switch (id) {
            case R.id.fl_game_delay_del /* 2131362191 */:
            case R.id.fl_game_phone_del /* 2131362192 */:
                int i = this.a;
                if (i == 6) {
                    String charSequence = this.tv_birth_date.getText().toString();
                    this.c = charSequence;
                    if (charSequence.length() > 0) {
                        String str = this.c;
                        this.c = str.substring(0, str.length() - 1);
                    }
                    this.tv_birth_date.setText(this.c);
                    return;
                }
                if (i == 3) {
                    String charSequence2 = this.tv_phone.getText().toString();
                    this.b = charSequence2;
                    if (charSequence2.length() > 0) {
                        String str2 = this.b;
                        this.b = str2.substring(0, str2.length() - 1);
                    }
                    this.tv_phone.setText(this.b);
                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                    return;
                }
                String charSequence3 = this.tv_phone.getText().toString();
                this.b = charSequence3;
                if (charSequence3.length() > 0) {
                    String str3 = this.b;
                    this.b = str3.substring(0, str3.length() - 1);
                }
                this.tv_phone.setText(this.b);
                h('X' + String.valueOf(this.a) + "#_" + this.b);
                return;
            default:
                switch (id) {
                    case R.id.fl_more_game /* 2131362216 */:
                        this.ll_game_sel.setVisibility(0);
                        return;
                    case R.id.ll_game_phone_btnX /* 2131363142 */:
                        if (this.b.length() >= 4) {
                            q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                            return;
                        }
                        String str4 = this.b + "X";
                        this.b = str4;
                        this.tv_phone.setText(str4);
                        h('X' + String.valueOf(this.a) + "#_" + this.b);
                        return;
                    case R.id.tab_phone_btn /* 2131364219 */:
                        this.d = 0;
                        g();
                        return;
                    case R.id.tab_zbj_msg /* 2131364239 */:
                        this.e = 0;
                        e();
                        return;
                    case R.id.tv_ancient_pt /* 2131364323 */:
                        String obj = this.edit_ancient_user_name.getText().toString();
                        if (TextUtils.isEmpty(obj)) {
                            q.a.a.c.c().l(new j("请输入穿越者姓名"));
                            return;
                        }
                        h("W1#_" + obj);
                        return;
                    case R.id.tv_close_game /* 2131364618 */:
                        h('W' + String.valueOf(0));
                        return;
                    case R.id.tv_game_child_height_confirm /* 2131364801 */:
                        String obj2 = this.edit_child_height_user_name.getText().toString();
                        if (TextUtils.isEmpty(obj2)) {
                            q.a.a.c.c().l(new j("请按提示的格式输入信息"));
                            return;
                        }
                        h("W3#_" + obj2);
                        return;
                    case R.id.tv_game_delay_btn0 /* 2131364804 */:
                        break;
                    case R.id.tv_no_qx_affirm /* 2131365080 */:
                        this.rl_tip.setVisibility(8);
                        return;
                    default:
                        switch (id) {
                            case R.id.iv_zk_sq /* 2131362914 */:
                                int i2 = this.d;
                                if (i2 == 0) {
                                    if (this.ll_phone_btn.getVisibility() == 0) {
                                        this.ll_phone_btn.setVisibility(8);
                                        this.ivZkSq.setImageResource(R.drawable.icon_game_zk);
                                        return;
                                    } else {
                                        if (this.ll_phone_btn.getVisibility() == 8) {
                                            this.ll_phone_btn.setVisibility(0);
                                            this.ivZkSq.setImageResource(R.drawable.icon_game_sq);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (i2 == 1 || i2 == 2) {
                                    if (this.scroll_hs_fx2.getVisibility() == 0) {
                                        this.scroll_hs_fx2.setVisibility(8);
                                        this.ivZkSq.setImageResource(R.drawable.icon_game_zk);
                                        return;
                                    } else {
                                        if (this.scroll_hs_fx2.getVisibility() == 8) {
                                            this.scroll_hs_fx2.setVisibility(0);
                                            this.ivZkSq.setImageResource(R.drawable.icon_game_sq);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            case R.id.iv_zk_sq2 /* 2131362915 */:
                                if (this.scroll_hs_fx.getVisibility() == 0) {
                                    this.scroll_hs_fx.setVisibility(8);
                                    this.ivZkSq2.setImageResource(R.drawable.icon_game_zk);
                                    return;
                                } else {
                                    if (this.scroll_hs_fx.getVisibility() == 8) {
                                        this.scroll_hs_fx.setVisibility(0);
                                        this.ivZkSq2.setImageResource(R.drawable.icon_game_sq);
                                        return;
                                    }
                                    return;
                                }
                            default:
                                switch (id) {
                                    case R.id.ll_game_delay_confirm_nan /* 2131363138 */:
                                    case R.id.ll_game_delay_confirm_nv /* 2131363139 */:
                                        if (this.a == 6) {
                                            if (TextUtils.isEmpty(this.c)) {
                                                q.a.a.c.c().l(new j("请输入年份加月份"));
                                                return;
                                            }
                                            if (this.c.length() < 4) {
                                                q.a.a.c.c().l(new j("请输入年份加月份"));
                                                return;
                                            }
                                            if (this.c.length() == 4) {
                                                String substring = this.c.substring(0, 2);
                                                String substring2 = this.c.substring(2, 4);
                                                if (TextUtils.equals("00", substring2)) {
                                                    q.a.a.c.c().l(new j("后两位月份不能为0"));
                                                    return;
                                                }
                                                glide.w_.a.m.a.b("aaat", "Integer.parseInt(str34):" + Integer.parseInt(substring2));
                                                if (Integer.parseInt(substring2) > 12) {
                                                    q.a.a.c.c().l(new j("后两位月份不能大于12"));
                                                    return;
                                                }
                                                if (view.getId() == 2131363138) {
                                                    h('W' + String.valueOf(this.a) + "#_" + substring + "#_" + substring2 + "#_0");
                                                    return;
                                                }
                                                h('W' + String.valueOf(this.a) + "#_" + substring + "#_" + substring2 + "#_1");
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        switch (id) {
                                            case R.id.tab_sel_fx /* 2131364222 */:
                                                this.e = 3;
                                                e();
                                                return;
                                            case R.id.tab_sel_fx2 /* 2131364223 */:
                                                this.d = 2;
                                                g();
                                                return;
                                            case R.id.tab_sel_hs /* 2131364224 */:
                                                this.e = 2;
                                                e();
                                                return;
                                            case R.id.tab_sel_hs2 /* 2131364225 */:
                                                this.d = 1;
                                                g();
                                                return;
                                            case R.id.tab_sel_msg /* 2131364226 */:
                                                this.e = 1;
                                                e();
                                                return;
                                            default:
                                                switch (id) {
                                                    case R.id.tv_ancient_user_name_clean /* 2131364326 */:
                                                        this.edit_ancient_user_name.setText("");
                                                        return;
                                                    case R.id.tv_ancient_wh /* 2131364327 */:
                                                        String obj3 = this.edit_ancient_user_name.getText().toString();
                                                        if (TextUtils.isEmpty(obj3)) {
                                                            q.a.a.c.c().l(new j("请输入穿越者姓名"));
                                                            return;
                                                        }
                                                        h("W2#_" + obj3);
                                                        return;
                                                    default:
                                                        switch (id) {
                                                            case R.id.tv_game_phone_btn0 /* 2131364808 */:
                                                                break;
                                                            case R.id.tv_game_phone_btn1 /* 2131364809 */:
                                                                int i3 = this.a;
                                                                if (i3 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str5 = this.c + "1";
                                                                    this.c = str5;
                                                                    this.tv_birth_date.setText(str5);
                                                                    return;
                                                                }
                                                                if (i3 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str6 = this.b + "1";
                                                                    this.b = str6;
                                                                    this.tv_phone.setText(str6);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str7 = this.b + "1";
                                                                this.b = str7;
                                                                this.tv_phone.setText(str7);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn2 /* 2131364810 */:
                                                                int i4 = this.a;
                                                                if (i4 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str8 = this.c + "2";
                                                                    this.c = str8;
                                                                    this.tv_birth_date.setText(str8);
                                                                    return;
                                                                }
                                                                if (i4 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str9 = this.b + "2";
                                                                    this.b = str9;
                                                                    this.tv_phone.setText(str9);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str10 = this.b + "2";
                                                                this.b = str10;
                                                                this.tv_phone.setText(str10);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn3 /* 2131364811 */:
                                                                int i5 = this.a;
                                                                if (i5 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str11 = this.c + "3";
                                                                    this.c = str11;
                                                                    this.tv_birth_date.setText(str11);
                                                                    return;
                                                                }
                                                                if (i5 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str12 = this.b + "3";
                                                                    this.b = str12;
                                                                    this.tv_phone.setText(str12);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str13 = this.b + "3";
                                                                this.b = str13;
                                                                this.tv_phone.setText(str13);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn4 /* 2131364812 */:
                                                                int i6 = this.a;
                                                                if (i6 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str14 = this.c + "4";
                                                                    this.c = str14;
                                                                    this.tv_birth_date.setText(str14);
                                                                    return;
                                                                }
                                                                if (i6 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str15 = this.b + "4";
                                                                    this.b = str15;
                                                                    this.tv_phone.setText(str15);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str16 = this.b + "4";
                                                                this.b = str16;
                                                                this.tv_phone.setText(str16);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn5 /* 2131364813 */:
                                                                int i7 = this.a;
                                                                if (i7 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str17 = this.c + "5";
                                                                    this.c = str17;
                                                                    this.tv_birth_date.setText(str17);
                                                                    return;
                                                                }
                                                                if (i7 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str18 = this.b + "5";
                                                                    this.b = str18;
                                                                    this.tv_phone.setText(str18);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str19 = this.b + "5";
                                                                this.b = str19;
                                                                this.tv_phone.setText(str19);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn6 /* 2131364814 */:
                                                                int i8 = this.a;
                                                                if (i8 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str20 = this.c + "6";
                                                                    this.c = str20;
                                                                    this.tv_birth_date.setText(str20);
                                                                    return;
                                                                }
                                                                if (i8 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str21 = this.b + "6";
                                                                    this.b = str21;
                                                                    this.tv_phone.setText(str21);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str22 = this.b + "6";
                                                                this.b = str22;
                                                                this.tv_phone.setText(str22);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn7 /* 2131364815 */:
                                                                int i9 = this.a;
                                                                if (i9 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str23 = this.c + "7";
                                                                    this.c = str23;
                                                                    this.tv_birth_date.setText(str23);
                                                                    return;
                                                                }
                                                                if (i9 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str24 = this.b + "7";
                                                                    this.b = str24;
                                                                    this.tv_phone.setText(str24);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str25 = this.b + "7";
                                                                this.b = str25;
                                                                this.tv_phone.setText(str25);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn8 /* 2131364816 */:
                                                                int i10 = this.a;
                                                                if (i10 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str26 = this.c + "8";
                                                                    this.c = str26;
                                                                    this.tv_birth_date.setText(str26);
                                                                    return;
                                                                }
                                                                if (i10 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str27 = this.b + "8";
                                                                    this.b = str27;
                                                                    this.tv_phone.setText(str27);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str28 = this.b + "8";
                                                                this.b = str28;
                                                                this.tv_phone.setText(str28);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_btn9 /* 2131364817 */:
                                                                int i11 = this.a;
                                                                if (i11 == 6) {
                                                                    if (this.c.length() >= 4) {
                                                                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                                                                        return;
                                                                    }
                                                                    String str29 = this.c + "9";
                                                                    this.c = str29;
                                                                    this.tv_birth_date.setText(str29);
                                                                    return;
                                                                }
                                                                if (i11 == 3) {
                                                                    if (this.b.length() >= 6) {
                                                                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                                                                        return;
                                                                    }
                                                                    String str30 = this.b + "9";
                                                                    this.b = str30;
                                                                    this.tv_phone.setText(str30);
                                                                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (this.b.length() >= 4) {
                                                                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                                                                    return;
                                                                }
                                                                String str31 = this.b + "9";
                                                                this.b = str31;
                                                                this.tv_phone.setText(str31);
                                                                h('X' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            case R.id.tv_game_phone_confirm /* 2131364818 */:
                                                                if (this.a == 3) {
                                                                    if (TextUtils.isEmpty(this.b)) {
                                                                        q.a.a.c.c().l(new j("请按格式输入父母身高"));
                                                                        return;
                                                                    }
                                                                    if (this.b.length() < 6) {
                                                                        q.a.a.c.c().l(new j("请按格式输入父母身高"));
                                                                        return;
                                                                    }
                                                                    h('W' + String.valueOf(this.a) + "#_" + this.b);
                                                                    return;
                                                                }
                                                                if (TextUtils.isEmpty(this.b)) {
                                                                    q.a.a.c.c().l(new j("请输入4位尾号"));
                                                                    return;
                                                                }
                                                                if (this.b.length() < 4) {
                                                                    q.a.a.c.c().l(new j("请输入4位尾号"));
                                                                    return;
                                                                }
                                                                h('W' + String.valueOf(this.a) + "#_" + this.b);
                                                                return;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.tv_game_sel_cancel /* 2131364821 */:
                                                                        this.ll_game_sel.setVisibility(8);
                                                                        return;
                                                                    case R.id.tv_game_sel_confirm /* 2131364822 */:
                                                                        h('W' + String.valueOf(this.j.b()));
                                                                        return;
                                                                    default:
                                                                        return;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
                int i12 = this.a;
                if (i12 == 6) {
                    if (this.c.length() >= 4) {
                        q.a.a.c.c().l(new j("只需要输入年份加月份即可"));
                        return;
                    }
                    String str32 = this.c + "0";
                    this.c = str32;
                    this.tv_birth_date.setText(str32);
                    return;
                }
                if (i12 == 3) {
                    if (this.b.length() >= 6) {
                        q.a.a.c.c().l(new j("只需要输入父母身高即可"));
                        return;
                    }
                    String str33 = this.b + "0";
                    this.b = str33;
                    this.tv_phone.setText(str33);
                    h('X' + String.valueOf(this.a) + "#_" + this.b);
                    return;
                }
                if (this.b.length() >= 4) {
                    q.a.a.c.c().l(new j("只需要输入四位尾号即可"));
                    return;
                }
                String str34 = this.b + "0";
                this.b = str34;
                this.tv_phone.setText(str34);
                h('X' + String.valueOf(this.a) + "#_" + this.b);
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setLiveCmdEvent(w wVar) {
        String str;
        String c2 = wVar.c();
        if (wVar.d() != 29 || TextUtils.isEmpty(c2) || TextUtils.isEmpty(c2)) {
            return;
        }
        String[] split = c2.split("#_");
        if (c2.length() >= 1) {
            int parseInt = Integer.parseInt(split[0]);
            if (parseInt >= 100) {
                if (parseInt != 100) {
                    if (parseInt != 300) {
                        if (parseInt == 400) {
                            str = "此玩法为普通SVIP会员以上可参与，3次免费体验已用完，请在直播手机端升级会员。\n\n易创相机独创，新玩法 中国几亿人都没有玩过，直播间适合起新号，抢流量！直播间收礼，收徒两种变现方式！";
                        } else if (parseInt != 500) {
                            if (parseInt != 600) {
                                str = "";
                            }
                        }
                        this.tv_tip_content.setText(str);
                        this.rl_tip.setVisibility(0);
                        return;
                    }
                    str = "此玩法 超级SVIP会员以上可参与，3次免费体验已用完，请在直播手机端升级会员。\n\n易创相机独创，新玩法 中国10亿人都没有玩过，直播间适合起新号，抢流量！直播间收礼，收徒两种变现方式！";
                    this.tv_tip_content.setText(str);
                    this.rl_tip.setVisibility(0);
                    return;
                }
                str = "此玩法为金牌会员专享，3次免费体验已用完，请在直播手机端升级会员。\n\n易创相机独创，新玩法 中国10几亿人都没有玩过，直播间适合起新号，抢流量！直播间收礼，收徒两种变现方式！";
                this.tv_tip_content.setText(str);
                this.rl_tip.setVisibility(0);
                return;
            }
            this.a = parseInt;
            this.ll_game_sel.setVisibility(8);
            if (this.a != 0) {
                n.W().R0();
            }
            f();
            int b2 = this.j.b();
            int i = this.a;
            if (b2 != i) {
                this.j.c(i);
            }
        }
    }

    public ControllerGameView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerGameView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_game, (ViewGroup) this, true));
        this.rl_tip.setVisibility(8);
        g();
        this.e = 2;
        e();
        f();
        this.edit_child_height_user_name.addTextChangedListener(new a());
        this.rg_sex.setOnCheckedChangeListener(new b());
        this.rv_game_sel.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ArrayList arrayList = new ArrayList();
        GameEntity gameEntity = new GameEntity();
        gameEntity.setGameType(2);
        GameEntity gameEntity2 = new GameEntity();
        gameEntity2.setGameType(5);
        GameEntity gameEntity3 = new GameEntity();
        gameEntity3.setGameType(6);
        GameEntity gameEntity4 = new GameEntity();
        gameEntity4.setGameType(4);
        GameEntity gameEntity5 = new GameEntity();
        gameEntity5.setGameType(3);
        arrayList.add(gameEntity);
        arrayList.add(gameEntity2);
        arrayList.add(gameEntity3);
        arrayList.add(gameEntity4);
        arrayList.add(gameEntity5);
        GameSelAdapter gameSelAdapter = new GameSelAdapter(R.layout.item_game_sel2, arrayList);
        this.j = gameSelAdapter;
        gameSelAdapter.setOnItemClickListener(new c());
        this.rv_game_sel.setAdapter(this.j);
        if (glide.r_.a.g.b.b.size() > 0) {
            for (GameInfoBean gameInfoBean : glide.r_.a.g.b.b) {
                if (TextUtils.equals("shoujihaogujia", gameInfoBean.getName())) {
                    this.l = gameInfoBean.getTitle();
                    this.o = gameInfoBean.getHuashu();
                    this.p = gameInfoBean.getFengxian();
                }
                if (TextUtils.equals("diyitongjin", gameInfoBean.getName())) {
                    this.m = gameInfoBean.getTitle();
                    this.q = gameInfoBean.getHuashu();
                    this.r = gameInfoBean.getFengxian();
                }
                if (TextUtils.equals("ceshihaizishengao", gameInfoBean.getName())) {
                    this.tv_game_child_height_title.setText(gameInfoBean.getTitle());
                    this.h = gameInfoBean.getHuashu();
                    this.i = gameInfoBean.getFengxian();
                    this.k = gameInfoBean.getTitle();
                }
                if (TextUtils.equals("chuanyue", gameInfoBean.getName())) {
                    this.tv_ancient_title.setText(gameInfoBean.getTitle());
                    this.f209f = gameInfoBean.getHuashu();
                    this.g = gameInfoBean.getFengxian();
                }
                if (TextUtils.equals("yanchituixiu", gameInfoBean.getName())) {
                    this.n = gameInfoBean.getTitle();
                    this.s = gameInfoBean.getHuashu();
                    this.t = gameInfoBean.getFengxian();
                }
            }
        }
    }
}
