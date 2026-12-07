package com.yunke.home.ui.main.room;
public final class ChooseLiveTemplateDialog$b {
    public final String a;
    public final com.yunke.api.live.model.RoomType b;
    public final String c;

    public ChooseLiveTemplateDialog$b(String p2, com.yunke.api.live.model.RoomType p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "desc");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final String a()
    {
        return this.c;
    }

    public final com.yunke.api.live.model.RoomType b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b) p5).a)) {
                    if (this.b == ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b) p5).c)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.api.live.model.RoomType v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TemplateOption(title=");
        v2_1.append(v0_0);
        v2_1.append(", roomType=");
        v2_1.append(v1);
        v2_1.append(", desc=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
