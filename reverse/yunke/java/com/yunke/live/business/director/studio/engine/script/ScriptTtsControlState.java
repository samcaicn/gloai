package com.yunke.live.business.director.studio.engine.script;
public final enum class ScriptTtsControlState extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState[] $VALUES;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState PAUSED;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState PAUSE_PENDING;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState PLAYING;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState RESUMING;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState UNAVAILABLE;

    private static final synthetic com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState[] $values()
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState[] {com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE, com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PLAYING, com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSE_PENDING, com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED, com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING});
    }

    static ScriptTtsControlState()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE = new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState("UNAVAILABLE", 0);
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PLAYING = new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState("PLAYING", 1);
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSE_PENDING = new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState("PAUSE_PENDING", 2);
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED = new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState("PAUSED", 3);
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.RESUMING = new com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState("RESUMING", 4);
        kotlin.enums.a v0_7 = com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.$values();
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.$VALUES = v0_7;
        com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.$ENTRIES = kotlin.enums.b.a(v0_7);
        return;
    }

    private ScriptTtsControlState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.$ENTRIES;
    }

    public static com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState valueOf(String p1)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) Enum.valueOf(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState, p1));
    }

    public static com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState[] values()
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState[]) com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.$VALUES.clone());
    }
}
