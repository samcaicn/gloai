package com.yunke.helper.ui;
public class ViewVioceGroupAdapter extends android.widget.BaseAdapter {
    private android.content.Context a;

    public ViewVioceGroupAdapter(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    private void a(String p6)
    {
        java.io.File[] v6_1 = new java.io.File(p6).listFiles();
        if (v6_1 != null) {
            int v0_2 = v6_1.length;
            int v1 = 0;
            while (v1 < v0_2) {
                String v2_2 = v6_1[v1];
                if (!v2_2.isDirectory()) {
                    if ((v2_2.isFile()) && (v2_2.getName().endsWith(".amr"))) {
                        v2_2.getName().toString();
                    }
                } else {
                    if ((v2_2.getName().trim().length() == 32) || ((v2_2.getName().equals("voice2")) || (v2_2.getName().equals("67")))) {
                        this.a(v2_2.getAbsolutePath());
                    }
                }
                v1++;
            }
        }
        return;
    }

    public int getCount()
    {
        return 1;
    }

    public Object getItem(int p1)
    {
        return 0;
    }

    public long getItemId(int p3)
    {
        return 0;
    }

    public android.view.View getView(int p1, android.view.View p2, android.view.ViewGroup p3)
    {
        android.view.View v1_1 = android.view.View.inflate(this.a, 2131560494, 0);
        this.a("sdcard/tencent/MicroMsg");
        return v1_1;
    }
}
