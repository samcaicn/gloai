package com.yunke.versioncontrol.fileexplorer;
public class FileListAdapter extends android.widget.ArrayAdapter {
    private android.content.Context mContext;
    java.util.List mFileModelList;
    private android.view.LayoutInflater mInflater;

    public FileListAdapter(android.content.Context p1, int p2, java.util.List p3)
    {
        super(p1, p2, p3);
        super.mInflater = android.view.LayoutInflater.from(p1);
        super.mContext = p1;
        super.mFileModelList = p3;
        return;
    }

    public android.view.View getView(int p6, android.view.View p7, android.view.ViewGroup p8)
    {
        com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder v8_0;
        if (p7 != null) {
            v8_0 = ((com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder) p7.getTag());
        } else {
            p7 = this.mInflater.inflate(2131427385, 0);
            v8_0 = new com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder(0);
            com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$102(v8_0, ((android.widget.TextView) p7.findViewById(2131230946)));
            com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$202(v8_0, ((android.widget.TextView) p7.findViewById(2131230942)));
            com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$302(v8_0, ((android.widget.TextView) p7.findViewById(2131230948)));
            p7.setTag(v8_0);
        }
        android.widget.TextView v6_2 = ((com.yunke.versioncontrol.model.MediaFileModel) this.mFileModelList.get(p6));
        String v0_11 = android.text.format.Formatter.formatFileSize(this.mContext, v6_2.size);
        com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$100(v8_0).setText(v6_2.fileName);
        android.widget.TextView v1_2 = com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$200(v8_0);
        StringBuilder v2_2 = new StringBuilder("(");
        v2_2.append(v6_2.fileNumber);
        v2_2.append(")");
        v1_2.setText(v2_2.toString());
        com.yunke.versioncontrol.fileexplorer.FileListAdapter$ViewHolder.access$300(v8_0).setText(v0_11);
        return p7;
    }
}
