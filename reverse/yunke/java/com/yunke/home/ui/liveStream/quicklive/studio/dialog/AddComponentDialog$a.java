package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class AddComponentDialog$a {
    public final com.yunke.api.studio.model.ComponentType a;
    public final int b;
    public final String c;

    public AddComponentDialog$a(com.yunke.api.studio.model.ComponentType p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final int a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final com.yunke.api.studio.model.ComponentType c()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a)) {
                if (this.a == ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a) p5).a) {
                    if (this.b == ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a) p5).c)) {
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
        return ((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ComponentItem(type=");
        v2_1.append(v0_0);
        v2_1.append(", iconRes=");
        v2_1.append(v1);
        v2_1.append(", name=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
