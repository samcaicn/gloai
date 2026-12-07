package com.yunke.versioncontrol.activity;
public class QuestionFeedActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static final String TAG = "com.yunke.versioncontrol.activity.QuestionFeedActivity";
    private com.yunke.versioncontrol.adapter.ClockPhotoAdapter mAdapter;
    private android.widget.EditText mEtQuestioon;
    private androidx.recyclerview.widget.RecyclerView mRvImage;
    private java.util.List selectedPhotos;

    public QuestionFeedActivity()
    {
        return;
    }

    public static synthetic android.widget.EditText access$000(com.yunke.versioncontrol.activity.QuestionFeedActivity p0)
    {
        return p0.mEtQuestioon;
    }

    public static synthetic java.util.List access$100(com.yunke.versioncontrol.activity.QuestionFeedActivity p0)
    {
        return p0.selectedPhotos;
    }

    public static synthetic String access$200()
    {
        return com.yunke.versioncontrol.activity.QuestionFeedActivity.TAG;
    }

    public static synthetic void d(com.yunke.versioncontrol.activity.QuestionFeedActivity p0, android.view.View p1, int p2)
    {
        p0.lambda$initView$1(p1, p2);
        return;
    }

    public static synthetic void e(android.view.View p0, boolean p1)
    {
        com.yunke.versioncontrol.activity.QuestionFeedActivity.lambda$initView$0(p0, p1);
        return;
    }

    private void initRecyclerView()
    {
        this.mRvImage.setNestedScrollingEnabled(0);
        this.mRvImage.setHasFixedSize(1);
        this.mRvImage.setLayoutManager(new androidx.recyclerview.widget.StaggeredGridLayoutManager());
        this.mRvImage.addItemDecoration(new com.yunke.versioncontrol.activity.QuestionFeedActivity$1(this));
        String v2_3 = new java.util.ArrayList();
        this.selectedPhotos = v2_3;
        com.yunke.versioncontrol.adapter.ClockPhotoAdapter v0_3 = new com.yunke.versioncontrol.adapter.ClockPhotoAdapter(this, v2_3, 2);
        this.mAdapter = v0_3;
        this.mRvImage.setAdapter(v0_3);
        this.selectedPhotos.add(0, "add");
        this.mAdapter.notifyDataSetChanged();
        return;
    }

    private static synthetic void lambda$initView$0(android.view.View p1, boolean p2)
    {
        if ((p2 == null) && ((p1 != null) && (p1.getWindowToken() != null))) {
            ((android.view.inputmethod.InputMethodManager) p1.getContext().getSystemService("input_method")).hideSoftInputFromWindow(p1.getWindowToken(), 0);
        }
        return;
    }

    private synthetic void lambda$initView$1(android.view.View p2, int p3)
    {
        if (!((String) this.selectedPhotos.get(p3)).equals("add")) {
            this.selectedPhotos.remove(p3);
            this.mAdapter.notifyDataSetChanged();
        }
        return;
    }

    private void submitFeedBack()
    {
        if (!android.text.TextUtils.isEmpty(this.mEtQuestioon.getText().toString())) {
            com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.QuestionFeedActivity$2(this));
            return;
        } else {
            android.widget.Toast.makeText(this, this.getString(2131755354), 1).show();
            return;
        }
    }

    public void initView()
    {
        ((android.widget.ImageView) this.findViewById(2131230989)).setOnClickListener(this);
        ((android.widget.TextView) this.findViewById(2131230809)).setText(2131755300);
        this.mEtQuestioon = ((android.widget.EditText) this.findViewById(2131230933));
        this.mRvImage = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131231163));
        this.mEtQuestioon.setOnFocusChangeListener(new com.yunke.versioncontrol.activity.e());
        ((android.widget.TextView) this.findViewById(2131231329)).setOnClickListener(this);
        this.initRecyclerView();
        this.mAdapter.setListener(new com.yunke.versioncontrol.activity.d(this));
        return;
    }

    public void onClick(android.view.View p2)
    {
        int v2_1 = p2.getId();
        if (v2_1 != 2131230989) {
            if (v2_1 == 2131231329) {
                this.submitFeedBack();
            }
            return;
        } else {
            this.finish();
            return;
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(2131427358);
        this.initView();
        return;
    }
}
