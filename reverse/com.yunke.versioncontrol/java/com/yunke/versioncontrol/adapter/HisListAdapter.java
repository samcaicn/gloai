package com.yunke.versioncontrol.adapter;
public class HisListAdapter extends android.widget.BaseAdapter {
    private static final String TAG = "HisListAdapter";
    private android.content.Context mContext;
    java.util.List mDataList;

    public HisListAdapter(android.content.Context p1, java.util.List p2)
    {
        this.mContext = p1;
        this.mDataList = p2;
        return;
    }

    public int getCount()
    {
        return this.mDataList.size();
    }

    public Object getItem(int p2)
    {
        return this.mDataList.get(p2);
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public android.view.View getView(int p11, android.view.View p12, android.view.ViewGroup p13)
    {
        int v11_3 = ((com.yunke.versioncontrol.model.TableDataItem) this.mDataList.get(p11));
        if (v11_3 != 0) {
            return new com.yunke.versioncontrol.adapter.HisListItem(this.mContext, v11_3.userId, v11_3.companyCode, v11_3.start, v11_3.end, v11_3.hisNowTime, v11_3.progress, v11_3.failCount, v11_3.msgTotal);
        } else {
            return 0;
        }
    }
}
