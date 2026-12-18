package com.luxin.yichuang.kefu;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import com.luxin.yichuang.R;
import glide.r_.a.e.b;
import glide.r_.a.e.g;
import glide.r_.a.e.h;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FileDownloadActivity extends AppCompatActivity implements b.InterfaceC0173b {
    public ImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public ProgressBar e;

    /* renamed from: f, reason: collision with root package name */
    public Button f28f;
    public long i;
    public String g = "";
    public String h = "";
    public String j = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if ("打开".equals(FileDownloadActivity.this.f28f.getText().toString())) {
                FileDownloadActivity.this.t();
                return;
            }
            if ("下载".equals(FileDownloadActivity.this.f28f.getText().toString()) || "重新下载".equals(FileDownloadActivity.this.f28f.getText().toString())) {
                if (h.b(FileDownloadActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    FileDownloadActivity.this.f28f.setEnabled(false);
                    glide.r_.a.e.c.d().c(FileDownloadActivity.this.g, FileDownloadActivity.this.j, FileDownloadActivity.this);
                    FileDownloadActivity.this.e.setVisibility(0);
                    FileDownloadActivity.this.d.setText("正在下载");
                    FileDownloadActivity.this.f28f.setText("正在下载");
                    return;
                }
                h.d(FileDownloadActivity.this, 257, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FileDownloadActivity.this.e.setProgress(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FileDownloadActivity.this.e.setVisibility(8);
            FileDownloadActivity.this.d.setText("已下载");
            FileDownloadActivity.this.f28f.setEnabled(true);
            FileDownloadActivity.this.f28f.setText("打开");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FileDownloadActivity.this.e.setVisibility(8);
            FileDownloadActivity.this.d.setText("文件下载失败，请检查网络");
            FileDownloadActivity.this.f28f.setEnabled(true);
            FileDownloadActivity.this.f28f.setText("重新下载");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.r_.a.e.b.InterfaceC0173b
    public void a() {
        runOnUiThread(new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.r_.a.e.b.InterfaceC0173b
    public void b(String str) {
        this.j = str;
        runOnUiThread(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glide.r_.a.e.b.InterfaceC0173b
    public void e(int i, long j) {
        runOnUiThread(new b(i));
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_file_download);
        q();
        s();
        p();
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        boolean z;
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 257) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (z) {
                this.f28f.setEnabled(false);
                glide.r_.a.e.c.d().c(this.g, this.j, this);
                this.e.setVisibility(0);
                this.d.setText("正在下载");
                this.f28f.setText("正在下载");
                return;
            }
            Toast.makeText((Context) this, (CharSequence) "请去\"设置\"中开启本应用的媒体文件读写权限", 0).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p() {
        this.a.setImageResource(glide.r_.a.e.d.c(this.h));
        this.b.setText(this.h);
        this.c.setText(glide.r_.a.e.d.d(this.i));
        this.j = glide.r_.a.e.d.b(this) + File.separator + this.h;
        File file = new File(this.j);
        if (file.exists()) {
            long length = file.length();
            long j = this.i;
            if (j != length && j != length - 2) {
                if (j > length && glide.r_.a.e.c.d().b(this.g)) {
                    this.f28f.setEnabled(false);
                    this.f28f.setText("打开");
                    this.d.setText("下载中");
                    return;
                } else {
                    this.f28f.setText("下载");
                    this.d.setText("未下载");
                    return;
                }
            }
            this.f28f.setText("打开");
            this.d.setText("已下载");
            return;
        }
        g.b("文件不存在: " + this.j);
        this.f28f.setText("下载");
        this.d.setText("未下载");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q() {
        Intent intent = getIntent();
        this.g = intent.getStringExtra("file_url");
        this.h = intent.getStringExtra("file_name");
        this.i = intent.getLongExtra("file_size", 0L);
    }

    public void r() {
        this.f28f.setOnClickListener(new a());
    }

    public void s() {
        Toolbar findViewById = findViewById(R.id.m_toolbar);
        TextView textView = (TextView) findViewById(R.id.toolbar_title);
        findViewById.setTitle("");
        textView.setText("文件");
        setSupportActionBar(findViewById);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        this.a = (ImageView) findViewById(2131362537);
        this.b = (TextView) findViewById(2131364781);
        this.d = (TextView) findViewById(R.id.tv_state);
        this.c = (TextView) findViewById(R.id.tv_file_size);
        this.e = (ProgressBar) findViewById(2131363684);
        this.f28f = (Button) findViewById(R.id.btn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            String b2 = ContentUtil.b(ContentUtil.a(this.j));
            if (Build.VERSION.SDK_INT >= 24) {
                Uri uriForFile = FileProvider.getUriForFile(this, "com.luxin.yichuang.fileProvider", new File(this.j));
                intent.addFlags(1);
                intent.setDataAndType(uriForFile, b2);
            } else {
                intent.setDataAndType(Uri.fromFile(new File(this.j)), b2);
            }
            startActivity(intent);
        } catch (Exception unused) {
            glide.w_.a.m.b.f("请先安装对应打开文件");
        }
    }
}
