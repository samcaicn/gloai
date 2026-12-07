package com.yunke.api.home.model;
public final class ScriptDatabase$Companion {

    private ScriptDatabase$Companion()
    {
        return;
    }

    public synthetic ScriptDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.api.home.model.ScriptDatabase get(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return this.getInstance();
    }

    public final com.yunke.api.home.model.ScriptDatabase getInstance()
    {
        com.yunke.api.home.model.ScriptDatabase v0_0 = com.yunke.api.home.model.ScriptDatabase.access$getInstance$cp();
        if (v0_0 != null) {
            return v0_0;
        } else {
            try {
                com.yunke.api.home.model.ScriptDatabase v0_5 = com.yunke.api.home.model.ScriptDatabase.access$getInstance$cp();
            } catch (com.yunke.api.home.model.ScriptDatabase v0_6) {
                throw v0_6;
            }
            if (v0_5 == null) {
                com.yunke.api.home.model.ScriptDatabase v0_4 = androidx.room.Room.databaseBuilder(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.api.home.model.ScriptDatabase, "yk_scripts.db").allowMainThreadQueries().build();
                com.yunke.api.home.model.ScriptDatabase.access$setInstance$cp(((com.yunke.api.home.model.ScriptDatabase) v0_4));
                v0_5 = ((com.yunke.api.home.model.ScriptDatabase) v0_4);
            }
            return v0_5;
        }
    }
}
