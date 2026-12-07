package com.yunke.versioncontrol.activity;
public class ShareLogActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static final String LOG_DIR = "/storage/emulated/0/.yunke_log/version_control";
    private static final String TAG = "ShareLogActivity";
    private com.yunke.versioncontrol.adapter.LogFileAdapter mAdapter;
    private android.view.View mEmptyView;
    private final java.util.List mFileList;
    private android.widget.ListView mListView;

    public ShareLogActivity()
    {
        this.mFileList = new java.util.ArrayList();
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.versioncontrol.activity.ShareLogActivity p0)
    {
        return p0.mFileList;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.activity.ShareLogActivity p0)
    {
        p0.loadLogFiles();
        return;
    }

    public static synthetic void access$200(com.yunke.versioncontrol.activity.ShareLogActivity p0, java.io.File p1)
    {
        p0.shareFile(p1);
        return;
    }

    public static synthetic com.yunke.versioncontrol.adapter.LogFileAdapter access$300(com.yunke.versioncontrol.activity.ShareLogActivity p0)
    {
        return p0.mAdapter;
    }

    public static synthetic android.view.View access$400(com.yunke.versioncontrol.activity.ShareLogActivity p0)
    {
        return p0.mEmptyView;
    }

    public static synthetic android.widget.ListView access$500(com.yunke.versioncontrol.activity.ShareLogActivity p0)
    {
        return p0.mListView;
    }

    private void initView()
    {
        ((android.widget.ImageView) this.findViewById(2131230989)).setOnClickListener(this);
        ((android.widget.TextView) this.findViewById(2131230809)).setText(2131755316);
        this.mListView = ((android.widget.ListView) this.findViewById(2131231039));
        this.mEmptyView = this.findViewById(2131230929);
        android.widget.ListView v0_8 = new com.yunke.versioncontrol.adapter.LogFileAdapter(this, this.mFileList);
        this.mAdapter = v0_8;
        this.mListView.setAdapter(v0_8);
        this.mListView.setOnItemClickListener(new com.yunke.versioncontrol.activity.ShareLogActivity$1(this));
        return;
    }

    private void loadLogFiles()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.ShareLogActivity$2(this));
        return;
    }

    private void shareFile(java.io.File p5)
    {
        try {
            String v2_6 = new StringBuilder("分享的应用管理日志文件：");
            v2_6.append(p5.getAbsolutePath());
            com.elvishew.xlog.XLog$Log.d("ShareLogActivity", v2_6.toString());
            StringBuilder v1_2 = new android.content.Intent("android.intent.action.SEND");
            String v2_2 = new StringBuilder();
            v2_2.append(this.getPackageName());
            v2_2.append(".fileprovider");
            v1_2.putExtra("android.intent.extra.STREAM", androidx.core.content.FileProvider.getUriForFile(this, v2_2.toString(), p5));
            v1_2.setType("text/*");
            v1_2.addFlags(1);
            this.startActivity(android.content.Intent.createChooser(v1_2, this.getString(2131755319)));
            return;
        } catch (android.widget.Toast v5_7) {
            B2.a.v(v5_7, new StringBuilder("shareFile caught > "), "ShareLogActivity", v5_7);
            android.widget.Toast.makeText(this, 2131755320, 0).show();
            return;
        }
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() == 2131230989) {
            this.finish();
        }
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(2131427361);
        this.initView();
        this.loadLogFiles();
        return;
    }
}
