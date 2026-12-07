package com.yunke.whats4b.database;
 class DBManager$3 implements java.util.Comparator {
    final synthetic com.yunke.whats4b.database.DBManager this$0;

    DBManager$3(com.yunke.whats4b.database.DBManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public int compare(com.yunke.whats4b.bean.WhatsAppVideo p1, com.yunke.whats4b.bean.WhatsAppVideo p2)
    {
        return p1.getTimestamp().compareTo(p2.getTimestamp());
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.compare(((com.yunke.whats4b.bean.WhatsAppVideo) p1), ((com.yunke.whats4b.bean.WhatsAppVideo) p2));
    }
}
