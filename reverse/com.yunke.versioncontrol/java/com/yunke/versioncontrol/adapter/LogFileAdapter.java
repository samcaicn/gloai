package com.yunke.versioncontrol.adapter;
public class LogFileAdapter extends android.widget.BaseAdapter {
    private final android.content.Context mContext;
    private final java.util.List mDataList;
    private final android.view.LayoutInflater mInflater;
    private final java.text.SimpleDateFormat mTimeFormat;

    public LogFileAdapter(android.content.Context p4, java.util.List p5)
    {
        this.mTimeFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        this.mContext = p4;
        this.mDataList = p5;
        this.mInflater = android.view.LayoutInflater.from(p4);
        return;
    }

    public int getCount()
    {
        int v0_0 = this.mDataList;
        if (v0_0 != 0) {
            return v0_0.size();
        } else {
            return 0;
        }
    }

    public Object getItem(int p2)
    {
        return this.mDataList.get(p2);
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public android.view.View getView(int p6, android.view.View p7, android.view.ViewGroup p8)
    {
        android.widget.TextView v8_1;
        if (p7 != null) {
            v8_1 = ((com.yunke.versioncontrol.adapter.LogFileAdapter$ViewHolder) p7.getTag());
        } else {
            p7 = this.mInflater.inflate(2131427392, p8, 0);
            v8_1 = new com.yunke.versioncontrol.adapter.LogFileAdapter$ViewHolder(0);
            v8_1.nameTv = ((android.widget.TextView) p7.findViewById(2131231314));
            v8_1.timeTv = ((android.widget.TextView) p7.findViewById(2131231316));
            v8_1.sizeTv = ((android.widget.TextView) p7.findViewById(2131231315));
            p7.setTag(v8_1);
        }
        String v6_2 = ((com.yunke.versioncontrol.fileexplorer.FileInfo) this.mDataList.get(p6));
        v8_1.nameTv.setText(v6_2.fileName);
        v8_1.timeTv.setText(this.mTimeFormat.format(new java.util.Date(v6_2.ModifiedDate)));
        v8_1.sizeTv.setText(android.text.format.Formatter.formatFileSize(this.mContext, v6_2.fileSize));
        return p7;
    }
}
