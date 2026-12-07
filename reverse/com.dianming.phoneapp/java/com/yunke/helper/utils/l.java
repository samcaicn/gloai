package com.yunke.helper.utils;
public class l implements java.util.Comparator {

    public l()
    {
        return;
    }

    public int a(com.yunke.common.net.entity.ContactsEntity p4, com.yunke.common.net.entity.ContactsEntity p5)
    {
        if ((!p4.getLetters().equals("@")) && (!p5.getLetters().equals("#"))) {
            if ((!p4.getLetters().equals("#")) && (!p5.getLetters().equals("@"))) {
                return p4.getLetters().compareTo(p5.getLetters());
            } else {
                return -1;
            }
        } else {
            return 1;
        }
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.a(((com.yunke.common.net.entity.ContactsEntity) p1), ((com.yunke.common.net.entity.ContactsEntity) p2));
    }
}
