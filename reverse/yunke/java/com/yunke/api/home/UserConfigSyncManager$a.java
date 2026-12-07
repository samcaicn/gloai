package com.yunke.api.home;
public final class UserConfigSyncManager$a {
    public final String a;
    public final com.yunke.api.home.UserConfigSyncManager$Owner b;
    public final com.yunke.api.home.UserConfigSyncManager$Store c;
    public final com.yunke.api.home.UserConfigSyncManager$Type d;
    public final String e;

    public UserConfigSyncManager$a(String p2, com.yunke.api.home.UserConfigSyncManager$Owner p3, com.yunke.api.home.UserConfigSyncManager$Store p4, com.yunke.api.home.UserConfigSyncManager$Type p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "default");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public final String a()
    {
        return this.e;
    }

    public final String b()
    {
        return this.a;
    }

    public final com.yunke.api.home.UserConfigSyncManager$Owner c()
    {
        return this.b;
    }

    public final com.yunke.api.home.UserConfigSyncManager$Store d()
    {
        return this.c;
    }

    public final com.yunke.api.home.UserConfigSyncManager$Type e()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.UserConfigSyncManager$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.api.home.UserConfigSyncManager$a) p5).a)) {
                    if (this.b == ((com.yunke.api.home.UserConfigSyncManager$a) p5).b) {
                        if (this.c == ((com.yunke.api.home.UserConfigSyncManager$a) p5).c) {
                            if (this.d == ((com.yunke.api.home.UserConfigSyncManager$a) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.api.home.UserConfigSyncManager$a) p5).e)) {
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
        return ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.api.home.UserConfigSyncManager$Owner v1 = this.b;
        com.yunke.api.home.UserConfigSyncManager$Store v2 = this.c;
        com.yunke.api.home.UserConfigSyncManager$Type v3 = this.d;
        String v6_3 = this.e;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("SyncKey(key=");
        v4_1.append(v0_0);
        v4_1.append(", owner=");
        v4_1.append(v1);
        v4_1.append(", store=");
        v4_1.append(v2);
        v4_1.append(", type=");
        v4_1.append(v3);
        v4_1.append(", default=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
