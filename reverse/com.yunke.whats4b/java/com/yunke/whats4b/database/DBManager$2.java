package com.yunke.whats4b.database;
 class DBManager$2 implements java.util.Comparator {
    final synthetic com.yunke.whats4b.database.DBManager this$0;

    DBManager$2(com.yunke.whats4b.database.DBManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public int compare(com.yunke.whats4b.bean.WhatsAppPicture p1, com.yunke.whats4b.bean.WhatsAppPicture p2)
    {
        return p1.getTimestamp().compareTo(p2.getTimestamp());
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.compare(((com.yunke.whats4b.bean.WhatsAppPicture) p1), ((com.yunke.whats4b.bean.WhatsAppPicture) p2));
    }
}
