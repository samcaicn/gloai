package com.sgl.library.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.sgl.library.R;
import com.sgl.library.view.DancingNumberView;
import com.sgl.library.view.PayLibTitleBar;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LibPayActivity extends glide.v_.a.b.a implements View.OnClickListener, AdapterView.OnItemClickListener, glide.v_.a.g.b.b {

    /* renamed from: f, reason: collision with root package name */
    public String f304f = "PAYSDK_PayActivity";
    public DancingNumberView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public ListView k;
    public PayLibTitleBar l;
    public String m;
    public int n;
    public double o;
    public glide.v_.a.c.a<glide.v_.a.g.a> p;
    public List<glide.v_.a.g.a> q;
    public glide.v_.a.g.b.a r;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements PayLibTitleBar.a {
        public a() {
        }

        @Override // com.sgl.library.view.PayLibTitleBar.a
        public void a() {
            LibPayActivity.this.s();
            LibPayActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.v_.a.c.a<glide.v_.a.g.a> {
        public b(Context context, List list, int i) {
            super(context, list, i);
        }

        @Override // glide.v_.a.c.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(int i, glide.v_.a.c.a<glide.v_.a.g.a>.C0229a c0229a, glide.v_.a.g.a aVar) {
            ImageView imageView = (ImageView) c0229a.a(R.id.iv_icon);
            ImageView imageView2 = (ImageView) c0229a.a(R.id.iv_tuijian);
            ImageView imageView3 = (ImageView) c0229a.a(R.id.iv_select);
            TextView textView = (TextView) c0229a.a(R.id.tv_name);
            if (i == LibPayActivity.this.n) {
                imageView3.setBackgroundResource(R.mipmap.pay_way_selected);
                LibPayActivity.this.m = aVar.b();
                if (aVar.a() == 0) {
                    LibPayActivity libPayActivity = LibPayActivity.this;
                    libPayActivity.E(libPayActivity.o, aVar.c());
                } else {
                    LibPayActivity libPayActivity2 = LibPayActivity.this;
                    libPayActivity2.F(libPayActivity2.o, aVar.c());
                }
                glide.v_.a.h.b.a(LibPayActivity.this.f304f, "select item:::" + aVar.b());
            } else {
                imageView3.setBackgroundResource(R.mipmap.pay_way_unselected);
            }
            if (aVar.a() == 0) {
                textView.setText(LibPayActivity.this.getString(R.string.text_alipay));
                imageView2.setVisibility(0);
                imageView.setBackgroundResource(R.mipmap.ic_alipay);
            }
            if (aVar.a() == 1) {
                textView.setText(LibPayActivity.this.getString(R.string.text_wechat));
                imageView2.setVisibility(8);
                imageView.setBackgroundResource(R.mipmap.ic_wechat_pay);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        String stringExtra = getIntent().getStringExtra(glide.v_.a.e.a.b);
        Log.e(this.f304f, ": " + stringExtra);
        try {
            JSONObject j = this.r.j(stringExtra);
            this.o = Double.parseDouble(j.getString("total_fee"));
            String string = j.getString("body");
            this.g.setText("" + this.o);
            this.j.setText(string);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final void B() {
        this.k = (ListView) findViewById(R.id.listview);
        this.g = (DancingNumberView) findViewById(R.id.tv_money);
        this.i = (TextView) findViewById(R.id.btn_pay);
        this.j = (TextView) findViewById(R.id.tv_desc);
        this.h = (TextView) findViewById(R.id.tv_original_price);
        this.l = (PayLibTitleBar) findViewById(R.id.title_bar);
        this.i.setOnClickListener(this);
        this.l.setTitle("订单支付");
        this.l.setOnBackListener(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        this.n = 0;
        this.q = new ArrayList();
        b bVar = new b(this, this.q, R.layout.libpay_item);
        this.p = bVar;
        this.k.setAdapter((ListAdapter) bVar);
        this.k.setOnItemClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D(String str) {
        Intent intent = new Intent();
        intent.putExtra(glide.v_.a.e.a.l, str);
        setResult(glide.v_.a.e.a.k, intent);
    }

    public final void E(double d, String str) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            SpannableString spannableString = new SpannableString("¥" + decimalFormat.format(((Double.parseDouble(str) / 100.0d) + 1.0d) * d));
            spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 17);
            this.h.setVisibility(0);
            this.h.setText(spannableString);
            this.g.setText("" + decimalFormat.format(d));
            this.g.setDuration(1000);
            this.g.setFormat("%.2f");
            this.g.a();
            this.r.m(d + "", this.m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void F(double d, String str) {
        try {
            this.h.setVisibility(8);
            String format = new DecimalFormat("0.00").format(((Double.parseDouble(str) / 100.0d) + 1.0d) * d);
            this.g.setText("" + format);
            this.g.setDuration(1000);
            this.g.setFormat("%.2f");
            this.g.a();
            this.r.m(format + "", this.m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.v_.a.g.b.b
    public void g(List<glide.v_.a.g.a> list, int i) {
        if (list.isEmpty()) {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.show_toast_fail), 0).show();
            return;
        }
        this.n = i;
        this.p.b(list);
        this.p.notifyDataSetChanged();
    }

    @Override // glide.v_.a.g.b.b
    public void h(String str) {
        j();
        if (glide.v_.a.e.a.n.equals(this.m) && str != null) {
            r(str, this.r.i().toString());
            return;
        }
        if (glide.v_.a.e.a.o.equals(this.m) && str != null) {
            Intent intent = new Intent(this.b, (Class<?>) LibH5PayActivity.class);
            intent.putExtra(glide.v_.a.e.a.c, str);
            startActivityForResult(intent, glide.v_.a.e.a.d);
            return;
        }
        glide.v_.a.e.a.p.equals(this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == glide.v_.a.e.a.d) {
            glide.v_.a.h.b.a(this.f304f, "=resultCode==" + i2);
            if (i2 == glide.v_.a.e.a.e || i2 == glide.v_.a.e.a.f413f) {
                D(this.r.i().toString());
                finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_pay) {
            JSONObject i = this.r.i();
            if (!glide.v_.a.e.a.n.equals(this.m) && i != null && i.optBoolean(glide.v_.a.e.a.j, false)) {
                D(glide.v_.a.e.a.i);
                finish();
            } else {
                m(getString(R.string.show_progress));
                this.r.k();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.v_.a.b.a, com.sgl.library.activity.LibBaseActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_libpay);
        this.r = new glide.v_.a.g.b.a(this, this);
        l();
        B();
        A();
        C();
        this.r.h();
    }

    @Override // glide.v_.a.b.a, com.sgl.library.activity.LibBaseActivity
    public void onDestroy() {
        super.onDestroy();
        glide.v_.a.g.b.a aVar = this.r;
        if (aVar != null) {
            aVar.l();
            this.r = null;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.n = i;
        this.p.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            s();
            finish();
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // glide.v_.a.b.a
    public void s() {
        D(glide.v_.a.e.a.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.v_.a.b.a
    public void t() {
        D(glide.v_.a.e.a.g);
        finish();
    }
}
