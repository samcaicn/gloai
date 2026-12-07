package com.yunke.helper.ui;
public class TimeLineBaseRecyclerAdapter$FileTask extends android.os.AsyncTask {
    private com.yunke.common.utils.u a;
    private android.content.Context b;
    private String c;

    public TimeLineBaseRecyclerAdapter$FileTask(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        this.b = 0;
        this.c = 0;
        this.a = com.yunke.common.utils.u.g();
        this.b = p1;
        this.c = p2;
        return;
    }

    protected varargs String a(Integer[] p2)
    {
        try {
            new java.net.URL(this.c).openConnection().getInputStream();
            return "执行完毕";
        } catch (Exception) {
            return "执行出错";
        }
    }

    protected void b(String p4)
    {
        super.onPostExecute(p4);
        if (!"执行出错".equals(p4)) {
            this.a.h();
            if (!this.a.h()) {
                if (!this.c.contains(".mp3")) {
                    this.a.k(this.b, this.c, 0);
                    return;
                } else {
                    this.a.k(this.b, this.c, 0);
                    return;
                }
            } else {
                this.a.q();
                return;
            }
        } else {
            com.yunke.helper.util.f.a("正在加载录音，请稍后");
            return;
        }
    }

    protected varargs void c(Integer[] p1)
    {
        super.onProgressUpdate(p1);
        return;
    }

    protected bridge synthetic Object doInBackground(Object[] p1)
    {
        return this.a(((Integer[]) p1));
    }

    protected bridge synthetic void onPostExecute(Object p1)
    {
        this.b(((String) p1));
        return;
    }

    protected void onPreExecute()
    {
        super.onPreExecute();
        return;
    }

    protected bridge synthetic void onProgressUpdate(Object[] p1)
    {
        this.c(((Integer[]) p1));
        return;
    }
}
