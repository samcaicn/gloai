package com.yunke.helper.citypicker.db;
 class DBManager$a implements java.util.Comparator {
    final synthetic com.yunke.helper.citypicker.db.DBManager a;

    private DBManager$a(com.yunke.helper.citypicker.db.DBManager p1)
    {
        this.a = p1;
        return;
    }

    synthetic DBManager$a(com.yunke.helper.citypicker.db.DBManager p1, com.yunke.helper.citypicker.db.b p2)
    {
        this(p1);
        return;
    }

    public int a(y2.a p3, y2.a p4)
    {
        return p3.c().substring(0, 1).compareTo(p4.c().substring(0, 1));
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.a(((y2.a) p1), ((y2.a) p2));
    }
}
