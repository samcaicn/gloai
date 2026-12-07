package com.yunke.repository.db.table;
public final class ContactsStatisticsModel {
    private final int contactsCount;
    private final int startFriend;

    public ContactsStatisticsModel(int p1, int p2)
    {
        this.contactsCount = p1;
        this.startFriend = p2;
        return;
    }

    public static synthetic com.yunke.repository.db.table.ContactsStatisticsModel copy$default(com.yunke.repository.db.table.ContactsStatisticsModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.contactsCount;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.startFriend;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.contactsCount;
    }

    public final int component2()
    {
        return this.startFriend;
    }

    public final com.yunke.repository.db.table.ContactsStatisticsModel copy(int p2, int p3)
    {
        return new com.yunke.repository.db.table.ContactsStatisticsModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.ContactsStatisticsModel)) {
                if (this.contactsCount == ((com.yunke.repository.db.table.ContactsStatisticsModel) p5).contactsCount) {
                    if (this.startFriend == ((com.yunke.repository.db.table.ContactsStatisticsModel) p5).startFriend) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getContactsCount()
    {
        return this.contactsCount;
    }

    public final int getStartFriend()
    {
        return this.startFriend;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.contactsCount) * 31) + Integer.hashCode(this.startFriend));
    }

    public String toString()
    {
        String v0_0 = this.contactsCount;
        int v1 = this.startFriend;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ContactsStatisticsModel(contactsCount=");
        v2_1.append(v0_0);
        v2_1.append(", startFriend=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
