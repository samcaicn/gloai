package com.yunke.helper.ui;
 class WxCustomerGenjinInfo$TimeAxisComparator implements java.util.Comparator {

    private WxCustomerGenjinInfo$TimeAxisComparator()
    {
        return;
    }

    synthetic WxCustomerGenjinInfo$TimeAxisComparator(com.yunke.helper.ui.ta p1)
    {
        return;
    }

    public int a(com.yunke.common.net.entity.TimeLineEntity p1, com.yunke.common.net.entity.TimeLineEntity p2)
    {
        return (- p1.getCreatedTime().compareTo(p2.getCreatedTime()));
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.a(((com.yunke.common.net.entity.TimeLineEntity) p1), ((com.yunke.common.net.entity.TimeLineEntity) p2));
    }
}
