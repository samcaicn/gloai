package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ScPtVipJhUserAdapter;
import com.luxin.yichuang.bean.ScPtVipJhmUseInfoBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.PhoneLoginRequest;
import com.six.common.view.NoDataView;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.c;
import glide.w_.a.m.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipMoreInfoActivity extends BaseActivity {
    public String g;
    public String h;
    public long i;
    public List<ScPtVipJhmUseInfoBean.ListDTO> j = new ArrayList();
    public int k;
    public ScPtVipJhUserAdapter l;

    @BindView(R.id.rv_jh_user_info)
    public RecyclerView rv_jh_user_info;

    @BindView(R.id.tv_all_jh_cunt)
    public TextView tv_all_jh_cunt;

    @BindView(R.id.tv_jh_num)
    public TextView tv_jh_num;

    @BindView(R.id.tv_jh_num_7day)
    public TextView tv_jh_num_7day;

    @BindView(R.id.tv_jh_num_same_day)
    public TextView tv_jh_num_same_day;

    @BindView(R.id.tv_jh_num_yesterday)
    public TextView tv_jh_num_yesterday;

    @BindView(R.id.tv_jhm)
    public TextView tv_jhm;

    @BindView(R.id.tv_tag)
    public TextView tv_tag;

    @BindView(2131365518)
    public TextView tv_time;

    @BindView(R.id.tv_user_jp_vip_count)
    public TextView tv_user_jp_vip_count;

    @BindView(R.id.tv_user_nk_vip_count)
    public TextView tv_user_nk_vip_count;

    @BindView(R.id.tv_user_pt_vip_count)
    public TextView tv_user_pt_vip_count;

    @BindView(R.id.tv_user_yj_vip_count)
    public TextView tv_user_yj_vip_count;

    @BindView(R.id.tv_user_yk_vip_count)
    public TextView tv_user_yk_vip_count;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ScPtVipJhmUseInfoBean.ListDTO listDTO = (ScPtVipJhmUseInfoBean.ListDTO) ScPtVipMoreInfoActivity.this.l.getItem(i);
            if (view.getId() != 2131364635) {
                return;
            }
            c.b(listDTO.getPhone());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<ScPtVipJhmUseInfoBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ScPtVipJhmUseInfoBean> baseObjectResponse) {
            ScPtVipMoreInfoActivity.this.j.clear();
            ScPtVipMoreInfoActivity.this.j.addAll(baseObjectResponse.getData().getList());
            ScPtVipMoreInfoActivity.this.tv_jh_num.setText("已激活的学员 " + ScPtVipMoreInfoActivity.this.j.size() + "人");
            ScPtVipJhmUseInfoBean data = baseObjectResponse.getData();
            ScPtVipMoreInfoActivity scPtVipMoreInfoActivity = ScPtVipMoreInfoActivity.this;
            scPtVipMoreInfoActivity.L(scPtVipMoreInfoActivity.tv_jh_num_same_day, "今日 " + data.getToDayCount() + " 人", data.getToDayCount());
            ScPtVipMoreInfoActivity scPtVipMoreInfoActivity2 = ScPtVipMoreInfoActivity.this;
            scPtVipMoreInfoActivity2.L(scPtVipMoreInfoActivity2.tv_jh_num_yesterday, "昨日 " + data.getYesDayCount() + " 人", data.getYesDayCount());
            ScPtVipMoreInfoActivity scPtVipMoreInfoActivity3 = ScPtVipMoreInfoActivity.this;
            scPtVipMoreInfoActivity3.L(scPtVipMoreInfoActivity3.tv_jh_num_7day, "往前七日 " + data.getSevenCount() + " 人", data.getSevenCount());
            Iterator it = ScPtVipMoreInfoActivity.this.j.iterator();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (it.hasNext()) {
                int vipId = ((ScPtVipJhmUseInfoBean.ListDTO) it.next()).getVipId();
                if (vipId == 2014) {
                    i++;
                } else if (vipId == 2000 || vipId == 2002 || vipId == 2004 || vipId == 2005) {
                    i2++;
                } else if (vipId == 138 || vipId == 141) {
                    i3++;
                } else if (vipId == 139 || vipId == 142) {
                    i4++;
                } else if (vipId == 140 || vipId == 143) {
                    i5++;
                }
                ScPtVipMoreInfoActivity.this.tv_all_jh_cunt.setText("全部(" + ScPtVipMoreInfoActivity.this.j.size() + ")");
                ScPtVipMoreInfoActivity.this.tv_user_pt_vip_count.setText("普通VIP(" + i + ")");
                ScPtVipMoreInfoActivity.this.tv_user_jp_vip_count.setText("金牌会员(" + i2 + ")");
                ScPtVipMoreInfoActivity.this.tv_user_yj_vip_count.setText("SVIP永久(" + i3 + ")");
                ScPtVipMoreInfoActivity.this.tv_user_nk_vip_count.setText("SVIP年卡(" + i4 + ")");
                ScPtVipMoreInfoActivity.this.tv_user_yk_vip_count.setText("SVIP月卡(" + i5 + ")");
            }
            ScPtVipMoreInfoActivity.this.K();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void M(Context context, String str, String str2, long j) {
        Intent intent = new Intent(context, (Class<?>) ScPtVipMoreInfoActivity.class);
        intent.putExtra("jhm", str);
        intent.putExtra("tag", str2);
        intent.putExtra("time", j);
        context.startActivity(intent);
    }

    public final void J() {
        this.tv_all_jh_cunt.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_all_jh_cunt.setTextColor(Color.parseColor("#8A8A9A"));
        this.tv_user_pt_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_user_pt_vip_count.setTextColor(Color.parseColor("#8A8A9A"));
        this.tv_user_jp_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_user_jp_vip_count.setTextColor(Color.parseColor("#8A8A9A"));
        this.tv_user_yj_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_user_yj_vip_count.setTextColor(Color.parseColor("#8A8A9A"));
        this.tv_user_nk_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_user_nk_vip_count.setTextColor(Color.parseColor("#8A8A9A"));
        this.tv_user_yk_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more2);
        this.tv_user_yk_vip_count.setTextColor(Color.parseColor("#8A8A9A"));
    }

    public final void K() {
        ArrayList arrayList = new ArrayList();
        if (this.k == 0) {
            arrayList.addAll(this.j);
        } else {
            for (ScPtVipJhmUseInfoBean.ListDTO listDTO : this.j) {
                int vipId = listDTO.getVipId();
                if (this.k == 1 && listDTO.getVipId() == 2014) {
                    arrayList.add(listDTO);
                }
                if (this.k == 2 && (vipId == 2000 || vipId == 2002 || vipId == 2004 || vipId == 2005)) {
                    arrayList.add(listDTO);
                }
                if (this.k == 3 && (vipId == 138 || vipId == 141)) {
                    arrayList.add(listDTO);
                }
                if (this.k == 4 && (vipId == 139 || vipId == 142)) {
                    arrayList.add(listDTO);
                }
                if (this.k == 5 && (vipId == 140 || vipId == 143)) {
                    arrayList.add(listDTO);
                }
            }
        }
        this.l.setList(arrayList);
    }

    public final void L(TextView textView, String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(c.p(2131099838));
        String valueOf = String.valueOf(i);
        int indexOf = str.indexOf(valueOf);
        spannableString.setSpan(foregroundColorSpan, indexOf, valueOf.length() + indexOf, 17);
        textView.setText(spannableString);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_pt_vip_more_info;
    }

    @OnClick({R.id.tv_copy, R.id.tv_all_jh_cunt, R.id.tv_user_pt_vip_count, R.id.tv_user_jp_vip_count, R.id.tv_user_yj_vip_count, R.id.tv_user_nk_vip_count, R.id.tv_user_yk_vip_count})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_all_jh_cunt /* 2131364309 */:
                J();
                this.tv_all_jh_cunt.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_all_jh_cunt.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 0;
                K();
                return;
            case R.id.tv_copy /* 2131364635 */:
                c.b(this.g);
                return;
            case R.id.tv_user_jp_vip_count /* 2131365584 */:
                J();
                this.tv_user_jp_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_user_jp_vip_count.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 2;
                K();
                return;
            case R.id.tv_user_nk_vip_count /* 2131365588 */:
                J();
                this.tv_user_nk_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_user_nk_vip_count.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 4;
                K();
                return;
            case R.id.tv_user_pt_vip_count /* 2131365590 */:
                J();
                this.tv_user_pt_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_user_pt_vip_count.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 1;
                K();
                return;
            case R.id.tv_user_yj_vip_count /* 2131365593 */:
                J();
                this.tv_user_yj_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_user_yj_vip_count.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 3;
                K();
                return;
            case R.id.tv_user_yk_vip_count /* 2131365594 */:
                J();
                this.tv_user_yk_vip_count.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tv_user_yk_vip_count.setTextColor(Color.parseColor("#FFFFFF"));
                this.k = 5;
                K();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("激活码使用情况");
        J();
        this.tv_all_jh_cunt.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
        this.tv_all_jh_cunt.setTextColor(Color.parseColor("#FFFFFF"));
        this.tv_jhm.setText("不限次数激活普通VIP激活码：" + this.g);
        if (TextUtils.isEmpty(this.h)) {
            this.tv_tag.setText("暂未设置该激活码的备注信息");
        } else {
            this.tv_tag.setText("备注：" + this.h);
        }
        this.tv_time.setText("激活时间：" + j.b(this.i));
        RecyclerView recyclerView = this.rv_jh_user_info;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ScPtVipJhUserAdapter scPtVipJhUserAdapter = new ScPtVipJhUserAdapter(new ArrayList());
        this.l = scPtVipJhUserAdapter;
        scPtVipJhUserAdapter.addChildClickViewIds(new int[]{R.id.tv_copy});
        this.l.setOnItemChildClickListener(new a());
        this.rv_jh_user_info.setAdapter(this.l);
        l();
        NoDataView noDataView = new NoDataView(this);
        noDataView.setHint("暂时没有数据~");
        this.l.setEmptyView(noDataView);
        PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
        phoneLoginRequest.setCdk(this.g);
        glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).D0(phoneLoginRequest).f(j()), new b());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("jhm");
        this.h = intent.getStringExtra("tag");
        this.i = intent.getLongExtra("time", 0L);
    }
}
