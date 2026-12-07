package com.yunke.common.utils;
 class i$a extends android.util.LruCache {

    i$a(int p1)
    {
        super(p1);
        return;
    }

    protected void a(boolean p1, String p2, android.graphics.Bitmap p3, android.graphics.Bitmap p4)
    {
        if (p3 != p4) {
            p3.recycle();
        }
        return;
    }

    protected bridge synthetic void entryRemoved(boolean p1, Object p2, Object p3, Object p4)
    {
        this.a(p1, ((String) p2), ((android.graphics.Bitmap) p3), ((android.graphics.Bitmap) p4));
        return;
    }
}
