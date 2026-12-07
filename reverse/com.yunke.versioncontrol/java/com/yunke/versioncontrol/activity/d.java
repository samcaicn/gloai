package com.yunke.versioncontrol.activity;
public final synthetic class d implements com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter$ImageOnClickListener, com.yunke.versioncontrol.adapter.ClockPhotoAdapter$OnItemClickListener {
    public final synthetic androidx.appcompat.app.AppCompatActivity a;

    public synthetic d(androidx.appcompat.app.AppCompatActivity p1)
    {
        this.a = p1;
        return;
    }

    public void ImageOnClickListener()
    {
        com.yunke.versioncontrol.activity.ClockImageActivity.d(((com.yunke.versioncontrol.activity.ClockImageActivity) this.a));
        return;
    }

    public void OnItemDelClickListener(android.view.View p2, int p3)
    {
        com.yunke.versioncontrol.activity.QuestionFeedActivity.d(((com.yunke.versioncontrol.activity.QuestionFeedActivity) this.a), p2, p3);
        return;
    }
}
